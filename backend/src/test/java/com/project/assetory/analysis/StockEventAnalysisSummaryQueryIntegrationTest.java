package com.project.assetory.analysis;

import com.project.assetory.analysis.domain.AnalysisPriority;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.support.IntegrationTestSupport;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Limit;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 요약 대상 조회 · 요약 대기 만료 (작업 7 Phase 1, D3) — 대상: created_at ≥ since이면서 COLLECTING 또는 FAILED(1 ≤ 시도 < 상한),
 * |변동률| 큰 순 → created_at → id(AnalysisPriority와 같은 규칙), 상한 N. 만료: since 이전 COLLECTING → SUMMARY_SKIPPED(벌크).
 * 다른 테스트 행과 섞이지 않게 created_at을 먼 미래(2048년)로 두고 끝나면 지운다. 만료 벌크는 다른 테스트가 남긴 since 이전 COLLECTING도
 * 바꾼다(작업 2 PENDING 만료 테스트와 같은 사정) — 건수는 실행 전 개수와 비교한다
 */
class StockEventAnalysisSummaryQueryIntegrationTest extends IntegrationTestSupport {

    private static final LocalDateTime SINCE = LocalDateTime.of(2048, 1, 10, 12, 0);
    private static final LocalDateTime NOW = SINCE.plusHours(24);
    private static final int MAX_ATTEMPTS = 3;

    @Autowired StockEventAnalysisRepository repository;
    @Autowired JdbcTemplate jdbc;
    @Autowired TransactionTemplate tx;

    @AfterEach
    void cleanUp() {
        jdbc.update("DELETE FROM stock_event_analyses WHERE created_at >= ?", LocalDateTime.of(2048, 1, 1, 0, 0));
    }

    private List<Long> targets(int limit) {
        return repository.findSummaryTargets(SINCE, MAX_ATTEMPTS, Limit.of(limit)).stream().map(StockEventAnalysis::getId).toList();
    }

    @Nested
    @DisplayName("요약 대상 조회")
    class Targets {

