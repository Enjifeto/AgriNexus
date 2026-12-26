package com.agrinexus.domain.model;

public record Symptom(
        Long id,
        String code,
        String name,
        String partAffected,
        String description
) {
}
