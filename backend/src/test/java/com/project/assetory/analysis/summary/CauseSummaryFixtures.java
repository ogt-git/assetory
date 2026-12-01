package com.project.assetory.analysis.summary;

import com.project.assetory.ai.guard.LlmOutputGuard;
import com.project.assetory.ai.guard.OutputGuardProperties;
import org.springframework.boot.context.properties.bind.Binder;
import org.springframework.boot.context.properties.source.ConfigurationPropertySources;
import org.springframework.boot.env.YamlPropertySourceLoader;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.ClassPathResource;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * 테스트 전용 — 원인 요약 조립 픽스처 (AI-2). 종목명 · 공시 제목은 지어낸 더미 값이다(실제 회사 공시 아님).
 * 출력 검사 패턴은 스프링 없이 실제 application.yml(assetory.ai.output-guard)에서 읽는다 — yml 패턴이 바뀌면 정합성 테스트도 따라간다
 */
final class CauseSummaryFixtures {

    static final LocalDate EVENT_DATE = LocalDate.of(2026, 11, 27);
    static final LocalTime CLOSE = LocalTime.of(15, 30);
    static final String STOCK_NAME = "더미전자";

    // 더미 공시 제목 — 숫자 · "공개매수" · "추천"이 들어간 제목
    static final String TITLE_RIGHTS = "주요사항보고서(유상증자결정) 100억원";
    static final String TITLE_TENDER = "[정정]공개매수신고서";
    static final String TITLE_RECOMMEND = "사외이사후보추천위원회 설치 결정";

    private CauseSummaryFixtures() {
    }

    static CauseSummaryInput.Disclosure disclosure(long id, String title, LocalDate receiptDate) {
        return new CauseSummaryInput.Disclosure(id, title, receiptDate, null);
    }

    static CauseSummaryInput.Disclosure timedDisclosure(long id, String title, LocalDateTime publishedAt) {
        return new CauseSummaryInput.Disclosure(id, title, publishedAt.toLocalDate(), publishedAt);
    }

    // 종목 −7.2345% · KOSPI −0.8000% · 초과 −6.4345%p (소수 4자리 저장값)
    static CauseSummaryInput input(List<CauseSummaryInput.Disclosure> disclosures) {
        return new CauseSummaryInput(STOCK_NAME, EVENT_DATE, new BigDecimal("-7.2345"), "KOSPI", new BigDecimal("-0.8000"),
                new BigDecimal("-6.4345"), CLOSE, disclosures);
    }

    static CauseSummaryPromptBuilder builder(int maxDisclosures) {
        return new CauseSummaryPromptBuilder("테스트 전용 지시문", maxDisclosures);
    }

    static OutputGuardProperties guardProperties() {
        try {
            List<PropertySource<?>> sources = new YamlPropertySourceLoader()
                    .load("application.yml", new ClassPathResource("application.yml"));
            return new Binder(ConfigurationPropertySources.from(sources))
                    .bind("assetory.ai.output-guard", OutputGuardProperties.class).get();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    static LlmOutputGuard guard() {
        return new LlmOutputGuard(guardProperties());
    }
}
