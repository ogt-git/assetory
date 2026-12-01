import type { ManualAssetType } from '@/features/manualAsset/api'

/*
 * 수기 자산 문구 (FR-AS-07, 03 S-10 "직접 등록한 자산") — 화면 문구는 이 파일에만 둔다.
 * 예적금 영역이지만 상품 비교 · 권유 표현은 쓰지 않는다(5-D). 수정은 현재 금액만 바꾸고 일별 기록은 다음 기록부터(5-C).
 */

export const SECTION_TITLE = '직접 등록한 자산'
/** D6 — 반영 시점. 거래일 · 장 마감 지연일을 화면이 계산하지 않도록 시각을 단정하지 않는다(05 기준 시각 T) */
export const REFLECT_NOTE =
  '수정 내용은 다음 자산 기록부터 반영돼요. 자산 기록은 거래일 장 마감 뒤(보통 16:00)에 만들어져요.'
/** D3 — 이자 자동 반영 없음(01 §14 #20) */
export const NO_INTEREST_NOTE =
  '이자는 자동으로 반영되지 않아요. 금액은 직접 바꿔 주세요.'
export const EMPTY_LIST =
  '직접 등록한 자산이 없어요. 예금 · 적금 · 현금(입출금 계좌 포함)을 등록할 수 있어요.'

/** D11 — 유형 이름 · 설명 */
export const TYPE_LABEL: Record<ManualAssetType, string> = {
  DEPOSIT: '예금',
  SAVINGS: '적금',
  CASH: '현금(입출금 포함)',
}
export const TYPE_SHORT: Record<ManualAssetType, string> = {
  DEPOSIT: '예금',
  SAVINGS: '적금',
  CASH: '현금',
}
export const CASH_NOTE =
  '은행 입출금 계좌는 현금으로 등록하고 이름으로 구분해 주세요(예: OO은행 입출금).'

/** 입력 칸 (05 deposit_details ↔ 화면) */
export const TYPE_FIELD = '유형'
export const TYPE_LOCKED_NOTE =
  '유형은 바꿀 수 없어요. 바꾸려면 삭제한 뒤 새로 등록해 주세요.'
export const NAME_LABEL = '이름'
export const BALANCE_LABEL = '현재 금액(원)'
export const BALANCE_NOTE_DEPOSIT = '지금 잔액을 적어 주세요.'
/** D4 — 서버가 0원을 받지 않는다 */
export const BALANCE_ZERO_NOTE = '0원이 되면 삭제해 주세요.'
export const RATE_LABEL = '연 금리(%)'
export const RATE_NOTE =
  '3.5를 넣으면 연 3.5%예요. 소수 셋째 자리까지 넣을 수 있어요.'
export const START_DATE_LABEL = '가입일'
export const MATURITY_DATE_LABEL = '만기일'
/**
 * 원금 안내 — 예금은 맡긴 금액. 적금은 "지금까지 넣은 금액"으로 안내한다.
 * 제안: 05 deposit_details.principal에 적금의 원금 의미가 정의돼 있지 않다(작업 12 문서 반영 필요)
 */
export const PRINCIPAL_LABEL = '원금(원)'
export const PRINCIPAL_NOTE: Record<'DEPOSIT' | 'SAVINGS', string> = {
  DEPOSIT: '처음 맡긴 금액이에요.',
  SAVINGS: '지금까지 넣은 금액이에요.',
}
export const TERM_LABEL = '기간(개월)'
export const TERM_AUTO_NOTE =
  '가입일과 만기일로 자동 계산해요. 직접 고칠 수도 있어요.'
export function termMismatch(computed: number): string {
  return `가입일 · 만기일로 계산한 기간(${computed}개월)과 달라요. 맞는지 확인해 주세요.`
}
export const AUTO_RENEW_LABEL = '만기 때 자동 재예치'

/** 버튼 · 결과 */
export const ADD = '자산 등록'
export const ADD_TITLE = '자산 등록'
export const EDIT = '수정'
export const EDIT_TITLE = '자산 수정'
export const SAVE = '저장'
export const SAVING = '저장하는 중…'
export const CANCEL = '취소'
export const DELETE = '삭제'
export const SAVED = `저장했어요. ${REFLECT_NOTE}`
export const SAVE_FAILED = '저장하지 못했어요. 잠시 후 다시 시도해 주세요.'
export const REQUIRED_MISSING = '필수 항목을 모두 입력해 주세요.'
export const DATE_ORDER = '만기일은 가입일보다 뒤여야 해요.'
export const AMOUNT_POSITIVE = '금액은 0보다 커야 해요.'
export const RATE_RANGE = '연 금리는 0 이상 100 미만이에요.'

/** D10 — 삭제 확인 */
export function deleteConfirm(name: string): string {
  return `${name}을(를) 삭제할까요?\n이 자산은 목록에서 빠지고, 지난 자산 기록은 그대로 남아요. 다음 자산 기록부터 합계에서 빠져요.`
}
export const DELETED = '삭제했어요.'
export const DELETE_FAILED = '삭제하지 못했어요. 잠시 후 다시 시도해 주세요.'

/** 목록 */
export const RATE_SHORT = '연'
export const MATURITY_SHORT = '만기'
export const UPDATED_SHORT = '수정'
export const LOAD_FAILED = '불러오지 못했어요. 잠시 후 다시 시도해 주세요.'
export const RETRY = '다시 시도'
