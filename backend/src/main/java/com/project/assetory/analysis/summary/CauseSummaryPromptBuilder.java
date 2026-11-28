package com.project.assetory.analysis.summary;

import com.project.assetory.ai.guard.OutputGuardContext;
import com.project.assetory.analysis.domain.AfterCloseCalculator;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Pattern;

/**
 * 원인 요약 프롬프트 조립기 (AI-2, FR-CA-03 · 08) — 스프링 없는 순수 클래스. 지시문은 생성자로 받는다(파일 로딩은 설정 쪽 빈).
 * 같은 입력에서 user 메시지와 출력 검사 컨텍스트를 함께 만들어, 검사기가 "메시지에 넣은 값"만 허용하게 한다.
 *
 * 공시 처리 (작업 3 D2 · D5):
 * - AfterCloseCalculator로 나눈다 — true(장 마감 후)는 뺀다, null(같은 날 · 시각 없음)은 "같은 날 접수(시각 미제공)", false는 접수일과 함께
 * - 접수일 · 시각을 모두 모르면 뺀다(장 마감 후 자료일 수 있음, 5-C)
 * - 상한: 이벤트 날에 가까운 날짜부터(당일 → 전날 → …) 채운다. 같은 날짜 안은 상세 화면 타임라인과 같이 시각(없으면 뒤) → id
 * - 출력은 고른 공시를 날짜 오름차순으로
 * 숫자 (D4): 소수 2자리 HALF_UP, 반올림 뒤 0.00이면 부호 없음(화면 formatRate와 같음). 검사 컨텍스트에는 저장값을 넘긴다. NULL이면 줄째 뺀다.
 * 장 마감 시각 · 종목코드는 메시지에 쓰지 않는다(Phase 0 보완 ① ②) — 검사 컨텍스트 times는 비어 있다
 */
public class CauseSummaryPromptBuilder {

    static final String SAME_DAY_NO_TIME = "같은 날 접수(시각 미제공)";
    static final String SAME_DAY = "같은 날 접수";
    static final String DAY_BEFORE = "전날 접수";
    static final String EARLIER = "이전 접수";

    // \s는 ASCII 공백만 — 유니코드 줄 · 문단 구분자(U+2028 · U+2029) · NBSP도 줄을 나눌 수 있어 \p{Z}를 더한다
    private static final Pattern WHITESPACE = Pattern.compile("[\\s\\p{Z}]+");

    private static final Comparator<Candidate> SAME_DATE_ORDER = Comparator
            .comparing((Candidate c) -> c.disclosure().publishedAt(), Comparator.nullsLast(Comparator.naturalOrder()))
            .thenComparingLong(c -> c.disclosure().id());

    private final String systemPrompt;
    private final int maxDisclosures;

    public CauseSummaryPromptBuilder(String systemPrompt, int maxDisclosures) {
        if (systemPrompt == null || systemPrompt.isBlank()) {
            throw new IllegalArgumentException("지시문이 비어 있다");
        }
        if (maxDisclosures <= 0) {
            throw new IllegalArgumentException("공시 상한은 1 이상이어야 한다");
        }
        this.systemPrompt = systemPrompt;
        this.maxDisclosures = maxDisclosures;
    }

    public CauseSummaryPromptResult build(CauseSummaryInput input) {
        int afterClose = 0;
        int unknownDate = 0;
        List<Candidate> candidates = new ArrayList<>();
        for (CauseSummaryInput.Disclosure d : input.disclosures()) {
            if (d.receiptDate() == null && d.publishedAt() == null) {
                unknownDate++;
                continue;
            }
            Boolean after = AfterCloseCalculator.afterClose(d.receiptDate(), d.publishedAt(), input.eventDate(), input.closeTime());
            if (Boolean.TRUE.equals(after)) {
                afterClose++;
                continue;
            }
            LocalDate date = d.publishedAt() != null ? d.publishedAt().toLocalDate() : d.receiptDate();
            candidates.add(new Candidate(d, date, label(date, input.eventDate(), after)));
        }

        List<Candidate> selected = candidates.stream()
                .sorted(Comparator.comparing(Candidate::date, Comparator.reverseOrder()).thenComparing(SAME_DATE_ORDER))
                .limit(maxDisclosures)
                .sorted(Comparator.comparing(Candidate::date).thenComparing(SAME_DATE_ORDER))
                .toList();
        CauseSummaryPromptResult.Excluded excluded =
                new CauseSummaryPromptResult.Excluded(afterClose, unknownDate, candidates.size() - selected.size());
        if (selected.isEmpty()) {
            return new CauseSummaryPromptResult(Optional.empty(), excluded);
        }
        return new CauseSummaryPromptResult(Optional.of(prompt(input, selected)), excluded);
    }

