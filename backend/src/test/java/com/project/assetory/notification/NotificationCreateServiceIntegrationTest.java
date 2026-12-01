package com.project.assetory.notification;

import com.project.assetory.analysis.domain.Direction;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.domain.UserMarketEvent;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.detection.domain.DetectionEvent;
import com.project.assetory.detection.domain.DetectionRule;
import com.project.assetory.detection.domain.Severity;
import com.project.assetory.detection.domain.UserDetectionSetting;
import com.project.assetory.detection.repository.DetectionEventRepository;
import com.project.assetory.detection.repository.DetectionRuleRepository;
import com.project.assetory.detection.repository.UserDetectionSettingRepository;
import com.project.assetory.global.crypto.HashUtil;
import com.project.assetory.notification.service.NotificationCreateService;
import com.project.assetory.notification.service.NotificationCreateService.GroupOutcome;
import com.project.assetory.support.IntegrationTestSupport;
import com.project.assetory.user.domain.User;
import com.project.assetory.user.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 급등락 분석 알림 생성 (작업 14 Phase 2, D2 ~ D7) — 공용 컨텍스트(새 목 없음). "지금"은 인자로 넘긴다.
 * 이 테스트의 이벤트 날짜는 2047년이라 다른 테스트 데이터와 섞이지 않는다(후보는 이벤트 날짜 ≥ 지금 − 30일). 끝나면 2047년 행을 지운다
 */
class NotificationCreateServiceIntegrationTest extends IntegrationTestSupport {

    private static final LocalDate DAY = LocalDate.of(2047, 5, 10);
    private static final LocalDateTime T = DAY.atTime(16, 0);

    @Autowired NotificationCreateService service;
    @Autowired StockEventAnalysisRepository analysisRepository;
    @Autowired UserMarketEventRepository eventRepository;
    @Autowired DetectionEventRepository detectionEventRepository;
    @Autowired DetectionRuleRepository ruleRepository;
    @Autowired UserDetectionSettingRepository settingRepository;
    @Autowired UserRepository userRepository;
    @Autowired JdbcTemplate jdbc;

    @AfterEach
    void cleanUp() {
        String users = "SELECT user_id FROM user_market_events WHERE event_date >= '2047-01-01'";
        jdbc.update("DELETE FROM notifications WHERE user_id IN (SELECT * FROM (" + users + ") u)");
        jdbc.update("DELETE FROM user_detection_settings WHERE user_id IN (SELECT * FROM (" + users + ") u)");
        jdbc.update("DELETE FROM detection_events WHERE user_market_event_id IN "
                + "(SELECT id FROM user_market_events WHERE event_date >= '2047-01-01')");
        jdbc.update("DELETE FROM user_market_events WHERE event_date >= '2047-01-01'");
        jdbc.update("DELETE FROM stock_event_analyses WHERE event_date >= '2047-01-01'");
    }

    @Test
    @DisplayName("1. 그날 이벤트 중 하나라도 준비가 안 되면 그 사용자 · 날짜는 아무것도 만들지 않는다 → 상한이 지나면 한 번에 만든다(상한 문구)")
    void allOrNothingPerUserDay() {
        User user = newUser();
        UserMarketEvent analyzed = event(user, "8.0", "50000", "ANALYZED", "RELATED_FOUND", 1, T);
        UserMarketEvent pending = event(user, "-6.0", "-20000", "PENDING", null, 0, T);

        NotificationCreateService.Result first = service.run(T.plusMinutes(30));

        assertThat(first.notReady()).isEqualTo(1);
        assertThat(first.created()).isZero();
        assertThat(notifications(user)).isEmpty();
        assertThat(notifyStatus(analyzed)).isEqualTo("NONE");
        assertThat(notifyStatus(pending)).isEqualTo("NONE");

        NotificationCreateService.Result second = service.run(T.plusMinutes(60));

        assertThat(second.individual()).isEqualTo(2);
        List<Map<String, Object>> rows = notifications(user);
        assertThat(rows).extracting(r -> r.get("body"))
                .containsExactlyInAnyOrder("관련 근거 확인 — 같은 시점의 공시와 원인 후보 요약을 확인해보세요",
                        "근거를 확인하는 중이에요 — 자세히 보기");
        assertThat(notifyStatus(analyzed)).isEqualTo("INDIVIDUAL");
        assertThat(notifyStatus(pending)).isEqualTo("INDIVIDUAL");
    }

