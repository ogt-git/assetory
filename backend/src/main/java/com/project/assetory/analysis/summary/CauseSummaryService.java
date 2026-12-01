package com.project.assetory.analysis.summary;

import com.project.assetory.ai.LlmPurpose;
import com.project.assetory.ai.exception.OpenAiApiException;
import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardMetrics;
import com.project.assetory.ai.guard.OutputGuardResult;
import com.project.assetory.ai.openai.OpenAiApiClient;
import com.project.assetory.ai.openai.OpenAiCompletion;
import com.project.assetory.ai.openai.OpenAiProperties;
import com.project.assetory.ai.quota.LlmQuotaService;
import com.project.assetory.ai.quota.QuotaResult;
import com.project.assetory.analysis.config.AnalysisProperties;
import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.repository.EventSourceRepository;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.analysis.summary.CauseSummaryResult.Outcome;
import com.project.assetory.market.config.MarketCloseProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * 공유 분석 1건의 원인 요약 (작업 7, AI-5 · ANL-6, FR-CA-03 · 14, FR-AI-02 · 03 · 09).
 *
 * 흐름: ① 분석 락 → ② 짧은 읽기 트랜잭션(분석 · 공시 근거 · 차감 후보, 조립) → ③ 키 · 모델 → ④ 입력 없음 → ⑤ 후보 0명 → ⑥ 상한(AI-4)
 * → ⑦ 트랜잭션 밖 호출 → ⑧ 출력 검사(AI-3) → ⑨ 쓰기 트랜잭션에서 다시 읽어 재확인 후 전이 → ⑩ 락 해제(소유 확인).
 * - 대상: COLLECTING(첫 시도) · 재시도 가능한 FAILED(1 ≤ 시도 < 상한). ANALYZED면 호출 0회
 * - COLLECTING에서 요약할 수 없으면(입력 없음 · 후보 0명 · 한도 · 예산) SUMMARY_SKIPPED, FAILED면 그대로(D2 · D7 — skipSummary는 COLLECTING만)
 * - 키 없음 · Redis 장애 · 락 경합은 상태를 바꾸지 않는다(다음 실행에서 다시, 창이 지나면 재시도 실행이 종결)
 * - 호출 실패 · 검사 탈락은 fail(시도 +1). 차감은 되돌리지 않는다(호출 비용이 이미 발생할 수 있음)
 * - 통과하면 completeSummary + 같은 트랜잭션에서 markSummaryProvided(Q-8 d — findOrCreatePending 공유 락과 짝, 순서를 바꾸지 않는다)
 * ⑦ 동안 DB 트랜잭션 · 커넥션 · 행 락을 잡지 않는다(최대 10초). 동시 실행은 수집과 같은 분석 락이 막는다.
 * 로그: 분석 id · 종목 · 날짜 · 결과 · 오류 유형 · 제외 건수만(프롬프트 · 응답 · 키 금지, AGENTS 9장)
 */
@Slf4j
@Service
public class CauseSummaryService {

    // 수집(EvidenceCollectService)과 같은 키 · TTL · 소유 확인 해제(D9) — 두 서비스가 서로를 막는다. 상수가 그쪽에서 비공개라 같은 값을 둔다
    static final String LOCK_PREFIX = "lock:analysis:";
    static final Duration LOCK_TTL = Duration.ofMinutes(5);
    private static final RedisScript<Long> RELEASE_LOCK_SCRIPT = RedisScript.of("""
            if redis.call('GET', KEYS[1]) == ARGV[1] then
                return redis.call('DEL', KEYS[1])
            end
            return 0
            """, Long.class);

    private final StockEventAnalysisRepository analysisRepository;
    private final EventSourceRepository eventSourceRepository;
    private final UserMarketEventRepository userMarketEventRepository;
    private final CauseSummaryPromptBuilder promptBuilder;
    private final OpenAiApiClient openAiApiClient;
    private final OpenAiProperties openAiProperties;
    private final LlmOutputGuard outputGuard;
    private final OutputGuardMetrics outputGuardMetrics;
    private final LlmQuotaService quotaService;
    private final MarketCloseProperties marketCloseProperties;
    private final AnalysisProperties analysisProperties;
    private final StringRedisTemplate redisTemplate;
    private final TransactionTemplate transactionTemplate;
    private final Clock clock;

