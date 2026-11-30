package com.project.assetory.analysis.service;

import com.project.assetory.analysis.config.AnalysisProperties;
import com.project.assetory.analysis.domain.AnalysisPriority;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.service.EvidenceCollectResult.Outcome;
import com.project.assetory.analysis.summary.CauseSummaryResult;
import com.project.assetory.analysis.summary.CauseSummaryService;
import com.project.assetory.ops.service.OpsAlertService;
import com.project.assetory.ops.service.OpsAlertType;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * 일일 배치의 그날 분석 단계 BAT-1 (작업 14, 05 §11.3 · D10) — 감지 직후 같은 배치 실행에서 그날 감지분을 수집 · 요약까지 끝낸다.
 * "분석이 끝난 뒤 알림" 순서를 지키려고 30분 재시도 실행을 기다리지 않는다.
 *
 * - 대상: event_date = 그날. 이전 날짜 PENDING · 상한을 넘어 남은 건 · 수집기 실패로 남은 PENDING은 재시도 실행(EvidenceRetryService)이 맡는다
 * - ① 수집: 그날 PENDING을 AnalysisPriority(|변동률| 큰 순) 순으로 최대 max-per-run건 → EvidenceCollectService.collect
 *   (락 · 판정 · Q-3 · Q-4 · D2 그대로, 락을 못 잡으면 건너뜀). 1건 예외는 잡고 다음으로
 * - ② 요약: 그날 COLLECTING(①에서 방금 된 것 포함)을 같은 순서로 최대 max-per-run건 → CauseSummaryService.summarize.
 *   1건 예외는 잡고 다음으로, 재시도하지 않는 호출 오류(stopsRun)면 그 건 뒤에서 멈춘다(재시도 실행 D4와 같은 규칙)
 * - 트랜잭션을 열지 않는다(분석별 트랜잭션은 수집 · 요약 서비스 경계). 로그는 건수 · analysisId · 종목 · 날짜 · 예외 클래스 이름만
 * - 상한 max-per-run은 재시도 설정(assetory.analysis.retry.max-per-run)을 같이 쓴다 — 배치 소요 시간 상한(NFR-PF-04)
 * - 운영 알림(Phase 5): 요약 중단 · 전역 예산 소진만. 외부 API 연속 실패 판정은 재시도 실행이 한다(실행 횟수 기준)
 */
@Slf4j
@Service
public class DailyAnalysisService {

    static final String METRIC_STEP = "analyze";

    private final StockEventAnalysisRepository analysisRepository;
    private final EvidenceCollectService evidenceCollectService;
    private final AnalysisProperties analysisProperties;
    private final MeterRegistry meterRegistry;
    private final CauseSummaryService causeSummaryService;
    private final OpsAlertService opsAlertService;

    public DailyAnalysisService(StockEventAnalysisRepository analysisRepository, EvidenceCollectService evidenceCollectService,
                                AnalysisProperties analysisProperties, MeterRegistry meterRegistry,
                                CauseSummaryService causeSummaryService, OpsAlertService opsAlertService) {
        this.opsAlertService = opsAlertService;
        this.analysisRepository = analysisRepository;
        this.evidenceCollectService = evidenceCollectService;
        this.analysisProperties = analysisProperties;
        this.meterRegistry = meterRegistry;
        this.causeSummaryService = causeSummaryService;
    }

