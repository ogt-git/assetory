import { useState, type FormEvent } from 'react'
import {
  SECURITIES_BUSINESS_TYPE,
  postConnection,
  type Connection,
} from '@/features/connect/api'
import {
  ACCOUNT_NUMBER_LABEL,
  ACCOUNT_PASSWORD_LABEL,
  BIRTH_DATE_LABEL,
  CANCEL,
  CERT_PASSWORD_LABEL,
  CONNECT_FAILED,
  CREDENTIAL_NOTE,
  DER_FILE_LABEL,
  FORM_TITLE,
  ID_LABEL,
  ID_PASSWORD_LABEL,
  INSTITUTION_LABEL,
  INSTITUTION_PLACEHOLDER,
  KEY_FILE_LABEL,
  LOAD_FAILED,
  LOGIN_TYPE_CERT,
  LOGIN_TYPE_ID,
  RECONNECT_TITLE,
  REQUIRED_MISSING,
  SUBMIT,
  SUBMITTING,
} from '@/features/connect/copy'
import { useInstitutions } from '@/features/connect/queries'
import { errorMessage } from '@/features/auth/session'
import { cn } from '@/shared/lib/cn'

/** CODEF loginType — 0 인증서 / 1 아이디 · 비밀번호 */
type LoginType = '0' | '1'

const INPUT = 'w-full rounded border px-2 py-1 text-sm'

/**
 * 증권 계좌 연결 · 다시 연결 폼 (S-10, FR-CN-01, D4 · D5).
 * - 연결 요청은 react-query mutation을 거치지 않는다: mutation은 넘긴 값(비밀번호 · 인증서)을 상태 · 캐시에 보관한다.
 *   이 컴포넌트 안에서 FormData를 만들어 바로 보내고, 결과와 상관없이 민감한 값(비밀번호 · 계좌번호 · 계좌 비밀번호 · 파일)을 비운다.
 * - 오류는 사용자 문구 문자열만 꺼내 둔다. 오류 객체(요청 본문 FormData가 들어 있음)는 상태 · 콘솔에 남기지 않는다.
 * - 다시 연결은 기관을 미리 고른 같은 폼이다(FR-CN-05 — 같은 연동이 ACTIVE로 복구된다)
 */
