# finance-service (`SVC-07`)

- **Owned Modules (SRS)**: MOD-04, MOD-16, MOD-17
- **Database Ownership**: `db_finance` (PostgreSQL 16, least-privilege role `ph_svc_07_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:finance-service:test`
