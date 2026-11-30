/*
 * S-01 ① 오늘의 변화 카드 선별 (03 §2 선별 규칙, FR-UI-01, 작업 13 D3 · D6 · D7 · D8).
 * import 없는 순수 파일이다 — Node(타입 제거 실행)로 경계 사례를 바로 돌릴 수 있게 입력 타입도 여기서 정의하고, 화면 쪽이 API 타입을 맞춰 넘긴다.
 * 숫자는 받은 값만 쓴다(다시 계산하지 않음). 예외: 만기 D-day = 만기일 − 기준일(날짜 차이).
 */

/** 그날 내 급등락 이벤트 1개 (GET /api/snapshots/{date} events) */
export interface CardEventInput {
  ticker: string
  stockName: string
  /** 전 거래일 대비 변동률(%) */
  changeRate: number
  direction: 'UP' | 'DOWN'
  /** 내 평가금액 변동(원). 소급(연동 전) 이벤트는 null */
  changeAmount: number | null
}

/** 보유 종목 1행 (GET /api/snapshots/portfolio holdings — (계좌, 종목)마다 1행) */
export interface CardHoldingInput {
  ticker: string
  stockName: string
  /** 직전 COMPLETE 대비 평가금액 변동. 새로 산 종목이면 null */
  dayChangeAmount: number | null
}

/** 예적금 1개 (GET /api/assets/manual depositDetail) */
export interface CardDepositInput {
  id: number
  name: string
  /** 'yyyy-MM-dd' */
  maturityDate: string
}

export type ChangeCard =
  | {
      kind: 'EVENT'
      ticker: string
      stockName: string
      changeRate: number
      direction: 'UP' | 'DOWN'
      changeAmount: number | null
    }
  | {
      kind: 'BEST'
      ticker: string
      stockName: string
      /** 이벤트 종목을 뺀 보유 종목 중 가장 큰 그날 평가금액 변동 */
      amount: number
      /** 부호 — 양수 "가장 선방한 종목", 음수 "가장 적게 내린 종목", 0 "변동 없음"(D6) */
      sign: 'UP' | 'DOWN' | 'FLAT'
    }
  | {
      kind: 'MATURITY'
      id: number
      name: string
      maturityDate: string
      daysLeft: number
    }
  | { kind: 'EMPTY' }

export const MAX_CARDS = 3

/**
 * 이벤트 정렬(D3): |내 평가금액 변동| 큰 순(null = 소급은 뒤로) → |변동률| 큰 순 → ticker 순.
 * severity는 쓰지 않는다 — 급등락 규칙은 모두 WARNING이고 이벤트 응답에 severity가 없다. 다른 severity(총자산 급변 등)가 생기면 이 앞 단계로 추가한다
 */
function compareEvents(a: CardEventInput, b: CardEventInput): number {
  if (a.changeAmount === null && b.changeAmount !== null) return 1
  if (a.changeAmount !== null && b.changeAmount === null) return -1
  if (a.changeAmount !== null && b.changeAmount !== null) {
    const diff = Math.abs(b.changeAmount) - Math.abs(a.changeAmount)
    if (diff !== 0) return diff
  }
  const rateDiff = Math.abs(b.changeRate) - Math.abs(a.changeRate)
  if (rateDiff !== 0) return rateDiff
  return a.ticker < b.ticker ? -1 : a.ticker > b.ticker ? 1 : 0
}

/** 'yyyy-MM-dd' → 일 수(UTC 자정 기준 — 서머타임 · 시간대 영향 없음). 형식이 틀리면 null */
function dayNumber(date: string): number | null {
  const match = date.match(/^(\d{4})-(\d{2})-(\d{2})$/)
  if (!match) return null
  return (
    Date.UTC(Number(match[1]), Number(match[2]) - 1, Number(match[3])) /
    86_400_000
  )
}

