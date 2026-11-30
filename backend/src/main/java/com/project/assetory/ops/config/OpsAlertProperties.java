package com.project.assetory.ops.config;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.time.Duration;

/**
 * 개발자 운영 알림 — application.yml assetory.ops.* (작업 14 Phase 5, D11, 05 §3.4 — 사용자 데이터가 아니라 테이블 없이 환경 설정)
 *
 * @param discord             디스코드 웹훅
 * @param suppress            같은 종류 억제 시간 — 이 시간 안에는 1번만 보낸다(메모리, 재기동하면 초기화)
 * @param consecutiveFailures 외부 API 장애 판정 — 같은 소스 수집 오류가 이 횟수만큼 재시도 실행 연속이면 보낸다
 */
@Validated
@ConfigurationProperties("assetory.ops")
public record OpsAlertProperties(@NotNull @Valid Discord discord, @NotNull Duration suppress, @Positive int consecutiveFailures) {

    /**
     * @param webhookUrl     웹훅 URL — 환경변수로만(키와 같은 비밀값). 비면 운영 알림을 끈다
     * @param connectTimeout 연결 타임아웃
     * @param readTimeout    읽기 타임아웃 — 합쳐서 10초를 넘지 않게(AGENTS 9장 외부 API 타임아웃)
     */
    public record Discord(String webhookUrl, @NotNull Duration connectTimeout, @NotNull Duration readTimeout) {
    }
}
