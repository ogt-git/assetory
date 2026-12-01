import { apiClient } from '@/shared/api/client'
import type { ApiResponse } from '@/shared/api/types'

/*
 * 원인 분석 상세 API 응답 타입 — 백엔드 analysis/dto/StockEventDetailResponse의 필드를 그대로 옮긴다(이름 · nullable 동일).
 * 날짜는 'yyyy-MM-dd', 시각은 'yyyy-MM-ddTHH:mm:ss' 문자열, 금액 · 비율은 number(BigDecimal 직렬화 값).
 * 프론트는 이 숫자를 다시 계산하지 않는다(AGENTS 5-D). 사용자 문구는 응답에 없고 copy.ts 템플릿으로 만든다.
 */

/** 05 stock_event_analyses.analysis_status — 백엔드 AnalysisStatus ENUM 그대로 */
export type AnalysisStatus =
  | 'PENDING'
  | 'COLLECTING'
  | 'ANALYZED'
  | 'NO_EVIDENCE'
  | 'SUMMARY_SKIPPED'
  | 'FAILED'

/** 05 stock_event_analyses.evidence_status — 백엔드 EvidenceStatus ENUM 그대로. 판정 전이면 null */
export type EvidenceStatus = 'RELATED_FOUND' | 'MARKET_MOVE' | 'NOT_FOUND'

/** 시장 비교 지수 — 한투 시장 구분 */
export type IndexCode = 'KOSPI' | 'KOSDAQ'

export type Direction = 'UP' | 'DOWN'

/** StockEventDetailEvent — 소급 이벤트(backfilled)는 금액 3개가 null */
export interface StockEventDetailEvent {
  ticker: string
  stockName: string
  eventDate: string
  direction: Direction
  /** 종목 변동률(%) — 16:00 배치의 잠정값 */
  changeRate: number
  /** 내 평가금액 변동(원). 소급이면 null */
  changeAmount: number | null
  /** 내 총자산 대비 비중(%). 소급이면 null */
  positionRatio: number | null
  /** 원금 대비 손익(%). 소급이면 null */
  profitLossRate: number | null
  /** 연동 전 이벤트(소급) 여부 */
  backfilled: boolean
}

/** StockEventDetailAnalysis — 요약은 ANALYZED일 때만 */
export interface StockEventDetailAnalysis {
  analysisStatus: AnalysisStatus
  evidenceStatus: EvidenceStatus | null
  aiSummary: string | null
}

/** StockEventDetailMarket — 저장값만. 다른 지수 기준의 초과 변동은 계산하지 않는다 */
export interface StockEventDetailMarket {
  /** 비교 대상 지수. 시장 구분을 모르면 null */
  indexCode: IndexCode | null
  /** 대상 지수의 같은 날 변동률(%) */
  indexChangeRate: number | null
  /** 시장 대비 초과 변동(%p) — indexCode 기준 저장값 */
  excessRate: number | null
  /** 토글용 */
  kospiChangeRate: number | null
  kosdaqChangeRate: number | null
}

/**
 * StockEventDetailEvidenceCounts — recorded는 수집 때 기록한 건수(공시 + 뉴스), disclosure · news는 지금 남아 있는 행 수.
 * news가 0이고 recorded > disclosure이면 뉴스 보관 기간이 지난 것
 */
export interface StockEventDetailEvidenceCounts {
  recorded: number
  disclosure: number
  news: number
}

/** StockEventDetailDisclosure — DART는 공개 시각을 주지 않아 publishedAt이 null */
export interface StockEventDetailDisclosure {
  title: string
  sourceName: string
  /** 접수일(접수번호 앞 8자리). 알 수 없으면 null */
  publishedDate: string | null
  /** 공개 시각. DART는 null(시각 미제공) */
  publishedAt: string | null
  url: string
  /** 이벤트 날 장 마감 이후 공개 여부. 같은 날 · 시각 없음이면 null(판정 불가) */
  afterClose: boolean | null
}

/** StockEventDetailNews — 제목 · 요약은 서버가 강조 태그 제거 · HTML 엔티티 변환한 텍스트. 텍스트로만 렌더링한다 */
export interface StockEventDetailNews {
  title: string
  snippet: string | null
  /** 원문 링크의 host */
  sourceName: string
  publishedDate: string | null
  publishedAt: string | null
  url: string
  afterClose: boolean | null
}

/** StockEventDetailPastEvent — 같은 종목의 지난 이벤트 1줄 */
export interface StockEventDetailPastEvent {
  eventDate: string
  direction: Direction
  changeRate: number
}

/** GET /api/stock-events/{ticker}/{date} — StockEventDetailResponse */
export interface StockEventDetailResponse {
  event: StockEventDetailEvent
  analysis: StockEventDetailAnalysis
  market: StockEventDetailMarket
  evidenceCounts: StockEventDetailEvidenceCounts
  /** 공개 날짜 · 시각 오름차순, 시각 없는 자료는 그날 맨 뒤, 날짜를 모르면 맨 뒤 */
  disclosures: StockEventDetailDisclosure[]
  /** 정렬은 공시와 같다. 보관 기간이 지나 삭제되면 빈 목록 */
  news: StockEventDetailNews[]
  /** 이 이벤트보다 앞선 날짜, 최신순 */
  pastEvents: StockEventDetailPastEvent[]
}

/** 남의 이벤트 · 없는 날짜는 같은 404 — 백엔드 ErrorCode */
export const STOCK_EVENT_NOT_FOUND = 'STOCK_EVENT_NOT_FOUND'

export async function fetchStockEventDetail(
  ticker: string,
  date: string,
): Promise<StockEventDetailResponse> {
  const { data } = await apiClient.get<ApiResponse<StockEventDetailResponse>>(
    `/stock-events/${encodeURIComponent(ticker)}/${encodeURIComponent(date)}`,
  )
  return data.data
}
