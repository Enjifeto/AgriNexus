package com.agrinexus.infrastructure.repository;

import com.agrinexus.infrastructure.entity.CropEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataCropRepository extends JpaRepository<CropEntity, Long> {
    List<CropEntity> findAllByOrderByNameAsc();

    Optional<CropEntity> findByCodeIgnoreCase(String code);
}
