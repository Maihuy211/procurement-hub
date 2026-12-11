# MISSING_CAPABILITIES.md — Consolidated Capability & Critical Gap Inventory

- **Audit Date**: `2026-12-11`
- **Audit Mode**: **READ-ONLY** (Zero source code or configuration modified)
- **Related Records**: [MASTER_PROMPT_AUDIT.md](./MASTER_PROMPT_AUDIT.md), [TASK_PROGRESS_AUDIT.md](./TASK_PROGRESS_AUDIT.md), [HANDOFF_WORKFLOW_AUDIT.md](./HANDOFF_WORKFLOW_AUDIT.md), [ARCHITECTURE_GAP.md](./ARCHITECTURE_GAP.md), [SRS_GAP.md](./SRS_GAP.md), [TASK_GAP.md](./TASK_GAP.md), [PROJECT_AUDIT.md](./PROJECT_AUDIT.md)

---

## 1. Environment, Build & Version Control Capabilities (CRITICAL BLOCKERS)

1. **Git Repository Absent (`PH_GIT: False`, `WS_GIT: False`)**:
   - No `.git` repository exists in `procurement-hub/` or `workspace/`, blocking commit-hash evidence binding (Master Prompt Sec. 5.10 & 11.2), rollback tracking (Rule 20), `git diff` review, and clean crash detection.
2. **Docker Engine Daemon Unreachable (`DOCKER_EXIT:1`)**:
   - `docker` (`29.7.2`) & `docker compose` (`v5.3.1`) CLI are present, and `Docker Desktop.exe` + WSL2 `docker-desktop` distro are installed, but `com.docker.service` is `Stopped` and `npipe:////./pipe/dockerDesktopLinuxEngine` is absent.
   - Blocks ALL PostgreSQL 16 (pgvector), Redis 7, RabbitMQ, Kafka KRaft, MinIO, Compose healthcheck, and Testcontainers verification (`T01`, `T02`, `T30`–`T34`, `T59`–`T65`).
3. **Backend Java/Gradle Build Broken on Host (`GRADLE_COMPILE_EXIT:1`)**:
   - Host `JAVA_HOME` points to non-existent `C:\Program Files\Java\jdk-17` (host has `jdk-23` / `ms-21.0.13.1`).
   - `backend/gradlew.bat` `%~dp0` corrupts NFD Unicode path `OneDrive\Tài liệu` under CMD.
   - RAR-extracted `backend/build-logic/build/...` holds `Archive, ReparsePoint` (OneDrive) files causing `:build-logic:extractPluginRequests` deletion failure even when invoking `gradle-wrapper.jar` directly.

---

## 2. Unified AI Development Harness Capabilities (`procurement-hub/.harness/` = 0 Files)

All Prompt Sec. 4, 6, 7, 8, 9, and 11 capabilities are currently **0% implemented on disk**:
1. **No Agent Definitions or Configs**: Missing `.harness/config/*` (`harness.yaml`, `agents.yaml`, `models.yaml`, `permissions.yaml`, `environments.yaml`, `testing.yaml`) and `.harness/agents/{orchestrator,architect,planner,developer,qa-engineer,security-reviewer,code-reviewer,documentation-agent,report-generator}/`.
2. **No Shared Task State Machine (`T01`–`T66`)**: Missing JSON state store `.harness/state/{schemas,active,history,events}/` enforcing transitions (`PENDING` → `ANALYZING` → `PLANNING` → `AWAITING_PLAN_APPROVAL` → `IMPLEMENTING` → `TESTING` → `REVIEWING` → `AWAITING_APPROVAL` → `APPROVED`/`CHANGES_REQUESTED`/`REJECTED`).
3. **No Context Retrieval Engine**: Missing `.harness/context/` & scoped lookup tools by `Task ID`, `Feature ID`, `FR/BR/UC/MOD/API/ENT/TC` (`Sec. 9`), even though SRS Markdown (`docs/srs/`) is ready.
4. **No Workflows, Policies, or Traceability Validator**: Missing `.harness/workflows/*`, `.harness/policies/*`, `.harness/evaluations/*`, `.harness/reports/task-reports/<ID>/`, and `.harness/scripts/{initialize,validate-environment,run-task,run-tests,generate-report,validate-traceability}.*`.
5. **No Excel Integration / Sync Engine**: Excel (`Procurement_Hub_Project_Plan.xlsx`) lacks a dedicated `Dependencies` column, and `.harness/` has no safe Excel reader/exporter synchronizing only `Status`, `Actual Hours`, `Completion`, `Notes`, `Evidence`, and `Approval Status` into a versioned copy without altering immutable `T01`–`T66` fields.
6. **No Interrupted-Session Crash Recovery**: Missing both in Master Prompt specification and in harness state schemas (no mid-task checkpointing, lock lease expiry, or dirty-working-tree resume protocol).

