package com.project.assetory.analysis.naver;

import org.springframework.web.util.HtmlUtils;

import java.util.regex.Pattern;

/**
 * 뉴스 제목 · 요약 표시 정리 — 네이버 뉴스 검색이 넣는 강조 태그와 HTML 엔티티를 화면용 텍스트로 바꾼다.
 * <p>
 * 원문은 DB(event_sources)에 그대로 두고, 응답 · 표시 단계에서만 이 함수를 쓴다. 강조 마크업 · 엔티티는 같은 글자의
 * 다른 표기라 기사 내용을 고치는 것이 아니다(작업 8 D1 — 설계 판단. 개정 검색 특약 원문을 확보하면 다시 확인).
 * <p>
 * <b>원문(DB 값)에 1회만 적용한다. 정리된 값에 다시 적용하지 않는다(멱등 아님, D6).</b>
 * 예: 원문 {@code &lt;b&gt;x}는 1회 적용하면 글자 {@code <b>x}가 되고, 한 번 더 적용하면 태그로 보고 지워 {@code x}가 된다.
 * <p>
 * 처리 순서(D5)와 이유
 * <ol>
 *   <li>{@code <b>} · {@code </b>}만 지운다(대소문자 무시, 속성 없는 형태만, D4). 실측에서 나온 태그는 이것뿐이고,
 *       {@code <인터뷰>} 같은 원문의 꺾쇠 글자를 지우지 않으려고 범위를 좁힌다.
 *       엔티티 변환보다 먼저 해야 원문의 {@code &lt;b&gt;}(글자로 쓴 꺾쇠)가 지워지지 않는다.</li>
 *   <li>{@code &apos;} → {@code '}. HtmlUtils(HTML 4.01 표)에 없어 따로 바꾼다. 3번보다 먼저 해야
 *       {@code &amp;apos;}가 두 번 풀리지 않는다.</li>
 *   <li>{@link HtmlUtils#htmlUnescape(String)} — 이름 · 숫자 엔티티. 엔티티가 아닌 {@code &}는 그대로 남는다.</li>
 *   <li>앞뒤 공백 정리 — {@link Character#isWhitespace} 공백과 U+00A0({@code &nbsp;})을 함께 지운다(D7).
 *       가운데 공백은 그대로 둔다(D3).</li>
 * </ol>
 */
public final class NaverNewsText {

    private static final Pattern BOLD_TAG = Pattern.compile("</?b>", Pattern.CASE_INSENSITIVE);
    private static final char NBSP = ' ';

    private NaverNewsText() {
    }

    /** @param raw 원문(DB 값). null이면 null */
    public static String plain(String raw) {
        if (raw == null) return null;
        String noTag = BOLD_TAG.matcher(raw).replaceAll("");
        String unescaped = HtmlUtils.htmlUnescape(noTag.replace("&apos;", "'"));
        return trimWithNbsp(unescaped);
    }

    private static String trimWithNbsp(String value) {
        int start = 0;
        int end = value.length();
        while (start < end && isSpace(value.charAt(start))) start++;
        while (end > start && isSpace(value.charAt(end - 1))) end--;
        return value.substring(start, end);
    }

    private static boolean isSpace(char c) {
        return c == NBSP || Character.isWhitespace(c);
    }
}
