package com.project.assetory.notification.service;

import com.project.assetory.notification.config.NotificationProperties;
import com.project.assetory.notification.domain.Notification;
import com.project.assetory.notification.dto.MissedEventResponse;
import com.project.assetory.notification.dto.NotificationReadAllResponse;
import com.project.assetory.notification.dto.NotificationResponse;
import com.project.assetory.notification.dto.NotificationUnreadCountResponse;
import com.project.assetory.notification.exception.NotificationNotFoundException;
import com.project.assetory.notification.repository.NotificationRepository;
import com.project.assetory.snapshot.repository.AssetSnapshotRepository;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 알림 센터 · 읽음 · 놓친 이벤트 (작업 14 Phase 3, D8 · D9, S-08 · S-01) — 저장값으로만 응답한다(조회 중 생성 · 외부 호출 없음).
 * - 목록 · 개수: created_at ≥ 지금 − list-days(기본 30일), 최신순 최대 list-max건(페이지 없음). 삭제 배치는 없다(조회 기준만)
 * - 읽음: 소유자 조건으로 찾는다(findByIdAndUserId). 남의 알림 · 없는 알림은 같은 404
 * - 놓친 이벤트: 그 사용자의 최근 기록 날짜 missed-record-days개(상태 무관) 중 가장 이른 날짜 이상인 안 읽은 개별 알림의 이벤트.
 *   기록이 1개면 그 날짜부터, 없으면 빈 목록
 */
@Service
@Transactional(readOnly = true)
public class NotificationQueryService {

    private final NotificationRepository notificationRepository;
    private final AssetSnapshotRepository assetSnapshotRepository;
    private final NotificationProperties properties;
    private final Clock clock;

    public NotificationQueryService(NotificationRepository notificationRepository, AssetSnapshotRepository assetSnapshotRepository,
                                    NotificationProperties properties, Clock clock) {
        this.notificationRepository = notificationRepository;
        this.assetSnapshotRepository = assetSnapshotRepository;
        this.properties = properties;
        this.clock = clock;
    }

    public List<NotificationResponse> list(Long userId) {
        return notificationRepository.findAllByUserIdAndCreatedAtGreaterThanEqualOrderByCreatedAtDescIdDesc(userId, since(),
                        Limit.of(properties.listMax())).stream()
                .map(NotificationResponse::from)
                .toList();
    }

    public NotificationUnreadCountResponse unreadCount(Long userId) {
        return new NotificationUnreadCountResponse(
                notificationRepository.countByUserIdAndReadAtIsNullAndCreatedAtGreaterThanEqual(userId, since()));
    }

    @Transactional
    public NotificationResponse read(Long userId, Long notificationId) {
        Notification notification = notificationRepository.findByIdAndUserId(notificationId, userId)
                .orElseThrow(NotificationNotFoundException::new);
        notification.markRead(LocalDateTime.now(clock));
        return NotificationResponse.from(notification);
    }

    @Transactional
    public NotificationReadAllResponse readAll(Long userId) {
        return new NotificationReadAllResponse(notificationRepository.markAllRead(userId, LocalDateTime.now(clock)));
    }

    public List<MissedEventResponse> missedEvents(Long userId) {
        List<LocalDate> recent = assetSnapshotRepository.findRecentSnapshotDates(userId, Limit.of(properties.missedRecordDays()));
        if (recent.isEmpty()) {
            return List.of();
        }
        LocalDate from = recent.get(recent.size() - 1);
        return notificationRepository.findMissedEvents(userId, from, since()).stream()
                .map(MissedEventResponse::from)
                .toList();
    }

    private LocalDateTime since() {
        return LocalDateTime.now(clock).minusDays(properties.listDays());
    }
}
