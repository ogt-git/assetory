package com.project.assetory.notification.service;

import com.project.assetory.analysis.config.AnalysisProperties;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.EvidenceStatus;
import com.project.assetory.analysis.domain.NotifyStatus;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.domain.UserMarketEvent;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.detection.domain.DetectionEvent;
import com.project.assetory.detection.domain.DetectionRule;
import com.project.assetory.detection.domain.StockDetectionSetting;
import com.project.assetory.detection.repository.DetectionEventRepository;
import com.project.assetory.detection.repository.DetectionRuleRepository;
import com.project.assetory.detection.repository.UserDetectionSettingRepository;
import com.project.assetory.notification.config.NotificationProperties;
import com.project.assetory.notification.domain.Notification;
import com.project.assetory.notification.domain.NotificationPlan;
import com.project.assetory.notification.domain.NotificationPlan.Candidate;
import com.project.assetory.notification.domain.NotificationReadiness;
import com.project.assetory.notification.domain.NotificationReadiness.Readiness;
import com.project.assetory.notification.domain.NotificationTemplates;
import com.project.assetory.notification.domain.NotificationTemplates.Text;
import com.project.assetory.notification.repository.NotificationRepository;
import com.project.assetory.user.domain.User;
import com.project.assetory.user.repository.UserRepository;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 급등락 분석 알림 생성 (작업 14 D2 ~ D7, FR-NT-01 · 12, 05 §11.3 "분석이 끝난 뒤 알림") — 일일 배치 BAT-1 직후와 재시도 실행 ⑤가 같은 메서드를 부른다.
 *
 * - 후보: notify_status = NONE인 실시간 이벤트(소급 제외), 이벤트 날짜 ≥ 오늘 − list-days
 * - 사용자 · 날짜 단위(D3): 그날 이벤트가 **모두** 준비(D2 — 최종 상태 또는 감지 시각 + 상한)됐을 때만 한 번에 만든다. 하나라도 아니면 그 묶음은 다음 실행으로
 *   감지 시각 = detection_events.detected_at(배치 기준 시각 T, 배치 · 재시도와 같은 시계), 감지 기록이 없으면 user_market_events.created_at
 * - 수신 꺼짐(D5): 감지 뒤에 급등락 알림을 끈 사용자 → 알림 없이 SUPPRESSED (감지 전에 끈 사용자는 감지가 이벤트를 만들지 않는다)
 * - 나누기(D3): 개별 상한 · 묶음 넘김은 detection_rules STOCK_PRICE_CHANGE 값, 그날 이미 INDIVIDUAL인 건수를 뺀 자리만큼 개별, 나머지 묶음 1건
 * - 멱등(D4): 사용자 · 날짜마다 한 트랜잭션 — NONE인 행만 바꾸는 조건부 UPDATE, 바뀐 행 수가 대상 수와 같을 때만 INSERT, 다르면 롤백(다음 실행에서 다시 판정).
 *   새 컬럼 · Redis 키 없음(05 notify:stock:* 카운터 미사용)
 * - 웹 안 알림이라 만들 때 status = SENT(D6). 개별은 감지 기록 연결, 묶음은 NULL
 * - 한 묶음의 예외는 그 묶음만 넘어간다. 로그는 건수 · userId · 날짜 · 예외 클래스 이름만(문구 · 종목명 없음)
 */
@Slf4j
@Service
public class NotificationCreateService {

    static final String METRIC_STEP = "notify";

    private final UserMarketEventRepository userMarketEventRepository;
    private final DetectionEventRepository detectionEventRepository;
    private final DetectionRuleRepository detectionRuleRepository;
    private final UserDetectionSettingRepository userDetectionSettingRepository;
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;
    private final NotificationProperties notificationProperties;
    private final AnalysisProperties analysisProperties;
    private final TransactionTemplate transactionTemplate;
    private final MeterRegistry meterRegistry;

    public NotificationCreateService(UserMarketEventRepository userMarketEventRepository,
                                     DetectionEventRepository detectionEventRepository,
                                     DetectionRuleRepository detectionRuleRepository,
                                     UserDetectionSettingRepository userDetectionSettingRepository,
                                     NotificationRepository notificationRepository, UserRepository userRepository,
                                     NotificationProperties notificationProperties, AnalysisProperties analysisProperties,
                                     TransactionTemplate transactionTemplate, MeterRegistry meterRegistry) {
        this.userMarketEventRepository = userMarketEventRepository;
        this.detectionEventRepository = detectionEventRepository;
        this.detectionRuleRepository = detectionRuleRepository;
        this.userDetectionSettingRepository = userDetectionSettingRepository;
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
        this.notificationProperties = notificationProperties;
        this.analysisProperties = analysisProperties;
        this.transactionTemplate = transactionTemplate;
        this.meterRegistry = meterRegistry;
    }

    /** 사용자 · 날짜 묶음 1개의 처리 결과 */
    public enum GroupOutcome { CREATED, NOT_READY, SUPPRESSED, CONFLICT }

