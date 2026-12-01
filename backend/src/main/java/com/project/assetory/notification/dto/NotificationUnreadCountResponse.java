package com.project.assetory.notification.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "읽지 않은 알림 개수 — 알림 센터와 같은 기간(최근 30일)")
public record NotificationUnreadCountResponse(@Schema(example = "2") long count) {
}
