package com.agrinexus.infrastructure.repository;

import com.agrinexus.infrastructure.entity.AgriculturalRuleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpringDataRuleRepository extends JpaRepository<AgriculturalRuleEntity, Long> {
    List<AgriculturalRuleEntity> findAllByOrderByCodeAsc();

    List<AgriculturalRuleEntity> findByActiveTrueOrderByCodeAsc();

    @Query("SELECT r FROM AgriculturalRuleEntity r WHERE r.active = true AND (r.cropCode = 'ALL' OR UPPER(r.cropCode) = UPPER(:cropCode)) ORDER BY r.code ASC")
    List<AgriculturalRuleEntity> findActiveForCrop(@Param("cropCode") String cropCode);

    Optional<AgriculturalRuleEntity> findByCodeIgnoreCase(String code);

    void deleteByCodeIgnoreCase(String code);
}
