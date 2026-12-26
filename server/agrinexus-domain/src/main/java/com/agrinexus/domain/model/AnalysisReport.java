package com.agrinexus.domain.model;

import java.time.Instant;
import java.util.List;

public record AnalysisReport(
        Long analysisId,
        String cropCode,
        String cropName,
        Instant analyzedAt,
        List<DiagnosisResult> matches,
        List<String> soilAlerts,
        List<String> generalWarnings,
        String disclaimer
) {
}
