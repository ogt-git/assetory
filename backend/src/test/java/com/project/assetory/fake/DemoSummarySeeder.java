package com.project.assetory.fake;

import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.summary.CauseSummaryResult;
import com.project.assetory.analysis.summary.CauseSummaryService;
import com.project.assetory.e2e.FakeOpenAiServer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * fake 프로필 요약 데모 (작업 9 Phase 1, FAKE-3 최소 범위) — 스프링 빈이 아니다. FakeSeedConfig가 만들고 DemoDataSeeder가
 * 근거 수집(DemoEvidenceSeeder.seedEvidence) **뒤에** 부른다(대상이 COLLECTING이어야 요약 대상).
 * DB에 직접 넣지 않고, 가짜 OpenAI에 종목별 시나리오를 등록한 뒤 **실제 CauseSummaryService**를 돌린다.
 * - 005930 5평일 전 → 정상 문장 → ANALYZED
 * - 035720 45평일 전 → 500(SERVER_ERROR, 재시도 가능한 오류) → FAILED(시도 1). fake는 재시도 실행이 꺼져 있어 FAILED가 그대로 남는다.
 *   401은 설정 오류로 분류돼 재시도 실행의 요약 단계를 멈추므로 쓰지 않는다
 * 가짜 서버는 종목명으로 매칭한다 — 같은 종목의 다른 날짜에 다른 결과를 줄 수 없다(나머지 FAKE-3는 날짜 키 확장 필요)
 */
public class DemoSummarySeeder {

    /** 데모 요약 문장 — 숫자 · 인과 단정 · 권유 · 전망 없음(출력 검사 통과). 지어낸 더미 문장 */
    public static final String SUMMARY_TEXT = "같은 날 자기주식 취득 결정 공시와 기업설명회 개최 공시가 접수됐습니다.";

    /** @param succeed true면 정상 문장, false면 500 실패 */
    public record Target(String ticker, String stockName, LocalDate date, boolean succeed) {
    }

    private final CauseSummaryService causeSummaryService;
    private final FakeOpenAiServer openAiServer;
    private final StockEventAnalysisRepository analysisRepository;

    public DemoSummarySeeder(CauseSummaryService causeSummaryService, FakeOpenAiServer openAiServer,
                             StockEventAnalysisRepository analysisRepository) {
        this.causeSummaryService = causeSummaryService;
        this.openAiServer = openAiServer;
        this.analysisRepository = analysisRepository;
    }

    /** demo1 요약 대상 2건 */
    public List<String> seed(DemoScenario scenario) {
        return seed(List.of(
                new Target(DemoScenario.RECENT_SURGE_TICKER, DemoScenario.stockName(DemoScenario.RECENT_SURGE_TICKER),
                        scenario.recentSurgeDate(), true),
                new Target(DemoScenario.PLUNGE_TICKER, DemoScenario.stockName(DemoScenario.PLUNGE_TICKER),
                        scenario.plungeDate(), false)));
    }

    /** @return 대상별 결과 "종목@날짜=결과/상태" (로그용 — 요약 본문은 담지 않는다) */
    List<String> seed(List<Target> targets) {
        for (Target t : targets) {
            if (t.succeed()) {
                openAiServer.respond(t.stockName(), SUMMARY_TEXT);
            } else {
                openAiServer.fail(t.stockName(), FakeOpenAiServer.Mode.SERVER_ERROR);
            }
        }
        List<String> results = new ArrayList<>();
        for (Target t : targets) {
            StockEventAnalysis analysis = analysisRepository.findByTickerAndEventDate(t.ticker(), t.date()).orElse(null);
            if (analysis == null) {
                results.add(t.ticker() + "@" + t.date() + "=NOT_FOUND");
                continue;
            }
            CauseSummaryResult result = causeSummaryService.summarize(analysis.getId());
            results.add(t.ticker() + "@" + t.date() + "=" + result.outcome() + "/" + result.status());
        }
        return results;
    }
}
