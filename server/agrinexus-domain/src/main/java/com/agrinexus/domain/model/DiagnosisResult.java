package com.agrinexus.domain.model;

import java.util.List;

public record DiagnosisResult(
        String ruleCode,
        String title,
        ProblemCategory category,
        SeverityLevel severity,
        double confidenceScore,
        int matchedConditions,
        int totalConditions,
        int matchedWeight,
        int totalWeight,
        String summary,
        String recommendation,
        String preventiveMeasures,
        String referenceSource,
        List<ConditionEvaluation> evaluations
) {
}
