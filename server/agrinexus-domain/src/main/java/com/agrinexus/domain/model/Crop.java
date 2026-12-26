package com.agrinexus.domain.model;

public record Crop(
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
}