    @Test
    @DisplayName("2. 소급 이벤트는 알림 대상이 아니다 — NONE 그대로, 알림 0건")
    void backfilledExcluded() {
        User user = newUser();
        UserMarketEvent backfilled = backfilledEvent(user, "7.0", "ANALYZED");

        service.run(T.plusHours(2));

        assertThat(notifications(user)).isEmpty();
        assertThat(notifyStatus(backfilled)).isEqualTo("NONE");
    }

    @Test
    @DisplayName("3. 감지 뒤 급등락 알림을 끈 사용자(D5) — 알림 없이 SUPPRESSED, 다음 실행에서 다시 보지 않는다")
    void receivingOffSuppressed() {
        User user = newUser();
        UserMarketEvent e = event(user, "8.0", "50000", "ANALYZED", "RELATED_FOUND", 1, T);
        DetectionRule rule = ruleRepository.findByRuleCode(DetectionRule.STOCK_PRICE_CHANGE).orElseThrow();
        UserDetectionSetting setting = UserDetectionSetting.create(user, rule);
        setting.update(false, null, null);
        settingRepository.saveAndFlush(setting);

        NotificationCreateService.Result result = service.run(T.plusMinutes(5));

        assertThat(result.suppressedEvents()).isEqualTo(1);
        assertThat(result.created()).isZero();
        assertThat(notifications(user)).isEmpty();
        assertThat(notifyStatus(e)).isEqualTo("SUPPRESSED");
        assertThat(service.loadGroups(T.plusMinutes(10))).noneMatch(g -> g.userId().equals(user.getId()));
    }

    @Test
    @DisplayName("4. 5건 → 개별 3(|내 금액| 큰 순) + 묶음 1(2건) · status SENT · 이동 경로 · 감지 기록 연결(D6)")
    void individualThreePlusBundle() {
        User user = newUser();
        UserMarketEvent a = event(user, "5.1", "1000", "NO_EVIDENCE", "NOT_FOUND", 0, T);
        UserMarketEvent b = event(user, "-9.0", "-50000", "ANALYZED", "RELATED_FOUND", 1, T);
        UserMarketEvent c = event(user, "6.0", "20000", "SUMMARY_SKIPPED", "RELATED_FOUND", 0, T);
        UserMarketEvent d = eventWithoutDetection(user, "7.0", "-40000", "NO_EVIDENCE", "MARKET_MOVE");
        UserMarketEvent e = event(user, "5.5", "3000", "NO_EVIDENCE", "NOT_FOUND", 0, T);

        NotificationCreateService.Result result = service.run(T.plusMinutes(5));

        assertThat(result.individual()).isEqualTo(3);
        assertThat(result.bundles()).isEqualTo(1);
        assertThat(List.of(notifyStatus(b), notifyStatus(d), notifyStatus(c))).containsOnly("INDIVIDUAL");
        assertThat(List.of(notifyStatus(e), notifyStatus(a))).containsOnly("BUNDLED");

        List<Map<String, Object>> rows = notifications(user);
        assertThat(rows).hasSize(4).allSatisfy(r -> assertThat(r.get("status")).isEqualTo("SENT"))
                .allSatisfy(r -> assertThat(r.get("read_at")).isNull());
        Map<String, Object> bRow = rowByUrl(rows, "/analysis/" + ticker(b) + "/" + DAY);
        assertThat(bRow.get("action_type")).isEqualTo("VIEW_ANALYSIS");
        assertThat(bRow.get("title")).isEqualTo(stockName(b) + " -9.00% (-₩50,000)");
        assertThat(bRow.get("is_bundle")).isEqualTo(false);
        assertThat(bRow.get("detection_event_id")).isEqualTo(detectionId(b));
        // 감지 기록이 없는 이벤트는 detection_event_id NULL(감지 시각은 created_at으로 판정)
        assertThat(rowByUrl(rows, "/analysis/" + ticker(d) + "/" + DAY).get("detection_event_id")).isNull();
        Map<String, Object> bundle = rowByUrl(rows, "/records?date=" + DAY);
        assertThat(bundle.get("action_type")).isEqualTo("VIEW_RECORD");
        assertThat(bundle.get("is_bundle")).isEqualTo(true);
        assertThat(bundle.get("detection_event_id")).isNull();
        assertThat(bundle.get("title")).isEqualTo("그 외 2종목이 크게 움직였어요");
        assertThat(bundle.get("bundled_event_ids").toString().replace(" ", ""))
                .isEqualTo("[" + e.getId() + "," + a.getId() + "]");
    }

