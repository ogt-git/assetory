package com.project.assetory.analysis.repository;

import com.project.assetory.analysis.domain.AnalysisStatus;
import com.project.assetory.analysis.domain.StockEventAnalysis;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// 공유 데이터(사용자 무관) — 사용자에게 보여줄 때는 user_market_events(소유자 기준)를 거쳐 들어간다
public interface StockEventAnalysisRepository extends JpaRepository<StockEventAnalysis, Long> {

    Optional<StockEventAnalysis> findByTickerAndEventDate(String ticker, LocalDate eventDate);

    /**
     * PENDING 분석 행을 넣고, 같은 (ticker, event_date)가 이미 있으면 아무것도 바꾸지 않는다(MySQL 업서트, A4 결정 E-5).
     * 동시 생성(일일 배치 · 연동 직후 소급)이 겹쳐도 1행만 생기고 예외가 나지 않아 호출자 트랜잭션이 rollback-only가 되지 않는다.
     * native라 BaseTimeEntity 감사 필드 · PENDING · 근거 0건 · 요약 시도 0회를 직접 넣는다(Hibernate DDL에는 DB 기본값이 없음).
     * 시각은 JVM(Asia/Seoul) 값을 넘긴다 — DB NOW()는 서버 시간대를 따른다. 넣은 뒤 findByTickerAndEventDate로 다시 읽는다
     */
    @Modifying
    @Query(value = """
            INSERT INTO stock_event_analyses (ticker, stock_name, event_date, change_rate, evidence_count, summary_attempts,
                                              analysis_status, created_at, updated_at)
            VALUES (:ticker, :stockName, :eventDate, :changeRate, 0, 0, 'PENDING', :now, :now)
            ON DUPLICATE KEY UPDATE id = id""", nativeQuery = true)
    int insertPendingIfAbsent(@Param("ticker") String ticker, @Param("stockName") String stockName,
                              @Param("eventDate") LocalDate eventDate, @Param("changeRate") BigDecimal changeRate,
                              @Param("now") LocalDateTime now);

    /**
     * 재시도 대상 (Q-6, ANL-7) — 상태 · created_at ≥ since, |변동률| 큰 순 → created_at 오래된 순 → id. 인덱스 (analysis_status, created_at)로
     * 범위를 좁힌 뒤 정렬한다(ABS 정렬은 인덱스를 쓰지 못하지만 창 안 행 수가 작다). created_at은 업서트로 바뀌지 않는다
     */
    @Query("""
            select a from StockEventAnalysis a
            where a.analysisStatus = :status and a.createdAt >= :since
            order by abs(a.changeRate) desc, a.createdAt, a.id""")
    List<StockEventAnalysis> findRetryTargets(@Param("status") AnalysisStatus status, @Param("since") LocalDateTime since, Limit limit);

    /**
     * 그날 분석 (작업 14 BAT-1) — 이벤트 날짜 · 상태가 같은 분석 전체. 정렬은 호출자가 AnalysisPriority.ORDER로 한다.
     * UNIQUE (ticker, event_date)의 event_date 쪽이라 하루 행 수는 그날 감지된 종목 수만큼이다
     */
    List<StockEventAnalysis> findAllByEventDateAndAnalysisStatus(LocalDate eventDate, AnalysisStatus analysisStatus);

