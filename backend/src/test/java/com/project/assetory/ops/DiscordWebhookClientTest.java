package com.project.assetory.ops;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.project.assetory.ops.config.OpsAlertProperties;
import com.project.assetory.ops.discord.DiscordWebhookClient;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 디스코드 웹훅 전송 (작업 14 Phase 5, D11) — 가짜 웹훅 서버(JDK HttpServer, 테스트 전용). URL · 응답은 모두 더미 값이다
 */
@ExtendWith(OutputCaptureExtension.class)
class DiscordWebhookClientTest {

    private static final String PATH = "/api/webhooks/0000/fake-only-token";

    private HttpServer server;
    private final List<String> bodies = new CopyOnWriteArrayList<>();
    private final List<String> contentTypes = new CopyOnWriteArrayList<>();
    private final AtomicInteger status = new AtomicInteger(204);
    private volatile long delayMs = 0;

    @BeforeEach
    void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext(PATH, exchange -> {
            bodies.add(new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
            contentTypes.add(exchange.getRequestHeaders().getFirst("Content-Type"));
            try {
                Thread.sleep(delayMs);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            exchange.sendResponseHeaders(status.get(), -1);
            exchange.close();
        });
        server.start();
    }

    @AfterEach
    void stop() {
        server.stop(0);
    }

    private String url() {
        return "http://127.0.0.1:" + server.getAddress().getPort() + PATH;
    }

    private DiscordWebhookClient client(String url, Duration readTimeout) {
        return new DiscordWebhookClient(new OpsAlertProperties.Discord(url, Duration.ofSeconds(1), readTimeout));
    }

    @Test
    @DisplayName("1. URL이 비어 있으면 꺼짐 — 요청 0회")
    void blankUrl() {
        DiscordWebhookClient client = client("", Duration.ofSeconds(1));

        assertThat(client.isEnabled()).isFalse();
        assertThat(client.send("x")).isFalse();
        assertThat(client("  ", Duration.ofSeconds(1)).isEnabled()).isFalse();
        assertThat(bodies).isEmpty();
    }

    @Test
    @DisplayName("2. JSON {content} 로 보낸다 — 따옴표 · 줄바꿈도 그대로, 멘션은 막는다(allowed_mentions 비움)")
    void postsJson() throws Exception {
        boolean sent = client(url(), Duration.ofSeconds(1)).send("[Assetory 운영] \"배치\"\n실패");

        assertThat(sent).isTrue();
        assertThat(contentTypes.get(0)).startsWith("application/json");
        JsonNode body = new ObjectMapper().readTree(bodies.get(0));
        assertThat(body.get("content").asText()).isEqualTo("[Assetory 운영] \"배치\"\n실패");
        assertThat(body.get("allowed_mentions").get("parse")).isEmpty();
    }

    @Test
    @ExtendWith(OutputCaptureExtension.class)
    @DisplayName("3. 서버 오류(500)는 false — 예외 없음, 로그에 URL(토큰)을 남기지 않는다")
    void serverError(CapturedOutput output) {
        status.set(500);

        assertThat(client(url(), Duration.ofSeconds(1)).send("x")).isFalse();

        assertThat(output.getOut()).contains("[OpsAlert] 디스코드 전송 실패").doesNotContain("fake-only-token");
    }

    @Test
    @DisplayName("4. 타임아웃이면 false — 읽기 타임아웃 안에 돌아온다")
    void timeout() {
        delayMs = 2_000;
        long start = System.nanoTime();

        boolean sent = client(url(), Duration.ofMillis(300)).send("x");

        assertThat(sent).isFalse();
        assertThat(Duration.ofNanos(System.nanoTime() - start)).isLessThan(Duration.ofMillis(1_800));
    }

    @Test
    @DisplayName("5. 연결할 수 없는 주소도 false — 예외 없음")
    void unreachable() {
        server.stop(0);

        assertThat(client(url(), Duration.ofMillis(300)).send("x")).isFalse();
    }
}
