package com.project.assetory.ai.quota;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * LLM 호출 상한 (AI-4, 01 §7.1 · 04 FR-AI-02 · 08) — 확인과 차감을 Lua 한 번으로 원자 처리한다. 막히면 아무 키도 증가하지 않는다.
 * 순서(D1): 후보 사용자 중 한도가 남은 첫 1명(Q-8 — 호출하는 쪽이 소급 아닌 활성 사용자를 먼저 감지된 순으로 넘긴다) → 전역 일 · 월 예산.
 * 키는 05 §9 그대로, 날짜는 KST. 호출이 실패해도 차감을 되돌리지 않는다(호출 비용이 이미 발생할 수 있음 — 재시도는 summary_attempts 상한).
 * Redis 장애는 UNAVAILABLE로 돌려주고 예외를 던지지 않는다. 빈 후보 목록은 호출 계약 위반이라 예외(D4)
 */
@Slf4j
public class LlmQuotaService {

    static final Duration USER_TTL = Duration.ofDays(1);
    static final Duration GLOBAL_DAILY_TTL = Duration.ofDays(2);
    static final Duration GLOBAL_MONTHLY_TTL = Duration.ofDays(32);

    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final DateTimeFormatter MONTH = DateTimeFormatter.ofPattern("yyyyMM");

    // KEYS: 전역 일, 전역 월, 후보 사용자들(순서대로) / ARGV: 사용자 한도, 일 한도, 월 한도, 사용자 TTL, 일 TTL, 월 TTL(초)
    // 반환: 0 이상 = 차감한 후보의 위치(0부터), -1 사용자 한도, -2 전역 예산
    // EXPIRE는 TTL == -1(만료 없음)일 때 — 새 키와 TTL 없이 남은 키 모두. INCR 뒤라 키가 없는 경우(-2)는 없다(D5)
    private static final RedisScript<Long> ACQUIRE_SCRIPT = RedisScript.of("""
            local userLimit = tonumber(ARGV[1])
            local chosen = 0
            for i = 3, #KEYS do
                if tonumber(redis.call('GET', KEYS[i]) or '0') < userLimit then
                    chosen = i
                    break
                end
            end
            if chosen == 0 then return -1 end
            if tonumber(redis.call('GET', KEYS[1]) or '0') >= tonumber(ARGV[2])
                    or tonumber(redis.call('GET', KEYS[2]) or '0') >= tonumber(ARGV[3]) then
                return -2
            end
            local function incr(key, ttl)
                redis.call('INCR', key)
                if redis.call('TTL', key) == -1 then redis.call('EXPIRE', key, ttl) end
            end
            incr(KEYS[chosen], ARGV[4])
            incr(KEYS[1], ARGV[5])
            incr(KEYS[2], ARGV[6])
            return chosen - 3
            """, Long.class);

    private final StringRedisTemplate redisTemplate;
    private final LlmQuotaProperties properties;
    private final Clock clock;
    // 05 §12 ai.quota.exceeded{scope=user·global} — 초과할 때 등록 · 증가한다. UNAVAILABLE은 초과가 아니라 세지 않는다(D7)
    private final MeterRegistry registry;

    public LlmQuotaService(StringRedisTemplate redisTemplate, LlmQuotaProperties properties, Clock clock,
                           MeterRegistry registry) {
        this.redisTemplate = redisTemplate;
        this.properties = properties;
        this.clock = clock;
        this.registry = registry;
    }

    /**
     * 원인 요약 1건의 호출 권한을 얻는다.
     *
     * @param candidateUserIds 차감 후보 — 소급 아닌 활성 사용자, 먼저 감지된 순. 비어 있으면 안 된다
     */
    public QuotaResult acquireCause(List<Long> candidateUserIds) {
        if (candidateUserIds == null || candidateUserIds.isEmpty() || candidateUserIds.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("차감 후보 사용자가 없다");
        }
        LocalDate today = LocalDate.now(clock);
        List<String> keys = new ArrayList<>(candidateUserIds.size() + 2);
        keys.add("ai:budget:global:" + today.format(DAY));
        keys.add("ai:budget:global:" + today.format(MONTH));
        candidateUserIds.forEach(id -> keys.add("ai:quota:cause:" + id + ":" + today.format(DAY)));

        Long result;
        try {
            result = redisTemplate.execute(ACQUIRE_SCRIPT, keys,
                    String.valueOf(properties.causeDailyPerUser()), String.valueOf(properties.globalDaily()),
                    String.valueOf(properties.globalMonthly()), String.valueOf(USER_TTL.toSeconds()),
                    String.valueOf(GLOBAL_DAILY_TTL.toSeconds()), String.valueOf(GLOBAL_MONTHLY_TTL.toSeconds()));
        } catch (DataAccessException e) {
            log.warn("LLM 호출 상한 확인 실패(Redis) — 요약을 부르지 않는다: {}", e.getClass().getSimpleName());
            return QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE);
        }
        if (result == null) {
            return QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE);
        }
        if (result == -1) {
            exceeded("user");
            return QuotaResult.of(QuotaResult.Outcome.USER_QUOTA_EXCEEDED);
        }
        if (result == -2) {
            exceeded("global");
            return QuotaResult.of(QuotaResult.Outcome.GLOBAL_BUDGET_EXCEEDED);
        }
        return QuotaResult.granted(candidateUserIds.get(result.intValue()));
    }

    private void exceeded(String scope) {
        Counter.builder("ai.quota.exceeded").tag("scope", scope).register(registry).increment();
    }
}
