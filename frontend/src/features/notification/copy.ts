/*
 * 알림 센터 문구 (S-08, 작업 14) — 화면 문구는 이 파일에만 둔다. 알림 제목 · 본문은 서버가 저장한 값을 그대로 쓴다.
 * 원인을 단정하지 않고 권유하지 않는다(5-D). 사용량 표현을 쓰지 않는다.
 */

export const PAGE_TITLE = '알림'
export const SETTINGS_LINK = '알림 설정'
export const READ_ALL = '모두 읽음'
export const PERIOD_NOTE = '최근 30일 알림을 보여드려요'
export const LOADING = '불러오는 중…'
export const LOAD_ERROR = '알림을 불러오지 못했어요. 잠시 후 다시 시도해주세요'
export const ACTION_ERROR =
  '읽음 처리를 하지 못했어요. 잠시 후 다시 시도해주세요'
export const EMPTY = '아직 받은 알림이 없어요'
export const EMPTY_NOTE =
  '보유 종목이 크게 움직이면 근거와 함께 여기에 알려드려요.'
export const UNREAD_LABEL = '안 읽음'
export const BUNDLE_LABEL = '묶음'

/** 탭 · 대시보드의 읽지 않음 표시 — 화면 낭독기용 문장 */
export function unreadAria(count: number): string {
  return `읽지 않은 알림 ${count}개`
}

/** 배지 숫자 — 100개 이상은 99+ */
export function badgeText(count: number): string {
  return count > 99 ? '99+' : String(count)
}
