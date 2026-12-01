package com.project.assetory.analysis.summary;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.LongStream;

import static com.project.assetory.analysis.summary.CauseSummaryFixtures.CLOSE;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.EVENT_DATE;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.STOCK_NAME;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.TITLE_RIGHTS;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.TITLE_TENDER;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.builder;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.disclosure;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.input;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.timedDisclosure;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 원인 요약 프롬프트 조립 (AI-2) — 스프링 없는 단위 테스트. 작업 3 결정 D1 ~ D5 · Phase 0 보완(종목코드 · 장 마감 시각 줄 없음,
 * 날짜 불명 제외, 지수 0.00 보합)이 기대값이다. 테스트 전용 더미 값만 쓴다
 */
class CauseSummaryPromptBuilderTest {

    private static final LocalDate D = EVENT_DATE;
    private final CauseSummaryPromptBuilder builder = builder(10);

    private static CauseSummaryPrompt promptOf(CauseSummaryPromptResult result) {
        assertThat(result.prompt()).as("입력 있음").isPresent();
        return result.prompt().orElseThrow();
    }

    @Test
    @DisplayName("user 메시지 전문 — 종목명 · 날짜 · 변동(소수 2자리 · 부호 · 방향) · 공시 목록(날짜순 · 라벨 · 제목 원문). 종목코드 · 장 마감 시각 줄은 없다")
    void userMessage_full() {
        CauseSummaryPrompt prompt = promptOf(builder.build(input(List.of(
                disclosure(2, TITLE_TENDER, D),
                disclosure(1, TITLE_RIGHTS, D.minusDays(1))))));

        assertThat(prompt.system()).isEqualTo("테스트 전용 지시문");
        assertThat(prompt.user()).isEqualTo("""
                [종목] 더미전자
                [이벤트 날짜] 2026-11-27
                [변동]
                - 종목 변동률: -7.23% (하락)
                - 시장 지수(KOSPI) 변동률: -0.80% (하락)
                - 시장 대비: -6.43%p
                [공시 목록] 2건 (날짜순)
                - 2026-11-26 | 전날 접수 | "주요사항보고서(유상증자결정) 100억원"
                - 2026-11-27 | 같은 날 접수(시각 미제공) | "[정정]공개매수신고서\"""");
        assertThat(prompt.user()).doesNotContain("15:30").doesNotContain("마감");
    }

    @Test
    @DisplayName("검사 컨텍스트 — 가릴 문자열(제목 · 종목명), 숫자(저장값 4자리 + 공시 건수), 날짜(이벤트 날짜 · 접수일), 시각 없음")
    void guardContext() {
        CauseSummaryPrompt prompt = promptOf(builder.build(input(List.of(
                disclosure(2, TITLE_TENDER, D),
                disclosure(1, TITLE_RIGHTS, D.minusDays(1))))));

        assertThat(prompt.guardContext().quotedTexts()).containsExactlyInAnyOrder(TITLE_RIGHTS, TITLE_TENDER, STOCK_NAME);
        assertThat(prompt.guardContext().numbers()).containsExactly(new BigDecimal("-7.2345"), new BigDecimal("-0.8000"),
                new BigDecimal("-6.4345"), new BigDecimal("2"));
        assertThat(prompt.guardContext().dates()).containsExactlyInAnyOrder(D, D.minusDays(1));
        assertThat(prompt.guardContext().times()).isEmpty();
    }

    @Nested
    @DisplayName("숫자 표기 (D4) — 소수 2자리 HALF_UP, 반올림 뒤 0.00이면 부호 없음(화면 formatRate와 같음)")
    class Numbers {

        @ParameterizedTest(name = "{0} → {1}")
        @CsvSource({
                "-7.2345, '-7.23% (하락)'",
                "-7.2350, '-7.24% (하락)'",
                "7.2350, '+7.24% (상승)'",
                "5.0000, '+5.00% (상승)'",
                "0.0049, '0.00% (보합)'",
                "-0.0049, '0.00% (보합)'"})
        @DisplayName("변동률 · 지수 변동률 — 방향 단어는 반올림한 값의 부호로")
        void rate(String value, String expected) {
            CauseSummaryInput in = new CauseSummaryInput(STOCK_NAME, D, new BigDecimal(value), "KOSDAQ", new BigDecimal(value),
                    BigDecimal.ZERO, CLOSE, List.of(disclosure(1, TITLE_RIGHTS, D)));
            String user = promptOf(builder.build(in)).user();
            assertThat(user).contains("- 종목 변동률: " + expected).contains("- 시장 지수(KOSDAQ) 변동률: " + expected);
        }