        @Test
        @DisplayName("COLLECTING · FAILED(시도 1 ~ 상한-1)만 포함한다")
        void included() {
            StockEventAnalysis collecting = analysis("6.0", SINCE.plusMinutes(1), AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis failed1 = analysis("6.0", SINCE.plusMinutes(2), AnalysisStatus.FAILED, 1);
            StockEventAnalysis failed2 = analysis("6.0", SINCE.plusMinutes(3), AnalysisStatus.FAILED, 2);

            assertThat(targets(50)).containsExactlyInAnyOrder(collecting.getId(), failed1.getId(), failed2.getId());
        }

        @ParameterizedTest(name = "[{index}] 시도 {0}회 FAILED 제외")
        @ValueSource(ints = {0, 3, 4})
        @DisplayName("FAILED 시도 0(수집 만료) · 상한 이상(요약 포기)은 제외한다")
        void failedOutsideAttempts(int attempts) {
            StockEventAnalysis failed = analysis("9.0", SINCE.plusMinutes(1), AnalysisStatus.FAILED, attempts);
            assertThat(targets(50)).doesNotContain(failed.getId());
        }

        @ParameterizedTest(name = "[{index}] {0} 제외")
        @EnumSource(value = AnalysisStatus.class, names = {"COLLECTING", "FAILED"}, mode = EnumSource.Mode.EXCLUDE)
        @DisplayName("COLLECTING · FAILED가 아닌 상태는 제외한다 — 시도 횟수가 범위 안이어도")
        void otherStatuses(AnalysisStatus status) {
            StockEventAnalysis other = analysis("9.0", SINCE.plusMinutes(1), status, 1);
            assertThat(targets(50)).doesNotContain(other.getId());
        }

        @Test
        @DisplayName("창 경계 — since와 같으면 포함, 1초라도 이전이면 제외(COLLECTING · FAILED 모두)")
        void windowBoundary() {
            StockEventAnalysis atCollecting = analysis("6.0", SINCE, AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis atFailed = analysis("6.0", SINCE, AnalysisStatus.FAILED, 1);
            StockEventAnalysis beforeCollecting = analysis("9.0", SINCE.minusSeconds(1), AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis beforeFailed = analysis("9.0", SINCE.minusSeconds(1), AnalysisStatus.FAILED, 1);

            assertThat(targets(50)).contains(atCollecting.getId(), atFailed.getId())
                    .doesNotContain(beforeCollecting.getId(), beforeFailed.getId());
        }

        @Test
        @DisplayName("쿼리 정렬이 AnalysisPriority와 같다 — 상승 · 하락 섞임, 같은 |변동률|은 created_at → id")
        void orderMatchesPriority() {
            List<StockEventAnalysis> rows = new ArrayList<>(List.of(
                    analysis("5.5", SINCE.plusMinutes(1), AnalysisStatus.COLLECTING, 0),
                    analysis("-9.1", SINCE.plusMinutes(2), AnalysisStatus.FAILED, 1),
                    analysis("7.0", SINCE.plusMinutes(3), AnalysisStatus.COLLECTING, 0),
                    analysis("-6.0", SINCE.plusMinutes(5), AnalysisStatus.FAILED, 2),
                    analysis("6.0", SINCE.plusMinutes(4), AnalysisStatus.COLLECTING, 0),
                    analysis("6.0000", SINCE.plusMinutes(4), AnalysisStatus.COLLECTING, 0)));
            List<StockEventAnalysis> reloaded = new ArrayList<>(rows.stream()
                    .map(r -> repository.findById(r.getId()).orElseThrow()).toList());
            reloaded.sort(AnalysisPriority.ORDER);

            assertThat(targets(50)).containsExactlyElementsOf(reloaded.stream().map(StockEventAnalysis::getId).toList());
        }

        @Test
        @DisplayName("상한 N — N+1건이면 |변동률|이 가장 작은 1건이 빠진다")
        void limit() {
            StockEventAnalysis a = analysis("6.0", SINCE.plusMinutes(1), AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis b = analysis("7.0", SINCE.plusMinutes(2), AnalysisStatus.FAILED, 1);
            StockEventAnalysis c = analysis("8.0", SINCE.plusMinutes(3), AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis smallest = analysis("5.0", SINCE.plusMinutes(4), AnalysisStatus.COLLECTING, 0);

            assertThat(targets(3)).containsExactly(c.getId(), b.getId(), a.getId()).doesNotContain(smallest.getId());
        }
    }

    @Nested
    @DisplayName("요약 대기 만료 (D3)")
    class Expire {

        private int expire() {
            Integer n = tx.execute(s -> repository.expireCollectingCreatedBefore(SINCE, NOW));
            return n == null ? 0 : n;
        }

        @Test
        @DisplayName("since 이전 COLLECTING만 SUMMARY_SKIPPED — 시도 · 요약은 그대로, updated_at은 지금 시각")
        void expiresOnlyOldCollecting() {
            StockEventAnalysis old = analysis("6.0", SINCE.minusSeconds(1), AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis fresh = analysis("6.0", SINCE.plusMinutes(1), AnalysisStatus.COLLECTING, 0);

            expire();

            assertThat(status(old)).isEqualTo("SUMMARY_SKIPPED");
            assertThat(attempts(old)).isZero();
            assertThat(jdbc.queryForObject("SELECT ai_summary FROM stock_event_analyses WHERE id = ?", String.class, old.getId())).isNull();
            assertThat(jdbc.queryForObject("SELECT updated_at FROM stock_event_analyses WHERE id = ?", LocalDateTime.class, old.getId()))
                    .isEqualTo(NOW);
            assertThat(status(fresh)).isEqualTo("COLLECTING");
        }

        @ParameterizedTest(name = "[{index}] {0}는 그대로")
        @EnumSource(value = AnalysisStatus.class, names = "COLLECTING", mode = EnumSource.Mode.EXCLUDE)
        @DisplayName("COLLECTING이 아닌 상태는 창이 지나도 바뀌지 않는다(FAILED 시도 포함)")
        void otherStatusesUntouched(AnalysisStatus status) {
            StockEventAnalysis other = analysis("6.0", SINCE.minusHours(1), status, 1);
            expire();
            assertThat(status(other)).isEqualTo(status.name());
            assertThat(attempts(other)).isEqualTo(1);
        }

        @Test
        @DisplayName("경계 행은 만료와 대상 조회 중 정확히 한쪽에만 걸린다(같은 since — 만료 <, 대상 ≥)")
        void boundaryExactlyOneSide() {
            StockEventAnalysis at = analysis("6.0", SINCE, AnalysisStatus.COLLECTING, 0);
            StockEventAnalysis before = analysis("6.0", SINCE.minusSeconds(1), AnalysisStatus.COLLECTING, 0);

            expire();

            assertThat(status(at)).isEqualTo("COLLECTING");
            assertThat(status(before)).isEqualTo("SUMMARY_SKIPPED");
            assertThat(targets(50)).contains(at.getId()).doesNotContain(before.getId());
        }

        @Test
        @DisplayName("반환 건수 = 실행 전 since 이전 COLLECTING 수(다른 테스트가 남긴 행 포함), 다시 부르면 0(멱등)")
        void count() {
            analysis("6.0", SINCE.minusHours(2), AnalysisStatus.COLLECTING, 0);
            analysis("7.0", SINCE.minusHours(3), AnalysisStatus.COLLECTING, 0);
            Integer before = jdbc.queryForObject(
                    "SELECT COUNT(*) FROM stock_event_analyses WHERE analysis_status = 'COLLECTING' AND created_at < ?", Integer.class, SINCE);

            assertThat(expire()).isEqualTo(before).isGreaterThanOrEqualTo(2);
            assertThat(expire()).isZero();
        }
    }

    // ───────── 보조 ─────────

    /** 테스트 전용 분석 — 종목코드는 매번 새로, 상태 · 시도 횟수 · created_at은 JDBC로 직접 맞춘다 */
    private StockEventAnalysis analysis(String changeRate, LocalDateTime createdAt, AnalysisStatus status, int attempts) {
        String ticker = "S" + UUID.randomUUID().toString().replace("-", "").substring(0, 5).toUpperCase();
        StockEventAnalysis saved = repository.saveAndFlush(
                StockEventAnalysis.create(ticker, "테스트 종목", LocalDate.of(2026, 11, 5), new BigDecimal(changeRate)));
        jdbc.update("UPDATE stock_event_analyses SET created_at = ?, analysis_status = ?, summary_attempts = ? WHERE id = ?",
                createdAt, status.name(), attempts, saved.getId());
        return saved;
    }

    private String status(StockEventAnalysis a) {
        return jdbc.queryForObject("SELECT analysis_status FROM stock_event_analyses WHERE id = ?", String.class, a.getId());
    }

    private int attempts(StockEventAnalysis a) {
        Integer n = jdbc.queryForObject("SELECT summary_attempts FROM stock_event_analyses WHERE id = ?", Integer.class, a.getId());
        return n == null ? -1 : n;
    }
}
