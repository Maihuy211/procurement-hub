# FOUNDATION_REPAIR_PLAN.md

- **Date**: `2026-12-11`
- **Task ID**: `UH-006` (Stage C — Safe Foundation Repair Plan)
- **Prerequisite Baseline Commit**: `5c0ed9b` (`baseline/pre-repair`)

---

## 1. Authorized Safe Repairs (Foundation-Only Scope)

| Step | Files Target | Exact Change | Verification Command |
|---|---|---|---|
| **R1 — Git Ignore Hygiene** | `.gitignore` | Add `backend/**/.gradle/`, `.harness/storage/*.db*`, `.harness/logs/`, `.harness/runtime/`, `frontend/*.tsbuildinfo` so Harness runtime & Gradle locks stay untracked. | `git status --short` |
| **R2 — Windows Gradle Wrapper (`GAP-FND-01`)** | `backend/gradlew.bat` | Resolve `DIRNAME` via 8.3 short path `%~sdp0` (immune to NFD Unicode `Tài liệu`) and add fallback OpenJDK 21 / `PATH` `java.exe` lookup when host `JAVA_HOME` points to a non-existent directory. | `cd backend && .\gradlew.bat test --no-daemon --rerun-tasks` |
| **R3 — Technical `:shared-kernel` Module (`DEC-003`, `GAP-FND-03`)** | `backend/settings.gradle`, `backend/shared-kernel/build.gradle`, `src/main/...`, `src/test/...` | Create pure technical infrastructure library (`InternalHeaders`, `SignedInternalContext`, `SignedInternalContextCodec` HMAC-SHA256, `TenantContextHolder`, SRS `12.6` `ErrorEnvelope` + Appendix J `ErrorCodes`, SRS `12.12` `EventEnvelope`, technical `OutboxRecordMetadata` / `AuditEventPayload`) + unit tests. Zero domain entities. | `cd backend && .\gradlew.bat :shared-kernel:test test --no-daemon --rerun-tasks` |
| **R4 — Canonical Envelope Schemas (`GAP-FND-06`)** | `contracts/schemas/error-envelope.v1.json`, `contracts/schemas/event-envelope.v1.json`, `contracts/events/ph.sourcing.events.catalog-unit-registered.v1.json`, `tests/contract/validate_contracts.py` | Align Error Envelope schema to SRS `12.6` (`fieldErrors` list of `{field, message}`), align Event Envelope schema + sample event to SRS `12.12` (`schemaVersion: "1.0"`, all `10` fields), and upgrade `validate_contracts.py` to execute real `jsonschema.validate()` checks alongside existing OpenAPI/AsyncAPI checks. | `python tests/contract/validate_contracts.py` |
| **R5 — Messaging & Compose Infra Config (`GAP-FND-07`)** | `docker-compose.yml`, `infrastructure/kafka/init-topics.sh` | Configure dual Kafka KRaft listeners (`INTERNAL://kafka:29092` + `EXTERNAL://localhost:9092`), mark `data_net` internal safety notes/structure properly without breaking host dev scripts, and add `ph.analytics.events` + all missing `.dlt` topics to `init-topics.sh`. | `docker compose config --quiet` (+ bash syntax check on `init-topics.sh`) |
| **R6 — Baseline Status Correction (`GAP-FND-10`, `CONF-014`)** | `BASE_PROJECT_STATUS.md` | Replace stale `2026-12-10` `COMPLETED` claims with truthful Stage A/B/C baseline references pointing to `docs/audit/` and `.harness/`. | Direct file review |
| **R7 — Preserve Existing Suites (`H-22`)** | `frontend/`, `ai-service/`, `api-gateway`, `services/*` | Re-run ALL existing backend (`12` modules), frontend (`Vitest` + `tsc`), `ai-service` (`pytest`), and `contracts/` tests after final Stage C edit. | Full test suite run |

---

## 2. Explicitly Excluded Work (Reserved for `T01`–`T66` Post-Approval)

- Database table migrations (`product_units`, `platform_users`, `tenants`, `_migrator`/`_app` role split -> `T02`, `T04`, `T08`, `T18`).
- Gateway JWT filter, Redis session lookup, MFA endpoints (`T06`, `T08`, `T09`).
- Domain module logic across `MOD-01..MOD-23` (`T08`–`T66`).
