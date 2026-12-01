/*
 * S-01 ① 오늘의 변화 카드 선별 (03 §2 선별 규칙, FR-UI-01, 작업 13 D3 · D6 · D7 · D8, 작업 14 놓친 이벤트).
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

/**
 * 놓친 이벤트 1개 (GET /api/notifications/missed-events, 작업 14 D8 · UC-04 7a1) — 안 읽은 개별 알림의 이벤트, 최근 기록 날짜 2개 안
 */
export interface CardMissedInput extends CardEventInput {
  /** 'yyyy-MM-dd' */
  eventDate: string
  /** 이 이벤트를 알린 알림 — 카드를 누르면 읽음 처리 */
  notificationId: number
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
      /** 이벤트 날짜 — 당일 이벤트는 기준일 */
      eventDate: string
      /** 기준일보다 앞선 날의 놓친 이벤트("MM/DD" 표시) */
      missed: boolean
      /** 안 읽은 알림이 있으면 그 id(누르면 읽음 처리), 없으면 null */
      notificationId: number | null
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

type MergedEvent = CardEventInput & {
  eventDate: string
  notificationId: number | null
}

/**
 * 이벤트 정렬(D3): |내 평가금액 변동| 큰 순(null = 소급은 뒤로) → |변동률| 큰 순 → ticker 순 → 최근 날짜 순(같은 종목의 다른 날 놓친 이벤트).
 * severity는 쓰지 않는다 — 급등락 규칙은 모두 WARNING이고 이벤트 응답에 severity가 없다. 다른 severity(총자산 급변 등)가 생기면 이 앞 단계로 추가한다
 */
function compareEvents(a: MergedEvent, b: MergedEvent): number {
  if (a.changeAmount === null && b.changeAmount !== null) return 1
  if (a.changeAmount !== null && b.changeAmount === null) return -1
  if (a.changeAmount !== null && b.changeAmount !== null) {
    const diff = Math.abs(b.changeAmount) - Math.abs(a.changeAmount)
    if (diff !== 0) return diff
  }
  const rateDiff = Math.abs(b.changeRate) - Math.abs(a.changeRate)
  if (rateDiff !== 0) return rateDiff
  if (a.ticker !== b.ticker) return a.ticker < b.ticker ? -1 : 1
  return a.eventDate > b.eventDate ? -1 : a.eventDate < b.eventDate ? 1 : 0
}

/**
 * 당일 이벤트 + 놓친 이벤트 합치기(작업 14) — 같은 (종목, 날짜)는 한 번만: 당일 이벤트 값을 쓰고 알림 id만 붙인다.
 * 기준일보다 뒤 날짜는 없다고 보지만(최근 기록 날짜 안) 들어오면 당일 이벤트와 같게 다룬다
 */
function mergeEvents(
  asOfDate: string,
  events: CardEventInput[],
  missed: CardMissedInput[],
): MergedEvent[] {
  const merged: MergedEvent[] = events.map((e) => ({
    ...e,
    eventDate: asOfDate,
    notificationId: null,
  }))
  const byKey = new Map(merged.map((e) => [`${e.ticker}|${e.eventDate}`, e]))
  for (const m of missed) {
    const same = byKey.get(`${m.ticker}|${m.eventDate}`)
    if (same) {
      same.notificationId = m.notificationId
      continue
    }
    const entry: MergedEvent = {
      ticker: m.ticker,
      stockName: m.stockName,
      changeRate: m.changeRate,
      direction: m.direction,
      changeAmount: m.changeAmount,
      eventDate: m.eventDate,
      notificationId: m.notificationId,
    }
    byKey.set(`${m.ticker}|${m.eventDate}`, entry)
    merged.push(entry)
  }
  return merged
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
 * 0. 당일 이벤트와 놓친 이벤트를 합친다(같은 이벤트는 한 번, 작업 14)
 * 1. 이벤트를 정렬해 최대 3장(D3)
 * 2. 고른 이벤트에 상승이 없으면 선방 카드: 3장이면 3번째를 대체, 3장 미만이면 빈 자리에(D6). 후보가 없으면 넣지 않는다
 * 3. 남은 자리는 만기 예적금으로 채운다(이벤트 0건이면 전부, D7)
 * 4. 그래도 0장이면 빈 상태 카드 1장
 * @param maturityDays DEPOSIT_MATURITY 적용값(정수 일)
 * @param missed 놓친 이벤트(없으면 빈 배열) — 선방 카드의 제외 종목은 당일 이벤트 종목만 본다(선방은 기준일 보유 종목 비교)
 */
export function selectCards(
  asOfDate: string,
  events: CardEventInput[],
  holdings: CardHoldingInput[],
  deposits: CardDepositInput[],
  maturityDays: number,
  missed: CardMissedInput[] = [],
): ChangeCard[] {
  const picked: ChangeCard[] = mergeEvents(asOfDate, events, missed)
    .sort(compareEvents)
    .slice(0, MAX_CARDS)
    .map((e) => ({
      kind: 'EVENT',
      ticker: e.ticker,
      stockName: e.stockName,
      changeRate: e.changeRate,
      direction: e.direction,
      changeAmount: e.changeAmount,
      eventDate: e.eventDate,
      missed: e.eventDate < asOfDate,
      notificationId: e.notificationId,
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
