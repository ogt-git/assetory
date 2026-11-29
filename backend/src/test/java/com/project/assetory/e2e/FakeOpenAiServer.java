package com.project.assetory.e2e;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 가짜 OpenAI Chat Completions 서버 — 테스트 · fake 프로필 전용(FAKE-1). 실제 OpenAiApiClient를 HTTP 수준에서 그대로 거치게 한다.
 * 응답 형식은 클라이언트 픽스처(src/test/resources/openai/chat-success.json)와 같은 문서 기준 가정이다(실응답 미대조 — 작업 6에서 대조).
 * - POST /v1/chat/completions: Authorization: Bearer가 등록한 더미 키와 다르면 401(invalid_api_key)
 * - 요청 형식(model · system/user 메시지 · max_completion_tokens)이 없으면 400 — 클라이언트 요청 형식이 바뀌면 여기서 드러난다
 * - 응답은 종목별 등록(D1): 문장 또는 실패 모드. user 메시지에서 가장 먼저 나오는 등록 종목명, 위치가 같으면 긴 이름(D2).
 *   등록이 없으면 전역 기본 모드, NORMAL이면 기본 문장(D3 — 숫자 · 날짜 관계 단정 없음)
 * - 자체 스레드 풀(D5) — JDK HttpServer 기본은 디스패치 스레드 하나라 SLOW 요청이 다른 요청 · 종료를 막는다. stop()이 대기 중인 요청을 끊는다
 * 프롬프트 · 응답 본문을 로그에 남기지 않는다(클라이언트와 같은 규칙). 문장 · 키는 모두 테스트 전용 더미 값이다
 */
public final class FakeOpenAiServer {

    public enum Mode { NORMAL, UNAUTHORIZED, SERVER_ERROR, SLOW }

    /** 등록이 없을 때 NORMAL 응답 — 출력 검사기를 항상 통과한다(숫자 · 날짜 관계 단정 · 금지 표현 없음) */
    public static final String DEFAULT_SUMMARY = "주가가 움직인 날 앞뒤로 접수된 공시가 있었습니다.";

    private record Behavior(Mode mode, String text, Duration delay) {}

    private static final ObjectMapper JSON = new ObjectMapper();

    private final HttpServer server;
    private final ExecutorService executor;
    private final String apiKey;
    private final Map<String, Behavior> byStock = new ConcurrentHashMap<>();
    private final Map<String, AtomicInteger> requestsByStock = new ConcurrentHashMap<>();
    private final AtomicInteger requests = new AtomicInteger();
    private volatile Behavior defaultBehavior = new Behavior(Mode.NORMAL, DEFAULT_SUMMARY, Duration.ZERO);

