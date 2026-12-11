# warehouse-service (`SVC-06`)

- **Owned Modules (SRS)**: MOD-15
- **Database Ownership**: `db_warehouse` (PostgreSQL 16, least-privilege role `ph_svc_06_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:warehouse-service:test`
