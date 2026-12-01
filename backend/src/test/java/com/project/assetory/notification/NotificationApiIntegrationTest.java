package com.project.assetory.notification;

import com.fasterxml.jackson.databind.JsonNode;
import com.project.assetory.analysis.domain.Direction;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.domain.UserMarketEvent;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.detection.domain.DetectionEvent;
import com.project.assetory.detection.domain.DetectionRule;
import com.project.assetory.detection.domain.Severity;
import com.project.assetory.detection.repository.DetectionEventRepository;
import com.project.assetory.detection.repository.DetectionRuleRepository;
import com.project.assetory.global.crypto.HashUtil;
import com.project.assetory.notification.config.NotificationProperties;
import com.project.assetory.notification.domain.Notification;
import com.project.assetory.notification.repository.NotificationRepository;
import com.project.assetory.notification.service.NotificationQueryService;
import com.project.assetory.snapshot.domain.AssetSnapshot;
import com.project.assetory.snapshot.domain.DayChange;
import com.project.assetory.snapshot.domain.MarketChange;
import com.project.assetory.snapshot.domain.SnapshotJudgement;
import com.project.assetory.snapshot.domain.SnapshotStatus;
import com.project.assetory.snapshot.repository.AssetSnapshotRepository;
import com.project.assetory.support.IntegrationTestSupport;
import com.project.assetory.user.domain.User;
import com.project.assetory.user.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 알림 API (작업 14 Phase 3, D8 · D9) — 목록 · 읽지 않은 개수 · 읽음(1건 · 전체) · 놓친 이벤트. 공용 컨텍스트(새 목 없음), 인증 · 소유자 검증.
 * 이벤트 날짜는 2048년이라 알림 생성 후보(이벤트 날짜 ≥ 지금 − 30일)와 섞이지 않게 테스트 동안 notify_status = INDIVIDUAL로 둔다. 끝나면 지운다
 */
class NotificationApiIntegrationTest extends IntegrationTestSupport {

    private static final String BASE = "/api/notifications";

    @Autowired NotificationRepository notificationRepository;
    @Autowired StockEventAnalysisRepository analysisRepository;
    @Autowired UserMarketEventRepository eventRepository;
    @Autowired DetectionEventRepository detectionEventRepository;
    @Autowired DetectionRuleRepository ruleRepository;
    @Autowired AssetSnapshotRepository snapshotRepository;
    @Autowired UserRepository userRepository;
    @Autowired NotificationProperties notificationProperties;
    @Autowired NotificationQueryService queryService;
    @Autowired TransactionTemplate tx;
    @Autowired JdbcTemplate jdbc;
    @Autowired Clock clock;

    private final List<Long> users = new ArrayList<>();

    private record Login(Long userId, String accessToken) {}

    @AfterEach
    void cleanUp() {
        for (Long userId : users) {
            jdbc.update("DELETE FROM notifications WHERE user_id = ?", userId);
            jdbc.update("DELETE FROM detection_events WHERE user_id = ?", userId);
            jdbc.update("DELETE FROM user_market_events WHERE user_id = ?", userId);
            jdbc.update("DELETE FROM asset_snapshots WHERE user_id = ?", userId);
        }
        jdbc.update("DELETE FROM stock_event_analyses WHERE event_date >= '2048-01-01'");
        users.clear();
    }

