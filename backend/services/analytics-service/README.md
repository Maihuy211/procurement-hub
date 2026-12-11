# analytics-service (`SVC-10`)

- **Owned Modules (SRS)**: MOD-21
- **Database Ownership**: `db_analytics` (PostgreSQL 16, least-privilege role `ph_svc_10_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:analytics-service:test`
