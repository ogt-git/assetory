import { Link } from 'react-router-dom'
import { paths } from '@/app/paths'
import { EVIDENCE_STATUS_COPY } from '@/features/analysis/copy'
import type { StockEventDetailResponse } from '@/features/analysis/api'
import {
  BACKFILLED_NO_AMOUNT,
  BEST_LABEL,
  BEST_NOTE,
  DIRECTION_WORD,
  EMPTY,
  EMPTY_NOTE,
  EVIDENCE_PENDING,
  LOADING,
  MATURITY_NOTE,
  MY_AMOUNT,
  SECTION_TITLE,
  baseDateLabel,
  maturityLabel,
} from '@/features/changeCards/copy'
import type { ChangeCard } from '@/features/changeCards/select'
import { useChangeCards } from '@/features/changeCards/useChangeCards'
import { cn } from '@/shared/lib/cn'
import {
  formatRate,
  formatShortDate,
  formatSignedKRW,
} from '@/shared/lib/format'

function toneClass(sign: 'UP' | 'DOWN' | 'FLAT') {
  return sign === 'UP'
    ? 'text-rise'
    : sign === 'DOWN'
      ? 'text-fall'
      : 'text-flat'
}

const CARD = 'flex flex-col gap-1 rounded border p-3 text-sm'

/**
 * S-01 ① 오늘의 변화 카드 (03 §2, FR-UI-01) — 최대 3장, 항상 "MM/DD 기준"(최근 COMPLETE 기록일)을 함께 보여준다.
 * 이벤트 → S-04, 선방 종목 → S-02 그 날짜(S-05 없음), 만기 → S-10 직접 등록한 자산
 */
export default function ChangeCards() {
  const { asOfDate, cards, loading, details } = useChangeCards()

  // 기준이 되는 COMPLETE 기록이 없으면 그리지 않는다(기록이 아예 없으면 대시보드가 빈 상태를 보여준다)
  if (!loading && asOfDate === null) return null

  return (
    <section
      aria-labelledby="change-cards-title"
      className="flex flex-col gap-2"
    >
      <div className="flex items-baseline justify-between gap-2">
        <h2 id="change-cards-title" className="text-flat text-sm">
          {SECTION_TITLE}
        </h2>
        {asOfDate && (
          <span className="text-flat text-xs tabular-nums">
            {baseDateLabel(formatShortDate(asOfDate))}
          </span>
        )}
      </div>
      {loading || !cards || !asOfDate ? (
        <p className="text-flat text-sm">{LOADING}</p>
      ) : (
        <ul className="flex flex-col gap-2">
          {cards.map((card) => (
            <li key={cardKey(card)}>
              <CardItem card={card} asOfDate={asOfDate} details={details} />
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}

function cardKey(card: ChangeCard): string {
  switch (card.kind) {
    case 'EVENT':
    case 'BEST':
      return `${card.kind}-${card.ticker}`
    case 'MATURITY':
      return `MATURITY-${card.id}`
    case 'EMPTY':
      return 'EMPTY'
  }
}

function CardItem({
  card,
  asOfDate,
  details,
}: {
  card: ChangeCard
  asOfDate: string
  details: Map<string, StockEventDetailResponse>
}) {
  switch (card.kind) {
    case 'EVENT': {
      const status = details.get(card.ticker)?.analysis.evidenceStatus ?? null
      return (
        <Link
          to={paths.analysis(card.ticker, asOfDate)}
          className={cn(CARD, 'hover:bg-neutral-50')}
        >
          <span className="flex flex-wrap items-baseline gap-x-2">
            <span className="font-medium break-all">{card.stockName}</span>
            <span className={cn('tabular-nums', toneClass(card.direction))}>
              {DIRECTION_WORD[card.direction]} {formatRate(card.changeRate)}
            </span>
          </span>
          <span className="text-flat text-xs">
            {card.changeAmount === null ? (
              BACKFILLED_NO_AMOUNT
            ) : (
              <>
                {MY_AMOUNT}{' '}
                <span
                  className={cn(
                    'tabular-nums',
                    toneClass(
                      card.changeAmount > 0
                        ? 'UP'
                        : card.changeAmount < 0
                          ? 'DOWN'
                          : 'FLAT',
                    ),
                  )}
                >
                  {formatSignedKRW(card.changeAmount)}
                </span>
              </>
            )}
            {' · '}
            {status ? EVIDENCE_STATUS_COPY[status].label : EVIDENCE_PENDING}
          </span>
        </Link>
      )
    }
    case 'BEST':
      return (
        <Link
          to={paths.records(asOfDate)}
          className={cn(CARD, 'hover:bg-neutral-50')}
        >
          <span className="text-flat text-xs">
            {BEST_NOTE} · {BEST_LABEL[card.sign]}
          </span>
          <span className="flex flex-wrap items-baseline gap-x-2">
            <span className="font-medium break-all">{card.stockName}</span>
            <span className={cn('tabular-nums', toneClass(card.sign))}>
              {MY_AMOUNT} {formatSignedKRW(card.amount)}
            </span>
          </span>
        </Link>
      )
    case 'MATURITY':
      return (
        <Link to={paths.connect()} className={cn(CARD, 'hover:bg-neutral-50')}>
          <span className="text-flat text-xs">{MATURITY_NOTE}</span>
          <span className="flex flex-wrap items-baseline gap-x-2">
            <span className="font-medium break-all">{card.name}</span>
            <span className="tabular-nums">{maturityLabel(card.daysLeft)}</span>
            <span className="text-flat text-xs tabular-nums">
              {formatShortDate(card.maturityDate, asOfDate)}
            </span>
          </span>
        </Link>
      )
    case 'EMPTY':
      return (
        <div className={CARD}>
          <span>{EMPTY}</span>
          <span className="text-flat text-xs">{EMPTY_NOTE}</span>
        </div>
      )
  }
}
