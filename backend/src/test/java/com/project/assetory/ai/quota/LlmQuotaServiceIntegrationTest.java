package com.project.assetory.ai.quota;

import com.project.assetory.support.IntegrationTestSupport;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.IntStream;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 호출 상한 Lua (AI-4) — 실제 Redis 7 컨테이너(Docker 필요). 공용 컨텍스트를 그대로 쓰고, 한도 · 시각은 서비스를 직접 만들어 바꾼다
 * (@TestPropertySource · @MockitoBean은 새 컨텍스트를 만들어 DB 연결이 늘어난다 — 작업 1). ai:* 키는 이 클래스에서만 정리한다(D6).
 * 사용자 id는 테스트 전용 더미 값
 */
class LlmQuotaServiceIntegrationTest extends IntegrationTestSupport {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 11, 29, 10, 0);
    private static final String DAY = "ai:budget:global:20261129";
    private static final String MONTH = "ai:budget:global:202611";

    @Autowired private StringRedisTemplate redis;
    private SimpleMeterRegistry registry;

    @BeforeEach
    void clearAiKeys() {
        for (String pattern : List.of("ai:quota:*", "ai:budget:*")) {
            Set<String> keys = redis.keys(pattern);
            if (keys != null && !keys.isEmpty()) {
                redis.delete(keys);
            }
        }
        registry = new SimpleMeterRegistry();
    }

    private LlmQuotaService service(int perUser, int daily, int monthly, LocalDateTime nowKst) {
        return new LlmQuotaService(redis, new LlmQuotaProperties(perUser, daily, monthly),
                Clock.fixed(nowKst.atZone(KST).toInstant(), KST), registry);
    }

    private LlmQuotaService service(int perUser, int daily, int monthly) {
        return service(perUser, daily, monthly, NOW);
    }

    private static String user(long id) {
        return "ai:quota:cause:" + id + ":20261129";
    }

    private String get(String key) {
        return redis.opsForValue().get(key);
    }

    private double exceeded(String scope) {
        var counter = registry.find("ai.quota.exceeded").tag("scope", scope).counter();
        return counter == null ? 0 : counter.count();
    }

    @Test
    @DisplayName("경계 — 기본 한도 10: 10번째까지 통과, 11번째 사용자 한도 초과 · 아무것도 증가하지 않음")
    void userBoundary() {
        LlmQuotaService service = service(10, 200, 3000);
        for (int i = 1; i <= 10; i++) {
            assertThat(service.acquireCause(List.of(1L))).as("%d번째", i).isEqualTo(QuotaResult.granted(1L));
        }
        assertThat(service.acquireCause(List.of(1L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));

        assertThat(get(user(1))).isEqualTo("10");
        assertThat(get(DAY)).isEqualTo("10");
        assertThat(get(MONTH)).isEqualTo("10");
        assertThat(exceeded("user")).isEqualTo(1);
    }

    @Test
    @DisplayName("차감 대상 — 앞 후보가 한도면 다음 후보 1명만 차감, 앞 후보 값은 그대로(Q-8)")
    void picksFirstWithRoom() {
        LlmQuotaService service = service(2, 200, 3000);
        service.acquireCause(List.of(1L));
        service.acquireCause(List.of(1L));

        assertThat(service.acquireCause(List.of(1L, 2L, 3L))).isEqualTo(QuotaResult.granted(2L));
        assertThat(get(user(1))).isEqualTo("2");
        assertThat(get(user(2))).isEqualTo("1");
        assertThat(get(user(3))).isNull();
        assertThat(get(DAY)).isEqualTo("3");
    }

    @Test
    @DisplayName("전역 일 예산 초과 → GLOBAL_BUDGET_EXCEEDED, 사용자 · 전역 키 모두 증가 없음")
    void dailyBudget() {
        LlmQuotaService service = service(10, 2, 3000);
        service.acquireCause(List.of(1L));
        service.acquireCause(List.of(2L));

        assertThat(service.acquireCause(List.of(3L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.GLOBAL_BUDGET_EXCEEDED));
        assertThat(get(user(3))).isNull();
        assertThat(get(DAY)).isEqualTo("2");
        assertThat(get(MONTH)).isEqualTo("2");
        assertThat(exceeded("global")).isEqualTo(1);
    }

    @Test
    @DisplayName("전역 월 예산 초과 → 일 예산이 남아도 GLOBAL_BUDGET_EXCEEDED")
    void monthlyBudget() {
        redis.opsForValue().set(MONTH, "5");
        assertThat(service(10, 200, 5).acquireCause(List.of(1L)))
                .isEqualTo(QuotaResult.of(QuotaResult.Outcome.GLOBAL_BUDGET_EXCEEDED));
        assertThat(get(user(1))).isNull();
        assertThat(get(DAY)).isNull();
    }

    @Test
    @DisplayName("둘 다 막히면 사용자 한도가 먼저(D1)")
    void userCheckedFirst() {
        redis.opsForValue().set(user(1), "10");
        redis.opsForValue().set(DAY, "200");
        assertThat(service(10, 200, 3000).acquireCause(List.of(1L)))
                .isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));
        assertThat(exceeded("user")).isEqualTo(1);
        assertThat(exceeded("global")).isZero();
    }

    @Test
    @DisplayName("날짜가 바뀌면(KST 자정) 새 키로 다시 통과 — 월이 같으면 월 키는 이어서 센다")
    void nextDay() {
        LlmQuotaService today = service(1, 200, 3000, LocalDateTime.of(2026, 11, 29, 23, 59, 59));
        assertThat(today.acquireCause(List.of(1L))).isEqualTo(QuotaResult.granted(1L));
        assertThat(today.acquireCause(List.of(1L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));

        LlmQuotaService tomorrow = service(1, 200, 3000, LocalDateTime.of(2026, 11, 30, 0, 0));
        assertThat(tomorrow.acquireCause(List.of(1L))).isEqualTo(QuotaResult.granted(1L));
        assertThat(get("ai:quota:cause:1:20261130")).isEqualTo("1");
        assertThat(get("ai:budget:global:20261130")).isEqualTo("1");
        assertThat(get(MONTH)).isEqualTo("2");
    }

    @Test
    @DisplayName("TTL — 사용자 1일 · 전역 일 2일 · 전역 월 32일(05 §9)")
    void ttl() {
        service(10, 200, 3000).acquireCause(List.of(1L));

        assertThat(redis.getExpire(user(1))).isBetween(86_390L, 86_400L);
        assertThat(redis.getExpire(DAY)).isBetween(172_790L, 172_800L);
        assertThat(redis.getExpire(MONTH)).isBetween(2_764_790L, 2_764_800L);
    }

    @Test
    @DisplayName("TTL 없이 남은 기존 키 — 증가할 때 TTL이 걸린다(TTL == -1 조건, D5). 이미 TTL이 있으면 다시 늘리지 않는다")
    void ttlRepair() {
        redis.opsForValue().set(user(1), "3");
        redis.opsForValue().set(DAY, "3", java.time.Duration.ofSeconds(100));

        service(10, 200, 3000).acquireCause(List.of(1L));

        assertThat(get(user(1))).isEqualTo("4");
        assertThat(redis.getExpire(user(1))).isBetween(86_390L, 86_400L);
        assertThat(redis.getExpire(DAY)).isLessThanOrEqualTo(100L);
    }

    @Test
    @DisplayName("동시 요청 — 스레드 20개가 한 번에 요청해도 통과 수는 정확히 한도(10)와 같다")
    void concurrent() throws Exception {
        LlmQuotaService service = service(10, 200, 3000);
        CountDownLatch start = new CountDownLatch(1);
        ExecutorService pool = Executors.newFixedThreadPool(20);
        try {
            List<Callable<QuotaResult>> tasks = IntStream.range(0, 20).<Callable<QuotaResult>>mapToObj(i -> () -> {
                start.await();
                return service.acquireCause(List.of(1L));
            }).toList();
            List<Future<QuotaResult>> futures = new ArrayList<>();
            tasks.forEach(t -> futures.add(pool.submit(t)));
            start.countDown();
            long granted = 0;
            for (Future<QuotaResult> f : futures) {
                if (f.get().granted()) {
                    granted++;
                }
            }
            assertThat(granted).isEqualTo(10);
        } finally {
            pool.shutdownNow();
        }
        assertThat(get(user(1))).isEqualTo("10");
        assertThat(get(DAY)).isEqualTo("10");
    }
}
