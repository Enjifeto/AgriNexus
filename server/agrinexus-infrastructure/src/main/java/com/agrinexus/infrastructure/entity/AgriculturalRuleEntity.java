package com.agrinexus.infrastructure.entity;

import com.agrinexus.domain.model.ProblemCategory;
import com.agrinexus.domain.model.SeverityLevel;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "agricultural_rules")
public class AgriculturalRuleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String code;

    @Column(nullable = false, length = 200)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private ProblemCategory category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SeverityLevel severity;

    @Column(name = "crop_code", nullable = false, length = 50)
    private String cropCode;

    @Column(nullable = false, length = 1000)
    private String summary;

    @Column(nullable = false, length = 2000)
    private String recommendation;

    @Column(name = "preventive_measures", length = 2000)
    private String preventiveMeasures;

    @Column(name = "reference_source", length = 255)
    private String referenceSource;

    @Column(nullable = false)
    private boolean active;

    @OneToMany(mappedBy = "rule", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("id ASC")
    private List<RuleConditionEntity> conditions = new ArrayList<>();

    public AgriculturalRuleEntity() {
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public ProblemCategory getCategory() { return category; }
    public void setCategory(ProblemCategory category) { this.category = category; }
    public SeverityLevel getSeverity() { return severity; }
    public void setSeverity(SeverityLevel severity) { this.severity = severity; }
    public String getCropCode() { return cropCode; }
    public void setCropCode(String cropCode) { this.cropCode = cropCode; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
    public String getPreventiveMeasures() { return preventiveMeasures; }
    public void setPreventiveMeasures(String preventiveMeasures) { this.preventiveMeasures = preventiveMeasures; }
    public String getReferenceSource() { return referenceSource; }
    public void setReferenceSource(String referenceSource) { this.referenceSource = referenceSource; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public List<RuleConditionEntity> getConditions() { return conditions; }

    public void replaceConditions(List<RuleConditionEntity> newConditions) {
        this.conditions.clear();
        for (RuleConditionEntity condition : newConditions) {
            condition.setRule(this);
            this.conditions.add(condition);
        }
    }
}
