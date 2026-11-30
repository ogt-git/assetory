import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query'
import {
  createManualAsset,
  deleteManualAsset,
  fetchManualAssets,
  updateManualAsset,
  type ManualAssetRequest,
} from '@/features/manualAsset/api'

/*
 * 수기 자산 조회 · 등록 · 수정 · 삭제 (FR-AS-07). 민감한 값이 없어 mutation을 쓴다.
 * 성공 뒤에는 수기 자산 목록만 다시 받는다 — 대시보드 · 자산 기록(snapshots/*)은 일별 기록이라 다음 기록 전까지 바뀌지 않는다(5-C, 05 기준 시각 T).
 * 현재값 화면(GET /api/assets)이 생기면 그 쿼리도 갱신 대상에 추가한다(지금은 쓰는 화면이 없다)
 */

export const manualAssetQueryKeys = {
  list: ['assets', 'manual'] as const,
}

export function useManualAssets() {
  return useQuery({
    queryKey: manualAssetQueryKeys.list,
    queryFn: fetchManualAssets,
  })
}

function useInvalidateList() {
  const queryClient = useQueryClient()
  return () =>
    queryClient.invalidateQueries({ queryKey: manualAssetQueryKeys.list })
}

export function useCreateManualAsset() {
  const invalidate = useInvalidateList()
  return useMutation({
    mutationFn: (request: ManualAssetRequest) => createManualAsset(request),
    onSuccess: () => invalidate(),
  })
}

export function useUpdateManualAsset() {
  const invalidate = useInvalidateList()
  return useMutation({
    mutationFn: ({
      id,
      request,
    }: {
      id: number
      request: ManualAssetRequest
    }) => updateManualAsset(id, request),
    onSuccess: () => invalidate(),
  })
}

export function useDeleteManualAsset() {
  const invalidate = useInvalidateList()
  return useMutation({
    mutationFn: (id: number) => deleteManualAsset(id),
    onSuccess: () => invalidate(),
  })
}
