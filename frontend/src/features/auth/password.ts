/*
 * 비밀번호 정책 미리 보기 (FR-AU-01) — 입력 중 안내용이다. 최종 판정은 서버이고, 이 검사로 제출을 막지 않는다.
 * 규칙 · 문구 출처: backend auth/dto/PasswordPolicy (MIN_LENGTH 8 · MAX_LENGTH 64 · MAX_BYTES 72 · REGEX).
 * 서버 정책이 바뀌면 이 파일도 같이 고친다. 입력을 자르거나 trim하지 않는다.
 */

export const PASSWORD_MIN_LENGTH = 8
export const PASSWORD_MAX_LENGTH = 64
export const PASSWORD_MAX_BYTES = 72

/** 서버 PasswordPolicy 문구 원문 */
export const PASSWORD_LENGTH_MESSAGE =
  '비밀번호는 8자 이상 64자 이하로 입력해주세요'
export const PASSWORD_REGEX_MESSAGE =
  '비밀번호는 영문자, 숫자, 특수문자를 포함하여야 합니다.'
export const PASSWORD_BYTES_MESSAGE =
  '비밀번호가 너무 깁니다. 한글·이모지는 글자당 여러 바이트를 차지해 64자보다 짧아도 사용할 수 없을 수 있습니다 (최대 72바이트)'

// 서버 REGEX의 특수문자 집합과 같다: !@#$%^&*()_+-=[]{};':"\|,.<>/?
const SPECIAL = /[!@#$%^&*()_+\-=[\]{};':"\\|,.<>/?]/
const LETTER = /[A-Za-z]/
const DIGIT = /\d/

export interface PasswordCheck {
  /** 8~64자 (문자 수 — 서버 @Size와 같은 UTF-16 길이) */
  length: boolean
  /** 영문 · 숫자 · 특수문자 모두 포함 */
  composition: boolean
  /** UTF-8 72바이트 이하 (Bcrypt 한계) */
  bytes: boolean
}

export function checkPassword(password: string): PasswordCheck {
  return {
    length:
      password.length >= PASSWORD_MIN_LENGTH &&
      password.length <= PASSWORD_MAX_LENGTH,
    composition:
      LETTER.test(password) && DIGIT.test(password) && SPECIAL.test(password),
    bytes: new TextEncoder().encode(password).length <= PASSWORD_MAX_BYTES,
  }
}

/** 한글 · 이모지처럼 1바이트가 아닌 글자가 있는가 — 72바이트 안내를 미리 보여줄 때 쓴다 */
export function hasMultiByte(password: string): boolean {
  return new TextEncoder().encode(password).length > password.length
}
