import { useCallback, useEffect, useState } from 'react'
import { RESEND_COOLDOWN_SECONDS } from '@/features/auth/copy'

/**
 * 인증코드 재발송 타이머 (FR-AU-08 · 09, 60초 쿨다운).
 * 서버 429 응답에는 남은 시간이 없어서, 요청 성공 시점부터 60초를 센다. 429를 받았는데 타이머가 멈춰 있으면 60초부터 다시 센다
 */
export function useResendTimer() {
  const [remaining, setRemaining] = useState(0)

  useEffect(() => {
    if (remaining <= 0) return
    const timer = setTimeout(() => setRemaining((r) => r - 1), 1000)
    return () => clearTimeout(timer)
  }, [remaining])

  const start = useCallback(() => setRemaining(RESEND_COOLDOWN_SECONDS), [])
  const startIfIdle = useCallback(
    () => setRemaining((r) => (r > 0 ? r : RESEND_COOLDOWN_SECONDS)),
    [],
  )

  return { remaining, start, startIfIdle }
}
