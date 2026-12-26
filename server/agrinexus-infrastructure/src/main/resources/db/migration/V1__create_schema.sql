CREATE TABLE crops (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(50) NOT NULL UNIQUE,
    name VARCHAR(120) NOT NULL,
    scientific_name VARCHAR(160),
    family VARCHAR(120),
    optimal_ph_min DOUBLE NOT NULL,
    optimal_ph_max DOUBLE NOT NULL,
    optimal_temp_min_c INT NOT NULL,
    optimal_temp_max_c INT NOT NULL,
    water_needs VARCHAR(60),
    description VARCHAR(1000)
);

CREATE TABLE symptoms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(80) NOT NULL UNIQUE,
    name VARCHAR(140) NOT NULL,
    part_affected VARCHAR(80),
    description VARCHAR(1000)
);

CREATE TABLE agricultural_rules (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(80) NOT NULL UNIQUE,
    title VARCHAR(200) NOT NULL,
    category VARCHAR(40) NOT NULL,
    severity VARCHAR(20) NOT NULL,
    crop_code VARCHAR(50) NOT NULL,
    summary VARCHAR(1000) NOT NULL,
    recommendation VARCHAR(2000) NOT NULL,
    preventive_measures VARCHAR(2000),
    reference_source VARCHAR(255),
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE rule_conditions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rule_id BIGINT NOT NULL,
    field_name VARCHAR(40) NOT NULL,
    operator VARCHAR(20) NOT NULL,
    expected_value VARCHAR(120) NOT NULL,
    expected_max_value VARCHAR(120),
    required BOOLEAN NOT NULL DEFAULT FALSE,
    weight INT NOT NULL,
    CONSTRAINT fk_rule_conditions_rule
        FOREIGN KEY (rule_id) REFERENCES agricultural_rules(id) ON DELETE CASCADE
);

CREATE TABLE analysis_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    crop_code VARCHAR(50),
    crop_name VARCHAR(120),
    growth_stage VARCHAR(40),
    symptom_codes VARCHAR(1000),
    soil_ph DOUBLE,
    soil_moisture_pct DOUBLE,
    temperature_c DOUBLE,
    humidity_pct DOUBLE,
    soil_texture VARCHAR(40),
    top_rule_code VARCHAR(80),
    top_problem_title VARCHAR(200),
    top_confidence_score DOUBLE,
    match_count INT NOT NULL,
    analyzed_at TIMESTAMP(6) NOT NULL
);

CREATE INDEX idx_rules_crop_active ON agricultural_rules (crop_code, active);
CREATE INDEX idx_rules_category ON agricultural_rules (category);
CREATE INDEX idx_rule_conditions_rule_id ON rule_conditions (rule_id);
CREATE INDEX idx_analysis_history_analyzed_at ON analysis_history (analyzed_at);
