# approval-service (`SVC-04`)

- **Owned Modules (SRS)**: MOD-09
- **Database Ownership**: `db_approval` (PostgreSQL 16, least-privilege role `ph_svc_04_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:approval-service:test`
