# REPOSITORY_BASELINE_AUDIT.md

- **Audit Date**: `2026-12-11`
- **Task ID**: `UH-001` (Stage A — Repository Discovery and Baseline Protection)
- **Repository Root**: `procurement-hub/`
- **Baseline Protection Commit**: `5c0ed9b` (`main`, local tag `baseline/pre-repair`, **no remote configured**)

---

## 1. Baseline Protection & Recovery Readiness

1. **Initial Repository State**: Extracted `procurement-hub/` from `procurement-hub.rar` previously had **no `.git` directory** (`PH_GIT: False`, `WS_GIT: False`).
2. **Baseline Protection Executed**:
   - Verified `.env` does not exist in `procurement-hub/` (`.env.example` only) and scanned workspace for accidental `.pem`, `.key`, `.p12`, `.jks`, `.pfx`, `.rar`, `.sqlite`, `.db` files (`0` found inside `procurement-hub/`).
   - Initialized local Git repository (`git init -b main`) inside `procurement-hub/` without adding any remote repository.
   - Added temporary local-only excludes (`backend/**/.gradle/`, `frontend/*.tsbuildinfo`) in `.git/info/exclude` so cached Gradle locks are not snapshotted while keeping `.gitignore` unmodified at baseline commit.
   - Created baseline commit `5c0ed9b` (`488` files, `38,848` insertions) and annotated recovery point via local tag `baseline/pre-repair`.
3. **Rollback Procedure**:
   - Inspect delta at any time: `git diff baseline/pre-repair`
   - Restore any file safely: `git checkout baseline/pre-repair -- <path>`
   - Full soft inspection without discarding user work: `git status -u`

---

## 2. Top-Level Directory & Component Inventory

| Directory / File | Observed Contents | Current Classification | Notes & Traceability |
|---|---|---|---|
| `Procurement_Hub_SRS.pdf` (parent workspace) | `687` pages, `40,009,511` bytes, SRS `PH-SRS-2026-004` v2.2 | **IMPLEMENTED (Input)** | Official authoritative specification baseline. |
| `Procurement_Hub_Project_Plan.xlsx` (parent workspace) | `9` sheets, `66` tasks (`T01`–`T66`), all `Chưa bắt đầu` | **IMPLEMENTED (Input)** | Official MVP task & deadline schedule (`F01`–`F09` MVP, `F10` Phase 2). |
| `.harness/` | `0` files (completely empty) | **MISSING** | Placeholder only; see [EXISTING_HARNESS_AUDIT.md](./EXISTING_HARNESS_AUDIT.md). |
| `AGENTS.md` (repo root) | Absent at baseline | **MISSING** | To be created in `UH-007`. |
| `backend/` | `api-gateway/` + `10` services under `services/` + `build-logic/` + `gradle/` + root wrapper | **BROKEN / PARTIAL** | `gradlew.bat` fails on Unicode path; `build-logic/build` has `ReadOnly`/`ReparsePoint` attributes; `shared-kernel/` missing. |
| `frontend/` | React 18.3 / Vite 6 / TS 5.6 / Vitest (`2` test files / `3` tests) | **PARTIAL** | Typecheck/unit test/build pass locally, but `apiClient.ts` & `ProcurementUnitsPage.tsx` target v2.0 `/procurement/units` & hardcode `DEFAULT_DEV_TENANT`. |
| `ai-service/` | Python FastAPI + Pydantic v2 + `MockLLMProvider` (`3` pytest cases) | **PARTIAL** | Exposes `/api/v1/ai/assist/analyze` (v2.0 draft) rather than SRS `API-AI-001..004`; deferred to `F10` Phase 2. |
| `contracts/` | `openapi/procurement-hub-foundation.v1.yaml`, `asyncapi/procurement-hub-messaging.v1.yaml`, `events/`, `schemas/` | **PARTIAL** | Covers only 2 endpoints, 2 channels, and v2.0 Error/Event schemas diverging from SRS v2.2 Sec. 12.6 & 12.12. |
| `infrastructure/` & `docker-compose.yml` | 11-DB SQL init (`01-init-databases.sql`), Kafka/RabbitMQ/MinIO/Redis/Nginx/Monitoring configs | **PARTIAL** | Defines infra + optional `ai-service`; lacks `GW-01`, `SVC-01..10`, `frontend`, `internal: true` on `data_net`, least-privilege DB roles (`_migrator` vs `_app`), and Kafka internal Docker listener. |
| `scripts/` | `up-infra.ps1`, `down-infra.ps1`, `health-check.ps1` | **PARTIAL** | PowerShell infra helpers exist; no Harness operational CLI exists yet. |
| `tests/` | `contract/validate_contracts.py` (`36` lines) + README stubs under `integration/`, `e2e/`, `performance/` | **PARTIAL** | Contract validator runs on legacy 5 files only; `integration`, `e2e`, `performance`, `SEC-001..022`, `CONC-001..024` have `0` executable tests. |
| `.github/workflows/ci-monorepo.yml` | Path-filtered GitHub Actions workflow | **PARTIAL** | Omits `8` of `10` Java services, `shared-kernel`, and container/security scans. |
| `docs/srs/` | `141` Markdown files + `102` `.jpeg` assets (`CONVERSION_REPORT.md` present) | **PARTIAL (Pending Deep Audit)** | Produced during earlier Phase B conversion; requires Part 5 chapter/appendix/table/diagram audit + `requirement-index.json` (`UH-002..004`). |
| `docs/architecture/`, `docs/audit/`, `docs/decisions/`, etc. | `DECISION_LOG.md` (`DEC-001..007`), `LEGACY_TO_CANONICAL_MAPPING.md`, Phase A/Audit reports, `ADR-001..009`, `40` legacy v2.0 docs | **PARTIAL** | `DECISION_LOG.md` & audit docs reflect current workspace; `BASE_PROJECT_STATUS.md`, `README.md`, and `ADR-001..009` contain stale v2.0 claims (`CONF-014`). |

---

## 3. Existing Working Functionality Preserved at Baseline

Before Stage C repairs, the following existing checks execute cleanly (`exit 0`) and must be preserved or cleanly migrated with passing verification:

1. `ai-service`: `.\ai-service\.venv\Scripts\python.exe -m pytest -v` -> `3 passed` (`test_ai_foundation.py`).
2. `frontend`: `npm test -- --run` -> `2` files, `3` tests passed (`CatalogUnitForm.test.tsx`, `AppRouter.test.tsx`); `npm run typecheck` and `npm run build` also succeeded during Phase A.
3. `contracts`: `python tests/contract/validate_contracts.py` -> `ALL CONTRACT CHECKS PASSED` (legacy v2.0 subset).
4. `docker compose config --quiet` -> syntax valid (`exit 0`).

Historical Phase A details remain in [PROJECT_AUDIT.md](./PROJECT_AUDIT.md).
