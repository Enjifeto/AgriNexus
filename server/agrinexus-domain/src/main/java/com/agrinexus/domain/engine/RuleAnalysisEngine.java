package com.agrinexus.domain.engine;

import com.agrinexus.domain.exception.DomainValidationException;
import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.AnalysisReport;
import com.agrinexus.domain.model.AnalysisRequest;
import com.agrinexus.domain.model.ConditionEvaluation;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.domain.model.DiagnosisResult;
import com.agrinexus.domain.model.RuleCondition;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Deterministic, transparent rule-based agricultural problem analysis engine.
 * Evaluates user-submitted symptoms and environmental readings against predefined rules.
 */
public class RuleAnalysisEngine {

    public static final String DISCLAIMER =
            "Rule matches represent possible explanations based on predefined agricultural rules, "
                    + "not scientifically confirmed diagnoses. Consult a qualified agricultural professional "
                    + "before applying chemical treatments or major soil amendments.";

    private final double minConfidenceThreshold;

    public RuleAnalysisEngine() {
        this(30.0);
    }

    public RuleAnalysisEngine(double minConfidenceThreshold) {
        this.minConfidenceThreshold = minConfidenceThreshold;
    }

    public AnalysisReport analyze(AnalysisRequest request, Crop crop, List<AgriculturalRule> candidateRules) {
        validateRequest(request);

        Set<String> normalizedSymptoms = request.symptomCodes().stream()
                .filter(s -> s != null && !s.isBlank())
                .map(s -> s.trim().toUpperCase(Locale.ROOT))
                .collect(Collectors.toSet());

        List<DiagnosisResult> matches = new ArrayList<>();
        String targetCropCode = crop != null ? crop.code() : request.cropCode();

        for (AgriculturalRule rule : candidateRules) {
            if (!rule.active() || !rule.appliesToCrop(targetCropCode)) {
                continue;
            }
            if (rule.conditions() == null || rule.conditions().isEmpty()) {
                continue;
            }
            DiagnosisResult result = evaluateRule(rule, request, normalizedSymptoms);
            if (result != null && result.confidenceScore() >= minConfidenceThreshold) {
                matches.add(result);
            }
        }

        matches.sort(Comparator
                .comparingDouble(DiagnosisResult::confidenceScore).reversed()
                .thenComparing(Comparator.comparingInt((DiagnosisResult r) -> r.severity().ordinal()).reversed())
                .thenComparing(Comparator.comparingInt(DiagnosisResult::matchedConditions).reversed())
                .thenComparing(DiagnosisResult::ruleCode));

        List<String> soilAlerts = buildCropRangeAlerts(request, crop);
        List<String> generalWarnings = buildGeneralWarnings(request, matches);

        return new AnalysisReport(
                null,
                crop != null ? crop.code() : request.cropCode(),
                crop != null ? crop.name() : "Unspecified crop",
                Instant.now(),
                matches,
                soilAlerts,
                generalWarnings,
                DISCLAIMER
        );
    }

    public void validateRequest(AnalysisRequest request) {
        if (request == null) {
            throw new DomainValidationException("Analysis request must not be null.");
        }
        boolean hasSymptoms = request.symptomCodes().stream()
                .anyMatch(s -> s != null && !s.isBlank());
        boolean hasReadings = request.soilPh() != null
                || request.soilMoisturePct() != null
                || request.temperatureC() != null
                || request.humidityPct() != null;

        if (!hasSymptoms && !hasReadings) {
            throw new DomainValidationException(
                    "Provide at least one symptom or environmental/soil reading to analyze.");
        }
        if (request.soilPh() != null && (request.soilPh() < 0.0 || request.soilPh() > 14.0)) {
            throw new DomainValidationException("Soil pH must be between 0.0 and 14.0.");
        }
        if (request.soilMoisturePct() != null
                && (request.soilMoisturePct() < 0.0 || request.soilMoisturePct() > 100.0)) {
            throw new DomainValidationException("Soil moisture must be between 0% and 100%.");
        }
        if (request.humidityPct() != null
                && (request.humidityPct() < 0.0 || request.humidityPct() > 100.0)) {
            throw new DomainValidationException("Humidity must be between 0% and 100%.");
        }
        if (request.temperatureC() != null
                && (request.temperatureC() < -30.0 || request.temperatureC() > 60.0)) {
            throw new DomainValidationException("Temperature must be between -30°C and 60°C.");
        }
    }

    private DiagnosisResult evaluateRule(
            AgriculturalRule rule,
            AnalysisRequest request,
            Set<String> normalizedSymptoms
    ) {
        List<ConditionEvaluation> evaluations = new ArrayList<>();
        int totalWeight = 0;
        int matchedWeight = 0;
        int matchedCount = 0;

        for (RuleCondition condition : rule.conditions()) {
            int weight = Math.max(condition.weight(), 1);
            totalWeight += weight;

            ConditionEvaluation evaluation = evaluateCondition(condition, request, normalizedSymptoms, weight);
            evaluations.add(evaluation);

            if (evaluation.matched()) {
                matchedCount++;
                matchedWeight += weight;
            } else if (condition.required()) {
                return null;
            }
        }

        if (matchedCount == 0 || totalWeight == 0) {
            return null;
        }

        double confidence = Math.round((matchedWeight * 1000.0) / totalWeight) / 10.0;

        return new DiagnosisResult(
                rule.code(),
                rule.title(),
                rule.category(),
                rule.severity(),
                confidence,
                matchedCount,
                rule.conditions().size(),
                matchedWeight,
                totalWeight,
                rule.summary(),
                rule.recommendation(),
                rule.preventiveMeasures(),
                rule.referenceSource(),
                evaluations
        );
    }

