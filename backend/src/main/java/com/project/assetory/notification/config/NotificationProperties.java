package com.project.assetory.notification.config;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

/**
 * 사용자 알림 설정 — application.yml assetory.notification.* (작업 14)
 *
 * @param readyTimeout     분석 알림 상한(D2) — 감지 시각 + 이 시간이 지나면 분석이 끝나지 않아도 알림을 만든다
 * @param listDays         알림 센터 조회 기간(D9, 일). 알림 생성도 이 기간 안의 이벤트만 본다(볼 수 없는 오래된 이벤트에 알림을 만들지 않는다)
 * @param listMax          알림 센터 최대 건수(페이지 없음)
 * @param missedRecordDays 놓친 이벤트 기간(D8) — 최근 기록 날짜 개수
 */
@Validated
@ConfigurationProperties("assetory.notification")
public record NotificationProperties(@NotNull Duration readyTimeout, @Positive int listDays, @Positive int listMax,
                                     @Positive int missedRecordDays) {
}
