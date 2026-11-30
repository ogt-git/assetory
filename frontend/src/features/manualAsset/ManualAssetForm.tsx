import { useState, type FormEvent } from 'react'
import { errorMessage } from '@/features/auth/session'
import type {
  DepositDetail,
  ManualAsset,
  ManualAssetRequest,
  ManualAssetType,
} from '@/features/manualAsset/api'
import {
  ADD_TITLE,
  AMOUNT_POSITIVE,
  AUTO_RENEW_LABEL,
  BALANCE_LABEL,
  BALANCE_NOTE_DEPOSIT,
  BALANCE_ZERO_NOTE,
  CANCEL,
  CASH_NOTE,
  DATE_ORDER,
  EDIT_TITLE,
  MATURITY_DATE_LABEL,
  NAME_LABEL,
  NO_INTEREST_NOTE,
  PRINCIPAL_LABEL,
  PRINCIPAL_NOTE,
  RATE_LABEL,
  RATE_NOTE,
  RATE_RANGE,
  REQUIRED_MISSING,
  SAVE,
  SAVE_FAILED,
  SAVING,
  START_DATE_LABEL,
  TERM_AUTO_NOTE,
  TERM_LABEL,
  TYPE_FIELD,
  TYPE_LABEL,
  TYPE_LOCKED_NOTE,
  termMismatch,
} from '@/features/manualAsset/copy'
import {
  amountToDisplay,
  digitsOnly,
  monthsBetween,
  rateInput,
  toAmount,
  withCommas,
} from '@/features/manualAsset/form'
import {
  useCreateManualAsset,
  useUpdateManualAsset,
} from '@/features/manualAsset/queries'

const INPUT = 'rounded border px-2 py-1 text-sm'
const TYPES: ManualAssetType[] = ['DEPOSIT', 'SAVINGS', 'CASH']

function isDepositType(type: ManualAssetType): type is 'DEPOSIT' | 'SAVINGS' {
  return type === 'DEPOSIT' || type === 'SAVINGS'
}

/**
 * 수기 자산 등록 · 수정 폼 (FR-AS-07, 작업 12 D2 · D7 · D8 · D9).
 * - 수정은 기존 값으로 시작하고 유형은 고정한다(D2 — 예적금 상세를 새로 만들거나 지우는 수정 경로를 다루지 않게)
 * - 현금이면 예적금 상세 칸을 숨기고 전송에서 뺀다
 * - 금액은 쉼표 표시 문자열 ↔ 정수 전송(D8), 기간은 가입일 · 만기일로 자동 계산(D7)
 * - 클라이언트 검사는 안내용이다(빈 칸만 막는다). 0원 · 날짜 순서 · 금리 범위는 서버가 최종 판정하고 서버 문구를 보여준다(D9)
 */
