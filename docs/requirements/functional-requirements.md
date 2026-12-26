# Functional Requirements (First Draft)

1. **Problem Analysis (`POST /api/v1/analysis`)**
   - Accept optional crop, growth stage, soil texture, soil pH, soil moisture %, temperature °C, humidity %, and observed symptom codes.
   - Reject empty input (must provide at least one symptom or numeric reading) and out-of-range readings.
   - Match active rules applicable to the selected crop (`ALL` or exact crop code).
   - Rank matches by weighted confidence score, severity ordinal, matched condition count, and rule code.
   - Flag crop optimal pH and temperature range deviations as alerts.
   - Persist each analysis result into `analysis_history`.

2. **Knowledge Base Management (`/api/v1/rules`, `/api/v1/crops`, `/api/v1/symptoms`)**
   - List supported crops and observable symptoms.
   - Filter rules by `category`, `cropCode`, and `activeOnly`.
   - Create, update, activate/deactivate, and delete rules with validation.

3. **Analysis History (`GET /api/v1/analysis/history`)**
   - Return recent analyses (bounded `1..200`, default `50`) and single-record lookup by ID.

4. **Desktop Client (`client/agrinexus-desktop`)**
   - Problem Analysis workspace with symptom filter, numeric validation, color-coded severity badges, progress bar, and expandable condition breakdown.
   - Knowledge Rules manager with filter, inspection pane, add dialog, toggle active, and delete.
   - Crops & Symptoms reference catalog and Analysis History table.
