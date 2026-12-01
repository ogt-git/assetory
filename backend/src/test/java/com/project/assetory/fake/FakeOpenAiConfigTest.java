package com.project.assetory.fake;

import com.project.assetory.ai.openai.OpenAiProperties;
import com.project.assetory.e2e.FakeOpenAiServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * fake 프로필 OpenAI 연결 (FAKE-1) — DB · Docker 없이. 키는 테스트 전용 더미 값.
 * DynamicPropertyRegistrar는 bootTestRun · 테스트 컨텍스트에서만 적용되고 ApplicationContextRunner에서는 적용되지 않는다(FakeEvidenceConfigTest와 같은 사정)
 * → 등록기는 직접 불러 확인하고, "등록기가 적용되지 않은 상태"는 base-url이 덮어써진 상황과 같아 기동 시 검사가 막는지 본다
 */
class FakeOpenAiConfigTest {

    @Configuration
    @EnableConfigurationProperties(OpenAiProperties.class)
    static class OpenAiPropertiesOnly {
    }

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withInitializer(new ConfigDataApplicationContextInitializer())
            .withPropertyValues("spring.profiles.active=fake");

    private FakeOpenAiServer server;

    @AfterEach
    void stop() {
        if (server != null) {
            server.stop();
        }
    }

    private static OpenAiProperties properties(String baseUrl, String apiKey) {
        return new OpenAiProperties(baseUrl, apiKey, "fake-only-model", 300, null, Duration.ofSeconds(10), Duration.ofSeconds(10));
    }

    @Test
    @DisplayName("fake yml — OpenAI 키 · 모델은 fake 전용 더미 값")
    void fakeYml() {
        runner.withUserConfiguration(OpenAiPropertiesOnly.class).run(context -> {
            OpenAiProperties p = context.getBean(OpenAiProperties.class);
            assertThat(p.apiKey()).isEqualTo("fake-only-openai-api-key");
            assertThat(p.model()).isEqualTo("fake-only-model");
            assertThat(p.hasApiKey()).isTrue();
            assertThat(p.hasModel()).isTrue();
        });
    }

    @Test
    @DisplayName("등록기가 assetory.ai.openai.base-url 하나만 가짜 서버 주소(/v1)로 등록한다")
    void registrar() {
        server = new FakeOpenAiServer("fake-only-openai-api-key");
        Map<String, Object> registered = new HashMap<>();
        new FakeOpenAiConfig().fakeOpenAiBaseUrl(server).accept((name, supplier) -> registered.put(name, supplier.get()));

        assertThat(registered).containsOnly(Map.entry("assetory.ai.openai.base-url", server.baseUrl()));
        assertThat(server.baseUrl()).startsWith("http://127.0.0.1:").endsWith("/v1");
    }

    @Test
    @DisplayName("기동 시 검사 — base-url이 가짜 서버가 아니면(등록기 미적용 · 환경변수 덮어쓰기) 기동 실패(D4)")
    void guardBlocksRealBaseUrl() {
        runner.withUserConfiguration(OpenAiPropertiesOnly.class, FakeOpenAiConfig.class).run(context -> {
            assertThat(context).hasFailed();
            assertThat(context.getStartupFailure()).rootCause().isInstanceOf(IllegalStateException.class)
                    .hasMessageContaining("base-url");
        });
    }

    @Test
    @DisplayName("기동 시 검사 — 가짜 서버 주소 + fake 키면 통과, 키가 fake 더미가 아니거나 없으면 실패")
    void guardChecksKey() {
        String fake = "http://127.0.0.1:1/v1";

        assertThat(FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, "fake-only-openai-api-key"), fake).baseUrl())
                .isEqualTo(fake);
        assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, "TEST-ONLY-NOT-FAKE-KEY"), fake))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("키");
        assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, ""), fake))
                .isInstanceOf(IllegalStateException.class);
        assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(
                properties("https://api.openai.com/v1", "fake-only-openai-api-key"), fake))
                .isInstanceOf(IllegalStateException.class).hasMessageContaining("base-url");
    }

    @Test
    @DisplayName("검사 실패 메시지에 키 값이 들어가지 않는다(AGENTS 9장)")
    void guardMessageHidesKey() {
        String fake = "http://127.0.0.1:1/v1";
        assertThatThrownBy(() -> FakeOpenAiConfig.FakeOpenAiGuard.check(properties(fake, "TEST-ONLY-NOT-FAKE-KEY"), fake))
                .hasMessageNotContaining("TEST-ONLY-NOT-FAKE-KEY");
    }
}
