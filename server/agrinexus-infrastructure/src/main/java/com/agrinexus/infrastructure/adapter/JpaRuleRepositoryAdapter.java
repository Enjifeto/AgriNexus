package com.agrinexus.infrastructure.adapter;

import com.agrinexus.applicationcore.port.AgriculturalRuleRepository;
import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.RuleCondition;
import com.agrinexus.infrastructure.entity.AgriculturalRuleEntity;
import com.agrinexus.infrastructure.entity.RuleConditionEntity;
import com.agrinexus.infrastructure.repository.SpringDataRuleRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaRuleRepositoryAdapter implements AgriculturalRuleRepository {

    private final SpringDataRuleRepository repository;

    public JpaRuleRepositoryAdapter(SpringDataRuleRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgriculturalRule> findAll() {
        return repository.findAllByOrderByCodeAsc().stream().map(this::toDomain).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgriculturalRule> findActiveForCrop(String cropCode) {
        List<AgriculturalRuleEntity> entities = (cropCode == null || cropCode.isBlank())
                ? repository.findByActiveTrueOrderByCodeAsc()
                : repository.findActiveForCrop(cropCode);
        return entities.stream().map(this::toDomain).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AgriculturalRule> findByCode(String code) {
        return repository.findByCodeIgnoreCase(code).map(this::toDomain);
    }

    @Override
    @Transactional
    public AgriculturalRule save(AgriculturalRule rule) {
        AgriculturalRuleEntity entity = rule.id() != null
                ? repository.findById(rule.id()).orElseGet(AgriculturalRuleEntity::new)
                : new AgriculturalRuleEntity();

        entity.setCode(rule.code());
        entity.setTitle(rule.title());
        entity.setCategory(rule.category());
        entity.setSeverity(rule.severity());
        entity.setCropCode(rule.cropCode());
        entity.setSummary(rule.summary());
        entity.setRecommendation(rule.recommendation());
        entity.setPreventiveMeasures(rule.preventiveMeasures());
        entity.setReferenceSource(rule.referenceSource());
        entity.setActive(rule.active());

        List<RuleConditionEntity> conditionEntities = rule.conditions().stream()
                .map(c -> new RuleConditionEntity(
                        c.field(),
                        c.operator(),
                        c.expectedValue(),
                        c.expectedMaxValue(),
                        c.required(),
                        c.weight()))
                .toList();
        entity.replaceConditions(conditionEntities);

        return toDomain(repository.save(entity));
    }

    @Override
    @Transactional
    public void deleteByCode(String code) {
        repository.deleteByCodeIgnoreCase(code);
    }

    private AgriculturalRule toDomain(AgriculturalRuleEntity e) {
        List<RuleCondition> conditions = e.getConditions().stream()
                .map(c -> new RuleCondition(
                        c.getId(),
                        c.getField(),
                        c.getOperator(),
                        c.getExpectedValue(),
                        c.getExpectedMaxValue(),
                        c.isRequired(),
                        c.getWeight()))
                .toList();

        return new AgriculturalRule(
                e.getId(),
                e.getCode(),
                e.getTitle(),
                e.getCategory(),
                e.getSeverity(),
                e.getCropCode(),
                e.getSummary(),
                e.getRecommendation(),
                e.getPreventiveMeasures(),
                e.getReferenceSource(),
                e.isActive(),
                conditions
        );
    }
}
