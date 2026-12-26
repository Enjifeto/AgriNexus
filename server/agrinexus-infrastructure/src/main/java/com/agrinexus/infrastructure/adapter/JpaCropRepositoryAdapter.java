package com.agrinexus.infrastructure.adapter;

import com.agrinexus.applicationcore.port.CropRepository;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.infrastructure.entity.CropEntity;
import com.agrinexus.infrastructure.repository.SpringDataCropRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaCropRepositoryAdapter implements CropRepository {

    private final SpringDataCropRepository repository;

    public JpaCropRepositoryAdapter(SpringDataCropRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Crop> findAll() {
        return repository.findAllByOrderByNameAsc().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<Crop> findByCode(String code) {
        return repository.findByCodeIgnoreCase(code).map(this::toDomain);
    }

    private Crop toDomain(CropEntity e) {
        return new Crop(
                e.getId(),
                e.getCode(),
                e.getName(),
                e.getScientificName(),
                e.getFamily(),
                e.getOptimalPhMin(),
                e.getOptimalPhMax(),
                e.getOptimalTempMinC(),
                e.getOptimalTempMaxC(),
                e.getWaterNeeds(),
                e.getDescription()
        );
    }
}
