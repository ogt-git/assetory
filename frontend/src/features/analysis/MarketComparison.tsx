import { useState } from 'react'
import type { IndexCode, StockEventDetailMarket } from '@/features/analysis/api'
import {
  MARKET_TITLE,
  MY_STOCK_LABEL,
  NO_INDEX,
  marketComparisonSentence,
} from '@/features/analysis/copy'
import { INDEX_CODES, indexChangeRate } from '@/features/analysis/status'
import { cn } from '@/shared/lib/cn'
import { formatRate } from '@/shared/lib/format'

function toneClass(value: number | null) {
  if (value == null || value === 0) return 'text-flat'
  return value > 0 ? 'text-rise' : 'text-fall'
}

/**
 * ⑤ 시장 비교 (S-04, FE-5) — 토글은 고른 지수의 같은 날 변동률 표시만 바꾼다.
 * "○○보다 N%p" 문장은 비교 대상 지수(indexCode) 기준 저장값(excessRate)으로 고정한다 — 다른 지수 기준으로 다시 계산하지 않는다(D7)
 */
export default function MarketComparison({
  market,
  changeRate,
}: {
  market: StockEventDetailMarket
  changeRate: number
}) {
  const [code, setCode] = useState<IndexCode>(market.indexCode ?? 'KOSPI')
  const rate = indexChangeRate(market, code)

  return (
    <section aria-labelledby="market-title" className="flex flex-col gap-2">
      <div className="flex items-center justify-between gap-2">
        <h2 id="market-title" className="text-sm font-medium">
          {MARKET_TITLE}
        </h2>
        <div
          role="group"
          aria-label="비교 지수"
          className="flex rounded border text-xs"
        >
          {INDEX_CODES.map((c) => (
            <button
              key={c}
              type="button"
              aria-pressed={c === code}
              className={cn(
                'px-2 py-1',
                c === code ? 'bg-neutral-800 text-white' : 'bg-white',
              )}
              onClick={() => setCode(c)}
            >
              {c}
            </button>
          ))}
        </div>
      </div>
      <p className="text-sm">
        {MY_STOCK_LABEL}{' '}
        <span className={cn('tabular-nums', toneClass(changeRate))}>
          {formatRate(changeRate)}
        </span>
        <span className="text-flat"> | </span>
        {code}{' '}
        {rate == null ? (
          <span className="text-flat">{NO_INDEX}</span>
        ) : (
          <span className={cn('tabular-nums', toneClass(rate))}>
            {formatRate(rate)}
          </span>
        )}
      </p>
      <p className="text-sm">
        → {marketComparisonSentence(market.indexCode, market.excessRate)}
      </p>
    </section>
  )
}
