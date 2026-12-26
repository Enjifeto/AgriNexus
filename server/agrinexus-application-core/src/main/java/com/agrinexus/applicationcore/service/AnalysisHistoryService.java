package com.agrinexus.applicationcore.service;

import com.agrinexus.applicationcore.port.AnalysisHistoryRepository;
import com.agrinexus.domain.exception.ResourceNotFoundException;
import com.agrinexus.domain.model.AnalysisHistoryItem;

import java.util.List;

public class AnalysisHistoryService {

    private final AnalysisHistoryRepository historyRepository;

    public AnalysisHistoryService(AnalysisHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public List<AnalysisHistoryItem> listRecent(int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 200));
        return historyRepository.findRecent(safeLimit);
    }

    public AnalysisHistoryItem getById(Long id) {
        return historyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Analysis record not found: " + id));
    }
}
