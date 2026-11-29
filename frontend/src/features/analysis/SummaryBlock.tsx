import type { StockEventDetailAnalysis } from '@/features/analysis/api'
import {
  EVIDENCE_STATUS_COPY,
  NOT_SUMMARIZED_COPY,
  SUMMARY_NOTE,
  SUMMARY_PREPARING,
  SUMMARY_TITLE,
  SUMMARY_UNAVAILABLE,
} from '@/features/analysis/copy'
import { evidenceStatusKey, type SummaryView } from '@/features/analysis/status'

/**
 * ② 근거 상태 + 요약 (S-04) — 근거 상태는 신뢰 등급이 아니라 근거 확인 결과다(03). 요약은 텍스트로만 그린다.
 * 요약이 없어도 근거 · 시장 비교는 다른 블록이 항상 보여준다(NFR-RL-05)
 */
export default function SummaryBlock({
  analysis,
  view,
}: {
  analysis: StockEventDetailAnalysis
  view: SummaryView
}) {
  const statusKey = evidenceStatusKey(analysis.evidenceStatus)
  const status = statusKey ? EVIDENCE_STATUS_COPY[statusKey] : null

  return (
    <section
      aria-labelledby="summary-title"
      className="flex flex-col gap-2 rounded border p-3"
    >
      <h2 id="summary-title" className="text-sm">
        <span className="text-flat">근거 상태: </span>
        <span className="font-medium">{status ? status.label : '확인 중'}</span>
      </h2>
      {status && <p className="text-sm">{status.description}</p>}
      <SummaryBody view={view} />
    </section>
  )
}

function SummaryBody({ view }: { view: SummaryView }) {
  switch (view.kind) {
    case 'SUMMARY':
      return (
        <div className="flex flex-col gap-1 border-t pt-2">
          <p className="text-flat text-xs">{SUMMARY_TITLE}</p>
          <p className="text-sm whitespace-pre-line">“{view.text}”</p>
          <p className="text-flat text-xs">{SUMMARY_NOTE}</p>
        </div>
      )
    case 'PREPARING':
      return (
        <p className="text-flat border-t pt-2 text-sm">{SUMMARY_PREPARING}</p>
      )
    case 'NO_EVIDENCE':
      // 근거 0건 — 근거 상태 문구 + 시장 비교만(LLM 미호출)
      return null
    case 'NOT_SUMMARIZED':
      return (
        <p className="text-flat border-t pt-2 text-sm">
          {NOT_SUMMARIZED_COPY[view.reason]}
        </p>
      )
    case 'UNAVAILABLE':
      return (
        <p className="text-flat border-t pt-2 text-sm">{SUMMARY_UNAVAILABLE}</p>
      )
  }
}
