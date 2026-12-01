import { Link, useNavigate } from 'react-router-dom'
import { paths } from '@/app/paths'
import type { NotificationItem } from '@/features/notification/api'
import {
  ACTION_ERROR,
  BUNDLE_LABEL,
  EMPTY,
  EMPTY_NOTE,
  LOAD_ERROR,
  LOADING,
  PAGE_TITLE,
  PERIOD_NOTE,
  READ_ALL,
  SETTINGS_LINK,
  UNREAD_LABEL,
} from '@/features/notification/copy'
import {
  useMarkAllRead,
  useMarkRead,
  useNotifications,
} from '@/features/notification/queries'
import { cn } from '@/shared/lib/cn'
import { formatShortDate } from '@/shared/lib/format'

/** 오늘 'yyyy-MM-dd'(브라우저 현지 날짜) — 다른 해의 알림에만 연도를 붙이는 기준 */
function todayIso(): string {
  const now = new Date()
  const m = String(now.getMonth() + 1).padStart(2, '0')
  const d = String(now.getDate()).padStart(2, '0')
  return `${now.getFullYear()}-${m}-${d}`
}

/** 'yyyy-MM-ddTHH:mm:ss' → "12/1 (월) 16:05" */
function formatCreatedAt(createdAt: string): string {
  return `${formatShortDate(createdAt.slice(0, 10), todayIso())} ${createdAt.slice(11, 16)}`
}

/**
 * S-08 알림 센터 (03, 작업 14 D9) — 최근 30일 최신순. 항목을 누르면 읽음 처리 후 action_url로 이동한다(실패해도 이동).
 * 지금은 웹 안 알림만이라 채널 표시는 없다. 알림 설정(S-09) 입구는 그대로 둔다
 */
export default function NotificationsPage() {
  const navigate = useNavigate()
  const list = useNotifications()
  const markRead = useMarkRead()
  const markAll = useMarkAllRead()
  const hasUnread = list.data?.some((n) => !n.read) ?? false

  const open = async (item: NotificationItem) => {
    if (!item.read) {
      try {
        await markRead.mutateAsync(item.id)
      } catch {
        // 읽음 처리는 이동을 막지 않는다 — 다음 진입 때 다시 안 읽음으로 보인다
      }
    }
    navigate(item.actionUrl)
  }

  return (
    <div className="mx-auto flex max-w-xl flex-col gap-4 p-4">
      <div className="flex items-baseline justify-between gap-2">
        <h1 className="text-xl font-bold">{PAGE_TITLE}</h1>
        <div className="flex items-baseline gap-3">
          {hasUnread && (
            <button
              type="button"
              className="text-sm underline underline-offset-2 disabled:opacity-50"
              disabled={markAll.isPending}
              onClick={() => markAll.mutate()}
            >
              {READ_ALL}
            </button>
          )}
          <Link
            to={paths.notificationSettings()}
            className="text-sm underline underline-offset-2"
          >
            {SETTINGS_LINK}
          </Link>
        </div>
      </div>
      <p className="text-flat text-xs">{PERIOD_NOTE}</p>
      {markAll.isError && (
        <p role="alert" className="text-fall text-sm">
          {ACTION_ERROR}
        </p>
      )}

      {list.isPending ? (
        <p className="text-flat text-sm">{LOADING}</p>
      ) : list.isError ? (
        <p role="alert" className="text-fall text-sm">
          {LOAD_ERROR}
        </p>
      ) : list.data.length === 0 ? (
        <div className="flex flex-col gap-1 rounded border p-4 text-sm">
          <span>{EMPTY}</span>
          <span className="text-flat text-xs">{EMPTY_NOTE}</span>
        </div>
      ) : (
        <ul className="flex flex-col gap-2">
          {list.data.map((item) => (
            <li key={item.id}>
              <button
                type="button"
                onClick={() => void open(item)}
                className={cn(
                  'flex w-full flex-col gap-1 rounded border p-3 text-left text-sm hover:bg-neutral-50',
                  !item.read && 'border-l-4 bg-neutral-50',
                )}
              >
                <span className="flex items-baseline justify-between gap-2">
                  <span
                    className={cn('break-all', !item.read && 'font-medium')}
                  >
                    {item.title}
                  </span>
                  <span className="flex shrink-0 items-baseline gap-1 text-xs">
                    {item.bundle && (
                      <span className="text-flat">{BUNDLE_LABEL}</span>
                    )}
                    {!item.read && (
                      <span className="font-medium">{UNREAD_LABEL}</span>
                    )}
                  </span>
                </span>
                <span className="text-flat text-xs">{item.body}</span>
                <span className="text-flat text-xs tabular-nums">
                  {formatCreatedAt(item.createdAt)}
                </span>
              </button>
            </li>
          ))}
        </ul>
      )}
    </div>
  )
}
