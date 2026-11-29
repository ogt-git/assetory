package com.project.assetory.ai.quota;

import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.data.redis.RedisConnectionFailureException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

/**
 * 호출 상한 (AI-4) — Redis 없는 단위 테스트. 키 이름 · 날짜(KST) · 반환값 매핑 · 호출 계약 · Redis 장애(fail-closed, D3 · D4).
 * Lua 동작 자체는 LlmQuotaServiceIntegrationTest(실제 Redis)가 본다. 사용자 id는 테스트 전용 더미 값
 */
class LlmQuotaServiceTest {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");

    private final StringRedisTemplate redis = mock(StringRedisTemplate.class);
    private final SimpleMeterRegistry registry = new SimpleMeterRegistry();

    private LlmQuotaService service(LocalDateTime nowKst) {
        return new LlmQuotaService(redis, new LlmQuotaProperties(10, 200, 3000),
                Clock.fixed(nowKst.atZone(KST).toInstant(), KST), registry);
    }

    @SuppressWarnings("unchecked")
    private void redisReturns(Long value) {
        when(redis.execute(any(RedisScript.class), anyList(), any(Object[].class))).thenReturn(value);
    }

    private double exceeded(String scope) {
        var counter = registry.find("ai.quota.exceeded").tag("scope", scope).counter();
        return counter == null ? 0 : counter.count();
    }

    @Test
    @SuppressWarnings("unchecked")
    @DisplayName("키 — 전역 일 · 전역 월 · 후보 사용자 순(05 §9), 날짜는 KST. 인자는 한도 3개 + TTL 3개(1일 · 2일 · 32일)")
    void keysAndArgs() {
        redisReturns(0L);
        // KST 자정 직후 — UTC로는 전날 15:00이지만 키 날짜는 KST 기준
        service(LocalDateTime.of(2026, 12, 1, 0, 0, 5)).acquireCause(List.of(7L, 3L));

        ArgumentCaptor<List<String>> keys = ArgumentCaptor.forClass(List.class);
        ArgumentCaptor<Object[]> args = ArgumentCaptor.forClass(Object[].class);
        verify(redis).execute(any(RedisScript.class), keys.capture(), args.capture());
        assertThat(keys.getValue()).containsExactly("ai:budget:global:20261201", "ai:budget:global:202612",
                "ai:quota:cause:7:20261201", "ai:quota:cause:3:20261201");
        assertThat(Arrays.asList(args.getValue())).containsExactly("10", "200", "3000", "86400", "172800", "2764800");
    }

    @Test
    @DisplayName("반환값 매핑 — 0 이상은 후보 목록 위치의 사용자에게 차감, -1 사용자 한도, -2 전역 예산")
    void mapping() {
        LlmQuotaService service = service(LocalDateTime.of(2026, 11, 29, 10, 0));

        redisReturns(1L);
        assertThat(service.acquireCause(List.of(7L, 3L))).isEqualTo(QuotaResult.granted(3L));
        redisReturns(-1L);
        assertThat(service.acquireCause(List.of(7L, 3L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED));
        redisReturns(-2L);
        assertThat(service.acquireCause(List.of(7L))).isEqualTo(QuotaResult.of(QuotaResult.Outcome.GLOBAL_BUDGET_EXCEEDED));

        assertThat(exceeded("user")).isEqualTo(1);
        assertThat(exceeded("global")).isEqualTo(1);
    }

    @Test
    @DisplayName("GRANTED만 사용자 id를 갖는다")
    void grantedOnlyHasUser() {
        assertThat(QuotaResult.granted(3L).granted()).isTrue();
        assertThat(QuotaResult.granted(3L).userId()).isEqualTo(3L);
        assertThat(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE).granted()).isFalse();
        assertThat(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE).userId()).isNull();
        assertThatThrownBy(() -> QuotaResult.of(QuotaResult.Outcome.GRANTED)).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Redis 장애 → UNAVAILABLE, 예외가 밖으로 나가지 않고 초과 메트릭도 올리지 않는다(fail-closed, D3 · D7)")
    @SuppressWarnings("unchecked")
    void redisDown() {
        when(redis.execute(any(RedisScript.class), anyList(), any(Object[].class)))
                .thenThrow(new RedisConnectionFailureException("테스트 전용 연결 실패"));

        assertThat(service(LocalDateTime.of(2026, 11, 29, 10, 0)).acquireCause(List.of(7L)))
                .isEqualTo(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE));
        assertThat(exceeded("user")).isZero();
        assertThat(exceeded("global")).isZero();
    }

    @Test
    @DisplayName("스크립트 결과가 null(파이프라인 · 트랜잭션 안 실행 등)이면 UNAVAILABLE")
    void nullResult() {
        redisReturns(null);
        assertThat(service(LocalDateTime.of(2026, 11, 29, 10, 0)).acquireCause(List.of(7L)))
                .isEqualTo(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE));
    }

    @Test
    @DisplayName("빈 · null 후보 목록, null 원소 → IllegalArgumentException(호출 계약 위반), Redis · 메트릭을 건드리지 않는다(D4)")
    void contractViolation() {
        LlmQuotaService service = service(LocalDateTime.of(2026, 11, 29, 10, 0));

        assertThatThrownBy(() -> service.acquireCause(List.of())).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.acquireCause(null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.acquireCause(Arrays.asList(7L, null))).isInstanceOf(IllegalArgumentException.class);
        verifyNoInteractions(redis);
        assertThat(registry.getMeters()).isEmpty();
    }
}