    /**
     * 수집 만료 (작업 2, FR-CA-14) — 재시도 창(created_at ≥ since) 밖의 PENDING을 한 번에 FAILED로 종결한다. findRetryTargets와 같은 since를
     * 쓰면 두 조건이 정확히 나뉜다(창 안 = 재시도, 창 밖 = 만료). 요약을 시도하지 않았으므로 summary_attempts는 그대로(0) — 엔티티
     * expireCollection()과 같은 규칙. 벌크 UPDATE라 @LastModifiedDate를 거치지 않아 updated_at을 직접 넣는다. 반환 = 만료한 행 수.
     * 호출자 트랜잭션 안에서 부른다
     */
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update StockEventAnalysis a set a.analysisStatus = com.project.assetory.analysis.domain.AnalysisStatus.FAILED, a.updatedAt = :now
            where a.analysisStatus = com.project.assetory.analysis.domain.AnalysisStatus.PENDING and a.createdAt < :since""")
    int expirePendingCreatedBefore(@Param("since") LocalDateTime since, @Param("now") LocalDateTime now);

    /**
     * 요약 대상 (작업 7, AI-5) — created_at ≥ since이면서 COLLECTING(요약 대기) 또는 FAILED이고 1 ≤ 시도 횟수 < 상한(요약 재시도,
     * StockEventAnalysis.isSummaryRetryable과 같은 조건). 시도 0회 FAILED(수집 만료) · 상한 도달은 제외. 정렬은 AnalysisPriority와 같다
     * (|변동률| 큰 순 → created_at → id). 창 밖 COLLECTING은 expireCollectingCreatedBefore가 같은 since로 종결한다
     */
    @Query("""
            select a from StockEventAnalysis a
            where a.createdAt >= :since
              and (a.analysisStatus = com.project.assetory.analysis.domain.AnalysisStatus.COLLECTING
                   or (a.analysisStatus = com.project.assetory.analysis.domain.AnalysisStatus.FAILED
                       and a.summaryAttempts >= 1 and a.summaryAttempts < :maxAttempts))
            order by abs(a.changeRate) desc, a.createdAt, a.id""")
    List<StockEventAnalysis> findSummaryTargets(@Param("since") LocalDateTime since, @Param("maxAttempts") int maxAttempts, Limit limit);

    /**
     * 요약 대기 만료 (작업 7 D3) — 재시도 창(created_at ≥ since) 밖의 COLLECTING을 SUMMARY_SKIPPED로 한 번에 종결한다.
     * 키 없음 · Redis 장애 · 락 경합으로 창 안에 요약하지 못한 분석이 COLLECTING으로 영구히 남지 않게 한다. findSummaryTargets와 같은 since를
     * 쓰면 두 조건이 정확히 나뉜다(창 안 = 요약 대상, 창 밖 = 만료). 시도 횟수 · 요약은 건드리지 않는다. 벌크 UPDATE라 updated_at을 직접 넣는다
     * (expirePendingCreatedBefore와 같은 방식). 반환 = 만료한 행 수. 호출자 트랜잭션 안에서 부른다
     */
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update StockEventAnalysis a set a.analysisStatus = com.project.assetory.analysis.domain.AnalysisStatus.SUMMARY_SKIPPED,
                a.updatedAt = :now
            where a.analysisStatus = com.project.assetory.analysis.domain.AnalysisStatus.COLLECTING and a.createdAt < :since""")
    int expireCollectingCreatedBefore(@Param("since") LocalDateTime since, @Param("now") LocalDateTime now);

    /**
     * 공유 락 읽기 (Q-8 d) — MySQL FOR SHARE. REPEATABLE READ의 스냅샷이 아니라 최신 커밋 상태를 읽고, 호출자 트랜잭션이 끝날 때까지
     * 행에 공유 락을 잡는다. 그동안 다른 트랜잭션의 상태 UPDATE(예: 요약 완료 ANALYZED)는 이 트랜잭션이 커밋할 때까지 기다린다
     */
    @Lock(LockModeType.PESSIMISTIC_READ)
    @Query("select a from StockEventAnalysis a where a.ticker = :ticker and a.eventDate = :eventDate")
    Optional<StockEventAnalysis> findForShareByTickerAndEventDate(@Param("ticker") String ticker,
                                                                  @Param("eventDate") LocalDate eventDate);

    /**
     * 있으면 그대로 재사용(값 · 상태 불변), 없으면 PENDING 업서트 뒤 다시 읽는다 (A4 결정 E-5) — 실시간 감지(A4) · 소급(A5) 공용.
     * 업서트 · 공유 락이 있어 호출자 트랜잭션 안에서 불러야 한다.
     * 공유 락으로 읽는 이유 (Q-8 d): 이 분석으로 만드는 사용자 이벤트의 summary_provided가 최신 상태(ANALYZED)로 정해지고,
     * 그 사이 요약이 끝나도 요약 서비스(AI-5)의 ANALYZED UPDATE가 이 트랜잭션 커밋을 기다린다 → AI-5는 ANALYZED UPDATE 뒤
     * 같은 트랜잭션에서 UserMarketEventRepository.markSummaryProvided를 불러 이 이벤트까지 true로 만든다(순서를 바꾸지 않는다)
     */
    default StockEventAnalysis findOrCreatePending(String ticker, String stockName, LocalDate eventDate, BigDecimal changeRate) {
        return findForShareByTickerAndEventDate(ticker, eventDate).orElseGet(() -> {
            insertPendingIfAbsent(ticker, stockName, eventDate, changeRate, LocalDateTime.now());
            return findForShareByTickerAndEventDate(ticker, eventDate).orElseThrow();
        });
    }
}
