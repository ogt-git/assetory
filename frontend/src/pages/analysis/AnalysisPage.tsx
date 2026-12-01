import type { ReactNode } from 'react'
import { Link, useParams } from 'react-router-dom'
import { paths } from '@/app/paths'
import {
  BACK_TO_RECORDS,
  LOAD_FAILED,
  NOT_FOUND_NOTE,
  NOT_FOUND_TITLE,
  RETRY,
  VIEW_IN_RECORDS,
} from '@/features/analysis/copy'
import EventHeader from '@/features/analysis/EventHeader'
import { DisclosureTimeline, NewsList } from '@/features/analysis/EvidenceLists'
import MarketComparison from '@/features/analysis/MarketComparison'
import PastEvents from '@/features/analysis/PastEvents'
import { isNotFound, useStockEventDetail } from '@/features/analysis/queries'
import { summaryView } from '@/features/analysis/status'
import SummaryBlock from '@/features/analysis/SummaryBlock'

/**
 * S-04 원인 분석 상세 (03 §5) — GET /api/stock-events/{ticker}/{date} 한 번으로 모든 블록을 그린다(저장값만).
 * 순서: ① 내 변동 ② 근거 상태 + 요약 ③ 근거 타임라인(공시) ④ 같은 날 보도 ⑤ 시장 비교 ⑥ 지난 이벤트 ⑦ 자산 기록에서 보기.
 * [목표 영향] · [알림 조정]은 S-06 · S-09가 생긴 뒤 노출한다(지금은 그리지 않음)
 */
export default function AnalysisPage() {
  const { stockCode = '', date = '' } = useParams()
  const detail = useStockEventDetail(stockCode, date)

  if (detail.isPending) {
    return (
      <Shell>
        <p className="text-flat text-sm">불러오는 중…</p>
      </Shell>
    )
  }
  if (detail.isError) {
    return (
      <Shell>
        {isNotFound(detail.error) ? (
          <div className="flex flex-col items-start gap-2">
            <h1 className="text-lg font-bold">{NOT_FOUND_TITLE}</h1>
            <p className="text-flat text-sm">{NOT_FOUND_NOTE}</p>
            <Link
              to={paths.records()}
              className="rounded border px-3 py-1 text-sm"
            >
              {BACK_TO_RECORDS}
            </Link>
          </div>
        ) : (
          <div className="flex items-center gap-2 text-sm">
            <p className="text-rise">{LOAD_FAILED}</p>
            <button
              type="button"
              className="rounded border px-2 py-0.5"
              onClick={() => void detail.refetch()}
            >
              {RETRY}
            </button>
          </div>
        )}
      </Shell>
    )
  }

  const data = detail.data
  const view = summaryView(data)
  // 근거 0건(NO_EVIDENCE · ETF 포함)은 근거 상태 문구 + 시장 비교만 — 빈 목록 블록을 그리지 않는다(03, D3)
  const showEvidence = view.kind !== 'NO_EVIDENCE'

  return (
    <Shell>
      <EventHeader event={data.event} />
      <SummaryBlock analysis={data.analysis} view={view} />
      {showEvidence && (
        <>
          <DisclosureTimeline
            disclosures={data.disclosures}
            eventDate={data.event.eventDate}
          />
          <NewsList
            news={data.news}
            counts={data.evidenceCounts}
            eventDate={data.event.eventDate}
          />
        </>
      )}
      {/* 지난 이벤트로 이동하면 토글을 그 이벤트의 비교 지수로 다시 시작한다 */}
      <MarketComparison
        key={`${data.event.ticker}-${data.event.eventDate}`}
        market={data.market}
        changeRate={data.event.changeRate}
      />
      <PastEvents
        ticker={data.event.ticker}
        eventDate={data.event.eventDate}
        pastEvents={data.pastEvents}
      />
      <div className="flex flex-wrap gap-2 border-t pt-4">
        <Link
          to={paths.records(data.event.eventDate)}
          className="rounded border px-3 py-1 text-sm"
        >
          {VIEW_IN_RECORDS}
        </Link>
      </div>
    </Shell>
  )
}

function Shell({ children }: { children: ReactNode }) {
  return (
    <div className="mx-auto flex max-w-xl flex-col gap-5 p-4">{children}</div>
  )
}