    /**
     * 판정에 쓰는 이벤트 값 — 조회 시점의 저장값
     *
     * @param detectionEventId 연결된 감지 기록(없으면 null)
     * @param detectedAt       감지 시각(감지 기록 detected_at, 없으면 이벤트 created_at)
     */
    public record Item(Long eventId, String ticker, String stockName, BigDecimal changeRate, BigDecimal changeAmount,
                       AnalysisStatus analysisStatus, EvidenceStatus evidenceStatus, int summaryAttempts,
                       Long detectionEventId, LocalDateTime detectedAt) {
    }

    public record Group(Long userId, LocalDate eventDate, List<Item> items) {
    }

    /**
     * @param groups             판정한 사용자 · 날짜 묶음 수
     * @param notReady           준비가 안 돼 다음 실행으로 넘긴 묶음 수
     * @param individual         만든 개별 알림 수
     * @param bundles            만든 묶음 알림 수
     * @param suppressedEvents   알림 없이 SUPPRESSED로 처리한 이벤트 수(수신 꺼짐 · 묶음 넘김 꺼짐)
     * @param conflicts          다른 실행이 먼저 처리해 롤백한 묶음 수
     * @param errors             예외로 넘어간 묶음 수
     */
    public record Result(int groups, int notReady, int individual, int bundles, int suppressedEvents, int conflicts, int errors) {

        public static final Result EMPTY = new Result(0, 0, 0, 0, 0, 0, 0);

        public int created() {
            return individual + bundles;
        }
    }

    public Result run(LocalDateTime now) {
        long start = System.nanoTime();
        DetectionRule rule = detectionRuleRepository.findByRuleCode(DetectionRule.STOCK_PRICE_CHANGE).orElse(null);
        if (rule == null) {
            log.warn("[Notification] 급등락 감지 규칙 없음 — 알림 생성 건너뜀");
            return Result.EMPTY;
        }
        List<Group> groups = loadGroups(now);
        Map<GroupOutcome, Integer> outcomes = new EnumMap<>(GroupOutcome.class);
        int[] counts = new int[3]; // 개별 · 묶음 · 수신 제외 이벤트
        int errors = 0;
        for (Group group : groups) {
            try {
                Processed processed = process(group, rule, now);
                outcomes.merge(processed.outcome(), 1, Integer::sum);
                counts[0] += processed.individual();
                counts[1] += processed.bundles();
                counts[2] += processed.suppressedEvents();
            } catch (RuntimeException e) {
                errors++;
                log.warn("[Notification] 알림 생성 실패 — 다음으로 진행 userId={} date={} error={}", group.userId(), group.eventDate(),
                        e.getClass().getSimpleName());
            }
        }
        Duration elapsed = Duration.ofNanos(System.nanoTime() - start);
        Timer.builder("batch.step.duration").tag("step", METRIC_STEP).register(meterRegistry).record(elapsed);
        Result result = new Result(groups.size(), outcomes.getOrDefault(GroupOutcome.NOT_READY, 0), counts[0], counts[1], counts[2],
                outcomes.getOrDefault(GroupOutcome.CONFLICT, 0), errors);
        log.info("[Notification] 완료 묶음={} 준비안됨={} 개별={} 묶음알림={} 수신제외={} 충돌={} 예외={} elapsedMs={}", result.groups(),
                result.notReady(), result.individual(), result.bundles(), result.suppressedEvents(), result.conflicts(), errors,
                elapsed.toMillis());
        return result;
    }

    /** 후보를 사용자 · 날짜로 묶는다 — 판정 · 생성은 process (트랜잭션 밖 조회) */
    public List<Group> loadGroups(LocalDateTime now) {
        LocalDate from = now.toLocalDate().minusDays(notificationProperties.listDays());
        List<UserMarketEvent> events = userMarketEventRepository.findNotifyCandidates(from);
        if (events.isEmpty()) {
            return List.of();
        }
        Map<Long, DetectionEvent> detections = detectionEventRepository.findAllByUserMarketEventIdIn(
                        events.stream().map(UserMarketEvent::getId).toList()).stream()
                .collect(Collectors.toMap(d -> d.getUserMarketEvent().getId(), Function.identity(), (a, b) -> a));
        Map<String, Group> groups = new LinkedHashMap<>();
        for (UserMarketEvent event : events) {
            Long userId = event.getUser().getId();
            StockEventAnalysis analysis = event.getAnalysis();
            DetectionEvent detection = detections.get(event.getId());
            Item item = new Item(event.getId(), analysis.getTicker(), analysis.getStockName(), analysis.getChangeRate(),
                    event.getChangeAmount(), analysis.getAnalysisStatus(), analysis.getEvidenceStatus(), analysis.getSummaryAttempts(),
                    detection == null ? null : detection.getId(),
                    detection == null ? event.getCreatedAt() : detection.getDetectedAt());
            groups.computeIfAbsent(userId + ":" + event.getEventDate(), k -> new Group(userId, event.getEventDate(), new ArrayList<>()))
                    .items().add(item);
        }
        return List.copyOf(groups.values());
    }

