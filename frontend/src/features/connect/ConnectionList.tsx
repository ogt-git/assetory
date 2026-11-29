import { useState } from 'react'
import type { Connection } from '@/features/connect/api'
import {
  CANCEL,
  CONNECTION_STATUS_COPY,
  DISCONNECT,
  EMPTY_LIST,
  LAST_SYNCED_LABEL,
  LIST_TITLE,
  NEEDS_RECONNECT,
  NOT_SYNCED_YET,
  RECONNECT,
  disconnectConfirm,
} from '@/features/connect/copy'
import { formatDateTime } from '@/features/connect/format'
import { useDisconnect } from '@/features/connect/queries'
import { errorMessage } from '@/features/auth/session'
import { cn } from '@/shared/lib/cn'

/**
 * 연동 목록 (S-10, FR-CN-05) — 기관 · 상태 배지 · 마지막 수집 시각 · [해지] · 인증 실패 · 만료면 [다시 연결].
 * 해지는 화면 안에서 한 번 더 확인한다(브라우저 confirm 창 대신 — 모바일에서도 문구를 그대로 보여준다)
 */
export default function ConnectionList({
  connections,
  onReconnect,
  onDisconnected,
}: {
  connections: Connection[]
  onReconnect: (connection: Connection) => void
  /** 해지 성공 — 안내 문구는 페이지 한 곳(연결 안내와 같은 자리)에 둔다 */
  onDisconnected: () => void
}) {
  const disconnect = useDisconnect()
  const [confirmingId, setConfirmingId] = useState<number | null>(null)

  const onDisconnect = (id: number) => {
    disconnect.mutate(id, {
      onSuccess: () => {
        setConfirmingId(null)
        onDisconnected()
      },
    })
  }

  return (
    <section
      aria-labelledby="connections-title"
      className="flex flex-col gap-2"
    >
      <h2 id="connections-title" className="text-sm font-medium">
        {LIST_TITLE}
      </h2>
      {disconnect.isError && (
        <p role="alert" className="text-rise text-sm">
          {errorMessage(
            disconnect.error,
            '해지하지 못했어요. 잠시 후 다시 시도해 주세요.',
          )}
        </p>
      )}
      {connections.length === 0 ? (
        <p className="text-flat text-sm">{EMPTY_LIST}</p>
      ) : (
        <ul className="flex flex-col divide-y rounded border">
          {connections.map((c) => {
            const status = CONNECTION_STATUS_COPY[c.status]
            const confirming = confirmingId === c.id
            return (
              <li key={c.id} className="flex flex-col gap-2 px-3 py-2 text-sm">
                <div className="flex flex-wrap items-center gap-2">
                  <span className="font-medium break-all">
                    {c.institutionName}
                  </span>
                  <span
                    className={cn(
                      'rounded border px-1 text-xs',
                      status.tone === 'ok'
                        ? 'text-flat'
                        : 'text-rise border-current',
                    )}
                  >
                    {status.label}
                  </span>
                  <div className="ml-auto flex gap-2">
                    {NEEDS_RECONNECT[c.status] && (
                      <button
                        type="button"
                        className="rounded border px-2 py-0.5 text-xs"
                        onClick={() => onReconnect(c)}
                      >
                        {RECONNECT}
                      </button>
                    )}
                    <button
                      type="button"
                      className="rounded border px-2 py-0.5 text-xs"
                      aria-expanded={confirming}
                      onClick={() => setConfirmingId(confirming ? null : c.id)}
                    >
                      {DISCONNECT}
                    </button>
                  </div>
                </div>
                <p className="text-flat text-xs">
                  {LAST_SYNCED_LABEL}{' '}
                  {c.lastSyncedAt ? (
                    <span className="tabular-nums">
                      {formatDateTime(c.lastSyncedAt)}
                    </span>
                  ) : (
                    NOT_SYNCED_YET
                  )}
                </p>
                {confirming && (
                  <div
                    role="alertdialog"
                    aria-label={`${c.institutionName} 연동 해지 확인`}
                    className="flex flex-col gap-2 rounded bg-neutral-50 p-2"
                  >
                    <p className="text-sm whitespace-pre-line">
                      {disconnectConfirm(c.institutionName)}
                    </p>
                    <div className="flex gap-2">
                      <button
                        type="button"
                        className="text-rise rounded border border-current px-2 py-0.5 text-xs"
                        disabled={disconnect.isPending}
                        onClick={() => onDisconnect(c.id)}
                      >
                        {DISCONNECT}
                      </button>
                      <button
                        type="button"
                        className="rounded border px-2 py-0.5 text-xs"
                        onClick={() => setConfirmingId(null)}
                      >
                        {CANCEL}
                      </button>
                    </div>
                  </div>
                )}
              </li>
            )
          })}
        </ul>
      )}
    </section>
  )
}
