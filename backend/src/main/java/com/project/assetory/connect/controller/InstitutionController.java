package com.project.assetory.connect.controller;

import com.project.assetory.connect.dto.InstitutionResponse;
import com.project.assetory.connect.service.InstitutionQueryService;
import com.project.assetory.global.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 연동 기관 목록 (작업 10, S-10) — 이식 ConnectController에 메서드를 더하지 않고 따로 둔다(AGENTS 5-B).
 * 경로 · 인증 규칙은 다른 /api/codef/* 와 같다(로그인 필요)
 */
@Validated
@Tag(name = "연동")
@RestController
@RequestMapping("/api/codef")
@RequiredArgsConstructor
public class InstitutionController {

    private final InstitutionQueryService institutionQueryService;

    @Operation(summary = "연동 기관 목록",
            description = """
                    연결 화면의 기관 선택 목록. institutions 표 그대로, 이름순.
                    - businessType은 연결 API와 같은 업무 구분 값. 지금은 ST(증권)만 받는다(은행 자동 수집은 범위 밖)
                    - ST가 아니거나 없으면 400 VALIDATION_ERROR
                    """)
    @GetMapping("/institutions")
    public ResponseEntity<ApiResponse<List<InstitutionResponse>>> getInstitutions(
            @NotBlank(message = "businessType은 필수입니다")
            @Pattern(regexp = "^ST$", message = "businessType은 ST만 지원합니다")
            @RequestParam(value = "businessType", required = false) String businessType) {
        return ResponseEntity.ok(ApiResponse.success(institutionQueryService.getInstitutions(businessType)));
    }
}