    public Result run(LocalDate eventDate) {
        long start = System.nanoTime();
        int maxPerRun = analysisProperties.retry().maxPerRun();
        List<StockEventAnalysis> targets = prioritized(eventDate, AnalysisStatus.PENDING, maxPerRun);
        int completed = 0;
        int stillPending = 0;
        int skippedLocked = 0;
        int failed = 0;
        for (StockEventAnalysis target : targets) {
            try {
                EvidenceCollectResult result = evidenceCollectService.collect(target.getId());
                if (result.outcome() == Outcome.SKIPPED_LOCKED) {
                    skippedLocked++;
                } else if (result.status() == AnalysisStatus.PENDING) {
                    stillPending++;
                } else {
                    completed++;
                }
            } catch (RuntimeException e) {
                failed++;
                log.warn("[DailyAnalysis] 수집 실패 — 다음으로 진행 analysisId={} ticker={} date={} error={}", target.getId(),
                        target.getTicker(), target.getEventDate(), e.getClass().getSimpleName());
            }
        }

        List<StockEventAnalysis> summaryTargets = prioritized(eventDate, AnalysisStatus.COLLECTING, maxPerRun);
        Map<CauseSummaryResult.Outcome, Integer> outcomes = new EnumMap<>(CauseSummaryResult.Outcome.class);
        int summaryExceptions = 0;
        boolean stopped = false;
        for (StockEventAnalysis target : summaryTargets) {
            try {
                CauseSummaryResult result = causeSummaryService.summarize(target.getId());
                outcomes.merge(result.outcome(), 1, Integer::sum);
                if (result.stopsRun()) {
                    stopped = true;
                    opsAlertService.alert(OpsAlertType.RETRY_STOPPED,
                            "일일 배치 그날 분석 — errorType=" + result.errorType() + ", 남은 요약 대상은 재시도 실행에서");
                    log.error("[DailyAnalysis] 재시도하지 않는 요약 호출 오류 — 이번 실행의 요약을 멈춘다 errorType={} analysisId={}",
                            result.errorType(), target.getId());
                    break;
                }
            } catch (RuntimeException e) {
                summaryExceptions++;
                log.warn("[DailyAnalysis] 요약 예외 — 다음으로 진행 analysisId={} ticker={} date={} error={}", target.getId(),
                        target.getTicker(), target.getEventDate(), e.getClass().getSimpleName());
            }
        }

        int budget = outcomes.getOrDefault(CauseSummaryResult.Outcome.SKIPPED_BUDGET, 0);
        if (budget > 0) {
            opsAlertService.alert(OpsAlertType.LLM_BUDGET_EXHAUSTED, "일일 배치 그날 분석 — 요약 건너뜀 " + budget + "건");
        }
        Duration elapsed = Duration.ofNanos(System.nanoTime() - start);
        Timer.builder("batch.step.duration").tag("step", METRIC_STEP).register(meterRegistry).record(elapsed);
        Result result = new Result(targets.size(), completed, stillPending, skippedLocked, failed, summaryTargets.size(),
                Collections.unmodifiableMap(outcomes), summaryExceptions, stopped);
        log.info("[DailyAnalysis] 완료 date={} 수집대상={} 완료={} 여전히PENDING={} 건너뜀(락)={} 예외={} 요약대상={} 요약결과={} "
                        + "요약예외={} 요약중단={} elapsedMs={}", eventDate, result.targets(), completed, stillPending, skippedLocked, failed,
                result.summaryTargets(), outcomes, summaryExceptions, stopped, elapsed.toMillis());
        return result;
    }

    private List<StockEventAnalysis> prioritized(LocalDate eventDate, AnalysisStatus status, int limit) {
        return analysisRepository.findAllByEventDateAndAnalysisStatus(eventDate, status).stream()
                .sorted(AnalysisPriority.ORDER)
                .limit(limit)
                .toList();
    }

    /**
     * @param targets           ① 수집 대상 수(그날 PENDING, 상한 max-per-run)
     * @param completed         수집이 끝나 PENDING을 벗어난 수(NO_EVIDENCE · SUMMARY_SKIPPED · COLLECTING)
     * @param stillPending      수집했지만 PENDING(수집기 모두 실패 · 공시 재시도 · 저장 실패) — 재시도 실행이 다시 본다
     * @param skippedLocked     락 사용 중이라 건너뛴 수
     * @param failed            수집 중 예외로 넘어간 수
     * @param summaryTargets    ② 요약 대상 수(그날 COLLECTING, 상한 max-per-run)
     * @param summaryOutcomes   요약 결과별 건수 — 멈춘 뒤의 대상은 세지 않는다
     * @param summaryExceptions 요약 중 예외로 넘어간 수
     * @param summaryStopped    재시도하지 않는 호출 오류로 요약을 멈췄는지
     */
    public record Result(int targets, int completed, int stillPending, int skippedLocked, int failed, int summaryTargets,
                         Map<CauseSummaryResult.Outcome, Integer> summaryOutcomes, int summaryExceptions, boolean summaryStopped) {

        public int summaryCount(CauseSummaryResult.Outcome outcome) {
            return summaryOutcomes.getOrDefault(outcome, 0);
        }
    }
}
