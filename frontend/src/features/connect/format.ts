import { formatShortDate } from '@/shared/lib/format'

/** 'yyyy-MM-ddTHH:mm(:ss)' → "11/30 (월) 14:05". 형식이 다르면 '—' (서버 시각 = KST 그대로, 시간대 변환 없음) */
export function formatDateTime(value: string | null | undefined): string {
  const match = value?.match(/^(\d{4}-\d{2}-\d{2})T(\d{2}:\d{2})/)
  if (!match) return '—'
  return `${formatShortDate(match[1])} ${match[2]}`
}
