package com.project.assetory.analysis;

import com.project.assetory.analysis.EvidenceCollectServiceIntegrationTest.FakeCollector;
import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardMetrics;
import com.project.assetory.ai.openai.OpenAiApiClient;
import com.project.assetory.ai.openai.OpenAiErrorType;
import com.project.assetory.ai.openai.OpenAiMetrics;
import com.project.assetory.ai.openai.OpenAiProperties;
import com.project.assetory.ai.quota.LlmQuotaProperties;
import com.project.assetory.ai.quota.LlmQuotaService;
import com.project.assetory.analysis.config.AnalysisProperties;
import com.project.assetory.analysis.summary.CauseSummaryPromptBuilder;
import com.project.assetory.analysis.summary.CauseSummaryResult;
import com.project.assetory.analysis.summary.CauseSummaryService;
import com.project.assetory.e2e.FakeOpenAiServer;
import com.project.assetory.market.config.MarketCloseProperties;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.client.RestClient;
import java.time.Duration;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.spy;
import com.project.assetory.analysis.dart.DartDisclosureCollector;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.Direction;
import com.project.assetory.analysis.domain.SourceType;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.domain.UserMarketEvent;
import com.project.assetory.analysis.evidence.CollectedEvidence;
import com.project.assetory.analysis.evidence.EvidenceTarget;
import com.project.assetory.analysis.exception.EvidenceCollectException;
import com.project.assetory.analysis.naver.NaverNewsCollector;
import com.project.assetory.analysis.repository.EventSourceRepository;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.analysis.service.EvidenceCollectService;
import com.project.assetory.analysis.service.DailyAnalysisService;
import com.project.assetory.analysis.service.EvidenceRetryService;
import com.project.assetory.notification.service.NotificationCreateService;
import com.project.assetory.ops.config.OpsAlertProperties;
import com.project.assetory.ops.service.OpsAlertSender;
import com.project.assetory.ops.service.OpsAlertService;
import com.project.assetory.global.crypto.HashUtil;
import com.project.assetory.market.kis.KisApiClient;
import com.project.assetory.support.IntegrationTestSupport;
import com.project.assetory.user.domain.User;
import com.project.assetory.user.repository.UserRepository;
import io.micrometer.core.instrument.MeterRegistry;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Import;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.bean.override.convention.TestBean;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Function;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.doThrow;

/**
 * PENDING 분석 재시도 1회 실행 (Q-6, ANL-7) — 기존 수집 경로(락 · 판정 · Q-3 · Q-4 · D2)를 그대로 탄다.
 * "지금"을 2046-03-10 12:00(KST)로 고정하고 이 테스트 분석의 created_at을 그 근처로 둔다 — 다른 테스트의 PENDING 행(현재 시각)은
 * 창(24시간) 밖이라 섞이지 않는다. 끝나면 이 테스트 행을 지운다. 가짜 수집기 3개는 EvidenceCollectServiceIntegrationTest 것을 쓴다
 */
@Import(EvidenceCollectServiceIntegrationTest.FakeCollectors.class)
class EvidenceRetryServiceIntegrationTest extends IntegrationTestSupport {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");
    private static final LocalDateTime NOW = LocalDateTime.of(2046, 3, 10, 12, 0);
    private static final LocalDate EVENT_DATE = LocalDate.of(2046, 3, 9);

    @TestBean(name = "clock")
    Clock clock;

    static Clock clock() {
        return Clock.fixed(NOW.atZone(KST).toInstant(), KST);
    }

    @Autowired EvidenceRetryService retryService;
    @MockitoSpyBean EvidenceCollectService evidenceCollectService;
    @Autowired StockEventAnalysisRepository analysisRepository;
    @Autowired EventSourceRepository eventSourceRepository;
    @Autowired UserMarketEventRepository userMarketEventRepository;
    @Autowired UserRepository userRepository;
    @Autowired JdbcTemplate jdbc;
    @Autowired StringRedisTemplate redis;
    @Autowired MeterRegistry meterRegistry;
    // 운영 수집기는 뺀다(목의 supports()는 false). 시장 구분 조회는 null 응답 → 시장 구분 없음
    @MockitoBean DartDisclosureCollector dartDisclosureCollector;
    @MockitoBean NaverNewsCollector naverNewsCollector;
    @MockitoBean KisApiClient kisApiClient;

    @Autowired @Qualifier("disclosureFake") FakeCollector disclosure;
    @Autowired @Qualifier("newsFake") FakeCollector news;
    @Autowired @Qualifier("macroFake") FakeCollector macro;

    @BeforeEach
    void resetFakes() {
        List.of(disclosure, news, macro).forEach(FakeCollector::reset);
    }

