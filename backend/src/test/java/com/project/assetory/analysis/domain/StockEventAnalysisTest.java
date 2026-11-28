package com.project.assetory.analysis.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// 근거 수집 완료 상태 전이 (B1 확정 사항 2) — 0건 NO_EVIDENCE(정상 결과) · 1건 이상 COLLECTING(요약 대기), PENDING에서만
class StockEventAnalysisTest {

    @Test
    @DisplayName("근거 0건이면 NO_EVIDENCE, 건수 0")
    void zero_noEvidence() {
        StockEventAnalysis analysis = pending();

        analysis.completeCollection(0);

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);
        assertThat(analysis.getEvidenceCount()).isZero();
    }

    @Test
    @DisplayName("근거 1건 이상이면 COLLECTING, 건수 기록 — 요약 전이라 요약 · 근거 상태는 NULL 그대로")
    void some_collecting() {
        StockEventAnalysis analysis = pending();

        analysis.completeCollection(3);

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(analysis.getEvidenceCount()).isEqualTo(3);
        assertThat(analysis.getAiSummary()).isNull();
        assertThat(analysis.getEvidenceStatus()).isNull();
        assertThat(analysis.getAnalyzedAt()).isNull();
    }

    @Test
    @DisplayName("PENDING이 아니면 다시 바꾸지 않는다 · 음수 건수는 거부")
    void guards() {
        StockEventAnalysis analysis = pending();
        analysis.completeCollection(1);

        assertThatThrownBy(() -> analysis.completeCollection(0)).isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> pending().completeCollection(-1)).isInstanceOf(IllegalArgumentException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
    }

    @Test
    @DisplayName("판정 반영 — 수집이 끝난 분석(NO_EVIDENCE · COLLECTING)에 지수 변동률 · 초과 변동 · 근거 상태를 저장, 상태 · 건수는 그대로")
    void applyEvidenceStatus_afterCollection() {
        StockEventAnalysis noEvidence = pending();
        noEvidence.completeCollection(0);
        noEvidence.applyEvidenceStatus(new BigDecimal("-4.0000"),
                new EvidenceStatusCalculator.Result(new BigDecimal("-2.1000"), EvidenceStatus.NOT_FOUND));

        assertThat(noEvidence.getMarketChangeRate()).isEqualTo(new BigDecimal("-4.0000"));
        assertThat(noEvidence.getExcessRate()).isEqualTo(new BigDecimal("-2.1000"));
        assertThat(noEvidence.getEvidenceStatus()).isEqualTo(EvidenceStatus.NOT_FOUND);
        assertThat(noEvidence.getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);
        assertThat(noEvidence.getEvidenceCount()).isZero();
        assertThat(noEvidence.getMarketIndexCode()).isNull();

        StockEventAnalysis collecting = pending();
        collecting.completeCollection(2);
        collecting.applyEvidenceStatus(null, new EvidenceStatusCalculator.Result(null, EvidenceStatus.RELATED_FOUND));

        assertThat(collecting.getMarketChangeRate()).isNull();
        assertThat(collecting.getExcessRate()).isNull();
        assertThat(collecting.getEvidenceStatus()).isEqualTo(EvidenceStatus.RELATED_FOUND);
        assertThat(collecting.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
    }

    @Test
    @DisplayName("판정 반영 — 수집 전(PENDING)이거나 결과가 없으면 거부")
    void applyEvidenceStatus_guards() {
        StockEventAnalysis analysis = pending();
        EvidenceStatusCalculator.Result result = new EvidenceStatusCalculator.Result(null, EvidenceStatus.NOT_FOUND);

        assertThatThrownBy(() -> analysis.applyEvidenceStatus(null, result)).isInstanceOf(IllegalStateException.class);
        assertThat(analysis.getEvidenceStatus()).isNull();

        analysis.completeCollection(0);
        assertThatThrownBy(() -> analysis.applyEvidenceStatus(null, null)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> analysis.applyEvidenceStatus(null, new EvidenceStatusCalculator.Result(null, null)))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("시장 구분 — 비어 있을 때만 넣고, 이미 있으면 덮어쓰지 않는다 (null은 무시)")
    void assignMarketIndex() {
        StockEventAnalysis analysis = pending();

        analysis.assignMarketIndex(null);
        assertThat(analysis.getMarketIndexCode()).isNull();

        analysis.assignMarketIndex(com.project.assetory.market.domain.IndicatorCode.KOSDAQ);
        assertThat(analysis.getMarketIndexCode()).isEqualTo("KOSDAQ");

        analysis.assignMarketIndex(com.project.assetory.market.domain.IndicatorCode.KOSPI);
        assertThat(analysis.getMarketIndexCode()).isEqualTo("KOSDAQ");
    }

    @Test
    @DisplayName("요약 생략(Q-3) — COLLECTING에서만 SUMMARY_SKIPPED, 근거 건수 · 근거 상태는 그대로")
    void skipSummary_fromCollecting() {
        StockEventAnalysis analysis = pending();
        analysis.completeCollection(2);
        analysis.applyEvidenceStatus(null, new EvidenceStatusCalculator.Result(null, EvidenceStatus.RELATED_FOUND));

        analysis.skipSummary();

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);
        assertThat(analysis.getEvidenceCount()).isEqualTo(2);
        assertThat(analysis.getEvidenceStatus()).isEqualTo(EvidenceStatus.RELATED_FOUND);
        assertThat(analysis.getAiSummary()).isNull();
        assertThat(analysis.getAnalyzedAt()).isNull();
    }

    @org.junit.jupiter.params.ParameterizedTest(name = "[{index}] {0}에서는 거부")
    @DisplayName("요약 생략 — COLLECTING이 아닌 상태에서 부르면 예외, 상태는 그대로")
    @org.junit.jupiter.params.provider.EnumSource(value = AnalysisStatus.class, names = "COLLECTING",
            mode = org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE)
    void skipSummary_guards(AnalysisStatus status) {
        StockEventAnalysis analysis = pending();
        // 테스트 전용 — 아직 전이 메서드가 없는 상태(ANALYZED · FAILED 등)를 직접 만든다
        org.springframework.test.util.ReflectionTestUtils.setField(analysis, "analysisStatus", status);

        assertThatThrownBy(analysis::skipSummary).isInstanceOf(IllegalStateException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(status);
    }

    @Test
    @DisplayName("요약 실패(Q-7) — COLLECTING에서만 FAILED, 토큰 기록(없으면 NULL) · 요약 · 분석 시각은 NULL 그대로")
    void fail_fromCollecting() {
        StockEventAnalysis analysis = pending();
        analysis.completeCollection(1);

        analysis.fail(120, 45);

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(analysis.getLlmPromptTokens()).isEqualTo(120);
        assertThat(analysis.getLlmCompletionTokens()).isEqualTo(45);
        assertThat(analysis.getAiSummary()).isNull();
        assertThat(analysis.getAnalyzedAt()).isNull();
        assertThat(analysis.getEvidenceCount()).isEqualTo(1);

        StockEventAnalysis noUsage = pending();
        noUsage.completeCollection(1);
        noUsage.fail(null, null);
        assertThat(noUsage.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(noUsage.getLlmPromptTokens()).isNull();
        assertThat(noUsage.getLlmCompletionTokens()).isNull();
    }

    @org.junit.jupiter.params.ParameterizedTest(name = "[{index}] {0}에서는 거부")
    @DisplayName("요약 실패 — COLLECTING · FAILED(재시도)가 아닌 상태에서 부르면 예외, 상태는 그대로")
    @org.junit.jupiter.params.provider.EnumSource(value = AnalysisStatus.class, names = {"COLLECTING", "FAILED"},
            mode = org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE)
    void fail_guards(AnalysisStatus status) {
        StockEventAnalysis analysis = pending();
        // 테스트 전용 — 전이 메서드가 없는 상태(ANALYZED 등)를 직접 만든다
        org.springframework.test.util.ReflectionTestUtils.setField(analysis, "analysisStatus", status);

        assertThatThrownBy(() -> analysis.fail(1, 1)).isInstanceOf(IllegalStateException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(status);
    }

    @Test
    @DisplayName("요약 실패 — 음수 토큰은 거부, 상태는 그대로")
    void fail_negativeTokens() {
        StockEventAnalysis analysis = pending();
        analysis.completeCollection(1);

        assertThatThrownBy(() -> analysis.fail(-1, 0)).isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> analysis.fail(0, -1)).isInstanceOf(IllegalArgumentException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
    }

    // ───── 요약 시도 횟수 · 요약 완료 · 수집 만료 (작업 2) ─────

    private static final LocalDateTime ANALYZED_AT = LocalDateTime.of(2026, 11, 5, 16, 20);

    @Test
    @DisplayName("새 분석의 요약 시도 횟수는 0")
    void summaryAttempts_defaultZero() {
        assertThat(pending().getSummaryAttempts()).isZero();
    }

    @Test
    @DisplayName("요약 완료 — COLLECTING → ANALYZED, 요약 · 토큰 · 분석 시각 저장, 시도 횟수 +1")
    void completeSummary_fromCollecting() {
        StockEventAnalysis analysis = collecting();

        analysis.completeSummary("테스트 전용 요약 — 같은 시점에 공시가 있었습니다.", 120, 45, ANALYZED_AT);

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(analysis.getAiSummary()).isEqualTo("테스트 전용 요약 — 같은 시점에 공시가 있었습니다.");
        assertThat(analysis.getLlmPromptTokens()).isEqualTo(120);
        assertThat(analysis.getLlmCompletionTokens()).isEqualTo(45);
        assertThat(analysis.getAnalyzedAt()).isEqualTo(ANALYZED_AT);
        assertThat(analysis.getSummaryAttempts()).isEqualTo(1);
    }

    @Test
    @DisplayName("요약 완료 — FAILED(재시도) → ANALYZED, 시도 횟수는 이어서 +1")
    void completeSummary_fromFailed() {
        StockEventAnalysis analysis = collecting();
        analysis.fail(100, 30);

        analysis.completeSummary("테스트 전용 요약", null, null, ANALYZED_AT);

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(analysis.getSummaryAttempts()).isEqualTo(2);
        assertThat(analysis.getLlmPromptTokens()).isNull();
    }

    @org.junit.jupiter.params.ParameterizedTest(name = "[{index}] 요약=\"{0}\"")
    @DisplayName("요약 완료 — 요약이 null · 빈 문자열 · 공백이면 거부, 상태 · 횟수 그대로")
    @org.junit.jupiter.params.provider.NullSource
    @org.junit.jupiter.params.provider.ValueSource(strings = {"", "   ", " \n\t "})
    void completeSummary_rejectsBlank(String summary) {
        StockEventAnalysis analysis = collecting();

        assertThatThrownBy(() -> analysis.completeSummary(summary, 1, 1, ANALYZED_AT))
                .isInstanceOf(IllegalArgumentException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(analysis.getSummaryAttempts()).isZero();
        assertThat(analysis.getAiSummary()).isNull();
    }

    @org.junit.jupiter.params.ParameterizedTest(name = "[{index}] {0}에서는 거부")
    @DisplayName("요약 완료 — COLLECTING · FAILED가 아닌 상태에서 부르면 예외, 상태는 그대로")
    @org.junit.jupiter.params.provider.EnumSource(value = AnalysisStatus.class, names = {"COLLECTING", "FAILED"},
            mode = org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE)
    void completeSummary_guards(AnalysisStatus status) {
        StockEventAnalysis analysis = pending();
        // 테스트 전용 — 전이 메서드가 없는 상태를 직접 만든다
        org.springframework.test.util.ReflectionTestUtils.setField(analysis, "analysisStatus", status);

        assertThatThrownBy(() -> analysis.completeSummary("테스트 전용 요약", 1, 1, ANALYZED_AT))
                .isInstanceOf(IllegalStateException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(status);
    }

    @Test
    @DisplayName("요약 실패 — COLLECTING에서 1회, FAILED에서 다시 실패하면 2회")
    void fail_countsAttempts() {
        StockEventAnalysis analysis = collecting();

        analysis.fail(10, 5);
        assertThat(analysis.getSummaryAttempts()).isEqualTo(1);

        analysis.fail(20, 6);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(analysis.getSummaryAttempts()).isEqualTo(2);
        assertThat(analysis.getLlmPromptTokens()).isEqualTo(20);
    }

    @Test
    @DisplayName("연속 시나리오 — fail(1) → fail(2) → 요약 완료(3). 엔티티는 상한을 검사하지 않는다(상한은 호출하는 쪽)")
    void attemptsSequence_noLimitInEntity() {
        StockEventAnalysis analysis = collecting();
        analysis.fail(1, 1);
        analysis.fail(1, 1);
        analysis.completeSummary("테스트 전용 요약", 1, 1, ANALYZED_AT);
        assertThat(analysis.getSummaryAttempts()).isEqualTo(3);

        StockEventAnalysis manyFailures = collecting();
        for (int i = 0; i < 5; i++) {
            manyFailures.fail(null, null);
        }
        assertThat(manyFailures.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(manyFailures.getSummaryAttempts()).isEqualTo(5);
    }

    @Test
    @DisplayName("수집 만료 — PENDING → FAILED, 요약을 시도하지 않았으므로 시도 횟수 0")
    void expireCollection_fromPending() {
        StockEventAnalysis analysis = pending();

        analysis.expireCollection();

        assertThat(analysis.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(analysis.getSummaryAttempts()).isZero();
        assertThat(analysis.getAiSummary()).isNull();
        assertThat(analysis.getAnalyzedAt()).isNull();
    }

    @org.junit.jupiter.params.ParameterizedTest(name = "[{index}] {0}에서는 거부")
    @DisplayName("수집 만료 — PENDING이 아닌 상태에서 부르면 예외, 상태는 그대로")
    @org.junit.jupiter.params.provider.EnumSource(value = AnalysisStatus.class, names = "PENDING",
            mode = org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE)
    void expireCollection_guards(AnalysisStatus status) {
        StockEventAnalysis analysis = pending();
        // 테스트 전용 — 전이 메서드가 없는 상태를 직접 만든다
        org.springframework.test.util.ReflectionTestUtils.setField(analysis, "analysisStatus", status);

        assertThatThrownBy(analysis::expireCollection).isInstanceOf(IllegalStateException.class);
        assertThat(analysis.getAnalysisStatus()).isEqualTo(status);
    }

    @Test
    @DisplayName("재시도 판정(결정 1) — FAILED이면서 1 ≤ 시도 횟수 < 상한일 때만. 0회(수집 만료) · 상한(요약 포기)은 제외")
    void isSummaryRetryable() {
        StockEventAnalysis expired = pending();
        expired.expireCollection();
        StockEventAnalysis once = failedTimes(1);
        StockEventAnalysis twice = failedTimes(2);
        StockEventAnalysis thrice = failedTimes(3);

        assertThat(expired.isSummaryRetryable(3)).isFalse();
        assertThat(once.isSummaryRetryable(3)).isTrue();
        assertThat(twice.isSummaryRetryable(3)).isTrue();
        assertThat(thrice.isSummaryRetryable(3)).isFalse();
        // 상한을 바꾸면 결과도 바뀐다
        assertThat(thrice.isSummaryRetryable(5)).isTrue();
        assertThat(twice.isSummaryRetryable(2)).isFalse();
    }

    @Test
    @DisplayName("재시도 판정 — FAILED가 아니면 시도 횟수와 무관하게 false")
    void isSummaryRetryable_onlyFailed() {
        StockEventAnalysis analyzed = collecting();
        analyzed.completeSummary("테스트 전용 요약", 1, 1, ANALYZED_AT);

        assertThat(analyzed.getSummaryAttempts()).isEqualTo(1);
        assertThat(analyzed.isSummaryRetryable(3)).isFalse();
        assertThat(collecting().isSummaryRetryable(3)).isFalse();
        assertThat(pending().isSummaryRetryable(3)).isFalse();
    }

    private static StockEventAnalysis collecting() {
        StockEventAnalysis analysis = pending();
        analysis.completeCollection(1);
        return analysis;
    }

    private static StockEventAnalysis failedTimes(int times) {
        StockEventAnalysis analysis = collecting();
        for (int i = 0; i < times; i++) {
            analysis.fail(null, null);
        }
        return analysis;
    }

    private static StockEventAnalysis pending() {
        return StockEventAnalysis.create("000660", "테스트 종목", LocalDate.of(2026, 11, 5), new BigDecimal("-6.1"));
    }
}
