package com.project.assetory.connect.service;

import com.project.assetory.connect.domain.InstitutionType;
import com.project.assetory.connect.dto.InstitutionResponse;
import com.project.assetory.connect.repository.InstitutionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 연동 기관 목록 조회 (작업 10, S-10 기관 선택) — 기관 코드의 출처를 institutions 표 하나로 둔다(프론트에 같은 목록을 두지 않는다).
 * 연결 API의 업무 구분(ST)을 표의 기관 유형(SECURITIES)으로 바꾼다. 은행(BK)은 자동 수집이 범위 밖이라(FR-CN-04) 받지 않는다
 */
@Service
@RequiredArgsConstructor
public class InstitutionQueryService {

    private static final String SECURITIES_BUSINESS_TYPE = "ST";

    private final InstitutionRepository institutionRepository;

    /** 업무 구분 → 기관 유형. 지금은 ST(증권)만 */
    static InstitutionType institutionTypeOf(String businessType) {
        if (SECURITIES_BUSINESS_TYPE.equals(businessType)) {
            return InstitutionType.SECURITIES;
        }
        throw new IllegalArgumentException("지원하지 않는 업무 구분입니다.");
    }

    @Transactional(readOnly = true)
    public List<InstitutionResponse> getInstitutions(String businessType) {
        return institutionRepository.findAllByInstitutionTypeOrderByNameAsc(institutionTypeOf(businessType)).stream()
                .map(InstitutionResponse::from)
                .toList();
    }
}
