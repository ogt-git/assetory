package com.project.assetory.notification.domain;

import com.project.assetory.detection.domain.DetectionEvent;
import com.project.assetory.global.entity.BaseTimeEntity;
import com.project.assetory.user.domain.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.List;

/**
 * docs/05 §8.4 notifications — 사용자 알림 1건 (작업 14, FR-NT-01 · 12). 지금은 웹 안 알림만이라 만들 때 status = SENT(D6).
 * - detection_event: 개별 알림이고 그 사용자 이벤트에 감지 기록이 있으면 연결, 묶음 · 감지 기록 없음은 NULL
 * - bundled_event_ids: 묶음 알림에 들어간 user_market_events.id 목록(정렬 순). 개별은 NULL
 * - created_at · updated_at(BaseTimeEntity): 05 §8.4 표에 없음 — 알림 센터 조회 · 정렬 인덱스 (user_id, created_at)용, 05 반영 제안
 * 발송 결과(notification_deliveries)는 웹 푸시 때 만든다
 */
@Entity
@Table(name = "notifications",
        // 05 §10은 (user_id, created_at DESC) — InnoDB가 역방향으로 읽을 수 있어 ASC로 둔다(user_market_events와 같은 결정)
        indexes = @Index(name = "idx_notifications_user_created", columnList = "user_id, created_at"))
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Notification extends BaseTimeEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "detection_event_id")
    private DetectionEvent detectionEvent;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String body;

    @Enumerated(EnumType.STRING)
    @Column(name = "action_type", nullable = false, length = 30)
    private NotificationActionType actionType;

    @Column(name = "action_url", nullable = false, length = 500)
    private String actionUrl;

    @Column(name = "is_bundle", nullable = false)
    private boolean bundle;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "bundled_event_ids")
    private List<Long> bundledEventIds;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private NotificationStatus status;

    @Column(name = "read_at")
    private LocalDateTime readAt;

    /** 개별 분석 알림 — 감지 기록이 없으면 detectionEvent = null */
    public static Notification individual(User user, DetectionEvent detectionEvent, String title, String body, String actionUrl) {
        Notification n = base(user, title, body, NotificationActionType.VIEW_ANALYSIS, actionUrl);
        n.detectionEvent = detectionEvent;
        return n;
    }

    /** 묶음 알림 — 그 외 N종목, 기록 화면 그 날짜로 */
    public static Notification bundle(User user, List<Long> bundledEventIds, String title, String body, String actionUrl) {
        if (bundledEventIds == null || bundledEventIds.isEmpty()) {
            throw new IllegalArgumentException("묶음 알림에는 이벤트가 1건 이상 있어야 한다");
        }
        Notification n = base(user, title, body, NotificationActionType.VIEW_RECORD, actionUrl);
        n.bundle = true;
        n.bundledEventIds = List.copyOf(bundledEventIds);
        return n;
    }

    /** 읽음 처리 — 이미 읽었으면 처음 읽은 시각을 유지한다(멱등) */
    public void markRead(LocalDateTime now) {
        if (readAt == null) {
            readAt = now;
        }
    }

    public boolean isRead() {
        return readAt != null;
    }

    private static Notification base(User user, String title, String body, NotificationActionType actionType, String actionUrl) {
        Notification n = new Notification();
        n.user = user;
        n.title = title;
        n.body = body;
        n.actionType = actionType;
        n.actionUrl = actionUrl;
        n.status = NotificationStatus.SENT;
        return n;
    }
}
