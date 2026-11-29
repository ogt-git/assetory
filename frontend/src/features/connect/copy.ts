import type {
  ConnectionStatus,
  RefreshAccountStatus,
} from '@/features/connect/api'

/*
 * S-10 계좌 연동 문구 (03 S-10) — 화면 문구는 이 파일에만 둔다.
 * 수동 새로고침 · 연결은 현재 자산만 바꾼다. 일별 자산 기록이 바뀐다고 읽히는 문장을 쓰지 않는다(5-C, D6).
 * 금융상품 비교 · 권유 표현은 이 화면에 없다(5-D).
 */

export const PAGE_TITLE = '계좌 연동'

/** 연동 상태 배지 (FR-CN-05) */
export const CONNECTION_STATUS_COPY: Record<
  ConnectionStatus,
  { label: string; tone: 'ok' | 'warn' }
> = {
  ACTIVE: { label: '정상', tone: 'ok' },
  AUTH_FAILED: { label: '인증 실패', tone: 'warn' },
  EXPIRED: { label: '인증 만료', tone: 'warn' },
}

/** 재연결이 필요한 상태 — [다시 연결]을 보여준다 */
export const NEEDS_RECONNECT: Record<ConnectionStatus, boolean> = {
  ACTIVE: false,
  AUTH_FAILED: true,
  EXPIRED: true,
}

/** 마지막 수집 시각 (D8) — 첫 수집 실패와 구분하지 않는 중립 문구 */
export const LAST_SYNCED_LABEL = '마지막 수집'
export const NOT_SYNCED_YET = '아직 수집 기록이 없어요'

/** 목록 */
export const LIST_TITLE = '연동된 증권 계좌'
export const EMPTY_LIST = '연동된 증권 계좌가 없어요. 아래에서 연결해 주세요.'
export const DISCONNECT = '해지'
export const RECONNECT = '다시 연결'

/** 해지 확인 (D9) — 재연결 시 자산 재활성화는 Phase 0에서 코드로 확인(Asset.relink) */
export function disconnectConfirm(institutionName: string): string {
  return (
    `${institutionName} 연동을 해지할까요?\n` +
    '지난 자산 기록은 그대로 남아요. 현재 보유 종목은 목록에서 빠지고, 다시 연결하면 다음 수집 때 채워져요.'
  )
}
export const DISCONNECTED = '연동을 해지했어요.'

/** 수동 새로고침 (FR-CN-09, D6) */
export const REFRESH_BUTTON = '증권 계좌 새로고침'
export const REFRESHING = '불러오는 중…'
export const REFRESH_NOTE =
  '현재 보유 종목과 예수금을 새로 불러와요. 자산 기록(일별)은 매일 정해진 시각에만 쌓여요.'
export const REFRESH_DONE = '현재 보유 종목과 예수금을 새로 불러왔어요.'
export const REFRESH_PARTIAL = '일부 계좌를 불러오지 못했어요.'
export const REFRESH_IN_PROGRESS =
  '이미 동기화 중이에요. 잠시 후 다시 시도해 주세요.'
export const REFRESH_FAILED =
  '새로고침하지 못했어요. 잠시 후 다시 시도해 주세요.'
export const REFRESH_ACCOUNT_STATUS: Record<RefreshAccountStatus, string> = {
  SUCCESS: '완료',
  FAILED: '실패',
  LOCKED: '다른 동기화 진행 중',
}
export const NEXT_AVAILABLE_LABEL = '다음 새로고침 가능'

/** 쿨다운 남은 시간 — "N분 N초 뒤에 다시 시도할 수 있어요" */
export function cooldownMessage(retryAfterSeconds: number): string {
  const total = Math.max(1, Math.ceil(retryAfterSeconds))
  const minutes = Math.floor(total / 60)
  const seconds = total % 60
  const parts = [
    minutes > 0 ? `${minutes}분` : '',
    seconds > 0 ? `${seconds}초` : '',
  ]
    .filter(Boolean)
    .join(' ')
  return `${parts} 뒤에 다시 시도할 수 있어요`
}

/** 연결 폼 */
export const FORM_TITLE = '증권 계좌 연결'
export const RECONNECT_TITLE = '다시 연결'
export const INSTITUTION_LABEL = '증권사'
export const INSTITUTION_PLACEHOLDER = '증권사를 선택하세요'
export const LOGIN_TYPE_CERT = '공동인증서'
export const LOGIN_TYPE_ID = '아이디'
export const DER_FILE_LABEL = '인증서 파일(.der)'
export const KEY_FILE_LABEL = '개인키 파일(.key)'
export const CERT_PASSWORD_LABEL = '인증서 비밀번호'
export const ID_LABEL = '아이디'
export const ID_PASSWORD_LABEL = '비밀번호'
export const BIRTH_DATE_LABEL = '생년월일(선택, 8자리)'
export const ACCOUNT_NUMBER_LABEL = '계좌번호'
export const ACCOUNT_PASSWORD_LABEL = '계좌 비밀번호(선택)'
export const SUBMIT = '연결하기'
export const SUBMITTING = '연결하는 중…'
export const CANCEL = '취소'
export const REQUIRED_MISSING = '필수 항목을 모두 입력해 주세요.'
export const CONNECT_FAILED = '연결하지 못했어요. 잠시 후 다시 시도해 주세요.'
export const CONNECTED =
  '연결했어요. 보유 종목은 잠시 뒤 수집돼요. 자산 기록은 매일 정해진 시각에 쌓여서, 첫 기록은 다음 기록 시각 이후에 보여요.'
// 사실 확인: 기관 로그인 비밀번호 · 인증서는 CODEF 요청에만 쓰고 저장하지 않는다(ConnectService).
// 계좌번호(assets) · 계좌 비밀번호(connected_accounts.account_password_enc)는 수집에 다시 쓰여 암호화해 저장한다(FR-CN-02)
export const CREDENTIAL_NOTE =
  '로그인 비밀번호와 인증서는 연결 요청에만 쓰고 저장하지 않아요. 계좌번호 · 계좌 비밀번호는 수집에 쓰려고 암호화해 저장해요.'

/** 수기 등록 안내 (D2) — 예적금 · 입출금 · 현금은 연동하지 않는다 */
export const MANUAL_ASSET_NOTE =
  '예적금 · 입출금 · 현금은 연동하지 않고 직접 등록해요(자산 직접 등록 화면 준비 중).'

/** 조회 오류 */
export const LOAD_FAILED = '불러오지 못했어요. 잠시 후 다시 시도해 주세요.'
export const RETRY = '다시 시도'
