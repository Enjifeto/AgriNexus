package com.agrinexus.infrastructure.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "crops")
public class CropEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String code;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(name = "scientific_name", length = 160)
    private String scientificName;

    @Column(length = 120)
    private String family;

    @Column(name = "optimal_ph_min", nullable = false)
    private double optimalPhMin;

    @Column(name = "optimal_ph_max", nullable = false)
    private double optimalPhMax;

    @Column(name = "optimal_temp_min_c", nullable = false)
    private int optimalTempMinC;

    @Column(name = "optimal_temp_max_c", nullable = false)
    private int optimalTempMaxC;

    @Column(name = "water_needs", length = 60)
    private String waterNeeds;

    @Column(length = 1000)
    private String description;

    protected CropEntity() {
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getScientificName() { return scientificName; }
    public String getFamily() { return family; }
    public double getOptimalPhMin() { return optimalPhMin; }
    public double getOptimalPhMax() { return optimalPhMax; }
    public int getOptimalTempMinC() { return optimalTempMinC; }
    public int getOptimalTempMaxC() { return optimalTempMaxC; }
    public String getWaterNeeds() { return waterNeeds; }
    public String getDescription() { return description; }
}
