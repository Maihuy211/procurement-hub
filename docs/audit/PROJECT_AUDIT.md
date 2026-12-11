# PROJECT_AUDIT.md — Procurement Hub Baseline Audit

- **Audit Date**: `2026-12-11`
- **Auditor**: Autonomous Senior Software Engineering & Architecture Agent
- **Audit Scope**: Phase A — Initial Audit (Input Validation, Repository Inspection, Build/Test/Docker Execution, Component Status Classification)
- **Authoritative Sources**:
  1. `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004`, Version **2.2**, `2026-12-11 04:19 ICT`, 687 pages)
  2. `Procurement_Hub_Project_Plan.xlsx` (9 sheets, `T01`–`T66` MVP Scope `F01`–`F09`, 140h / 2 weeks)
  3. `procurement-hub.rar` extracted to `procurement-hub/` (236 source/config files excluding `.venv`, `node_modules`, `.gradle`, `build`, `dist`, `.pytest_cache`)

> **Policy Note**: No business or build source files were modified during Phase A. All findings below are grounded in direct file inspection and actual command execution in this workspace.

---

## 1. Input Artifacts Validation

| Input File | Observed Size / Structure | Verification Status | Notes |
|---|---|---|---|
| `Procurement_Hub_SRS.pdf` | 40,009,511 bytes; **687 pages**; **454 TOC entries** | **VALIDATED** | Text extraction verified across all 687 pages (`0` blank/unreadable pages). Contains 15 chapters, 14 appendices (`A`–`N`), `23` `MOD-*`, `74` `FR-*`, `32` `BR-*`, `42` `UC-*`, `96` `ENT-*`, `110` Public `API-*`, `13` `API-INT-*`, `35` `ERR-*`, `20` `NFR-*` (19 aspects), `24` `CONC-*`, `4` `SAGA-*`, `115` `TC-*`, `22` `SEC-*`, `102` `DIAG-*` (102 embedded images). |
| `Procurement_Hub_Project_Plan.xlsx` | 52,389 bytes; **9 sheets** | **VALIDATED** | Sheets: `Tổng quan`, `Dropdown options`, `Mục tiêu`, `Tính năng`, `Task theo tuần`, `Kế hoạch tuần`, `Rủi ro`, `Nhật ký tuần`, `Tài nguyên`. `66` tasks (`T01`–`T66`), Week 1 (`34` tasks / `70h`), Week 2 (`32` tasks / `70h`). Workstreams: BE `23` (`55h`), FE `17` (`36h`), DB `16` (`23h`), QA/Sec `6` (`17h`), Infra/DevOps `4` (`9h`). All `66` tasks currently `Chưa bắt đầu`. |
| `procurement-hub.rar` | 138,216,737 bytes (RAR 5) | **EXTRACTED OK** | Extracted cleanly via `UnRAR.exe x -y` (`EXIT:0`) into `procurement-hub/`. Original `.rar` kept untouched. Archive unexpectedly includes pre-populated `.gradle/`, `build/`, `build-logic/.gradle/`, `build-logic/build/`, `ai-service/.venv/`, `.pytest_cache/`, `frontend/node_modules/`, `frontend/dist/`, and `1,169` `ReadOnly` attributes under `backend/`. |

---

## 2. Host Environment & Toolchain Verification