    @Test
    @DisplayName("5. 멱등(D4) — 두 번 실행해도 이벤트당 알림 1건")
    void idempotent() {
        User user = newUser();
        event(user, "8.0", "50000", "ANALYZED", "RELATED_FOUND", 1, T);
        event(user, "-6.0", "-20000", "NO_EVIDENCE", "NOT_FOUND", 0, T);

        assertThat(service.run(T.plusMinutes(5)).created()).isEqualTo(2);
        assertThat(service.run(T.plusMinutes(35)).created()).isZero();

        assertThat(notifications(user)).hasSize(2);
    }

    @Test
    @DisplayName("6. 두 실행이 동시에 돌아도 중복 0건 — 한쪽만 만들고 다른 쪽은 충돌(롤백) 또는 대상 없음")
    void concurrentRuns() throws Exception {
        User user = newUser();
        UserMarketEvent x = event(user, "8.0", "50000", "ANALYZED", "RELATED_FOUND", 1, T);
        UserMarketEvent y = event(user, "-6.0", "-20000", "NO_EVIDENCE", "NOT_FOUND", 0, T);
        CountDownLatch ready = new CountDownLatch(2);
        CountDownLatch go = new CountDownLatch(1);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        try {
            List<Future<NotificationCreateService.Result>> futures = List.of(
                    pool.submit(() -> {
                        ready.countDown();
                        go.await();
                        return service.run(T.plusMinutes(5));
                    }),
                    pool.submit(() -> {
                        ready.countDown();
                        go.await();
                        return service.run(T.plusMinutes(5));
                    }));
            ready.await(5, TimeUnit.SECONDS);
            go.countDown();
            int created = 0;
            for (Future<NotificationCreateService.Result> f : futures) {
                created += f.get(30, TimeUnit.SECONDS).created();
            }
            assertThat(created).isEqualTo(2);
        } finally {
            pool.shutdownNow();
        }

        assertThat(notifications(user)).hasSize(2);
        assertThat(notifyStatus(x)).isEqualTo("INDIVIDUAL");
        assertThat(notifyStatus(y)).isEqualTo("INDIVIDUAL");
    }

    @Test
    @DisplayName("7. 판정 뒤 다른 실행이 일부 이벤트를 먼저 바꾸면 전체 롤백(알림 0, 나머지 NONE) → 다음 실행에서 남은 이벤트를 정상 처리")
    void partialConflictRollsBack() {
        User user = newUser();
        UserMarketEvent first = event(user, "8.0", "50000", "ANALYZED", "RELATED_FOUND", 1, T);
        UserMarketEvent second = event(user, "-6.0", "-20000", "NO_EVIDENCE", "NOT_FOUND", 0, T);
        NotificationCreateService.Group group = service.loadGroups(T.plusMinutes(5)).stream()
                .filter(g -> g.userId().equals(user.getId())).findFirst().orElseThrow();
        jdbc.update("UPDATE user_market_events SET notify_status = 'INDIVIDUAL' WHERE id = ?", first.getId());

        assertThat(service.process(group, T.plusMinutes(5))).isEqualTo(GroupOutcome.CONFLICT);
        assertThat(notifications(user)).isEmpty();
        assertThat(notifyStatus(second)).isEqualTo("NONE");

        assertThat(service.run(T.plusMinutes(35)).individual()).isEqualTo(1);
        assertThat(notifications(user)).hasSize(1);
        assertThat(notifyStatus(second)).isEqualTo("INDIVIDUAL");
    }

    @Test
    @DisplayName("8. 그날 이미 개별 2건인 사용자에 새 이벤트 2건 → 개별 1 + 묶음 1")
    void alreadyIndividualCounted() {
        User user = newUser();
        for (UserMarketEvent done : List.of(event(user, "9.0", "90000", "ANALYZED", "RELATED_FOUND", 1, T),
                event(user, "8.5", "80000", "ANALYZED", "RELATED_FOUND", 1, T))) {
            jdbc.update("UPDATE user_market_events SET notify_status = 'INDIVIDUAL' WHERE id = ?", done.getId());
        }
        UserMarketEvent big = event(user, "-7.0", "-30000", "NO_EVIDENCE", "NOT_FOUND", 0, T);
        UserMarketEvent small = event(user, "5.5", "10000", "NO_EVIDENCE", "NOT_FOUND", 0, T);

        NotificationCreateService.Result result = service.run(T.plusMinutes(5));

        assertThat(result.individual()).isEqualTo(1);
        assertThat(result.bundles()).isEqualTo(1);
        assertThat(notifyStatus(big)).isEqualTo("INDIVIDUAL");
        assertThat(notifyStatus(small)).isEqualTo("BUNDLED");
    }

