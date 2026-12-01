import type { EvidenceStatus, IndexCode } from '@/features/analysis/api'
import type { NotSummarizedReason } from '@/features/analysis/status'

/*
 * S-04 원인 분석 상세 문구 (03 §5) — 화면 문구는 이 파일에만 둔다.
 * AGENTS 5-D: 인과 단정 · 매매 권유 · 범위 밖 단정을 쓰지 않는다. 요약 생성 횟수 · 비용 같은 사용량 표현을 쓰지 않는다(FR-AI-10).
 * 숫자는 API 값만 쓴다 — 여기서는 표시 형식만 바꾼다(다시 계산하지 않는다).
 */

/** 근거 상태 3종 (03 "근거 상태 표시") */
export const EVIDENCE_STATUS_COPY: Record<
  EvidenceStatus,
  { label: string; description: string }
> = {
  RELATED_FOUND: {
    label: '관련 근거 확인',
    description: '같은 시점에 이런 공시 · 보도가 있었습니다',
  },
  MARKET_MOVE: {
    label: '시장 · 업종 동반 움직임',
    description: '시장 전체가 함께 움직였습니다',
  },
  NOT_FOUND: {
    label: '관련 근거 확인 불가',
    description: '관련 근거를 찾지 못했습니다',
  },
}

/** 묶음 A — 사용자 호출 상한 · 전역 예산 초과 · LLM 실패 · 출력 검사 탈락 · 요약 대기 만료 · 차감 후보 없음 (03, D4) */
export const SUMMARY_UNAVAILABLE =
  '요약을 준비하지 못했어요. 근거를 직접 확인해보세요'

/** 묶음 B — 요약 대상이 아닌 경우. 03은 "요약 없이 근거 · 같은 날 보도 · 시장 비교"만 정해 문장은 제안 */
export const NOT_SUMMARIZED_COPY: Record<NotSummarizedReason, string> = {
  BACKFILLED: '연동 전 이벤트라 요약 없이 근거와 시장 비교를 보여드려요',
  NO_DISCLOSURE:
    '같은 날 공시가 없어 요약 없이 같은 날 보도와 시장 비교를 보여드려요',
  AFTER_CLOSE_ONLY:
    '공시가 모두 장 마감 후 공개돼 요약 없이 근거와 시장 비교를 보여드려요',
}

/** 수집 중(PENDING · COLLECTING) — 제안 */
export const SUMMARY_PREPARING = '근거를 모으는 중이에요. 요약은 준비 중입니다'

/** 요약 블록 제목 · 출처 표시 — 제안 */
export const SUMMARY_TITLE = '원인 후보 요약'
export const SUMMARY_NOTE = 'AI가 아래 공시를 바탕으로 정리한 문장입니다'

/** 내 변동 — 소급 이벤트는 금액 대신 안내 (03 "연동 전 이벤트") */
export const BACKFILLED_LABEL = '연동 전 이벤트'
export const BACKFILLED_NOTE =
  '연동하기 전 날짜라 내 평가금액 변동은 보여드리지 않아요'

/** 공시 타임라인 · 같은 날 보도 */
export const DISCLOSURE_TITLE = '근거 타임라인(공시)'
export const NEWS_TITLE = '같은 날 보도 (네이버 뉴스)'
export const NEWS_NOTE = '요약에 쓰지 않는 참고 기사입니다'
export const NO_TIME_LABEL = '시각 미제공'
export const AFTER_CLOSE_LABEL = '장 마감 후'
export const ORIGINAL_LINK = '원문'
export const NO_DISCLOSURES = '이 날 확인된 공시가 없습니다'
export const NO_NEWS = '이 날 확인된 보도가 없습니다'
/** 03 "같은 날 보도의 보관 기간(20일) 지남" */
export const NEWS_EXPIRED = '보관 기간이 지난 기사는 표시하지 않습니다'

/** 시장 비교 */
export const MARKET_TITLE = '시장 비교'
export const MY_STOCK_LABEL = '내 종목'
export const NO_INDEX = '지수 정보 없음'

/**
 * 시장 대비 문장 (D7) — 초과 변동 저장값(excessRate)과 그 기준 지수(indexCode)로만 만든다. 토글로 다른 지수를 골라도 바뀌지 않는다.
 * 예: ('KOSPI', -6.43) → "KOSPI보다 6.43%p 더 하락했습니다". 값이 없으면 "지수 정보 없음"
 */
export function marketComparisonSentence(
  indexCode: IndexCode | null,
  excessRate: number | null,
): string {
  if (
    indexCode === null ||
    excessRate === null ||
    !Number.isFinite(excessRate)
  ) {
    return NO_INDEX
  }
  const gap = Math.abs(excessRate).toFixed(2)
  // 지수 이름에 따라 조사(와 · 과)가 달라져 "대비"로 쓴다
  if (Number(gap) === 0) return `${indexCode} 대비 같은 폭으로 움직였습니다`
  return `${indexCode}보다 ${gap}%p 더 ${excessRate > 0 ? '상승' : '하락'}했습니다`
}

/** 지난 이벤트 · 하단 이동 */
export const PAST_EVENTS_TITLE = '이 종목의 지난 이벤트'
export const NO_PAST_EVENTS = '지난 이벤트가 없습니다'
export const VIEW_IN_RECORDS = '자산 기록에서 보기'

/** 조회 상태 — 제안 */
export const NOT_FOUND_TITLE = '이벤트를 찾을 수 없어요'
export const NOT_FOUND_NOTE = '주소가 바뀌었거나 내 이벤트가 아닐 수 있어요'
export const BACK_TO_RECORDS = '자산 기록으로'
export const LOAD_FAILED = '불러오지 못했어요. 잠시 후 다시 시도해 주세요.'
export const RETRY = '다시 시도'
