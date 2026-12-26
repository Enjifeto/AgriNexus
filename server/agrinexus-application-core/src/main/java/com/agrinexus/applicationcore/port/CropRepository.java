package com.agrinexus.applicationcore.port;

import com.agrinexus.domain.model.Crop;

import java.util.List;
import java.util.Optional;

public interface CropRepository {
    List<Crop> findAll();

    Optional<Crop> findByCode(String code);
}
