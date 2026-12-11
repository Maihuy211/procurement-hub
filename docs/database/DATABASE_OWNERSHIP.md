# Database Ownership (Database per Service)

Each microservice owns a dedicated PostgreSQL 16 logical database and least-privilege role (`infrastructure/postgres/init/01-init-databases.sql`):

- `SVC-01`: `db_identity_org` (`ph_svc_01_app`)
- `SVC-02`: `db_supplier` (`ph_svc_02_app`)
- `SVC-03`: `db_procurement` (`ph_svc_03_app`)
- `SVC-04`: `db_approval` (`ph_svc_04_app`)
- `SVC-05`: `db_order` (`ph_svc_05_app`)
- `SVC-06`: `db_warehouse` (`ph_svc_06_app`)
- `SVC-07`: `db_finance` (`ph_svc_07_app`)
- `SVC-08`: `db_document` (`ph_svc_08_app`)
- `SVC-09`: `db_notification` (`ph_svc_09_app`)
- `SVC-10`: `db_analytics` (`ph_svc_10_app`)
- `SVC-11`: `db_ai_vector` (`ph_svc_11_app`, `pgvector` enabled)

## Rules
1. Zero cross-service SQL queries, joins, or foreign keys.
2. Each service owns its own Flyway migrations in `src/main/resources/db/migration/`.
3. Foundation infrastructure tables (`outbox_events`, `processed_events`) are distinct from SRS business entities (`ENT-001..096`).
