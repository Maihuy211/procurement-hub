# FOUNDATION_REPAIR_REPORT.md

- **Completion Date**: `2026-12-11`
- **Task IDs**: `UH-005`, `UH-006` (Stage C — Foundation Consistency Validation & Safe Repair)
- **Baseline Anchor**: `5c0ed9b` (`baseline/pre-repair`)

---

## 1. Executed Foundation Repairs

| Repair ID | Files Changed / Added | Problem Resolved | Scope Guard Verification |
|---|---|---|---|
| **R1 — Git Hygiene** | `.gitignore` | Ignored `backend/**/.gradle/`, `frontend/tsconfig.tsbuildinfo`, and `.harness/` SQLite/logs/runtime directories. | Zero secrets/cache binaries tracked. |
| **R2 — Windows Gradle Build & Wrapper** | `backend/gradlew.bat`, `backend/build-logic/src/main/groovy/procurement.java-conventions.gradle` | Resolved Windows NFD Unicode path bug (`%~sdp0`), added JDK 21 / `PATH` fallback when host `JAVA_HOME` is invalid (`jdk-17` missing), cleaned RAR `ReadOnly` caches, and relocated Gradle `layout.buildDirectory` only on non-ASCII Windows paths (`~/.gradle/ph-build/...`) to bypass C++ `java.exe` `@argfile` ANSI codepage `ClassNotFoundException`. Linux/CI builds continue to use standard `build/`. | Zero domain logic modified. |
| **R3 — Technical `:shared-kernel` Library (`DEC-003`)** | `backend/settings.gradle`, `backend/shared-kernel/build.gradle`, `src/main/.../InternalHeaders.java`, `SignedInternalContext.java`, `SignedInternalContextCodec.java`, `TenantContext.java`, `TenantContextHolder.java`, `ErrorEnvelope.java`, `ErrorCodes.java`, `EventEnvelope.java`, `AuditEventPayload.java`, + 2 JUnit test classes | Created pure cross-cutting infrastructure primitives aligned with SRS v2.2 (`12.5` HMAC `<= 60s` internal context, `12.6` `fieldErrors`, Appendix J `ERR-*`, `12.12` `"1.0"` 10-field Event Envelope, ThreadLocal tenant context). | **0** domain entities, repositories, or business services inside `shared-kernel`. |
| **R4 — Canonical Envelope Contracts** | `contracts/schemas/error-envelope.v1.json`, `contracts/schemas/event-envelope.v1.json`, `contracts/events/ph.sourcing.events.catalog-unit-registered.v1.json`, `tests/contract/validate_contracts.py` | Standardized Error (`fieldErrors`) and Event (`schemaVersion: "1.0"`, `10` mandatory fields) schemas against SRS v2.2 Sec. 12.6 & 12.12; added real `jsonschema.validate()` checks to `validate_contracts.py`. | OpenAPI `/procurement/units` baseline path kept compatible until `T18`. |
| **R5 — Compose Kafka Listener & Topic Catalog** | `docker-compose.yml`, `infrastructure/kafka/init-topics.sh` | Configured dual KRaft listeners (`INTERNAL://kafka:29092` + `EXTERNAL://localhost:9092`) so container-to-container brokers work alongside host ports; added `ph.analytics.events` and `.dlt` topics for all `11` event streams. | No business apps or `T01`–`T66` tables added prematurely. |
| **R6 — Baseline Status Correction** | `BASE_PROJECT_STATUS.md` | Corrected false `2026-12-10` `COMPLETED` v2.0 claims (`CONF-014`). | Document-only fix. |

---

## 2. Verified Post-Repair Execution Evidence (`FND-01`..`FND-06`)

All commands executed directly in workspace **after the final Stage C file edit**:

| Check | Exact Command | Exit Code | Observed Result |
|---|---|---|---|
| **Backend 12-Module Build & Tests** | `cd procurement-hub/backend; .\gradlew.bat test --no-daemon --rerun-tasks` | `0` | `54 actionable tasks: 54 executed` (`BUILD SUCCESSFUL in 1m 25s`). All `:shared-kernel:test` (5), `:api-gateway:test` (1), `:services:procurement-service:test` (8), `:services:notification-service:test` (1), and `8` remaining service `CleanArchitectureTest`s **PASSED**. |
| **Contract Schema Suite** | `cd procurement-hub; python tests\contract\validate_contracts.py` | `0` | `ALL CONTRACT CHECKS PASSED (OpenAPI, AsyncAPI, SRS v2.2 Error & Event Envelope Schemas).` |
| **Frontend Typecheck & Tests** | `cd procurement-hub/frontend; npm run typecheck; npm test -- --run` | `0` / `0` | `tsc --noEmit` 0 errors; Vitest `2` test files / `3` tests **PASSED** (`6.71s`). |
| **AI Service Tests** | `cd procurement-hub/ai-service; .\.venv\Scripts\python.exe -m pytest -v` | `0` | `3 passed in 0.88s` (`MockLLMProvider`). |
| **Docker Compose Syntax** | `cd procurement-hub; docker compose config --quiet` | `0` | Valid Compose YAML after dual Kafka listener update. *(Note: Live Compose up / Testcontainers deferred; Docker Desktop Engine verified reachable separately at baseline `29.7.2`)*. |

---

## 3. Preserved Work & Deferred Items (`T01`–`T66` Unstarted Boundary)

Per Part 3 & `LEGACY_MAPPING_VALIDATION.md`: existing `SVC-03` (`CatalogUnit`), `SVC-09` (`Notification`), `GW-01`, `frontend/`, and `ai-service/` behaviors remain **100% intact and passing** (`H-22`), while database migrations (`catalog_units` -> `product_units`), DB role splitting (`_migrator` vs `_app`), Gateway JWT/MFA/routes (`T06`, `T08`, `T09`), and frontend portal pages (`T49+`) remain strictly deferred to human-approved tasks `T01`–`T66`.
