package com.project.assetory.notification.dto;

import com.project.assetory.notification.domain.Notification;
import com.project.assetory.notification.domain.NotificationActionType;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "알림 1건 (S-08) — 문구는 만들 때 저장한 값 그대로")
public record NotificationResponse(
        @Schema(example = "12") Long id,
        @Schema(example = "삼성전자 +8.33% (+₩60,000)") String title,
        @Schema(example = "관련 근거 확인 — 같은 시점의 공시와 원인 후보 요약을 확인해보세요") String body,
        @Schema(description = "VIEW_ANALYSIS(S-04) · VIEW_RECORD(S-02 그 날짜)", example = "VIEW_ANALYSIS") NotificationActionType actionType,
        @Schema(description = "앱 안 이동 경로", example = "/analysis/005930/2026-12-01") String actionUrl,
        @Schema(description = "묶음 알림(그 외 N종목) 여부") boolean bundle,
        @Schema(description = "읽음 여부") boolean read,
        @Schema(description = "만든 시각(Asia/Seoul)") LocalDateTime createdAt
) {

    public static NotificationResponse from(Notification n) {
        return new NotificationResponse(n.getId(), n.getTitle(), n.getBody(), n.getActionType(), n.getActionUrl(), n.isBundle(),
                n.isRead(), n.getCreatedAt());
    }
}
