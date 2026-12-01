package com.project.assetory.ops;

import com.project.assetory.ops.config.OpsAlertProperties;
import com.project.assetory.ops.service.OpsAlertSender;
import com.project.assetory.ops.service.OpsAlertService;
import com.project.assetory.ops.service.OpsAlertType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;

/**
 * 운영 알림 (작업 14 Phase 5, D11) — 억제(메모리) · 연속 실패 판정 · 꺼짐 · 실패 격리 · 메시지 내용. 스프링 없음, 전송은 기록용 가짜
 */
class OpsAlertServiceTest {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");

    /** 테스트 전용 — 보낸 메시지를 모은다. fail이면 예외를 던진다 */
    static final class RecordingSender implements OpsAlertSender {
        final List<String> sent = new ArrayList<>();
        boolean enabled = true;
        boolean fail = false;

        @Override
        public boolean isEnabled() {
            return enabled;
        }

        @Override
        public boolean send(String content) {
            if (fail) {
                throw new IllegalStateException("테스트 — 전송 실패");
            }
            sent.add(content);
            return true;
        }
    }

    /** 바꿀 수 있는 시계 */
    static final class MutableClock extends Clock {
        Instant now = Instant.parse("2026-12-01T07:00:00Z");

        @Override
        public ZoneId getZone() {
            return KST;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return this;
        }

        @Override
        public Instant instant() {
            return now;
        }
    }

    private final RecordingSender sender = new RecordingSender();
    private final MutableClock clock = new MutableClock();
    private final OpsAlertService service = new OpsAlertService(sender,
            new OpsAlertProperties(new OpsAlertProperties.Discord("", Duration.ofSeconds(3), Duration.ofSeconds(5)),
                    Duration.ofHours(1), 3), clock);

    @Test
    @DisplayName("1. 전송이 꺼져 있으면(웹훅 URL 없음) 보내지 않는다 — 예외 없음")
    void disabled() {
        sender.enabled = false;

        assertThatCode(() -> service.alert(OpsAlertType.BATCH_FAILED, "거래일 판정 불가 — 실행 중단")).doesNotThrowAnyException();

        assertThat(sender.sent).isEmpty();
    }

    @Test
    @DisplayName("2. 메시지 = 유형 · 내용 · 시각(KST)만")
    void messageFormat() {
        service.alert(OpsAlertType.RETRY_STOPPED, "요약 중단 errorType=AUTH");

        assertThat(sender.sent).containsExactly("[Assetory 운영] 요약 실행 중단 — 요약 중단 errorType=AUTH (2026-12-01 16:00 KST)");
    }

    @Test
    @DisplayName("3. 같은 종류는 억제 시간(1시간) 안에 1번만 — 다른 종류 · 다른 소스는 따로, 시간이 지나면 다시 보낸다(경계 포함)")
    void suppression() {
        service.alert(OpsAlertType.BATCH_FAILED, "a");
        clock.now = clock.now.plus(Duration.ofMinutes(59));
        service.alert(OpsAlertType.BATCH_FAILED, "b");
        service.alert(OpsAlertType.LLM_BUDGET_EXHAUSTED, "c");
        service.alert(OpsAlertType.EXTERNAL_API_DOWN, "DART", "d");
        service.alert(OpsAlertType.EXTERNAL_API_DOWN, "NEWS", "e");
        service.alert(OpsAlertType.EXTERNAL_API_DOWN, "DART", "f");
        assertThat(sender.sent).hasSize(4);

        clock.now = clock.now.plus(Duration.ofMinutes(1));
        service.alert(OpsAlertType.BATCH_FAILED, "g");

        assertThat(sender.sent).hasSize(5);
        assertThat(sender.sent.get(4)).contains("— g");
    }

    @Test
    @DisplayName("4. 전송이 예외를 던져도 호출한 쪽을 멈추지 않는다 — 실패는 억제 기록을 남기지 않아 다음 번에 다시 시도")
    void sendFailureIsolated() {
        sender.fail = true;
        assertThatCode(() -> service.alert(OpsAlertType.BATCH_FAILED, "a")).doesNotThrowAnyException();

        sender.fail = false;
        service.alert(OpsAlertType.BATCH_FAILED, "b");

        assertThat(sender.sent).hasSize(1);
    }

    @Test
    @DisplayName("5. 외부 API 장애 — 같은 소스가 3회 실행 연속 실패하면 1번 보낸다, 성공하면 다시 센다, 판정 없음(null)은 세지 않는다")
    void consecutiveFailures() {
        service.recordSourceRun("DART", true);
        service.recordSourceRun("DART", true);
        service.recordSourceRun("NEWS", true);
        service.recordSourceRun("DART", null);
        assertThat(sender.sent).isEmpty();

        service.recordSourceRun("DART", true);
        assertThat(sender.sent).hasSize(1);
        assertThat(sender.sent.get(0)).startsWith("[Assetory 운영] 외부 API 장애 — DART 수집 오류 3회 실행 연속");

        service.recordSourceRun("NEWS", false);
        service.recordSourceRun("NEWS", true);
        service.recordSourceRun("NEWS", true);
        assertThat(sender.sent).hasSize(1);
    }

    @Test
    @DisplayName("6. 시계 시간대와 관계없이 메시지 시각은 KST")
    void kstTime() {
        OpsAlertService utc = new OpsAlertService(sender,
                new OpsAlertProperties(new OpsAlertProperties.Discord("", Duration.ofSeconds(3), Duration.ofSeconds(5)),
                        Duration.ofHours(1), 3), Clock.fixed(Instant.parse("2026-12-01T07:00:00Z"), ZoneOffset.UTC));

        utc.alert(OpsAlertType.BATCH_FAILED, "x");

        assertThat(sender.sent.get(0)).endsWith("(2026-12-01 16:00 KST)");
    }
}
