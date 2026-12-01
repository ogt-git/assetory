import { useState, type FormEvent } from 'react'
import { Link, Navigate, useNavigate } from 'react-router-dom'
import { paths } from '@/app/paths'
import {
  confirmEmailVerify,
  login,
  requestEmailVerify,
  signup,
} from '@/features/auth/api'
import { useAuthStore } from '@/features/auth/authStore'
import {
  CodeField,
  ErrorText,
  INPUT,
  NewPasswordFields,
  SubmitButton,
} from '@/features/auth/AuthFields'
import {
  CHANGE_EMAIL,
  CODE_CONFIRM_FAILED,
  CODE_LENGTH,
  CODE_REQUEST_FAILED,
  CODE_SENT,
  CODE_VALID_NOTE,
  CONFIRM_CODE,
  EMAIL_LABEL,
  HAVE_ACCOUNT,
  NICKNAME_LABEL,
  NICKNAME_MAX,
  PASSWORD_LABEL,
  PASSWORD_MISMATCH,
  REQUEST_CODE,
  REQUIRED_MISSING,
  RESEND_CODE,
  SIGNUP_DONE_LOGIN_NEEDED,
  SIGNUP_FAILED,
  SIGNUP_STEPS,
  SIGNUP_SUBMIT,
  SIGNUP_SUBMITTING,
  SIGNUP_TITLE,
  TERMS_AGREE,
  TERMS_DEMO_NOTE,
  TERMS_VERSION,
  resendWait,
} from '@/features/auth/copy'
import {
  authErrorOutcome,
  type AuthErrorAction,
} from '@/features/auth/otpError'
import { useResendTimer } from '@/features/auth/useResendTimer'
import type { LoginLocationState } from '@/pages/login/LoginPage'

type Step = 0 | 1 | 2

/**
 * 회원가입 (03 §11 1단계, FR-AU-01 · 08) — ① 이메일 → 인증코드 받기 ② 코드 확인(가입 토큰) ③ 닉네임 · 비밀번호 · 약관 → 가입.
 * 가입 뒤 같은 이메일 · 비밀번호로 로그인해 계좌 연동(온보딩 2단계)으로 간다. 로그인만 실패하면 로그인 화면으로 보내 "가입은 완료됐어요"를 띄운다(D3).
 * 민감한 값(D5): 요청은 mutation 없이 async + 상태로 보낸다. 비밀번호 · 코드는 요청이 끝나면 비우고, 가입 토큰은 이 화면 상태에만 둔다(벗어나면 버려짐).
 * 오류는 문구와 판정 결과만 남긴다(otpError, D7)
 */
