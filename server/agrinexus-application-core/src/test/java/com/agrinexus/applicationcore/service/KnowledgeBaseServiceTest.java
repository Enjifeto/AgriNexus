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
import com.agrinexus.domain.model.SeverityLevel;
import com.agrinexus.domain.model.Symptom;
import org.junit.jupiter.api.Test;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class KnowledgeBaseServiceTest {

    @Test
    void createsUpdatesTogglesAndDeletesRule() {
        KnowledgeBaseService service = newService();

        AgriculturalRule created = service.createRule(sampleRule(" custom_rule ", "ALL", true));
        assertEquals("CUSTOM_RULE", created.code());
        assertEquals(1, service.listRules(ProblemCategory.DISEASE, "TOMATO", true).size());

        assertThrows(DuplicateResourceException.class,
                () -> service.createRule(sampleRule("CUSTOM_RULE", "ALL", true)));

        AgriculturalRule toggled = service.setRuleActive("custom_rule", false);
        assertFalse(toggled.active());
        assertTrue(service.listRules(null, null, true).isEmpty());

        service.deleteRule("CUSTOM_RULE");
        assertThrows(ResourceNotFoundException.class, () -> service.getRuleByCode("CUSTOM_RULE"));
    }

    @Test
    void rejectsInvalidBetweenCondition() {
        KnowledgeBaseService service = newService();

        AgriculturalRule invalid = new AgriculturalRule(
                null, "BAD_BETWEEN", "Bad Range", ProblemCategory.ENVIRONMENTAL,
                SeverityLevel.LOW, "ALL", "Summary", "Rec", "", "Test", true,
                List.of(new RuleCondition(null, RuleField.TEMPERATURE_C, RuleOperator.BETWEEN, "30", "10", true, 50))
        );

        assertThrows(DomainValidationException.class, () -> service.createRule(invalid));
    }

    private AgriculturalRule sampleRule(String code, String cropCode, boolean active) {
        return new AgriculturalRule(
                null, code, "Sample Rule", ProblemCategory.DISEASE,
                SeverityLevel.MODERATE, cropCode, "Summary", "Recommendation",
                "Prevention", "Test Source", active,
                List.of(new RuleCondition(null, RuleField.SYMPTOM, RuleOperator.PRESENT, "YELLOWING_LEAVES", null, true, 100))
        );
    }

    private KnowledgeBaseService newService() {
        Map<String, AgriculturalRule> store = new LinkedHashMap<>();
        CropRepository cropRepo = new CropRepository() {
            @Override public List<Crop> findAll() { return List.of(); }
            @Override public Optional<Crop> findByCode(String code) { return Optional.empty(); }
        };
        SymptomRepository symptomRepo = new SymptomRepository() {
            @Override public List<Symptom> findAll() { return List.of(); }
            @Override public List<Symptom> findByCodes(Collection<String> codes) { return List.of(); }
        };
        AgriculturalRuleRepository ruleRepo = new AgriculturalRuleRepository() {
            private long seq = 1;

            @Override public List<AgriculturalRule> findAll() { return List.copyOf(store.values()); }
            @Override public List<AgriculturalRule> findActiveForCrop(String cropCode) {
                return store.values().stream()
                        .filter(r -> r.active() && r.appliesToCrop(cropCode))
                        .toList();
            }
            @Override public Optional<AgriculturalRule> findByCode(String code) {
                return Optional.ofNullable(store.get(code.toUpperCase()));
            }
            @Override public AgriculturalRule save(AgriculturalRule rule) {
                long id = rule.id() != null ? rule.id() : seq++;
                AgriculturalRule saved = new AgriculturalRule(
                        id, rule.code(), rule.title(), rule.category(), rule.severity(),
                        rule.cropCode(), rule.summary(), rule.recommendation(),
                        rule.preventiveMeasures(), rule.referenceSource(), rule.active(), rule.conditions()
                );
                store.put(rule.code(), saved);
                return saved;
            }
            @Override public void deleteByCode(String code) { store.remove(code.toUpperCase()); }
        };
        return new KnowledgeBaseService(cropRepo, symptomRepo, ruleRepo);
    }
}
