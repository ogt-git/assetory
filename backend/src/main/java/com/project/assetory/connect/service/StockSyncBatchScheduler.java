package com.project.assetory.connect.service;

import com.project.assetory.ops.service.OpsAlertService;
import com.project.assetory.ops.service.OpsAlertType;
import com.project.assetory.snapshot.service.DailyAssetBatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

// 일일 자산 기록 배치 트리거 — assetory.sync.batch.enabled=true일 때만 등록된다 (기본 비활성)
// 기본 cron은 영업일 16:00 (04 배치 일정). 휴장일 판정은 배치 안에서 한다(MON-FRI는 주말 호출만 줄인다)
// CODEF 동기화는 일일 배치 안에서 계정마다 함께 돈다 (이식했던 단독 동기화 배치는 일일 배치로 대체해 삭제 — port-record §2)
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(name = "assetory.sync.batch.enabled", havingValue = "true")
public class StockSyncBatchScheduler {

    private final DailyAssetBatchService dailyAssetBatchService;
    private final OpsAlertService opsAlertService;

    @Scheduled(cron = "${assetory.sync.batch.cron:0 0 16 * * MON-FRI}", zone = "Asia/Seoul")
    public void run() {
        try {
            dailyAssetBatchService.run();
        } catch (RuntimeException e) {
            // 예상 밖 예외 — 운영 알림(작업 14 Phase 5) 후 그대로 던진다(스케줄러 오류 로그 · 기존 동작 유지). 메시지는 예외 종류만
            opsAlertService.alert(OpsAlertType.BATCH_FAILED, "예상 밖 예외 " + e.getClass().getSimpleName());
            throw e;
        }
    }

    // 장 마감 지연일(수능일) 전용 — 지연일이 아니면 배치 안에서 바로 끝나고, 지연일에는 16:00 실행이 바로 건너뛴다 → 스레드 풀(3)에서도 16:00 실행과 겹치지 않는다
    @Scheduled(cron = "${assetory.sync.batch.late-close-cron:0 50 16 * * MON-FRI}", zone = "Asia/Seoul")
    public void runLateClose() {
        try {
            dailyAssetBatchService.runLateClose();
        } catch (RuntimeException e) {
            opsAlertService.alert(OpsAlertType.BATCH_FAILED, "지연 실행 예상 밖 예외 " + e.getClass().getSimpleName());
            throw e;
        }
    }
}
