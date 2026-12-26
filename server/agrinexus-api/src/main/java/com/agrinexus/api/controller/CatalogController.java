package com.agrinexus.api.controller;

import com.agrinexus.applicationcore.service.KnowledgeBaseService;
import com.agrinexus.domain.model.Crop;
import com.agrinexus.domain.model.Symptom;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class CatalogController {

    private final KnowledgeBaseService knowledgeBaseService;

    public CatalogController(KnowledgeBaseService knowledgeBaseService) {
        this.knowledgeBaseService = knowledgeBaseService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "service", "AgriNexus");
    }

    @GetMapping("/crops")
    public List<Crop> listCrops() {
        return knowledgeBaseService.listCrops();
    }

    @GetMapping("/symptoms")
    public List<Symptom> listSymptoms() {
        return knowledgeBaseService.listSymptoms();
    }
}