    @Test
    @DisplayName("9. 사용자 · 날짜가 다르면 따로 판정 — 한쪽이 준비 안 돼도 다른 쪽은 만든다")
    void groupsIndependent() {
        User ready = newUser();
        User waiting = newUser();
        event(ready, "8.0", "50000", "ANALYZED", "RELATED_FOUND", 1, T);
        event(waiting, "8.0", "50000", "COLLECTING", "RELATED_FOUND", 0, T);

        NotificationCreateService.Result result = service.run(T.plusMinutes(5));

        assertThat(notifications(ready)).hasSize(1);
        assertThat(notifications(waiting)).isEmpty();
        assertThat(result.notReady()).isGreaterThanOrEqualTo(1);
    }

    // ───────── 보조 ─────────

    /** 테스트 전용 실시간 이벤트 + 감지 기록(detected_at) — 분석 상태 · 근거 상태 · 시도 횟수는 JDBC로 고정 */
    private UserMarketEvent event(User user, String rate, String amount, String status, String evidence, int attempts,
                                  LocalDateTime detectedAt) {
        UserMarketEvent e = eventWithoutDetection(user, rate, amount, status, evidence, attempts);
        DetectionRule rule = ruleRepository.findByRuleCode(DetectionRule.STOCK_PRICE_CHANGE).orElseThrow();
        detectionEventRepository.saveAndFlush(DetectionEvent.create(user, rule, e, "STOCK:" + ticker(e) + ":" + DAY, Severity.WARNING,
                new BigDecimal("5"), Map.of("ticker", ticker(e)), detectedAt));
        return e;
    }

    private UserMarketEvent eventWithoutDetection(User user, String rate, String amount, String status, String evidence) {
        return eventWithoutDetection(user, rate, amount, status, evidence, 0);
    }

    private UserMarketEvent eventWithoutDetection(User user, String rate, String amount, String status, String evidence, int attempts) {
        StockEventAnalysis analysis = analysis(rate, status, evidence, attempts);
        return eventRepository.saveAndFlush(UserMarketEvent.create(user, analysis, Direction.of(analysis.getChangeRate()),
                new BigDecimal("5"), amount == null ? null : new BigDecimal(amount), new BigDecimal("1.00"), null, false));
    }

    private UserMarketEvent backfilledEvent(User user, String rate, String status) {
        StockEventAnalysis analysis = analysis(rate, status, "NOT_FOUND", 0);
        return eventRepository.saveAndFlush(UserMarketEvent.create(user, analysis, Direction.of(analysis.getChangeRate()),
                new BigDecimal("5"), null, null, null, true));
    }

    private StockEventAnalysis analysis(String rate, String status, String evidence, int attempts) {
        String suffix = UUID.randomUUID().toString().replace("-", "").substring(0, 5).toUpperCase();
        StockEventAnalysis saved = analysisRepository.saveAndFlush(
                StockEventAnalysis.create("N" + suffix, "알림종목" + suffix, DAY, new BigDecimal(rate)));
        jdbc.update("UPDATE stock_event_analyses SET analysis_status = ?, evidence_status = ?, summary_attempts = ? WHERE id = ?",
                status, evidence, attempts, saved.getId());
        return analysisRepository.findById(saved.getId()).orElseThrow();
    }

    private User newUser() {
        String email = uniqueEmail();
        return userRepository.save(User.create(email, HashUtil.sha256Base64(email), "dummy-hash", "테스터", "2026-10"));
    }

    private String notifyStatus(UserMarketEvent e) {
        return jdbc.queryForObject("SELECT notify_status FROM user_market_events WHERE id = ?", String.class, e.getId());
    }

    private List<Map<String, Object>> notifications(User user) {
        return jdbc.queryForList("SELECT * FROM notifications WHERE user_id = ? ORDER BY id", user.getId());
    }

    private static Map<String, Object> rowByUrl(List<Map<String, Object>> rows, String url) {
        return rows.stream().filter(r -> url.equals(r.get("action_url"))).findFirst().orElseThrow();
    }

    private String ticker(UserMarketEvent e) {
        return jdbc.queryForObject("SELECT a.ticker FROM stock_event_analyses a JOIN user_market_events e ON e.analysis_id = a.id "
                + "WHERE e.id = ?", String.class, e.getId());
    }

    private String stockName(UserMarketEvent e) {
        return jdbc.queryForObject("SELECT a.stock_name FROM stock_event_analyses a JOIN user_market_events e ON e.analysis_id = a.id "
                + "WHERE e.id = ?", String.class, e.getId());
    }

    private Long detectionId(UserMarketEvent e) {
        return jdbc.queryForObject("SELECT id FROM detection_events WHERE user_market_event_id = ?", Long.class, e.getId());
    }
}
