# AgriNexus Architecture

AgriNexus follows a layered, framework-independent core inspired by Clean Architecture.

```text
JavaFX Desktop (client/agrinexus-desktop)
        │  HTTP / JSON
        ▼
REST API (server/agrinexus-api)
        │
        ▼
Application Core (server/agrinexus-application-core)  ◄── ports
        │                                                    ▲
        ▼                                                    │ implements
Domain Engine (server/agrinexus-domain)      Infrastructure (server/agrinexus-infrastructure)
  - Pure Java 17 records & enums               - Spring Data JPA entities & adapters
  - RuleAnalysisEngine                         - Flyway migrations (V1, V2, V3)
  - Zero framework dependencies                - MySQL 8 / H2 (dev profile)

Wiring & Entry Point: server/agrinexus-application
```

## Key Design Decisions
- **Deterministic rule engine:** Weighted scoring with optional `required` gate conditions and operators (`PRESENT`, `EQ`, `LT`, `LTE`, `GT`, `GTE`, `BETWEEN`). No ML/AI dependencies.
- **Port/Adapter separation:** Use cases depend only on repository interfaces in `agrinexus-application-core`.
- **Transparent output:** Every `DiagnosisResult` returns a per-condition breakdown (`ConditionEvaluation`) and a clear non-diagnostic disclaimer.
- **Auditability:** Completed analyses are persisted to `analysis_history`.
