package com.project.assetory.notification.domain;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

/**
 * 사용자 · 날짜 단위 알림 나누기 (작업 14 D3) — 순수 함수.
 * 정렬: |내 평가금액 변동| 큰 순(금액 없음은 뒤) → |변동률| 큰 순 → ticker 순 (작업 13 변화 카드와 같은 기준).
 * 남은 개별 자리 = 개별 상한(detection_rules.individual_limit_per_day) − 그날 이미 개별로 보낸 건수. 자리만큼 개별, 나머지는
 * 묶음 넘김(bundle_overflow)이 켜져 있으면 묶음 1건, 꺼져 있으면 알림 없이 수신 제외(SUPPRESSED). 상한이 비어 있으면 모두 개별
 *
 * @param individual 개별 알림 대상(정렬 순)
 * @param bundled    묶음 알림 1건에 들어갈 이벤트(정렬 순)
 * @param suppressed 알림을 만들지 않는 이벤트(묶음 넘김 꺼짐)
 */
public record NotificationPlan(List<Candidate> individual, List<Candidate> bundled, List<Candidate> suppressed) {

    /**
     * @param eventId      user_market_events.id
     * @param changeRate   종목 변동률(퍼센트, 저장값)
     * @param changeAmount 내 평가금액 변동(원, 저장값) — 없으면 null
     */
    public record Candidate(Long eventId, String ticker, BigDecimal changeRate, BigDecimal changeAmount) {
    }

    static final Comparator<Candidate> ORDER = Comparator
            .comparing((Candidate c) -> c.changeAmount() == null ? null : c.changeAmount().abs(),
                    Comparator.nullsLast(Comparator.reverseOrder()))
            .thenComparing(c -> c.changeRate().abs(), Comparator.reverseOrder())
            .thenComparing(Candidate::ticker);

    public static NotificationPlan of(List<Candidate> candidates, int alreadyIndividual, Integer limitPerDay, boolean bundleOverflow) {
        List<Candidate> sorted = candidates.stream().sorted(ORDER).toList();
        if (limitPerDay == null) {
            return new NotificationPlan(sorted, List.of(), List.of());
        }
        int slots = Math.max(0, limitPerDay - alreadyIndividual);
        int cut = Math.min(slots, sorted.size());
        List<Candidate> individual = sorted.subList(0, cut);
        List<Candidate> overflow = sorted.subList(cut, sorted.size());
        return bundleOverflow
                ? new NotificationPlan(individual, overflow, List.of())
                : new NotificationPlan(individual, List.of(), overflow);
    }
}
