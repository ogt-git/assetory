package com.project.assetory.analysis.domain;

import java.math.BigDecimal;
import java.util.Comparator;

/**
 * 분석 처리 우선순위 (AI-6, FR-AI-04 — 한도가 모자라면 변동률 큰 순으로 요약) — |변동률| 큰 순(상승 · 하락을 절댓값으로) →
 * created_at 오래된 순 → id. 재시도 · 요약 대상 쿼리의 order by(abs(changeRate) desc, createdAt, id)와 같은 규칙이고,
 * BAT-1(그날 감지분 처리)이 이 비교기로 정렬한다. change_rate는 NOT NULL이라 null이면 계약 위반 예외
 */
public final class AnalysisPriority {

    public static final Comparator<StockEventAnalysis> ORDER = Comparator
            .comparing(AnalysisPriority::absoluteChange, Comparator.reverseOrder())
            .thenComparing(StockEventAnalysis::getCreatedAt, Comparator.nullsLast(Comparator.naturalOrder()))
            .thenComparing(StockEventAnalysis::getId, Comparator.nullsLast(Comparator.naturalOrder()));

    private AnalysisPriority() {
    }

    private static BigDecimal absoluteChange(StockEventAnalysis analysis) {
        if (analysis.getChangeRate() == null) {
            throw new IllegalStateException("변동률이 없는 분석은 정렬하지 않는다(NOT NULL 컬럼)");
        }
        return analysis.getChangeRate().abs();
    }
}
