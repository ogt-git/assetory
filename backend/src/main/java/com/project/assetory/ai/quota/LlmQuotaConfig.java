package com.project.assetory.ai.quota;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.time.Clock;

// LLM 호출 상한 빈 (AI-4) — Clock은 공용 빈(Asia/Seoul)을 주입받는다(ai는 다른 도메인 패키지를 import하지 않는다)
@Configuration
@EnableConfigurationProperties(LlmQuotaProperties.class)
public class LlmQuotaConfig {

    @Bean
    public LlmQuotaService llmQuotaService(StringRedisTemplate redisTemplate, LlmQuotaProperties properties, Clock clock,
                                           MeterRegistry registry) {
        return new LlmQuotaService(redisTemplate, properties, clock, registry);
    }
}
