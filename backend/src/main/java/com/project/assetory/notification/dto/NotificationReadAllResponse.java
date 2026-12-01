package com.project.assetory.notification.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "전체 읽음 결과")
public record NotificationReadAllResponse(@Schema(description = "이번에 읽음으로 바꾼 건수", example = "3") int updated) {
}
