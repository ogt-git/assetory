import type {
  EvidenceStatus,
  IndexCode,
  StockEventDetailDisclosure,
  StockEventDetailEvidenceCounts,
  StockEventDetailMarket,
  StockEventDetailResponse,
} from '@/features/analysis/api'

/*
 * S-04 화면 상태 판정 (03 §5 "요약이 없는 경우", 작업 9 D1 · D5 · D6) — 응답 필드만 보고 정한다. API는 사유를 주지 않는다.
 * 문구는 copy.ts, 여기는 순수 판정만.
 *
 * SUMMARY_SKIPPED 판정 출처(백엔드) — **백엔드 규칙이 바뀌면 이 파일도 같이 고친다**
 *   - CauseSummaryPromptBuilder: 공시가 모두 요약 입력에서 빠지면(장 마감 후 공개 afterClose = TRUE · 접수일과 시각이 둘 다 없음) 입력 없음
 *   - EvidenceCollectService Q-3(공시 0건 — 뉴스만) · Q-4(소급 전용 분석)
 *   - CauseSummaryService: 사용자 호출 상한 · 전역 예산 초과, 차감 후보 0명 / 재시도 실행: 요약 대기 만료
 * 앞의 둘(묶음 B — 요약 대상 아님)만 응답으로 알 수 있다. 나머지와 FAILED는 묶음 A(요약을 준비하지 못함)로 같은 문구를 쓴다.
 * 모든 switch는 never 검사로 ENUM 값을 빠짐없이 다룬다 — 백엔드 ENUM이 늘면 typecheck가 실패한다.
 */

/** 묶음 B 사유 — 응답에서 알 수 있는 것만 */
export type NotSummarizedReason =
  'BACKFILLED' | 'NO_DISCLOSURE' | 'AFTER_CLOSE_ONLY'

/** 근거 상태 + 요약 블록에 보여줄 것 */
export type SummaryView =
  | { kind: 'SUMMARY'; text: string }
  | { kind: 'PREPARING' }
  | { kind: 'NO_EVIDENCE' }
  | { kind: 'NOT_SUMMARIZED'; reason: NotSummarizedReason }
  | { kind: 'UNAVAILABLE' }

function assertNever(value: never): never {
  throw new Error(`처리하지 않은 값: ${String(value)}`)
}

/**
 * 요약 입력에서 빠지는 공시인가 — CauseSummaryPromptBuilder와 글자 그대로 같은 조건.
 * 같은 날 접수(시각 미제공)는 afterClose = null이라 요약 입력에 들어간다(빠지지 않음)
 */
function excludedFromSummaryInput(d: StockEventDetailDisclosure): boolean {
  return (
    d.afterClose === true ||
    (d.publishedDate === null && d.publishedAt === null)
  )
}

/** 묶음 B 사유. 해당하지 않으면 null(→ 묶음 A) */
function notSummarizedReason(
  detail: StockEventDetailResponse,
): NotSummarizedReason | null {
  if (detail.event.backfilled) return 'BACKFILLED'
  if (detail.disclosures.length === 0) return 'NO_DISCLOSURE'
  if (detail.disclosures.every(excludedFromSummaryInput)) {
    return 'AFTER_CLOSE_ONLY'
  }
  return null
}

/** 판정 순서: ANALYZED → 수집 중 → NO_EVIDENCE → SUMMARY_SKIPPED(B 먼저, 아니면 A) → FAILED(A). 404는 화면이 먼저 거른다 */
export function summaryView(detail: StockEventDetailResponse): SummaryView {
  const status = detail.analysis.analysisStatus
  switch (status) {
    case 'ANALYZED':
      // ANALYZED인데 요약이 비어 있으면 지어내지 않고 묶음 A로 둔다
      return detail.analysis.aiSummary
        ? { kind: 'SUMMARY', text: detail.analysis.aiSummary }
        : { kind: 'UNAVAILABLE' }
    case 'PENDING':
    case 'COLLECTING':
      return { kind: 'PREPARING' }
    case 'NO_EVIDENCE':
      return { kind: 'NO_EVIDENCE' }
    case 'SUMMARY_SKIPPED': {
      const reason = notSummarizedReason(detail)
      return reason
        ? { kind: 'NOT_SUMMARIZED', reason }
        : { kind: 'UNAVAILABLE' }
    }
    case 'FAILED':
      return { kind: 'UNAVAILABLE' }
    default:
      return assertNever(status)
  }
}

/** 근거 상태 — 판정 전(null)이면 표시하지 않는다 */
export function evidenceStatusKey(
  status: EvidenceStatus | null,
): EvidenceStatus | null {
  if (status === null) return null
  switch (status) {
    case 'RELATED_FOUND':
    case 'MARKET_MOVE':
    case 'NOT_FOUND':
      return status
    default:
      return assertNever(status)
  }
}

/** 같은 날 보도 보관 기간(20일)이 지났는가 — 백엔드 EvidenceCounts 설명 · 03 S-04 표 · 통합 테스트 newsExpired(D8)와 같은 조건 */
export function isNewsExpired(counts: StockEventDetailEvidenceCounts): boolean {
  return counts.news === 0 && counts.recorded > counts.disclosure
}

export const INDEX_CODES: readonly IndexCode[] = ['KOSPI', 'KOSDAQ']

/** 토글로 고른 지수의 같은 날 변동률(저장값) */
export function indexChangeRate(
  market: StockEventDetailMarket,
  code: IndexCode,
): number | null {
  switch (code) {
    case 'KOSPI':
      return market.kospiChangeRate
    case 'KOSDAQ':
      return market.kosdaqChangeRate
    default:
      return assertNever(code)
  }
}
