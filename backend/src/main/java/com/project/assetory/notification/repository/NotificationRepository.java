package com.project.assetory.notification.repository;

import com.project.assetory.notification.domain.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// 소유자 기준 조회만 둔다 (AGENTS 9장) — 알림 센터 조회 · 읽음 처리는 Phase 3
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findAllByUserIdOrderByIdDesc(Long userId);
}
