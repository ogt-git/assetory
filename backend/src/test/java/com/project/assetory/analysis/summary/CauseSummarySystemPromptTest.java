package com.project.assetory.analysis.summary;

import com.project.assetory.ai.guard.OutputGuardProperties;
import com.project.assetory.analysis.config.AnalysisConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.ClassPathResource;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * 원인 요약 지시문 리소스 · 기동 시 로딩 (AI-2, 작업 3 D3 · D6). 금지 표현 기준은 두 가지다 —
 * ① 실제 application.yml의 출력 검사 패턴(assetory.ai.output-guard, 스프링 없이 바인딩) ② CLAUDE.md 5-D grep 단어
 */
class CauseSummarySystemPromptTest {

    // CLAUDE.md "검증 방법" — 사용자 문구 · LLM 프롬프트의 5-D 금지 표현 grep 단어
    private static final List<String> FORBIDDEN_WORDS = List.of("때문에", "추천", "매수", "매도");

    private static String systemPrompt() {
        return CauseSummaryConfig.loadSystemPrompt(new ClassPathResource(CauseSummaryConfig.SYSTEM_PROMPT_PATH));
    }

    @Test
    @DisplayName("리소스 prompts/cause-summary-system.txt를 UTF-8로 읽고, 비어 있지 않으며 핵심 규칙이 들어 있다")
    void loads() {
        String prompt = systemPrompt();

        assertThat(prompt).isNotBlank()
                .contains("같은 날 접수(시각 미제공)")   // 조립기 라벨과 같은 문자열 (D2)
                .contains(CauseSummaryPromptBuilder.SAME_DAY_NO_TIME)
                .contains("[공시 목록]")              // user 메시지 머리말과 같은 이름 (인젝션 대비 문단)
                .contains("큰따옴표 안에 그대로");      // 제목 전체 인용 (정합성 테스트 partialTitleQuote_caught)
    }

    @Test
    @DisplayName("5-D 금지어 0건 — CLAUDE.md grep 단어")
    void noForbiddenWords() {
        String prompt = systemPrompt();
        assertThat(FORBIDDEN_WORDS).allSatisfy(word -> assertThat(prompt).doesNotContain(word));
    }

    @Test
    @DisplayName("5-D 금지어 0건 — 실제 출력 검사 패턴(CAUSAL · SOLICIT · FORECAST) 어느 것도 지시문에서 찾지 못한다")
    void noGuardPatternMatches() {
        String prompt = systemPrompt();
        OutputGuardProperties properties = CauseSummaryFixtures.guardProperties();
        List<String> patterns = Stream.of(properties.causal(), properties.solicit(), properties.forecast())
                .flatMap(List::stream).toList();

        assertThat(patterns).isNotEmpty()
                .allSatisfy(regex -> assertThat(Pattern.compile(regex).matcher(prompt).find()).as(regex).isFalse());
    }

    @Test
    @DisplayName("파일이 없으면 실패한다")
    void missing() {
        assertThatThrownBy(() -> CauseSummaryConfig.loadSystemPrompt(new ClassPathResource("prompts/no-such-file.txt")))
                .isInstanceOf(IllegalStateException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "  \n\t "})
    @DisplayName("파일이 비어 있거나 공백뿐이면 실패한다")
    void blank(String content) {
        assertThatThrownBy(() -> CauseSummaryConfig.loadSystemPrompt(
                new ByteArrayResource(content.getBytes(StandardCharsets.UTF_8), "테스트 전용 빈 지시문")))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    @DisplayName("빈 생성 — 실제 application.yml · 리소스로 조립기 빈이 만들어지고, 상한은 설정값을 따른다")
    void bean() {
        new ApplicationContextRunner()
                .withInitializer(new ConfigDataApplicationContextInitializer())
                .withUserConfiguration(AnalysisConfig.class, CauseSummaryConfig.class)
                .withPropertyValues("ASSETORY_ANALYSIS_SUMMARY_MAX_DISCLOSURES=1")
                .run(context -> {
                    assertThat(context).hasNotFailed().hasSingleBean(CauseSummaryPromptBuilder.class);
                    CauseSummaryPromptResult result = context.getBean(CauseSummaryPromptBuilder.class).build(
                            CauseSummaryFixtures.input(List.of(
                                    CauseSummaryFixtures.disclosure(1, "공시 하나", CauseSummaryFixtures.EVENT_DATE),
                                    CauseSummaryFixtures.disclosure(2, "공시 둘", CauseSummaryFixtures.EVENT_DATE))));
                    assertThat(result.prompt().orElseThrow().system()).isEqualTo(systemPrompt());
                    assertThat(result.excluded().overLimit()).isEqualTo(1);
                });
    }
}
