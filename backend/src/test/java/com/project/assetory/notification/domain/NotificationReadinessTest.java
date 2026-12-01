package com.project.assetory.notification.domain;

import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.notification.domain.NotificationReadiness.Readiness;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import java.time.Duration;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

/** 준비 판정 (작업 14 D2) — 최종 상태이거나 감지 시각 + 상한이 지났다 */
class NotificationReadinessTest {

    private static final LocalDateTime DETECTED = LocalDateTime.of(2030, 1, 7, 16, 0);
    private static final Duration TIMEOUT = Duration.ofMinutes(60);
    private static final int MAX_ATTEMPTS = 3;

    private static Readiness of(AnalysisStatus status, int attempts, LocalDateTime now) {
        return NotificationReadiness.of(status, attempts, MAX_ATTEMPTS, DETECTED, now, TIMEOUT);
    }

    @ParameterizedTest
    @EnumSource(value = AnalysisStatus.class, names = {"ANALYZED", "NO_EVIDENCE", "SUMMARY_SKIPPED"})
    @DisplayName("최종 상태(ANALYZED · NO_EVIDENCE · SUMMARY_SKIPPED)는 감지 직후에도 준비됨")
    void finalStates(AnalysisStatus status) {
        assertThat(of(status, 0, DETECTED)).isEqualTo(Readiness.FINAL);
    }

    @Test
    @DisplayName("FAILED — 시도 0(수집 만료) · 상한 도달은 최종, 1 ≤ 시도 < 상한(요약 재시도 대상)은 중간")
    void failedFinalOnlyWhenNotRetryable() {
        assertThat(of(AnalysisStatus.FAILED, 0, DETECTED)).isEqualTo(Readiness.FINAL);
        assertThat(of(AnalysisStatus.FAILED, MAX_ATTEMPTS, DETECTED)).isEqualTo(Readiness.FINAL);
        assertThat(of(AnalysisStatus.FAILED, 1, DETECTED)).isEqualTo(Readiness.NOT_READY);
        assertThat(of(AnalysisStatus.FAILED, MAX_ATTEMPTS - 1, DETECTED.plusMinutes(59))).isEqualTo(Readiness.NOT_READY);
    }

    @ParameterizedTest
    @EnumSource(value = AnalysisStatus.class, names = {"PENDING", "COLLECTING"})
    @DisplayName("중간 상태 — 상한 전은 준비 안 됨, 정확히 경계(감지 + 60분)부터 상한 도달")
    void intermediateStates(AnalysisStatus status) {
        assertThat(of(status, 0, DETECTED)).isEqualTo(Readiness.NOT_READY);
        assertThat(of(status, 0, DETECTED.plusMinutes(60).minusSeconds(1))).isEqualTo(Readiness.NOT_READY);
        assertThat(of(status, 0, DETECTED.plusMinutes(60))).isEqualTo(Readiness.TIMED_OUT);
        assertThat(of(status, 0, DETECTED.plusHours(5))).isEqualTo(Readiness.TIMED_OUT);
    }

    @Test
    @DisplayName("재시도 대상 FAILED도 상한이 지나면 상한 도달")
    void retryableFailedTimesOut() {
        assertThat(of(AnalysisStatus.FAILED, 1, DETECTED.plusMinutes(60))).isEqualTo(Readiness.TIMED_OUT);
    }

    @Test
    @DisplayName("최종 상태는 상한이 지나도 FINAL(상한 문구를 쓰지 않는다)")
    void finalWinsOverTimeout() {
        assertThat(of(AnalysisStatus.ANALYZED, 1, DETECTED.plusHours(3))).isEqualTo(Readiness.FINAL);
        assertThat(Readiness.FINAL.isReady()).isTrue();
        assertThat(Readiness.TIMED_OUT.isReady()).isTrue();
        assertThat(Readiness.NOT_READY.isReady()).isFalse();
    }
}
