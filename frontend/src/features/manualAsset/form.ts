/*
 * 수기 자산 폼 계산 — 순수 함수(작업 12 D7 · D8). 서버 검증의 보조이고 최종 판정은 서버다.
 */

const DATE = /^(\d{4})-(\d{2})-(\d{2})$/

function parseDate(value: string): [number, number, number] | null {
  const match = value.match(DATE)
  if (!match) return null
  return [Number(match[1]), Number(match[2]), Number(match[3])]
}

function lastDayOfMonth(year: number, month: number): number {
  return new Date(year, month, 0).getDate()
}

/**
 * 가입일 → 만기일 기간(개월) (D7) — 자동 채움용. 서버는 saveTerm과 날짜 관계를 검사하지 않는다.
 * - 기본: (연도 차 × 12) + 월 차
 * - 만기일의 일 < 가입일의 일이면 −1. 단, 만기일이 그 달 말일이면 빼지 않는다(말일 가입 상품)
 * - 형식이 틀리거나 결과가 1 미만이면 null(자동 채움 안 함 — 직접 입력)
 * 예: 01-15→07-15 = 6, 01-15→07-14 = 5, 03-31→09-30 = 6, 01-31→02-28 = 1, 2028-01-31→2028-02-29 = 1,
 *     01-31→다음 해 01-31 = 12, 같은 달 안 = 0 → null
 */
export function monthsBetween(
  startDate: string,
  maturityDate: string,
): number | null {
  const start = parseDate(startDate)
  const end = parseDate(maturityDate)
  if (!start || !end) return null
  const [sy, sm, sd] = start
  const [ey, em, ed] = end
  let months = (ey - sy) * 12 + (em - sm)
  if (ed < sd && ed !== lastDayOfMonth(ey, em)) months -= 1
  return months >= 1 ? months : null
}

/**
 * 금액 입력 정리 (D8) — 화면 값은 쉼표가 들어간 문자열, 전송 값은 정수(원).
 * 숫자 외 문자는 버린다(소수점 포함 — 원화 정수만 받는다).
 */
export function digitsOnly(input: string): string {
  return input.replace(/\D/g, '').replace(/^0+(?=\d)/, '')
}

/** "1234567" → "1,234,567". 빈 값은 빈 문자열 */
export function withCommas(digits: string): string {
  if (!digits) return ''
  return digits.replace(/\B(?=(\d{3})+(?!\d))/g, ',')
}

/** 화면 값 → 전송 값. 비었으면 null */
export function toAmount(display: string): number | null {
  const digits = digitsOnly(display)
  return digits ? Number(digits) : null
}

/**
 * 서버 값(BigDecimal, 소수 둘째 자리까지 가능) → 화면 값.
 * 원 단위 아래는 버리고 정수로 보여준다(수정 폼에서 소수 입력을 받지 않으므로 — 저장하면 정수가 된다)
 */
export function amountToDisplay(value: number): string {
  return withCommas(String(Math.trunc(value)))
}

/** 금리 입력 — 숫자와 소수점 하나, 소수 셋째 자리까지(05 DECIMAL(5,3)) */
export function rateInput(input: string): string {
  const cleaned = input.replace(/[^\d.]/g, '')
  const [whole, ...rest] = cleaned.split('.')
  if (rest.length === 0) return whole
  return `${whole}.${rest.join('').slice(0, 3)}`
}
