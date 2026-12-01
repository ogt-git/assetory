package com.project.assetory.ops.service;

import com.project.assetory.ops.config.OpsAlertProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 개발자 운영 알림 (작업 14 Phase 5, D11) — 사용자 채널이 아니다(AGENTS 5-B). 호출한 쪽을 절대 멈추지 않는다(예외를 밖으로 던지지 않음).
 * - 억제: 같은 종류(+ 소스)는 assetory.ops.suppress(기본 1시간) 안에 1번만. 상태는 메모리(단일 인스턴스, 재기동하면 초기화, 새 Redis 키 없음).
 *   전송에 실패하면 억제 기록을 남기지 않아 다음 번에 다시 시도한다
 * - 외부 API 장애: 같은 소스의 수집 오류가 재시도 실행 consecutive-failures회(기본 3) 연속이면 보낸다. 성공한 실행이 있으면 0으로
 * - 메시지: 유형 · 건수 · 단계 · 시각(KST)만. 사용자 식별 정보 · 키 · 외부 응답 원문 · 예외 메시지를 넣지 않는다(호출한 쪽이 그렇게 넘긴다)
 * - 로그: 종류 · 결과만(웹훅 URL · 메시지 내용 없음)
 */
@Slf4j
@Service
public class OpsAlertService {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final OpsAlertSender sender;
    private final OpsAlertProperties properties;
    private final Clock clock;
    private final Map<String, Instant> lastSent = new ConcurrentHashMap<>();
    private final Map<String, Integer> consecutive = new ConcurrentHashMap<>();

    public OpsAlertService(OpsAlertSender sender, OpsAlertProperties properties, Clock clock) {
        this.sender = sender;
        this.properties = properties;
        this.clock = clock;
    }

    public void alert(OpsAlertType type, String detail) {
        alert(type, null, detail);
    }

    /** @param source 억제를 나눌 하위 키(예: DART · NEWS) — 없으면 null */
    public void alert(OpsAlertType type, String source, String detail) {
        String key = source == null ? type.name() : type.name() + ":" + source;
        try {
            if (!sender.isEnabled()) {
                log.info("[OpsAlert] 꺼짐(웹훅 미설정) — 보내지 않음 type={} key={}", type, key);
                return;
            }
            Instant now = clock.instant();
            Instant last = lastSent.get(key);
            if (last != null && now.isBefore(last.plus(properties.suppress()))) {
                log.info("[OpsAlert] 억제 — 같은 종류를 최근에 보냄 type={} key={}", type, key);
                return;
            }
            String content = "[Assetory 운영] " + type.label() + " — " + detail + " (" + TIME.format(now.atZone(KST)) + " KST)";
            if (sender.send(content)) {
                lastSent.put(key, now);
                log.info("[OpsAlert] 보냄 type={} key={}", type, key);
            } else {
                log.warn("[OpsAlert] 보내지 못함 — 다음 번에 다시 시도 type={} key={}", type, key);
            }
        } catch (RuntimeException e) {
            log.warn("[OpsAlert] 운영 알림 처리 실패 — 무시하고 계속 type={} error={}", type, e.getClass().getSimpleName());
        }
    }

    /**
     * 재시도 실행 1회의 소스별 수집 결과 (외부 API 장애 판정)
     *
     * @param failed true = 이번 실행에서 그 소스가 실패만 했다, false = 한 번이라도 성공했다, null = 이번 실행에 그 소스를 부르지 않았다(세지 않음)
     */
    public void recordSourceRun(String source, Boolean failed) {
        if (failed == null) {
            return;
        }
        try {
            if (!failed) {
                consecutive.put(source, 0);
                return;
            }
            int count = consecutive.merge(source, 1, Integer::sum);
            if (count >= properties.consecutiveFailures()) {
                alert(OpsAlertType.EXTERNAL_API_DOWN, source, source + " 수집 오류 " + count + "회 실행 연속");
            }
        } catch (RuntimeException e) {
            log.warn("[OpsAlert] 연속 실패 기록 실패 — 무시하고 계속 source={} error={}", source, e.getClass().getSimpleName());
        }
    }
}
