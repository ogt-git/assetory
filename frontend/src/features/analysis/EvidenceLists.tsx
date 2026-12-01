import type {
  StockEventDetailDisclosure,
  StockEventDetailEvidenceCounts,
  StockEventDetailNews,
} from '@/features/analysis/api'
import {
  AFTER_CLOSE_LABEL,
  DISCLOSURE_TITLE,
  NEWS_EXPIRED,
  NEWS_NOTE,
  NEWS_TITLE,
  NO_DISCLOSURES,
  NO_NEWS,
  NO_TIME_LABEL,
  ORIGINAL_LINK,
} from '@/features/analysis/copy'
import { isNewsExpired } from '@/features/analysis/status'
import { formatShortDate } from '@/shared/lib/format'

/** 'yyyy-MM-ddTHH:mm(:ss)' → "HH:mm". 형식이 다르면 null */
function timeOf(publishedAt: string | null): string | null {
  return publishedAt?.match(/T(\d{2}:\d{2})/)?.[1] ?? null
}

/** 원문 링크는 http(s)만 연다 — 저장된 외부 URL을 그대로 href에 넣지 않는다 */
function safeUrl(url: string): string | null {
  return /^https?:\/\//i.test(url) ? url : null
}

function AfterCloseBadge() {
  return (
    <span className="text-partial shrink-0 rounded border border-current px-1 text-xs">
      {AFTER_CLOSE_LABEL}
    </span>
  )
}

function OriginalLink({ url, label }: { url: string; label: string }) {
  const href = safeUrl(url)
  if (!href) return null
  return (
    <a
      href={href}
      target="_blank"
      rel="noopener noreferrer"
      className="shrink-0 text-xs underline"
      aria-label={`${label} 원문 새 탭으로 열기`}
    >
      {ORIGINAL_LINK}
    </a>
  )
}

/**
 * ③ 근거 타임라인(공시) — 서버 정렬 그대로(날짜 · 시각 오름차순, 시각 없는 자료는 그날 맨 뒤).
 * DART는 시각을 주지 않아 "시각 미제공", 장 마감 이후 공개 자료는 "장 마감 후" 라벨로 당일 근거처럼 보이지 않게 한다(03)
 */
export function DisclosureTimeline({
  disclosures,
  eventDate,
}: {
  disclosures: StockEventDetailDisclosure[]
  eventDate: string
}) {
  return (
    <section aria-labelledby="disclosure-title" className="flex flex-col gap-2">
      <h2 id="disclosure-title" className="text-sm font-medium">
        {DISCLOSURE_TITLE}
      </h2>
      {disclosures.length === 0 ? (
        <p className="text-flat text-sm">{NO_DISCLOSURES}</p>
      ) : (
        <ul className="flex flex-col divide-y rounded border">
          {disclosures.map((d) => (
            <li key={d.url} className="flex flex-col gap-1 px-3 py-2 text-sm">
              <div className="text-flat flex flex-wrap items-center gap-x-2 text-xs">
                <span role="img" aria-label="공시">
                  📄
                </span>
                <span className="tabular-nums">
                  {formatShortDate(d.publishedDate, eventDate)}
                </span>
                <span>{timeOf(d.publishedAt) ?? NO_TIME_LABEL}</span>
                {d.afterClose === true && <AfterCloseBadge />}
              </div>
              <div className="flex items-start justify-between gap-2">
                <span className="break-all">{d.title}</span>
                <OriginalLink url={d.url} label={d.title} />
              </div>
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}

/**
 * ④ 같은 날 보도 (네이버 뉴스) — 표시 전용(요약에 쓰지 않음). 제목 · 요약은 서버가 정리한 텍스트라 텍스트로만 그린다.
 * 보관 기간(20일)이 지나 삭제된 경우는 evidenceCounts로 구분해 안내한다
 */
export function NewsList({
  news,
  counts,
  eventDate,
}: {
  news: StockEventDetailNews[]
  counts: StockEventDetailEvidenceCounts
  eventDate: string
}) {
  return (
    <section aria-labelledby="news-title" className="flex flex-col gap-2">
      <div className="flex flex-wrap items-baseline justify-between gap-x-2">
        <h2 id="news-title" className="text-sm font-medium">
          {NEWS_TITLE}
        </h2>
        <p className="text-flat text-xs">{NEWS_NOTE}</p>
      </div>
      {news.length === 0 ? (
        <p className="text-flat text-sm">
          {isNewsExpired(counts) ? NEWS_EXPIRED : NO_NEWS}
        </p>
      ) : (
        <ul className="flex flex-col divide-y rounded border">
          {news.map((n) => (
            <li key={n.url} className="flex flex-col gap-1 px-3 py-2 text-sm">
              <div className="text-flat flex flex-wrap items-center gap-x-2 text-xs">
                <span role="img" aria-label="기사">
                  📰
                </span>
                <span className="tabular-nums">
                  {formatShortDate(n.publishedDate, eventDate)}
                </span>
                {timeOf(n.publishedAt) && (
                  <span className="tabular-nums">{timeOf(n.publishedAt)}</span>
                )}
                {n.afterClose === true && <AfterCloseBadge />}
                <span className="break-all">{n.sourceName}</span>
              </div>
              <div className="flex items-start justify-between gap-2">
                <span className="break-all">{n.title}</span>
                <OriginalLink url={n.url} label={n.title} />
              </div>
              {n.snippet && (
                <p className="text-flat text-xs break-all">{n.snippet}</p>
              )}
            </li>
          ))}
        </ul>
      )}
    </section>
  )
}
