package com.project.assetory.notification.domain;

import com.project.assetory.notification.domain.NotificationPlan.Candidate;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** 정렬 · 개별/묶음 나누기 (작업 14 D3) — |내 평가금액 변동| → |변동률| → ticker, 남은 개별 자리만큼 개별, 나머지 묶음 1건 */
class NotificationPlanTest {

    private static Candidate c(long id, String ticker, String rate, String amount) {
        return new Candidate(id, ticker, new BigDecimal(rate), amount == null ? null : new BigDecimal(amount));
    }

    private static List<Long> ids(List<Candidate> list) {
        return list.stream().map(Candidate::eventId).toList();
    }

    @Test
    @DisplayName("2건 → 개별 2, 묶음 없음")
    void two() {
        NotificationPlan plan = NotificationPlan.of(List.of(c(1, "A", "5.5", "10000"), c(2, "B", "-7.0", "-30000")), 0, 3, true);

        assertThat(ids(plan.individual())).containsExactly(2L, 1L);
        assertThat(plan.bundled()).isEmpty();
        assertThat(plan.suppressed()).isEmpty();
    }

    @Test
    @DisplayName("5건 → 개별 3(큰 순) + 묶음 2")
    void five() {
        NotificationPlan plan = NotificationPlan.of(List.of(
                c(1, "A", "5.1", "1000"), c(2, "B", "-9.0", "-50000"), c(3, "C", "6.0", "20000"),
                c(4, "D", "7.0", "-40000"), c(5, "E", "5.5", "3000")), 0, 3, true);

        assertThat(ids(plan.individual())).containsExactly(2L, 4L, 3L);
        assertThat(ids(plan.bundled())).containsExactly(5L, 1L);
    }

    @Test
    @DisplayName("그날 이미 개별 2건 → 새 2건은 개별 1 + 묶음 1")
    void alreadyTwoIndividual() {
        NotificationPlan plan = NotificationPlan.of(List.of(c(1, "A", "5.5", "10000"), c(2, "B", "-7.0", "-30000")), 2, 3, true);

        assertThat(ids(plan.individual())).containsExactly(2L);
        assertThat(ids(plan.bundled())).containsExactly(1L);
    }

    @Test
    @DisplayName("자리가 없으면(이미 3건 이상) 모두 묶음")
    void noSlotsLeft() {
        NotificationPlan plan = NotificationPlan.of(List.of(c(1, "A", "5.5", "10000")), 4, 3, true);

        assertThat(plan.individual()).isEmpty();
        assertThat(ids(plan.bundled())).containsExactly(1L);
    }

    @Test
    @DisplayName("동률 — 금액이 같으면 |변동률| 큰 순, 그것도 같으면 ticker 순")
    void tieBreak() {
        NotificationPlan plan = NotificationPlan.of(List.of(
                c(1, "B", "6.0", "10000"), c(2, "A", "-6.0", "-10000"), c(3, "C", "8.0", "10000")), 0, 3, true);

        assertThat(ids(plan.individual())).containsExactly(3L, 2L, 1L);
    }

    @Test
    @DisplayName("금액이 없는 이벤트는 금액 있는 이벤트 뒤(0원으로 채우지 않는다)")
    void nullAmountLast() {
        NotificationPlan plan = NotificationPlan.of(List.of(c(1, "A", "9.0", null), c(2, "B", "5.0", "0")), 0, 3, true);

        assertThat(ids(plan.individual())).containsExactly(2L, 1L);
    }

    @Test
    @DisplayName("묶음 넘김이 꺼진 규칙이면 넘친 건은 알림 없이 수신 제외로 처리")
    void bundleOverflowOff() {
        NotificationPlan plan = NotificationPlan.of(List.of(
                c(1, "A", "5.5", "10000"), c(2, "B", "-7.0", "-30000")), 0, 1, false);

        assertThat(ids(plan.individual())).containsExactly(2L);
        assertThat(plan.bundled()).isEmpty();
        assertThat(ids(plan.suppressed())).containsExactly(1L);
    }

    @Test
    @DisplayName("개별 상한이 비어 있으면(null) 모두 개별")
    void noLimit() {
        NotificationPlan plan = NotificationPlan.of(List.of(
                c(1, "A", "5.5", "1"), c(2, "B", "6", "2"), c(3, "C", "7", "3"), c(4, "D", "8", "4")), 0, null, true);

        assertThat(plan.individual()).hasSize(4);
        assertThat(plan.bundled()).isEmpty();
    }
}
