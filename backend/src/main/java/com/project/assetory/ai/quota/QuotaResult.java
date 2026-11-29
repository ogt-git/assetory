package com.project.assetory.ai.quota;

/**
 * 호출 상한 확인 결과 (AI-4) — GRANTED일 때만 차감이 일어났고 userId가 있다. 나머지는 아무 키도 증가하지 않았다.
 * UNAVAILABLE(Redis 장애)이면 LLM을 부르지 않는다(fail-closed — 한도 확인 없이 부르면 비용 상한이 뚫린다). 분석 상태 처리는 AI-5
 *
 * @param outcome 결과
 * @param userId  차감한 사용자 — GRANTED만
 */
public record QuotaResult(Outcome outcome, Long userId) {

    public enum Outcome {
        GRANTED,
        USER_QUOTA_EXCEEDED,
        GLOBAL_BUDGET_EXCEEDED,
        UNAVAILABLE
    }

    public QuotaResult {
        if ((outcome == Outcome.GRANTED) != (userId != null)) {
            throw new IllegalArgumentException("GRANTED만 차감 사용자를 갖는다");
        }
    }

    public static QuotaResult granted(long userId) {
        return new QuotaResult(Outcome.GRANTED, userId);
    }

    public static QuotaResult of(Outcome outcome) {
        return new QuotaResult(outcome, null);
    }

    public boolean granted() {
        return outcome == Outcome.GRANTED;
    }
}