export default function ConnectForm({
  presetOrganization,
  onConnected,
  onCancel,
}: {
  presetOrganization: string | null
  onConnected: (connection: Connection) => void
  onCancel?: () => void
}) {
  const institutions = useInstitutions(true)
  const [organization, setOrganization] = useState(presetOrganization ?? '')
  const [loginType, setLoginType] = useState<LoginType>('0')
  const [derFile, setDerFile] = useState<File | null>(null)
  const [keyFile, setKeyFile] = useState<File | null>(null)
  // 파일 입력은 값을 코드로 비울 수 없어 key를 바꿔 다시 그린다
  const [fileInputKey, setFileInputKey] = useState(0)
  const [password, setPassword] = useState('')
  const [loginId, setLoginId] = useState('')
  const [birthDate, setBirthDate] = useState('')
  const [accountNumber, setAccountNumber] = useState('')
  const [accountPassword, setAccountPassword] = useState('')
  const [submitting, setSubmitting] = useState(false)
  const [error, setError] = useState<string | null>(null)

  const reconnecting = presetOrganization !== null

  const clearSecrets = () => {
    setPassword('')
    setAccountNumber('')
    setAccountPassword('')
    setDerFile(null)
    setKeyFile(null)
    setFileInputKey((k) => k + 1)
  }

  const missingRequired =
    !organization ||
    !password ||
    !accountNumber.trim() ||
    (loginType === '1' ? !loginId.trim() : !derFile || !keyFile)

  const onSubmit = async (event: FormEvent) => {
    event.preventDefault()
    if (submitting) return
    if (missingRequired) {
      setError(REQUIRED_MISSING)
      return
    }
    const form = new FormData()
    form.append('organization', organization)
    form.append('businessType', SECURITIES_BUSINESS_TYPE)
    form.append('loginType', loginType)
    form.append('password', password)
    if (loginType === '1') {
      form.append('id', loginId.trim())
      if (birthDate.trim()) form.append('birthDate', birthDate.trim())
    } else if (derFile && keyFile) {
      form.append('derFile', derFile)
      form.append('keyFile', keyFile)
    }
    form.append('accountNumber', accountNumber.trim())
    if (accountPassword) form.append('accountPassword', accountPassword)

    setSubmitting(true)
    setError(null)
    try {
      const connection = await postConnection(form)
      onConnected(connection)
    } catch (caught) {
      // 문구 문자열만 남긴다 — 오류 객체에는 요청 본문이 들어 있다
      setError(errorMessage(caught, CONNECT_FAILED))
    } finally {
      clearSecrets()
      setSubmitting(false)
    }
  }

  return (
    <section
      aria-labelledby="connect-form-title"
      className="flex flex-col gap-3 rounded border p-3"
    >
      <h2 id="connect-form-title" className="text-sm font-medium">
        {reconnecting ? RECONNECT_TITLE : FORM_TITLE}
      </h2>
      <form
        className="flex flex-col gap-3"
        onSubmit={(e) => void onSubmit(e)}
        noValidate
      >
        <label className="flex flex-col gap-1 text-sm">
          {INSTITUTION_LABEL}
          {institutions.isError ? (
            <span className="text-rise text-xs">{LOAD_FAILED}</span>
          ) : (
            <select
              className={INPUT}
              value={organization}
              disabled={reconnecting || institutions.isPending}
              onChange={(e) => setOrganization(e.target.value)}
              required
            >
              <option value="">{INSTITUTION_PLACEHOLDER}</option>
              {institutions.data?.map((i) => (
                <option key={i.organizationCode} value={i.organizationCode}>
                  {i.name}
                </option>
              ))}
            </select>
          )}
        </label>

        <div
          role="tablist"
          aria-label="로그인 방식"
          className="flex rounded border text-sm"
        >
          {(
            [
              ['0', LOGIN_TYPE_CERT],
              ['1', LOGIN_TYPE_ID],
            ] as const
          ).map(([value, label]) => (
            <button
              key={value}
              type="button"
              role="tab"
              aria-selected={loginType === value}
              className={cn(
                'flex-1 px-2 py-1',
                loginType === value ? 'bg-neutral-800 text-white' : 'bg-white',
              )}
              onClick={() => {
                setLoginType(value)
                setError(null)
              }}
            >
              {label}
            </button>
          ))}
        </div>

        {loginType === '0' ? (
          <>
            <label className="flex flex-col gap-1 text-sm">
              {DER_FILE_LABEL}
              <input
                key={`der-${fileInputKey}`}
                type="file"
                accept=".der"
                className="text-xs"
                onChange={(e) => setDerFile(e.target.files?.[0] ?? null)}
                required
              />
            </label>
            <label className="flex flex-col gap-1 text-sm">
              {KEY_FILE_LABEL}
              <input
                key={`key-${fileInputKey}`}
                type="file"
                accept=".key"
                className="text-xs"
                onChange={(e) => setKeyFile(e.target.files?.[0] ?? null)}
                required
              />
            </label>
            <label className="flex flex-col gap-1 text-sm">
              {CERT_PASSWORD_LABEL}
              <input
                type="password"
                autoComplete="new-password"
                className={INPUT}
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </label>
          </>
        ) : (
          <>
            <label className="flex flex-col gap-1 text-sm">
              {ID_LABEL}
              <input
                type="text"
                autoComplete="off"
                className={INPUT}
                value={loginId}
                onChange={(e) => setLoginId(e.target.value)}
                required
              />
            </label>
            <label className="flex flex-col gap-1 text-sm">
              {ID_PASSWORD_LABEL}
              <input
                type="password"
                autoComplete="new-password"
                className={INPUT}
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </label>
            <label className="flex flex-col gap-1 text-sm">
              {BIRTH_DATE_LABEL}
              <input
                type="text"
                inputMode="numeric"
                autoComplete="off"
                maxLength={8}
                className={INPUT}
                value={birthDate}
                onChange={(e) => setBirthDate(e.target.value)}
              />
            </label>
          </>
        )}

        <label className="flex flex-col gap-1 text-sm">
          {ACCOUNT_NUMBER_LABEL}
          {/* 03에 화면 마스킹 규정이 없어 입력 중에는 보이게 둔다(입력 확인용). 저장 · 로그 · URL에는 남기지 않는다 */}
          <input
            type="text"
            inputMode="numeric"
            autoComplete="off"
            className={INPUT}
            value={accountNumber}
            onChange={(e) => setAccountNumber(e.target.value)}
            required
          />
        </label>
        <label className="flex flex-col gap-1 text-sm">
          {ACCOUNT_PASSWORD_LABEL}
          <input
            type="password"
            autoComplete="new-password"
            className={INPUT}
            value={accountPassword}
            onChange={(e) => setAccountPassword(e.target.value)}
          />
        </label>

        <p className="text-flat text-xs">{CREDENTIAL_NOTE}</p>
        {error && (
          <p role="alert" className="text-rise text-sm">
            {error}
          </p>
        )}
        <div className="flex gap-2">
          <button
            type="submit"
            className="rounded border bg-neutral-800 px-3 py-1 text-sm text-white disabled:opacity-50"
            disabled={submitting}
          >
            {submitting ? SUBMITTING : SUBMIT}
          </button>
          {onCancel && (
            <button
              type="button"
              className="rounded border px-3 py-1 text-sm"
              disabled={submitting}
              onClick={onCancel}
            >
              {CANCEL}
            </button>
          )}
        </div>
      </form>
    </section>
  )
}
