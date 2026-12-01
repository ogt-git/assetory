package com.project.assetory.ops.service;

/**
 * 운영 알림 종류 (작업 14 D11) — 억제는 종류(+ 소스)마다 따로 센다
 */
public enum OpsAlertType {
    /** 일일 배치 중단(거래일 판정 불가 · 장 마감 가드 전 실행) 또는 예상 밖 예외 */
    BATCH_FAILED("일일 배치 실패"),
    /** 시세 수집 중단 · CODEF 대상 계좌 전부 실패 · 같은 소스 수집 오류 연속 */
    EXTERNAL_API_DOWN("외부 API 장애"),
    /** 재시도하지 않는 LLM 오류(AUTH · BAD_REQUEST · QUOTA_EXCEEDED · CONFIG_MISSING)로 요약을 멈춤 — 재시도 실행 · BAT-1 */
    RETRY_STOPPED("요약 실행 중단"),
    /** LLM 전역 예산 소진 — 요약을 건너뜀 */
    LLM_BUDGET_EXHAUSTED("LLM 전역 예산 소진");

    private final String label;

    OpsAlertType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }
}
