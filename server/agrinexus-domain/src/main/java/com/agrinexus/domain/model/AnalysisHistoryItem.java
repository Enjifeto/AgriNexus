package com.agrinexus.domain.model;

import java.time.Instant;

public record AnalysisHistoryItem(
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
