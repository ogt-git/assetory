import { useCallback, useRef } from 'react'
import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query'
import {
  deleteConnection,
  fetchConnections,
  fetchInstitutions,
  postStockRefresh,
  type Connection,
} from '@/features/connect/api'

/*
 * S-10 계좌 연동 조회 · 해지 · 새로고침.
 * 연결 · 해지 · 새로고침은 현재 자산만 바꾸고 일별 기록(snapshots)은 바꾸지 않는다(5-C) → 갱신 대상은 연동 목록뿐이다.
 * 연결 요청은 여기서 다루지 않는다(비밀번호 · 인증서를 mutation 상태에 두지 않기 위해 화면이 api.postConnection을 직접 부른다, D5).
 */

/** 연결 직후 자동 갱신 — 5초 간격, 최대 2분(24회). 탭이 백그라운드면 react-query 기본 동작대로 멈춘다 (D7) */
const AUTO_REFRESH_INTERVAL_MS = 5_000
const AUTO_REFRESH_LIMIT_MS = 2 * 60_000
/** 기관 목록은 data.sql 고정값이라 화면에 있는 동안 다시 받지 않는다 */
const INSTITUTIONS_STALE_TIME = 60 * 60_000

export const connectQueryKeys = {
  connections: ['codef', 'connections'] as const,
  institutions: ['codef', 'institutions'] as const,
}

/** 첫 수집을 기다리는 연동 — 연결 응답 때의 lastSyncedAt(기준값)에서 바뀌면 끝 */
interface SyncWatch {
  startedAt: number
  baselines: Map<number, string | null>
}

function isWaiting(list: Connection[], watch: SyncWatch | null): boolean {
  if (list.some((c) => c.lastSyncedAt === null)) return true
  if (!watch) return false
  // 재연결(AUTH_FAILED · 해지 → ACTIVE)은 이전 수집 시각이 남아 있어 null이 아니다 → 기준값에서 바뀔 때까지 기다린다.
  // 목록에 아직 없는 연동도 기다린다 — 다시 받는 중에는 이전 목록(예: 해지 뒤 빈 목록)으로 이 함수가 불려 기다림이 끊기지 않게.
  // 끝없이 기다리지 않도록 시간 상한(2분)이 따로 있다
  return [...watch.baselines].some(([id, baseline]) => {
    const current = list.find((c) => c.id === id)
    return current == null || current.lastSyncedAt === baseline
  })
}

/**
 * 연동 목록 + 첫 수집 자동 갱신.
 * 수집 기록이 없는 연동(lastSyncedAt null)이 있거나 방금 연결한 연동의 수집 시각이 아직 그대로면 5초마다 다시 받고, 2분이 지나면 멈춘다.
 * 연결에 성공하면 watchSync(응답 연동)를 불러 기다림을 새로 시작한다
 */
export function useConnections() {
  const watchRef = useRef<SyncWatch | null>(null)

  const query = useQuery({
    queryKey: connectQueryKeys.connections,
    queryFn: fetchConnections,
    refetchInterval: (q) => {
      const list = q.state.data
      if (!list || !isWaiting(list, watchRef.current)) {
        watchRef.current = null
        return false
      }
      watchRef.current ??= { startedAt: Date.now(), baselines: new Map() }
      return Date.now() - watchRef.current.startedAt < AUTO_REFRESH_LIMIT_MS
        ? AUTO_REFRESH_INTERVAL_MS
        : false
    },
  })

  const watchSync = useCallback((connection: Connection) => {
    const baselines = new Map(watchRef.current?.baselines ?? [])
    baselines.set(connection.id, connection.lastSyncedAt)
    watchRef.current = { startedAt: Date.now(), baselines }
  }, [])

  return { query, watchSync }
}

/** 기관 선택 목록 — 증권(ST)만 */
export function useInstitutions(enabled: boolean) {
  return useQuery({
    queryKey: connectQueryKeys.institutions,
    queryFn: fetchInstitutions,
    staleTime: INSTITUTIONS_STALE_TIME,
    enabled,
  })
}

export function useInvalidateConnections() {
  const queryClient = useQueryClient()
  return useCallback(
    () =>
      queryClient.invalidateQueries({ queryKey: connectQueryKeys.connections }),
    [queryClient],
  )
}

/** 해지 — 민감한 값이 없어 mutation을 쓴다 */
export function useDisconnect() {
  const invalidate = useInvalidateConnections()
  return useMutation({
    mutationFn: (id: number) => deleteConnection(id),
    onSuccess: () => invalidate(),
  })
}

/** 증권 수동 새로고침 — 일부 실패(502)도 결과로 받는다. 끝나면 수집 시각이 바뀌므로 목록을 다시 받는다 */
export function useStockRefresh() {
  const invalidate = useInvalidateConnections()
  return useMutation({
    mutationFn: postStockRefresh,
    onSettled: () => invalidate(),
  })
}
