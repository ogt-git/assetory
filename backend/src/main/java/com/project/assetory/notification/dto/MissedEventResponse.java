package com.project.assetory.notification.dto;

import com.project.assetory.analysis.domain.Direction;
import com.project.assetory.notification.repository.MissedEventRow;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "놓친 이벤트 (UC-04 7a1, 변화 카드) — 안 읽은 개별 알림의 이벤트, 최근 기록 날짜 2개 안. 값은 저장값 그대로")
public record MissedEventResponse(
        @Schema(description = "이 이벤트를 알린 알림 id — 카드를 누르면 읽음 처리", example = "12") Long notificationId,
        @Schema(example = "005930") String ticker,
        @Schema(example = "삼성전자") String stockName,
        @Schema(example = "2026-11-28") LocalDate eventDate,
        @Schema(description = "UP / DOWN", example = "DOWN") Direction direction,
        @Schema(description = "종목 변동률(%)", example = "-6.3000") BigDecimal changeRate,
        @Schema(description = "내 평가금액 변동(원)", example = "-124000.00") BigDecimal changeAmount
) {

    public static MissedEventResponse from(MissedEventRow row) {
        return new MissedEventResponse(row.notificationId(), row.ticker(), row.stockName(), row.eventDate(), row.direction(),
                row.changeRate(), row.changeAmount());
    }
}