    @AfterEach
    void cleanUp() {
        jdbc.update("DELETE FROM event_sources WHERE analysis_id IN (SELECT id FROM stock_event_analyses WHERE created_at >= ?)",
                LocalDateTime.of(2046, 1, 1, 0, 0));
        jdbc.update("DELETE FROM user_market_events WHERE analysis_id IN (SELECT id FROM stock_event_analyses WHERE created_at >= ?)",
                LocalDateTime.of(2046, 1, 1, 0, 0));
        jdbc.update("DELETE FROM stock_event_analyses WHERE created_at >= ?", LocalDateTime.of(2046, 1, 1, 0, 0));
        Set<String> keys = redis.keys("lock:analysis:Q*");
        if (keys != null && !keys.isEmpty()) redis.delete(keys);
    }

    @Test
    @DisplayName("1. 수집기가 모두 실패해 PENDING인 분석 → 다음 실행에서 성공하면 기대 상태(공시 있음 → COLLECTING)")
    void allFailed_thenRetrySucceeds() {
        StockEventAnalysis analysis = pending("6.5", NOW.minusHours(2));
        Function<EvidenceTarget, List<CollectedEvidence>> fail = t -> {
            throw new IllegalStateException("테스트 — 예상 밖 오류");
        };
        disclosure.behavior = fail;
        news.behavior = fail;
        macro.behavior = fail;
        EvidenceRetryService.Result first = retryService.run();
        assertThat(first.stillPending()).isEqualTo(1);
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);

