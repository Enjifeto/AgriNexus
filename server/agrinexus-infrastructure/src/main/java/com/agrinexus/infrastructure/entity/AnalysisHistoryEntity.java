package com.agrinexus.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "analysis_history")
public class AnalysisHistoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "crop_code", length = 50)
    private String cropCode;

    @Column(name = "crop_name", length = 120)
    private String cropName;

    @Column(name = "growth_stage", length = 40)
    private String growthStage;

    @Column(name = "symptom_codes", length = 1000)
    private String symptomCodes;

    @Column(name = "soil_ph")
    private Double soilPh;

    @Column(name = "soil_moisture_pct")
    private Double soilMoisturePct;

    @Column(name = "temperature_c")
    private Double temperatureC;

    @Column(name = "humidity_pct")
    private Double humidityPct;

    @Column(name = "soil_texture", length = 40)
    private String soilTexture;

    @Column(name = "top_rule_code", length = 80)
    private String topRuleCode;

    @Column(name = "top_problem_title", length = 200)
    private String topProblemTitle;

    @Column(name = "top_confidence_score")
    private Double topConfidenceScore;

    @Column(name = "match_count", nullable = false)
    private int matchCount;

    @Column(name = "analyzed_at", nullable = false)
    private Instant analyzedAt;

    public AnalysisHistoryEntity() {
    }

    public AnalysisHistoryEntity(
            String cropCode,
            String cropName,
            String growthStage,
            String symptomCodes,
            Double soilPh,
            Double soilMoisturePct,
            Double temperatureC,
            Double humidityPct,
            String soilTexture,
            String topRuleCode,
            String topProblemTitle,
            Double topConfidenceScore,
            int matchCount,
            Instant analyzedAt
    ) {
        this.cropCode = cropCode;
        this.cropName = cropName;
        this.growthStage = growthStage;
        this.symptomCodes = symptomCodes;
        this.soilPh = soilPh;
        this.soilMoisturePct = soilMoisturePct;
        this.temperatureC = temperatureC;
        this.humidityPct = humidityPct;
        this.soilTexture = soilTexture;
        this.topRuleCode = topRuleCode;
        this.topProblemTitle = topProblemTitle;
        this.topConfidenceScore = topConfidenceScore;
        this.matchCount = matchCount;
        this.analyzedAt = analyzedAt;
    }

    public Long getId() { return id; }
    public String getCropCode() { return cropCode; }
    public String getCropName() { return cropName; }
    public String getGrowthStage() { return growthStage; }
    public String getSymptomCodes() { return symptomCodes; }
    public Double getSoilPh() { return soilPh; }
    public Double getSoilMoisturePct() { return soilMoisturePct; }
    public Double getTemperatureC() { return temperatureC; }
    public Double getHumidityPct() { return humidityPct; }
    public String getSoilTexture() { return soilTexture; }
    public String getTopRuleCode() { return topRuleCode; }
    public String getTopProblemTitle() { return topProblemTitle; }
    public Double getTopConfidenceScore() { return topConfidenceScore; }
    public int getMatchCount() { return matchCount; }
    public Instant getAnalyzedAt() { return analyzedAt; }
}
