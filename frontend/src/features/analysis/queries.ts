import axios from 'axios'
import { queryOptions, useQuery } from '@tanstack/react-query'
import { fetchStockEventDetail } from '@/features/analysis/api'

/*
 * S-04 원인 분석 상세 조회 — 저장값만 응답한다(조회 중 외부 호출 없음). 수집 · 요약은 배치 · 재시도 실행이 바꾸므로
 * 화면 전환마다 다시 받지 않게 5분 동안 신선하게 둔다(자산 기록 조회와 같은 기준).
 */
const STALE_TIME = 5 * 60 * 1000
const MAX_RETRIES = 3

export const analysisQueryKeys = {
  detail: (ticker: string, date: string) =>
    ['stock-events', ticker, date] as const,
}

/** 404 — 없는 이벤트 · 남의 이벤트(같은 응답이라 둘을 구분하지 않는다) */
export function isNotFound(error: unknown): boolean {
  return axios.isAxiosError(error) && error.response?.status === 404
}

// 4xx(404 없는 이벤트 · 400 주소 형식 오류)는 다시 받아도 같으므로 재시도하지 않는다. 그 외(네트워크 · 5xx)는 react-query 기본(3회)과 같다
function isClientError(error: unknown): boolean {
  const status = axios.isAxiosError(error) ? error.response?.status : undefined
  return status != null && status >= 400 && status < 500
}

/** 상세 조회 쿼리 설정 — S-04 화면과 대시보드 변화 카드가 같은 키 · 설정을 써서 캐시를 공유한다 */
export function stockEventDetailOptions(ticker: string, date: string) {
  return queryOptions({
    queryKey: analysisQueryKeys.detail(ticker, date),
    queryFn: () => fetchStockEventDetail(ticker, date),
    staleTime: STALE_TIME,
    retry: (failureCount, error) =>
      !isClientError(error) && failureCount < MAX_RETRIES,
  })
}

export function useStockEventDetail(ticker: string, date: string) {
  return useQuery(stockEventDetailOptions(ticker, date))
}
