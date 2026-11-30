import { useState } from 'react'
import type { Connection } from '@/features/connect/api'
import ConnectForm from '@/features/connect/ConnectForm'
import ConnectionList from '@/features/connect/ConnectionList'
import {
  CONNECTED,
  DISCONNECTED,
  LOAD_FAILED,
  MANUAL_ASSET_NOTE,
  PAGE_TITLE,
  RETRY,
} from '@/features/connect/copy'
import {
  useConnections,
  useInvalidateConnections,
} from '@/features/connect/queries'
import StockRefreshPanel from '@/features/connect/StockRefreshPanel'
import ManualAssetSection from '@/features/manualAsset/ManualAssetSection'

/**
 * S-10 계좌 연동 (03 S-10) — 연동 목록 · 증권 수동 새로고침 · 연결(새로 · 다시) · 수기 등록 안내.
 * 연결 · 해지 · 새로고침은 현재 자산만 바꾼다. 대시보드 · 자산 기록은 일별 기록 기준이라 다음 기록 시각 이후에 바뀐다(5-C)
 */
export default function ConnectPage() {
  const { query: connections, watchSync } = useConnections()
  const invalidate = useInvalidateConnections()
  // 다시 연결할 기관 — null이면 새 연결 폼
  const [reconnectTarget, setReconnectTarget] = useState<Connection | null>(
    null,
  )
  const [notice, setNotice] = useState<string | null>(null)
  // 연결이 끝나면 폼을 새로 그려 입력 상태를 처음으로 되돌린다
  const [formKey, setFormKey] = useState(0)

  const onConnected = (connection: Connection) => {
    setNotice(CONNECTED)
    setReconnectTarget(null)
    setFormKey((k) => k + 1)
    // 첫 수집을 기다리며 목록을 자동 갱신한다(D7) — 다시 연결이면 이전 수집 시각이 바뀔 때까지
    watchSync(connection)
    void invalidate()
  }

  const hasActive =
    connections.data?.some((c) => c.status === 'ACTIVE') ?? false

  return (
    <div className="mx-auto flex max-w-xl flex-col gap-5 p-4">
      <h1 className="text-xl font-bold">{PAGE_TITLE}</h1>

      {notice && (
        <p role="status" className="rounded bg-neutral-50 p-2 text-sm">
          {notice}
        </p>
      )}

      {connections.isPending && (
        <p className="text-flat text-sm">불러오는 중…</p>
      )}
      {connections.isError && (
        <div className="flex items-center gap-2 text-sm">
          <p className="text-rise">{LOAD_FAILED}</p>
          <button
            type="button"
            className="rounded border px-2 py-0.5"
            onClick={() => void connections.refetch()}
          >
            {RETRY}
          </button>
        </div>
      )}
      {connections.data && (
        <>
          <ConnectionList
            connections={connections.data}
            onDisconnected={() => setNotice(DISCONNECTED)}
            onReconnect={(c) => {
              setNotice(null)
              setReconnectTarget(c)
            }}
          />
          <StockRefreshPanel enabled={hasActive} />
        </>
      )}

      <ConnectForm
        key={reconnectTarget ? `re-${reconnectTarget.id}` : `new-${formKey}`}
        presetOrganization={reconnectTarget?.organizationCode ?? null}
        onConnected={onConnected}
        onCancel={reconnectTarget ? () => setReconnectTarget(null) : undefined}
      />

      <p className="text-flat text-xs">{MANUAL_ASSET_NOTE}</p>

      {/* 수기 자산(FR-AS-07, 작업 12) — 연동과 독립된 영역. 기존 연결 · 해지 · 새로고침에 영향을 주지 않는다 */}
      <ManualAssetSection />
    </div>
  )
}
