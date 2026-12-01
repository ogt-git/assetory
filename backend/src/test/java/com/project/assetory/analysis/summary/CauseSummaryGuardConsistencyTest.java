package com.project.assetory.analysis.summary;

import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardResult;
import com.project.assetory.ai.guard.OutputRule;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static com.project.assetory.analysis.summary.CauseSummaryFixtures.EVENT_DATE;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.TITLE_RECOMMEND;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.TITLE_RIGHTS;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.TITLE_TENDER;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.builder;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.disclosure;
import static com.project.assetory.analysis.summary.CauseSummaryFixtures.input;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * 조립기가 만든 검사 컨텍스트 × 실제 출력 검사기 정합성 (AI-2 ↔ AI-3). 검사 패턴은 실제 application.yml에서 읽는다.
 * 요약 문장은 지어낸 예시다(실제 LLM 응답 원문 아님). 공시 제목은 더미 값 — 테스트 전용
 */
class CauseSummaryGuardConsistencyTest {

    private static LlmOutputGuard guard;
    private static CauseSummaryPrompt prompt;

    @BeforeAll
    static void setUp() {
        guard = CauseSummaryFixtures.guard();
        prompt = builder(10).build(input(List.of(
                disclosure(1, TITLE_RIGHTS, EVENT_DATE.minusDays(1)),
                disclosure(2, TITLE_TENDER, EVENT_DATE),
                disclosure(3, TITLE_RECOMMEND, EVENT_DATE)))).prompt().orElseThrow();
    }

    private static OutputGuardResult check(String summary) {
        return guard.check(summary, prompt.guardContext());
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "더미전자는 11월 27일 -7.23% 하락했습니다. 같은 날 \"[정정]공개매수신고서\" 공시가 있었습니다. 시장 대비로는 -6.43%p였습니다.",
            "2026-11-27 더미전자 주가는 7.23% 내렸고 같은 시점 KOSPI는 0.80% 하락했습니다. 전날 \"주요사항보고서(유상증자결정) 100억원\" 공시가 있었습니다.",
            "같은 날과 전날에 걸쳐 공시 3건이 있었습니다. 종목 변동률은 -7.2%였습니다.",
            "같은 날 \"사외이사후보추천위원회 설치 결정\" 공시가 있었습니다."})
    @DisplayName("예상 정상 요약 · 제목 전체 인용(숫자 · 공개매수 · 추천 포함) · 반올림 · 날짜 형식이 통과한다")
    void normalSummaries_pass(String summary) {
        assertThat(check(summary).violations()).isEmpty();
    }

    @Test
    @DisplayName("제목 속 숫자를 떼어 써도 통과한다(가린 문자열 안 숫자도 입력 숫자)")
    void titleNumberAlone_passes() {
        assertThat(check("전날 100억원 규모의 유상증자 결정 공시가 있었습니다.").violations()).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "더미전자는 9.15% 하락했습니다.",
            "같은 날 공시 5건이 있었습니다.",
            "11월 20일 공시가 있었습니다.",
            "장 마감 15:30 이후 공시가 있었습니다."})
    @DisplayName("user 메시지와 제목 어디에도 없는 숫자 · 건수 · 날짜 · 시각은 걸러진다")
    void ungrounded_rejected(String summary) {
        assertThat(check(summary).violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);
    }

    @Test
    @DisplayName("종목코드는 메시지에 없으므로 쓰면 걸러진다(Phase 0 보완 ① — 메시지에 넣지 않는 이유)")
    void tickerNotGrounded() {
        assertThat(check("더미전자(123456)는 하락했습니다.").violations()).containsExactly(OutputRule.UNGROUNDED_NUMBER);
    }

    @Test
    @DisplayName("제목 일부만 인용하면 가려지지 않아 제목 속 금지어에 걸린다 — 지시문 5번(제목 전체 인용)이 필요한 이유")
    void partialTitleQuote_caught() {
        assertThat(check("같은 날 사외이사후보추천위원회 관련 공시가 있었습니다.").violations()).containsExactly(OutputRule.SOLICIT);
    }

    /**
     * 검사기 한계 — 숫자 종류 미구분, 개선 시 이 테스트를 뒤집는다.
     * 제목 속 "100"(억원)을 변동률처럼 써도 지금은 통과한다(LlmOutputGuard 클래스 주석의 한계)
     */
    @Test
    @DisplayName("[알려진 한계] 제목 속 숫자를 다른 의미로 써도 통과한다 — 검사기 한계(숫자 종류 미구분), 개선 시 뒤집는다")
    void knownLimitation_titleNumberMisused_passes() {
        assertThat(check("더미전자 주가는 100% 하락했습니다.").violations()).isEmpty();
    }
}
