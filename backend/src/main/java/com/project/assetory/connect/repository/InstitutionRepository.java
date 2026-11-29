package com.project.assetory.connect.repository;

import com.project.assetory.connect.domain.Institution;
import com.project.assetory.connect.domain.InstitutionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InstitutionRepository extends JpaRepository<Institution, Long> {

    Optional<Institution> findByCodefOrgCode(String codefOrgCode);

    // 연동 기관 목록 (작업 10, S-10 기관 선택) — 표에 정렬 컬럼이 없어 이름순
    List<Institution> findAllByInstitutionTypeOrderByNameAsc(InstitutionType institutionType);
}
