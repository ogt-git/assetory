import { badgeText, unreadAria } from '@/features/notification/copy'
import { useUnreadCount } from '@/features/notification/queries'
import { cn } from '@/shared/lib/cn'

/**
 * 읽지 않은 알림 개수 배지 (작업 14) — 하단 탭 · 대시보드 공용. 0개 · 불러오는 중 · 실패면 그리지 않는다.
 * 같은 쿼리 키라 여러 곳에 있어도 요청은 1번이다
 */
export default function UnreadBadge({ className }: { className?: string }) {
  const { data } = useUnreadCount()
  if (!data) return null
  return (
    <span
      aria-label={unreadAria(data)}
      className={cn(
        'inline-flex min-w-5 items-center justify-center rounded-full bg-neutral-900 px-1.5 text-xs leading-5 font-medium text-white tabular-nums',
        className,
      )}
    >
      {badgeText(data)}
    </span>
  )
}
