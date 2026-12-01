import axios from 'axios'
import { apiClient } from '@/shared/api/client'
import type { ApiResponse } from '@/shared/api/types'

/*
 * 계좌 연동 API (S-10) — 백엔드 connect/dto의 필드를 그대로 옮긴다(이름 · nullable 동일). 시각은 'yyyy-MM-ddTHH:mm:ss' 문자열.
 * 기관 비밀번호 · 계좌번호 · 인증서는 연결 요청 본문(multipart)으로만 보내고, 응답 · URL · 캐시에 두지 않는다(AGENTS 9장).
 */

/** 05 connected_accounts.status — 목록은 해지(DISCONNECTED)를 빼고 준다 */
export type ConnectionStatus = 'ACTIVE' | 'AUTH_FAILED' | 'EXPIRED'

/** 업무 구분 — 이번 범위는 증권(ST)만 연결한다(FR-CN-04) */
export const SECURITIES_BUSINESS_TYPE = 'ST'

/** CodefConnectionResponse — 연동 계정 1개. 기관 인증 정보(connectedId 등)는 담지 않는다 */
export interface Connection {
  id: number
  organizationCode: string
  institutionName: string
  businessType: string
  status: ConnectionStatus
  /** 마지막 수집 시각. 연결 직후 첫 수집(백그라운드)이 끝나기 전이면 null */
  lastSyncedAt: string | null
  createdAt: string
}

/** InstitutionResponse — organizationCode는 연결 요청의 organization에 그대로 넣는 값 */
export interface Institution {
  organizationCode: string
  name: string
}

/** 수동 새로고침 계정별 결과. LOCKED = 다른 동기화가 진행 중이라 건너뜀 */
export type RefreshAccountStatus = 'SUCCESS' | 'FAILED' | 'LOCKED'

export interface RefreshAccountResult {
  connectionId: number
  institutionName: string
  status: RefreshAccountStatus
  collectedCount: number
  /** 실패 사유(서버가 유형별 사용자 문구로 바꾼 값). 성공이면 null */
  message: string | null
}

/** StockRefreshResponse — 200(모두 성공)과 502(일부 실패 — 본문 data)에 같은 모양으로 온다 */
export interface StockRefreshResult {
  accounts: RefreshAccountResult[]
  syncedAt: string
  /** 다음 새로고침 가능 시각(5분 쿨다운) */
  nextAvailableAt: string
}

export async function fetchConnections(): Promise<Connection[]> {
  const { data } =
    await apiClient.get<ApiResponse<Connection[]>>('/codef/connections')
  return data.data
}

export async function fetchInstitutions(): Promise<Institution[]> {
  const { data } = await apiClient.get<ApiResponse<Institution[]>>(
    '/codef/institutions',
    { params: { businessType: SECURITIES_BUSINESS_TYPE } },
  )
  return data.data
}

/**
 * 연결 요청 — 폼이 만든 FormData를 그대로 보낸다(Content-Type · boundary는 axios가 만든다).
 * react-query mutation을 거치지 않는다: mutation은 넘긴 값(비밀번호 · 인증서)을 상태 · 캐시에 보관하기 때문이다(작업 10 D5)
 */
export async function postConnection(form: FormData): Promise<Connection> {
  const { data } = await apiClient.post<ApiResponse<Connection>>(
    '/codef/connect',
    form,
  )
  return data.data
}

export async function deleteConnection(id: number): Promise<void> {
  await apiClient.delete(`/codef/connect/${id}`)
}

/**
 * 수동 새로고침 결과 — 성공(200) · 일부 실패(502)는 계정별 결과로 돌려준다.
 * 쿨다운(429) · 진행 중(409) · 연동 없음(404)은 그대로 던진다(화면이 refreshError로 문구를 고른다)
 */
export type RefreshOutcome = { partial: boolean; result: StockRefreshResult }

export async function postStockRefresh(): Promise<RefreshOutcome> {
  try {
    const { data } =
      await apiClient.post<ApiResponse<StockRefreshResult>>('/codef/sync/stock')
    return { partial: false, result: data.data }
  } catch (error) {
    const body = axios.isAxiosError(error)
      ? (error.response?.data as ApiResponse<StockRefreshResult> | undefined)
      : undefined
    if (
      axios.isAxiosError(error) &&
      error.response?.status === 502 &&
      body?.data?.accounts
    ) {
      return { partial: true, result: body.data }
    }
    throw error
  }
}

/** 수동 새로고침 실패 종류 — 쿨다운은 남은 초를 함께 준다(본문 data.retryAfterSeconds) */
export type RefreshError =
  | { kind: 'COOLDOWN'; retryAfterSeconds: number }
  | { kind: 'IN_PROGRESS' }
  | { kind: 'OTHER' }

export function refreshError(error: unknown): RefreshError {
  if (!axios.isAxiosError(error)) return { kind: 'OTHER' }
  const status = error.response?.status
  if (status === 429) {
    const body = error.response?.data as
      ApiResponse<{ retryAfterSeconds?: number } | null> | undefined
    const seconds = Number(
      body?.data?.retryAfterSeconds ?? error.response?.headers['retry-after'],
    )
    return {
      kind: 'COOLDOWN',
      retryAfterSeconds: Number.isFinite(seconds) && seconds > 0 ? seconds : 1,
    }
  }
  if (status === 409) return { kind: 'IN_PROGRESS' }
  return { kind: 'OTHER' }
}
