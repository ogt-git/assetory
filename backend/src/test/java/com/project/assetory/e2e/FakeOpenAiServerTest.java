package com.project.assetory.e2e;

import com.project.assetory.ai.LlmPurpose;
import com.project.assetory.ai.exception.OpenAiApiException;
import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardProperties;
import com.project.assetory.ai.guard.OutputRule;
import com.project.assetory.ai.openai.OpenAiApiClient;
import com.project.assetory.ai.openai.OpenAiCompletion;
import com.project.assetory.ai.openai.OpenAiErrorType;
import com.project.assetory.ai.openai.OpenAiMetrics;
import com.project.assetory.ai.openai.OpenAiProperties;
import com.project.assetory.analysis.summary.CauseSummaryInput;
import com.project.assetory.analysis.summary.CauseSummaryPrompt;
import com.project.assetory.analysis.summary.CauseSummaryPromptBuilder;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.ConfigurationPropertySources;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;

/**
 * 가짜 OpenAI 서버 (FAKE-1) — 실제 OpenAiApiClient를 HTTP로 붙여 본다(스프링 컨텍스트 없음, 지연 모드는 짧은 타임아웃 클라이언트를 직접 만든다).
 * 종목명 · 공시 제목 · 요약 문장 · 키는 모두 테스트 전용 더미 값이다
 */
class FakeOpenAiServerTest {

    private static final String KEY = "fake-only-openai-test-key";
    private static final FakeOpenAiServer SERVER = new FakeOpenAiServer(KEY);
    private static final LocalDate D = LocalDate.of(2026, 11, 27);

    @AfterAll
    static void stopServer() {
        SERVER.stop();
    }

    @BeforeEach
    void reset() {
        SERVER.reset();
    }

    private static OpenAiApiClient client(String apiKey, Duration readTimeout) {
        OpenAiProperties properties = new OpenAiProperties(SERVER.baseUrl(), apiKey, "fake-only-model", 300, null,
                Duration.ofSeconds(2), readTimeout);
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(properties.connectTimeout());
        factory.setReadTimeout(properties.readTimeout());
        RestClient restClient = RestClient.builder().baseUrl(properties.baseUrl()).requestFactory(factory).build();
        return new OpenAiApiClient(restClient, properties, new OpenAiMetrics(new SimpleMeterRegistry()));
    }

    private static OpenAiApiClient client() {
        return client(KEY, Duration.ofSeconds(5));
    }

    private static OpenAiErrorType errorOf(Runnable call) {
        OpenAiApiException e = catchThrowableOfType(OpenAiApiException.class, call::run);
        assertThat(e).as("OpenAiApiException").isNotNull();
        return e.getErrorType();
    }

    private static String user(String stockName) {
        return "[종목] " + stockName + "\n[공시 목록] 1건 (날짜순)\n- 2026-11-27 | 같은 날 접수(시각 미제공) | \"더미 공시\"";
    }

    @Nested
    @DisplayName("정상 응답")
    class Normal {

        @Test
        @DisplayName("등록한 종목 → 등록 문장 · 토큰 수가 OpenAiCompletion으로 해석된다, 종목별 요청 수를 센다")
        void registered() {
            SERVER.respond("더미전자", "같은 날 \"더미 공시\" 공시가 있었습니다.");

            OpenAiCompletion completion = client().complete(LlmPurpose.CAUSE, "테스트 전용 지시문", user("더미전자"));

            assertThat(completion.text()).isEqualTo("같은 날 \"더미 공시\" 공시가 있었습니다.");
            assertThat(completion.promptTokens()).isPositive();
            assertThat(completion.completionTokens()).isPositive();
            assertThat(SERVER.requests("더미전자")).isEqualTo(1);
            assertThat(SERVER.requests()).isEqualTo(1);
        }

