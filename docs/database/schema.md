# Database Schema

Flyway manages schema and seed data automatically under `server/agrinexus-infrastructure/src/main/resources/db/migration/`:

- `V1__create_schema.sql` — Creates 5 tables:
  - `crops` — Crop profiles with optimal pH and temperature ranges.
  - `symptoms` — Catalog of observable symptom codes.
  - `agricultural_rules` — Rule metadata, severity, category, recommendation, prevention, reference, and active flag.
  - `rule_conditions` — Weighted rule conditions (`field_name`, `operator`, `expected_value`, `expected_max_value`, `required`, `weight`) with `ON DELETE CASCADE`.
  - `analysis_history` — Persisted log of analysis runs and top match summary.
- `V2__seed_knowledge_base.sql` — Initial 6 crops, 18 symptoms, and 14 rules.
- `V3__expand_knowledge_base.sql` — Additional 2 crops, 4 symptoms, and 7 rules (total: **8 crops, 22 symptoms, 21 rules**).

All migrations are written to stay compatible with both **MySQL 8** and **H2 (`MODE=MySQL`)**.
