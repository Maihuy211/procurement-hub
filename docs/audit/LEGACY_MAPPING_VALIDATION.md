# LEGACY_MAPPING_VALIDATION.md

- **Audit Date**: `2026-12-11`
- **Task ID**: `UH-005` (Validation of `LEGACY_TO_CANONICAL_MAPPING.md` Against Real Source & Stage C Rules)
- **Validated Mapping**: [LEGACY_TO_CANONICAL_MAPPING.md](../architecture/LEGACY_TO_CANONICAL_MAPPING.md)

---

## 1. Line-by-Line Verification Against Source Code & Stage C Boundaries

Per **Master Execution Prompt Part 3 & Part 6**: *"Validate all mapping entries against actual code. Do not blindly apply the mapping... Repair only foundation-level issues necessary for Harness operation and safe future development. Do not start T01–T66."*

| Mapping Entry (`LEGACY_TO_CANONICAL_MAPPING.md`) | Verified Against Actual Code | Validation Result | Stage C vs Feature Task Allocation |
|---|---|---|---|
| **Sec. 1 — Windows `gradlew.bat` & `build-logic` Cache** | Confirmed `gradlew.bat:56` (`set DIRNAME=%~dp0`) corrupts `Tài liệu`, invalid host `JAVA_HOME` breaks lookup, and RAR `ReadOnly` cache blocks `:build-logic`. | **VALIDATED (Accurate)** | **EXECUTE IN STAGE C** (pure build tooling repair; enables independent Backend test execution in `.harness/`). |
| **Sec. 1 — `backend/shared-kernel` (`DEC-003`)** | Confirmed `shared-kernel` absent from `backend/` and `settings.gradle`. | **VALIDATED (Accurate)** | **EXECUTE FOUNDATION PRIMITIVES IN STAGE C** (`SignedInternalContext` HMAC, `TenantContextHolder`, `CorrelationId` headers, SRS `ErrorEnvelope` & `ErrorCodes`, SRS `EventEnvelope` `"1.0"`, technical Outbox/Audit records — 0% domain entities). Wire into domain services during `T03`/`T04`. |
| **Sec. 1 — `docker-compose.yml` & `init-topics.sh`** | Confirmed Kafka advertises `localhost:9092` (breaking container-to-container broker connections), `init-topics.sh` lacks `ph.analytics.events` & `9` `.dlt` topics, and `11` DB init matches `DEC-001`. | **VALIDATED (Accurate)** | **EXECUTE SAFE INFRA FIXES IN STAGE C**: dual Kafka listeners (`INTERNAL://kafka:29092` + `EXTERNAL://localhost:9092`), add missing topics to `init-topics.sh`, update `.gitignore` for `.harness/`. Keep business service containers (`T01`/`T64`) out of premature scope. |
| **Sec. 2 — `catalog_units` -> `product_units` (`ENT-032`), `outbox_events` (`ENT-091`), `processed_events` (`ENT-092`), `SVC-01` DDL** | Confirmed `SVC-03` `V1` uses `catalog_units` (`NOT NULL tenant_id`, `VARCHAR(32)`), `outbox_events` (`event_id` PK, `TEXT`), and `10` DBs use composite `processed_events`. | **VALIDATED IN SPEC, DEFERRED BY SCOPE** | **DEFER TO `T02` / `T04` / `T18`**: Changing `V1` migrations or Flyway business tables/roles would execute business tasks `T02`/`T04`/`T18` prematurely and break `H-22`/`H-23`. Keep existing `SVC-03` & `SVC-09` tests green. |
| **Sec. 3 — Gateway Routes & `GatewaySecurityConfig` / `CatalogUnitController`** | Confirmed `application.yml` routes use v2.0 paths, `GatewaySecurityConfig` permits `/api/v1/**`, and `CatalogUnitController` serves `/api/v1/procurement/units`. | **VALIDATED IN SPEC, DEFERRED BY SCOPE** | **DEFER TO `T06` / `T08` / `T18`**: Rewriting live business controller endpoints & security filters would start `T03`/`T06`/`T08`/`T18` and break existing baseline behavior. Preserve cleanly for `T06+`. |
| **Sec. 4 — JSON Contract Schemas (`contracts/schemas/*.json`, sample event, `validate_contracts.py`)** | Confirmed `error-envelope.v1.json` uses `details`, `event-envelope.v1.json` uses `"v1"` + 4 fields, and `validate_contracts.py` checks only 5 legacy artifacts without real JSON Schema validation. | **VALIDATED (Accurate)** | **EXECUTE SCHEMA UPGRADE IN STAGE C**: Align `contracts/schemas/error-envelope.v1.json`, `contracts/schemas/event-envelope.v1.json`, sample event JSON, and `tests/contract/validate_contracts.py` (`jsonschema`) to SRS v2.2 (`12.6` & `12.12`) cleanly! *(Note: `contracts/openapi/procurement-hub-foundation.v1.yaml` preserves current `/procurement/health/foundation` & `/procurement/units` baseline endpoint check until `T18` updates it to `/catalog/units`).* |
| **Sec. 5 — `frontend/` (`ProcurementUnitsPage.tsx`) & `ai-service/`** | Confirmed `frontend` calls `/procurement/units` (`3` Vitest pass) and `ai-service` exposes `/api/v1/ai/assist/analyze` (`3` pytest pass). | **VALIDATED IN SPEC, PRESERVED (`H-22`)** | **DO NOT MODIFY IN STAGE C**: Keep both existing working baseline test suites (`3` Vitest + `3` pytest) 100% untouched and passing (`H-22`, `F10` boundary). |

---

## 2. Safeguards Applied Against Blind Execution

1. **Zero `T01`–`T66` Premature Implementation**: Strictly excluded DB business schema rewrites (`T02`/`T18`), Auth/MFA implementation (`T08`/`T09`), Gateway JWT filter (`T06`), and frontend business rewrites (`T49+`) from Stage C edits.
2. **Existing Tests Remain Green**: No existing test (`CatalogUnitControllerTest`, `IdempotentNotificationDispatcherTest`, `CorrelationAndTenantHeaderSanitizerFilterTest`, `CatalogUnitForm.test.tsx`, `test_ai_foundation.py`) is broken or weakened.
