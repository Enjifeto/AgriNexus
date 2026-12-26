package com.agrinexus.api.dto;

import com.agrinexus.domain.model.RuleCondition;
import com.agrinexus.domain.model.RuleField;
import com.agrinexus.domain.model.RuleOperator;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RuleConditionApiDto(
        @NotNull(message = "Condition field is required")
        RuleField field,
        @NotNull(message = "Condition operator is required")
        RuleOperator operator,
        @NotBlank(message = "Condition expectedValue is required")
        String expectedValue,
        String expectedMaxValue,
        boolean required,
        @Min(value = 1, message = "Condition weight must be >= 1")
        int weight
) {
    public RuleCondition toDomain() {
        return new RuleCondition(null, field, operator, expectedValue, expectedMaxValue, required, weight);
    }
}
