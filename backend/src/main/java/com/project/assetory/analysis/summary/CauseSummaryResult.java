package com.project.assetory.analysis.summary;

import com.project.assetory.ai.openai.OpenAiErrorType;
import com.project.assetory.analysis.domain.AnalysisStatus;

/**
 * 원인 요약 1건 결과 (작업 7, AI-5) — 재시도 실행이 결과별 건수를 센다. 요약 · 프롬프트 원문은 담지 않는다.
 *
 * @param outcome   결과
 * @param status    처리 뒤 분석 상태(분석이 없으면 null)
 * @param errorType 호출 실패 유형 — FAILED일 때만
 */
public record CauseSummaryResult(Outcome outcome, AnalysisStatus status, OpenAiErrorType errorType) {

    public enum Outcome {
        /** COLLECTING · FAILED → ANALYZED, 연결 이벤트 summary_provided 일괄 true */
        SUMMARIZED,
        /** 이미 ANALYZED — 호출 0회(FR-AI-09) */
        ALREADY,
        /** 분석이 없거나 COLLECTING도 재시도 가능한 FAILED도 아님 */
        NOT_TARGET,
        /** 분석 락 사용 중 — 상태 그대로, 다음 실행에서 다시 */
        SKIPPED_LOCKED,
        /** 키 · 모델 없음 — 상태 · 한도 그대로(D1) */
        SKIPPED_NO_KEY,
        /** 넣을 공시 없음(모두 장 마감 후 등) — COLLECTING이면 SUMMARY_SKIPPED, FAILED면 그대로(D7) */
        SKIPPED_NO_INPUT,
        /** 차감 후보 0명(소급 · 비활성뿐) — COLLECTING이면 SUMMARY_SKIPPED, FAILED면 그대로(D7) */
        SKIPPED_NO_CANDIDATE,
        /** 사용자 한도 초과 — COLLECTING이면 SUMMARY_SKIPPED, FAILED면 그대로(D2) */
        SKIPPED_QUOTA,
        /** 전역 예산 초과 — 처리는 SKIPPED_QUOTA와 같음(D2). 운영 로그에서 원인을 나누려고 따로 둔다 */
        SKIPPED_BUDGET,
        /** 상한 확인 불가(Redis 장애) — 호출하지 않고 상태 그대로(fail-closed) */
        DEFERRED,
        /** 호출 실패 → FAILED(시도 +1). 재시도하지 않는 유형이면 실행 중단 신호(D4) */
        FAILED,
        /** 출력 검사 탈락 → FAILED(시도 +1, 토큰 기록), 요약 미저장 */
        REJECTED,
        /** 쓰기 직전 다시 읽은 상태가 대상이 아님 — 아무것도 쓰지 않고, 이미 쓴 한도는 되돌리지 않는다(D8) */
        STALE
    }

    public static CauseSummaryResult of(Outcome outcome, AnalysisStatus status) {
        return new CauseSummaryResult(outcome, status, null);
    }

    /** 재시도하지 않는 호출 오류(AUTH · BAD_REQUEST · QUOTA_EXCEEDED · CONFIG_MISSING) — 모든 분석에 똑같이 반복되므로 그 실행의 요약을 멈춘다(D4) */
    public boolean stopsRun() {
        return errorType != null && !errorType.isRetryable();
    }
}
