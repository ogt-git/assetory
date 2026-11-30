import { useQueries } from '@tanstack/react-query'
import type { StockEventDetailResponse } from '@/features/analysis/api'
import { stockEventDetailOptions } from '@/features/analysis/queries'
import {
  useAssetChanges,
  usePortfolio,
  useSnapshotDetail,
} from '@/features/asset/queries'
import { useDetectionSettings } from '@/features/detection/queries'
import { useManualAssets } from '@/features/manualAsset/queries'
import { selectCards, type ChangeCard } from '@/features/changeCards/select'

/**
 * 만기 카드 기준 일수 기본값 — detection_rules DEPOSIT_MATURITY 기본값(backend data.sql · 05 §8.1).
 * 감지 설정을 읽지 못했을 때만 쓴다. 알림 켜짐 여부(enabled)는 쓰지 않는다 — 카드는 알림이 아니라 표시다(작업 13 D7)
 */
const DEFAULT_MATURITY_DAYS = 30
const DEPOSIT_MATURITY = 'DEPOSIT_MATURITY'

export interface ChangeCardsState {
  /** 기준일(최근 COMPLETE 기록일). 아직 없으면 null */
  asOfDate: string | null
  /** 카드. 선별에 필요한 핵심 조회(기준일 · 그날 기록)가 끝나기 전이면 null */
  cards: ChangeCard[] | null
  loading: boolean
  /** 이벤트 카드의 근거 상태 — ticker별 상세 응답. 로딩 · 실패면 없음 */
  details: Map<string, StockEventDetailResponse>
}

/**
 * 변화 카드 데이터 조합 (작업 13) — 대시보드 기존 쿼리와 같은 키를 써서 요청을 늘리지 않는다.
 * 기준일 → 그날 기록(이벤트) · 포트폴리오(선방 후보) · 수기 자산(만기) · 감지 설정(만기 일수) → 선별 → 이벤트 카드마다 상세 조회(최대 3회, S-04와 같은 캐시).
 * 일부 조회가 실패해도 가능한 카드만 보여준다: 포트폴리오 실패 → 선방 없음, 수기 자산 실패 → 만기 없음, 설정 실패 → 기본 30일
 */
export function useChangeCards(): ChangeCardsState {
  const changes = useAssetChanges()
  const asOfDate = changes.data?.asOfDate ?? null
  const detail = useSnapshotDetail(asOfDate ?? '', asOfDate !== null)
  const portfolio = usePortfolio()
  const manual = useManualAssets()
  const settings = useDetectionSettings()

  const maturityRule = settings.data?.find(
    (s) => s.ruleCode === DEPOSIT_MATURITY,
  )
  const maturityDays =
    maturityRule?.appliedThreshold != null
      ? Math.trunc(maturityRule.appliedThreshold)
      : DEFAULT_MATURITY_DAYS

  // 선방 후보가 늦게 붙어 카드가 바뀌지 않도록 포트폴리오도 끝난 뒤(성공 · 실패) 고른다.
  // 그날 기록 조회가 실패하면 이벤트 없이(만기 · 빈 상태 카드로) 보여준다
  const ready =
    asOfDate !== null &&
    (detail.data !== undefined || detail.isError) &&
    !portfolio.isPending

  const cards: ChangeCard[] | null = ready
    ? selectCards(
        asOfDate,
        detail.data?.events ?? [],
        portfolio.data?.holdings ?? [],
        (manual.data ?? []).flatMap((asset) =>
          asset.depositDetail
            ? [
                {
                  id: asset.id,
                  name: asset.name,
                  maturityDate: asset.depositDetail.maturityDate,
                },
              ]
            : [],
        ),
        maturityDays,
      )
    : null

  const eventTickers =
    cards?.flatMap((c) => (c.kind === 'EVENT' ? [c.ticker] : [])) ?? []
  const detailQueries = useQueries({
    queries: eventTickers.map((ticker) =>
      stockEventDetailOptions(ticker, asOfDate ?? ''),
    ),
  })
  const details = new Map<string, StockEventDetailResponse>()
  detailQueries.forEach((q, index) => {
    if (q.data) details.set(eventTickers[index], q.data)
  })

  return {
    asOfDate,
    cards,
    loading: changes.isPending || (asOfDate !== null && cards === null),
    details,
  }
}
