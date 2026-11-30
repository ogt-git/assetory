package com.project.assetory.notification.controller;

import com.project.assetory.global.response.ApiResponse;
import com.project.assetory.notification.dto.MissedEventResponse;
import com.project.assetory.notification.dto.NotificationReadAllResponse;
import com.project.assetory.notification.dto.NotificationResponse;
import com.project.assetory.notification.dto.NotificationUnreadCountResponse;
import com.project.assetory.notification.service.NotificationQueryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "알림")
@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationQueryService notificationQueryService;

    @Operation(summary = "알림 목록 (S-08)", description = "최근 30일, 최신순, 최대 100건(설정값). 페이지는 나누지 않는다")
    @GetMapping
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> list(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(notificationQueryService.list(userId(authentication))));
    }

    @Operation(summary = "읽지 않은 알림 개수", description = "하단 탭 · 대시보드 표시용. 목록과 같은 기간(최근 30일)")
    @GetMapping("/unread-count")
    public ResponseEntity<ApiResponse<NotificationUnreadCountResponse>> unreadCount(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(notificationQueryService.unreadCount(userId(authentication))));
    }

    @Operation(summary = "알림 1건 읽음", description = "이미 읽은 알림은 처음 읽은 시각을 유지한다. 남의 알림 · 없는 알림은 404")
    @PatchMapping("/{id}/read")
    public ResponseEntity<ApiResponse<NotificationResponse>> read(Authentication authentication,
                                                                  @Parameter(description = "알림 id") @PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(notificationQueryService.read(userId(authentication), id)));
    }

    @Operation(summary = "알림 전체 읽음", description = "내 안 읽은 알림을 모두 읽음으로 바꾸고 바꾼 건수를 돌려준다")
    @PatchMapping("/read-all")
    public ResponseEntity<ApiResponse<NotificationReadAllResponse>> readAll(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(notificationQueryService.readAll(userId(authentication))));
    }

    @Operation(summary = "놓친 이벤트 (변화 카드)",
            description = "안 읽은 개별 알림의 이벤트 중 최근 기록 날짜 2개(PARTIAL · FAILED 날 포함) 안의 것. 기록이 1개면 그 날짜부터, "
                    + "없으면 빈 목록(UC-04 7a1). 묶음 알림은 포함하지 않는다")
    @GetMapping("/missed-events")
    public ResponseEntity<ApiResponse<List<MissedEventResponse>>> missedEvents(Authentication authentication) {
        return ResponseEntity.ok(ApiResponse.success(notificationQueryService.missedEvents(userId(authentication))));
    }

    private static Long userId(Authentication authentication) {
        return (Long) authentication.getPrincipal();
    }
}
