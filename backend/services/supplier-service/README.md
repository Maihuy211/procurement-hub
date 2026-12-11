# supplier-service (`SVC-02`)

- **Owned Modules (SRS)**: MOD-05, MOD-20
- **Database Ownership**: `db_supplier` (PostgreSQL 16, least-privilege role `ph_svc_02_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:supplier-service:test`
