package com.project.assetory.analysis.naver;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

// 뉴스 제목 · 요약 표시 정리 — 응답 단계, 원문(DB 값)에 1회만 적용 (작업 8 D4 ~ D7). 값은 테스트 전용 문장
class NaverNewsTextTest {

    private static final String NBSP = " ";

    @Test
    @DisplayName("강조 태그 제거 · 엔티티 변환 — 네이버 실응답 형태")
    void typical() {
        assertThat(NaverNewsText.plain("<b>삼성전자</b>, 자사주 &quot;매입&quot;")).isEqualTo("삼성전자, 자사주 \"매입\"");
    }

    @Test
    @DisplayName("<b> · </b>는 대소문자 무시로 지운다 (D4)")
    void boldTagCaseInsensitive() {
        assertThat(NaverNewsText.plain("<B>테스트</B> 전용 <b>제목</b>")).isEqualTo("테스트 전용 제목");
    }

    @Test
    @DisplayName("b가 아닌 꺾쇠 문자열은 그대로 둔다 — <인터뷰> · <br> · <bold> · <b class> (D4)")
    void nonBoldAngleBracketsKept() {
        assertThat(NaverNewsText.plain("<인터뷰> 테스트 전용<br>")).isEqualTo("<인터뷰> 테스트 전용<br>");
        assertThat(NaverNewsText.plain("<bold>x</bold>")).isEqualTo("<bold>x</bold>");
        assertThat(NaverNewsText.plain("<b class=\"k\">x</b>")).isEqualTo("<b class=\"k\">x");
    }

    @ParameterizedTest(name = "{0} → {1}")
    @CsvSource(delimiter = '|', quoteCharacter = '`', value = {
            "&quot;    | \"",
            "&amp;     | &",
            "&lt;      | <",
            "&gt;      | >",
            "&#39;     | '",
            "&#x27;    | '",
            "&apos;    | '",
    })
    @DisplayName("엔티티 → 문자 (&apos;는 HtmlUtils 표에 없어 따로 처리, D5 ②)")
    void entities(String raw, String expected) {
        assertThat(NaverNewsText.plain("가" + raw + "나")).isEqualTo("가" + expected + "나");
    }

    @Test
    @DisplayName("&amp;apos;는 한 번만 풀린다 → &apos; (D5: &apos; 처리를 htmlUnescape 전에)")
    void ampAposUnescapedOnce() {
        assertThat(NaverNewsText.plain("&amp;apos;")).isEqualTo("&apos;");
    }

    @Test
    @DisplayName("글자로 쓴 꺾쇠 &lt;b&gt;는 지우지 않는다 — 1회 적용하면 <b> 글자로 남는다 (D5 ① → ③ 순서)")
    void escapedBoldKeptAsText() {
        assertThat(NaverNewsText.plain("&lt;b&gt;x")).isEqualTo("<b>x");
    }

    @Test
    @DisplayName("원문에 1회만 적용 — 정리된 값에 다시 적용하면 결과가 달라진다(멱등 아님, D6)")
    void appliedOnceOnly_notIdempotent() {
        String once = NaverNewsText.plain("&lt;b&gt;x");
        assertThat(once).isEqualTo("<b>x");
        assertThat(NaverNewsText.plain(once)).isEqualTo("x");

        String onceQuot = NaverNewsText.plain("&amp;quot;");
        assertThat(onceQuot).isEqualTo("&quot;");
        assertThat(NaverNewsText.plain(onceQuot)).isEqualTo("\"");
    }

    @Test
    @DisplayName("앞뒤 &nbsp; · 공백은 지우고, 가운데 &nbsp;는 U+00A0으로 남긴다 (D3 · D7)")
    void nbspTrimmedOnlyAtEnds() {
        assertThat(NaverNewsText.plain("&nbsp; 테스트&nbsp;전용 &nbsp;")).isEqualTo("테스트" + NBSP + "전용");
        assertThat(NaverNewsText.plain(NBSP + "\t 원문 " + NBSP)).isEqualTo("원문");
    }

    @Test
    @DisplayName("엔티티가 아닌 & · 세미콜론 없는 엔티티 · 잘린 엔티티는 그대로 둔다")
    void nonEntityAmpersandKept() {
        assertThat(NaverNewsText.plain("A&B")).isEqualTo("A&B");
        assertThat(NaverNewsText.plain("&quot 테스트")).isEqualTo("&quot 테스트");
        assertThat(NaverNewsText.plain("테스트 전용 &qu")).isEqualTo("테스트 전용 &qu");
    }

    @Test
    @DisplayName("태그 없는 문장 · 내부 연속 공백은 그대로 (D3)")
    void plainTextUnchanged() {
        assertThat(NaverNewsText.plain("테스트 전용  기사   요약")).isEqualTo("테스트 전용  기사   요약");
    }

    @Test
    @DisplayName("null → null, 빈 문자열 → 빈 문자열, 공백뿐 → 빈 문자열")
    void nullAndBlank() {
        assertThat(NaverNewsText.plain(null)).isNull();
        assertThat(NaverNewsText.plain("")).isEmpty();
        assertThat(NaverNewsText.plain("  " + NBSP + " ")).isEmpty();
        assertThat(NaverNewsText.plain("<b></b>")).isEmpty();
    }
}