        resetFakes();
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, "d-" + t.ticker()));
        EvidenceRetryService.Result second = retryService.run();

        assertThat(second.targets()).isEqualTo(1);
        assertThat(second.completed()).isEqualTo(1);
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
    }

    @Test
    @DisplayName("2. D2: 공시 실패 + 뉴스 성공 → PENDING(뉴스 저장) → 재시도에서 공시 성공 → COLLECTING, 행 중복 없음 · 건수 = 실제 행 수")
    void disclosureRetry_thenCollecting() {
        StockEventAnalysis analysis = pending("-7.0", NOW.minusHours(1));
        disclosure.behavior = t -> {
            throw new EvidenceCollectException(SourceType.DISCLOSURE, "테스트 — 외부 오류");
        };
        news.behavior = t -> List.of(evidence(SourceType.NEWS, "n-" + t.ticker()));
        retryService.run();
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);

        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, "d-" + t.ticker()));
        retryService.run();

        StockEventAnalysis saved = reload(analysis);
        assertThat(saved.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(eventSourceRepository.countByAnalysisId(analysis.getId())).isEqualTo(2);
        assertThat(saved.getEvidenceCount()).isEqualTo(2);
    }

    @Test
    @DisplayName("3. D2: 재시도에서 공시 0건 성공이면 뉴스만이라 SUMMARY_SKIPPED")
    void disclosureRetry_thenSummarySkipped() {
        StockEventAnalysis analysis = pending("5.5", NOW.minusHours(1));
        disclosure.behavior = t -> {
            throw new EvidenceCollectException(SourceType.DISCLOSURE, "테스트 — 외부 오류");
        };
        news.behavior = t -> List.of(evidence(SourceType.NEWS, "n-" + t.ticker()));
        retryService.run();

        disclosure.behavior = t -> List.of();
        retryService.run();

        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);
        assertThat(reload(analysis).getEvidenceCount()).isEqualTo(1);
    }

    @Test
    @DisplayName("4. 락 사용 중이면 건너뛴다 — 상태 변화 없음, 수집기 호출 0회")
    void lockHeld_skipped() {
        StockEventAnalysis analysis = pending("6.0", NOW.minusHours(1));
        redis.opsForValue().set("lock:analysis:" + analysis.getTicker() + ":" + analysis.getEventDate(), "other-owner");

        EvidenceRetryService.Result result = retryService.run();

        assertThat(result.skippedLocked()).isEqualTo(1);
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);
        assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();
    }

    @Test
    @DisplayName("5. 1건이 예외를 던져도 나머지는 진행한다")
    void oneException_othersProceed() {
        StockEventAnalysis failing = pending("9.0", NOW.minusHours(1));
        StockEventAnalysis ok = pending("6.0", NOW.minusHours(1));
        doThrow(new IllegalStateException("테스트 — 수집 중 예상 밖 오류")).when(evidenceCollectService).collect(failing.getId());

        EvidenceRetryService.Result result = retryService.run();

        assertThat(result.failed()).isEqualTo(1);
        assertThat(result.completed()).isEqualTo(1);
        assertThat(reload(ok).getAnalysisStatus()).isEqualTo(AnalysisStatus.NO_EVIDENCE);
        assertThat(reload(failing).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);
    }

    @Test
    @DisplayName("6. 창(24시간)이 지난 PENDING은 다시 수집하지 않고 FAILED로 종결한다 — 외부 호출 0회, 시도 횟수 0 (작업 2)")
    void outsideWindow_expired() {
        StockEventAnalysis old = pending("9.0", NOW.minusHours(24).minusSeconds(1));

        EvidenceRetryService.Result result = retryService.run();

        assertThat(result.targets()).isZero();
        assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();
        StockEventAnalysis reloaded = reload(old);
        assertThat(reloaded.getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(reloaded.getSummaryAttempts()).isZero();
    }

    @Test
    @DisplayName("6-b. 경계 — 정확히 24시간 전 PENDING은 재시도 대상(>=), 1초 더 지난 PENDING만 만료(<). 만료 행의 updated_at은 지금 시각")
    void expiryBoundary() {
        StockEventAnalysis atBoundary = pending("7.0", NOW.minusHours(24));
        StockEventAnalysis justOutside = pending("8.0", NOW.minusHours(24).minusSeconds(1));
        news.behavior = t -> List.of(evidence(SourceType.NEWS, "n-" + t.ticker()));

        EvidenceRetryService.Result result = retryService.run();

        assertThat(result.targets()).isEqualTo(1);
        assertThat(reload(atBoundary).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);
        assertThat(reload(justOutside).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(jdbc.queryForObject("SELECT updated_at FROM stock_event_analyses WHERE id = ?", java.sql.Timestamp.class,
                justOutside.getId()).toLocalDateTime()).isEqualTo(NOW);
    }

    @org.junit.jupiter.params.ParameterizedTest(name = "[{index}] {0}")
    @org.junit.jupiter.params.provider.EnumSource(value = AnalysisStatus.class, names = "PENDING",
            mode = org.junit.jupiter.params.provider.EnumSource.Mode.EXCLUDE)
    @DisplayName("6-c. PENDING 만료 · 요약 대기 만료 외에는 창이 지나도 바뀌지 않는다 — 창 밖 COLLECTING만 SUMMARY_SKIPPED(작업 7 D3)")
    void expiryOnlyPending(AnalysisStatus status) {
        StockEventAnalysis old = pending("9.5", NOW.minusDays(3));
        jdbc.update("UPDATE stock_event_analyses SET analysis_status = ? WHERE id = ?", status.name(), old.getId());

        retryService.run();

        // 작업 7 D3: 창이 지난 COLLECTING은 재시도 실행 ② 단계(요약 대기 만료)가 SUMMARY_SKIPPED로 종결한다 — 명세 변경
        AnalysisStatus expected = status == AnalysisStatus.COLLECTING ? AnalysisStatus.SUMMARY_SKIPPED : status;
        assertThat(reload(old).getAnalysisStatus()).isEqualTo(expected);
    }

    @Test
    @DisplayName("6-d. 결과 · 로그에 만료 건수 — 실행 전 창 밖 PENDING 수와 같다(다른 테스트가 남긴 행 포함)")
    void expiredCount() {
        pending("6.1", NOW.minusDays(2));
        pending("6.2", NOW.minusDays(5));
        Integer before = jdbc.queryForObject("SELECT COUNT(*) FROM stock_event_analyses WHERE analysis_status = 'PENDING' AND created_at < ?",
                Integer.class, NOW.minusHours(24));

        EvidenceRetryService.Result result = retryService.run();

        assertThat(before).isGreaterThanOrEqualTo(2);
        assertThat(result.expired()).isEqualTo(before);
        assertThat(retryService.run().expired()).isZero();
    }

    @Test
    @DisplayName("6-e. 소급 이벤트만 붙은 PENDING도 같은 규칙으로 만료된다 (결정 6)")
    void backfillOnly_expired() {
        StockEventAnalysis analysis = pending("6.5", NOW.minusHours(30));
        userMarketEventRepository.saveAndFlush(UserMarketEvent.create(newUser(), analysis, Direction.UP, new BigDecimal("5"),
                null, null, null, true));

        retryService.run();

        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(disclosure.calls.get() + news.calls.get() + macro.calls.get()).isZero();
    }

    @Test
    @DisplayName("7. 소급 이벤트만 붙은 과거 날짜 분석도 재시도에서 같은 규칙 — 공시가 있어도 SUMMARY_SKIPPED (Q-4)")
    void backfillOnly_sameRule() {
        StockEventAnalysis analysis = pending("6.5", NOW.minusHours(1));
        userMarketEventRepository.saveAndFlush(UserMarketEvent.create(newUser(), analysis, Direction.UP, new BigDecimal("5"),
                null, null, null, true));
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, "d-" + t.ticker()));

        retryService.run();

        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);
    }

    @Test
    @DisplayName("8. 실행 시간은 batch.step.duration{step=analyze-retry}로 남긴다 (05 §12 이름 재사용)")
    void metric() {
        pending("6.0", NOW.minusHours(1));

        retryService.run();

        assertThat(meterRegistry.find("batch.step.duration").tag("step", "analyze-retry").timer()).isNotNull();
    }

    // ───────── 작업 7 — 요약 대기 만료 · 요약 단계 연결 ─────────

    // 가짜 OpenAI 서버(FAKE-1) — 연결 테스트의 요약 서비스만 여기에 붙인다(컨텍스트 빈은 키 없는 실제 클라이언트, D5)
    private static final String OPENAI_KEY = "fake-only-openai-test-key";
    private static final FakeOpenAiServer OPENAI = new FakeOpenAiServer(OPENAI_KEY);

    @Autowired CauseSummaryPromptBuilder promptBuilder;
    @Autowired LlmOutputGuard outputGuard;
    @Autowired MarketCloseProperties marketCloseProperties;
    @Autowired AnalysisProperties analysisProperties;
    @Autowired TransactionTemplate tx;

    @AfterAll
    static void stopOpenAi() {
        OPENAI.stop();
    }

    @BeforeEach
    void resetSummaryFakes() {
        OPENAI.reset();
        for (String pattern : List.of("ai:quota:*", "ai:budget:*")) {
            Set<String> keys = redis.keys(pattern);
            if (keys != null && !keys.isEmpty()) redis.delete(keys);
        }
    }

    @Test
    @DisplayName("9. 컨텍스트 빈(키 없음) — 수집으로 COLLECTING이 된 분석에 요약 단계는 SKIPPED_NO_KEY만 내고 상태 · 한도가 그대로다")
    void contextBean_summarySkippedNoKey() {
        StockEventAnalysis analysis = pending("6.5", NOW.minusHours(1));
        liveEvent(analysis);
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));

        EvidenceRetryService.Result result = retryService.run();

        assertThat(result.completed()).isEqualTo(1);
        assertThat(result.summaryTargets()).isGreaterThanOrEqualTo(1);
        assertThat(result.summaryOutcomes().keySet()).containsOnly(CauseSummaryResult.Outcome.SKIPPED_NO_KEY);
        assertThat(result.summaryStopped()).isFalse();
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(redis.keys("ai:*")).isEmpty();
    }

    @Test
    @DisplayName("10. 한 번 실행으로 PENDING 수집 → 같은 실행의 요약 단계에서 ANALYZED, 연결 이벤트 summary_provided = true")
    void collectThenSummarizeInSameRun() {
        StockEventAnalysis analysis = pending("-7.5", NOW.minusHours(1));
        UserMarketEvent event = liveEvent(analysis);
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));

        EvidenceRetryService.Result result = connected(analysisProperties).run();

        assertThat(result.completed()).isEqualTo(1);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(reload(analysis).getSummaryAttempts()).isEqualTo(1);
        assertThat(jdbc.queryForObject("SELECT summary_provided FROM user_market_events WHERE id = ?", Boolean.class, event.getId()))
                .isTrue();
        assertThat(OPENAI.requests()).isEqualTo(1);
    }

    @Test
    @DisplayName("10-b. 요약 단계 — 상한 N은 수집과 따로 세고 |변동률| 큰 순으로 고른다, since 이전 COLLECTING은 요약 대기 만료(SUMMARY_SKIPPED)")
    void summaryOrderLimitAndExpiry() {
        StockEventAnalysis small = collecting("6.0", NOW.minusHours(3));
        StockEventAnalysis large = collecting("-8.0", NOW.minusHours(2));
        StockEventAnalysis middle = collecting("7.0", NOW.minusHours(1));
        StockEventAnalysis old = collecting("9.9", NOW.minusHours(25));

        EvidenceRetryService.Result result = connected(withMaxPerRun(2)).run();

        assertThat(result.summaryExpired()).isGreaterThanOrEqualTo(1);
        assertThat(result.summaryTargets()).isEqualTo(2);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(2);
        assertThat(reload(large).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(reload(middle).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(reload(small).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(reload(old).getAnalysisStatus()).isEqualTo(AnalysisStatus.SUMMARY_SKIPPED);
        assertThat(reload(old).getSummaryAttempts()).isZero();
        assertThat(OPENAI.requests()).isEqualTo(2);
    }

    @Test
    @DisplayName("10-c. 요약 1건이 예외를 던져도 다음 건은 처리된다 — 예외 건수로 센다")
    void summaryExceptionContinues() {
        StockEventAnalysis broken = collecting("-9.0", NOW.minusHours(2));
        StockEventAnalysis fine = collecting("6.0", NOW.minusHours(1));
        CauseSummaryService summary = spy(summaryService(analysisProperties));
        doThrow(new IllegalStateException("테스트 — 예상 밖 오류")).when(summary).summarize(eq(broken.getId()));

        EvidenceRetryService.Result result = connected(analysisProperties, summary).run();

        assertThat(result.summaryExceptions()).isEqualTo(1);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);
        assertThat(reload(fine).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(reload(broken).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
    }

    @Test
    @ExtendWith(OutputCaptureExtension.class)
    @DisplayName("10-d. 재시도하지 않는 오류(401) — 첫 건만 FAILED(시도 +1), 남은 대상은 호출되지 않고 상태 · 시도 그대로, ERROR 로그에 오류 유형만")
    void nonRetryableStopsSummary(CapturedOutput output) {
        StockEventAnalysis first = collecting("-9.0", NOW.minusHours(2));
        StockEventAnalysis second = collecting("6.0", NOW.minusHours(1));
        OPENAI.fail(first.getStockName(), FakeOpenAiServer.Mode.UNAUTHORIZED);
        OPENAI.respond(second.getStockName(), "등록 문장입니다.");

        EvidenceRetryService.Result result = connected(analysisProperties).run();

        assertThat(result.summaryStopped()).isTrue();
        assertThat(result.summaryOutcomes()).containsOnlyKeys(CauseSummaryResult.Outcome.FAILED);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.FAILED)).isEqualTo(1);
        assertThat(reload(first).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(reload(first).getSummaryAttempts()).isEqualTo(1);
        assertThat(reload(second).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(reload(second).getSummaryAttempts()).isZero();
        assertThat(OPENAI.requests(second.getStockName())).isZero();
        assertThat(output.getOut()).contains("이번 실행의 요약을 멈춘다 errorType=" + OpenAiErrorType.AUTH)
                .doesNotContain(OPENAI_KEY);
    }

    @Test
    @DisplayName("10-e. 결과 — 단계별 건수: 수집 1(공시 없음 → NO_EVIDENCE라 요약 대상 아님) · 요약 대상 1 · 결과별")
    void resultCounts() {
        pending("6.5", NOW.minusHours(1));
        collecting("7.0", NOW.minusHours(1));

        EvidenceRetryService.Result result = connected(analysisProperties).run();

        assertThat(result.targets()).isEqualTo(1);
        assertThat(result.completed()).isEqualTo(1);
        assertThat(result.summaryTargets()).isEqualTo(1);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);
        assertThat(result.summaryExceptions()).isZero();
        assertThat(result.summaryStopped()).isFalse();
    }

    // ───────── 작업 14 Phase 1 — BAT-1 그날 분석 단계 (DailyAnalysisService) ─────────

    private static final LocalDate EARLIER_DATE = EVENT_DATE.minusDays(3);

    @Test
    @DisplayName("11. BAT-1: 그날 PENDING → 같은 실행에서 수집 · 요약까지 ANALYZED(summary_provided = true), 이전 날짜 PENDING은 건드리지 않는다")
    void bat1_finalizesThatDayOnly() {
        StockEventAnalysis today = livePending(EVENT_DATE, "-7.5");
        StockEventAnalysis earlier = livePending(EARLIER_DATE, "9.0");
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));

        DailyAnalysisService.Result result = daily(analysisProperties).run(EVENT_DATE);

        assertThat(result.targets()).isEqualTo(1);
        assertThat(result.completed()).isEqualTo(1);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);
        assertThat(reload(today).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(jdbc.queryForObject("SELECT summary_provided FROM user_market_events WHERE analysis_id = ?", Boolean.class,
                today.getId())).isTrue();
        assertThat(reload(earlier).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);
        assertThat(disclosure.calls.get()).isEqualTo(1);
        assertThat(OPENAI.requests(earlier.getStockName())).isZero();
        assertThat(meterRegistry.find("batch.step.duration").tag("step", "analyze").timer()).isNotNull();
    }

    @Test
    @DisplayName("11-b. BAT-1: 처리 순서는 AI-6 우선순위(|변동률| 큰 순), 상한 max-per-run을 넘는 건은 PENDING으로 남아 재시도 실행이 맡는다")
    void bat1_priorityOrderAndLimit() {
        StockEventAnalysis small = livePending(EVENT_DATE, "5.5");
        StockEventAnalysis large = livePending(EVENT_DATE, "-9.5");
        StockEventAnalysis middle = livePending(EVENT_DATE, "7.0");
        List<String> order = new java.util.concurrent.CopyOnWriteArrayList<>();
        disclosure.behavior = t -> {
            order.add(t.ticker());
            return List.of(evidence(SourceType.DISCLOSURE, receiptNo()));
        };

        DailyAnalysisService.Result result = daily(withMaxPerRun(2)).run(EVENT_DATE);

        assertThat(order).containsExactly(large.getTicker(), middle.getTicker());
        assertThat(result.targets()).isEqualTo(2);
        assertThat(reload(large).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(reload(middle).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(reload(small).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);
    }

    @Test
    @DisplayName("11-c. BAT-1: 수집 1건 예외 · 요약 1건 예외는 그 건만 — 다른 건은 끝까지 처리되고 예외 건수로 센다")
    void bat1_failureIsolated() {
        StockEventAnalysis brokenCollect = livePending(EVENT_DATE, "-9.0");
        StockEventAnalysis brokenSummary = livePending(EVENT_DATE, "8.0");
        StockEventAnalysis fine = livePending(EVENT_DATE, "6.0");
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));
        doThrow(new IllegalStateException("테스트 — 예상 밖 오류")).when(evidenceCollectService).collect(eq(brokenCollect.getId()));
        CauseSummaryService summary = spy(summaryService(analysisProperties));
        doThrow(new IllegalStateException("테스트 — 예상 밖 오류")).when(summary).summarize(eq(brokenSummary.getId()));

        DailyAnalysisService.Result result = daily(analysisProperties, summary).run(EVENT_DATE);

        assertThat(result.failed()).isEqualTo(1);
        assertThat(result.completed()).isEqualTo(2);
        assertThat(result.summaryExceptions()).isEqualTo(1);
        assertThat(result.summaryCount(CauseSummaryResult.Outcome.SUMMARIZED)).isEqualTo(1);
        assertThat(reload(brokenCollect).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);
        assertThat(reload(brokenSummary).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(reload(fine).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
    }

    @Test
    @DisplayName("11-d. BAT-1: 재시도하지 않는 요약 오류(401)면 그 건만 FAILED, 남은 요약은 호출하지 않고 COLLECTING으로 둔다")
    void bat1_nonRetryableStopsSummary() {
        StockEventAnalysis first = livePending(EVENT_DATE, "-9.0");
        StockEventAnalysis second = livePending(EVENT_DATE, "6.0");
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));
        OPENAI.fail(first.getStockName(), FakeOpenAiServer.Mode.UNAUTHORIZED);
        OPENAI.respond(second.getStockName(), "등록 문장입니다.");

        DailyAnalysisService.Result result = daily(analysisProperties).run(EVENT_DATE);

        assertThat(result.summaryStopped()).isTrue();
        assertThat(result.summaryOutcomes()).containsOnlyKeys(CauseSummaryResult.Outcome.FAILED);
        assertThat(reload(first).getAnalysisStatus()).isEqualTo(AnalysisStatus.FAILED);
        assertThat(reload(second).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(OPENAI.requests(second.getStockName())).isZero();
    }

    @Test
    @DisplayName("11-e. BAT-1: 락 사용 중인 분석은 건너뛴다 — 상태 그대로 · 수집기 호출 없음, 다른 건은 처리")
    void bat1_lockHeldSkipped() {
        StockEventAnalysis locked = livePending(EVENT_DATE, "-9.0");
        StockEventAnalysis fine = livePending(EVENT_DATE, "6.0");
        redis.opsForValue().set("lock:analysis:" + locked.getTicker() + ":" + locked.getEventDate(), "other-owner");
        List<String> collected = new java.util.concurrent.CopyOnWriteArrayList<>();
        disclosure.behavior = t -> {
            collected.add(t.ticker());
            return List.of(evidence(SourceType.DISCLOSURE, receiptNo()));
        };

        DailyAnalysisService.Result result = daily(analysisProperties).run(EVENT_DATE);

        assertThat(result.skippedLocked()).isEqualTo(1);
        assertThat(collected).containsExactly(fine.getTicker());
        assertThat(reload(locked).getAnalysisStatus()).isEqualTo(AnalysisStatus.PENDING);
        assertThat(reload(fine).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
    }

    @Test
    @DisplayName("11-f. BAT-1: 컨텍스트 빈(키 없음) — 그날 대상이 없으면 0건, 요약은 SKIPPED_NO_KEY만 내고 COLLECTING 유지")
    void bat1_contextBean() {
        assertThat(dailyAnalysisService.run(EVENT_DATE.plusDays(30)).targets()).isZero();

        StockEventAnalysis analysis = livePending(EVENT_DATE, "6.5");
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));

        DailyAnalysisService.Result result = dailyAnalysisService.run(EVENT_DATE);

        assertThat(result.completed()).isEqualTo(1);
        assertThat(result.summaryOutcomes().keySet()).containsOnly(CauseSummaryResult.Outcome.SKIPPED_NO_KEY);
        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
    }

    @Test
    @DisplayName("12. 재시도 ⑤ 알림 생성(작업 14) — 같은 실행에서 요약까지 끝난 이벤트에 개별 알림 1건, 결과 · 이벤트 notify_status에 반영")
    void retryStep5_createsNotification() {
        StockEventAnalysis analysis = pending("-7.5", NOW.minusHours(1));
        UserMarketEvent event = liveEvent(analysis);
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));

        EvidenceRetryService.Result result = connected(analysisProperties).run();

        assertThat(reload(analysis).getAnalysisStatus()).isEqualTo(AnalysisStatus.ANALYZED);
        assertThat(result.notifications()).isNotNull();
        assertThat(result.notifications().individual()).isGreaterThanOrEqualTo(1);
        assertThat(jdbc.queryForObject("SELECT notify_status FROM user_market_events WHERE id = ?", String.class, event.getId()))
                .isEqualTo("INDIVIDUAL");
        Map<String, Object> row = jdbc.queryForMap("SELECT action_type, action_url, status, body FROM notifications WHERE user_id = ?",
                event.getUser().getId());
        assertThat(row).containsEntry("action_type", "VIEW_ANALYSIS").containsEntry("status", "SENT")
                .containsEntry("action_url", "/analysis/" + analysis.getTicker() + "/" + EVENT_DATE)
                .containsEntry("body", "관련 근거 확인 — 같은 시점의 공시와 원인 후보 요약을 확인해보세요");
    }

    @Autowired DailyAnalysisService dailyAnalysisService;

    // ───────── 작업 14 Phase 5 — 운영 알림 연결 (전송은 기록용 가짜, 억제 상태는 테스트마다 새로) ─────────

    /** 테스트 전용 — 보낸 운영 알림 문구를 모은다 */
    static final class RecordingOpsSender implements OpsAlertSender {
        final List<String> sent = new java.util.concurrent.CopyOnWriteArrayList<>();

        @Override
        public boolean isEnabled() {
            return true;
        }

        @Override
        public boolean send(String content) {
            sent.add(content);
            return true;
        }
    }

    private RecordingOpsSender opsSender = new RecordingOpsSender();
    private OpsAlertService ops = newOps();

    private OpsAlertService newOps() {
        opsSender = new RecordingOpsSender();
        return new OpsAlertService(opsSender, new OpsAlertProperties(
                new OpsAlertProperties.Discord("", Duration.ofSeconds(1), Duration.ofSeconds(1)), Duration.ofHours(1), 3), clock());
    }

    @BeforeEach
    void resetOps() {
        ops = newOps();
    }

    @Test
    @DisplayName("13. 운영 알림 — 재시도 실행이 재시도하지 않는 요약 오류(401)로 멈추면 1건(오류 유형만, 종목 · 사용자 없음)")
    void ops_retryStopped() {
        StockEventAnalysis first = collecting("-9.0", NOW.minusHours(2));
        OPENAI.fail(first.getStockName(), FakeOpenAiServer.Mode.UNAUTHORIZED);

        connected(analysisProperties).run();

        assertThat(opsSender.sent).hasSize(1);
        assertThat(opsSender.sent.get(0)).startsWith("[Assetory 운영] 요약 실행 중단 — 재시도 실행 — errorType=AUTH")
                .doesNotContain(first.getTicker()).doesNotContain(first.getStockName()).doesNotContain(OPENAI_KEY);
    }

    @Test
    @DisplayName("13-b. 운영 알림 — 공시 수집기가 재시도 실행 3회 연속 실패하면 외부 API 장애 1건(2회까지는 0건), 4회째는 억제")
    void ops_consecutiveDartFailures() {
        pending("6.5", NOW.minusHours(1));
        disclosure.behavior = t -> {
            throw new EvidenceCollectException(SourceType.DISCLOSURE, "테스트 — 외부 오류");
        };
        EvidenceRetryService service = connected(analysisProperties);

        service.run();
        service.run();
        assertThat(opsSender.sent).isEmpty();
        service.run();
        service.run();

        assertThat(opsSender.sent).hasSize(1);
        assertThat(opsSender.sent.get(0)).startsWith("[Assetory 운영] 외부 API 장애 — DART 수집 오류 3회 실행 연속");
    }

    @Test
    @DisplayName("13-c. 운영 알림 — LLM 전역 예산이 소진돼 요약을 건너뛰면 1건(재시도 실행 · BAT-1 모두)")
    void ops_budgetExhausted() {
        collecting("7.0", NOW.minusHours(1));
        redis.opsForValue().set("ai:budget:global:20460310", "999999");

        connected(analysisProperties).run();

        assertThat(opsSender.sent).containsExactly(
                "[Assetory 운영] LLM 전역 예산 소진 — 재시도 실행 — 요약 건너뜀 1건 (2046-03-10 12:00 KST)");

        ops = newOps();
        livePending(EVENT_DATE, "-8.0");
        disclosure.behavior = t -> List.of(evidence(SourceType.DISCLOSURE, receiptNo()));
        daily(analysisProperties).run(EVENT_DATE);

        assertThat(opsSender.sent).hasSize(1);
        assertThat(opsSender.sent.get(0)).startsWith("[Assetory 운영] LLM 전역 예산 소진 — 일일 배치 그날 분석 — 요약 건너뜀");
    }
    @Autowired NotificationCreateService notificationCreateService;

    private DailyAnalysisService daily(AnalysisProperties properties) {
        return daily(properties, summaryService(properties));
    }

    private DailyAnalysisService daily(AnalysisProperties properties, CauseSummaryService summary) {
        return new DailyAnalysisService(analysisRepository, evidenceCollectService, properties, meterRegistry, summary, ops);
    }

    /** 테스트 전용 그날 PENDING 분석 + 실시간 이벤트 1건 — 배치가 방금 만든 것처럼 created_at = 지금, 종목명은 가짜 OpenAI 매칭용으로 매번 새로 */
    private StockEventAnalysis livePending(LocalDate eventDate, String changeRate) {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 5).toUpperCase();
        StockEventAnalysis saved = analysisRepository.saveAndFlush(
                StockEventAnalysis.create("Q" + suffix, "그날분석" + suffix, eventDate, new BigDecimal(changeRate)));
        jdbc.update("UPDATE stock_event_analyses SET created_at = ? WHERE id = ?", NOW.minusMinutes(5), saved.getId());
        liveEvent(saved);
        return saved;
    }

    // 요약 서비스만 가짜 OpenAI에 붙인 재시도 실행 — 수집 서비스 · 저장소 · Redis · 시계는 이 테스트 컨텍스트 것(D5)
    private EvidenceRetryService connected(AnalysisProperties properties) {
        return connected(properties, summaryService(properties));
    }

    private EvidenceRetryService connected(AnalysisProperties properties, CauseSummaryService summary) {
        return new EvidenceRetryService(analysisRepository, evidenceCollectService, properties, meterRegistry, clock, tx, summary,
                notificationCreateService, ops);
    }

    private CauseSummaryService summaryService(AnalysisProperties properties) {
        SimpleMeterRegistry registry = new SimpleMeterRegistry();
        OpenAiProperties openAi = new OpenAiProperties(OPENAI.baseUrl(), OPENAI_KEY, "fake-only-model", 300, null,
                Duration.ofSeconds(2), Duration.ofSeconds(5));
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(openAi.connectTimeout());
        factory.setReadTimeout(openAi.readTimeout());
        OpenAiApiClient client = new OpenAiApiClient(RestClient.builder().baseUrl(openAi.baseUrl()).requestFactory(factory).build(),
                openAi, new OpenAiMetrics(registry));
        LlmQuotaService quota = new LlmQuotaService(redis, new LlmQuotaProperties(10, 200, 3000), clock, registry);
        return new CauseSummaryService(analysisRepository, eventSourceRepository, userMarketEventRepository, promptBuilder, client, openAi,
                outputGuard, new OutputGuardMetrics(registry), quota, marketCloseProperties, properties, redis, tx, clock);
    }

    private AnalysisProperties withMaxPerRun(int maxPerRun) {
        AnalysisProperties.Retry r = analysisProperties.retry();
        return new AnalysisProperties(analysisProperties.marketMove(), analysisProperties.backfillCollectMax(),
                new AnalysisProperties.Retry(r.enabled(), r.cron(), r.window(), maxPerRun), analysisProperties.pastEventsMax(),
                analysisProperties.summary());
    }

    /** 테스트 전용 COLLECTING 분석 — 이벤트 날짜 접수 공시 1건 + 실시간 이벤트 1건, 종목명은 가짜 OpenAI 매칭용으로 매번 새로 */
    private StockEventAnalysis collecting(String changeRate, LocalDateTime createdAt) {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 5).toUpperCase();
        StockEventAnalysis saved = analysisRepository.saveAndFlush(
                StockEventAnalysis.create("Q" + suffix, "재시도요약" + suffix, EVENT_DATE, new BigDecimal(changeRate)));
        String receipt = receiptNo();
        tx.executeWithoutResult(s -> eventSourceRepository.insertIfAbsent(saved.getId(), "DISCLOSURE", "테스트 근거 " + receipt, "DART",
                null, "https://example.com/" + receipt, null, null, receipt, NOW));
        jdbc.update("UPDATE stock_event_analyses SET created_at = ?, analysis_status = 'COLLECTING', evidence_count = 1 WHERE id = ?",
                createdAt, saved.getId());
        liveEvent(saved);
        return saved;
    }

    private UserMarketEvent liveEvent(StockEventAnalysis analysis) {
        StockEventAnalysis managed = analysisRepository.findById(analysis.getId()).orElseThrow();
        return userMarketEventRepository.saveAndFlush(UserMarketEvent.create(newUser(), managed, Direction.of(managed.getChangeRate()),
                new BigDecimal("5"), new BigDecimal("-1000.00"), new BigDecimal("1.00"), new BigDecimal("1.0000"), false));
    }

    // 테스트 전용 DART 접수번호 — 이벤트 날짜(2046-03-09) + 6자리(요약 입력 "같은 날 접수")
    private static String receiptNo() {
        return "20460309" + String.format("%06d", Math.floorMod(UUID.randomUUID().getLeastSignificantBits(), 1_000_000L));
    }

    // ───────── 보조 ─────────

    /** 테스트 전용 PENDING 분석 — 종목코드는 매번 새로, created_at은 JDBC로 고정 시각 근처에 둔다 */
    private StockEventAnalysis pending(String changeRate, LocalDateTime createdAt) {
        String ticker = "Q" + UUID.randomUUID().toString().replace("-", "").substring(0, 5).toUpperCase();
        StockEventAnalysis saved = analysisRepository.saveAndFlush(
                StockEventAnalysis.create(ticker, "테스트 종목", EVENT_DATE, new BigDecimal(changeRate)));
        jdbc.update("UPDATE stock_event_analyses SET created_at = ? WHERE id = ?", createdAt, saved.getId());
        return saved;
    }

    private StockEventAnalysis reload(StockEventAnalysis analysis) {
        return analysisRepository.findById(analysis.getId()).orElseThrow();
    }

    private User newUser() {
        String email = uniqueEmail();
        return userRepository.save(User.create(email, HashUtil.sha256Base64(email), "dummy-hash", "테스터", "2026-10"));
    }

    private static CollectedEvidence evidence(SourceType type, String externalId) {
        return new CollectedEvidence(type, "테스트 근거 " + externalId, type == SourceType.DISCLOSURE ? "DART" : "테스트 출처",
                type == SourceType.DISCLOSURE ? null : NOW.minusDays(1),
                "https://example.com/" + Math.abs(externalId.hashCode()), null, null, externalId);
    }
}
