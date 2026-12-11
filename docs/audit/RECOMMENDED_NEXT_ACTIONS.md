# RECOMMENDED_NEXT_ACTIONS.md — Prioritized Recovery & Execution Roadmap

- **Audit Date**: `2026-12-11`
- **Audit Mode**: **READ-ONLY** (Prioritized actions listed ONLY — **zero actions executed**)
- **Governance Rule**: Execution remains **STOPPED** awaiting explicit user decisions on Phase B Gate + Phase C start + Docker Desktop activation.

---

## Priority 0 — Immediate Governance & Host Prerequisites (User + Baseline Lock)

1. **Obtain Explicit User Decisions at Phase Gates**:
   - Confirm **`ACCEPT` / `REQUEST CHANGES` / `REJECT`** for **Phase B** ([CONVERSION_REPORT.md](../srs/CONVERSION_REPORT.md) & `docs/srs/`).
   - Approve proceeding into **Phase C — Base Project Repair** under [LEGACY_TO_CANONICAL_MAPPING.md](../architecture/LEGACY_TO_CANONICAL_MAPPING.md) (`DEC-004`), or specify requested adjustments.
2. **Start Docker Desktop on Windows Host**:
   - User launches **Docker Desktop** in the interactive Windows desktop session so `com.docker.service` / WSL2 `docker-desktop` starts and `docker info` connects cleanly to `npipe:////./pipe/dockerDesktopLinuxEngine`.
   - Re-verify `docker info` (`EXIT:0`) and `docker compose version` before any Compose or Testcontainers check.
3. **Initialize Local Git Baseline (`git init` + Initial Baseline Commit — With User Permission)**:
   - Under Prompt Sec. 7.3 & 11.2, initialize Git in `procurement-hub/` (ensuring `.gitignore` excludes `node_modules/`, `.gradle/`, `build/`, `.venv/`, `.env`) and record a clean baseline commit hash so **all Phase C–G diffs, evidence logs, and rollback checkpoints are traceably revision-locked** (no remote push without explicit approval).
4. **Update Master Prompt / Governance Addendum for Crash Recovery & Dependencies**:
   - Define an explicit interrupted-session resume protocol (`.harness/state/` lease + `git status` + idempotent re-verification rule) and resolve `Excel` missing `Dependencies` column via `.harness/context/task-dependencies.yaml` without altering original Excel definitions (`Sec. 1.2` / `8.1`).

---

## Priority 1 — Phase C: Base Project Repair (`No Business Feature Creep`)

Execute strictly along [LEGACY_TO_CANONICAL_MAPPING.md](../architecture/LEGACY_TO_CANONICAL_MAPPING.md) only after Priority 0 approval:
1. **Fix Windows Build & Tooling (`C1`)**:
   - Fix `backend/gradlew.bat` UTF-8 (`chcp 65001` / safe relative path) for Unicode workspace `OneDrive\Tài liệu\...`; standardize toolchain on installed OpenJDK 21/JDK 23 with `--release 21`; clean stale RAR/OneDrive-locked `build-logic/build/` & `.gradle/` artifacts; verify Gradle compilation & baseline unit tests (`EXIT:0`).
2. **Create Pure Technical `backend/shared-kernel` (`C2`, `DEC-003`)**:
   - Signed Internal Context HMAC parser/verifier, `TenantContextHolder` + MDC `CorrelationId` filter, SRS `12.6` `ErrorEnvelope` (`fieldErrors` + Appendix J `ERR-*`), `EventEnvelope` (`schemaVersion: "1.0"`, 10 fields), `SKIP LOCKED` Outbox relay helper, `processed_events` guard, and `AuditEvent` publisher — **zero domain entities/logic**.
3. **Standardize Contracts & Schemas (`C3`, `DEC-004`)**:
   - Update `contracts/schemas/{error-envelope,event-envelope}.v1.json`, `contracts/openapi/`, `contracts/asyncapi/`, and `tests/contract/validate_contracts.py` to SRS v2.2; retire stale `BASE_PROJECT_STATUS.md` claims (`CONF-014`).
