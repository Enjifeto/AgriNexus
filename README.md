# AgriNexus

A scalable, modular, **rule-based** agricultural problem analysis and advisory platform built with Java 17, Spring Boot, Flyway, MySQL (with zero-setup H2 `dev` profile), and JavaFX.

> No AI/ML models or external AI APIs are used. All recommendations are produced transparently from predefined weighted agricultural rules.

## Modules

| Module | Responsibility |
| --- | --- |
| `server/agrinexus-domain` | Pure domain records, exceptions, and `RuleAnalysisEngine` (zero framework deps) |
| `server/agrinexus-application-core` | Use cases (`AnalyzeProblemService`, `KnowledgeBaseService`, `AnalysisHistoryService`) and ports |
| `server/agrinexus-infrastructure` | JPA entities, Spring Data repositories, adapters, and Flyway migrations (`V1`, `V2`) |
| `server/agrinexus-api` | REST controllers, validated DTOs, and global error handling |
| `server/agrinexus-application` | Spring Boot entry point, DI wiring, CORS, and runtime configuration |
| `client/agrinexus-desktop` | JavaFX desktop client (Analysis, Knowledge Rules, Crops & Symptoms, History) |

## Build & Test

```bash
mvn clean test
mvn clean install
```

## Run Backend

**Option A — Zero-setup H2 (`dev` profile, in-memory MySQL mode):**

```bash
mvn -pl server/agrinexus-application spring-boot:run -Dspring-boot.run.profiles=dev
```

**Option B — MySQL 8 (default profile):**

```sql
CREATE DATABASE agrinexus;
```

Set environment variables (optional overrides shown with defaults):
- `DB_URL` (`jdbc:mysql://localhost:3306/agrinexus?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC`)
- `DB_USERNAME` (`root`)
- `DB_PASSWORD` (empty)

```bash
mvn -pl server/agrinexus-application spring-boot:run
```

Flyway automatically creates the schema and seeds **8 crops, 22 symptoms, and 21 predefined rules** across all 6 categories (`V1`, `V2`, `V3`).

## Quick Scripts & Docker

- `scripts/run-dev.ps1` — Run backend on H2 (`dev` profile)
- `scripts/run-desktop.ps1` — Run JavaFX desktop client
- `scripts/setup-mysql.sql` — Create MySQL 8 database
- `deployment/docker-compose.yml` — Run MySQL 8 + backend together

## Documentation

- [Architecture Overview](docs/architecture/overview.md)
- [Functional Requirements](docs/requirements/functional-requirements.md)
- [Database Schema](docs/database/schema.md)
- [Getting Started Guide](docs/user-guides/getting-started.md)

## Run Desktop Client

With the backend running on `http://localhost:8080`:

```bash
mvn -pl client/agrinexus-desktop javafx:run
```

Override API URL if needed: `-Dagrinexus.api.url=http://localhost:8080` (or edit the URL field in the header and click **Reconnect**).

## REST API Endpoints

- `GET /api/v1/health`
- `GET /api/v1/crops`
- `GET /api/v1/symptoms`
- `POST /api/v1/analysis`
- `GET /api/v1/analysis/history?limit=50`
- `GET /api/v1/analysis/history/{id}`
- `GET /api/v1/rules?category=&cropCode=&activeOnly=`
- `GET /api/v1/rules/{code}`
- `POST /api/v1/rules`
- `PUT /api/v1/rules/{code}`
- `PATCH /api/v1/rules/{code}/active`
- `DELETE /api/v1/rules/{code}`

> **Disclaimer:** Rule matches represent possible explanations based on predefined agricultural rules, not scientifically confirmed diagnoses. Consult a qualified agricultural professional before applying treatments.
