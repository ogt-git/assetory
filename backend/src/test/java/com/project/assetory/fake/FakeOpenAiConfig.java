package com.project.assetory.fake;

import com.project.assetory.ai.openai.OpenAiProperties;
import com.project.assetory.e2e.FakeOpenAiServer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;

/**
 * fake 프로필 OpenAI (FAKE-1) — 가짜 OpenAI 서버를 띄우고 assetory.ai.openai.base-url을 그 서버로 바꾼다. 실제 OpenAiApiClient를 그대로 거친다.
 * 키 · 모델은 application-fake.yml의 fake-only-* 더미 값이고, 서버는 그 키를 기대한다.
 * 기동 시 검사(D4): 바인딩이 끝난 OpenAiProperties의 base-url이 가짜 서버가 아니거나 키가 fake 더미가 아니면 기동을 실패시킨다 —
 * 환경변수로 키 · base-url이 함께 덮어써져 fake 프로필에서 실제 OpenAI로 실제 키 · 데모 데이터가 나가는 것을 막는다.
 * (등록기 값은 spring-test가 property source 맨 앞(addFirst)에 넣어 환경변수보다 우선하지만, 그 사실에 기대지 않고 한 번 더 막는다)
 * @TestConfiguration이라 기존 @SpringBootTest 스캔에 섞이지 않는다(FakeProfileIsolationTest) — FakeAssetoryApplication이 명시적으로 붙인다
 */
@TestConfiguration(proxyBeanMethods = false)
public class FakeOpenAiConfig {

    static final String FAKE_KEY_PREFIX = "fake-only-";

    @Bean(destroyMethod = "stop")
    FakeOpenAiServer fakeOpenAiServer(@Value("${assetory.ai.openai.api-key}") String apiKey) {
        return new FakeOpenAiServer(apiKey);
    }

    @Bean
    DynamicPropertyRegistrar fakeOpenAiBaseUrl(FakeOpenAiServer server) {
        return registry -> registry.add("assetory.ai.openai.base-url", server::baseUrl);
    }

    @Bean
    FakeOpenAiGuard fakeOpenAiGuard(OpenAiProperties properties, FakeOpenAiServer server) {
        return FakeOpenAiGuard.check(properties, server.baseUrl());
    }

    /** 기동 시 검사 결과 — 빈이 만들어졌다는 것이 검사를 통과했다는 뜻이다 */
    record FakeOpenAiGuard(String baseUrl) {

        static FakeOpenAiGuard check(OpenAiProperties properties, String fakeBaseUrl) {
            if (!fakeBaseUrl.equals(properties.baseUrl())) {
                throw new IllegalStateException("fake 프로필인데 OpenAI base-url이 가짜 서버가 아니다 — 환경변수 "
                        + "ASSETORY_AI_OPENAI_BASE_URL을 지우고 다시 띄운다");
            }
            if (properties.apiKey() == null || !properties.apiKey().startsWith(FAKE_KEY_PREFIX)) {
                throw new IllegalStateException("fake 프로필인데 OpenAI 키가 fake 전용 더미 값이 아니다 — 환경변수 "
                        + "OPENAI_API_KEY · ASSETORY_AI_OPENAI_API_KEY를 지우고 다시 띄운다");
            }
            return new FakeOpenAiGuard(fakeBaseUrl);
        }
    }
}
