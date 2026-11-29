package com.project.assetory.ai.quota;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.test.context.ConfigDataApplicationContextInitializer;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.context.annotation.Configuration;

import static org.assertj.core.api.Assertions.assertThat;

// 실제 application.yml로 assetory.ai.quota.*가 바인딩되는지 (Redis · DB 없이)
class LlmQuotaPropertiesTest {

    @Configuration
    @EnableConfigurationProperties(LlmQuotaProperties.class)
    static class PropertiesOnly {
    }

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withInitializer(new ConfigDataApplicationContextInitializer())
            .withUserConfiguration(PropertiesOnly.class);

    @Test
    @DisplayName("기본값 — 사용자 신규 요약 일 10건(01 §7.1), 전역 일 200 · 월 3,000(01 §14 #21 제안값)")
    void defaults() {
        runner.run(context -> {
            LlmQuotaProperties p = context.getBean(LlmQuotaProperties.class);
            assertThat(p.causeDailyPerUser()).isEqualTo(10);
            assertThat(p.globalDaily()).isEqualTo(200);
            assertThat(p.globalMonthly()).isEqualTo(3000);
        });
    }

    @Test
    @DisplayName("환경변수로 바꿀 수 있다")
    void overrideByEnv() {
        runner.withPropertyValues("ASSETORY_AI_QUOTA_CAUSE_DAILY_PER_USER=3", "ASSETORY_AI_QUOTA_GLOBAL_DAILY=50",
                        "ASSETORY_AI_QUOTA_GLOBAL_MONTHLY=900")
                .run(context -> {
                    LlmQuotaProperties p = context.getBean(LlmQuotaProperties.class);
                    assertThat(p.causeDailyPerUser()).isEqualTo(3);
                    assertThat(p.globalDaily()).isEqualTo(50);
                    assertThat(p.globalMonthly()).isEqualTo(900);
                });
    }

    @Test
    @DisplayName("0 이하는 기동 실패")
    void rejectsZero() {
        runner.withPropertyValues("ASSETORY_AI_QUOTA_CAUSE_DAILY_PER_USER=0").run(context -> assertThat(context).hasFailed());
        runner.withPropertyValues("ASSETORY_AI_QUOTA_GLOBAL_DAILY=0").run(context -> assertThat(context).hasFailed());
        runner.withPropertyValues("ASSETORY_AI_QUOTA_GLOBAL_MONTHLY=-1").run(context -> assertThat(context).hasFailed());
    }
}
