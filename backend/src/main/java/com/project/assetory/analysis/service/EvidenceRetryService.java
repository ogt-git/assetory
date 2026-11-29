package com.project.assetory.analysis.service;

import com.project.assetory.analysis.config.AnalysisProperties;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.service.EvidenceCollectResult.Outcome;
import com.project.assetory.analysis.summary.CauseSummaryResult;
import com.project.assetory.analysis.summary.CauseSummaryService;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * 분석 재시도 1회 실행 (Q-6, ANL-7, 작업 7 · AI-5, FR-CA-14 · NFR-RL-03) — 스케줄러와 분리한 실행 단위.
 * 단계: ① PENDING 만료 → ② 요약 대기 만료 → ③ PENDING 재수집 → ④ 요약. 네 단계가 같은 since(지금 − window)를 쓴다.
 *
 * - 대상: PENDING · created_at ≥ 지금 − window, |변동률| 큰 순 · 최대 max-per-run건 (assetory.analysis.retry.*)
 *   시간 창이 수집 재시도의 상한이다. 첫 단계에서 창이 지난 PENDING을 FAILED로 종결한다(작업 2 — NO_EVIDENCE가 아님: 수집 실패는 근거 0건이 아니다,
 *   요약을 시도하지 않았으니 시도 횟수 0). 만료와 재시도 대상은 같은 since로 나뉜다(만료 created_at < since, 대상 created_at ≥ since)
 * - 분석마다 기존 EvidenceCollectService.collect — 락(못 잡으면 건너뜀) · 판정 · Q-3 · Q-4 · D2를 그대로 탄다. 새 수집 로직 · 락 없음
 * - 분석 1건이 예외를 던져도 다음으로 넘어간다. 로그는 analysisId · 종목 · 날짜 · 결과 유형 · 예외 클래스 이름만
 * - 이 메서드는 트랜잭션을 열지 않는다(분석별 트랜잭션은 수집 서비스 경계). 만료 벌크 UPDATE만 TransactionTemplate으로 짧게 감싼다
 * - ② 요약 대기 만료(작업 7 D3): 창이 지난 COLLECTING(키 없음 · Redis 장애 · 락 경합으로 요약하지 못함)을 SUMMARY_SKIPPED로 종결한다.
 *   ④ 대상(created_at ≥ since)과 정확히 나뉜다
 * - ④ 요약: COLLECTING · 재시도 가능한 FAILED(1 ≤ 시도 < 상한), AnalysisPriority 순 · 최대 max-per-run건(수집 단계와 따로 센다).
 *   ③에서 방금 COLLECTING이 된 분석도 같은 실행에서 요약된다. 분석마다 CauseSummaryService.summarize — 1건 예외는 잡고 다음으로.
 *   재시도하지 않는 호출 오류(AUTH · BAD_REQUEST · QUOTA_EXCEEDED · CONFIG_MISSING)가 나오면 그 건을 기록한 뒤 이번 실행의 요약을 멈춘다(D4 —
 *   모든 분석에 똑같이 반복되는 설정 문제라 한도만 쓴다). 남은 대상은 그대로 두고 다음 실행에서 다시 본다
 */
@Slf4j
@Service
public class EvidenceRetryService {

    static final String METRIC_STEP = "analyze-retry";

    private final StockEventAnalysisRepository analysisRepository;
    private final EvidenceCollectService evidenceCollectService;
    private final AnalysisProperties analysisProperties;
    private final MeterRegistry meterRegistry;
    private final Clock clock;
    private final TransactionTemplate transactionTemplate;
    private final CauseSummaryService causeSummaryService;

    public EvidenceRetryService(StockEventAnalysisRepository analysisRepository, EvidenceCollectService evidenceCollectService,
                                AnalysisProperties analysisProperties, MeterRegistry meterRegistry, Clock clock,
                                TransactionTemplate transactionTemplate, CauseSummaryService causeSummaryService) {
        this.analysisRepository = analysisRepository;
        this.evidenceCollectService = evidenceCollectService;
        this.causeSummaryService = causeSummaryService;
        this.analysisProperties = analysisProperties;
        this.meterRegistry = meterRegistry;
        this.clock = clock;
        this.transactionTemplate = transactionTemplate;
    }

