package com.project.assetory.analysis.summary;

import java.util.Optional;

/**
 * 조립 결과 (AI-2) — "입력 없음"은 예외가 아니라 prompt가 비어 있는 결과다. 받은 쪽(AI-5)이 COLLECTING → SUMMARY_SKIPPED(skipSummary)로 둔다.
 * 조립기는 로그를 남기지 않는다 — 제외 건수는 호출하는 쪽이 로그로 남긴다
 *
 * @param prompt   프롬프트 — 넣을 공시가 0건이면 비어 있음
 * @param excluded 넣지 않은 공시 건수
 */
public record CauseSummaryPromptResult(Optional<CauseSummaryPrompt> prompt, Excluded excluded) {

    /**
     * @param afterClose  장 마감 후 공개(이벤트 다음 날 이후 · 같은 날 장 마감 시각 이후) — 당일 원인처럼 보이지 않게 뺀다(5-C)
     * @param unknownDate 접수일 · 시각을 모두 모름 — 장 마감 후 자료일 수 있어 뺀다
     * @param overLimit   상한(assetory.analysis.summary.max-disclosures) 초과
     */
    public record Excluded(int afterClose, int unknownDate, int overLimit) {
    }

    public boolean hasInput() {
        return prompt.isPresent();
    }
}
