package com.project.assetory.fake;

import com.project.assetory.notification.domain.Notification;
import com.project.assetory.notification.repository.NotificationRepository;
import com.project.assetory.notification.service.NotificationCreateService;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * 알림 데모(작업 14 Phase 4) — 요약 시드 뒤에 실제 알림 생성 서비스를 그대로 부른다(운영과 같은 경로: 준비 판정 · 개별 3 + 묶음 · 조건부 UPDATE).
 * 생성 대상은 이벤트 날짜가 최근 30일(list-days) 안인 이벤트뿐이다(그 전 급등 · 급락일은 NONE 그대로).
 * 그 뒤 마지막 기록일 · 놓친 이벤트 시연일(1평일 전)이 아닌 날의 알림은 읽음으로 바꾼다 — 기동 직후 배지는 두 날의 알림 건수,
 * 1평일 전 알림은 대시보드 "놓친 변화" 카드로도 보인다(최근 기록 날짜 2개 안)
 */
public class DemoNotificationSeeder {

    private final NotificationCreateService notificationCreateService;
    private final NotificationRepository notificationRepository;
    private final TransactionTemplate tx;

    public DemoNotificationSeeder(NotificationCreateService notificationCreateService, NotificationRepository notificationRepository,
                                  TransactionTemplate tx) {
        this.notificationCreateService = notificationCreateService;
        this.notificationRepository = notificationRepository;
        this.tx = tx;
    }

    /**
     * @param userIds 데모 계정 id — 읽음 처리 대상
     * @return 로그용 요약 "생성 N(개별 a · 묶음 b), 읽음 처리 M"
     */
    public String seed(DemoScenario scenario, List<Long> userIds, LocalDateTime now) {
        NotificationCreateService.Result result = notificationCreateService.run(now);
        List<String> keepUnread = List.of(scenario.latestDropDate().toString(), scenario.missedEventDate().toString());
        List<Integer> read = new ArrayList<>();
        tx.executeWithoutResult(s -> {
            int count = 0;
            for (Long userId : userIds) {
                for (Notification n : notificationRepository.findAllByUserIdOrderByIdDesc(userId)) {
                    if (keepUnread.stream().noneMatch(n.getActionUrl()::contains)) {
                        n.markRead(now);
                        count++;
                    }
                }
            }
            read.add(count);
        });
        return "생성 " + result.created() + "(개별 " + result.individual() + " · 묶음 " + result.bundles() + "), 읽음 처리 " + read.get(0);
    }
}