    public Result run() {
        long start = System.nanoTime();
        AnalysisProperties.Retry retry = analysisProperties.retry();
        LocalDateTime now = LocalDateTime.now(clock);
        LocalDateTime since = now.minus(retry.window());
        Integer expiredRows = transactionTemplate.execute(status -> analysisRepository.expirePendingCreatedBefore(since, now));
        int expired = expiredRows == null ? 0 : expiredRows;
        Integer summaryExpiredRows = transactionTemplate.execute(status -> analysisRepository.expireCollectingCreatedBefore(since, now));
        int summaryExpired = summaryExpiredRows == null ? 0 : summaryExpiredRows;
        List<StockEventAnalysis> targets = analysisRepository.findRetryTargets(AnalysisStatus.PENDING, since, Limit.of(retry.maxPerRun()));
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
                log.warn("[EvidenceRetry] 재시도 실패 — 다음으로 진행 analysisId={} ticker={} date={} error={}", target.getId(),
                        target.getTicker(), target.getEventDate(), e.getClass().getSimpleName());
            }
        }
        Summary summary = summarize(since);
        Duration elapsed = Duration.ofNanos(System.nanoTime() - start);
        Timer.builder("batch.step.duration").tag("step", METRIC_STEP).register(meterRegistry).record(elapsed);
        log.info("[EvidenceRetry] 재시도 완료 만료={} 요약대기만료={} 대상={} 완료={} 여전히PENDING={} 건너뜀(락)={} 예외={} "
                        + "요약대상={} 요약결과={} 요약예외={} 요약중단={} since={} elapsedMs={}", expired, summaryExpired, targets.size(),
                completed, stillPending, skippedLocked, failed, summary.targets(), summary.outcomes(), summary.exceptions(),
                summary.stopped(), since, elapsed.toMillis());
        return new Result(expired, targets.size(), completed, stillPending, skippedLocked, failed, summaryExpired, summary.targets(),
                summary.outcomes(), summary.exceptions(), summary.stopped());
    }

    private record Summary(int targets, Map<CauseSummaryResult.Outcome, Integer> outcomes, int exceptions, boolean stopped) {
    }

    // ④ 요약 — 1건 예외는 잡고 다음으로, 재시도하지 않는 호출 오류면 그 건 뒤에서 멈춘다(D4)
    private Summary summarize(LocalDateTime since) {
        List<StockEventAnalysis> targets = analysisRepository.findSummaryTargets(since, analysisProperties.summary().maxAttempts(),
                Limit.of(analysisProperties.retry().maxPerRun()));
        Map<CauseSummaryResult.Outcome, Integer> outcomes = new EnumMap<>(CauseSummaryResult.Outcome.class);
        int exceptions = 0;
        boolean stopped = false;
        for (StockEventAnalysis target : targets) {
            try {
                CauseSummaryResult result = causeSummaryService.summarize(target.getId());
                outcomes.merge(result.outcome(), 1, Integer::sum);
                if (result.stopsRun()) {
                    stopped = true;
                    log.error("[EvidenceRetry] 재시도하지 않는 요약 호출 오류 — 이번 실행의 요약을 멈춘다 errorType={} analysisId={}",
                            result.errorType(), target.getId());
                    break;
                }
            } catch (RuntimeException e) {
                exceptions++;
                log.warn("[EvidenceRetry] 요약 예외 — 다음으로 진행 analysisId={} ticker={} date={} error={}", target.getId(),
                        target.getTicker(), target.getEventDate(), e.getClass().getSimpleName());
            }
        }
        return new Summary(targets.size(), Collections.unmodifiableMap(outcomes), exceptions, stopped);
    }

    /**
     * @param completed    수집이 끝나 PENDING을 벗어난 수(NO_EVIDENCE · SUMMARY_SKIPPED · COLLECTING)
     * @param expired      창(기본 24시간)이 지나 FAILED로 종결한 PENDING 수 — 재시도 대상 조회 전에 처리
     * @param stillPending 다시 했지만 PENDING(수집기 모두 실패 · 공시 재시도 · 저장 실패)
     * @param summaryExpired    창이 지나 SUMMARY_SKIPPED로 종결한 COLLECTING 수(② 요약 대기 만료)
     * @param summaryTargets    ④ 요약 대상 수(상한 max-per-run)
     * @param summaryOutcomes   요약 결과별 건수 — 멈춘 뒤의 대상은 세지 않는다
     * @param summaryExceptions 요약 중 예외로 넘어간 수
     * @param summaryStopped    재시도하지 않는 호출 오류로 요약을 멈췄는지(D4)
     */
    public record Result(int expired, int targets, int completed, int stillPending, int skippedLocked, int failed,
                         int summaryExpired, int summaryTargets, Map<CauseSummaryResult.Outcome, Integer> summaryOutcomes,
                         int summaryExceptions, boolean summaryStopped) {

        public int summaryCount(CauseSummaryResult.Outcome outcome) {
            return summaryOutcomes.getOrDefault(outcome, 0);
        }
    }
}