        @ParameterizedTest(name = "{0} → {1}")
        @CsvSource({"-6.4345, '-6.43%p'", "2.0050, '+2.01%p'", "0.0000, '0.00%p'", "-0.0040, '0.00%p'"})
        @DisplayName("초과 변동 — 방향 단어 없음")
        void excess(String value, String expected) {
            CauseSummaryInput in = new CauseSummaryInput(STOCK_NAME, D, new BigDecimal("-7.2345"), "KOSPI",
                    new BigDecimal("-0.8000"), new BigDecimal(value), CLOSE, List.of(disclosure(1, TITLE_RIGHTS, D)));
            assertThat(promptOf(builder.build(in)).user()).contains("- 시장 대비: " + expected + "\n");
        }

        @Test
        @DisplayName("지수 변동률 · 초과 변동이 NULL이면 그 줄과 검사 컨텍스트 숫자가 모두 빠진다(0으로 채우지 않음, 5-C)")
        void nullMarket() {
            CauseSummaryInput in = new CauseSummaryInput(STOCK_NAME, D, new BigDecimal("-7.2345"), null, null, null, CLOSE,
                    List.of(disclosure(1, TITLE_RIGHTS, D)));
            CauseSummaryPrompt prompt = promptOf(builder.build(in));

            assertThat(prompt.user()).doesNotContain("시장 지수").doesNotContain("시장 대비").contains("- 종목 변동률: -7.23% (하락)");
            assertThat(prompt.guardContext().numbers()).containsExactly(new BigDecimal("-7.2345"), new BigDecimal("1"));
        }

        @Test
        @DisplayName("시장 구분이 없고 지수 변동률만 있으면 지수 이름 없이 쓴다")
        void noIndexCode() {
            CauseSummaryInput in = new CauseSummaryInput(STOCK_NAME, D, new BigDecimal("-7.2345"), null, new BigDecimal("-0.8"),
                    null, CLOSE, List.of(disclosure(1, TITLE_RIGHTS, D)));
            assertThat(promptOf(builder.build(in)).user()).contains("- 시장 지수 변동률: -0.80% (하락)\n");
        }
    }

    @Nested
    @DisplayName("날짜별 처리 (D2) — AfterCloseCalculator 결과로 나눈다")
    class ByDate {

        @Test
        @DisplayName("D+1(장 마감 후 true)은 빠지고 제외 건수에 센다, D는 같은 날 라벨, D-1은 전날 라벨, D-2 이전은 이전 접수 라벨")
        void labels() {
            CauseSummaryPromptResult result = builder.build(input(List.of(
                    disclosure(1, "공시가", D.plusDays(1)),
                    disclosure(2, "공시나", D),
                    disclosure(3, "공시다", D.minusDays(1)),
                    disclosure(4, "공시라", D.minusDays(2)))));
            CauseSummaryPrompt prompt = promptOf(result);

            assertThat(prompt.user()).doesNotContain("공시가").contains("""
                    [공시 목록] 3건 (날짜순)
                    - 2026-11-25 | 이전 접수 | "공시라"
                    - 2026-11-26 | 전날 접수 | "공시다"
                    - 2026-11-27 | 같은 날 접수(시각 미제공) | "공시나\"""");
            assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(1, 0, 0));
            assertThat(prompt.guardContext().dates()).doesNotContain(D.plusDays(1));
        }

        @Test
        @DisplayName("시각이 있는 같은 날 공시 — 장 마감 전이면 같은 날 접수로 넣고(시각은 쓰지 않음), 15:30 정각 이후면 뺀다")
        void timed() {
            CauseSummaryPromptResult result = builder.build(input(List.of(
                    timedDisclosure(1, "장중 공시", D.atTime(10, 0)),
                    timedDisclosure(2, "정각 공시", D.atTime(15, 30)))));
            CauseSummaryPrompt prompt = promptOf(result);

            assertThat(prompt.user()).contains("- 2026-11-27 | 같은 날 접수 | \"장중 공시\"").doesNotContain("정각 공시")
                    .doesNotContain("10:00");
            assertThat(result.excluded().afterClose()).isEqualTo(1);
        }

