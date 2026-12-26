package com.agrinexus.api.controller;

import com.agrinexus.api.dto.AnalysisApiRequest;
import com.agrinexus.applicationcore.service.AnalysisHistoryService;
import com.agrinexus.applicationcore.service.AnalyzeProblemService;
import com.agrinexus.domain.model.AnalysisHistoryItem;
import com.agrinexus.domain.model.AnalysisReport;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/analysis")
public class AnalysisController {

    private final AnalyzeProblemService analyzeProblemService;
    private final AnalysisHistoryService historyService;

    public AnalysisController(
            AnalyzeProblemService analyzeProblemService,
            AnalysisHistoryService historyService
    ) {
        this.analyzeProblemService = analyzeProblemService;
        this.historyService = historyService;
    }

    @PostMapping
    public AnalysisReport analyze(@Valid @RequestBody AnalysisApiRequest request) {
        return analyzeProblemService.analyze(request.toDomain());
    }

    @GetMapping("/history")
    public List<AnalysisHistoryItem> history(@RequestParam(defaultValue = "50") int limit) {
        return historyService.listRecent(limit);
    }

    @GetMapping("/history/{id}")
    public AnalysisHistoryItem historyById(@PathVariable Long id) {
        return historyService.getById(id);
    }
}
