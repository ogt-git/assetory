package com.project.assetory.analysis.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.time.Duration;

/**
 * 원인 분석 설정 — application.yml assetory.analysis.*
 *
 * @param marketMove         시장 동반 판정 기준 (FR-CA-06, 01 §14 #12)
 * @param backfillCollectMax 연동 직후 소급 분석 중 한 번에 근거를 수집할 최대 건수 (Q-4). 넘는 분석은 PENDING으로 남는다
 * @param retry              PENDING 분석 재시도 (Q-6, ANL-7)
 * @param pastEventsMax      원인 분석 상세의 지난 이벤트 최대 건수 (Q-9, ANL-10, FR-CA-13)
 * @param summary            원인 요약 설정 (작업 2 — 시도 상한. AI-5에서 요약 관련 설정이 이 아래로 모인다)
 */
@Validated
@ConfigurationProperties("assetory.analysis")
public record AnalysisProperties(@NotNull @Valid MarketMove marketMove, @Positive int backfillCollectMax,
                                 @NotNull @Valid Retry retry, @Positive int pastEventsMax, @NotNull @Valid Summary summary) {

    /**
     * @param maxExcessRate 근거 0건일 때 시장 동반(MARKET_MOVE)으로 볼 초과 변동 절댓값 상한 (%p, 경계 포함).
     *                      판정 규칙은 EvidenceStatusCalculator
     */
    public record MarketMove(@NotNull @PositiveOrZero BigDecimal maxExcessRate) {
    }

    /**
     * 수집 재시도의 상한은 시간 창이다 — 분석 1건당 최대 window ÷ 주기(기본 48회). 창이 지난 PENDING은 FAILED로 종결한다(작업 2)
     *
     * @param enabled   스케줄러 등록 여부 — 기본값은 일일 배치 설정(assetory.sync.batch.enabled)을 따른다
     * @param cron      실행 주기 (Asia/Seoul)
     * @param window    created_at 기준 재시도 창
     * @param maxPerRun 1회 실행의 단계별 최대 건수 — 수집(PENDING)과 요약(COLLECTING · 재시도 FAILED)을 각각 따로 센다(작업 7), |변동률| 큰 순
     */
    public record Retry(boolean enabled, @NotBlank String cron, @NotNull Duration window, @Positive int maxPerRun) {
    }

    /**
     * @param maxAttempts    분석 1건의 요약 시도 상한(LLM 응답 기준) — 이 횟수에 닿은 FAILED는 다시 요약하지 않는다(StockEventAnalysis.isSummaryRetryable)
     * @param maxDisclosures 요약 입력에 넣을 공시 최대 건수 (작업 3, D5) — 당일 먼저, 남는 자리에 이전 날짜(CauseSummaryPromptBuilder)
     */
    public record Summary(@Positive int maxAttempts, @Positive int maxDisclosures) {
    }
}