    public CauseSummaryService(StockEventAnalysisRepository analysisRepository, EventSourceRepository eventSourceRepository,
                               UserMarketEventRepository userMarketEventRepository, CauseSummaryPromptBuilder promptBuilder,
                               OpenAiApiClient openAiApiClient, OpenAiProperties openAiProperties, LlmOutputGuard outputGuard,
                               OutputGuardMetrics outputGuardMetrics, LlmQuotaService quotaService,
                               MarketCloseProperties marketCloseProperties, AnalysisProperties analysisProperties,
                               StringRedisTemplate redisTemplate, TransactionTemplate transactionTemplate, Clock clock) {
        this.analysisRepository = analysisRepository;
        this.eventSourceRepository = eventSourceRepository;
        this.userMarketEventRepository = userMarketEventRepository;
        this.promptBuilder = promptBuilder;
        this.openAiApiClient = openAiApiClient;
        this.openAiProperties = openAiProperties;
        this.outputGuard = outputGuard;
        this.outputGuardMetrics = outputGuardMetrics;
        this.quotaService = quotaService;
        this.marketCloseProperties = marketCloseProperties;
        this.analysisProperties = analysisProperties;
        this.redisTemplate = redisTemplate;
        this.transactionTemplate = transactionTemplate;
        this.clock = clock;
    }

    public CauseSummaryResult summarize(Long analysisId) {
        Optional<StockEventAnalysis> found = analysisRepository.findById(analysisId);
        if (found.isEmpty()) {
            return CauseSummaryResult.of(Outcome.NOT_TARGET, null);
        }
        StockEventAnalysis analysis = found.get();
        String lockKey = LOCK_PREFIX + analysis.getTicker() + ":" + analysis.getEventDate();
        String lockToken = UUID.randomUUID().toString();
        if (!Boolean.TRUE.equals(redisTemplate.opsForValue().setIfAbsent(lockKey, lockToken, LOCK_TTL))) {
            return logged(analysis, CauseSummaryResult.of(Outcome.SKIPPED_LOCKED, analysis.getAnalysisStatus()));
        }
        try {
            return logged(analysis, summarizeLocked(analysisId));
        } finally {
            redisTemplate.execute(RELEASE_LOCK_SCRIPT, List.of(lockKey), lockToken);
        }
    }

    /** ② 읽기 결과 — 락을 잡은 뒤의 상태 · 시도 횟수를 ⑨ 재확인의 기준으로 쓴다 */
    private record Prepared(AnalysisStatus status, int attempts, CauseSummaryPromptResult prompt, List<Long> candidates) {
    }

