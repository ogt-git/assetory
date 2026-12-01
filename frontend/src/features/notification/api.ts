import { apiClient } from '@/shared/api/client'
import type { ApiResponse } from '@/shared/api/types'

/*
 * 알림 API (작업 14, S-08 · S-01) — 백엔드 notification/dto 필드 그대로. 문구는 서버가 만들 때 저장한 값이다(여기서 다시 만들지 않는다).
 * 시각은 'yyyy-MM-ddTHH:mm:ss(.SSS)' 문자열(Asia/Seoul), 날짜는 'yyyy-MM-dd', 금액 · 변동률은 number
 */

export type NotificationActionType =
  | 'VIEW_ANALYSIS'
  | 'VIEW_RECORD'
  | 'VIEW_DASHBOARD'
  | 'VIEW_MONTHLY_REPORT'
  | 'VIEW_GOAL'
  | 'COMPARE_PRODUCT'
  | 'ADJUST_THRESHOLD'

/** NotificationResponse */
export interface NotificationItem {
  id: number
  title: string
  body: string
  actionType: NotificationActionType
  /** 앱 안 이동 경로 — '/analysis/{ticker}/{date}' · '/records?date={date}' */
  actionUrl: string
  /** 묶음 알림(그 외 N종목) */
  bundle: boolean
  read: boolean
  createdAt: string
}

/** MissedEventResponse — 안 읽은 개별 알림의 이벤트(최근 기록 날짜 2개 안) */
export interface MissedEvent {
  notificationId: number
  ticker: string
  stockName: string
  eventDate: string
  direction: 'UP' | 'DOWN'
  changeRate: number
  changeAmount: number | null
}

export async function fetchNotifications(): Promise<NotificationItem[]> {
  const { data } =
    await apiClient.get<ApiResponse<NotificationItem[]>>('/notifications')
  return data.data
}

export async function fetchUnreadCount(): Promise<number> {
  const { data } = await apiClient.get<ApiResponse<{ count: number }>>(
    '/notifications/unread-count',
  )
  return data.data.count
}

export async function markNotificationRead(
  id: number,
): Promise<NotificationItem> {
  const { data } = await apiClient.patch<ApiResponse<NotificationItem>>(
    `/notifications/${id}/read`,
  )
  return data.data
}

export async function markAllNotificationsRead(): Promise<number> {
  const { data } = await apiClient.patch<ApiResponse<{ updated: number }>>(
    '/notifications/read-all',
  )
  return data.data.updated
}

export async function fetchMissedEvents(): Promise<MissedEvent[]> {
  const { data } = await apiClient.get<ApiResponse<MissedEvent[]>>(
    '/notifications/missed-events',
  )
  return data.data
}
