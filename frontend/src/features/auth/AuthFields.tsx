import {
  CODE_LABEL,
  CODE_LENGTH,
  PASSWORD_CONFIRM_LABEL,
  PASSWORD_MISMATCH,
  PASSWORD_RULE_NOTE,
} from '@/features/auth/copy'
import {
  PASSWORD_BYTES_MESSAGE,
  PASSWORD_LENGTH_MESSAGE,
  PASSWORD_REGEX_MESSAGE,
  checkPassword,
  hasMultiByte,
} from '@/features/auth/password'
import type { ReactNode } from 'react'
import { cn } from '@/shared/lib/cn'

export const INPUT = 'rounded border px-3 py-2'

/**
 * 인증코드 칸 — 숫자 6자리만, 브라우저 · 휴대폰의 일회용 코드 자동 채움(one-time-code)을 쓴다
 */
export function CodeField({
  value,
  onChange,
}: {
  value: string
  onChange: (value: string) => void
}) {
  return (
    <label className="flex flex-col gap-1 text-sm">
      {CODE_LABEL}
      <input
        className={cn(INPUT, 'tracking-widest tabular-nums')}
        type="text"
        inputMode="numeric"
        autoComplete="one-time-code"
        maxLength={CODE_LENGTH}
        pattern="\d{6}"
        required
        value={value}
        onChange={(e) =>
          onChange(e.target.value.replace(/\D/g, '').slice(0, CODE_LENGTH))
        }
      />
    </label>
  )
}

/**
 * 새 비밀번호 + 확인 칸 — 자기 계정이라 비밀번호 관리자 제안 · 저장(new-password)을 막지 않는다(D6).
 * 정책 미리 보기는 안내만 한다(최종 판정은 서버). 입력을 자르거나 trim하지 않는다
 */
export function NewPasswordFields({
  label,
  password,
  confirm,
  onPasswordChange,
  onConfirmChange,
}: {
  label: string
  password: string
  confirm: string
  onPasswordChange: (value: string) => void
  onConfirmChange: (value: string) => void
}) {
  const check = checkPassword(password)
  const mismatch = confirm.length > 0 && confirm !== password

  return (
    <>
      <label className="flex flex-col gap-1 text-sm">
        {label}
        <input
          className={INPUT}
          type="password"
          autoComplete="new-password"
          required
          value={password}
          onChange={(e) => onPasswordChange(e.target.value)}
        />
      </label>
      <div className="flex flex-col gap-0.5 text-xs" aria-live="polite">
        {password.length === 0 ? (
          <p className="text-flat">{PASSWORD_RULE_NOTE}</p>
        ) : (
          <>
            <Rule ok={check.length} text={PASSWORD_LENGTH_MESSAGE} />
            <Rule ok={check.composition} text={PASSWORD_REGEX_MESSAGE} />
            {(hasMultiByte(password) || !check.bytes) && (
              <Rule ok={check.bytes} text={PASSWORD_BYTES_MESSAGE} />
            )}
          </>
        )}
      </div>
      <label className="flex flex-col gap-1 text-sm">
        {PASSWORD_CONFIRM_LABEL}
        <input
          className={INPUT}
          type="password"
          autoComplete="new-password"
          required
          value={confirm}
          onChange={(e) => onConfirmChange(e.target.value)}
        />
      </label>
      {mismatch && <p className="text-rise text-xs">{PASSWORD_MISMATCH}</p>}
    </>
  )
}

function Rule({ ok, text }: { ok: boolean; text: string }) {
  return (
    <p className={ok ? 'text-flat' : 'text-rise'}>
      <span aria-hidden="true">{ok ? '✓ ' : '· '}</span>
      {text}
    </p>
  )
}

/** 오류 문구 — 문자열만 받는다(오류 객체를 넘기지 않는다, D5) */
export function ErrorText({ error }: { error: string | null }) {
  if (!error) return null
  return (
    <p role="alert" className="text-rise text-sm">
      {error}
    </p>
  )
}

/** 제출 버튼 — 진행 중에는 비활성(중복 제출 방지) */
export function SubmitButton({
  disabled,
  children,
}: {
  disabled: boolean
  children: ReactNode
}) {
  return (
    <button
      type="submit"
      className="rounded bg-black px-3 py-2 text-white disabled:opacity-50"
      disabled={disabled}
    >
      {children}
    </button>
  )
}
