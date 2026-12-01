package com.project.assetory.fake;

import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardMetrics;
import com.project.assetory.ai.openai.OpenAiApiClient;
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
import com.project.assetory.analysis.summary.CauseSummaryPromptBuilder;
import com.project.assetory.analysis.summary.CauseSummaryService;
import com.project.assetory.e2e.FakeOpenAiServer;
import com.project.assetory.global.crypto.HashUtil;
import com.project.assetory.market.config.MarketCloseProperties;
import com.project.assetory.support.IntegrationTestSupport;
import com.project.assetory.user.domain.User;
import com.project.assetory.user.repository.UserRepository;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 데모 요약 시드(작업 9 Phase 1, FAKE-3 최소 범위) — 실제 요약 서비스 · DB · Redis · 출력 검사기 + 가짜 OpenAI 서버.
 * 시드 전체(DemoDataSeeder)는 fake 프로필 컨텍스트가 필요해 여기서 돌리지 않는다(새 컨텍스트 금지) → bootTestRun 실측으로 확인.
 * 서비스는 테스트 안에서 직접 만든다(컨텍스트의 OpenAI 클라이언트는 키가 없다). 종목 · 계정 · 공시는 모두 테스트 전용 더미 값이다
 */
class DemoSummarySeederIntegrationTest extends IntegrationTestSupport {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");
    private static final LocalDate D = LocalDate.of(2026, 11, 20);
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 11, 27, 18, 0);
    private static final String KEY = "fake-only-openai-demo-seed-key";
    private static final FakeOpenAiServer OPENAI = new FakeOpenAiServer(KEY);

    @Autowired StockEventAnalysisRepository analysisRepository;
    @Autowired EventSourceRepository eventSourceRepository;
    @Autowired UserMarketEventRepository eventRepository;
    @Autowired UserRepository userRepository;
    @Autowired CauseSummaryPromptBuilder promptBuilder;
    @Autowired LlmOutputGuard outputGuard;
    @Autowired MarketCloseProperties marketCloseProperties;
    @Autowired AnalysisProperties analysisProperties;
    @Autowired StringRedisTemplate redis;
    @Autowired TransactionTemplate tx;
    @Autowired JdbcTemplate jdbc;

    private DemoSummarySeeder seeder;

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
        seeder = new DemoSummarySeeder(service(), OPENAI, analysisRepository);
    }

    @Test
    @DisplayName("성공 대상 → ANALYZED(등록 문장이 출력 검사 통과, 시도 1, summary_provided), 실패 대상 → FAILED(500, 시도 1), 호출은 대상마다 1회")
    void analyzedAndFailed() {
        Fixture success = collecting();
        Fixture failure = collecting();

        List<String> results = seeder.seed(List.of(
                new DemoSummarySeeder.Target(success.ticker(), success.stockName(), D, true),
                new DemoSummarySeeder.Target(failure.ticker(), failure.stockName(), D, false)));

        Map<String, Object> ok = row(success);
        assertThat(ok).containsEntry("analysis_status", "ANALYZED").containsEntry("ai_summary", DemoSummarySeeder.SUMMARY_TEXT);
        assertThat(((Number) ok.get("summary_attempts")).intValue()).isEqualTo(1);
        assertThat(provided(success)).containsOnly(true);

        Map<String, Object> failed = row(failure);
        assertThat(failed).containsEntry("analysis_status", "FAILED");
        assertThat(failed.get("ai_summary")).isNull();
        assertThat(((Number) failed.get("summary_attempts")).intValue()).isEqualTo(1);
        assertThat(provided(failure)).containsOnly(false);

        // 클라이언트는 호출 안에서 재시도하지 않는다 → 대상마다 정확히 1회
        assertThat(OPENAI.requests(success.stockName())).isEqualTo(1);
        assertThat(OPENAI.requests(failure.stockName())).isEqualTo(1);
        assertThat(OPENAI.requests()).isEqualTo(2);
        assertThat(results).containsExactly(
                success.ticker() + "@" + D + "=SUMMARIZED/ANALYZED",
                failure.ticker() + "@" + D + "=FAILED/FAILED");
    }

    @Test
    @DisplayName("같은 종목명의 SUMMARY_SKIPPED 분석(뉴스만)은 대상이 아니라 그대로 — 실패 시나리오가 걸려 있어도 그 분석으로는 호출 0")
    void skippedSameStockUntouched() {
        Fixture failure = collecting();
        Fixture newsOnly = fixture(failure.ticker(), failure.stockName(), D.minusDays(7), AnalysisStatus.SUMMARY_SKIPPED);

        seeder.seed(List.of(new DemoSummarySeeder.Target(failure.ticker(), failure.stockName(), D, false)));

        assertThat(row(newsOnly)).containsEntry("analysis_status", "SUMMARY_SKIPPED");
        assertThat(((Number) row(newsOnly).get("summary_attempts")).intValue()).isZero();
        assertThat(OPENAI.requests(failure.stockName())).isEqualTo(1);
    }

    @Test
    @DisplayName("대상 분석이 없으면 건너뛰고 결과에 남긴다 — 호출 0")
    void missingTarget() {
        List<String> results = seeder.seed(List.of(new DemoSummarySeeder.Target("Z00000", "없는종목", D, true)));

        assertThat(results).containsExactly("Z00000@" + D + "=NOT_FOUND");
        assertThat(OPENAI.requests()).isZero();
    }

    // ───────── 보조 ─────────

    private record Fixture(Long id, String ticker, String stockName) {
    }

    private CauseSummaryService service() {
        SimpleMeterRegistry registry = new SimpleMeterRegistry();
        OpenAiProperties props = new OpenAiProperties(OPENAI.baseUrl(), KEY, "fake-only-model", 300, null,
                Duration.ofSeconds(2), Duration.ofSeconds(5));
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

    // 수집이 끝난 분석(COLLECTING) — 데모처럼 이벤트 당일 접수 공시(시각 없음) 1건 + 실시간 사용자 이벤트 1건
    private Fixture collecting() {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 6).toUpperCase();
        return fixture("S" + suffix.substring(0, 5), "데모요약" + suffix, D, AnalysisStatus.COLLECTING);
    }

    private Fixture fixture(String ticker, String stockName, LocalDate date, AnalysisStatus status) {
        StockEventAnalysis saved = analysisRepository.saveAndFlush(
                StockEventAnalysis.create(ticker, stockName, date, new BigDecimal("6.1000")));
        String receiptNo = date.toString().replace("-", "") + String.format("%06d", Math.abs(saved.getId() % 1_000_000));
        if (status == AnalysisStatus.COLLECTING) {
            tx.executeWithoutResult(s -> eventSourceRepository.insertIfAbsent(saved.getId(), "DISCLOSURE",
                    "[테스트] 주요사항보고서(자기주식취득결정)", "DART", null, "https://dart.example.test/" + receiptNo, null, null,
                    receiptNo, NOW));
        }
        jdbc.update("UPDATE stock_event_analyses SET analysis_status = ?, summary_attempts = 0, evidence_count = ? WHERE id = ?",
                status.name(), status == AnalysisStatus.COLLECTING ? 1 : 0, saved.getId());
        eventRepository.saveAndFlush(UserMarketEvent.create(newUser(), saved, Direction.of(saved.getChangeRate()),
                new BigDecimal("5"), new BigDecimal("120000.50"), new BigDecimal("12.34"), new BigDecimal("3.2100"), false));
        return new Fixture(saved.getId(), ticker, stockName);
    }

    private Map<String, Object> row(Fixture f) {
        return jdbc.queryForMap("SELECT analysis_status, ai_summary, summary_attempts FROM stock_event_analyses WHERE id = ?", f.id());
    }

    private List<Boolean> provided(Fixture f) {
        return jdbc.queryForList("SELECT summary_provided FROM user_market_events WHERE analysis_id = ?", Boolean.class, f.id());
    }

    // 테스트 전용 더미 계정 (실제 이메일 아님)
    private User newUser() {
        String email = uniqueEmail();
        return userRepository.save(User.create(email, HashUtil.sha256Base64(email), "dummy-hash", "테스터", "2026-10"));
    }
}
