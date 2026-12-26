package com.agrinexus.domain.model;

public record RuleCondition(
        Long id,
        RuleField field,
        RuleOperator operator,
        String expectedValue,
        String expectedMaxValue,
        boolean required,
        int weight
) {
    public String describe() {
        return switch (operator) {
            case PRESENT -> "Symptom present: " + expectedValue;
            case BETWEEN -> field + " between " + expectedValue + " and " + expectedMaxValue;
            case EQ -> field + " = " + expectedValue;
            case LT -> field + " < " + expectedValue;
            case LTE -> field + " <= " + expectedValue;
            case GT -> field + " > " + expectedValue;
            case GTE -> field + " >= " + expectedValue;
        };
    }
}
