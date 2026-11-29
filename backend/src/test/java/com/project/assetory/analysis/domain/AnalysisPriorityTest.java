package com.project.assetory.analysis.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 분석 처리 우선순위 (AI-6, FR-AI-04) — 스프링 없는 단위 테스트. |변동률| 큰 순 → created_at 오래된 순 → id.
 * 종목코드 · 시각은 테스트 전용 더미 값
 */
class AnalysisPriorityTest {

    private static final LocalDateTime T = LocalDateTime.of(2026, 11, 27, 16, 0);

    private static StockEventAnalysis analysis(long id, String changeRate, LocalDateTime createdAt) {
        StockEventAnalysis a = StockEventAnalysis.create("T" + id, "테스트 종목", LocalDate.of(2026, 11, 27), new BigDecimal(changeRate));
        ReflectionTestUtils.setField(a, "id", id);
        ReflectionTestUtils.setField(a, "createdAt", createdAt);
        return a;
    }

    private static List<Long> sorted(StockEventAnalysis... analyses) {
        List<StockEventAnalysis> list = new ArrayList<>(List.of(analyses));
        list.sort(AnalysisPriority.ORDER);
        return list.stream().map(StockEventAnalysis::getId).toList();
    }

    @Test
    @DisplayName("상승 · 하락을 절댓값으로 비교해 큰 순")
    void absoluteChange() {
        assertThat(sorted(analysis(1, "5.5", T), analysis(2, "-9.1", T.plusMinutes(1)), analysis(3, "7.0", T.plusMinutes(2))))
                .containsExactly(2L, 3L, 1L);
    }

    @Test
    @DisplayName("|변동률|이 같으면 created_at 오래된 순, 그것도 같으면 id 순 — 부호 · 자릿수(6.0 = 6.0000)는 보지 않는다")
    void tieBreakers() {
        assertThat(sorted(analysis(4, "-6.0", T.plusMinutes(5)), analysis(5, "6.0000", T.plusMinutes(4)),
                analysis(7, "6.0", T.plusMinutes(4)), analysis(6, "-6", T.plusMinutes(4))))
                .containsExactly(5L, 6L, 7L, 4L);
    }

    @Test
    @DisplayName("변동률은 NOT NULL 컬럼 — null이면 계약 위반 예외(정렬 결과를 지어내지 않는다)")
    void nullChangeRate() {
        StockEventAnalysis broken = analysis(1, "5.0", T);
        ReflectionTestUtils.setField(broken, "changeRate", null);
        assertThatThrownBy(() -> sorted(broken, analysis(2, "6.0", T))).isInstanceOf(IllegalStateException.class);
    }
}
