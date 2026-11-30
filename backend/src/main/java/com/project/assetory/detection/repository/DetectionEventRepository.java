package com.project.assetory.detection.repository;

import com.project.assetory.detection.domain.DetectionEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

// 소유자 기준 조회만 둔다 (AGENTS 9장) — 키는 사용자마다 따로 유일하다
public interface DetectionEventRepository extends JpaRepository<DetectionEvent, Long> {

    boolean existsByUserIdAndEventKey(Long userId, String eventKey);

    Optional<DetectionEvent> findByUserIdAndEventKey(Long userId, String eventKey);

    // 알림 생성 (작업 14 D2 · D6) — 사용자 이벤트에 연결된 감지 기록(감지 시각 · 알림 연결). 소급 이벤트는 감지 기록이 없다
    List<DetectionEvent> findAllByUserMarketEventIdIn(Collection<Long> userMarketEventIds);
}
