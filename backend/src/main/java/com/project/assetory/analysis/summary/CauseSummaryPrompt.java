package com.project.assetory.analysis.summary;

import com.project.assetory.ai.guard.OutputGuardContext;

/**
 * 원인 요약 프롬프트 (AI-2) — OpenAiApiClient.complete(purpose, system, user)에 그대로 넘기고, 응답은 같은 guardContext로 검사한다(AI-5)
 *
 * @param system       지시문(리소스 파일)
 * @param user         코드가 만든 사실 목록
 * @param guardContext 출력 검사 컨텍스트 — user 메시지에 넣은 값만 담는다
 */
public record CauseSummaryPrompt(String system, String user, OutputGuardContext guardContext) {

    // 공시 제목 · 종목명 원문이 로그 · 예외에 찍히지 않게 길이만 (AGENTS 9장)
    @Override
    public String toString() {
        return "CauseSummaryPrompt[system=" + system.length() + "자, user=" + user.length() + "자, " + guardContext + "]";
    }
}
