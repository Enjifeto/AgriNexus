package com.agrinexus.domain.model;

public record ConditionEvaluation(
        String description,
        boolean matched,
        boolean required,
        int weight,
        String actualValue
) {
}
