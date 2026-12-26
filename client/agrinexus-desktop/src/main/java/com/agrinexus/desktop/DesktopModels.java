package com.agrinexus.desktop;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.util.List;
import java.util.Set;

public final class DesktopModels {

    private DesktopModels() {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record CropDto(
            Long id,
            String code,
            String name,
            String scientificName,
            String family,
            double optimalPhMin,
            double optimalPhMax,
            int optimalTempMinC,
            int optimalTempMaxC,
            String waterNeeds,
            String description
    ) {
        @Override
        public String toString() {
            return name == null ? code : name;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record SymptomDto(
            Long id,
            String code,
            String name,
            String partAffected,
            String description
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RuleConditionDto(
            String field,
            String operator,
            String expectedValue,
            String expectedMaxValue,
            boolean required,
            int weight
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RuleDto(
            Long id,
            String code,
            String title,
            String category,
            String severity,
            String cropCode,
            String summary,
            String recommendation,
            String preventiveMeasures,
            String referenceSource,
            boolean active,
            List<RuleConditionDto> conditions
    ) {
    }

    public record RuleCreateDto(
            String code,
            String title,
            String category,
            String severity,
            String cropCode,
            String summary,
            String recommendation,
            String preventiveMeasures,
            String referenceSource,
            boolean active,
            List<RuleConditionDto> conditions
    ) {
    }

    public record AnalysisRequestDto(
            String cropCode,
            String growthStage,
            Set<String> symptomCodes,
            Double soilPh,
            Double soilMoisturePct,
            Double temperatureC,
            Double humidityPct,
            String soilTexture,
            String notes
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ConditionEvalDto(
            String description,
            boolean matched,
            boolean required,
            int weight,
            String actualValue
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record DiagnosisDto(
            String ruleCode,
            String title,
            String category,
            String severity,
            double confidenceScore,
            int matchedConditions,
            int totalConditions,
            int matchedWeight,
            int totalWeight,
            String summary,
            String recommendation,
            String preventiveMeasures,
            String referenceSource,
            List<ConditionEvalDto> evaluations
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AnalysisReportDto(
            Long analysisId,
            String cropCode,
            String cropName,
            Instant analyzedAt,
            List<DiagnosisDto> matches,
            List<String> soilAlerts,
            List<String> generalWarnings,
            String disclaimer
    ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HistoryDto(
            Long id,
            String cropCode,
            String cropName,
            String growthStage,
            String symptomCodes,
            Double soilPh,
            Double soilMoisturePct,
            Double temperatureC,
            Double humidityPct,
            String soilTexture,
            String topRuleCode,
            String topProblemTitle,
            Double topConfidenceScore,
            int matchCount,
            Instant analyzedAt
    ) {
    }
}
