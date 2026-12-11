# order-service (`SVC-05`)

- **Owned Modules (SRS)**: MOD-13, MOD-14
- **Database Ownership**: `db_order` (PostgreSQL 16, least-privilege role `ph_svc_05_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:order-service:test`
