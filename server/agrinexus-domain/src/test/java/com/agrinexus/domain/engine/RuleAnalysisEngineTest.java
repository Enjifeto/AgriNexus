package com.agrinexus.domain.engine;

import com.agrinexus.domain.exception.DomainValidationException;
import com.agrinexus.domain.model.AgriculturalRule;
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
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RuleAnalysisEngineTest {

    private final RuleAnalysisEngine engine = new RuleAnalysisEngine(30.0);

    private final Crop tomato = new Crop(
            1L, "TOMATO", "Tomato", "Solanum lycopersicum", "Solanaceae",
            6.0, 6.8, 18, 28, "MODERATE", "Test tomato"
    );

    @Test
    void matchesRuleAndCalculatesWeightedScore() {
        AgriculturalRule nitrogen = new AgriculturalRule(
                1L, "NUT_N", "Nitrogen Deficiency", ProblemCategory.NUTRIENT_DEFICIENCY,
                SeverityLevel.MODERATE, "ALL", "Low N", "Add N", "Rotate", "FAO", true,
                List.of(
                        new RuleCondition(1L, RuleField.SYMPTOM, RuleOperator.PRESENT, "YELLOWING_LEAVES", null, true, 40),
                        new RuleCondition(2L, RuleField.SYMPTOM, RuleOperator.PRESENT, "STUNTED_GROWTH", null, false, 40),
                        new RuleCondition(3L, RuleField.SOIL_PH, RuleOperator.LT, "6.0", null, false, 20)
                )
        );

        AnalysisRequest request = new AnalysisRequest(
                "TOMATO", GrowthStage.VEGETATIVE, Set.of("YELLOWING_LEAVES", "STUNTED_GROWTH"),
                6.4, 50.0, 22.0, 60.0, SoilTexture.LOAMY, null
        );

        AnalysisReport report = engine.analyze(request, tomato, List.of(nitrogen));

        assertEquals(1, report.matches().size());
        assertEquals("NUT_N", report.matches().get(0).ruleCode());
        assertEquals(80.0, report.matches().get(0).confidenceScore());
        assertEquals(2, report.matches().get(0).matchedConditions());
        assertEquals(3, report.matches().get(0).totalConditions());
        assertFalse(report.disclaimer().isBlank());
    }

    @Test
    void excludesRuleWhenRequiredConditionFails() {
        AgriculturalRule blight = new AgriculturalRule(
                2L, "DIS_BLIGHT", "Late Blight", ProblemCategory.DISEASE,
                SeverityLevel.CRITICAL, "TOMATO", "Fungal blight", "Fungicide", "Airflow", "CIP", true,
                List.of(
                        new RuleCondition(1L, RuleField.SYMPTOM, RuleOperator.PRESENT, "DARK_WATER_SOAKED_LESIONS", null, true, 50),
                        new RuleCondition(2L, RuleField.HUMIDITY_PCT, RuleOperator.GTE, "75", null, false, 50)
                )
        );

        AnalysisRequest request = new AnalysisRequest(
                "TOMATO", GrowthStage.FRUITING, Set.of("YELLOWING_LEAVES"),
                6.2, 60.0, 20.0, 90.0, SoilTexture.LOAMY, null
        );

        AnalysisReport report = engine.analyze(request, tomato, List.of(blight));

        assertTrue(report.matches().isEmpty());
    }

    @Test
    void filtersByCropAndSupportsBetweenOperator() {
        AgriculturalRule tomatoOnly = new AgriculturalRule(
                3L, "TOM_BLIGHT", "Tomato Blight", ProblemCategory.DISEASE,
                SeverityLevel.HIGH, "TOMATO", "Summary", "Rec", "Prev", "Ref", true,
                List.of(new RuleCondition(1L, RuleField.TEMPERATURE_C, RuleOperator.BETWEEN, "18", "24", true, 100))
        );
        AgriculturalRule wheatOnly = new AgriculturalRule(
                4L, "WHEAT_RUST", "Wheat Rust", ProblemCategory.DISEASE,
                SeverityLevel.HIGH, "WHEAT", "Summary", "Rec", "Prev", "Ref", true,
                List.of(new RuleCondition(2L, RuleField.TEMPERATURE_C, RuleOperator.BETWEEN, "18", "24", true, 100))
        );

        AnalysisRequest request = new AnalysisRequest(
                "TOMATO", GrowthStage.VEGETATIVE, Set.of(),
                6.5, null, 20.0, null, SoilTexture.ANY, null
        );

        AnalysisReport report = engine.analyze(request, tomato, List.of(tomatoOnly, wheatOnly));

        assertEquals(1, report.matches().size());
        assertEquals("TOM_BLIGHT", report.matches().get(0).ruleCode());
    }

    @Test
    void generatesCropOptimalRangeAlerts() {
        AnalysisRequest request = new AnalysisRequest(
                "TOMATO", GrowthStage.VEGETATIVE, Set.of("WILTING"),
                4.8, 40.0, 35.0, 30.0, SoilTexture.SANDY, null
        );

        AnalysisReport report = engine.analyze(request, tomato, List.of());

        assertEquals(2, report.soilAlerts().size());
        assertTrue(report.soilAlerts().get(0).contains("pH"));
        assertTrue(report.soilAlerts().get(1).contains("Temperature"));
    }

    @Test
    void rejectsEmptyInputAndOutOfRangeValues() {
        AnalysisRequest empty = new AnalysisRequest(
                "TOMATO", GrowthStage.ANY, Set.of(), null, null, null, null, SoilTexture.ANY, null
        );
        assertThrows(DomainValidationException.class, () -> engine.analyze(empty, tomato, List.of()));

        AnalysisRequest badPh = new AnalysisRequest(
                "TOMATO", GrowthStage.ANY, Set.of("WILTING"), 15.0, null, null, null, SoilTexture.ANY, null
        );
        assertThrows(DomainValidationException.class, () -> engine.analyze(badPh, tomato, List.of()));
    }
}
