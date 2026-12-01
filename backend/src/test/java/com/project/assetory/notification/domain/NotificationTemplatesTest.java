package com.project.assetory.notification.domain;

import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.EvidenceStatus;
import com.project.assetory.notification.domain.NotificationReadiness.Readiness;
import com.project.assetory.notification.domain.NotificationTemplates.Text;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/** 문구 · 이동 (작업 14 D7) — 저장값만, 인과 단정 · 권유 · "한도" · 사용량 표현 없음 */
class NotificationTemplatesTest {

    private static final List<String> FORBIDDEN = List.of("때문에", "추천", "매수", "매도", "한도", "토큰", "비용", "사용량");
    private static final LocalDate DATE = LocalDate.of(2030, 1, 7);

    private static Text individual(AnalysisStatus status, EvidenceStatus evidence, Readiness readiness) {
        return NotificationTemplates.individual("삼성전자", new BigDecimal("8.3300"), new BigDecimal("60000.00"), status, evidence,
                readiness);
    }

    @Test
    @DisplayName("제목 = 종목명 ±변동률 (±₩내 평가금액 변동) — 소수 2자리, 천 단위 쉼표")
    void title() {
        assertThat(individual(AnalysisStatus.ANALYZED, EvidenceStatus.RELATED_FOUND, Readiness.FINAL).title())
                .isEqualTo("삼성전자 +8.33% (+₩60,000)");
        assertThat(NotificationTemplates.individual("카카오", new BigDecimal("-6.3000"), new BigDecimal("-1234567.50"),
                AnalysisStatus.NO_EVIDENCE, EvidenceStatus.NOT_FOUND, Readiness.FINAL).title())
                .isEqualTo("카카오 -6.30% (-₩1,234,568)");
        assertThat(NotificationTemplates.individual("카카오", new BigDecimal("-6.3000"), null,
                AnalysisStatus.NO_EVIDENCE, EvidenceStatus.NOT_FOUND, Readiness.FINAL).title())
                .isEqualTo("카카오 -6.30%");
    }

    @Test
    @DisplayName("본문 — 상태별 템플릿")
    void bodies() {
        assertThat(individual(AnalysisStatus.ANALYZED, EvidenceStatus.RELATED_FOUND, Readiness.FINAL).body())
                .isEqualTo("관련 근거 확인 — 같은 시점의 공시와 원인 후보 요약을 확인해보세요");
        assertThat(individual(AnalysisStatus.SUMMARY_SKIPPED, EvidenceStatus.RELATED_FOUND, Readiness.FINAL).body())
                .isEqualTo("관련 근거 확인 — 같은 시점에 이런 공시 · 보도가 있었습니다");
        assertThat(individual(AnalysisStatus.NO_EVIDENCE, EvidenceStatus.MARKET_MOVE, Readiness.FINAL).body())
                .isEqualTo("시장 · 업종 동반 움직임 — 시장 전체가 함께 움직였습니다");
        assertThat(individual(AnalysisStatus.NO_EVIDENCE, EvidenceStatus.NOT_FOUND, Readiness.FINAL).body())
                .isEqualTo("관련 근거 확인 불가 — 관련 근거를 찾지 못했습니다");
        assertThat(individual(AnalysisStatus.FAILED, null, Readiness.FINAL).body())
                .isEqualTo("근거를 직접 확인해보세요 — 자세히 보기");
    }

    @Test
    @DisplayName("상한 도달(중간 상태) — 근거를 확인하는 중이에요 — 자세히 보기")
    void timedOut() {
        assertThat(individual(AnalysisStatus.PENDING, null, Readiness.TIMED_OUT).body())
                .isEqualTo("근거를 확인하는 중이에요 — 자세히 보기");
        assertThat(individual(AnalysisStatus.COLLECTING, EvidenceStatus.RELATED_FOUND, Readiness.TIMED_OUT).body())
                .isEqualTo("근거를 확인하는 중이에요 — 자세히 보기");
    }

    @Test
    @DisplayName("묶음 — 그 외 N종목이 크게 움직였어요, 기록 화면 그 날짜로")
    void bundle() {
        Text text = NotificationTemplates.bundle(2, DATE);

        assertThat(text.title()).isEqualTo("그 외 2종목이 크게 움직였어요");
        assertThat(text.body()).isEqualTo("01/07 기록에서 함께 확인해보세요");
    }

    @Test
    @DisplayName("이동 경로 — 개별은 S-04, 묶음은 S-02 그 날짜")
    void actionUrls() {
        assertThat(NotificationTemplates.analysisUrl("005930", DATE)).isEqualTo("/analysis/005930/2030-01-07");
        assertThat(NotificationTemplates.recordUrl(DATE)).isEqualTo("/records?date=2030-01-07");
    }

    @Test
    @DisplayName("모든 문구에 금지 표현이 없다")
    void noForbiddenWords() {
        List<String> all = new ArrayList<>();
        for (AnalysisStatus status : AnalysisStatus.values()) {
            for (EvidenceStatus evidence : EvidenceStatus.values()) {
                for (Readiness readiness : List.of(Readiness.FINAL, Readiness.TIMED_OUT)) {
                    Text t = individual(status, evidence, readiness);
                    all.add(t.title());
                    all.add(t.body());
                }
            }
            Text t = individual(status, null, Readiness.FINAL);
            all.add(t.body());
        }
        Text b = NotificationTemplates.bundle(3, DATE);
        all.add(b.title());
        all.add(b.body());

        assertThat(all).allSatisfy(s -> assertThat(FORBIDDEN).noneMatch(s::contains));
    }
}
