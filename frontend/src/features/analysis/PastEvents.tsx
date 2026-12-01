import { Link } from 'react-router-dom'
import { paths } from '@/app/paths'
import type { StockEventDetailPastEvent } from '@/features/analysis/api'
import { NO_PAST_EVENTS, PAST_EVENTS_TITLE } from '@/features/analysis/copy'
import { cn } from '@/shared/lib/cn'
import { formatRate, formatShortDate } from '@/shared/lib/format'

function toneClass(value: number) {
  if (value === 0) return 'text-flat'
  return value > 0 ? 'text-rise' : 'text-fall'
}

/** ⑥ 이 종목의 지난 이벤트 — 누르면 그 날짜의 S-04(같은 화면 순환) */
export default function PastEvents({
  ticker,
  eventDate,
  pastEvents,
}: {
  ticker: string
  eventDate: string
  pastEvents: StockEventDetailPastEvent[]
}) {
  return (
    <section aria-labelledby="past-title" className="flex flex-col gap-2">
      <h2 id="past-title" className="text-sm font-medium">
        {PAST_EVENTS_TITLE}
      </h2>
      {pastEvents.length === 0 ? (
        <p className="text-flat text-sm">{NO_PAST_EVENTS}</p>
      ) : (
        <ul className="flex flex-wrap gap-2 text-sm">
          {pastEvents.map((p) => (
            <li key={p.eventDate}>
              <Link
                to={paths.analysis(ticker, p.eventDate)}
                className="inline-flex gap-1 rounded border px-2 py-1"
              >
                <span className="tabular-nums">
                  {formatShortDate(p.eventDate, eventDate)}
                </span>
                <span className={cn('tabular-nums', toneClass(p.changeRate))}>
                  {formatRate(p.changeRate)}
                </span>
              </Link>
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}