| Tool / Runtime | Observed Status | Details & Findings |
|---|---|---|
| Java (`JAVA_HOME` & `PATH`) | **MISCONFIGURED / MIXED** | Host `JAVA_HOME` points to non-existent `C:\Program Files\Java\jdk-17`. Default `java` on `PATH` is JDK `23.0.1`. Microsoft OpenJDK 21 (`C:\Users\Admin\.jdks\ms-21.0.13.1`, `21.0.13.1 LTS`) is installed and usable. |
| Gradle Wrapper (`backend/gradlew.bat`) | **BROKEN IN WORKSPACE PATH** | `gradlew` `9.9.3` is bundled, no global `mvn`/`gradle` on `PATH`. Running `.\gradlew.bat` under `...\OneDrive\Tài liệu\...` fails because `cmd.exe` mangles Unicode `Tài liệu` in `%~dp0`. |
| Node / npm / pnpm | **AVAILABLE** | Node `v22.18.0`, npm `10.9.3`, pnpm `11.10.0`. |
| Python / uv | **AVAILABLE** | Python `3.13.12` (Miniconda) with `pymupdf` (`fitz 2.2`), `openpyxl 3.1.5`, `pyyaml 6.0.3`; `uv` installed. `pypdf`, `pdfplumber`, `pandas` missing in base Conda; `ai-service/.venv` exists with `fastapi 0.115.6`, `pytest 8.3.4`, `pydantic 2.10.4` (though `pyvenv.cfg` records old path `C:\Users\Admin\.gemini\antigravity\scratch\...`). |
| Docker & Docker Compose | **CLI OK / DAEMON OFFLINE** | Docker `29.7.2`, Docker Compose `v5.3.1`. `docker compose config --quiet` exits `0`, but Docker Linux Engine daemon is not running (`npipe:////./pipe/dockerDesktopLinuxEngine` unavailable). |
| Git | **AVAILABLE (REPO UNINITIALIZED)** | Git `2.47.1.windows.2` installed, but neither workspace root nor `procurement-hub/` contains a `.git` directory. |
| Archive / PDF CLI | **PARTIAL** | `WinRAR`/`UnRAR 7.01` and `7-Zip` installed (not on `PATH`); `pdftotext` and `pdfinfo` missing (`pymupdf` is available). |

---

## 3. Observed Build, Test, and Runtime Execution Results

| Check | Exact Command Executed | Result | Observed Evidence |
|---|---|---|---|
| Backend Gradle Wrapper (`gradlew.bat`) | `cd procurement-hub\backend; $env:JAVA_HOME="C:\Users\Admin\.jdks\ms-21.0.13.1"; .\gradlew.bat test --no-daemon` | **FAIL** (`exit 1`) | `Error: Unable to access jarfile C:\Users\Admin\OneDrive\Ti li?u\code\workspace\procurement-hub\backend\\gradle\wrapper\gradle-wrapper.jar` |
| Backend Gradle via Wrapper JAR | `cd procurement-hub\backend; java -jar .\gradle\wrapper\gradle-wrapper.jar test --no-daemon` | **FAIL** (`exit 1`) | Configuration cache invalidated due to path change from `C:\Users\Admin\.gemini\antigravity\scratch\procurement-hub\backend`; `:build-logic:extractPluginRequests` failed (`Unable to delete directory ...\plugin-requests`) because extracted build outputs carry `ReadOnly` attributes. |
| Docker Compose Syntax | `cd procurement-hub; docker compose config --quiet` | **PASS** (`exit 0`) | Valid YAML syntax; defines only infra + `ai-service` (`profiles: ["apps"]`). |
| Docker Daemon / Containers | `docker ps` | **FAIL / BLOCKED** (`exit 1`) | Cannot connect to `//./pipe/dockerDesktopLinuxEngine`. Live PostgreSQL, Redis, RabbitMQ, Kafka, MinIO, and Testcontainers cannot run until Docker Desktop is started. |
| Frontend Typecheck | `cd procurement-hub\frontend; npm run typecheck` | **PASS** (`exit 0`) | `tsc --noEmit` succeeded with 0 errors. |
| Frontend Unit Tests | `cd procurement-hub\frontend; npm test` | **PASS** (`exit 0`) | `vitest run`: `2` files, `3` tests passed (`CatalogUnitForm.test.tsx`, `AppRouter.test.tsx`). |
| Frontend Build | `cd procurement-hub\frontend; npm run build` | **PASS** (`exit 0`) | `vite build` compiled 515 modules into `dist/` (bundle `717.92 kB` JS warning >500 kB). |
| AI Service Tests | `cd procurement-hub\ai-service; .\.venv\Scripts\python.exe -m pytest -v` | **PASS** (`exit 0`) | `3 passed in 0.87s` (`test_ai_foundation.py` only, using `MockLLMProvider`). |
| Contract Validation | `.\ai-service\.venv\Scripts\python.exe tests\contract\validate_contracts.py` | **PASS** (`exit 0`) | Validates only 5 minimal foundation files (`error-envelope.v1.json`, `event-envelope.v1.json`, 1 sample event, 2 OpenAPI paths, 2 AsyncAPI channels). |