4. **Fix Infrastructure, `11`-DB Init & Security Hygiene (`C4`, `DEC-001`, `DEC-002`, `DEC-005`)**:
   - Split PostgreSQL `migrator` vs `_app` least-privilege roles (`REVOKE UPDATE/DELETE/TRUNCATE` on append-only tables); align `outbox_events` (`ENT-091`), `processed_events` (`ENT-092`), `product_units` (`ENT-032`), `SVC-01` foundation + Platform Admin `mfa_enabled` DDL; add `ph.analytics.events` + `.dlt` topics; fix Kafka dual listener (`kafka:29092` internal) & `data_net: internal: true`; verify `docker compose up` + PostgreSQL Testcontainers (`CatalogUnitRepository` / `Outbox` / `IdempotentNotificationDispatcher`).
5. **Align `GW-01`, Representative `SVC-03`/`SVC-09` & `frontend/` (`C5`)**:
   - Update `GW-01` routes to SRS Appendix G, enforce JWT + Redis `auth_version`/`tenant:status` + `mfa_verified=true` (`/api/v1/platform/**`) + 3-portal `X-Tenant-Id` rules + HMAC `X-Internal-Context`; align `CatalogUnitController` → `ProductUnit` `/api/v1/catalog/units` + `frontend/src/services/apiClient.ts` (`data`/`meta`/`fieldErrors`); preserve `F10` deferral and `ai-service` boundary.

---

## Priority 2 — Phase D: Unified AI Development Harness (`procurement-hub/.harness/`)

1. Implement `.harness/config/`, `policies/`, `agents/` (9 roles with explicit permission scopes), `workflows/` (enforcing `PLANNING → AWAITING_PLAN_APPROVAL → IMPLEMENTING → TESTING → REVIEWING → AWAITING_APPROVAL`), `context/` retrieval index wired to `docs/srs/indexes/`, and `state/` JSON task state machine with **crash-recovery & dirty-tree guards**.
2. Enforce complete physical & credential separation between `.harness/` (dev harness) and `procurement-hub/ai-service/` (`SVC-11` product feature).

---

## Priority 3 — Phase E: Testing Harness (`tests/` & `.harness/testing/`)

1. Wire disposable Testcontainers profiles (PostgreSQL 16, Redis 7, RabbitMQ, Kafka KRaft, MinIO) replacing H2-only reliance.
2. Scaffold test suites & runners for Contract (OpenAPI 3.1 + AsyncAPI), Security (`SEC-001`–`SEC-022`), Concurrency (`CONC-001`–`CONC-024`, `TC-DIST-001..006`), Frontend (Vitest + Playwright + `axe-core`), AI Safety (`pytest` with strict prompt-injection & schema fallback checks), and Performance stubs (labeling `[PROPOSED]`/`[OPEN]` thresholds).
3. Enforce evidence capture (`Command`, `Env`, `Timestamp`, `Git Commit`, `Exit Code`, `Report Path`) in `.harness/reports/task-reports/<ID>/evidence/`.

---

## Priority 4 — Phase F & Phase G: Excel Integration & Full Harness Evaluation

1. **Phase F**: Build Excel reader for all 66 tasks (`T01`–`T66`), explicit dependency DAG artifact mapping `T01`–`T66` without mutating Excel immutable fields, traceability validator, and safe versioned Excel export updating only `Status`, `Actual Hours`, `Notes`, `Evidence`, `Approval Status`.
2. **Phase G**: Run golden-task & failure-mode evaluations (happy path `T01`–`T66` flow, test failure blocking approval, offline Docker `BLOCKED`, `REQUEST CHANGES` revision bump, post-test/post-approval code mutation invalidation, and interrupted-session resume test).

---

## Priority 5 — MVP Execution (`T01`–`T66` via Approved Harness Workflow)

Execute `F01`–`F09` sequentially under Task Execution Protocol (Step 1 Analyze → Step 2 Plan → Step 3 Human Plan Approval → Step 4 Implement → Step 5 Test → Step 6 Review → Step 7 Report → Step 8 Human `ACCEPT/CHANGES/REJECT`), keeping `F10` deferred to Phase 2.
