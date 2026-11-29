package com.project.assetory.ai.quota;

import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

/**
 * LLM 호출 상한 — application.yml assetory.ai.quota.* (AI-4, 01 §7.1 · 04 FR-AI-02 · 08)
 *
 * @param causeDailyPerUser 사용자당 신규 원인 요약(LLM 호출) 일 건수 — 공유 분석 1건당 차감 대상 1명(Q-8)
 * @param globalDaily       전역 일 호출 수 — 모든 용도(원인 요약 · 목표 코멘트 · 월간 총평) 합
 * @param globalMonthly     전역 월 호출 수
 */
@Validated
@ConfigurationProperties("assetory.ai.quota")
public record LlmQuotaProperties(@Positive int causeDailyPerUser, @Positive int globalDaily, @Positive int globalMonthly) {
}
