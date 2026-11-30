import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query'
import {
  fetchMissedEvents,
  fetchNotifications,
  fetchUnreadCount,
  markAllNotificationsRead,
  markNotificationRead,
} from '@/features/notification/api'

/*
 * 알림 조회 · 읽음 (작업 14). 새 폴링은 두지 않는다 — react-query 기본값(staleTime 0)이라
 * 창 포커스 · 화면 이동(마운트) 때 다시 받는다. 읽음 처리가 성공하면 알림 쿼리(목록 · 개수 · 놓친 이벤트)를 모두 다시 받는다
 */

export const notificationQueryKeys = {
  all: ['notifications'] as const,
  list: ['notifications', 'list'] as const,
  unreadCount: ['notifications', 'unread-count'] as const,
  missed: ['notifications', 'missed-events'] as const,
}

export function useNotifications() {
  return useQuery({
    queryKey: notificationQueryKeys.list,
    queryFn: fetchNotifications,
  })
}

export function useUnreadCount() {
  return useQuery({
    queryKey: notificationQueryKeys.unreadCount,
    queryFn: fetchUnreadCount,
  })
}

export function useMissedEvents() {
  return useQuery({
    queryKey: notificationQueryKeys.missed,
    queryFn: fetchMissedEvents,
  })
}

function useInvalidateAll() {
  const queryClient = useQueryClient()
  return () =>
    queryClient.invalidateQueries({ queryKey: notificationQueryKeys.all })
}

export function useMarkRead() {
  const invalidate = useInvalidateAll()
  return useMutation({
    mutationFn: (id: number) => markNotificationRead(id),
    onSuccess: () => invalidate(),
  })
}

export function useMarkAllRead() {
  const invalidate = useInvalidateAll()
  return useMutation({
    mutationFn: markAllNotificationsRead,
    onSuccess: () => invalidate(),
  })
}
