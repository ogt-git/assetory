import { useState } from 'react'
import { errorMessage } from '@/features/auth/session'
import { formatDateTime } from '@/features/connect/format'
import type { ManualAsset } from '@/features/manualAsset/api'
import {
  CANCEL,
  DELETE,
  DELETE_FAILED,
  EDIT,
  EMPTY_LIST,
  MATURITY_SHORT,
  RATE_SHORT,
  TYPE_SHORT,
  UPDATED_SHORT,
  deleteConfirm,
} from '@/features/manualAsset/copy'
import { useDeleteManualAsset } from '@/features/manualAsset/queries'
import { formatKRW, formatShortDate } from '@/shared/lib/format'

/** 오늘 날짜 'yyyy-MM-dd'(로컬) — 만기일 표시에서 연도를 붙일지 정하는 기준 */
function todayIso(): string {
  const now = new Date()
  const month = String(now.getMonth() + 1).padStart(2, '0')
  const day = String(now.getDate()).padStart(2, '0')
  return `${now.getFullYear()}-${month}-${day}`
}

/**
 * 직접 등록한 자산 목록 (FR-AS-07) — 이름 · 유형 · 현재 금액 · (예적금) 연 금리 · 만기일 · 마지막 수정 시각 + [수정] · [삭제].
 * 삭제는 화면 안에서 한 번 더 확인한다(D10, 작업 10 해지 확인과 같은 방식). 삭제 = 비활성, 지난 기록은 남는다
 */
export default function ManualAssetList({
  assets,
  onEdit,
  onDeleted,
}: {
  assets: ManualAsset[]
  onEdit: (asset: ManualAsset) => void
  onDeleted: () => void
}) {
  const remove = useDeleteManualAsset()
  const [confirmingId, setConfirmingId] = useState<number | null>(null)

  if (assets.length === 0) {
    return <p className="text-flat text-sm">{EMPTY_LIST}</p>
  }

  return (
    <>
      {remove.isError && (
        <p role="alert" className="text-rise text-sm">
          {errorMessage(remove.error, DELETE_FAILED)}
        </p>
      )}
      <ul className="flex flex-col divide-y rounded border">
        {assets.map((asset) => {
          const confirming = confirmingId === asset.id
          const detail = asset.depositDetail
          return (
            <li
              key={asset.id}
              className="flex flex-col gap-1 px-3 py-2 text-sm"
            >
              <div className="flex flex-wrap items-center gap-2">
                <span className="font-medium break-all">{asset.name}</span>
                <span className="text-flat rounded border px-1 text-xs">
                  {TYPE_SHORT[asset.assetType]}
                </span>
                <div className="ml-auto flex gap-2">
                  <button
                    type="button"
                    className="rounded border px-2 py-0.5 text-xs"
                    onClick={() => onEdit(asset)}
                  >
                    {EDIT}
                  </button>
                  <button
                    type="button"
                    className="rounded border px-2 py-0.5 text-xs"
                    aria-expanded={confirming}
                    onClick={() =>
                      setConfirmingId(confirming ? null : asset.id)
                    }
                  >
                    {DELETE}
                  </button>
                </div>
              </div>
              <p className="tabular-nums">{formatKRW(asset.balance)}</p>
              <p className="text-flat flex flex-wrap gap-x-2 text-xs">
                {detail && (
                  <>
                    <span>
                      {RATE_SHORT} {detail.interestRate}%
                    </span>
                    <span>
                      {/* 만기는 대개 올해가 아니므로 해가 다르면 연도를 붙인다 */}
                      {MATURITY_SHORT}{' '}
                      {formatShortDate(detail.maturityDate, todayIso())}
                    </span>
                  </>
                )}
                <span>
                  {UPDATED_SHORT} {formatDateTime(asset.updatedAt)}
                </span>
              </p>
              {confirming && (
                <div
                  role="alertdialog"
                  aria-label={`${asset.name} 삭제 확인`}
                  className="flex flex-col gap-2 rounded bg-neutral-50 p-2"
                >
                  <p className="text-sm whitespace-pre-line">
                    {deleteConfirm(asset.name)}
                  </p>
                  <div className="flex gap-2">
                    <button
                      type="button"
                      className="text-rise rounded border border-current px-2 py-0.5 text-xs"
                      disabled={remove.isPending}
                      onClick={() =>
                        remove.mutate(asset.id, {
                          onSuccess: () => {
                            setConfirmingId(null)
                            onDeleted()
                          },
                        })
                      }
                    >
                      {DELETE}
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
    </>
  )
}
