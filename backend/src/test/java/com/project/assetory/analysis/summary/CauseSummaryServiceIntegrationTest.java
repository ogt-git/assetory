package com.project.assetory.analysis.summary;

import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardMetrics;
import com.project.assetory.ai.openai.OpenAiApiClient;
import com.project.assetory.ai.openai.OpenAiErrorType;
import com.project.assetory.ai.openai.OpenAiMetrics;
import com.project.assetory.ai.openai.OpenAiProperties;
import com.project.assetory.ai.quota.LlmQuotaProperties;
import com.project.assetory.ai.quota.LlmQuotaService;
import com.project.assetory.analysis.config.AnalysisProperties;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.Direction;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.domain.UserMarketEvent;
import com.project.assetory.analysis.repository.EventSourceRepository;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.analysis.service.EvidenceCollectResult;
import com.project.assetory.analysis.service.EvidenceCollectService;
import com.project.assetory.analysis.summary.CauseSummaryResult.Outcome;
import com.project.assetory.e2e.FakeOpenAiServer;
import com.project.assetory.global.crypto.HashUtil;
import com.project.assetory.market.config.MarketCloseProperties;
import com.project.assetory.support.IntegrationTestSupport;
import com.project.assetory.user.domain.User;
import com.project.assetory.user.repository.UserRepository;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 원인 요약 서비스 1건 흐름 (작업 7 Phase 2, D1 ~ D9) — 실제 DB · Redis · 조립기 · 검사기 · 상한 + 가짜 OpenAI 서버.
 * 서비스는 테스트 안에서 직접 만든다(D5 — 컨텍스트의 클라이언트는 키가 없다. @MockitoBean · @TestPropertySource로 새 컨텍스트를 만들지 않는다).
 * 종목명은 테스트마다 새로 만들어 가짜 서버 등록과 매칭한다. 계정 · 종목 · 공시 · 요약 문장 · 키는 모두 테스트 전용 더미 값이다
 */
