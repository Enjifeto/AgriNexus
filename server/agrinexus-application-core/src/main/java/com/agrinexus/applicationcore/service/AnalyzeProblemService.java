package com.agrinexus.applicationcore.service;

import com.agrinexus.applicationcore.port.AgriculturalRuleRepository;
import com.agrinexus.applicationcore.port.AnalysisHistoryRepository;
import com.agrinexus.applicationcore.port.CropRepository;
import com.agrinexus.applicationcore.port.SymptomRepository;
import com.agrinexus.domain.engine.RuleAnalysisEngine;
import com.agrinexus.domain.exception.DomainValidationException;
import com.agrinexus.domain.exception.ResourceNotFoundException;
import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.AnalysisHistoryItem;
import com.agrinexus.domain.model.AnalysisReport;
import com.agrinexus.domain.model.AnalysisRequest;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.domain.model.DiagnosisResult;

import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class AnalyzeProblemService {

    private final CropRepository cropRepository;
    private final SymptomRepository symptomRepository;
    private final AgriculturalRuleRepository ruleRepository;
    private final AnalysisHistoryRepository historyRepository;
    private final RuleAnalysisEngine analysisEngine;

    public AnalyzeProblemService(
            CropRepository cropRepository,
            SymptomRepository symptomRepository,
            AgriculturalRuleRepository ruleRepository,
            AnalysisHistoryRepository historyRepository,
            RuleAnalysisEngine analysisEngine
    ) {
        this.cropRepository = cropRepository;
        this.symptomRepository = symptomRepository;
        this.ruleRepository = ruleRepository;
        this.historyRepository = historyRepository;
        this.analysisEngine = analysisEngine;
    }

    public AnalysisReport analyze(AnalysisRequest request) {
        analysisEngine.validateRequest(request);

        Crop crop = null;
        String normalizedCropCode = null;
        if (request.cropCode() != null && !request.cropCode().isBlank()) {
            normalizedCropCode = request.cropCode().trim().toUpperCase(Locale.ROOT);
            final String codeForLookup = normalizedCropCode;
            crop = cropRepository.findByCode(codeForLookup)
                    .orElseThrow(() -> new ResourceNotFoundException("Unknown crop code: " + codeForLookup));
        }

        Set<String> normalizedSymptoms = request.symptomCodes().stream()
                .filter(s -> s != null && !s.isBlank())
                .map(s -> s.trim().toUpperCase(Locale.ROOT))
                .collect(Collectors.toSet());

        if (!normalizedSymptoms.isEmpty()) {
            Set<String> knownCodes = symptomRepository.findByCodes(normalizedSymptoms).stream()
                    .map(s -> s.code().toUpperCase(Locale.ROOT))
                    .collect(Collectors.toSet());
            List<String> unknown = normalizedSymptoms.stream()
                    .filter(code -> !knownCodes.contains(code))
                    .sorted()
                    .toList();
            if (!unknown.isEmpty()) {
                throw new DomainValidationException("Unknown symptom code(s): " + String.join(", ", unknown));
            }
        }

        AnalysisRequest normalizedRequest = new AnalysisRequest(
                normalizedCropCode,
                request.growthStage(),
                normalizedSymptoms,
                request.soilPh(),
                request.soilMoisturePct(),
                request.temperatureC(),
                request.humidityPct(),
                request.soilTexture(),
                request.notes()
        );

        List<AgriculturalRule> rules = ruleRepository.findActiveForCrop(normalizedCropCode);
        AnalysisReport report = analysisEngine.analyze(normalizedRequest, crop, rules);

        DiagnosisResult top = report.matches().isEmpty() ? null : report.matches().get(0);
        AnalysisHistoryItem saved = historyRepository.save(new AnalysisHistoryItem(
                null,
                report.cropCode(),
                report.cropName(),
                normalizedRequest.growthStage() != null ? normalizedRequest.growthStage().name() : null,
                normalizedSymptoms.stream().sorted().collect(Collectors.joining(",")),
                normalizedRequest.soilPh(),
                normalizedRequest.soilMoisturePct(),
                normalizedRequest.temperatureC(),
                normalizedRequest.humidityPct(),
                normalizedRequest.soilTexture() != null ? normalizedRequest.soilTexture().name() : null,
                top != null ? top.ruleCode() : null,
                top != null ? top.title() : null,
                top != null ? top.confidenceScore() : null,
                report.matches().size(),
                report.analyzedAt()
        ));

        return new AnalysisReport(
                saved.id(),
                report.cropCode(),
                report.cropName(),
                report.analyzedAt(),
                report.matches(),
                report.soilAlerts(),
                report.generalWarnings(),
                report.disclaimer()
        );
    }
}