    private CauseSummaryPrompt prompt(CauseSummaryInput input, List<Candidate> selected) {
        String stockName = clean(input.stockName());
        List<String> quoted = new ArrayList<>();
        List<BigDecimal> numbers = new ArrayList<>();
        Set<LocalDate> dates = new LinkedHashSet<>();
        quoted.add(stockName);
        dates.add(input.eventDate());

        StringBuilder user = new StringBuilder();
        user.append("[종목] ").append(stockName).append('\n');
        user.append("[이벤트 날짜] ").append(input.eventDate()).append('\n');
        user.append("[변동]\n");
        user.append("- 종목 변동률: ").append(rateWithDirection(input.changeRate())).append('\n');
        numbers.add(input.changeRate());
        if (input.marketChangeRate() != null) {
            String index = input.marketIndexCode() == null ? "시장 지수" : "시장 지수(" + input.marketIndexCode() + ")";
            user.append("- ").append(index).append(" 변동률: ").append(rateWithDirection(input.marketChangeRate())).append('\n');
            numbers.add(input.marketChangeRate());
        }
        if (input.excessRate() != null) {
            user.append("- 시장 대비: ").append(signed(input.excessRate())).append("%p\n");
            numbers.add(input.excessRate());
        }
        user.append("[공시 목록] ").append(selected.size()).append("건 (날짜순)");
        numbers.add(BigDecimal.valueOf(selected.size()));
        for (Candidate c : selected) {
            String title = clean(c.disclosure().title());
            quoted.add(title);
            dates.add(c.date());
            user.append("\n- ").append(c.date()).append(" | ").append(c.label()).append(" | \"").append(title).append('"');
        }
        return new CauseSummaryPrompt(systemPrompt, user.toString(),
                new OutputGuardContext(quoted, numbers, List.copyOf(dates), List.of()));
    }

    private static String label(LocalDate date, LocalDate eventDate, Boolean afterClose) {
        if (date.isEqual(eventDate)) {
            return afterClose == null ? SAME_DAY_NO_TIME : SAME_DAY;
        }
        return date.isEqual(eventDate.minusDays(1)) ? DAY_BEFORE : EARLIER;
    }

    private static String rateWithDirection(BigDecimal rate) {
        BigDecimal rounded = rate.setScale(2, RoundingMode.HALF_UP);
        String direction = rounded.signum() > 0 ? "상승" : rounded.signum() < 0 ? "하락" : "보합";
        return signed(rate) + "% (" + direction + ")";
    }

    // 소수 2자리 HALF_UP — 반올림 뒤 0.00이면 부호를 붙이지 않는다(frontend formatRate와 같은 규칙)
    private static String signed(BigDecimal value) {
        BigDecimal rounded = value.setScale(2, RoundingMode.HALF_UP);
        if (rounded.signum() == 0) {
            return rounded.abs().toPlainString();
        }
        return (rounded.signum() > 0 ? "+" : "-") + rounded.abs().toPlainString();
    }

    // 줄바꿈 · 탭 · 연속 공백 → 공백 1칸, 큰따옴표 → 작은따옴표 — 제목이 목록 줄 · 인용 구조를 깨지 않게 (D3)
    private static String clean(String text) {
        return WHITESPACE.matcher(text.replace('"', '\'')).replaceAll(" ").strip();
    }

    private record Candidate(CauseSummaryInput.Disclosure disclosure, LocalDate date, String label) {
    }
}