    private CauseSummaryResult summarizeLocked(Long analysisId) {
        int maxAttempts = analysisProperties.summary().maxAttempts();
        Prepared prepared = transactionTemplate.execute(s -> {
            StockEventAnalysis a = analysisRepository.findById(analysisId).orElseThrow();
            if (!isTarget(a, maxAttempts)) {
                return new Prepared(a.getAnalysisStatus(), a.getSummaryAttempts(), null, List.of());
            }
            CauseSummaryInput input = CauseSummaryInput.of(a, eventSourceRepository.findAllByAnalysisIdOrderByPublishedAt(analysisId),
                    marketCloseProperties.closeTime(a.getEventDate()));
            return new Prepared(a.getAnalysisStatus(), a.getSummaryAttempts(), promptBuilder.build(input),
                    userMarketEventRepository.findQuotaCandidateUserIds(analysisId));
        });
        if (prepared.status() == AnalysisStatus.ANALYZED) {
            return CauseSummaryResult.of(Outcome.ALREADY, AnalysisStatus.ANALYZED);
        }
        if (prepared.prompt() == null) {
            return CauseSummaryResult.of(Outcome.NOT_TARGET, prepared.status());
        }
        if (!openAiProperties.hasApiKey() || !openAiProperties.hasModel()) {
            return CauseSummaryResult.of(Outcome.SKIPPED_NO_KEY, prepared.status());
        }
        CauseSummaryPromptResult.Excluded excluded = prepared.prompt().excluded();
        if (excluded.afterClose() + excluded.unknownDate() + excluded.overLimit() > 0) {
            log.info("[CauseSummary] 요약 입력 제외 analysisId={} 장마감후={} 날짜불명={} 상한초과={}", analysisId,
                    excluded.afterClose(), excluded.unknownDate(), excluded.overLimit());
        }
        if (!prepared.prompt().hasInput()) {
            return skipOrKeep(analysisId, prepared, Outcome.SKIPPED_NO_INPUT);
        }
        if (prepared.candidates().isEmpty()) {
            return skipOrKeep(analysisId, prepared, Outcome.SKIPPED_NO_CANDIDATE);
        }
        QuotaResult quota = quotaService.acquireCause(prepared.candidates());
        switch (quota.outcome()) {
            case USER_QUOTA_EXCEEDED -> {
                return skipOrKeep(analysisId, prepared, Outcome.SKIPPED_QUOTA);
            }
            case GLOBAL_BUDGET_EXCEEDED -> {
                return skipOrKeep(analysisId, prepared, Outcome.SKIPPED_BUDGET);
            }
            case UNAVAILABLE -> {
                return CauseSummaryResult.of(Outcome.DEFERRED, prepared.status());
            }
            case GRANTED -> {
                // 아래에서 호출
            }
        }

        CauseSummaryPrompt prompt = prepared.prompt().prompt().orElseThrow();
        OpenAiCompletion completion;
        try {
            completion = openAiApiClient.complete(LlmPurpose.CAUSE, prompt.system(), prompt.user());
        } catch (OpenAiApiException e) {
            return write(analysisId, prepared, a -> a.fail(null, null),
                    new CauseSummaryResult(Outcome.FAILED, AnalysisStatus.FAILED, e.getErrorType()));
        }
        OutputGuardResult guard = outputGuard.check(completion.text(), prompt.guardContext());
        if (!guard.passed()) {
            outputGuardMetrics.recordRejected(LlmPurpose.CAUSE, guard);
            return write(analysisId, prepared, a -> a.fail(completion.promptTokens(), completion.completionTokens()),
                    CauseSummaryResult.of(Outcome.REJECTED, AnalysisStatus.FAILED));
        }
        LocalDateTime now = LocalDateTime.now(clock);
        return write(analysisId, prepared, a -> {
            a.completeSummary(completion.text().strip(), completion.promptTokens(), completion.completionTokens(), now);
            analysisRepository.saveAndFlush(a);
            userMarketEventRepository.markSummaryProvided(analysisId, now);
        }, CauseSummaryResult.of(Outcome.SUMMARIZED, AnalysisStatus.ANALYZED));
    }

    // 요약할 수 없음 — COLLECTING이면 SUMMARY_SKIPPED, FAILED면 그대로(skipSummary는 COLLECTING만, D2 · D7)
    private CauseSummaryResult skipOrKeep(Long analysisId, Prepared prepared, Outcome outcome) {
        if (prepared.status() != AnalysisStatus.COLLECTING) {
            return CauseSummaryResult.of(outcome, prepared.status());
        }
        return write(analysisId, prepared, StockEventAnalysis::skipSummary, CauseSummaryResult.of(outcome, AnalysisStatus.SUMMARY_SKIPPED));
    }

    // ⑨ 쓰기 트랜잭션 — 다시 읽어 ② 때와 같은 상태 · 시도 횟수일 때만 전이한다. 아니면 STALE(쓰기 없음, 한도 되돌리지 않음 — D8)
    private CauseSummaryResult write(Long analysisId, Prepared prepared, java.util.function.Consumer<StockEventAnalysis> change,
                                     CauseSummaryResult result) {
        Boolean applied = transactionTemplate.execute(s -> {
            StockEventAnalysis a = analysisRepository.findById(analysisId).orElseThrow();
            if (a.getAnalysisStatus() != prepared.status() || a.getSummaryAttempts() != prepared.attempts()) {
                return false;
            }
            change.accept(a);
            return true;
        });
        if (!Boolean.TRUE.equals(applied)) {
            return new CauseSummaryResult(Outcome.STALE, null, result.errorType());
        }
        return result;
    }

    private static boolean isTarget(StockEventAnalysis analysis, int maxAttempts) {
        return analysis.getAnalysisStatus() == AnalysisStatus.COLLECTING || analysis.isSummaryRetryable(maxAttempts);
    }

    private static CauseSummaryResult logged(StockEventAnalysis analysis, CauseSummaryResult result) {
        LocalDate date = analysis.getEventDate();
        if (result.outcome() == Outcome.FAILED) {
            log.warn("[CauseSummary] 요약 호출 실패 analysisId={} ticker={} date={} errorType={}", analysis.getId(),
                    analysis.getTicker(), date, result.errorType());
        } else {
            log.info("[CauseSummary] analysisId={} ticker={} date={} result={} status={}", analysis.getId(), analysis.getTicker(),
                    date, result.outcome(), result.status());
        }
        return result;
    }
}