class CauseSummaryServiceIntegrationTest extends IntegrationTestSupport {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");
    private static final LocalDate D = LocalDate.of(2026, 11, 27);
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 11, 27, 18, 0);
    private static final String KEY = "fake-only-openai-test-key";
    private static final FakeOpenAiServer OPENAI = new FakeOpenAiServer(KEY);

    @Autowired StockEventAnalysisRepository analysisRepository;
    @Autowired EventSourceRepository eventSourceRepository;
    @Autowired UserMarketEventRepository eventRepository;
    @Autowired UserRepository userRepository;
    @Autowired CauseSummaryPromptBuilder promptBuilder;
    @Autowired LlmOutputGuard outputGuard;
    @Autowired MarketCloseProperties marketCloseProperties;
    @Autowired AnalysisProperties analysisProperties;
    @Autowired EvidenceCollectService evidenceCollectService;
    @Autowired StringRedisTemplate redis;
    @Autowired TransactionTemplate tx;
    @Autowired JdbcTemplate jdbc;

    private SimpleMeterRegistry registry;
    private CauseSummaryService service;

    @AfterAll
    static void stopServer() {
        OPENAI.stop();
    }

    @BeforeEach
    void setUp() {
        OPENAI.reset();
        for (String pattern : List.of("ai:quota:*", "ai:budget:*")) {
            Set<String> keys = redis.keys(pattern);
            if (keys != null && !keys.isEmpty()) {
                redis.delete(keys);
            }
        }
        registry = new SimpleMeterRegistry();
        service = service(KEY, Duration.ofSeconds(5));
    }

    private CauseSummaryService service(String apiKey, Duration readTimeout) {
        OpenAiProperties props = new OpenAiProperties(OPENAI.baseUrl(), apiKey, "fake-only-model", 300, null,
                Duration.ofSeconds(2), readTimeout);
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(props.connectTimeout());
        factory.setReadTimeout(props.readTimeout());
        OpenAiApiClient client = new OpenAiApiClient(RestClient.builder().baseUrl(props.baseUrl()).requestFactory(factory).build(),
                props, new OpenAiMetrics(registry));
        Clock clock = Clock.fixed(NOW.atZone(KST).toInstant(), KST);
        LlmQuotaService quota = new LlmQuotaService(redis, new LlmQuotaProperties(10, 200, 3000), clock, registry);
        return new CauseSummaryService(analysisRepository, eventSourceRepository, eventRepository, promptBuilder, client, props,
                outputGuard, new OutputGuardMetrics(registry), quota, marketCloseProperties, analysisProperties, redis, tx, clock);
    }

    // ───────── 정상 ─────────

    @Nested
    @DisplayName("정상")
    class Normal {

        @Test
        @DisplayName("COLLECTING → ANALYZED — 요약 · 토큰 · analyzed_at 저장, 시도 1, 연결 이벤트 전체(소급 포함) summary_provided, 첫 후보 1명만 차감, 호출 1회")
        void collectingToAnalyzed() {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            User first = liveUser(f);
            User second = liveUser(f);
            UserMarketEvent backfill = backfilledEvent(f);

            CauseSummaryResult result = service.summarize(f.id());

            assertThat(result.outcome()).isEqualTo(Outcome.SUMMARIZED);
            assertThat(result.status()).isEqualTo(AnalysisStatus.ANALYZED);
            Row row = row(f);
            assertThat(row.status()).isEqualTo("ANALYZED");
            assertThat(row.summary()).isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);
            assertThat(row.promptTokens()).isPositive();
            assertThat(row.completionTokens()).isPositive();
            assertThat(row.analyzedAt()).isEqualTo(NOW);
            assertThat(row.attempts()).isEqualTo(1);
            assertThat(eventProvided(f)).containsOnly(true).hasSize(3);
            assertThat(backfill.getId()).isNotNull();
            assertThat(quotaOf(first)).isEqualTo("1");
            assertThat(quotaOf(second)).isNull();
            assertThat(budgetDay()).isEqualTo("1");
            // 등록하지 않은 종목(기본 문장)이라 종목별 수가 아니라 전체 수로 본다 — 가짜 서버는 등록 종목만 따로 센다
            assertThat(OPENAI.requests()).isEqualTo(1);
        }

        @Test
        @DisplayName("FAILED 재시도 정상 — 시도 1 → ANALYZED(시도 2)")
        void failedRetryToAnalyzed() {
            Fixture f = fixture(AnalysisStatus.FAILED, 1);
            liveUser(f);

            assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.SUMMARIZED);
            assertThat(row(f).status()).isEqualTo("ANALYZED");
            assertThat(row(f).attempts()).isEqualTo(2);
        }

        @Test
        @DisplayName("이미 ANALYZED — 호출 0 · 차감 0")
        void already() {
            Fixture f = fixture(AnalysisStatus.ANALYZED, 1);
            User user = liveUser(f);

            assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.ALREADY);
            assertThat(OPENAI.requests()).isZero();
            assertThat(quotaOf(user)).isNull();
        }

        @Test
        @DisplayName("대상이 아닌 상태(PENDING · 시도 상한 FAILED · 시도 0 FAILED)는 NOT_TARGET — 호출 0")
        void notTarget() {
            Fixture pending = fixture(AnalysisStatus.PENDING, 0);
            Fixture exhausted = fixture(AnalysisStatus.FAILED, 3);
            Fixture expired = fixture(AnalysisStatus.FAILED, 0);
            List.of(pending, exhausted, expired).forEach(CauseSummaryServiceIntegrationTest.this::liveUser);

            assertThat(service.summarize(pending.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);
            assertThat(service.summarize(exhausted.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);
            assertThat(service.summarize(expired.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);
            assertThat(service.summarize(-1L).outcome()).isEqualTo(Outcome.NOT_TARGET);
            assertThat(OPENAI.requests()).isZero();
        }
    }

    // ───────── 요약하지 않음 ─────────

    @Nested
    @DisplayName("요약하지 않음 — COLLECTING이면 SUMMARY_SKIPPED, FAILED면 그대로(D1 · D2 · D7)")
    class Skips {

        @Test
        @DisplayName("키 없음 — 상태 · 한도 그대로, 호출 0(D1)")
        void noKey() {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            User user = liveUser(f);

            CauseSummaryResult result = service("", Duration.ofSeconds(5)).summarize(f.id());

            assertThat(result.outcome()).isEqualTo(Outcome.SKIPPED_NO_KEY);
            assertThat(row(f).status()).isEqualTo("COLLECTING");
            assertThat(quotaOf(user)).isNull();
            assertThat(budgetDay()).isNull();
            assertThat(OPENAI.requests()).isZero();
        }

        @Test
        @DisplayName("입력 없음(공시가 모두 D+1) — COLLECTING → SUMMARY_SKIPPED, FAILED → 그대로(시도 그대로), 호출 0")
        void noInput() {
            Fixture collecting = fixture(AnalysisStatus.COLLECTING, 0, D.plusDays(1));
            Fixture failed = fixture(AnalysisStatus.FAILED, 1, D.plusDays(1));
            liveUser(collecting);
            liveUser(failed);

            assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_INPUT);
            assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_INPUT);
            assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");
            assertThat(row(failed).status()).isEqualTo("FAILED");
            assertThat(row(failed).attempts()).isEqualTo(1);
            assertThat(OPENAI.requests()).isZero();
        }

        @Test
        @DisplayName("후보 0명(전부 소급) — COLLECTING → SUMMARY_SKIPPED, FAILED → 그대로, 상한 키를 건드리지 않는다")
        void noCandidate() {
            Fixture collecting = fixture(AnalysisStatus.COLLECTING, 0);
            Fixture failed = fixture(AnalysisStatus.FAILED, 1);
            backfilledEvent(collecting);
            backfilledEvent(failed);

            assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_CANDIDATE);
            assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_NO_CANDIDATE);
            assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");
            assertThat(row(failed).status()).isEqualTo("FAILED");
            assertThat(redis.keys("ai:*")).isEmpty();
            assertThat(OPENAI.requests()).isZero();
        }

        @Test
        @DisplayName("사용자 한도 초과 — COLLECTING → SUMMARY_SKIPPED, FAILED → 그대로(시도 그대로), 호출 0")
        void userQuota() {
            Fixture collecting = fixture(AnalysisStatus.COLLECTING, 0);
            Fixture failed = fixture(AnalysisStatus.FAILED, 2);
            User u1 = liveUser(collecting);
            User u2 = liveUser(failed);
            redis.opsForValue().set(quotaKey(u1), "10");
            redis.opsForValue().set(quotaKey(u2), "10");

            assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_QUOTA);
            assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_QUOTA);
            assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");
            assertThat(row(failed).status()).isEqualTo("FAILED");
            assertThat(row(failed).attempts()).isEqualTo(2);
            assertThat(OPENAI.requests()).isZero();
        }

        @Test
        @DisplayName("전역 예산 초과 — COLLECTING → SUMMARY_SKIPPED(SKIPPED_BUDGET), FAILED → 그대로, 호출 0")
        void globalBudget() {
            Fixture collecting = fixture(AnalysisStatus.COLLECTING, 0);
            Fixture failed = fixture(AnalysisStatus.FAILED, 1);
            liveUser(collecting);
            liveUser(failed);
            redis.opsForValue().set("ai:budget:global:20261127", "200");

            assertThat(service.summarize(collecting.id()).outcome()).isEqualTo(Outcome.SKIPPED_BUDGET);
            assertThat(service.summarize(failed.id()).outcome()).isEqualTo(Outcome.SKIPPED_BUDGET);
            assertThat(row(collecting).status()).isEqualTo("SUMMARY_SKIPPED");
            assertThat(row(failed).status()).isEqualTo("FAILED");
            assertThat(row(failed).attempts()).isEqualTo(1);
            assertThat(OPENAI.requests()).isZero();
        }
    }

    // ───────── 실패 ─────────

    @Nested
    @DisplayName("실패 · 검사 탈락 (D4)")
    class Failures {

        @Test
        @DisplayName("500 → FAILED(시도 1, 재시도 대상 · 중단 신호 없음). 3회 실패하면 재시도 대상에서 빠진다")
        void serverErrorThreeTimes() {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            liveUser(f);
            OPENAI.fail(f.stockName(), FakeOpenAiServer.Mode.SERVER_ERROR);

            CauseSummaryResult first = service.summarize(f.id());
            assertThat(first.outcome()).isEqualTo(Outcome.FAILED);
            assertThat(first.errorType()).isEqualTo(OpenAiErrorType.SERVER_ERROR);
            assertThat(first.stopsRun()).isFalse();
            assertThat(row(f).status()).isEqualTo("FAILED");
            assertThat(row(f).attempts()).isEqualTo(1);
            assertThat(row(f).summary()).isNull();

            service.summarize(f.id());
            service.summarize(f.id());
            assertThat(row(f).attempts()).isEqualTo(3);
            assertThat(reload(f).isSummaryRetryable(analysisProperties.summary().maxAttempts())).isFalse();
            assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.NOT_TARGET);
            assertThat(OPENAI.requests(f.stockName())).isEqualTo(3);
        }

        @Test
        @DisplayName("재시도하지 않는 오류(401) → FAILED(시도 +1), 결과에 중단 신호")
        void nonRetryableStopsRun() {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            liveUser(f);
            OPENAI.fail(f.stockName(), FakeOpenAiServer.Mode.UNAUTHORIZED);

            CauseSummaryResult result = service.summarize(f.id());

            assertThat(result.outcome()).isEqualTo(Outcome.FAILED);
            assertThat(result.errorType()).isEqualTo(OpenAiErrorType.AUTH);
            assertThat(result.stopsRun()).isTrue();
            assertThat(row(f).status()).isEqualTo("FAILED");
            assertThat(row(f).attempts()).isEqualTo(1);
        }

        @Test
        @DisplayName("검사 탈락(금지 표현) → FAILED, 토큰 기록, llm.output.rejected +1, 요약 미저장, summary_provided 그대로")
        void rejected() {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            liveUser(f);
            OPENAI.respond(f.stockName(), "공시 때문에 하락했습니다.");

            CauseSummaryResult result = service.summarize(f.id());

            assertThat(result.outcome()).isEqualTo(Outcome.REJECTED);
            assertThat(result.stopsRun()).isFalse();
            Row row = row(f);
            assertThat(row.status()).isEqualTo("FAILED");
            assertThat(row.attempts()).isEqualTo(1);
            assertThat(row.summary()).isNull();
            assertThat(row.promptTokens()).isPositive();
            assertThat(row.completionTokens()).isPositive();
            assertThat(row.analyzedAt()).isNull();
            Counter rejected = registry.find("llm.output.rejected").tag("purpose", "cause").tag("rule", "causal").counter();
            assertThat(rejected).isNotNull();
            assertThat(rejected.count()).isEqualTo(1);
            assertThat(eventProvided(f)).containsOnly(false);
        }
    }

    // ───────── 락 · 동시성 ─────────

    @Nested
    @DisplayName("락 · 동시성 (D9 · Q-8)")
    class Concurrency {

        @Test
        @DisplayName("락 경합 — 테스트가 먼저 수집과 같은 키로 락을 잡으면 SKIPPED_LOCKED, 상태 · 한도 그대로, 호출 0, 테스트의 락은 지워지지 않는다")
        void lockHeld() {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            User user = liveUser(f);
            String lockKey = "lock:analysis:" + f.ticker() + ":" + D;
            redis.opsForValue().set(lockKey, "test-only-token", Duration.ofMinutes(1));
            try {
                assertThat(service.summarize(f.id()).outcome()).isEqualTo(Outcome.SKIPPED_LOCKED);
                assertThat(row(f).status()).isEqualTo("COLLECTING");
                assertThat(quotaOf(user)).isNull();
                assertThat(OPENAI.requests()).isZero();
                assertThat(redis.opsForValue().get(lockKey)).isEqualTo("test-only-token");
            } finally {
                redis.delete(lockKey);
            }
        }

        @Test
        @DisplayName("요약이 락을 잡은 동안에는 수집도 같은 키에 막힌다(SKIPPED_LOCKED) — 끝나면 락이 풀린다")
        void summaryBlocksCollect() throws Exception {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            liveUser(f);
            OPENAI.slow(f.stockName(), Duration.ofMillis(1500));
            ExecutorService pool = Executors.newSingleThreadExecutor();
            try {
                Future<CauseSummaryResult> running = pool.submit(() -> service.summarize(f.id()));
                waitForLock(f);

                assertThat(evidenceCollectService.collect(f.id()).outcome()).isEqualTo(EvidenceCollectResult.Outcome.SKIPPED_LOCKED);
                assertThat(running.get(30, TimeUnit.SECONDS).outcome()).isEqualTo(Outcome.SUMMARIZED);
                assertThat(redis.hasKey("lock:analysis:" + f.ticker() + ":" + D)).isFalse();
            } finally {
                pool.shutdownNow();
            }
        }

        @Test
        @DisplayName("Q-8 — 요약 완료와 findOrCreatePending(공유 락)이 겹쳐도 새 이벤트가 summary_provided = true")
        void concurrentEventCreation() throws Exception {
            Fixture f = fixture(AnalysisStatus.COLLECTING, 0);
            liveUser(f);
            User late = newUser();
            CountDownLatch analysisRead = new CountDownLatch(1);
            ExecutorService pool = Executors.newFixedThreadPool(2);
            try {
                Future<Long> creator = pool.submit(() -> tx.execute(s -> {
                    StockEventAnalysis found = analysisRepository.findOrCreatePending(f.ticker(), f.stockName(), D,
                            new BigDecimal("-7.2345"));
                    analysisRead.countDown();
                    sleep(800);
                    return eventRepository.save(liveEvent(userRepository.getReferenceById(late.getId()), found)).getId();
                }));
                Future<CauseSummaryResult> summarizer = pool.submit(() -> {
                    analysisRead.await(30, TimeUnit.SECONDS);
                    return service.summarize(f.id());
                });
                Long eventId = creator.get(30, TimeUnit.SECONDS);

                assertThat(summarizer.get(30, TimeUnit.SECONDS).outcome()).isEqualTo(Outcome.SUMMARIZED);
                assertThat(jdbc.queryForObject("SELECT summary_provided FROM user_market_events WHERE id = ?", Boolean.class, eventId))
                        .isTrue();
            } finally {
                pool.shutdownNow();
            }
        }

        private void waitForLock(Fixture f) throws InterruptedException {
            String lockKey = "lock:analysis:" + f.ticker() + ":" + D;
            long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10);
            while (!Boolean.TRUE.equals(redis.hasKey(lockKey))) {
                if (System.nanoTime() > deadline) {
                    throw new IllegalStateException("요약 락을 보지 못했다");
                }
                Thread.sleep(20);
            }
        }
    }

    // ───────── 보조 ─────────

    /** 테스트 전용 분석 — 종목코드 · 종목명은 매번 새로, 상태 · 시도는 JDBC로 맞춘다 */
    private record Fixture(Long id, String ticker, String stockName) {
    }

    private record Row(String status, String summary, Integer promptTokens, Integer completionTokens, LocalDateTime analyzedAt,
                       int attempts) {
    }

    private Fixture fixture(AnalysisStatus status, int attempts) {
        return fixture(status, attempts, D);
    }

    /** 공시 1건(접수일 = disclosureDate, 시각 없음 — DART와 같음)이 붙은 분석 */
    private Fixture fixture(AnalysisStatus status, int attempts, LocalDate disclosureDate) {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
        String ticker = "C" + suffix.substring(0, 5);
        String stockName = "요약종목" + suffix;
        StockEventAnalysis saved = analysisRepository.saveAndFlush(
                StockEventAnalysis.create(ticker, stockName, D, new BigDecimal("-7.2345")));
        String receiptNo = disclosureDate.toString().replace("-", "") + suffix.substring(0, 6).replaceAll("[^0-9]", "0");
        tx.executeWithoutResult(s -> eventSourceRepository.insertIfAbsent(saved.getId(), "DISCLOSURE", "주요사항보고서(유상증자결정)",
                "DART", null, "https://dart.example.test/" + receiptNo, null, null, receiptNo, NOW));
        jdbc.update("UPDATE stock_event_analyses SET analysis_status = ?, summary_attempts = ?, evidence_count = 1 WHERE id = ?",
                status.name(), attempts, saved.getId());
        return new Fixture(saved.getId(), ticker, stockName);
    }

    private StockEventAnalysis reload(Fixture f) {
        return analysisRepository.findById(f.id()).orElseThrow();
    }

    private Row row(Fixture f) {
        return jdbc.queryForObject("""
                SELECT analysis_status, ai_summary, llm_prompt_tokens, llm_completion_tokens, analyzed_at, summary_attempts
                FROM stock_event_analyses WHERE id = ?""", (rs, n) -> {
            Timestamp at = rs.getTimestamp("analyzed_at");
            return new Row(rs.getString("analysis_status"), rs.getString("ai_summary"), (Integer) rs.getObject("llm_prompt_tokens"),
                    (Integer) rs.getObject("llm_completion_tokens"), at == null ? null : at.toLocalDateTime(), rs.getInt("summary_attempts"));
        }, f.id());
    }

    private List<Boolean> eventProvided(Fixture f) {
        return jdbc.queryForList("SELECT summary_provided FROM user_market_events WHERE analysis_id = ?", Boolean.class, f.id());
    }

    private User liveUser(Fixture f) {
        User user = newUser();
        eventRepository.saveAndFlush(liveEvent(user, analysisRepository.findById(f.id()).orElseThrow()));
        return user;
    }

    private UserMarketEvent backfilledEvent(Fixture f) {
        StockEventAnalysis analysis = analysisRepository.findById(f.id()).orElseThrow();
        return eventRepository.saveAndFlush(UserMarketEvent.create(newUser(), analysis, Direction.of(analysis.getChangeRate()),
                new BigDecimal("5"), null, null, null, true));
    }

    // 실시간 감지 이벤트 (테스트 전용 더미 금액)
    private static UserMarketEvent liveEvent(User user, StockEventAnalysis analysis) {
        return UserMarketEvent.create(user, analysis, Direction.of(analysis.getChangeRate()), new BigDecimal("5"),
                new BigDecimal("-120000.50"), new BigDecimal("12.34"), new BigDecimal("3.2100"), false);
    }

    // 테스트 전용 더미 계정 (실제 이메일 아님)
    private User newUser() {
        String email = uniqueEmail();
        return userRepository.save(User.create(email, HashUtil.sha256Base64(email), "dummy-hash", "테스터", "2026-10"));
    }

    private static String quotaKey(User user) {
        return "ai:quota:cause:" + user.getId() + ":20261127";
    }

    private String quotaOf(User user) {
        return redis.opsForValue().get(quotaKey(user));
    }

    private String budgetDay() {
        return redis.opsForValue().get("ai:budget:global:20261127");
    }

    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }
}
