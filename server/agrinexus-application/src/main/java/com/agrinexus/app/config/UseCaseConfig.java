package com.agrinexus.app.config;

import com.agrinexus.applicationcore.port.AgriculturalRuleRepository;
import com.agrinexus.applicationcore.port.AnalysisHistoryRepository;
import com.agrinexus.applicationcore.port.CropRepository;
import com.agrinexus.applicationcore.port.SymptomRepository;
import com.agrinexus.applicationcore.service.AnalysisHistoryService;
import com.agrinexus.applicationcore.service.AnalyzeProblemService;
import com.agrinexus.applicationcore.service.KnowledgeBaseService;
import com.agrinexus.domain.engine.RuleAnalysisEngine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public RuleAnalysisEngine ruleAnalysisEngine(
            @Value("${agrinexus.analysis.min-confidence-threshold:30.0}") double threshold
    ) {
        return new RuleAnalysisEngine(threshold);
    }

    @Bean
    public AnalyzeProblemService analyzeProblemService(
            CropRepository cropRepository,
            SymptomRepository symptomRepository,
            AgriculturalRuleRepository ruleRepository,
            AnalysisHistoryRepository historyRepository,
            RuleAnalysisEngine ruleAnalysisEngine
    ) {
        return new AnalyzeProblemService(
                cropRepository,
                symptomRepository,
                ruleRepository,
                historyRepository,
                ruleAnalysisEngine
        );
    }

    @Bean
    public KnowledgeBaseService knowledgeBaseService(
            CropRepository cropRepository,
            SymptomRepository symptomRepository,
            AgriculturalRuleRepository ruleRepository
    ) {
        return new KnowledgeBaseService(cropRepository, symptomRepository, ruleRepository);
    }

    @Bean
    public AnalysisHistoryService analysisHistoryService(AnalysisHistoryRepository historyRepository) {
        return new AnalysisHistoryService(historyRepository);
    }
}
