package com.project.assetory.connect;

import com.fasterxml.jackson.databind.JsonNode;
import com.project.assetory.support.IntegrationTestSupport;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.ResultActions;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 연동 기관 목록 조회 (작업 10, S-10 기관 선택) — 기관 코드의 출처를 institutions 표 하나로 둔다.
 * 응답의 organizationCode는 연결 API(POST /api/codef/connect)의 organization에 그대로 넣는 값이다
 */
class InstitutionApiIntegrationTest extends IntegrationTestSupport {

    private static final String PATH = "/api/codef/institutions";

    @Autowired JdbcTemplate jdbc;

    @Test
    @DisplayName("businessType=ST → SECURITIES 기관만, institutions 표의 증권 기관 수 · CODEF 기관 코드와 같다, 이름순")
    void securitiesOnly() throws Exception {
        String at = signupAndGetAccessToken();

        JsonNode body = read(request(at, "ST").andExpect(status().isOk()));

        assertThat(body.get("success").asBoolean()).isTrue();
        JsonNode data = body.get("data");
        List<String> codes = new ArrayList<>();
        List<String> names = new ArrayList<>();
        data.forEach(item -> {
            codes.add(item.get("organizationCode").asText());
            names.add(item.get("name").asText());
        });
        List<String> expectedCodes = jdbc.queryForList(
                "SELECT codef_org_code FROM institutions WHERE institution_type = 'SECURITIES' ORDER BY name", String.class);
        assertThat(expectedCodes).isNotEmpty();
        assertThat(codes).containsExactlyElementsOf(expectedCodes);
        assertThat(names).isSorted();
        // 은행 기관 코드는 섞이지 않는다
        List<String> bankCodes = jdbc.queryForList(
                "SELECT codef_org_code FROM institutions WHERE institution_type = 'BANK'", String.class);
        assertThat(codes).doesNotContainAnyElementsOf(bankCodes);
        // 응답 필드는 두 개뿐 — 내부 id · 유형은 내보내지 않는다
        data.forEach(item -> assertThat(item.size()).isEqualTo(2));
    }

    @ParameterizedTest(name = "[{index}] businessType={0}")
    @ValueSource(strings = {"BK", "SECURITIES", "st", ""})
    @DisplayName("ST가 아닌 값(은행 BK · 표 유형 이름 · 소문자 · 빈 값)은 400 VALIDATION_ERROR — 이번 범위는 증권만")
    void rejectsOtherTypes(String businessType) throws Exception {
        String at = signupAndGetAccessToken();

        request(at, businessType)
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    @DisplayName("businessType 없음 → 400 VALIDATION_ERROR (500으로 새지 않는다)")
    void missingType() throws Exception {
        String at = signupAndGetAccessToken();

        mockMvc.perform(get(PATH).header("Authorization", "Bearer " + at))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errorCode").value("VALIDATION_ERROR"));
    }

    @Test
    @DisplayName("인증 없음 → 다른 /api/codef/* 와 같은 결과(401)")
    void unauthenticated() throws Exception {
        int connectionsStatus = mockMvc.perform(get("/api/codef/connections")).andReturn().getResponse().getStatus();

        mockMvc.perform(get(PATH).param("businessType", "ST"))
                .andExpect(status().is(connectionsStatus));
        assertThat(connectionsStatus).isEqualTo(401);
    }

    private ResultActions request(String accessToken, String businessType) throws Exception {
        return mockMvc.perform(get(PATH).param("businessType", businessType)
                .header("Authorization", "Bearer " + accessToken));
    }

    private JsonNode read(ResultActions actions) throws Exception {
        return objectMapper.readTree(actions.andReturn().getResponse().getContentAsString());
    }
}
