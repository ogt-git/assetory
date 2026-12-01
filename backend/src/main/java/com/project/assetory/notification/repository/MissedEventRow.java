package com.project.assetory.notification.repository;

import com.project.assetory.analysis.domain.Direction;

import java.math.BigDecimal;
import java.time.LocalDate;

// 놓친 이벤트 조회 행 (D8) — 저장값 그대로
public record MissedEventRow(Long notificationId, String ticker, String stockName, LocalDate eventDate, Direction direction,
                             BigDecimal changeRate, BigDecimal changeAmount) {
}
