import type { StockEventDetailEvent } from '@/features/analysis/api'
import { BACKFILLED_LABEL, BACKFILLED_NOTE } from '@/features/analysis/copy'
import { cn } from '@/shared/lib/cn'
import {
  formatRate,
  formatShortDate,
  formatSignedKRW,
} from '@/shared/lib/format'

/** 증감 색 — 0 · null은 변동 없음 색 */
function toneClass(value: number | null) {
  if (value == null || value === 0) return 'text-flat'
  return value > 0 ? 'text-rise' : 'text-fall'
}

/**
 * ① 내 변동 (S-04) — 사용자별 값 그대로. 소급(연동 전) 이벤트는 금액 3개가 없어 금액 대신 안내를 보여준다(0으로 채우지 않음)
 */
export default function EventHeader({
  event,
}: {
  event: StockEventDetailEvent
}) {
  return (
    <section aria-labelledby="event-title" className="flex flex-col gap-1">
      <p className="text-flat text-xs">{formatShortDate(event.eventDate)}</p>
      <h1 id="event-title" className="text-lg font-bold break-all">
        {event.stockName}{' '}
        <span className="text-flat text-sm font-normal">전 거래일 대비</span>{' '}
        <span className={cn('tabular-nums', toneClass(event.changeRate))}>
          {formatRate(event.changeRate)}
        </span>
        {event.changeAmount != null && (
          <span
            className={cn(
              'ml-1 text-base tabular-nums',
              toneClass(event.changeAmount),
            )}
          >
            ({formatSignedKRW(event.changeAmount)})
          </span>
        )}
      </h1>
      {event.backfilled ? (
        <p className="text-sm">
          <span className="text-partial font-medium">{BACKFILLED_LABEL}</span>
          <span className="text-flat"> · {BACKFILLED_NOTE}</span>
        </p>
      ) : (
        <p className="text-flat text-sm">
          내 자산의{' '}
          <span className="tabular-nums">
            {formatRate(event.positionRatio, { signed: false })}
          </span>
          {' · '}원금 대비{' '}
          <span className={cn('tabular-nums', toneClass(event.profitLossRate))}>
            {formatRate(event.profitLossRate)}
          </span>
        </p>
      )}
    </section>
  )
}
