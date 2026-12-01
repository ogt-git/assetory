package com.project.assetory.notification.repository;

import com.project.assetory.notification.domain.Notification;
import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

// 소유자 기준 조회만 둔다 (AGENTS 9장) — 읽음 처리는 findByIdAndUserId, findById 후 비교하지 않는다
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findAllByUserIdOrderByIdDesc(Long userId);

    // 알림 센터 (D9) — created_at ≥ since, 최신순 최대 limit건. 인덱스 (user_id, created_at)
    List<Notification> findAllByUserIdAndCreatedAtGreaterThanEqualOrderByCreatedAtDescIdDesc(Long userId, LocalDateTime since,
                                                                                            Limit limit);

    // 읽지 않은 개수 — 목록과 같은 기간
    long countByUserIdAndReadAtIsNullAndCreatedAtGreaterThanEqual(Long userId, LocalDateTime since);

    Optional<Notification> findByIdAndUserId(Long id, Long userId);

    /**
     * 전체 읽음 — 내 안 읽은 알림만(기간 무관). 벌크 UPDATE라 updated_at을 직접 넣는다. 반환 = 바꾼 건수
     */
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            update Notification n set n.readAt = :now, n.updatedAt = :now
            where n.user.id = :userId and n.readAt is null""")
    int markAllRead(@Param("userId") Long userId, @Param("now") LocalDateTime now);

    /**
     * 놓친 이벤트 (D8, UC-04 7a1) — 안 읽은 개별 알림(감지 기록 → 사용자 이벤트 → 공유 분석) 중 이벤트 날짜 ≥ from, created_at ≥ since.
     * 묶음 · 감지 기록 없는 알림은 사용자 이벤트로 이어지지 않아 제외된다. 최신 날짜 → 알림 id 역순
     */
    @Query("""
            select new com.project.assetory.notification.repository.MissedEventRow(
                n.id, a.ticker, a.stockName, e.eventDate, e.direction, a.changeRate, e.changeAmount)
            from Notification n join n.detectionEvent d join d.userMarketEvent e join e.analysis a
            where n.user.id = :userId and n.readAt is null and n.bundle = false
              and e.eventDate >= :from and n.createdAt >= :since
            order by e.eventDate desc, n.id desc""")
    List<MissedEventRow> findMissedEvents(@Param("userId") Long userId, @Param("from") LocalDate from,
                                          @Param("since") LocalDateTime since);
}
