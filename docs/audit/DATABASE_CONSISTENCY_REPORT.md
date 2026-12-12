# DATABASE_CONSISTENCY_REPORT.md

- **Audit Date**: `2026-12-11`
- **Task ID**: `UH-005` (Stage C — Database per Service & Schema Consistency Check)
- **Authoritative Baseline**: `Procurement_Hub_SRS.pdf` v2.2 (`Ch. 10`, `Ch. 15.6`, `Appendix F`, `Appendix K`) & `DEC-001`, `DEC-004`, `DEC-005`

---

## 1. Logical Databases & Privilege Model (`01-init-databases.sql`)

| Check Area | SRS v2.2 Requirement | Current Repository Reality | Finding & Target Task |
|---|---|---|---|
| **11 Logical DBs Provisioned** | `db_identity_org`..`db_ai_vector` (`pgvector` on `db_ai_vector`). | Verified `infrastructure/postgres/init/01-init-databases.sql` creates all 11 DBs and runs `CREATE EXTENSION IF NOT EXISTS vector` on `db_ai_vector` (`DEC-001` compliant). | **CONSISTENT WITH `DEC-001`** |
| **Least-Privilege Role Separation (`CONF-007`, `SEC-019`)** | Separate DDL `ph_svc_XX_migrator` vs runtime DML `ph_svc_XX_app`; revoke `UPDATE/DELETE/TRUNCATE` on append-only `audit_logs`, `budget_transactions`, `document_access_logs`. | `01-init-databases.sql` creates only `ph_svc_01_app`..`ph_svc_11_app` and sets each as **`OWNER`** of its database (full DDL privileges; zero `REVOKE` guards). | **DRIFT RECORDED (`T02`, `T29`)** — Do NOT restructure DB roles unapproved in Stage C (`Part 3`); enforce in `T02`. |
| **Cross-Service SQL Foreign Keys** | **0** SQL FKs or cross-DB joins (`NFR-MAINT-001`, `NFR-DATA-001`). | Inspected all `10` `V1__init_*_foundation.sql` files: **0 cross-service FKs** (`9` services have only 6-line `processed_events`; `SVC-03` has `catalog_units`, `outbox_events`, `processed_events`). | **CLEAN (`0` violations)** |

---

## 2. Schema Alignment vs SRS `ENT-001`..`ENT-096`

| Table / Migration | SRS Entity ID & Target Definition | Current Baseline Definition (`V1__*.sql`) | Consistency Finding |
|---|---|---|---|
| `catalog_units` (`db_procurement`) | **`ENT-032 product_units`**: nullable `tenant_id`, `code VARCHAR(20)`, `name VARCHAR(80)`, soft-delete (`deleted_at`), audit columns (`updated_at`, `created_by`, `updated_by`), partial unique `WHERE deleted_at IS NULL`. | `catalog_units`: `tenant_id NOT NULL`, `code VARCHAR(32)`, `name VARCHAR(120)`, `is_active`, no `deleted_at`/`updated_at` (`V1__init_procurement_foundation.sql`). | **LEGACY `v2.0` DRIFT** -> Validate mapping in `LEGACY_MAPPING_VALIDATION.md`; migrate inside `T18` without premature Stage C schema breaking changes. |
| `outbox_events` (`db_procurement`) | **`ENT-091 outbox_events`**: PK `id` (`= eventId`), nullable `tenant_id`, `schema_version DEFAULT '1.0'`, `payload_json JSONB`, `next_retry_at`, index `(status, next_retry_at)`, query `FOR UPDATE SKIP LOCKED`. | PK `event_id`, `tenant_id NOT NULL`, `payload_json TEXT`, omits `schema_version` & `next_retry_at`; `OutboxRelayScheduler` queries without `SKIP LOCKED`. | **PARTIAL / LEGACY DRIFT** -> Implement canonical `Outbox` contract types in `:shared-kernel`; apply DDL/relay migration in `T04`. |
| `processed_events` (`10` Java DBs) | **`ENT-092 processed_events`**: `id UUID PK`, `consumer_group VARCHAR(80)`, `event_id UUID`, `event_type VARCHAR(80)`, `tenant_id UUID NULL`, `processed_at`, `CONSTRAINT UQ_PROCESSED_EVT UNIQUE (consumer_group, event_id)`. | Composite `PRIMARY KEY (event_id, consumer_group)`, omits `id`, `event_type`, `tenant_id`. | **LEGACY `v2.0` DRIFT** -> Preserve working `SVC-09` H2 dedup test (`H-22`); standardize schema in `T04`. |
| `platform_users`, `tenants`, `users`, `audit_logs` (`db_identity_org`) | `ENT-001..015`, `ENT-089` (incl. `CHK_PLAT_MFA_REQUIRED` per `DEC-005`). | Absent (`SVC-01` `V1` contains only `processed_events`). | **UNIMPLEMENTED (`T02`, `T08`, `T09`)** |
| Remaining ~91 domain entities | `ENT-016..090`, `ENT-093..096`. | Absent across `SVC-01..08`, `SVC-10..11`. | **UNIMPLEMENTED (`T02`–`T62` MVP / `F10` Phase 2)** |
