package com.agrinexus.api.dto;

import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.ProblemCategory;
import com.agrinexus.domain.model.SeverityLevel;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RuleApiRequest(
        @NotBlank(message = "Rule code is required")
        String code,
        @NotBlank(message = "Rule title is required")
        String title,
        @NotNull(message = "Rule category is required")
        ProblemCategory category,
        @NotNull(message = "Rule severity is required")
        SeverityLevel severity,
        String cropCode,
        @NotBlank(message = "Rule summary is required")
        String summary,
        @NotBlank(message = "Rule recommendation is required")
        String recommendation,
        String preventiveMeasures,
        String referenceSource,
        Boolean active,
        @NotEmpty(message = "At least one condition is required")
        @Valid
        List<RuleConditionApiDto> conditions
) {
    public AgriculturalRule toDomain() {
        return new AgriculturalRule(
                null,
                code,
                title,
                category,
                severity,
                cropCode,
                summary,
                recommendation,
                preventiveMeasures,
                referenceSource,
                active == null || active,
                conditions.stream().map(RuleConditionApiDto::toDomain).toList()
        );
    }
}
