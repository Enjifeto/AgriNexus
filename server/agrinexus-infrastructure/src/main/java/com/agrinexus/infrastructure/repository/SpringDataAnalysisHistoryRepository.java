package com.agrinexus.infrastructure.repository;

import com.agrinexus.infrastructure.entity.AnalysisHistoryEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataAnalysisHistoryRepository extends JpaRepository<AnalysisHistoryEntity, Long> {
    List<AnalysisHistoryEntity> findAllByOrderByAnalyzedAtDesc(Pageable pageable);
}
