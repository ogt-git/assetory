package com.project.assetory.connect.service;

import com.project.assetory.connect.domain.InstitutionType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

// 연결 API의 업무 구분(ST) → institutions.institution_type(SECURITIES) 매핑 (작업 10 D1)
class InstitutionQueryServiceTest {

    @Test
    @DisplayName("ST → SECURITIES")
    void securities() {
        assertThat(InstitutionQueryService.institutionTypeOf("ST")).isEqualTo(InstitutionType.SECURITIES);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"BK", "SECURITIES", "st", "XX"})
    @DisplayName("ST가 아니면 예외 — 은행(BK)은 이번 범위 밖(FR-CN-04)")
    void others(String businessType) {
        assertThatThrownBy(() -> InstitutionQueryService.institutionTypeOf(businessType))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
