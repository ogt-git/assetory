/*
 * S-01 ① 오늘의 변화 카드 문구 (03 §2) — 화면 문구는 이 파일에만 둔다.
 * 원인을 단정하지 않는다(5-D) — 근거 상태는 S-04 문구(features/analysis/copy)를 그대로 쓴다.
 * 색만으로 뜻을 전하지 않도록 방향 단어(상승 · 하락)와 부호를 같이 쓴다.
 */

export const SECTION_TITLE = '오늘의 변화'
export function baseDateLabel(shortDate: string): string {
  return `${shortDate} 기준`
}
export const LOADING = '불러오는 중…'

/** 이벤트 카드 */
export const DIRECTION_WORD = { UP: '상승', DOWN: '하락' } as const
export const MY_AMOUNT = '내 평가금액'
export const BACKFILLED_NO_AMOUNT = '연동 전 이벤트'
/** 상세 조회 전 · 판정 전(PENDING 등) */
export const EVIDENCE_PENDING = '근거 확인 중'
/** 놓친 이벤트(작업 14) — 기준일 전 이벤트에 날짜를 붙인다 */
export function missedLabel(shortDate: string): string {
  return `${shortDate} 놓친 변화`
}

/** 선방 카드 (D6) — 부호에 따라 다르게 */
export const BEST_LABEL = {
  UP: '가장 선방한 종목',
  DOWN: '가장 적게 내린 종목',
  FLAT: '변동 없음',
} as const
export const BEST_NOTE = '오늘 보유 종목 중'

/** 만기 대체 카드 (D7) */
export function maturityLabel(daysLeft: number): string {
  return daysLeft === 0 ? '오늘 만기' : `만기 D-${daysLeft}`
}
export const MATURITY_NOTE = '예적금 만기가 다가와요'

/** 빈 상태 — 제안 문구 */
export const EMPTY = '기준을 넘은 급등락이 없었어요'
export const EMPTY_NOTE = '변동이 큰 종목이 생기면 여기에 보여드려요.'
