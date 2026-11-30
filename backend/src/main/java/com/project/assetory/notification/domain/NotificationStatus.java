package com.project.assetory.notification.domain;

// docs/05 §8.4 notifications.status — 웹 안 알림은 만들 때 바로 SENT(전달 채널 없음, 작업 14 D6). PENDING · FAILED는 웹 푸시(deliveries) 때 쓴다
public enum NotificationStatus {
    PENDING,
    SENT,
    FAILED,
    SUPPRESSED
}
