package com.project.assetory.notification.exception;

// 알림 읽음 처리 — 그 사용자의 알림이 없음(남의 알림 포함). 응답은 NOTIFICATION_NOT_FOUND(404)
public class NotificationNotFoundException extends RuntimeException {

    public NotificationNotFoundException() {
        super("알림 없음");
    }
}