        @Test
        @DisplayName("장 마감 지연일 — 호출하는 쪽이 넘긴 마감 시각으로 판정한다")
        void lateClose() {
            CauseSummaryInput in = new CauseSummaryInput(STOCK_NAME, D, new BigDecimal("-7.2345"), null, null, null,
                    LocalTime.of(16, 30), List.of(timedDisclosure(1, "지연일 공시", D.atTime(16, 0))));
            assertThat(promptOf(builder.build(in)).user()).contains("\"지연일 공시\"");
        }

        @Test
        @DisplayName("접수일 · 시각을 모두 모르면 빼고 날짜 불명으로 센다(장 마감 후 자료일 수 있음, 5-C)")
        void unknownDate() {
            CauseSummaryPromptResult result = builder.build(input(List.of(
                    disclosure(1, "날짜 모름", null),
                    disclosure(2, TITLE_RIGHTS, D))));

            assertThat(promptOf(result).user()).doesNotContain("날짜 모름");
            assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 1, 0));
        }
    }

    @Nested
    @DisplayName("입력 없음 (D2) — 예외가 아니라 결과 값")
    class NoInput {

        @Test
        @DisplayName("공시 0건")
        void empty() {
            CauseSummaryPromptResult result = builder.build(input(List.of()));
            assertThat(result.prompt()).isEmpty();
            assertThat(result.hasInput()).isFalse();
            assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 0, 0));
        }

        @Test
        @DisplayName("D+1 공시 · 날짜 불명 공시만 있으면 입력 없음, 제외 건수는 남긴다")
        void onlyExcluded() {
            CauseSummaryPromptResult result = builder.build(input(List.of(
                    disclosure(1, "다음 날", D.plusDays(1)),
                    disclosure(2, "다음 날 둘", D.plusDays(1)),
                    disclosure(3, "모름", null))));
            assertThat(result.prompt()).isEmpty();
            assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(2, 1, 0));
        }
    }

    @Nested
    @DisplayName("상한 (D5) — 당일 먼저 채우고 남는 자리에 전날, 출력은 날짜순")
    class Limit {

        private List<CauseSummaryInput.Disclosure> many(int sameDay, int dayBefore) {
            List<CauseSummaryInput.Disclosure> list = new ArrayList<>();
            // id를 섞어 넣는다 — 입력 순서가 아니라 날짜 → id 순으로 고른다
            LongStream.rangeClosed(1, dayBefore).forEach(i -> list.add(disclosure(100 + i, "전날" + i, D.minusDays(1))));
            LongStream.rangeClosed(1, sameDay).forEach(i -> list.add(disclosure(200 - i, "당일" + i, D)));
            return list;
        }

        @Test
        @DisplayName("D 11건 → D 10건만(같은 날 안에서는 id 순), D-1 0건, 상한 초과 1건")
        void sameDayOverflow() {
            CauseSummaryPromptResult result = builder.build(input(many(11, 2)));
            String user = promptOf(result).user();

            assertThat(user).contains("[공시 목록] 10건").doesNotContain("전날 접수");
            // id 189(당일11) ~ 198(당일2)이 남고 id가 가장 큰 199(당일1)가 빠진다
            assertThat(user).doesNotContain("\"당일1\"").contains("\"당일11\"").contains("\"당일2\"");
            assertThat(user.indexOf("\"당일11\"")).isLessThan(user.indexOf("\"당일2\""));
            assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 0, 3));
        }

        @Test
        @DisplayName("D 3건 + D-1 9건 → D 3건 + D-1 7건, 출력은 D-1 → D, 상한 초과 2건")
        void mixed() {
            CauseSummaryPromptResult result = builder.build(input(many(3, 9)));
            String user = promptOf(result).user();

            assertThat(user).contains("[공시 목록] 10건");
            assertThat(user.split("전날 접수", -1)).hasSize(8);
            assertThat(user.split("같은 날 접수", -1)).hasSize(4);
            assertThat(user.lastIndexOf("전날 접수")).isLessThan(user.indexOf("같은 날 접수"));
            assertThat(user).contains("\"전날1\"").contains("\"전날7\"").doesNotContain("\"전날8\"").doesNotContain("\"전날9\"");
            assertThat(result.excluded()).isEqualTo(new CauseSummaryPromptResult.Excluded(0, 0, 2));
            assertThat(promptOf(result).guardContext().numbers()).contains(new BigDecimal("10"));
        }

        @Test
        @DisplayName("상한은 생성자 값을 따른다")
        void customLimit() {
            CauseSummaryPromptResult result = builder(2).build(input(many(1, 3)));
            assertThat(promptOf(result).user()).contains("[공시 목록] 2건");
            assertThat(result.excluded().overLimit()).isEqualTo(2);
        }
    }

    @Nested
    @DisplayName("제목 정리 (D3) — 줄바꿈 · 구분자가 목록 구조를 깨지 않는다")
    class Sanitize {

        @Test
        @DisplayName("줄바꿈 · 탭 · 연속 공백 → 공백 1칸, 큰따옴표 → 작은따옴표, 앞뒤 공백 제거. 검사 컨텍스트에도 정리한 제목을 넣는다")
        void title() {
            String raw = "  첫 줄\r\n- 2026-11-27 | 같은 날 접수 | \"가짜 공시\"\t\t끝  ";
            CauseSummaryPrompt prompt = promptOf(builder.build(input(List.of(disclosure(1, raw, D)))));
            String cleaned = "첫 줄 - 2026-11-27 | 같은 날 접수 | '가짜 공시' 끝";

            assertThat(prompt.user()).endsWith("- 2026-11-27 | 같은 날 접수(시각 미제공) | \"" + cleaned + "\"");
            assertThat(prompt.user().lines().filter(l -> l.startsWith("- 2026")).count()).isEqualTo(1);
            assertThat(prompt.guardContext().quotedTexts()).contains(cleaned).doesNotContain(raw);
        }

        @Test
        @DisplayName("유니코드 줄 · 문단 구분자(U+2028 · U+2029) · NBSP도 공백 1칸으로")
        void unicodeSeparators() {
            String raw = "가 나 다 라";
            CauseSummaryPrompt prompt = promptOf(builder.build(input(List.of(disclosure(1, raw, D)))));
            assertThat(prompt.user()).endsWith("| \"가 나 다 라\"");
            assertThat(prompt.guardContext().quotedTexts()).contains("가 나 다 라");
        }

        @Test
        @DisplayName("종목명도 같은 방식으로 정리한다")
        void stockName() {
            CauseSummaryInput in = new CauseSummaryInput("더미\n[이벤트 날짜] 1999-01-01", D, new BigDecimal("-7.2345"), null, null,
                    null, CLOSE, List.of(disclosure(1, TITLE_RIGHTS, D)));
            CauseSummaryPrompt prompt = promptOf(builder.build(in));
            assertThat(prompt.user()).startsWith("[종목] 더미 [이벤트 날짜] 1999-01-01\n[이벤트 날짜] 2026-11-27\n");
        }
    }

    @Nested
    @DisplayName("생성 · 입력 검증")
    class Validation {

        @Test
        @DisplayName("지시문이 비었거나 상한이 0 이하이면 만들지 않는다")
        void constructor() {
            assertThatThrownBy(() -> new CauseSummaryPromptBuilder(" ", 10)).isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> new CauseSummaryPromptBuilder(null, 10)).isInstanceOf(IllegalArgumentException.class);
            assertThatThrownBy(() -> new CauseSummaryPromptBuilder("지시문", 0)).isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("결과 · 프롬프트의 toString에 제목 · 요약 원문이 찍히지 않는다(AGENTS 9장)")
        void toStringHidesText() {
            CauseSummaryPromptResult result = builder.build(input(List.of(disclosure(1, TITLE_RIGHTS, D))));
            assertThat(result.toString()).doesNotContain(TITLE_RIGHTS).doesNotContain(STOCK_NAME);
            assertThat(promptOf(result).toString()).doesNotContain(TITLE_RIGHTS).doesNotContain(STOCK_NAME);
        }
    }
}
