package com.project.assetory.notification.domain;

import com.project.assetory.analysis.domain.AnalysisStatus;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * 분석 알림 준비 판정 (작업 14 D2) — 순수 함수. 이벤트당 알림은 1번이라 나중에 요약이 생겨도 다시 보내지 않는다.
 * - FINAL: 분석이 최종 상태 — ANALYZED · NO_EVIDENCE · SUMMARY_SKIPPED, 재시도하지 않는 FAILED(시도 0 = 수집 만료, 시도 ≥ 상한)
 *   (StockEventAnalysis.isSummaryRetryable의 반대 조건)
 * - TIMED_OUT: 중간 상태지만 감지 시각 + 상한(assetory.notification.ready-timeout)이 지났다 — 경계 시각 포함
 * - NOT_READY: 그 밖
 */
public final class NotificationReadiness {

    public enum Readiness {
        NOT_READY, FINAL, TIMED_OUT;

        public boolean isReady() {
            return this != NOT_READY;
        }
    }

    private NotificationReadiness() {
    }

    public static Readiness of(AnalysisStatus status, int summaryAttempts, int maxAttempts, LocalDateTime detectedAt,
                               LocalDateTime now, Duration timeout) {
        if (isFinal(status, summaryAttempts, maxAttempts)) {
            return Readiness.FINAL;
        }
        return now.isBefore(detectedAt.plus(timeout)) ? Readiness.NOT_READY : Readiness.TIMED_OUT;
    }

    private static boolean isFinal(AnalysisStatus status, int summaryAttempts, int maxAttempts) {
        return switch (status) {
            case ANALYZED, NO_EVIDENCE, SUMMARY_SKIPPED -> true;
            case FAILED -> summaryAttempts < 1 || summaryAttempts >= maxAttempts;
            case PENDING, COLLECTING -> false;
        };
    }
}
