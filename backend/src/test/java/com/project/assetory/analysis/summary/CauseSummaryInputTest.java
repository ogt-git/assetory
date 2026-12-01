package com.project.assetory.analysis.summary;

import com.project.assetory.analysis.domain.EventSource;
import com.project.assetory.analysis.domain.SourceType;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.domain.EvidenceStatus;
import com.project.assetory.analysis.domain.EvidenceStatusCalculator;
import com.project.assetory.market.domain.IndicatorCode;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static com.project.assetory.analysis.summary.CauseSummaryFixtures.CLOSE;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.EVENT_DATE;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * 근거 → 요약 입력 변환 (AI-2, D1) — 스프링 컨텍스트 없는 단위 테스트. 근거 엔티티는 생성 메서드가 없어(저장은 업서트로만) 리플렉션으로 만든다.
 * 테스트 전용 더미 값(접수번호 · URL · 제목)만 쓴다
 */
class CauseSummaryInputTest {

    private static EventSource source(long id, SourceType type, String title, String externalId, LocalDateTime publishedAt) {
        EventSource source = BeanUtils.instantiateClass(EventSource.class);
        ReflectionTestUtils.setField(source, "id", id);
        ReflectionTestUtils.setField(source, "sourceType", type);
        ReflectionTestUtils.setField(source, "title", title);
        ReflectionTestUtils.setField(source, "externalId", externalId);
        ReflectionTestUtils.setField(source, "publishedAt", publishedAt);
        return source;
    }

    private static StockEventAnalysis analysis() {
        StockEventAnalysis analysis = StockEventAnalysis.create("000000", "더미전자", EVENT_DATE, new BigDecimal("-7.2345"));
        analysis.assignMarketIndex(IndicatorCode.KOSPI);
        ReflectionTestUtils.setField(analysis, "analysisStatus", com.project.assetory.analysis.domain.AnalysisStatus.COLLECTING);
        analysis.applyEvidenceStatus(new BigDecimal("-0.8000"),
                new EvidenceStatusCalculator.Result(new BigDecimal("-6.4345"), EvidenceStatus.RELATED_FOUND));
        return analysis;
    }

    @Test
    @DisplayName("분석 행의 종목명 · 날짜 · 변동률 · 시장 구분 · 지수 변동률 · 초과 변동을 그대로 옮기고, 종목코드는 넣지 않는다")
    void fromAnalysis() {
        CauseSummaryInput input = CauseSummaryInput.of(analysis(), List.of(), CLOSE);

        assertThat(input.stockName()).isEqualTo("더미전자");
        assertThat(input.eventDate()).isEqualTo(EVENT_DATE);
        assertThat(input.changeRate()).isEqualByComparingTo("-7.2345");
        assertThat(input.marketIndexCode()).isEqualTo("KOSPI");
        assertThat(input.marketChangeRate()).isEqualByComparingTo("-0.8000");
        assertThat(input.excessRate()).isEqualByComparingTo("-6.4345");
        assertThat(input.closeTime()).isEqualTo(CLOSE);
        assertThat(input.disclosures()).isEmpty();
    }

    @Test
    @DisplayName("공시만 남기고 뉴스 · 거시지표는 거른다(뉴스는 LLM 입력 제외 · 거시지표 미사용, D1). 접수일은 접수번호 앞 8자리")
    void filtersAndParsesReceiptDate() {
        CauseSummaryInput input = CauseSummaryInput.of(analysis(), List.of(
                source(1, SourceType.DISCLOSURE, "공시 하나", "20261126000001", null),
                source(2, SourceType.NEWS, "기사", "https://example.com/news/1", EVENT_DATE.atTime(9, 0)),
                source(3, SourceType.MACRO, "지표", "macro-1", null),
                source(4, SourceType.DISCLOSURE, "공시 둘", "20261127000002", null)), CLOSE);

        assertThat(input.disclosures()).containsExactly(
                new CauseSummaryInput.Disclosure(1L, "공시 하나", LocalDate.of(2026, 11, 26), null),
                new CauseSummaryInput.Disclosure(4L, "공시 둘", EVENT_DATE, null));
    }

    @Test
    @DisplayName("접수번호 형식이 아니면 접수일을 추측하지 않는다(null) — 게시 시각이 있으면 그 날짜를 쓴다")
    void invalidReceiptNo() {
        CauseSummaryInput input = CauseSummaryInput.of(analysis(), List.of(
                source(1, SourceType.DISCLOSURE, "형식 오류", "not-a-receipt", null),
                source(2, SourceType.DISCLOSURE, "시각 있음", "x-2", EVENT_DATE.atTime(10, 0))), CLOSE);

        assertThat(input.disclosures()).containsExactly(
                new CauseSummaryInput.Disclosure(1L, "형식 오류", null, null),
                new CauseSummaryInput.Disclosure(2L, "시각 있음", EVENT_DATE, EVENT_DATE.atTime(10, 0)));
    }
}
