package com.project.assetory.analysis.summary;

import com.project.assetory.ai.LlmPurpose;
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
import com.project.assetory.analysis.domain.EventSource;
import com.project.assetory.analysis.domain.SourceType;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import com.project.assetory.analysis.repository.EventSourceRepository;
import com.project.assetory.analysis.repository.StockEventAnalysisRepository;
import com.project.assetory.analysis.repository.UserMarketEventRepository;
import com.project.assetory.analysis.summary.CauseSummaryResult.Outcome;
import com.project.assetory.market.config.MarketCloseProperties;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.BeanUtils;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.transaction.support.TransactionCallback;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.EnumSet;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * 원인 요약 서비스 — 실제 Redis · DB로 만들기 어려운 두 경로만 mock으로 고정한다(스프링 컨텍스트 없음).
 * ① 상한 확인 불가(UNAVAILABLE, Redis 장애) → DEFERRED, 호출 · 상태 변경 없음 ② ⑨ 재확인 상태가 바뀌면 STALE, 쓰기 메서드 미호출(D8).
 * 종목 · 공시 · 키는 테스트 전용 더미 값
 */
class CauseSummaryServiceTest {

    private static final LocalDate D = LocalDate.of(2026, 11, 27);
    private static final ZoneId KST = ZoneId.of("Asia/Seoul");

    private final StockEventAnalysisRepository analysisRepository = mock(StockEventAnalysisRepository.class);
    private final EventSourceRepository eventSourceRepository = mock(EventSourceRepository.class);
    private final UserMarketEventRepository eventRepository = mock(UserMarketEventRepository.class);
    private final OpenAiApiClient client = mock(OpenAiApiClient.class);
    private final LlmOutputGuard guard = mock(LlmOutputGuard.class);
    private final LlmQuotaService quota = mock(LlmQuotaService.class);
    private final StringRedisTemplate redis = mock(StringRedisTemplate.class);
    private final TransactionTemplate tx = mock(TransactionTemplate.class);
    private CauseSummaryService service;

    @BeforeEach
    @SuppressWarnings("unchecked")
    void setUp() {
        ValueOperations<String, String> ops = mock(ValueOperations.class);
        when(redis.opsForValue()).thenReturn(ops);
        when(ops.setIfAbsent(anyString(), anyString(), any(Duration.class))).thenReturn(true);
        when(redis.execute(any(RedisScript.class), anyList(), any(Object[].class))).thenReturn(1L);
        when(tx.execute(any())).thenAnswer(inv -> ((TransactionCallback<?>) inv.getArgument(0)).doInTransaction(null));
        when(eventSourceRepository.findAllByAnalysisIdOrderByPublishedAt(anyLong())).thenReturn(List.of(disclosure()));
        when(eventRepository.findQuotaCandidateUserIds(anyLong())).thenReturn(List.of(7L));

        OpenAiProperties openAi = new OpenAiProperties("http://127.0.0.1:1/v1", "fake-only-unit-key", "fake-only-model", 300, null,
                Duration.ofSeconds(1), Duration.ofSeconds(1));
        AnalysisProperties analysis = new AnalysisProperties(new AnalysisProperties.MarketMove(new BigDecimal("2.0")), 50,
                new AnalysisProperties.Retry(true, "0 */30 * * * *", Duration.ofHours(24), 50), 5, new AnalysisProperties.Summary(3, 10));
        service = new CauseSummaryService(analysisRepository, eventSourceRepository, eventRepository,
                new CauseSummaryPromptBuilder("테스트 전용 지시문", 10), client, openAi, guard, new OutputGuardMetrics(new SimpleMeterRegistry()),
                quota, new MarketCloseProperties(LocalTime.of(15, 30), LocalTime.of(16, 30), List.of()), analysis, redis, tx,
                Clock.fixed(D.atTime(18, 0).atZone(KST).toInstant(), KST));
    }

    private static StockEventAnalysis analysis(AnalysisStatus status) {
        StockEventAnalysis a = StockEventAnalysis.create("000000", "더미전자", D, new BigDecimal("-7.2345"));
        ReflectionTestUtils.setField(a, "id", 1L);
        ReflectionTestUtils.setField(a, "analysisStatus", status);
        return a;
    }

    private static EventSource disclosure() {
        EventSource s = BeanUtils.instantiateClass(EventSource.class);
        ReflectionTestUtils.setField(s, "id", 10L);
        ReflectionTestUtils.setField(s, "sourceType", SourceType.DISCLOSURE);
        ReflectionTestUtils.setField(s, "title", "더미 공시");
        ReflectionTestUtils.setField(s, "externalId", "20261127000001");
        return s;
    }

    @Test
    @DisplayName("상한 확인 불가(UNAVAILABLE) → DEFERRED — 호출하지 않고 상태 그대로(fail-closed)")
    void unavailableDeferred() {
        StockEventAnalysis a = analysis(AnalysisStatus.COLLECTING);
        when(analysisRepository.findById(1L)).thenReturn(Optional.of(a));
        when(quota.acquireCause(List.of(7L))).thenReturn(QuotaResult.of(QuotaResult.Outcome.UNAVAILABLE));

        CauseSummaryResult result = service.summarize(1L);

        assertThat(result.outcome()).isEqualTo(Outcome.DEFERRED);
        assertThat(result.status()).isEqualTo(AnalysisStatus.COLLECTING);
        assertThat(a.getAnalysisStatus()).isEqualTo(AnalysisStatus.COLLECTING);
        verify(client, never()).complete(any(), any(), any());
    }

    @Test
    @DisplayName("STALE — ⑨에서 다시 읽은 상태가 ② 때와 다르면 전이 · 요약 제공 반영을 하지 않는다(D8)")
    void staleWritesNothing() {
        StockEventAnalysis before = analysis(AnalysisStatus.COLLECTING);
        StockEventAnalysis changed = analysis(AnalysisStatus.ANALYZED);
        when(analysisRepository.findById(1L)).thenReturn(Optional.of(before), Optional.of(before), Optional.of(changed));
        when(quota.acquireCause(List.of(7L))).thenReturn(QuotaResult.granted(7L));
        when(client.complete(eq(LlmPurpose.CAUSE), anyString(), anyString()))
                .thenReturn(new OpenAiCompletion("같은 날 공시가 있었습니다.", 100, 20, "stop"));
        when(guard.check(anyString(), any())).thenReturn(new OutputGuardResult(EnumSet.noneOf(com.project.assetory.ai.guard.OutputRule.class)));

        CauseSummaryResult result = service.summarize(1L);

        assertThat(result.outcome()).isEqualTo(Outcome.STALE);
        assertThat(changed.getAiSummary()).isNull();
        verify(analysisRepository, never()).saveAndFlush(any());
        verify(eventRepository, never()).markSummaryProvided(anyLong(), any());
    }
}