---

## 3. Testing Harness & Quality Gate Capabilities

1. **Testcontainers / Live PostgreSQL Integration (`tests/integration/` empty README only)**:
   - Existing Java repository tests (`CatalogUnitRepositoryIntegrationTest`, `IdempotentNotificationDispatcherTest`) use **H2 in memory**, hiding real PostgreSQL 16 features (`FOR UPDATE SKIP LOCKED`, partial unique `WHERE deleted_at IS NULL`, `JSONB`, least-privilege DB `REVOKE`, `CHK_*` constraints).
2. **Security Suite (`SEC-001`–`SEC-022`) Missing (`0 / 22` full suites)**:
   - Only `CorrelationAndTenantHeaderSanitizerFilterTest` tests header removal (no JWT signature verification, no Redis `auth_version`/`tenant:status`, no `mfa_verified=true` guard `TC-AUTH-010`, no HMAC `X-Internal-Context`, no Buyer `X-Tenant-Id` mismatch `403 ERR-PLAT-001`, no supplier quotation isolation `SEC-007`, no RBAC `@PreAuthorize`/`ScopeGuard`).
3. **Concurrency & Distributed Consistency Suite (`CONC-001`–`CONC-024`) Missing (`0 / 24` live suites)**:
   - No `SKIP LOCKED` outbox relay tests, no `SAGA-01/02/03/04` compensation tests, no pessimistic `FOR UPDATE` race tests, no webhook HMAC dedup/out-of-order tests.
4. **API Contract Suite Outdated (`validate_contracts.py` v2.0 only)**:
   - Validates 2 v2.0 OpenAPI paths (`/procurement/units`) and outdated `error-envelope` (`details` instead of `fieldErrors`) / `event-envelope` (`"v1"` + 4 fields instead of `"1.0"` + 10 fields) rather than SRS v2.2's `110` Public + `13` Internal APIs.
5. **Frontend, E2E & Performance Missing**:
   - `frontend/` passes 3 Vitest tests on legacy `/procurement/units`, but lacks Playwright E2E (`tests/e2e/` empty README), `axe-core` WCAG 2.1 AA audits, `shadcn/ui` suite, ESLint config, and RAM-JWT Auth/Refresh interceptor.
   - `tests/performance/` contains only a placeholder README (no k6/JMeter scripts yet).
6. **CI Coverage Gaps (`.github/workflows/ci-monorepo.yml`)**:
   - Path filters omit `identity-org`, `supplier`, `approval`, `order`, `warehouse`, `finance`, `document`, `analytics`, plus container tests and security scanners.

---

## 4. Product & Base Project Technical Capabilities (Summarized Cross-Ref)

*(Full technical breakdown already documented in [ARCHITECTURE_GAP.md](./ARCHITECTURE_GAP.md), [SRS_GAP.md](./SRS_GAP.md), and [LEGACY_TO_CANONICAL_MAPPING.md](../architecture/LEGACY_TO_CANONICAL_MAPPING.md) — summarized here to avoid duplication)*:
- **`backend/shared-kernel` Missing** (`DEC-003`).
- **`GW-01` Edge Security Bypass**: `GatewaySecurityConfig` permits `/api/v1/**` without auth; route table uses v2.0 prefixes.
- **`8` MVP Microservices (`SVC-01..07, 09`)**: `6` services (`identity-org`, `supplier`, `approval`, `order`, `warehouse`, `finance`) contain only boilerplate skeletons (`3` Java files + 6-line `processed_events` SQL each); `SVC-03` implements only misnamed `catalog_units` without security/SRS routes; `SVC-09` lacks DB tables, SMTP, backoff retry, and `API-NOTI-*`.
- **Platform Admin Mandatory MFA (`DEC-005`)**: Completely missing in schema, Gateway, and UI.
- **Minimal MinIO Attachment Foundation (`DEC-002`)**: Missing upload/download/magic-byte validation/Pre-signed URL wiring.
- **Documentation & Status Sync**: `BASE_PROJECT_STATUS.md` & `PROJECT_STRUCTURE.md` report stale v2.0 `COMPLETED` claims (`CONF-014`).
