package com.agrinexus.applicationcore.port;

import com.agrinexus.domain.model.AnalysisHistoryItem;

import java.util.List;
import java.util.Optional;

public interface AnalysisHistoryRepository {
    AnalysisHistoryItem save(AnalysisHistoryItem item);

    List<AnalysisHistoryItem> findRecent(int limit);

    Optional<AnalysisHistoryItem> findById(Long id);
}