    private ConditionEvaluation evaluateCondition(
            RuleCondition condition,
            AnalysisRequest request,
            Set<String> normalizedSymptoms,
            int weight
    ) {
        String expected = condition.expectedValue() == null
                ? ""
                : condition.expectedValue().trim().toUpperCase(Locale.ROOT);

        return switch (condition.field()) {
            case SYMPTOM -> {
                boolean matched = normalizedSymptoms.contains(expected);
                yield new ConditionEvaluation(
                        condition.describe(),
                        matched,
                        condition.required(),
                        weight,
                        matched ? "reported" : "not reported"
                );
            }
            case SOIL_PH -> evaluateNumeric(condition, request.soilPh(), weight);
            case SOIL_MOISTURE_PCT -> evaluateNumeric(condition, request.soilMoisturePct(), weight);
            case TEMPERATURE_C -> evaluateNumeric(condition, request.temperatureC(), weight);
            case HUMIDITY_PCT -> evaluateNumeric(condition, request.humidityPct(), weight);
            case SOIL_TEXTURE -> {
                String actual = request.soilTexture() == null ? "not provided" : request.soilTexture().name();
                boolean matched = request.soilTexture() != null
                        && !"ANY".equals(request.soilTexture().name())
                        && expected.equals(request.soilTexture().name());
                yield new ConditionEvaluation(condition.describe(), matched, condition.required(), weight, actual);
            }
            case GROWTH_STAGE -> {
                String actual = request.growthStage() == null ? "not provided" : request.growthStage().name();
                boolean matched = request.growthStage() != null
                        && !"ANY".equals(request.growthStage().name())
                        && expected.equals(request.growthStage().name());
                yield new ConditionEvaluation(condition.describe(), matched, condition.required(), weight, actual);
            }
        };
    }

    private ConditionEvaluation evaluateNumeric(RuleCondition condition, Double actual, int weight) {
        if (actual == null) {
            return new ConditionEvaluation(
                    condition.describe(),
                    false,
                    condition.required(),
                    weight,
                    "not provided"
            );
        }

        double expectedVal = Double.parseDouble(condition.expectedValue().trim());
        boolean matched = switch (condition.operator()) {
            case LT -> actual < expectedVal;
            case LTE -> actual <= expectedVal;
            case GT -> actual > expectedVal;
            case GTE -> actual >= expectedVal;
            case EQ -> Math.abs(actual - expectedVal) < 0.0001;
            case BETWEEN -> {
                double maxVal = Double.parseDouble(condition.expectedMaxValue().trim());
                yield actual >= expectedVal && actual <= maxVal;
            }
            case PRESENT -> true;
        };

        return new ConditionEvaluation(
                condition.describe(),
                matched,
                condition.required(),
                weight,
                String.valueOf(actual)
        );
    }

    private List<String> buildCropRangeAlerts(AnalysisRequest request, Crop crop) {
        List<String> alerts = new ArrayList<>();
        if (crop == null) {
            return alerts;
        }
        if (request.soilPh() != null) {
            if (request.soilPh() < crop.optimalPhMin()) {
                alerts.add(String.format(Locale.ROOT,
                        "Soil pH %.1f is below %s optimal range (%.1f - %.1f). Acidic soil may restrict nutrient uptake.",
                        request.soilPh(), crop.name(), crop.optimalPhMin(), crop.optimalPhMax()));
            } else if (request.soilPh() > crop.optimalPhMax()) {
                alerts.add(String.format(Locale.ROOT,
                        "Soil pH %.1f is above %s optimal range (%.1f - %.1f). Alkaline soil may lock out micronutrients.",
                        request.soilPh(), crop.name(), crop.optimalPhMin(), crop.optimalPhMax()));
            }
        }
        if (request.temperatureC() != null) {
            if (request.temperatureC() < crop.optimalTempMinC()) {
                alerts.add(String.format(Locale.ROOT,
                        "Temperature %.1f°C is below %s optimal range (%d - %d°C). Growth may slow or suffer cold stress.",
                        request.temperatureC(), crop.name(), crop.optimalTempMinC(), crop.optimalTempMaxC()));
            } else if (request.temperatureC() > crop.optimalTempMaxC()) {
                alerts.add(String.format(Locale.ROOT,
                        "Temperature %.1f°C is above %s optimal range (%d - %d°C). Heat stress risk is elevated.",
                        request.temperatureC(), crop.name(), crop.optimalTempMinC(), crop.optimalTempMaxC()));
            }
        }
        return alerts;
    }

    private List<String> buildGeneralWarnings(AnalysisRequest request, List<DiagnosisResult> matches) {
        List<String> warnings = new ArrayList<>();
        if (matches.isEmpty()) {
            warnings.add("No predefined rule reached the minimum match threshold ("
                    + minConfidenceThreshold + "%). Try adding additional observed symptoms or soil readings.");
        }
        if (request.soilPh() == null && request.soilMoisturePct() == null) {
            warnings.add("Adding soil pH and moisture readings improves rule-matching accuracy.");
        }
        return warnings;
    }
}
