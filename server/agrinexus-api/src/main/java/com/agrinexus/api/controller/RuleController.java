package com.agrinexus.api.controller;

import com.agrinexus.api.dto.RuleActivePatchRequest;
import com.agrinexus.api.dto.RuleApiRequest;
import com.agrinexus.applicationcore.service.KnowledgeBaseService;
import com.agrinexus.domain.model.AgriculturalRule;
import com.agrinexus.domain.model.ProblemCategory;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/rules")
public class RuleController {

    private final KnowledgeBaseService knowledgeBaseService;

    public RuleController(KnowledgeBaseService knowledgeBaseService) {
        this.knowledgeBaseService = knowledgeBaseService;
    }

    @GetMapping
    public List<AgriculturalRule> listRules(
            @RequestParam(required = false) ProblemCategory category,
            @RequestParam(required = false) String cropCode,
            @RequestParam(required = false) Boolean activeOnly
    ) {
        return knowledgeBaseService.listRules(category, cropCode, activeOnly);
    }

    @GetMapping("/{code}")
    public AgriculturalRule getRule(@PathVariable String code) {
        return knowledgeBaseService.getRuleByCode(code);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgriculturalRule createRule(@Valid @RequestBody RuleApiRequest request) {
        return knowledgeBaseService.createRule(request.toDomain());
    }

    @PutMapping("/{code}")
    public AgriculturalRule updateRule(
            @PathVariable String code,
            @Valid @RequestBody RuleApiRequest request
    ) {
        return knowledgeBaseService.updateRule(code, request.toDomain());
    }

    @PatchMapping("/{code}/active")
    public AgriculturalRule toggleRule(
            @PathVariable String code,
            @Valid @RequestBody RuleActivePatchRequest request
    ) {
        return knowledgeBaseService.setRuleActive(code, request.active());
    }

    @DeleteMapping("/{code}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRule(@PathVariable String code) {
        knowledgeBaseService.deleteRule(code);
    }
}
