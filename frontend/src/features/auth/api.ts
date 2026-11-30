import { apiClient } from '@/shared/api/client'
import type { ApiResponse } from '@/shared/api/types'

export interface LoginRequest {
  email: string
  password: string
}

export interface LoginResponse {
  userId: number
  accessToken: string
  nickname: string
  email: string
}

interface TokenResponse {
  accessToken: string
}

// RT는 응답 쿠키로 받는다(본문에 없음)
export async function login(request: LoginRequest): Promise<LoginResponse> {
  const { data } = await apiClient.post<ApiResponse<LoginResponse>>(
    '/auth/login',
    request,
  )
  return data.data
}

export async function refresh(): Promise<string> {
  const { data } =
    await apiClient.post<ApiResponse<TokenResponse>>('/auth/refresh')
  return data.data.accessToken
}

export async function logout(): Promise<void> {
  await apiClient.post('/auth/logout')
}

/*
 * 가입 · 이메일 인증 · 비밀번호 재설정 (FR-AU-01 · 08 · 09) — 백엔드 auth/dto 필드 그대로.
 * 비밀번호 · 인증코드 · 가입 토큰은 이 함수의 인자로만 지나간다. react-query mutation · 저장소 · URL에 두지 않는다(작업 11 D5).
 * 성공 응답에 쓸 값이 없는 요청은 void를 돌려준다(서버 안내 문구는 화면 copy.ts 문구를 쓴다).
 */

/** 가입 전 이메일 인증코드 발송 — 이미 가입된 이메일 409 DUPLICATE_EMAIL, 60초 안 재요청 429 */
export async function requestEmailVerify(email: string): Promise<void> {
  await apiClient.post('/auth/email-verify/request', { email })
}

/** 인증코드 확인 → 가입용 인증 토큰(10분 · 1회용). 토큰은 화면 상태에만 둔다 */
export async function confirmEmailVerify(
  email: string,
  otp: string,
): Promise<string> {
  const { data } = await apiClient.post<
    ApiResponse<{ verificationToken: string }>
  >('/auth/email-verify/confirm', { email, otp })
  return data.data.verificationToken
}

/** SignupRequest — 성공해도 로그인은 되지 않는다(토큰 없음) */
export interface SignupRequest {
  email: string
  password: string
  nickname: string
  termsVersion: string
  verificationToken: string
}

export async function signup(request: SignupRequest): Promise<void> {
  await apiClient.post('/auth/signup', request)
}

/** 비밀번호 재설정 인증코드 발송 — 가입 여부와 관계없이 같은 응답, 60초 안 재요청 429 */
export async function requestPasswordReset(email: string): Promise<void> {
  await apiClient.post('/auth/password-reset/request', { email })
}

/** 비밀번호 재설정 — 성공하면 서버가 전 기기 세션을 폐기한다 */
export async function confirmPasswordReset(
  email: string,
  otp: string,
  newPassword: string,
): Promise<void> {
  await apiClient.post('/auth/password-reset/confirm', {
    email,
    otp,
    newPassword,
  })
}
