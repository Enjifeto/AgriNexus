package com.agrinexus.api.dto;

import jakarta.validation.constraints.NotNull;

public record RuleActivePatchRequest(
        @NotNull(message = "active flag is required")
        Boolean active
) {
}