    @Test
    @DisplayName("1. 목록 — 최근 30일만, 최신순, 응답 필드(읽음 여부 · 이동 경로), 남의 알림 없음, AI 사용량 필드 없음")
    void list() throws Exception {
        Login me = newLogin();
        Login other = newLogin();
        Notification old = individual(me, LocalDate.of(2048, 3, 2), "OLD");
        backdate(old, 31);
        Notification first = individual(me, LocalDate.of(2048, 3, 3), "A");
        Notification bundle = bundle(me, LocalDate.of(2048, 3, 3));
        individual(other, LocalDate.of(2048, 3, 3), "B");

        JsonNode data = data(perform(get(BASE), me).andExpect(status().isOk()));

        assertThat(data).hasSize(2);
        assertThat(data.get(0).get("id").asLong()).isEqualTo(bundle.getId());
        assertThat(data.get(1).get("id").asLong()).isEqualTo(first.getId());
        JsonNode item = data.get(1);
        assertThat(item.get("actionType").asText()).isEqualTo("VIEW_ANALYSIS");
        assertThat(item.get("actionUrl").asText()).startsWith("/analysis/");
        assertThat(item.get("bundle").asBoolean()).isFalse();
        assertThat(item.get("read").asBoolean()).isFalse();
        assertThat(item.has("createdAt")).isTrue();
        assertThat(data.get(0).get("bundle").asBoolean()).isTrue();
        assertThat(data.get(0).get("actionType").asText()).isEqualTo("VIEW_RECORD");
        List<String> fields = new ArrayList<>();
        item.fieldNames().forEachRemaining(fields::add);
        assertThat(fields).containsExactlyInAnyOrder("id", "title", "body", "actionType", "actionUrl", "bundle", "read", "createdAt");
    }

    @Test
    @DisplayName("1-b. 목록 최대 건수(list-max) — 넘으면 최신 N건")
    void listMax() throws Exception {
        Login me = newLogin();
        individual(me, LocalDate.of(2048, 3, 3), "A");
        Notification second = individual(me, LocalDate.of(2048, 3, 3), "B");
        Notification third = individual(me, LocalDate.of(2048, 3, 3), "C");
        NotificationQueryService limited = new NotificationQueryService(notificationRepository, snapshotRepository,
                new NotificationProperties(notificationProperties.readyTimeout(), 30, 2, 2), clock);

        assertThat(limited.list(me.userId())).extracting(r -> r.id()).containsExactly(third.getId(), second.getId());
    }

    @Test
    @DisplayName("2. 읽지 않은 개수 — 내 것 중 안 읽은 것만(30일 안)")
    void unreadCount() throws Exception {
        Login me = newLogin();
        Login other = newLogin();
        individual(me, LocalDate.of(2048, 3, 3), "A");
        individual(me, LocalDate.of(2048, 3, 3), "B");
        markRead(individual(me, LocalDate.of(2048, 3, 3), "C"));
        backdate(individual(me, LocalDate.of(2048, 3, 2), "OLD"), 31);
        individual(other, LocalDate.of(2048, 3, 3), "D");

        perform(get(BASE + "/unread-count"), me).andExpect(status().isOk()).andExpect(jsonPath("$.data.count").value(2));
    }

    @Test
    @DisplayName("3. 1건 읽음 — 읽음으로 바뀌고 개수가 줄어든다, 다시 불러도 처음 읽은 시각 유지, 남의 알림 · 없는 id는 404")
    void readOne() throws Exception {
        Login me = newLogin();
        Login other = newLogin();
        Notification mine = individual(me, LocalDate.of(2048, 3, 3), "A");
        individual(me, LocalDate.of(2048, 3, 3), "B");
        Notification theirs = individual(other, LocalDate.of(2048, 3, 3), "C");

        perform(patch(BASE + "/{id}/read", mine.getId()), me).andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(mine.getId())).andExpect(jsonPath("$.data.read").value(true));
        LocalDateTime firstRead = readAt(mine);
        perform(patch(BASE + "/{id}/read", mine.getId()), me).andExpect(status().isOk());

        assertThat(firstRead).isNotNull();
        assertThat(readAt(mine)).isEqualTo(firstRead);
        perform(get(BASE + "/unread-count"), me).andExpect(jsonPath("$.data.count").value(1));
        perform(patch(BASE + "/{id}/read", theirs.getId()), me).andExpect(status().isNotFound())
                .andExpect(jsonPath("$.errorCode").value("NOTIFICATION_NOT_FOUND"));
        assertThat(readAt(theirs)).isNull();
        perform(patch(BASE + "/{id}/read", Long.MAX_VALUE), me).andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("4. 전체 읽음 — 내 안 읽은 알림만 바꾸고 건수를 돌려준다, 남의 알림은 그대로")
    void readAll() throws Exception {
        Login me = newLogin();
        Login other = newLogin();
        individual(me, LocalDate.of(2048, 3, 3), "A");
        bundle(me, LocalDate.of(2048, 3, 3));
        markRead(individual(me, LocalDate.of(2048, 3, 3), "B"));
        Notification theirs = individual(other, LocalDate.of(2048, 3, 3), "C");

        perform(patch(BASE + "/read-all"), me).andExpect(status().isOk()).andExpect(jsonPath("$.data.updated").value(2));

        perform(get(BASE + "/unread-count"), me).andExpect(jsonPath("$.data.count").value(0));
        assertThat(readAt(theirs)).isNull();
    }

