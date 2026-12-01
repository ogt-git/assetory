package com.project.assetory.analysis.summary;

import com.project.assetory.analysis.config.AnalysisProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/**
 * 원인 요약 조립기 빈 (AI-2, 작업 3 D3) — 지시문 리소스를 기동 시 1회 UTF-8로 읽어 조립기에 넘긴다.
 * 파일이 없거나 비어 있으면 빈 생성(기동)이 실패한다 — 지시문 없이 LLM을 부르지 않게
 */
@Configuration
public class CauseSummaryConfig {

    static final String SYSTEM_PROMPT_PATH = "prompts/cause-summary-system.txt";

    @Bean
    public CauseSummaryPromptBuilder causeSummaryPromptBuilder(AnalysisProperties analysisProperties) {
        return new CauseSummaryPromptBuilder(loadSystemPrompt(new ClassPathResource(SYSTEM_PROMPT_PATH)),
                analysisProperties.summary().maxDisclosures());
    }

    static String loadSystemPrompt(Resource resource) {
        if (!resource.exists()) {
            throw new IllegalStateException("원인 요약 지시문 리소스가 없다: " + resource.getDescription());
        }
        String text;
        try (InputStream in = resource.getInputStream()) {
            text = new String(in.readAllBytes(), StandardCharsets.UTF_8).strip();
        } catch (IOException e) {
            throw new IllegalStateException("원인 요약 지시문을 읽지 못했다: " + resource.getDescription(), e);
        }
        if (text.isEmpty()) {
            throw new IllegalStateException("원인 요약 지시문이 비어 있다: " + resource.getDescription());
        }
        return text;
    }
}
