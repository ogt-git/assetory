import axios from 'axios'
import { errorMessage } from '@/features/auth/session'

/*
 * 가입 · 비밀번호 재설정 단계별 오류 판정 (작업 11 D7) — (요청 종류, HTTP 상태, errorCode)로만 정한다. 문구 문자열로 판정하지 않는다.
 * 출처(백엔드, 이식 코드 — 바뀌면 이 파일도 같이 고친다):
 *   - auth/service/EmailVerificationService: 코드 요청(가입된 이메일 DuplicateEmailException · 60초 TooManyRequestsException),
 *     코드 확인(틀림 IllegalArgumentException · 5회 초과 TooManyRequestsException · 만료 IllegalStateException),
 *     가입 토큰 확인 validateAndConsume(만료 · 재사용 · 다른 이메일 IllegalStateException)
 *   - auth/service/PasswordResetService.resetPassword: 코드 확인 세 유형은 위와 같다
 *   - auth/service/AuthService.signup: 이메일 중복 DuplicateEmailException(가입 토큰을 먼저 소비한 뒤)
 *   - global/exception/GlobalExceptionHandler: 위 예외 → (상태, errorCode)
 *     DTO 검증 400 VALIDATION_ERROR · IllegalArgument 400 INVALID_ARGUMENT · IllegalState 400 INVALID_STATE ·
 *     TooManyRequests 429 TOO_MANY_REQUESTS · DuplicateEmail 409 DUPLICATE_EMAIL
 */

/** 오류를 판정할 요청 종류 */
export type AuthRequestKind =
  /** 가입 · 재설정 인증코드 요청 */
  | 'CODE_REQUEST'
  /** 가입 인증코드 확인(email-verify/confirm) */
  | 'CODE_CONFIRM'
  /** 재설정 확인(코드 + 새 비밀번호 한 번에) */
  | 'RESET_CONFIRM'
  /** 가입(signup) */
  | 'SIGNUP'

/** 비울 칸 */
export type ClearField = 'code' | 'password'

/** 같은 단계에 머물기(비울 칸 포함) · 1단계(이메일)로 돌아가기 */
export type AuthErrorAction =
  { kind: 'STAY'; clear: ClearField[]; cooldown: boolean } | { kind: 'RESTART' }

function assertNever(value: never): never {
  throw new Error(`처리하지 않은 요청 종류: ${String(value)}`)
}

const STAY: AuthErrorAction = { kind: 'STAY', clear: [], cooldown: false }
const RESTART: AuthErrorAction = { kind: 'RESTART' }

function stay(...clear: ClearField[]): AuthErrorAction {
  return { kind: 'STAY', clear, cooldown: false }
}

/** 코드 확인 공통: 틀림 → 코드만 비움, 5회 초과 · 만료 → 1단계 */
function confirmFailure(
  status: number | undefined,
  errorCode: string | null,
): AuthErrorAction | null {
  if (errorCode === 'INVALID_ARGUMENT') return stay('code')
  if (status === 429 || errorCode === 'TOO_MANY_REQUESTS') return RESTART
  if (errorCode === 'INVALID_STATE') return RESTART
  return null
}

/** 순수 판정 — 상태 · 오류 코드가 없으면(네트워크 오류 등) undefined · null */
export function authErrorAction(
  kind: AuthRequestKind,
  status: number | undefined,
  errorCode: string | null,
): AuthErrorAction {
  switch (kind) {
    case 'CODE_REQUEST':
      // 60초 안 재요청은 1단계에 머물며 타이머를 보여준다. 가입된 이메일(409)은 문구만
      if (status === 429 || errorCode === 'TOO_MANY_REQUESTS') {
        return { kind: 'STAY', clear: [], cooldown: true }
      }
      return STAY
    case 'CODE_CONFIRM':
      // 코드 형식 오류(VALIDATION_ERROR)도 코드만 다시 받는다
      return (
        confirmFailure(status, errorCode) ??
        (errorCode === 'VALIDATION_ERROR' ? stay('code') : STAY)
      )
    case 'RESET_CONFIRM':
      // 새 비밀번호 정책 위반은 DTO 검증이라 코드 시도 횟수를 쓰지 않는다 → 비밀번호만 다시
      if (errorCode === 'VALIDATION_ERROR') return stay('password')
      return confirmFailure(status, errorCode) ?? stay('password')
    case 'SIGNUP':
      if (errorCode === 'VALIDATION_ERROR') return stay('password')
      // 가입 토큰 만료 · 재사용(INVALID_STATE), 이메일 중복(DUPLICATE_EMAIL — 토큰은 이미 소비됨) → 인증부터 다시
      if (errorCode === 'INVALID_STATE' || errorCode === 'DUPLICATE_EMAIL') {
        return RESTART
      }
      return stay('password')
    default:
      return assertNever(kind)
  }
}

/** 화면용: 오류 객체에서 (상태, errorCode)와 서버 문구만 꺼낸다 — 오류 객체 자체(config.data에 비밀번호)는 남기지 않는다 */
export function authErrorOutcome(
  kind: AuthRequestKind,
  error: unknown,
  fallback: string,
): { message: string; action: AuthErrorAction } {
  let status: number | undefined
  let errorCode: string | null = null
  if (axios.isAxiosError(error)) {
    status = error.response?.status
    const code = (error.response?.data as { errorCode?: unknown } | undefined)
      ?.errorCode
    errorCode = typeof code === 'string' ? code : null
  }
  return {
    message: errorMessage(error, fallback),
    action: authErrorAction(kind, status, errorCode),
  }
}
