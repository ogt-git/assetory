import { useState, type FormEvent } from 'react'
import { Link, Navigate, useNavigate } from 'react-router-dom'
import { paths } from '@/app/paths'
import { confirmPasswordReset, requestPasswordReset } from '@/features/auth/api'
import { useAuthStore } from '@/features/auth/authStore'
import {
  CodeField,
  ErrorText,
  INPUT,
  NewPasswordFields,
  SubmitButton,
} from '@/features/auth/AuthFields'
import {
  BACK_TO_LOGIN,
  CHANGE_EMAIL,
  CODE_LENGTH,
  CODE_REQUEST_FAILED,
  CODE_VALID_NOTE,
  EMAIL_LABEL,
  NEW_PASSWORD_LABEL,
  PASSWORD_MISMATCH,
  REQUEST_CODE,
  REQUIRED_MISSING,
  RESEND_CODE,
  RESET_CODE_SENT,
  RESET_DONE,
  RESET_FAILED,
  RESET_STEPS,
  RESET_SUBMIT,
  RESET_SUBMITTING,
  RESET_TITLE,
  resendWait,
} from '@/features/auth/copy'
import {
  authErrorOutcome,
  type AuthErrorAction,
} from '@/features/auth/otpError'
import { useResendTimer } from '@/features/auth/useResendTimer'
import type { LoginLocationState } from '@/pages/login/LoginPage'

type Step = 0 | 1

/**
 * 비밀번호 재설정 (FR-AU-09) — ① 이메일 → 인증코드 받기(가입 여부와 관계없이 같은 안내) ② 코드 + 새 비밀번호 → 변경.
 * 코드 확인과 변경이 한 요청이라, 코드 5회 초과 · 만료는 ①로 돌려보낸다(D7). 성공하면 서버가 전 기기 세션을 폐기하므로 로그인 화면으로 보낸다.
 * 민감한 값(D5): mutation 없이 async + 상태, 요청이 끝나면 비밀번호를 비우고 오류는 문구만 남긴다
 */
export default function PasswordResetPage() {
  const navigate = useNavigate()
  const status = useAuthStore((state) => state.status)
  const timer = useResendTimer()

  const [step, setStep] = useState<Step>(0)
  const [email, setEmail] = useState('')
  const [code, setCode] = useState('')
  const [password, setPassword] = useState('')
  const [confirm, setConfirm] = useState('')
  const [busy, setBusy] = useState(false)
  const [error, setError] = useState<string | null>(null)
  const [info, setInfo] = useState<string | null>(null)

  if (status === 'authenticated' && !busy) {
    return <Navigate to={paths.dashboard()} replace />
  }

  const trimmedEmail = email.trim()

  const applyError = (message: string, action: AuthErrorAction) => {
    setError(message)
    setInfo(null)
    if (action.kind === 'RESTART') {
      setStep(0)
      setCode('')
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
      await requestPasswordReset(trimmedEmail)
      timer.start()
      setInfo(RESET_CODE_SENT)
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

  const onReset = async (event: FormEvent) => {
    event.preventDefault()
    if (busy) return
    if (code.length !== CODE_LENGTH || !password) {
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
      await confirmPasswordReset(trimmedEmail, code, password)
      const state: LoginLocationState = {
        notice: RESET_DONE,
        email: trimmedEmail,
      }
      navigate(paths.login(), { replace: true, state })
    } catch (caught) {
      const outcome = authErrorOutcome('RESET_CONFIRM', caught, RESET_FAILED)
      applyError(outcome.message, outcome.action)
    } finally {
      // 비밀번호는 결과와 관계없이 비운다. 코드는 판정(D7)에 따라 이미 비웠거나 남긴다
      setPassword('')
      setConfirm('')
      setBusy(false)
    }
  }

  const backToEmail = () => {
    setStep(0)
    setCode('')
    setPassword('')
    setConfirm('')
    setError(null)
    setInfo(null)
  }

  return (
    <main className="mx-auto flex min-h-screen max-w-sm flex-col justify-center gap-5 p-4">
      <h1 className="text-2xl font-bold">{RESET_TITLE}</h1>
      <ol className="flex gap-2 text-xs" aria-label="재설정 단계">
        {RESET_STEPS.map((label, index) => (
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
        <form className="flex flex-col gap-3" onSubmit={(e) => void onReset(e)}>
          <p className="text-sm">
            <span className="text-flat">{EMAIL_LABEL} </span>
            <span className="break-all">{trimmedEmail}</span>
          </p>
          <CodeField value={code} onChange={setCode} />
          <p className="text-flat text-xs">{CODE_VALID_NOTE}</p>
          <NewPasswordFields
            label={NEW_PASSWORD_LABEL}
            password={password}
            confirm={confirm}
            onPasswordChange={setPassword}
            onConfirmChange={setConfirm}
          />
          <ErrorText error={error} />
          <SubmitButton disabled={busy}>
            {busy ? RESET_SUBMITTING : RESET_SUBMIT}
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

      <Link to={paths.login()} className="text-sm underline">
        {BACK_TO_LOGIN}
      </Link>
    </main>
  )
}
