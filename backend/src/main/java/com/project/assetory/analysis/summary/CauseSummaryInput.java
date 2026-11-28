package com.project.assetory.analysis.summary;

import com.project.assetory.analysis.dart.DartReceiptNo;
import com.project.assetory.analysis.domain.EventSource;
import com.project.assetory.analysis.domain.SourceType;
import com.project.assetory.analysis.domain.StockEventAnalysis;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Objects;

/**
 * 원인 요약 입력 (AI-2, FR-CA-03) — 분석 행의 저장값과 공시 근거만 담는다.
 * 뉴스는 LLM 입력 제외(이용조건), 거시지표(기준금리 · 원/달러)는 넣지 않는다(작업 3 D1). 종목코드는 넣지 않는다 — 출력에 쓰이면
 * 입력에 없는 숫자로 걸린다(Phase 0 보완 ①). 판단(장 마감 후 제외 · 상한 · 표기)은 CauseSummaryPromptBuilder가 한다
 *
 * @param stockName        종목명
 * @param eventDate        이벤트 날짜
 * @param changeRate       종목 변동률(%, 저장값)
 * @param marketIndexCode  비교 지수 코드(KOSPI · KOSDAQ) — 없으면 null
 * @param marketChangeRate 지수 변동률(%) — 없으면 null(0으로 채우지 않음, 5-C)
 * @param excessRate       초과 변동(%p) — 없으면 null
 * @param closeTime        이벤트 날의 장 마감 시각 — 호출하는 쪽이 MarketCloseProperties.closeTime(eventDate)로 넘긴다
 * @param disclosures      공시 근거
 */
public record CauseSummaryInput(String stockName, LocalDate eventDate, BigDecimal changeRate, String marketIndexCode,
                                BigDecimal marketChangeRate, BigDecimal excessRate, LocalTime closeTime,
                                List<Disclosure> disclosures) {

    public CauseSummaryInput {
        Objects.requireNonNull(stockName, "stockName");
        Objects.requireNonNull(eventDate, "eventDate");
        Objects.requireNonNull(changeRate, "changeRate");
        Objects.requireNonNull(closeTime, "closeTime");
        disclosures = disclosures == null ? List.of() : List.copyOf(disclosures);
    }

    /**
     * @param id          근거 id — 같은 날짜 안의 순서(상세 화면 타임라인과 같은 기준)
     * @param title       공시 제목 원문
     * @param receiptDate 접수일 — 접수번호 앞 8자리, 형식이 틀리면 게시 시각의 날짜, 둘 다 없으면 null(추측하지 않음)
     * @param publishedAt 게시 시각 — DART는 시각을 주지 않아 null
     */
    public record Disclosure(long id, String title, LocalDate receiptDate, LocalDateTime publishedAt) {
    }

    public static CauseSummaryInput of(StockEventAnalysis analysis, List<EventSource> sources, LocalTime closeTime) {
        List<Disclosure> disclosures = sources.stream()
                .filter(s -> s.getSourceType() == SourceType.DISCLOSURE)
                .map(s -> new Disclosure(s.getId(), s.getTitle(), receiptDate(s), s.getPublishedAt()))
                .toList();
        return new CauseSummaryInput(analysis.getStockName(), analysis.getEventDate(), analysis.getChangeRate(),
                analysis.getMarketIndexCode(), analysis.getMarketChangeRate(), analysis.getExcessRate(), closeTime, disclosures);
    }

    private static LocalDate receiptDate(EventSource source) {
        if (DartReceiptNo.isValid(source.getExternalId())) {
            return DartReceiptNo.dateOf(source.getExternalId());
        }
        return source.getPublishedAt() == null ? null : source.getPublishedAt().toLocalDate();
    }
}
