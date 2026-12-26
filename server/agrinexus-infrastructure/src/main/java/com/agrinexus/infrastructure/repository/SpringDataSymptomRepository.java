package com.agrinexus.infrastructure.repository;

import com.agrinexus.infrastructure.entity.SymptomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface SpringDataSymptomRepository extends JpaRepository<SymptomEntity, Long> {
    List<SymptomEntity> findAllByOrderByPartAffectedAscNameAsc();

    List<SymptomEntity> findByCodeIn(Collection<String> codes);
}
