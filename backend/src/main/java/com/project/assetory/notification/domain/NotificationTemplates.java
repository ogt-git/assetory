package com.project.assetory.notification.domain;

import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.EvidenceStatus;
import com.project.assetory.notification.domain.NotificationReadiness.Readiness;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 분석 알림 문구 · 이동 경로 (작업 14 D7) — 순수 함수. 근거 상태 표현은 S-04 · 변화 카드 문구(frontend features/analysis/copy.ts)와 같다.
 * AGENTS 5-D: 인과 단정 · 권유 · "한도" · 사용량 표현을 쓰지 않는다. 숫자는 저장값을 표시 형식만 바꿔 쓴다(다시 계산하지 않는다).
 * 표시 형식은 프론트 formatRate(소수 2자리, 부호) · formatSignedKRW(원 단위 반올림, 부호 + ₩ + 쉼표)와 같다
 */
public final class NotificationTemplates {

    public record Text(String title, String body) {
    }

    private static final String CHECKING = "근거를 확인하는 중이에요 — 자세히 보기";
    private static final String CHECK_DIRECTLY = "근거를 직접 확인해보세요 — 자세히 보기";
    private static final String SUMMARY_READY = "같은 시점의 공시와 원인 후보 요약을 확인해보세요";
    private static final DateTimeFormatter SHORT_DATE = DateTimeFormatter.ofPattern("MM/dd");

    private NotificationTemplates() {
    }

    public static Text individual(String stockName, BigDecimal changeRate, BigDecimal changeAmount, AnalysisStatus status,
                                  EvidenceStatus evidenceStatus, Readiness readiness) {
        String title = stockName + " " + rate(changeRate) + (changeAmount == null ? "" : " (" + won(changeAmount) + ")");
        return new Text(title, body(status, evidenceStatus, readiness));
    }

    public static Text bundle(int count, LocalDate eventDate) {
        return new Text("그 외 " + count + "종목이 크게 움직였어요", eventDate.format(SHORT_DATE) + " 기록에서 함께 확인해보세요");
    }

    /** S-04 원인 분석 상세 — frontend paths.analysis와 같은 형식 */
    public static String analysisUrl(String ticker, LocalDate eventDate) {
        return "/analysis/" + ticker + "/" + eventDate;
    }

    /** S-02 자산 기록 그 날짜 — frontend paths.records(date)와 같은 형식 */
    public static String recordUrl(LocalDate eventDate) {
        return "/records?date=" + eventDate;
    }

    private static String body(AnalysisStatus status, EvidenceStatus evidenceStatus, Readiness readiness) {
        if (readiness == Readiness.TIMED_OUT) {
            return CHECKING;
        }
        if (evidenceStatus == null) {
            return CHECK_DIRECTLY;
        }
        String label = label(evidenceStatus);
        return label + " — " + (status == AnalysisStatus.ANALYZED ? SUMMARY_READY : description(evidenceStatus));
    }

    private static String label(EvidenceStatus status) {
        return switch (status) {
            case RELATED_FOUND -> "관련 근거 확인";
            case MARKET_MOVE -> "시장 · 업종 동반 움직임";
            case NOT_FOUND -> "관련 근거 확인 불가";
        };
    }

    private static String description(EvidenceStatus status) {
        return switch (status) {
            case RELATED_FOUND -> "같은 시점에 이런 공시 · 보도가 있었습니다";
            case MARKET_MOVE -> "시장 전체가 함께 움직였습니다";
            case NOT_FOUND -> "관련 근거를 찾지 못했습니다";
        };
    }

    private static String rate(BigDecimal percent) {
        BigDecimal fixed = percent.abs().setScale(2, RoundingMode.HALF_UP);
        if (fixed.signum() == 0) {
            return fixed.toPlainString() + "%";
        }
        return (percent.signum() > 0 ? "+" : "-") + fixed.toPlainString() + "%";
    }

    private static String won(BigDecimal amount) {
        BigDecimal rounded = amount.abs().setScale(0, RoundingMode.HALF_UP);
        String sign = amount.signum() > 0 ? "+" : amount.signum() < 0 ? "-" : "";
        return sign + "₩" + new DecimalFormat("#,##0").format(rounded);
    }
}