    @Test
    @DisplayName("5. 놓친 이벤트(D8) — 최근 기록 날짜 2개(주말 · PARTIAL 포함) 이상의 안 읽은 개별 알림, 묶음 · 읽음 · 그 전 날짜 · 남의 것 제외")
    void missedEvents() throws Exception {
        Login me = newLogin();
        Login other = newLogin();
        snapshot(me, LocalDate.of(2048, 3, 6), SnapshotStatus.COMPLETE);   // 3개 전 — 범위 밖
        snapshot(me, LocalDate.of(2048, 3, 10), SnapshotStatus.COMPLETE);  // 금 — 경계
        snapshot(me, LocalDate.of(2048, 3, 13), SnapshotStatus.PARTIAL);   // 월(주말 사이) — PARTIAL도 기록 날짜
        individual(me, LocalDate.of(2048, 3, 6), "OLD");
        Notification boundary = individual(me, LocalDate.of(2048, 3, 10), "FRI");
        Notification latest = individual(me, LocalDate.of(2048, 3, 13), "MON");
        markRead(individual(me, LocalDate.of(2048, 3, 13), "READ"));
        bundle(me, LocalDate.of(2048, 3, 13));
        individual(other, LocalDate.of(2048, 3, 13), "OTHER");

        JsonNode data = data(perform(get(BASE + "/missed-events"), me).andExpect(status().isOk()));

        assertThat(data).hasSize(2);
        assertThat(data.get(0).get("notificationId").asLong()).isEqualTo(latest.getId());
        assertThat(data.get(1).get("notificationId").asLong()).isEqualTo(boundary.getId());
        JsonNode item = data.get(0);
        assertThat(item.get("eventDate").asText()).isEqualTo("2048-03-13");
        assertThat(item.get("ticker").asText()).startsWith("M");
        assertThat(item.get("stockName").asText()).isEqualTo("놓친종목MON");
        assertThat(item.get("direction").asText()).isEqualTo("DOWN");
        assertThat(new BigDecimal(item.get("changeRate").asText())).isEqualByComparingTo("-6.5");
        assertThat(new BigDecimal(item.get("changeAmount").asText())).isEqualByComparingTo("-12000");

        // 읽으면 빠진다
        perform(patch(BASE + "/{id}/read", latest.getId()), me).andExpect(status().isOk());
        assertThat(data(perform(get(BASE + "/missed-events"), me))).hasSize(1);
    }

    @Test
    @DisplayName("5-b. 놓친 이벤트 — 기록이 1개면 그 날짜부터, 기록이 없으면 빈 목록")
    void missedEventsFewRecords() throws Exception {
        Login one = newLogin();
        snapshot(one, LocalDate.of(2048, 3, 13), SnapshotStatus.FAILED);
        individual(one, LocalDate.of(2048, 3, 10), "BEFORE");
        Notification on = individual(one, LocalDate.of(2048, 3, 13), "ON");
        Login none = newLogin();
        individual(none, LocalDate.of(2048, 3, 13), "NONE");

        JsonNode oneData = data(perform(get(BASE + "/missed-events"), one));
        assertThat(oneData).hasSize(1);
        assertThat(oneData.get(0).get("notificationId").asLong()).isEqualTo(on.getId());
        assertThat(data(perform(get(BASE + "/missed-events"), none))).isEmpty();
    }

    @Test
    @DisplayName("6. 로그인 없이 부르면 401")
    void unauthorized() throws Exception {
        mockMvc.perform(get(BASE)).andExpect(status().isUnauthorized());
        mockMvc.perform(get(BASE + "/unread-count")).andExpect(status().isUnauthorized());
        mockMvc.perform(patch(BASE + "/read-all")).andExpect(status().isUnauthorized());
        mockMvc.perform(get(BASE + "/missed-events")).andExpect(status().isUnauthorized());
    }

