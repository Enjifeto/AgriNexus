package com.agrinexus.api.dto;

import com.agrinexus.domain.model.AnalysisRequest;
import com.agrinexus.domain.model.GrowthStage;
import com.agrinexus.domain.model.SoilTexture;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record AnalysisApiRequest(
        String cropCode,
        GrowthStage growthStage,
        Set<String> symptomCodes,
        @DecimalMin(value = "0.0", message = "Soil pH must be >= 0.0")
        @DecimalMax(value = "14.0", message = "Soil pH must be <= 14.0")
        Double soilPh,
        @DecimalMin(value = "0.0", message = "Soil moisture must be >= 0.0")
        @DecimalMax(value = "100.0", message = "Soil moisture must be <= 100.0")
        Double soilMoisturePct,
        @DecimalMin(value = "-30.0", message = "Temperature must be >= -30.0")
        @DecimalMax(value = "60.0", message = "Temperature must be <= 60.0")
        Double temperatureC,
        @DecimalMin(value = "0.0", message = "Humidity must be >= 0.0")
        @DecimalMax(value = "100.0", message = "Humidity must be <= 100.0")
        Double humidityPct,
        SoilTexture soilTexture,
        @Size(max = 1000, message = "Notes must be at most 1000 characters")
        String notes
) {
    public AnalysisRequest toDomain() {
        return new AnalysisRequest(
                cropCode,
                growthStage,
                symptomCodes,
                soilPh,
                soilMoisturePct,
                temperatureC,
                humidityPct,
                soilTexture,
                notes
        );
    }
}
