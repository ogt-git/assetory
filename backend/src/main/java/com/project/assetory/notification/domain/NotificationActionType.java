package com.project.assetory.notification.domain;

// docs/05 §8.4 notifications.action_type — 알림을 눌렀을 때 갈 화면. 이번(작업 14)에는 VIEW_ANALYSIS · VIEW_RECORD만 만든다
public enum NotificationActionType {
    VIEW_ANALYSIS,
    VIEW_RECORD,
    VIEW_DASHBOARD,
    VIEW_MONTHLY_REPORT,
    VIEW_GOAL,
    COMPARE_PRODUCT,
    ADJUST_THRESHOLD
}
