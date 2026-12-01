import { apiClient } from '@/shared/api/client'
import type { ApiResponse } from '@/shared/api/types'

/*
 * 수기 자산 API (FR-AS-07) — 백엔드 asset/dto ManualAssetRequest · ManualAssetResponse 필드 그대로.
 * 금액 · 금리는 number(BigDecimal 직렬화 값), 날짜는 'yyyy-MM-dd', 시각은 'yyyy-MM-ddTHH:mm:ss' 문자열.
 * 단위(05 deposit_details): interestRate = 연 금리(%) · saveTerm = 개월 · principal · balance = 원
 */

/** 수기로 등록할 수 있는 유형 — 은행 입출금 계좌는 CASH로 등록한다(FR-AS-07) */
export type ManualAssetType = 'DEPOSIT' | 'SAVINGS' | 'CASH'

/** 자산군 — 예금 · 적금 → DEPOSIT, 현금 → CASH */
export type ManualAssetClass = 'DEPOSIT' | 'CASH'

/** DepositDetailRequest · DepositDetailResponse — 예금 · 적금만 */
export interface DepositDetail {
  /** 연 금리(%) — 0 이상 100 미만, 소수 셋째 자리까지 */
  interestRate: number
  startDate: string
  /** 시작일보다 뒤 */
  maturityDate: string
  /** 원금(원) — 0보다 큼 */
  principal: number
  /** 기간(개월) — 1 이상 */
  saveTerm: number
  autoRenew: boolean
}

/** ManualAssetResponse — depositDetail은 예금 · 적금만(현금은 null) */
export interface ManualAsset {
  id: number
  assetType: ManualAssetType
  assetClass: ManualAssetClass
  name: string
  /** 사용자가 입력한 현재 금액(원) */
  balance: number
  depositDetail: DepositDetail | null
  updatedAt: string
}

/** ManualAssetRequest — 현금이면 depositDetail을 보내지 않는다(서버가 거절) */
export interface ManualAssetRequest {
  assetType: ManualAssetType
  name: string
  balance: number
  depositDetail?: DepositDetail
}

export async function fetchManualAssets(): Promise<ManualAsset[]> {
  const { data } =
    await apiClient.get<ApiResponse<ManualAsset[]>>('/assets/manual')
  return data.data
}

export async function createManualAsset(
  request: ManualAssetRequest,
): Promise<ManualAsset> {
  const { data } = await apiClient.post<ApiResponse<ManualAsset>>(
    '/assets/manual',
    request,
  )
  return data.data
}

export async function updateManualAsset(
  id: number,
  request: ManualAssetRequest,
): Promise<ManualAsset> {
  const { data } = await apiClient.put<ApiResponse<ManualAsset>>(
    `/assets/manual/${id}`,
    request,
  )
  return data.data
}

/** 삭제 = 비활성(soft delete) — 지난 자산 기록은 남는다 */
export async function deleteManualAsset(id: number): Promise<void> {
  await apiClient.delete(`/assets/manual/${id}`)
}
