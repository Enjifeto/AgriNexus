package com.agrinexus.infrastructure.adapter;

import com.agrinexus.applicationcore.port.AnalysisHistoryRepository;
import com.agrinexus.domain.model.AnalysisHistoryItem;
import com.agrinexus.infrastructure.entity.AnalysisHistoryEntity;
import com.agrinexus.infrastructure.repository.SpringDataAnalysisHistoryRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaAnalysisHistoryRepositoryAdapter implements AnalysisHistoryRepository {

    private final SpringDataAnalysisHistoryRepository repository;

    public JpaAnalysisHistoryRepositoryAdapter(SpringDataAnalysisHistoryRepository repository) {
        this.repository = repository;
    }

    @Override
    public AnalysisHistoryItem save(AnalysisHistoryItem item) {
        AnalysisHistoryEntity saved = repository.save(new AnalysisHistoryEntity(
                item.cropCode(),
                item.cropName(),
                item.growthStage(),
                item.symptomCodes(),
                item.soilPh(),
                item.soilMoisturePct(),
                item.temperatureC(),
                item.humidityPct(),
                item.soilTexture(),
                item.topRuleCode(),
                item.topProblemTitle(),
                item.topConfidenceScore(),
                item.matchCount(),
                item.analyzedAt()
        ));
        return toDomain(saved);
    }

    @Override
    public List<AnalysisHistoryItem> findRecent(int limit) {
        return repository.findAllByOrderByAnalyzedAtDesc(PageRequest.of(0, limit)).stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<AnalysisHistoryItem> findById(Long id) {
        return repository.findById(id).map(this::toDomain);
    }

    private AnalysisHistoryItem toDomain(AnalysisHistoryEntity e) {
        return new AnalysisHistoryItem(
                e.getId(),
                e.getCropCode(),
                e.getCropName(),
                e.getGrowthStage(),
                e.getSymptomCodes(),
                e.getSoilPh(),
                e.getSoilMoisturePct(),
                e.getTemperatureC(),
                e.getHumidityPct(),
                e.getSoilTexture(),
                e.getTopRuleCode(),
                e.getTopProblemTitle(),
                e.getTopConfidenceScore(),
                e.getMatchCount(),
                e.getAnalyzedAt()
        );
    }
}
