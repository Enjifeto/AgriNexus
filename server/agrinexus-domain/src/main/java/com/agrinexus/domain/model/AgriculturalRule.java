package com.agrinexus.domain.model;

import java.util.List;

public record AgriculturalRule(
        Long id,
        String code,
        String title,
        ProblemCategory category,
        SeverityLevel severity,
        String cropCode,
        String summary,
        String recommendation,
        String preventiveMeasures,
        String referenceSource,
        boolean active,
        List<RuleCondition> conditions
) {
    public boolean appliesToCrop(String targetCropCode) {
        if (cropCode == null || cropCode.isBlank() || "ALL".equalsIgnoreCase(cropCode)) {
            return true;
        }
        return targetCropCode != null && cropCode.equalsIgnoreCase(targetCropCode);
    }
}
