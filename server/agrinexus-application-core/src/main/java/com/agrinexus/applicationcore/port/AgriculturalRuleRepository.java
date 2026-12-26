package com.agrinexus.applicationcore.port;

import com.agrinexus.domain.model.AgriculturalRule;

import java.util.List;
import java.util.Optional;

public interface AgriculturalRuleRepository {
    List<AgriculturalRule> findAll();

    List<AgriculturalRule> findActiveForCrop(String cropCode);

    Optional<AgriculturalRule> findByCode(String code);

    AgriculturalRule save(AgriculturalRule rule);

    void deleteByCode(String code);
}
