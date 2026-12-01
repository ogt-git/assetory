import { useState } from 'react'
import type { ManualAsset } from '@/features/manualAsset/api'
import {
  ADD,
  DELETED,
  LOAD_FAILED,
  NO_INTEREST_NOTE,
  REFLECT_NOTE,
  RETRY,
  SAVED,
  SECTION_TITLE,
} from '@/features/manualAsset/copy'
import ManualAssetForm from '@/features/manualAsset/ManualAssetForm'
import ManualAssetList from '@/features/manualAsset/ManualAssetList'
import { useManualAssets } from '@/features/manualAsset/queries'

/** 폼 상태 — 닫힘 / 새로 등록 / 수정 */
type FormState =
  { mode: 'closed' } | { mode: 'create' } | { mode: 'edit'; asset: ManualAsset }

/**
 * S-10 안 "직접 등록한 자산" 영역 (FR-AS-07, 작업 12 D1) — 예금 · 적금 · 현금(입출금 포함)의 목록 · 등록 · 수정 · 삭제.
 * 여기서 바꾼 값은 현재값이고, 대시보드 · 자산 기록에는 다음 자산 기록부터 반영된다(D6)
 */
export default function ManualAssetSection() {
  const assets = useManualAssets()
  const [form, setForm] = useState<FormState>({ mode: 'closed' })
  const [notice, setNotice] = useState<string | null>(null)

  return (
    <section
      aria-labelledby="manual-assets-title"
      className="flex flex-col gap-2"
    >
      <div className="flex items-center justify-between gap-2">
        <h2 id="manual-assets-title" className="text-sm font-medium">
          {SECTION_TITLE}
        </h2>
        {form.mode === 'closed' && (
          <button
            type="button"
            className="rounded border px-2 py-0.5 text-xs"
            onClick={() => {
              setNotice(null)
              setForm({ mode: 'create' })
            }}
          >
            {ADD}
          </button>
        )}
      </div>
      <p className="text-flat text-xs">
        {REFLECT_NOTE} {NO_INTEREST_NOTE}
      </p>
      {notice && (
        <p role="status" className="rounded bg-neutral-50 p-2 text-sm">
          {notice}
        </p>
      )}

      {assets.isPending && <p className="text-flat text-sm">불러오는 중…</p>}
      {assets.isError && (
        <div className="flex items-center gap-2 text-sm">
          <p className="text-rise">{LOAD_FAILED}</p>
          <button
            type="button"
            className="rounded border px-2 py-0.5"
            onClick={() => void assets.refetch()}
          >
            {RETRY}
          </button>
        </div>
      )}
      {assets.data && (
        <ManualAssetList
          assets={assets.data}
          onEdit={(asset) => {
            setNotice(null)
            setForm({ mode: 'edit', asset })
          }}
          onDeleted={() => {
            setForm({ mode: 'closed' })
            setNotice(DELETED)
          }}
        />
      )}

      {form.mode !== 'closed' && (
        <ManualAssetForm
          key={form.mode === 'edit' ? `edit-${form.asset.id}` : 'create'}
          editing={form.mode === 'edit' ? form.asset : null}
          onSaved={() => {
            setForm({ mode: 'closed' })
            setNotice(SAVED)
          }}
          onCancel={() => setForm({ mode: 'closed' })}
        />
      )}
    </section>
  )
}
