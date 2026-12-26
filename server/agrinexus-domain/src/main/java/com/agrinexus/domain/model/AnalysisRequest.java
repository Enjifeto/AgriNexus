package com.agrinexus.domain.model;

import java.util.Set;

public record AnalysisRequest(
        String cropCode,
        GrowthStage growthStage,
        Set<String> symptomCodes,
        Double soilPh,
        Double soilMoisturePct,
        Double temperatureC,
        Double humidityPct,
        SoilTexture soilTexture,
        String notes
) {
    public AnalysisRequest {
        symptomCodes = symptomCodes == null ? Set.of() : Set.copyOf(symptomCodes);
    }
}
