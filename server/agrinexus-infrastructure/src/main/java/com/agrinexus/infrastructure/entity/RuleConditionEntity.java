package com.agrinexus.infrastructure.entity;

import com.agrinexus.domain.model.RuleField;
import com.agrinexus.domain.model.RuleOperator;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "rule_conditions")
public class RuleConditionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "rule_id", nullable = false)
    private AgriculturalRuleEntity rule;

    @Enumerated(EnumType.STRING)
    @Column(name = "field_name", nullable = false, length = 40)
    private RuleField field;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RuleOperator operator;

    @Column(name = "expected_value", nullable = false, length = 120)
    private String expectedValue;

    @Column(name = "expected_max_value", length = 120)
    private String expectedMaxValue;

    @Column(nullable = false)
    private boolean required;

    @Column(nullable = false)
    private int weight;

    public RuleConditionEntity() {
    }

    public RuleConditionEntity(
            RuleField field,
            RuleOperator operator,
            String expectedValue,
            String expectedMaxValue,
            boolean required,
            int weight
    ) {
        this.field = field;
        this.operator = operator;
        this.expectedValue = expectedValue;
        this.expectedMaxValue = expectedMaxValue;
        this.required = required;
        this.weight = weight;
    }

    public Long getId() { return id; }
    public AgriculturalRuleEntity getRule() { return rule; }
    public void setRule(AgriculturalRuleEntity rule) { this.rule = rule; }
    public RuleField getField() { return field; }
    public RuleOperator getOperator() { return operator; }
    public String getExpectedValue() { return expectedValue; }
    public String getExpectedMaxValue() { return expectedMaxValue; }
    public boolean isRequired() { return required; }
    public int getWeight() { return weight; }
}