export default function SignupPage() {
  const navigate = useNavigate()
  const status = useAuthStore((state) => state.status)
  const signIn = useAuthStore((state) => state.signIn)
  const timer = useResendTimer()

  const [step, setStep] = useState<Step>(0)
  const [email, setEmail] = useState('')
  const [code, setCode] = useState('')
  const [token, setToken] = useState<string | null>(null)
  const [nickname, setNickname] = useState('')
  const [password, setPassword] = useState('')
  const [confirm, setConfirm] = useState('')
  const [agreed, setAgreed] = useState(false)
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState<string | null>(null)
  const [info, setInfo] = useState<string | null>(null)

  if (status === 'authenticated' && !busy) {
    return <Navigate to={paths.dashboard()} replace />
  }

  const trimmedEmail = email.trim()

  /** 판정 결과 적용 — 1단계로 돌아가면 코드 · 토큰 · 비밀번호를 버리고 이메일만 남긴다 */
  const applyError = (message: string, action: AuthErrorAction) => {
    setError(message)
    setInfo(null)
    if (action.kind === 'RESTART') {
      setStep(0)
      setCode('')
      setToken(null)
      setPassword('')
      setConfirm('')
      return
    }
    if (action.cooldown) timer.startIfIdle()
    if (action.clear.includes('code')) setCode('')
    if (action.clear.includes('password')) {
      setPassword('')
      setConfirm('')
    }
  }

  const onRequestCode = async (event?: FormEvent) => {
    event?.preventDefault()
    if (busy || timer.remaining > 0 || !trimmedEmail) return
    setBusy(true)
    setError(null)
    try {
      await requestEmailVerify(trimmedEmail)
      timer.start()
      setInfo(CODE_SENT)
      setCode('')
      setStep(1)
    } catch (caught) {
      const outcome = authErrorOutcome(
        'CODE_REQUEST',
        caught,
        CODE_REQUEST_FAILED,
      )
      applyError(outcome.message, outcome.action)
    } finally {
      setBusy(false)
    }
  }

  const onConfirmCode = async (event: FormEvent) => {
    event.preventDefault()
    if (busy || code.length !== CODE_LENGTH) return
    setBusy(true)
    setError(null)
    try {
      const verificationToken = await confirmEmailVerify(trimmedEmail, code)
      setToken(verificationToken)
      setInfo(null)
      setStep(2)
    } catch (caught) {
      const outcome = authErrorOutcome(
        'CODE_CONFIRM',
        caught,
        CODE_CONFIRM_FAILED,
      )
      applyError(outcome.message, outcome.action)
    } finally {
      // 코드는 성공 · 실패와 관계없이 다시 쓰지 않는다
      setCode('')
      setBusy(false)
    }
  }

  const onSignup = async (event: FormEvent) => {
    event.preventDefault()
    if (busy || !agreed || !token) return
    if (!nickname.trim() || !password) {
      setError(REQUIRED_MISSING)
      return
    }
    if (password !== confirm) {
      setError(PASSWORD_MISMATCH)
      return
    }
    setBusy(true)
    setError(null)
    try {
      await signup({
        email: trimmedEmail,
        password,
        nickname: nickname.trim(),
        termsVersion: TERMS_VERSION,
        verificationToken: token,
      })
    } catch (caught) {
      const outcome = authErrorOutcome('SIGNUP', caught, SIGNUP_FAILED)
      applyError(outcome.message, outcome.action)
      setBusy(false)
      return
    }
    // 가입 완료 — 토큰은 소비됐다. 같은 비밀번호로 바로 로그인한다(D3)
    setToken(null)
    try {
      const result = await login({ email: trimmedEmail, password })
      signIn(result.accessToken, result.nickname)
      navigate(paths.connect(), { replace: true })
    } catch {
      // 다시 가입하지 않도록 로그인 화면으로 보내 가입 완료를 알린다. 비밀번호는 넘기지 않는다
      const state: LoginLocationState = {
        notice: SIGNUP_DONE_LOGIN_NEEDED,
        email: trimmedEmail,
      }
      navigate(paths.login(), { replace: true, state })
    } finally {
      // 이 화면을 떠나는 중이라 busy는 풀지 않는다 — 풀면 "이미 로그인 상태 → 대시보드" 리다이렉트가 /connect 이동을 덮는다
      setPassword('')
      setConfirm('')
    }
  }

  const backToEmail = () => {
    setStep(0)
    setCode('')
    setToken(null)
    setError(null)
    setInfo(null)
  }

  return (
    <main className="mx-auto flex min-h-screen max-w-sm flex-col justify-center gap-5 p-4">
      <h1 className="text-2xl font-bold">{SIGNUP_TITLE}</h1>
      <ol className="flex gap-2 text-xs" aria-label="가입 단계">
        {SIGNUP_STEPS.map((label, index) => (
          <li
            key={label}
            aria-current={index === step ? 'step' : undefined}
            className={index === step ? 'font-bold' : 'text-flat'}
          >
            {index + 1}. {label}
          </li>
        ))}
      </ol>

      {info && (
        <p role="status" className="rounded bg-neutral-50 p-2 text-sm">
          {info}
        </p>
      )}

      {step === 0 && (
        <form
          className="flex flex-col gap-3"
          onSubmit={(e) => void onRequestCode(e)}
        >
          <label className="flex flex-col gap-1 text-sm">
            {EMAIL_LABEL}
            <input
              className={INPUT}
              type="email"
              autoComplete="email"
              required
              value={email}
              onChange={(e) => setEmail(e.target.value)}
            />
          </label>
          <ErrorText error={error} />
          <SubmitButton disabled={busy || timer.remaining > 0 || !trimmedEmail}>
            {timer.remaining > 0 ? resendWait(timer.remaining) : REQUEST_CODE}
          </SubmitButton>
        </form>
      )}

      {step === 1 && (
        <form
          className="flex flex-col gap-3"
          onSubmit={(e) => void onConfirmCode(e)}
        >
          <p className="text-sm">
            <span className="text-flat">{EMAIL_LABEL} </span>
            <span className="break-all">{trimmedEmail}</span>
          </p>
          <CodeField value={code} onChange={setCode} />
          <p className="text-flat text-xs">{CODE_VALID_NOTE}</p>
          <ErrorText error={error} />
          <SubmitButton disabled={busy || code.length !== CODE_LENGTH}>
            {CONFIRM_CODE}
          </SubmitButton>
          <div className="flex flex-wrap gap-2 text-sm">
            <button
              type="button"
              className="rounded border px-3 py-1 disabled:opacity-50"
              disabled={busy || timer.remaining > 0}
              onClick={() => void onRequestCode()}
            >
              {timer.remaining > 0 ? resendWait(timer.remaining) : RESEND_CODE}
            </button>
            <button
              type="button"
              className="rounded border px-3 py-1"
              disabled={busy}
              onClick={backToEmail}
            >
              {CHANGE_EMAIL}
            </button>
          </div>
        </form>
      )}

      {step === 2 && (
        <form
          className="flex flex-col gap-3"
          onSubmit={(e) => void onSignup(e)}
        >
          <p className="text-sm">
            <span className="text-flat">{EMAIL_LABEL} </span>
            <span className="break-all">{trimmedEmail}</span>
          </p>
          <label className="flex flex-col gap-1 text-sm">
            {NICKNAME_LABEL}
            <input
              className={INPUT}
              type="text"
              autoComplete="nickname"
              maxLength={NICKNAME_MAX}
              required
              value={nickname}
              onChange={(e) => setNickname(e.target.value)}
            />
          </label>
          <NewPasswordFields
            label={PASSWORD_LABEL}
            password={password}
            confirm={confirm}
            onPasswordChange={setPassword}
            onConfirmChange={setConfirm}
          />
          <label className="flex items-start gap-2 text-sm">
            <input
              type="checkbox"
              className="mt-1"
              checked={agreed}
              onChange={(e) => setAgreed(e.target.checked)}
            />
            <span>
              {TERMS_AGREE}
              <span className="text-flat block text-xs">{TERMS_DEMO_NOTE}</span>
            </span>
          </label>
          <ErrorText error={error} />
          <SubmitButton disabled={busy || !agreed}>
            {busy ? SIGNUP_SUBMITTING : SIGNUP_SUBMIT}
          </SubmitButton>
        </form>
      )}

      <Link to={paths.login()} className="text-sm underline">
        {HAVE_ACCOUNT}
      </Link>
    </main>
  )
}
