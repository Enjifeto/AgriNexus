package com.agrinexus.applicationcore.service;

import com.agrinexus.applicationcore.port.AgriculturalRuleRepository;
import com.agrinexus.applicationcore.port.CropRepository;
import com.agrinexus.applicationcore.port.SymptomRepository;
import com.agrinexus.domain.exception.DomainValidationException;
import com.agrinexus.domain.exception.DuplicateResourceException;
import com.agrinexus.domain.exception.ResourceNotFoundException;
import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.domain.model.ProblemCategory;
import com.agrinexus.domain.model.RuleCondition;
import com.agrinexus.domain.model.RuleField;
import com.agrinexus.domain.model.RuleOperator;
import com.agrinexus.domain.model.Symptom;

import java.util.List;
import java.util.Locale;

public class KnowledgeBaseService {

    private final CropRepository cropRepository;
    private final SymptomRepository symptomRepository;
    private final AgriculturalRuleRepository ruleRepository;

    public KnowledgeBaseService(
            CropRepository cropRepository,
            SymptomRepository symptomRepository,
            AgriculturalRuleRepository ruleRepository
    ) {
        this.cropRepository = cropRepository;
        this.symptomRepository = symptomRepository;
        this.ruleRepository = ruleRepository;
    }

    public List<Crop> listCrops() {
        return cropRepository.findAll();
    }

    public List<Symptom> listSymptoms() {
        return symptomRepository.findAll();
    }

    public List<AgriculturalRule> listRules(ProblemCategory category, String cropCode, Boolean activeOnly) {
        return ruleRepository.findAll().stream()
                .filter(rule -> category == null || rule.category() == category)
                .filter(rule -> cropCode == null || cropCode.isBlank() || rule.appliesToCrop(cropCode))
                .filter(rule -> !Boolean.TRUE.equals(activeOnly) || rule.active())
                .toList();
    }

    public AgriculturalRule getRuleByCode(String code) {
        String normalized = normalizeCode(code, "Rule code");
        return ruleRepository.findByCode(normalized)
                .orElseThrow(() -> new ResourceNotFoundException("Rule not found: " + normalized));
    }

    public AgriculturalRule createRule(AgriculturalRule rule) {
        AgriculturalRule normalized = validateAndNormalizeRule(rule, null);
        if (ruleRepository.findByCode(normalized.code()).isPresent()) {
            throw new DuplicateResourceException("Rule already exists with code: " + normalized.code());
        }
        return ruleRepository.save(normalized);
    }

    public AgriculturalRule updateRule(String code, AgriculturalRule rule) {
        String normalizedCode = normalizeCode(code, "Rule code");
        AgriculturalRule existing = ruleRepository.findByCode(normalizedCode)
                .orElseThrow(() -> new ResourceNotFoundException("Rule not found: " + normalizedCode));
        AgriculturalRule toSave = new AgriculturalRule(
                existing.id(),
                normalizedCode,
                rule.title(),
                rule.category(),
                rule.severity(),
                rule.cropCode(),
                rule.summary(),
                rule.recommendation(),
                rule.preventiveMeasures(),
                rule.referenceSource(),
                rule.active(),
                rule.conditions()
        );
        return ruleRepository.save(validateAndNormalizeRule(toSave, existing.id()));
    }

    public AgriculturalRule setRuleActive(String code, boolean active) {
        AgriculturalRule existing = getRuleByCode(code);
        AgriculturalRule updated = new AgriculturalRule(
                existing.id(),
                existing.code(),
                existing.title(),
                existing.category(),
                existing.severity(),
                existing.cropCode(),
                existing.summary(),
                existing.recommendation(),
                existing.preventiveMeasures(),
                existing.referenceSource(),
                active,
                existing.conditions()
        );
        return ruleRepository.save(updated);
    }

    public void deleteRule(String code) {
        String normalizedCode = normalizeCode(code, "Rule code");
        if (ruleRepository.findByCode(normalizedCode).isEmpty()) {
            throw new ResourceNotFoundException("Rule not found: " + normalizedCode);
        }
        ruleRepository.deleteByCode(normalizedCode);
    }

    private AgriculturalRule validateAndNormalizeRule(AgriculturalRule rule, Long idOverride) {
        if (rule == null) {
            throw new DomainValidationException("Rule must not be null.");
        }
        String code = normalizeCode(rule.code(), "Rule code");
        requireText(rule.title(), "Rule title");
        requireText(rule.summary(), "Rule summary");
        requireText(rule.recommendation(), "Rule recommendation");
        if (rule.category() == null) {
            throw new DomainValidationException("Rule category is required.");
        }
        if (rule.severity() == null) {
            throw new DomainValidationException("Rule severity is required.");
        }
        if (rule.conditions() == null || rule.conditions().isEmpty()) {
            throw new DomainValidationException("Rule must define at least one condition.");
        }

        String cropCode = (rule.cropCode() == null || rule.cropCode().isBlank())
                ? "ALL"
                : rule.cropCode().trim().toUpperCase(Locale.ROOT);

        List<RuleCondition> normalizedConditions = rule.conditions().stream()
                .map(this::validateAndNormalizeCondition)
                .toList();

        return new AgriculturalRule(
                idOverride,
                code,
                rule.title().trim(),
                rule.category(),
                rule.severity(),
                cropCode,
                rule.summary().trim(),
                rule.recommendation().trim(),
                rule.preventiveMeasures() == null ? "" : rule.preventiveMeasures().trim(),
                rule.referenceSource() == null ? "" : rule.referenceSource().trim(),
                rule.active(),
                normalizedConditions
        );
    }

    private RuleCondition validateAndNormalizeCondition(RuleCondition condition) {
        if (condition.field() == null || condition.operator() == null) {
            throw new DomainValidationException("Condition field and operator are required.");
        }
        requireText(condition.expectedValue(), "Condition expectedValue");
        if (condition.weight() <= 0) {
            throw new DomainValidationException("Condition weight must be positive.");
        }
        String expected = condition.expectedValue().trim().toUpperCase(Locale.ROOT);
        String maxVal = condition.expectedMaxValue() == null ? null : condition.expectedMaxValue().trim();

        if (isNumericField(condition.field())) {
            double min = parseDouble(expected, "expectedValue");
            if (condition.operator() == RuleOperator.BETWEEN) {
                requireText(maxVal, "expectedMaxValue for BETWEEN condition");
                double max = parseDouble(maxVal, "expectedMaxValue");
                if (min > max) {
                    throw new DomainValidationException("BETWEEN minimum must be <= maximum.");
                }
            }
        }
        return new RuleCondition(
                null,
                condition.field(),
                condition.operator(),
                expected,
                maxVal,
                condition.required(),
                condition.weight()
        );
    }

    private boolean isNumericField(RuleField field) {
        return field == RuleField.SOIL_PH
                || field == RuleField.SOIL_MOISTURE_PCT
                || field == RuleField.TEMPERATURE_C
                || field == RuleField.HUMIDITY_PCT;
    }

    private double parseDouble(String raw, String label) {
        try {
            return Double.parseDouble(raw);
        } catch (NumberFormatException ex) {
            throw new DomainValidationException("Invalid numeric value for " + label + ": " + raw);
        }
    }

    private String normalizeCode(String value, String label) {
        requireText(value, label);
        return value.trim().toUpperCase(Locale.ROOT);
    }

    private void requireText(String value, String label) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException(label + " is required.");
        }
    }
}