---

## 4. Actual Repository Status Classification

> Note: `BASE_PROJECT_STATUS.md` marks several components `COMPLETED` based on an earlier SRS v2.0 prototype run in `C:\Users\Admin\.gemini\antigravity\scratch\`. Under strict SRS v2.2 + Excel MVP + live workspace verification rules, those classifications do not hold.

| Component | Audit Status | Verified Reality |
|---|---|---|
| Monorepo & Git Initialization | **PARTIAL** | Top-level dirs exist (`backend/`, `frontend/`, `ai-service/`, `contracts/`, `docs/`, `infrastructure/`, `scripts/`, `tests/`, `.github/`, `.harness/`). `.git` is absent; `.harness/` is empty (`0` files); `shared-kernel/` is missing. |
| Gradle Build & `build-logic/` | **BROKEN** | `gradlew.bat` fails in Unicode paths; RAR-bundled `.gradle/` & `build-logic/build/` with `ReadOnly` attributes break `:build-logic:extractPluginRequests`. |
| `shared-kernel` | **MISSING** | Completely absent from `backend/` and `settings.gradle` (required by `T01`, `T03`, `T04`). |
| `api-gateway` (`GW-01`) | **PARTIAL** | Only `CorrelationAndTenantHeaderSanitizerFilter` + 1 unit test. `GatewaySecurityConfig` sets `/api/v1/**` `permitAll()`. Missing JWT validation, Redis `auth_version` / `tenant:status` / `mfa_verified`, `X-Tenant-Id` mismatch check (`ERR-PLAT-001`), Signed Internal Context HMAC signing, Redis Rate Limiter, and accurate SRS v2.2 routes. |
| `procurement-service` (`SVC-03`) | **PARTIAL** | Representative `CatalogUnit` only: wrong table name (`catalog_units` vs `ENT-032 product_units`), wrong API path (`/api/v1/procurement/units` vs `API-CAT-003 /api/v1/catalog/units`), unauthenticated `.permitAll()`, client-supplied `tenantId`, non-SRS error envelope (`ERR-PROC-VALIDATION`), `OutboxRelayScheduler` lacks `FOR UPDATE SKIP LOCKED`. No Categories/Items/Attributes/PR/Plan/RFQ/Quotation/Award/Internal APIs. |
| `notification-service` (`SVC-09`) | **PARTIAL** | RabbitMQ topology (`ex.ph.commands`, `q.notifications.inapp`, `q.notifications.email`, `q.notifications.dlq`) + `processed_events` dedup skeleton. Missing `notifications` & `notification_templates` DDL, SMTP dispatch, exponential backoff retry, `API-NOTI-001..004`, and `EventEnvelope` parsing (`eventId` synthesized via MD5 nameUUID). |
| `identity-org-service` (`SVC-01`) | **PARTIAL** | Skeleton only: `IdentityOrgServiceApplication`, `/api/v1/identity/health/foundation`, `V1` with only `processed_events`, 1 ArchUnit test. Zero Auth/JWT/Argon2id/MFA/RBAC/Tenant/Org/Audit implementation. |
| `supplier-service` (`SVC-02`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero Supplier/Member/KYB/Invitation/BuyerSupplier/API-INT-004 implementation. |
| `approval-service` (`SVC-04`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero Workflow/Step/Rule/Instance/Self-approval guard implementation. |
| `order-service` (`SVC-05`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero Contract/PO/Revision/SAGA-02/API-INT-008 implementation. |
| `warehouse-service` (`SVC-06`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero GR/QC (`CHK_QC_SUM_QTY`)/Return/API-INT-009 implementation. |
| `finance-service` (`SVC-07`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero Budget (`FOR UPDATE`)/`API-INT-010`/Invoice/3-Way Match/Payment/Webhook HMAC implementation. |
| `document-service` (`SVC-08`, Phase 2 `F10`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero MinIO/Magic-Bytes/Pre-signed URL implementation. |
| `analytics-service` (`SVC-10`, Phase 2 `F10`) | **PARTIAL** | Skeleton only (health probe + `processed_events` + ArchUnit). Zero CQRS projections/Redis/Export implementation. |
| `ai-service` (`SVC-11`, Phase 2 `F10`) | **PARTIAL** | FastAPI + Pydantic skeleton passing 3 unit tests with `MockLLMProvider`. Exposes `/api/v1/ai/assist/analyze` (differs from SRS `API-AI-001..004`); lacks `db_ai_vector` pgvector integration, RabbitMQ OCR/embedding workers, 5 Internal Scoped Read-Only Tools, Signed Context verification, and real prompt injection defenses. |
| Frontend (`frontend/`) | **PARTIAL** | Compiles and passes 3 minimal tests. Only `AppLayout`, `DashboardPage`, and `ProcurementUnitsPage` (hardcoding `DEFAULT_DEV_TENANT` and calling `/procurement/units`). Missing `shadcn/ui` components, Auth/RAM JWT + refresh/idempotency interceptor, Dual-Portal shell, all 12 empty `features/*` modules, Cursor Pagination, `axe-core`, and Playwright E2E. |
| Contracts (`contracts/`) | **PARTIAL** | Only 2 OpenAPI paths, 2 AsyncAPI channels, and simplified Error/Event JSON schemas that diverge from SRS v2.2 Sections 11.17, 12.6, and 12.12. |
| Docker Compose & Infra (`docker-compose.yml`, `infrastructure/`) | **PARTIAL / BLOCKED** | Infrastructure definitions exist (`postgres`, `redis`, `rabbitmq`, `kafka`, `minio`, `prometheus`, `loki`, `grafana`, `otel-collector`), plus `ai-service` under `apps` profile. Missing `nginx`, `frontend`, `api-gateway`, and `SVC-01..10`; `data_net` lacks `internal: true`; Kafka lacks internal Docker listener & SASL/ACL; DB roles have full `OWNER` rights; Docker daemon offline. |
| CI/CD (`.github/workflows/ci-monorepo.yml`) | **PARTIAL** | Path-filtered CI covers only `api-gateway`, `procurement-service`, `notification-service`, `frontend`, `ai-service`, `contracts`. Omits 8 Java services, Testcontainers, Trivy, OWASP Dependency-Check, Gitleaks, and E2E tests. |
| AI Development Harness (`.harness/`) | **MISSING** | Empty directory (`0` files). No agents, workflows, context retrieval, task state machine, approval workflow, or Excel sync. |
| Testing Harness (`tests/`) | **MISSING** | Only `validate_contracts.py` (36 lines) and placeholder READMEs under `integration/`, `e2e/`, `performance/`. Zero automated `SEC-001..022`, `CONC-001..024`, or `TC-DIST-001..006` suites. |
| Documentation (`docs/`) | **PARTIAL** | Contains 40 brief summary markdown files (`171–1,864` bytes each) referencing SRS v2.0. Missing `docs/srs/` Markdown conversion (`0/15` chapters, `0/14` appendices, `0/102` diagrams), `docs/architecture/DECISION_LOG.md`, `docs/testing/`, `docs/harness/`. |
