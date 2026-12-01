import { refreshError, type RefreshOutcome } from '@/features/connect/api'
import {
  NEXT_AVAILABLE_LABEL,
  REFRESH_ACCOUNT_STATUS,
  REFRESH_BUTTON,
  REFRESH_DONE,
  REFRESH_FAILED,
  REFRESH_IN_PROGRESS,
  REFRESH_NOTE,
  REFRESH_PARTIAL,
  REFRESHING,
  cooldownMessage,
} from '@/features/connect/copy'
import { formatDateTime } from '@/features/connect/format'
import { useStockRefresh } from '@/features/connect/queries'
import { errorMessage } from '@/features/auth/session'
import { cn } from '@/shared/lib/cn'

/**
 * 증권 수동 새로고침 (FR-CN-09, D6) — 현재 예수금 · 보유 종목만 다시 불러온다. 일별 기록 · 감지 · 알림은 만들지 않는다(5-C).
 * 5분 쿨다운(429) · 이미 동기화 중(409) · 일부 실패(502, 계정별 결과)를 구분해 보여준다
 */
export default function StockRefreshPanel({ enabled }: { enabled: boolean }) {
  const refresh = useStockRefresh()

  return (
    <section
      aria-labelledby="refresh-title"
      className="flex flex-col gap-2 rounded border p-3"
    >
      <div className="flex flex-wrap items-center justify-between gap-2">
        <h2 id="refresh-title" className="text-sm font-medium">
          {REFRESH_BUTTON}
        </h2>
        <button
          type="button"
          className="rounded border px-3 py-1 text-sm disabled:opacity-50"
          disabled={!enabled || refresh.isPending}
          onClick={() => refresh.mutate()}
        >
          {refresh.isPending ? REFRESHING : REFRESH_BUTTON}
        </button>
      </div>
      <p className="text-flat text-xs">{REFRESH_NOTE}</p>
      {refresh.isSuccess && <RefreshResult outcome={refresh.data} />}
      {refresh.isError && (
        <p role="alert" className="text-rise text-sm">
          {errorText(refresh.error)}
        </p>
      )}
    </section>
  )
}

function errorText(error: unknown): string {
  const kind = refreshError(error)
  switch (kind.kind) {
    case 'COOLDOWN':
      return cooldownMessage(kind.retryAfterSeconds)
    case 'IN_PROGRESS':
      return REFRESH_IN_PROGRESS
    case 'OTHER':
      return errorMessage(error, REFRESH_FAILED)
  }
}

function RefreshResult({ outcome }: { outcome: RefreshOutcome }) {
  const { partial, result } = outcome
  return (
    <div role="status" className="flex flex-col gap-1 text-sm">
      <p className={cn(partial && 'text-rise')}>
        {partial ? REFRESH_PARTIAL : REFRESH_DONE}
      </p>
      <ul className="flex flex-col gap-0.5 text-xs">
        {result.accounts.map((a) => (
          <li key={a.connectionId} className="flex flex-wrap gap-x-2">
            <span className="font-medium">{a.institutionName}</span>
            <span
              className={cn(a.status === 'FAILED' ? 'text-rise' : 'text-flat')}
            >
              {REFRESH_ACCOUNT_STATUS[a.status]}
            </span>
            {a.message && <span className="text-flat">{a.message}</span>}
          </li>
        ))}
      </ul>
      <p className="text-flat text-xs">
        {NEXT_AVAILABLE_LABEL}{' '}
        <span className="tabular-nums">
          {formatDateTime(result.nextAvailableAt)}
        </span>
      </p>
    </div>
  )
}
