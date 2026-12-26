package com.agrinexus.applicationcore.service;

import com.agrinexus.applicationcore.port.AgriculturalRuleRepository;
import com.agrinexus.applicationcore.port.AnalysisHistoryRepository;
import com.agrinexus.applicationcore.port.CropRepository;
import com.agrinexus.applicationcore.port.SymptomRepository;
import com.agrinexus.domain.engine.RuleAnalysisEngine;
import com.agrinexus.domain.exception.DomainValidationException;
import com.agrinexus.domain.exception.ResourceNotFoundException;
import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.AnalysisHistoryItem;
import com.agrinexus.domain.model.AnalysisReport;
import com.agrinexus.domain.model.AnalysisRequest;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.domain.model.GrowthStage;
import com.agrinexus.domain.model.ProblemCategory;
import com.agrinexus.domain.model.RuleCondition;
import com.agrinexus.domain.model.RuleField;
import com.agrinexus.domain.model.RuleOperator;
import com.agrinexus.domain.model.SeverityLevel;
import com.agrinexus.domain.model.SoilTexture;
import com.agrinexus.domain.model.Symptom;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AnalyzeProblemServiceTest {

    private final Crop tomato = new Crop(
            1L, "TOMATO", "Tomato", "Solanum lycopersicum", "Solanaceae",
            6.0, 6.8, 18, 28, "MODERATE", "Tomato crop"
    );

    private final Symptom yellowing = new Symptom(1L, "YELLOWING_LEAVES", "Yellowing", "Leaves", "Yellow");

    private final AgriculturalRule rule = new AgriculturalRule(
            1L, "NUT_N", "Nitrogen Deficiency", ProblemCategory.NUTRIENT_DEFICIENCY,
            SeverityLevel.MODERATE, "ALL", "Low nitrogen", "Apply N", "Rotate", "FAO", true,
            List.of(new RuleCondition(1L, RuleField.SYMPTOM, RuleOperator.PRESENT, "YELLOWING_LEAVES", null, true, 100))
    );

    @Test
    void analyzesAndPersistsHistoryRecord() {
        List<AnalysisHistoryItem> savedHistory = new ArrayList<>();
        AnalyzeProblemService service = createService(savedHistory);

        AnalysisReport report = service.analyze(new AnalysisRequest(
                "tomato", GrowthStage.VEGETATIVE, Set.of("yellowing_leaves"),
                6.3, 50.0, 22.0, 60.0, SoilTexture.LOAMY, "Field A"
        ));

        assertNotNull(report.analysisId());
        assertEquals("TOMATO", report.cropCode());
        assertEquals(1, report.matches().size());
        assertEquals(1, savedHistory.size());
        assertEquals("NUT_N", savedHistory.get(0).topRuleCode());
    }

    @Test
    void throwsForUnknownCropOrSymptom() {
        AnalyzeProblemService service = createService(new ArrayList<>());

        assertThrows(ResourceNotFoundException.class, () -> service.analyze(new AnalysisRequest(
                "MANGO", GrowthStage.ANY, Set.of("YELLOWING_LEAVES"),
                6.0, null, null, null, SoilTexture.ANY, null
        )));

        assertThrows(DomainValidationException.class, () -> service.analyze(new AnalysisRequest(
                "TOMATO", GrowthStage.ANY, Set.of("UNKNOWN_SYMPTOM"),
                6.0, null, null, null, SoilTexture.ANY, null
        )));
    }

    private AnalyzeProblemService createService(List<AnalysisHistoryItem> storage) {
        CropRepository cropRepo = new CropRepository() {
            @Override
            public List<Crop> findAll() { return List.of(tomato); }

            @Override
            public Optional<Crop> findByCode(String code) {
                return "TOMATO".equalsIgnoreCase(code) ? Optional.of(tomato) : Optional.empty();
            }
        };
        SymptomRepository symptomRepo = new SymptomRepository() {
            @Override
            public List<Symptom> findAll() { return List.of(yellowing); }

            @Override
            public List<Symptom> findByCodes(Collection<String> codes) {
                return codes.stream().anyMatch("YELLOWING_LEAVES"::equalsIgnoreCase)
                        ? List.of(yellowing) : List.of();
            }
        };
        AgriculturalRuleRepository ruleRepo = new AgriculturalRuleRepository() {
            @Override
            public List<AgriculturalRule> findAll() { return List.of(rule); }

            @Override
            public List<AgriculturalRule> findActiveForCrop(String cropCode) { return List.of(rule); }

            @Override
            public Optional<AgriculturalRule> findByCode(String code) { return Optional.empty(); }

            @Override
            public AgriculturalRule save(AgriculturalRule r) { return r; }

            @Override
            public void deleteByCode(String code) {}
        };
        AnalysisHistoryRepository historyRepo = new AnalysisHistoryRepository() {
            @Override
            public AnalysisHistoryItem save(AnalysisHistoryItem item) {
                AnalysisHistoryItem persisted = new AnalysisHistoryItem(
                        (long) (storage.size() + 1),
                        item.cropCode(), item.cropName(), item.growthStage(), item.symptomCodes(),
                        item.soilPh(), item.soilMoisturePct(), item.temperatureC(), item.humidityPct(),
                        item.soilTexture(), item.topRuleCode(), item.topProblemTitle(),
                        item.topConfidenceScore(), item.matchCount(), item.analyzedAt()
                );
                storage.add(persisted);
                return persisted;
            }

            @Override
            public List<AnalysisHistoryItem> findRecent(int limit) { return List.copyOf(storage); }

            @Override
            public Optional<AnalysisHistoryItem> findById(Long id) { return Optional.empty(); }
        };
        return new AnalyzeProblemService(cropRepo, symptomRepo, ruleRepo, historyRepo, new RuleAnalysisEngine());
    }
}