    /** 묶음 1개 처리 — 판정은 넘겨받은 값으로, 표시 · 저장은 한 트랜잭션(D4) */
    public GroupOutcome process(Group group, LocalDateTime now) {
        DetectionRule rule = detectionRuleRepository.findByRuleCode(DetectionRule.STOCK_PRICE_CHANGE).orElseThrow();
        return process(group, rule, now).outcome();
    }

    private record Processed(GroupOutcome outcome, int individual, int bundles, int suppressedEvents) {
        static Processed of(GroupOutcome outcome) {
            return new Processed(outcome, 0, 0, 0);
        }
    }

    private Processed process(Group group, DetectionRule rule, LocalDateTime now) {
        Duration timeout = notificationProperties.readyTimeout();
        int maxAttempts = analysisProperties.summary().maxAttempts();
        Map<Long, Readiness> readiness = new LinkedHashMap<>();
        for (Item item : group.items()) {
            Readiness r = NotificationReadiness.of(item.analysisStatus(), item.summaryAttempts(), maxAttempts, item.detectedAt(), now,
                    timeout);
            if (!r.isReady()) {
                return Processed.of(GroupOutcome.NOT_READY);
            }
            readiness.put(item.eventId(), r);
        }
        List<Long> allIds = group.items().stream().map(Item::eventId).toList();

        boolean receiving = StockDetectionSetting.resolve(rule,
                userDetectionSettingRepository.findByUserIdAndDetectionRuleId(group.userId(), rule.getId())).isPresent();
        if (!receiving) {
            Boolean done = transactionTemplate.execute(status -> {
                if (userMarketEventRepository.markNotified(allIds, NotifyStatus.SUPPRESSED, now) != allIds.size()) {
                    status.setRollbackOnly();
                    return false;
                }
                return true;
            });
            return Boolean.TRUE.equals(done)
                    ? new Processed(GroupOutcome.SUPPRESSED, 0, 0, allIds.size())
                    : Processed.of(GroupOutcome.CONFLICT);
        }

        Map<Long, Item> byId = group.items().stream().collect(Collectors.toMap(Item::eventId, Function.identity()));
        List<Candidate> candidates = group.items().stream()
                .map(i -> new Candidate(i.eventId(), i.ticker(), i.changeRate(), i.changeAmount())).toList();
        Processed processed = transactionTemplate.execute(status -> {
            long already = userMarketEventRepository.countByUserIdAndEventDateAndNotifyStatus(group.userId(), group.eventDate(),
                    NotifyStatus.INDIVIDUAL);
            NotificationPlan plan = NotificationPlan.of(candidates, Math.toIntExact(already), rule.getIndividualLimitPerDay(),
                    rule.isBundleOverflow());
            if (!mark(plan.individual(), NotifyStatus.INDIVIDUAL, now)
                    || !mark(plan.bundled(), NotifyStatus.BUNDLED, now)
                    || !mark(plan.suppressed(), NotifyStatus.SUPPRESSED, now)) {
                status.setRollbackOnly();
                return Processed.of(GroupOutcome.CONFLICT);
            }
            User user = userRepository.getReferenceById(group.userId());
            List<Notification> notifications = new ArrayList<>();
            for (Candidate c : plan.individual()) {
                Item item = byId.get(c.eventId());
                Text text = NotificationTemplates.individual(item.stockName(), item.changeRate(), item.changeAmount(),
                        item.analysisStatus(), item.evidenceStatus(), readiness.get(item.eventId()));
                DetectionEvent detection = item.detectionEventId() == null ? null
                        : detectionEventRepository.getReferenceById(item.detectionEventId());
                notifications.add(Notification.individual(user, detection, text.title(), text.body(),
                        NotificationTemplates.analysisUrl(item.ticker(), group.eventDate())));
            }
            if (!plan.bundled().isEmpty()) {
                Text text = NotificationTemplates.bundle(plan.bundled().size(), group.eventDate());
                notifications.add(Notification.bundle(user, plan.bundled().stream().map(Candidate::eventId).toList(), text.title(),
                        text.body(), NotificationTemplates.recordUrl(group.eventDate())));
            }
            notificationRepository.saveAll(notifications);
            return new Processed(GroupOutcome.CREATED, plan.individual().size(), plan.bundled().isEmpty() ? 0 : 1,
                    plan.suppressed().size());
        });
        if (processed != null && processed.outcome() == GroupOutcome.CONFLICT) {
            log.info("[Notification] 다른 실행이 먼저 처리 — 롤백, 다음 실행에서 다시 판정 userId={} date={}", group.userId(),
                    group.eventDate());
        }
        return processed == null ? Processed.of(GroupOutcome.CONFLICT) : processed;
    }

    // 조건부 UPDATE(NONE만) — 바뀐 행 수가 대상 수와 같아야 한다
    private boolean mark(List<Candidate> targets, NotifyStatus to, LocalDateTime now) {
        if (targets.isEmpty()) {
            return true;
        }
        List<Long> ids = targets.stream().map(Candidate::eventId).toList();
        return userMarketEventRepository.markNotified(ids, to, now) == ids.size();
    }
}