        @Test
        @DisplayName("등록이 없으면 기본 문장(D3)")
        void defaultSummary() {
            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("미등록종목")).text())
                    .isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);
        }

        @Test
        @DisplayName("reset — 등록 · 요청 수 · 기본 모드를 모두 지운다")
        void resetClears() {
            SERVER.respond("더미전자", "등록 문장입니다.");
            SERVER.defaultMode(FakeOpenAiServer.Mode.SERVER_ERROR, Duration.ZERO);
            client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자"));

            SERVER.reset();

            assertThat(SERVER.requests()).isZero();
            assertThat(SERVER.requests("더미전자")).isZero();
            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text())
                    .isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);
            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("미등록종목")).text())
                    .isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);
        }
    }

    @Nested
    @DisplayName("종목 매칭 (D2) — 가장 먼저 나오는 등록 종목명, 위치가 같으면 긴 이름")
    class Matching {

        @Test
        @DisplayName("앞부분이 같은 이름(더미전자 / 더미전자우) — 긴 이름이 이긴다")
        void prefixName() {
            SERVER.respond("더미전자", "본주 문장입니다.");
            SERVER.respond("더미전자우", "우선주 문장입니다.");

            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자우")).text()).isEqualTo("우선주 문장입니다.");
            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text()).isEqualTo("본주 문장입니다.");
        }

        @Test
        @DisplayName("공시 제목에 다른 등록 종목명이 나와도 먼저 나오는 종목(첫 줄)으로 고른다")
        void otherStockInTitle() {
            SERVER.respond("더미전자", "더미전자 문장입니다.");
            SERVER.respond("가나화학", "가나화학 문장입니다.");
            String message = "[종목] 가나화학\n[공시 목록] 1건 (날짜순)\n- 2026-11-27 | 같은 날 접수(시각 미제공) | \"더미전자 지분 취득\"";

            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", message).text()).isEqualTo("가나화학 문장입니다.");
            assertThat(SERVER.requests("가나화학")).isEqualTo(1);
            assertThat(SERVER.requests("더미전자")).isZero();
        }
    }

    @Nested
    @DisplayName("실패 모드 (D1) — 종목별")
    class Failures {

        @Test
        @DisplayName("키가 다르면 401 → AUTH(재시도 안 함)")
        void wrongKey() {
            OpenAiErrorType type = errorOf(() -> client("fake-only-other-key", Duration.ofSeconds(5))
                    .complete(LlmPurpose.CAUSE, "지시문", user("더미전자")));
            assertThat(type).isEqualTo(OpenAiErrorType.AUTH);
            assertThat(type.isRetryable()).isFalse();
        }

        @Test
        @DisplayName("UNAUTHORIZED 등록 → AUTH")
        void unauthorized() {
            SERVER.fail("더미전자", FakeOpenAiServer.Mode.UNAUTHORIZED);
            assertThat(errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")))).isEqualTo(OpenAiErrorType.AUTH);
        }

        @Test
        @DisplayName("SERVER_ERROR 등록 → 500 → SERVER_ERROR(재시도 대상), 서버 호출은 정확히 1회(클라이언트 내부 재시도 없음)")
        void serverError() {
            SERVER.fail("더미전자", FakeOpenAiServer.Mode.SERVER_ERROR);

            OpenAiErrorType type = errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")));

            assertThat(type).isEqualTo(OpenAiErrorType.SERVER_ERROR);
            assertThat(type.isRetryable()).isTrue();
            assertThat(SERVER.requests("더미전자")).isEqualTo(1);
            assertThat(SERVER.requests()).isEqualTo(1);
        }

        @Test
        @DisplayName("한 번에 섞기 — A 정상 · B 500 · C 지연이 같은 서버에서 동시에 동작한다(FAKE-3 데모 조건)")
        void mixedPerStock() {
            SERVER.respond("가종목", "가종목 문장입니다.");
            SERVER.fail("나종목", FakeOpenAiServer.Mode.SERVER_ERROR);
            SERVER.slow("다종목", Duration.ofSeconds(3));
            OpenAiApiClient shortTimeout = client(KEY, Duration.ofMillis(300));

            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("가종목")).text()).isEqualTo("가종목 문장입니다.");
            assertThat(errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("나종목")))).isEqualTo(OpenAiErrorType.SERVER_ERROR);
            assertThat(errorOf(() -> shortTimeout.complete(LlmPurpose.CAUSE, "지시문", user("다종목")))).isEqualTo(OpenAiErrorType.NETWORK_ERROR);
        }

        @Test
        @DisplayName("전역 기본 모드 — 등록이 없는 종목에만 적용된다")
        void defaultMode() {
            SERVER.respond("더미전자", "등록 문장입니다.");
            SERVER.defaultMode(FakeOpenAiServer.Mode.SERVER_ERROR, Duration.ZERO);

            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text()).isEqualTo("등록 문장입니다.");
            assertThat(errorOf(() -> client().complete(LlmPurpose.CAUSE, "지시문", user("미등록종목"))))
                    .isEqualTo(OpenAiErrorType.SERVER_ERROR);
        }
    }

    @Nested
    @DisplayName("지연 모드 (D5 · D6) — 자체 스레드 풀")
    class Slow {

        @Test
        @DisplayName("지연이 읽기 타임아웃보다 길면 NETWORK_ERROR(재시도 대상)")
        void timeout() {
            SERVER.slow("더미전자", Duration.ofSeconds(3));
            OpenAiErrorType type = errorOf(() -> client(KEY, Duration.ofMillis(300))
                    .complete(LlmPurpose.CAUSE, "지시문", user("더미전자")));
            assertThat(type).isEqualTo(OpenAiErrorType.NETWORK_ERROR);
            assertThat(type.isRetryable()).isTrue();
        }

        @Test
        @DisplayName("지연이 타임아웃보다 짧으면 정상 응답")
        void slowButInTime() {
            SERVER.slow("더미전자", Duration.ofMillis(100));
            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("더미전자")).text())
                    .isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);
        }

        @Test
        @DisplayName("지연 요청이 처리 중이어도 다른 요청은 바로 응답한다(단일 디스패치 스레드가 아님)")
        void slowDoesNotBlockOthers() throws Exception {
            SERVER.slow("느린종목", Duration.ofSeconds(3));
            CompletableFuture<Void> slow = CompletableFuture.runAsync(() -> {
                try {
                    client().complete(LlmPurpose.CAUSE, "지시문", user("느린종목"));
                } catch (OpenAiApiException ignored) {
                    // 결과는 보지 않는다 — 동시 처리만 확인
                }
            });
            Thread.sleep(200);

            long start = System.nanoTime();
            assertThat(client().complete(LlmPurpose.CAUSE, "지시문", user("빠른종목")).text()).isEqualTo(FakeOpenAiServer.DEFAULT_SUMMARY);
            assertThat(Duration.ofNanos(System.nanoTime() - start)).isLessThan(Duration.ofSeconds(1));
            slow.get(10, TimeUnit.SECONDS);
        }

        @Test
        @DisplayName("stop() — 대기 중인 지연 요청이 있어도 바로 끝난다")
        void stopDoesNotWait() throws Exception {
            FakeOpenAiServer own = new FakeOpenAiServer(KEY);
            own.slow("더미전자", Duration.ofSeconds(30));
            OpenAiProperties p = new OpenAiProperties(own.baseUrl(), KEY, "fake-only-model", 300, null,
                    Duration.ofSeconds(2), Duration.ofSeconds(30));
            SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
            factory.setReadTimeout(p.readTimeout());
            OpenAiApiClient ownClient = new OpenAiApiClient(RestClient.builder().baseUrl(p.baseUrl()).requestFactory(factory).build(),
                    p, new OpenAiMetrics(new SimpleMeterRegistry()));
            CompletableFuture<Void> pending = CompletableFuture.runAsync(() -> {
                try {
                    ownClient.complete(LlmPurpose.CAUSE, "지시문", user("더미전자"));
                } catch (OpenAiApiException ignored) {
                    // 서버가 닫히면 실패한다 — 기대한 결과
                }
            });
            Thread.sleep(200);

            long start = System.nanoTime();
            own.stop();
            assertThat(Duration.ofNanos(System.nanoTime() - start)).isLessThan(Duration.ofSeconds(2));
            pending.get(10, TimeUnit.SECONDS);
        }
    }

    @Nested
    @DisplayName("요청 검증 (D8)")
    class RequestShape {

        private int post(String body) throws Exception {
            HttpRequest request = HttpRequest.newBuilder(URI.create(SERVER.baseUrl() + "/chat/completions"))
                    .header("Authorization", "Bearer " + KEY).header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body)).build();
            return HttpClient.newHttpClient().send(request, HttpResponse.BodyHandlers.ofString()).statusCode();
        }

        @Test
        @DisplayName("model · max_completion_tokens · system/user 메시지가 없거나 형식이 다르면 400, 맞으면 200")
        void validates() throws Exception {
            String messages = "[{\"role\":\"system\",\"content\":\"s\"},{\"role\":\"user\",\"content\":\"u\"}]";
            assertThat(post("{\"model\":\"m\",\"max_completion_tokens\":300,\"messages\":" + messages + "}")).isEqualTo(200);
            assertThat(post("{\"max_completion_tokens\":300,\"messages\":" + messages + "}")).isEqualTo(400);
            assertThat(post("{\"model\":\"m\",\"messages\":" + messages + "}")).isEqualTo(400);
            assertThat(post("{\"model\":\"m\",\"max_completion_tokens\":300,\"messages\":[{\"role\":\"user\",\"content\":\"u\"}]}"))
                    .isEqualTo(400);
            assertThat(post("not json")).isEqualTo(400);
        }
    }

    @Nested
    @DisplayName("출력 검사 정합성 — 실제 AI-2 조립기 · 출력 검사기(application.yml 패턴)")
    class GuardConsistency {

        private final LlmOutputGuard guard = new LlmOutputGuard(guardProperties());
        private final CauseSummaryPrompt prompt = new CauseSummaryPromptBuilder("테스트 전용 지시문", 10).build(
                new CauseSummaryInput("가종목", D, new BigDecimal("-7.2345"), "KOSPI", new BigDecimal("-0.8000"),
                        new BigDecimal("-6.4345"), LocalTime.of(15, 30),
                        List.of(new CauseSummaryInput.Disclosure(1, "주요사항보고서(유상증자결정)", D.minusDays(1), null))))
                .prompt().orElseThrow();

        private static OutputGuardProperties guardProperties() {
            try {
                var sources = new YamlPropertySourceLoader().load("application.yml", new ClassPathResource("application.yml"));
                return new Binder(ConfigurationPropertySources.from(sources))
                        .bind("assetory.ai.output-guard", OutputGuardProperties.class).get();
            } catch (java.io.IOException e) {
                throw new java.io.UncheckedIOException(e);
            }
        }

        @Test
        @DisplayName("실제 조립 메시지로 매칭되고, 등록한 정상 문장은 통과 · 금지 표현 문장은 CAUSAL로 걸린다")
        void registeredSentences() {
            SERVER.respond("가종목", "가종목은 -7.23% 하락했습니다. 전날 \"주요사항보고서(유상증자결정)\" 공시가 있었습니다.");
            String ok = client().complete(LlmPurpose.CAUSE, prompt.system(), prompt.user()).text();
            assertThat(guard.check(ok, prompt.guardContext()).violations()).isEmpty();

            SERVER.respond("가종목", "유상증자 결정 때문에 하락했습니다.");
            String bad = client().complete(LlmPurpose.CAUSE, prompt.system(), prompt.user()).text();
            assertThat(guard.check(bad, prompt.guardContext()).violations()).containsExactly(OutputRule.CAUSAL);
        }

        @Test
        @DisplayName("기본 문장은 어떤 입력에서도 출력 검사를 통과한다(숫자 · 날짜 관계 단정 · 금지 표현 없음, D3)")
        void defaultPasses() {
            assertThat(guard.check(FakeOpenAiServer.DEFAULT_SUMMARY, prompt.guardContext()).violations()).isEmpty();
            assertThat(guard.check(FakeOpenAiServer.DEFAULT_SUMMARY, new com.project.assetory.ai.guard.OutputGuardContext(
                    null, null, null, null)).violations()).isEmpty();
        }
    }
}