/** 선방 카드(D6) — 이벤트 종목을 뺀 보유 종목 중 dayChangeAmount 최대. 같은 종목이 여러 계좌에 있으면 값이 있는 행끼리 더한다 */
function bestHolding(
  holdings: CardHoldingInput[],
  eventTickers: Set<string>,
): ChangeCard | null {
  const byTicker = new Map<string, { stockName: string; amount: number }>()
  for (const h of holdings) {
    if (eventTickers.has(h.ticker) || h.dayChangeAmount === null) continue
    const prev = byTicker.get(h.ticker)
    byTicker.set(h.ticker, {
      stockName: prev?.stockName ?? h.stockName,
      amount: (prev?.amount ?? 0) + h.dayChangeAmount,
    })
  }
  let best: { ticker: string; stockName: string; amount: number } | null = null
  for (const [ticker, value] of byTicker) {
    if (
      best === null ||
      value.amount > best.amount ||
      (value.amount === best.amount && ticker < best.ticker)
    ) {
      best = { ticker, ...value }
    }
  }
  if (best === null) return null
  const sign = best.amount > 0 ? 'UP' : best.amount < 0 ? 'DOWN' : 'FLAT'
  return { kind: 'BEST', ...best, sign }
}

/** 만기 대체 카드(D7) — 만기일이 기준일 기준 0 ~ N일(지난 만기 제외), 가까운 순 → 이름 순 */
function maturityCards(
  asOfDate: string,
  deposits: CardDepositInput[],
  maturityDays: number,
): ChangeCard[] {
  const base = dayNumber(asOfDate)
  if (base === null) return []
  const cards: {
    id: number
    name: string
    maturityDate: string
    daysLeft: number
  }[] = []
  for (const d of deposits) {
    const day = dayNumber(d.maturityDate)
    if (day === null) continue
    const daysLeft = day - base
    if (daysLeft >= 0 && daysLeft <= maturityDays) {
      cards.push({
        id: d.id,
        name: d.name,
        maturityDate: d.maturityDate,
        daysLeft,
      })
    }
  }
  cards.sort(
    (a, b) =>
      a.daysLeft - b.daysLeft ||
      (a.name < b.name ? -1 : a.name > b.name ? 1 : 0),
  )
  return cards.map((c) => ({ kind: 'MATURITY', ...c }))
}

/**
 * 카드 선별.
 * 1. 이벤트를 정렬해 최대 3장(D3)
 * 2. 고른 이벤트에 상승이 없으면 선방 카드: 3장이면 3번째를 대체, 3장 미만이면 빈 자리에(D6). 후보가 없으면 넣지 않는다
 * 3. 남은 자리는 만기 예적금으로 채운다(이벤트 0건이면 전부, D7)
 * 4. 그래도 0장이면 빈 상태 카드 1장
 * @param maturityDays DEPOSIT_MATURITY 적용값(정수 일)
 */
export function selectCards(
  asOfDate: string,
  events: CardEventInput[],
  holdings: CardHoldingInput[],
  deposits: CardDepositInput[],
  maturityDays: number,
): ChangeCard[] {
  const picked: ChangeCard[] = [...events]
    .sort(compareEvents)
    .slice(0, MAX_CARDS)
    .map((e) => ({
      kind: 'EVENT',
      ticker: e.ticker,
      stockName: e.stockName,
      changeRate: e.changeRate,
      direction: e.direction,
      changeAmount: e.changeAmount,
    }))

  const hasUp = picked.some((c) => c.kind === 'EVENT' && c.direction === 'UP')
  if (picked.length > 0 && !hasUp) {
    const best = bestHolding(holdings, new Set(events.map((e) => e.ticker)))
    if (best) {
      if (picked.length === MAX_CARDS) picked[MAX_CARDS - 1] = best
      else picked.push(best)
    }
  }

  const remaining = MAX_CARDS - picked.length
  if (remaining > 0) {
    picked.push(
      ...maturityCards(asOfDate, deposits, maturityDays).slice(0, remaining),
    )
  }

  return picked.length > 0 ? picked : [{ kind: 'EMPTY' }]
}
