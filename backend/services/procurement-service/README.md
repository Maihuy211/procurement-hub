# Procurement Service (`SVC-03`)

- **Owned Modules (SRS)**: `MOD-06` (Catalog), `MOD-07` (Purchase Requisition), `MOD-08` (Purchase Planning), `MOD-10` (RFQ), `MOD-11` (Quotation), `MOD-12` (Evaluation & Supplier Award).
- **Database Ownership**: `db_procurement` (PostgreSQL 16, least-privilege role `ph_svc_03_app`).
- **Messaging**:
  - Publishes domain events to Kafka topic `ph.sourcing.events` via `outbox_events`.
  - Dispatches async notification commands to RabbitMQ exchange `ex.ph.commands` (`cmd.notification.inapp`).
- **Representative Base Project Scope**: Clean Architecture 4-layer template with `CatalogUnit` aggregate, Flyway `V1__init_procurement_foundation.sql`, ArchUnit boundary checks, `@WebMvcTest`, and `@DataJpaTest`.
- **Commands**: `../../gradlew :services:procurement-service:test`