    // ───────── 보조 ─────────

    private Login newLogin() throws Exception {
        String email = signupNew();
        Long userId = userRepository.findByEmailHash(HashUtil.sha256Base64(email)).orElseThrow().getId();
        String body = login(email, PASSWORD).andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        users.add(userId);
        return new Login(userId, objectMapper.readTree(body).get("data").get("accessToken").asText());
    }

    private ResultActions perform(MockHttpServletRequestBuilder request, Login login) throws Exception {
        return mockMvc.perform(request.header(HttpHeaders.AUTHORIZATION, "Bearer " + login.accessToken()));
    }

    private JsonNode data(ResultActions result) throws Exception {
        return objectMapper.readTree(result.andReturn().getResponse().getContentAsString()).get("data");
    }

    /** 테스트 전용 개별 알림 — 분석 · 사용자 이벤트(INDIVIDUAL) · 감지 기록 · 알림. 종목명 "놓친종목{label}", 변동 -6.5% · -12,000원 */
    private Notification individual(Login login, LocalDate date, String label) {
        User user = userRepository.getReferenceById(login.userId());
        String ticker = "M" + UUID.randomUUID().toString().replace("-", "").substring(0, 5).toUpperCase();
        StockEventAnalysis analysis = analysisRepository.saveAndFlush(
                StockEventAnalysis.create(ticker, "놓친종목" + label, date, new BigDecimal("-6.5")));
        UserMarketEvent event = eventRepository.saveAndFlush(UserMarketEvent.create(user, analysis, Direction.DOWN, new BigDecimal("5"),
                new BigDecimal("-12000"), new BigDecimal("1.00"), null, false));
        jdbc.update("UPDATE user_market_events SET notify_status = 'INDIVIDUAL' WHERE id = ?", event.getId());
        DetectionRule rule = ruleRepository.findByRuleCode(DetectionRule.STOCK_PRICE_CHANGE).orElseThrow();
        DetectionEvent detection = detectionEventRepository.saveAndFlush(DetectionEvent.create(user, rule, event,
                "STOCK:" + ticker + ":" + date, Severity.WARNING, new BigDecimal("5"), Map.of("ticker", ticker), date.atTime(16, 0)));
        return notificationRepository.saveAndFlush(Notification.individual(user, detection, "놓친종목" + label + " -6.50% (-₩12,000)",
                "테스트 본문", "/analysis/" + ticker + "/" + date));
    }

    private Notification bundle(Login login, LocalDate date) {
        User user = userRepository.getReferenceById(login.userId());
        return notificationRepository.saveAndFlush(Notification.bundle(user, List.of(-1L), "그 외 1종목이 크게 움직였어요", "테스트 본문",
                "/records?date=" + date));
    }

    private void markRead(Notification n) {
        jdbc.update("UPDATE notifications SET read_at = ? WHERE id = ?", LocalDateTime.now(clock), n.getId());
    }

    private void backdate(Notification n, int days) {
        jdbc.update("UPDATE notifications SET created_at = ? WHERE id = ?", LocalDateTime.now(clock).minusDays(days), n.getId());
    }

    private LocalDateTime readAt(Notification n) {
        return jdbc.queryForObject("SELECT read_at FROM notifications WHERE id = ?", LocalDateTime.class, n.getId());
    }

    // 테스트 전용 기록 — 상태만 의미 있다(놓친 이벤트는 기록 날짜만 본다)
    private void snapshot(Login login, LocalDate date, SnapshotStatus status) {
        SnapshotJudgement judgement = status == SnapshotStatus.FAILED
                ? new SnapshotJudgement(status, null, null, null, null, List.of())
                : new SnapshotJudgement(status, new BigDecimal("500000"), null, new BigDecimal("0"), new BigDecimal("500000"), List.of());
        tx.executeWithoutResult(s -> {
            AssetSnapshot snapshot = AssetSnapshot.create(userRepository.getReferenceById(login.userId()), date);
            snapshot.apply(judgement, date.atTime(16, 5), DayChange.NONE, MarketChange.NONE);
            snapshotRepository.save(snapshot);
        });
    }
}
