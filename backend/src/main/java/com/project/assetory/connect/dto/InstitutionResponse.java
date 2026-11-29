package com.project.assetory.connect.dto;

import com.project.assetory.connect.domain.Institution;
import io.swagger.v3.oas.annotations.media.Schema;

/** 연동 기관 1개 — 내부 id · 유형은 내보내지 않는다 */
@Schema(description = "연동 기관 — organizationCode는 연결 API(POST /api/codef/connect)의 organization에 그대로 넣는 값")
public record InstitutionResponse(
        @Schema(description = "CODEF 기관 코드", example = "0240") String organizationCode,
        @Schema(description = "기관 이름", example = "삼성증권") String name) {

    public static InstitutionResponse from(Institution institution) {
        return new InstitutionResponse(institution.getCodefOrgCode(), institution.getName());
    }
}
