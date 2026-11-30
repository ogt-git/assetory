import { useState, type FormEvent } from 'react'
import {
  Link,
  Navigate,
  useLocation,
  useNavigate,
  type Location,
} from 'react-router-dom'
import { paths } from '@/app/paths'
import { login } from '@/features/auth/api'
import { FORGOT_PASSWORD, GO_SIGNUP } from '@/features/auth/copy'
import { useAuthStore } from '@/features/auth/authStore'
import { errorMessage } from '@/features/auth/session'

const LOGIN_FAILED = '로그인하지 못했습니다. 잠시 후 다시 시도해 주세요.'

/**
 * 로그인 화면이 라우터 state로 받는 값.
 * - from: 가드(RequireAuth)가 보낸 원래 경로 — 로그인 뒤 그리로 돌아간다
 * - notice · email: 다른 화면(가입 · 비밀번호 재설정)이 넘기는 안내 문구와 미리 채울 이메일. 비밀번호는 넘기지 않는다(URL 쿼리도 쓰지 않음)
 */
export interface LoginLocationState {
  from?: Location
  notice?: string
  email?: string
}

/**
 * 로그인 (FR-AU-02).
 * 요청은 react-query mutation을 거치지 않는다 — mutation은 넘긴 값(비밀번호)을 상태 · 캐시에 보관한다(작업 10 D5와 같은 이유).
 * 오류는 사용자 문구 문자열만 남기고, 요청이 끝나면 비밀번호 칸을 비운다. 비밀번호는 trim하지 않는다.
 * 자동 채움은 막지 않는다(email · current-password) — 자기 계정이라 비밀번호 관리자가 저장 · 채울 수 있어야 한다
 */
export default function LoginPage() {
  const navigate = useNavigate()
  const location = useLocation()
  const status = useAuthStore((state) => state.status)
  const signIn = useAuthStore((state) => state.signIn)
  const state = location.state as LoginLocationState | null
  const [email, setEmail] = useState(state?.email ?? '')
  const [password, setPassword] = useState('')
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState<string | null>(null)

  // 가드가 보낸 원래 경로로 돌아간다
  const from = state?.from?.pathname ?? paths.dashboard()

  if (status === 'authenticated' && !submitting) {
    return <Navigate to={from} replace />
  }

  const onSubmit = async (event: FormEvent) => {
    event.preventDefault()
    if (submitting) return
    setSubmitting(true)
    setError(null)
    try {
      const result = await login({ email: email.trim(), password })
      signIn(result.accessToken, result.nickname)
      navigate(from, { replace: true })
    } catch (caught) {
      // 문구 문자열만 남긴다 — 오류 객체(config.data)에는 비밀번호가 들어 있다
      setError(errorMessage(caught, LOGIN_FAILED))
    } finally {
      setPassword('')
      setSubmitting(false)
    }
  }

  return (
    <main className="mx-auto flex min-h-screen max-w-sm flex-col justify-center gap-6 p-4">
      <h1 className="text-2xl font-bold">로그인</h1>
      {state?.notice && (
        <p role="status" className="rounded bg-neutral-50 p-2 text-sm">
          {state.notice}
        </p>
      )}
      <form
        className="flex flex-col gap-3"
        onSubmit={(event) => void onSubmit(event)}
      >
        <label className="flex flex-col gap-1 text-sm">
          이메일
          <input
            className="rounded border px-3 py-2"
            type="email"
            autoComplete="email"
            required
            value={email}
            onChange={(e) => setEmail(e.target.value)}
          />
        </label>
        <label className="flex flex-col gap-1 text-sm">
          비밀번호
          <input
            className="rounded border px-3 py-2"
            type="password"
            autoComplete="current-password"
            required
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
        </label>
        {error && (
          <p role="alert" className="text-rise text-sm">
            {error}
          </p>
        )}
        <button
          type="submit"
          className="rounded bg-black px-3 py-2 text-white disabled:opacity-50"
          disabled={submitting}
        >
          {submitting ? '로그인 중…' : '로그인'}
        </button>
      </form>
      <div className="flex justify-between text-sm">
        <Link to={paths.signup()} className="underline">
          {GO_SIGNUP}
        </Link>
        <Link to={paths.passwordReset()} className="underline">
          {FORGOT_PASSWORD}
        </Link>
      </div>
    </main>
  )
}
