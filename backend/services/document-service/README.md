# document-service (`SVC-08`)

- **Owned Modules (SRS)**: MOD-18
- **Database Ownership**: `db_document` (PostgreSQL 16, least-privilege role `ph_svc_08_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:document-service:test`