export default function ManualAssetForm({
  editing,
  onSaved,
  onCancel,
}: {
  /** null이면 새로 등록 */
  editing: ManualAsset | null
  onSaved: () => void
  onCancel: () => void
}) {
  const create = useCreateManualAsset()
  const update = useUpdateManualAsset()
  const detail = editing?.depositDetail ?? null

  const [assetType, setAssetType] = useState<ManualAssetType>(
    editing?.assetType ?? 'DEPOSIT',
  )
  const [name, setName] = useState(editing?.name ?? '')
  const [balance, setBalance] = useState(
    editing ? amountToDisplay(editing.balance) : '',
  )
  const [rate, setRate] = useState(detail ? String(detail.interestRate) : '')
  const [startDate, setStartDate] = useState(detail?.startDate ?? '')
  const [maturityDate, setMaturityDate] = useState(detail?.maturityDate ?? '')
  const [principal, setPrincipal] = useState(
    detail ? amountToDisplay(detail.principal) : '',
  )
  const [term, setTerm] = useState(detail ? String(detail.saveTerm) : '')
  // 사용자가 기간을 직접 고쳤으면 날짜를 바꿔도 덮어쓰지 않는다(D7). 수정 폼은 저장된 값을 존중해 처음부터 직접 입력으로 본다
  const [termTouched, setTermTouched] = useState(detail !== null)
  const [autoRenew, setAutoRenew] = useState(detail?.autoRenew ?? false)
  const [error, setError] = useState<string | null>(null)

  const depositType = isDepositType(assetType)
  const saving = create.isPending || update.isPending
  const computedTerm = monthsBetween(startDate, maturityDate)
  const termMismatched =
    depositType &&
    computedTerm !== null &&
    term !== '' &&
    Number(term) !== computedTerm

  const onDateChange = (nextStart: string, nextMaturity: string) => {
    setStartDate(nextStart)
    setMaturityDate(nextMaturity)
    if (!termTouched) {
      const months = monthsBetween(nextStart, nextMaturity)
      setTerm(months === null ? '' : String(months))
    }
  }

  // 안내용 검사 — 막지 않는다(서버가 판정)
  const balanceAmount = toAmount(balance)
  const principalAmount = toAmount(principal)
  const rateValue = rate === '' ? null : Number(rate)
  const hints: string[] = []
  if (balanceAmount === 0 || principalAmount === 0) hints.push(AMOUNT_POSITIVE)
  if (depositType && startDate && maturityDate && maturityDate <= startDate) {
    hints.push(DATE_ORDER)
  }
  if (
    depositType &&
    rateValue !== null &&
    !(rateValue >= 0 && rateValue < 100)
  ) {
    hints.push(RATE_RANGE)
  }

  const onSubmit = (event: FormEvent) => {
    event.preventDefault()
    if (saving) return
    // 빈 칸은 요청을 만들 수 없어 여기서 막는다
    const missing =
      !name.trim() ||
      balanceAmount === null ||
      (depositType &&
        (rateValue === null ||
          Number.isNaN(rateValue) ||
          !startDate ||
          !maturityDate ||
          principalAmount === null ||
          term === ''))
    if (missing) {
      setError(REQUIRED_MISSING)
      return
    }
    let depositDetail: DepositDetail | undefined
    if (depositType) {
      depositDetail = {
        interestRate: rateValue as number,
        startDate,
        maturityDate,
        principal: principalAmount as number,
        saveTerm: Number(term),
        autoRenew,
      }
    }
    const request: ManualAssetRequest = {
      assetType,
      name: name.trim(),
      balance: balanceAmount as number,
      ...(depositDetail ? { depositDetail } : {}),
    }
    setError(null)
    const callbacks = {
      onSuccess: () => onSaved(),
      onError: (caught: unknown) => setError(errorMessage(caught, SAVE_FAILED)),
    }
    if (editing) {
      update.mutate({ id: editing.id, request }, callbacks)
    } else {
      create.mutate(request, callbacks)
    }
  }

  return (
    <section
      aria-labelledby="manual-form-title"
      className="flex flex-col gap-3 rounded border p-3"
    >
      <h3 id="manual-form-title" className="text-sm font-medium">
        {editing ? EDIT_TITLE : ADD_TITLE}
      </h3>
      <form className="flex flex-col gap-3" onSubmit={onSubmit} noValidate>
        <fieldset className="flex flex-col gap-1 text-sm">
          <legend className="mb-1">{TYPE_FIELD}</legend>
          {editing ? (
            <>
              <p className="font-medium">{TYPE_LABEL[assetType]}</p>
              <p className="text-flat text-xs">{TYPE_LOCKED_NOTE}</p>
            </>
          ) : (
            <div className="flex flex-wrap gap-3">
              {TYPES.map((type) => (
                <label key={type} className="flex items-center gap-1">
                  <input
                    type="radio"
                    name="manual-asset-type"
                    checked={assetType === type}
                    onChange={() => setAssetType(type)}
                  />
                  {TYPE_LABEL[type]}
                </label>
              ))}
            </div>
          )}
          {assetType === 'CASH' && (
            <p className="text-flat text-xs">{CASH_NOTE}</p>
          )}
        </fieldset>

        <label className="flex flex-col gap-1 text-sm">
          {NAME_LABEL}
          <input
            className={INPUT}
            type="text"
            maxLength={100}
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </label>

        <label className="flex flex-col gap-1 text-sm">
          {BALANCE_LABEL}
          <input
            className={`${INPUT} tabular-nums`}
            type="text"
            inputMode="numeric"
            value={balance}
            onChange={(e) => setBalance(withCommas(digitsOnly(e.target.value)))}
            required
          />
          <span className="text-flat text-xs">
            {depositType ? `${BALANCE_NOTE_DEPOSIT} ` : ''}
            {BALANCE_ZERO_NOTE} {NO_INTEREST_NOTE}
          </span>
        </label>

        {depositType && (
          <>
            <label className="flex flex-col gap-1 text-sm">
              {RATE_LABEL}
              <input
                className={`${INPUT} tabular-nums`}
                type="text"
                inputMode="decimal"
                value={rate}
                onChange={(e) => setRate(rateInput(e.target.value))}
                required
              />
              <span className="text-flat text-xs">{RATE_NOTE}</span>
            </label>
            <div className="grid grid-cols-2 gap-2">
              <label className="flex flex-col gap-1 text-sm">
                {START_DATE_LABEL}
                <input
                  className={INPUT}
                  type="date"
                  value={startDate}
                  onChange={(e) => onDateChange(e.target.value, maturityDate)}
                  required
                />
              </label>
              <label className="flex flex-col gap-1 text-sm">
                {MATURITY_DATE_LABEL}
                <input
                  className={INPUT}
                  type="date"
                  value={maturityDate}
                  onChange={(e) => onDateChange(startDate, e.target.value)}
                  required
                />
              </label>
            </div>
            <label className="flex flex-col gap-1 text-sm">
              {PRINCIPAL_LABEL}
              <input
                className={`${INPUT} tabular-nums`}
                type="text"
                inputMode="numeric"
                value={principal}
                onChange={(e) =>
                  setPrincipal(withCommas(digitsOnly(e.target.value)))
                }
                required
              />
              <span className="text-flat text-xs">
                {PRINCIPAL_NOTE[assetType as 'DEPOSIT' | 'SAVINGS']}
              </span>
            </label>
            <label className="flex flex-col gap-1 text-sm">
              {TERM_LABEL}
              <input
                className={`${INPUT} tabular-nums`}
                type="text"
                inputMode="numeric"
                value={term}
                onChange={(e) => {
                  setTermTouched(true)
                  setTerm(digitsOnly(e.target.value))
                }}
                required
              />
              <span className="text-flat text-xs">{TERM_AUTO_NOTE}</span>
              {termMismatched && computedTerm !== null && (
                <span className="text-partial text-xs">
                  {termMismatch(computedTerm)}
                </span>
              )}
            </label>
            <label className="flex items-center gap-2 text-sm">
              <input
                type="checkbox"
                checked={autoRenew}
                onChange={(e) => setAutoRenew(e.target.checked)}
              />
              {AUTO_RENEW_LABEL}
            </label>
          </>
        )}

        {hints.length > 0 && (
          <ul className="text-partial text-xs">
            {hints.map((hint) => (
              <li key={hint}>{hint}</li>
            ))}
          </ul>
        )}
        {error && (
          <p role="alert" className="text-rise text-sm">
            {error}
          </p>
        )}
        <div className="flex gap-2">
          <button
            type="submit"
            className="rounded border bg-neutral-800 px-3 py-1 text-sm text-white disabled:opacity-50"
            disabled={saving}
          >
            {saving ? SAVING : SAVE}
          </button>
          <button
            type="button"
            className="rounded border px-3 py-1 text-sm"
            disabled={saving}
            onClick={onCancel}
          >
            {CANCEL}
          </button>
        </div>
      </form>
    </section>
  )
}
