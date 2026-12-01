package com.project.assetory.ops.discord;

import com.project.assetory.ops.config.OpsAlertProperties;
import com.project.assetory.ops.service.OpsAlertSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

/**
 * 디스코드 웹훅 전송 (작업 14 Phase 5, 05 §3.4) — 기존 RestClient, 새 라이브러리 없음. POST {content, allowed_mentions: {parse: []}}.
 * URL이 비면 꺼짐. 실패 · 타임아웃 · 연결 오류는 예외 없이 false. 로그에 웹훅 URL(토큰 포함) · 응답 본문 · 예외 메시지를 남기지 않는다
 */
@Slf4j
public class DiscordWebhookClient implements OpsAlertSender {

    private final String webhookUrl;
    private final RestClient restClient;

    public DiscordWebhookClient(OpsAlertProperties.Discord properties) {
        this.webhookUrl = properties.webhookUrl() == null ? "" : properties.webhookUrl().trim();
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(properties.connectTimeout());
        factory.setReadTimeout(properties.readTimeout());
        this.restClient = RestClient.builder().requestFactory(factory).build();
    }

    @Override
    public boolean isEnabled() {
        return !webhookUrl.isEmpty();
    }

    @Override
    public boolean send(String content) {
        if (!isEnabled()) {
            return false;
        }
        try {
            restClient.post()
                    .uri(webhookUrl)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("content", content, "allowed_mentions", Map.of("parse", List.of())))
                    .retrieve()
                    .toBodilessEntity();
            return true;
        } catch (RuntimeException e) {
            log.warn("[OpsAlert] 디스코드 전송 실패 error={}", e.getClass().getSimpleName());
            return false;
        }
    }
}