    public FakeOpenAiServer(String apiKey) {
        this.apiKey = apiKey;
        this.executor = Executors.newCachedThreadPool(r -> {
            Thread t = new Thread(r, "fake-openai");
            t.setDaemon(true);
            return t;
        });
        try {
            this.server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
        server.setExecutor(executor);
        server.createContext("/v1/chat/completions", this::chat);
        server.start();
    }

    /** assetory.ai.openai.base-url에 넣을 주소 — 클라이언트가 뒤에 /chat/completions를 붙인다 */
    public String baseUrl() {
        return FakeHttp.origin(server) + "/v1";
    }

    public void stop() {
        server.stop(0);
        executor.shutdownNow();
    }

    // ---------- 시나리오 설정 ----------

    public void reset() {
        byStock.clear();
        requestsByStock.clear();
        requests.set(0);
        defaultBehavior = new Behavior(Mode.NORMAL, DEFAULT_SUMMARY, Duration.ZERO);
    }

    /** 이 종목 요약 요청에 돌려줄 문장 — 금지 표현 문장을 등록하면 출력 검사 탈락(FAILED) 시나리오가 된다 */
    public void respond(String stockName, String text) {
        byStock.put(stockName, new Behavior(Mode.NORMAL, text, Duration.ZERO));
    }

    /** 이 종목 요청을 실패시킨다 — UNAUTHORIZED(401) · SERVER_ERROR(500). SLOW는 slow(...)로 */
    public void fail(String stockName, Mode mode) {
        if (mode == Mode.NORMAL || mode == Mode.SLOW) {
            throw new IllegalArgumentException("실패 모드만: UNAUTHORIZED · SERVER_ERROR");
        }
        byStock.put(stockName, new Behavior(mode, null, Duration.ZERO));
    }

    /** 이 종목 요청을 delay만큼 늦게 기본 문장으로 응답한다 — 클라이언트 읽기 타임아웃보다 길면 NETWORK_ERROR */
    public void slow(String stockName, Duration delay) {
        byStock.put(stockName, new Behavior(Mode.SLOW, DEFAULT_SUMMARY, delay));
    }

    /** 등록이 없는 종목에 쓸 모드 — SLOW면 delay, 그 밖에는 delay 무시 */
    public void defaultMode(Mode mode, Duration delay) {
        defaultBehavior = new Behavior(mode, DEFAULT_SUMMARY, mode == Mode.SLOW ? delay : Duration.ZERO);
    }

    public int requests() {
        return requests.get();
    }

    /** 그 종목으로 매칭된 요청 수 — 요약 시도 1회 = HTTP 호출 1회 확인용(클라이언트는 내부 재시도 없음) */
    public int requests(String stockName) {
        AtomicInteger n = requestsByStock.get(stockName);
        return n == null ? 0 : n.get();
    }

    // ---------- 핸들러 ----------

    private void chat(HttpExchange exchange) throws IOException {
        try {
            requests.incrementAndGet();
            if (!"POST".equals(exchange.getRequestMethod())) {
                error(exchange, 405, "invalid_request_error", null);
                return;
            }
            if (!("Bearer " + apiKey).equals(exchange.getRequestHeaders().getFirst("Authorization"))) {
                error(exchange, 401, "invalid_request_error", "invalid_api_key");
                return;
            }
            String user = userMessage(exchange.getRequestBody());
            if (user == null) {
                error(exchange, 400, "invalid_request_error", null);
                return;
            }
            String stock = match(user);
            if (stock != null) {
                requestsByStock.computeIfAbsent(stock, k -> new AtomicInteger()).incrementAndGet();
            }
            Behavior behavior = stock == null ? defaultBehavior : byStock.get(stock);
            switch (behavior.mode()) {
                case UNAUTHORIZED -> error(exchange, 401, "invalid_request_error", "invalid_api_key");
                case SERVER_ERROR -> error(exchange, 500, "server_error", null);
                case SLOW -> {
                    try {
                        Thread.sleep(behavior.delay().toMillis());
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                    success(exchange, behavior.text(), user);
                }
                case NORMAL -> success(exchange, behavior.text(), user);
            }
        } finally {
            exchange.close();
        }
    }

    // 요청 형식 확인 — model · max_completion_tokens · [system, user] 메시지. 어긋나면 null(→ 400)
    private static String userMessage(InputStream body) {
        try {
            JsonNode root = JSON.readTree(body);
            JsonNode messages = root.path("messages");
            boolean valid = root.path("model").isTextual() && !root.path("model").asText().isBlank()
                    && root.path("max_completion_tokens").isInt()
                    && messages.isArray() && messages.size() == 2
                    && "system".equals(messages.get(0).path("role").asText()) && messages.get(0).path("content").isTextual()
                    && "user".equals(messages.get(1).path("role").asText()) && messages.get(1).path("content").isTextual();
            return valid ? messages.get(1).path("content").asText() : null;
        } catch (IOException e) {
            return null;
        }
    }

    // 메시지에서 가장 먼저 나오는 등록 종목명, 위치가 같으면 긴 이름(D2) — 줄 형식을 파싱하지 않는다
    private String match(String user) {
        String best = null;
        int bestIndex = Integer.MAX_VALUE;
        for (String name : byStock.keySet()) {
            int index = user.indexOf(name);
            if (index < 0) {
                continue;
            }
            if (index < bestIndex || (index == bestIndex && name.length() > best.length())) {
                best = name;
                bestIndex = index;
            }
        }
        return best;
    }

    private static void success(HttpExchange exchange, String text, String user) throws IOException {
        FakeHttp.sendJson(exchange, 200, """
                {"id":"chatcmpl-fake","object":"chat.completion","created":1763300000,"model":"fake-only-model",\
                "choices":[{"index":0,"message":{"role":"assistant","content":%s,"refusal":null},"finish_reason":"stop"}],\
                "usage":{"prompt_tokens":%d,"completion_tokens":%d,"total_tokens":%d}}"""
                .formatted(FakeHttp.json(text), user.length(), text.length(), user.length() + text.length()));
    }

    private static void error(HttpExchange exchange, int status, String type, String code) throws IOException {
        FakeHttp.sendJson(exchange, status, """
                {"error":{"message":"테스트 전용 오류","type":"%s","param":null,"code":%s}}"""
                .formatted(type, code == null ? "null" : FakeHttp.json(code)));
    }
}
