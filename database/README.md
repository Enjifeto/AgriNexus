# Database Artifacts

The authoritative, versioned schema and seed scripts executed automatically by Flyway live in:

- `server/agrinexus-infrastructure/src/main/resources/db/migration/V1__create_schema.sql`
- `server/agrinexus-infrastructure/src/main/resources/db/migration/V2__seed_knowledge_base.sql`
- `server/agrinexus-infrastructure/src/main/resources/db/migration/V3__expand_knowledge_base.sql`

Keeping Flyway migrations as the single source of truth avoids drift between manual SQL copies and runtime startup.
For creating an empty MySQL database before starting the backend, use `scripts/setup-mysql.sql`.
