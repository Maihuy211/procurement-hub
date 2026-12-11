# identity-org-service (`SVC-01`)

- **Owned Modules (SRS)**: MOD-01, MOD-02, MOD-03, MOD-23
- **Database Ownership**: `db_identity_org` (PostgreSQL 16, least-privilege role `ph_svc_01_app`)
- **Architecture**: Clean Architecture (`domain/`, `application/`, `infrastructure/`, `presentation/`)
- **Build & Test**: `../../gradlew :services:identity-org-service:test`
