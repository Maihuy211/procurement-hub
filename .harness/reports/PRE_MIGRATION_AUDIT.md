# PRE_MIGRATION_AUDIT.md — Stage A Audit Before Migrating to Markdown-Based Unified AI Harness

- **Audit Timestamp**: `2026-12-11T09:47:00+07:00`
- **Repository Root**: `procurement-hub/`
- **Git Branch / Baseline Commit**: `main` at `5c0ed9b` (`baseline/pre-repair` tag; `0` remotes configured)
- **Strict Stage A Guarantee**: Conducted strictly read-only on existing repository files (`0` files modified, overwritten, or deleted during audit).

---

## 1. Current Repository & Harness Architecture

| Subsystem / Path | Observed State | Classification | Role in Pre-Migration Harness |
|---|---|---|---|
| `AGENTS.md` | Present (`72` lines) | **Python-CLI-Coupled** | Instructs sessions to run `python .harness/harness_cli.py bootstrap`, `recovery-scan`, `handoff-ack`, `resume`, `check-deps`, `trace-check`. |
| `.harness/README.md` & `.harness/config/*.yaml` | Present (`6` YAMLs + README + `pyproject.toml`) | **Python-CLI-Coupled** | Defines agent profiles, models, testing suites, permission rules, and feature locks (`business_tasks_execution_enabled: false`). |
| `.harness/harness_cli.py`, `cli/`, `core/`, `agents/`, `approvals/`, `checkpoints/`, `handoff/engine.py`, `testing/runner.py`, `storage/db.py`, `providers/`, `registry/tasks/import_excel.py`, `state/context_lookup.py`, `context/generator.py`, `policies/enforcer.py`, `scripts/harness.{ps1,sh}`, `tests/` | Present (`31` `.py`/`.sql`/`.ps1`/`.sh` files + JSON schemas + generated SQLite `harness.db` + `.harness/logs/tests/*.log`) | **Python-Based Harness Runtime (Targeted for Deprecation/Replacement)** | Implements task orchestration, 17-state FSM, SQLite WAL state, Excel importer, SHA-256 checkpoints, 20-field handoffs, independent test runner, and `9` unit/E2E tests. |
| `.harness/context/*` & `.harness/policies/*.md` | `5` Markdown/JSON projections (`PROJECT_CONTEXT.md`, `CURRENT_PROJECT_STATE.json`, `ACTIVE_TASK_CONTEXT.md`, `NEXT_ACTIONS.md`, `LAST_HANDOFF.md`) + `2` policy docs | **Markdown-Derived / Transitional** | Generated from `harness.db`; lacks standalone manual `WORKFLOW.md`, `RULES.md`, `SESSION_LOG.md`, `CURRENT_HANDOFF.md`, `TASK_REPORT_TEMPLATE.md`, `CHANGE_REQUEST_*`, `APPROVAL_HISTORY.md`, `PENDING_APPROVAL.md`. |
| `Procurement_Hub_Project_Plan.xlsx` | `9` sheets, `66` MVP tasks `T01`–`T66` (`13` cols `A..M`), all `Chưa bắt đầu` (`0` actual hours), `114+` Excel formulas | **Authoritative Task Plan (Incomplete Schema for Markdown Workflow)** | Has live `COUNTIF`/`COUNTIFS`/`SUMIFS` formulas across `Tổng quan`, `Tính năng`, `Kế hoạch tuần`, `Mục tiêu`, plus `Dropdown options`. **Missing**: `Task Type`, `Phase`, `SRS Reference`, `Module`, `Dependencies`, `Assigned Agent`, `Harness Status`, `Start Time`, `End Time`, `Duration`, `Test Status`, `Evidence`, `Report`, `Human Decision`, `Review Notes`, `Next Task`. |
| `Procurement_Hub_SRS.pdf` & `docs/srs/` | PDF `PH-SRS-2026-004` v2.2 (`687` pages) + `142+` MD files + `102` `.jpeg` assets + `requirement-index.json` (`712` items) + `SRS_INTEGRITY_AUDIT.md` | **Verified SRS Baseline (`VERIFIED_COMPLETE`)** | Covers `15/15` chapters, `14/14` appendices, `23` `MOD`, `74` `FR`, `32` `BR`, `42` `UC`, `96` `ENT`, `110` Public + `13` Internal APIs, `35` `ERR`, `20` `NFR`, `24` `CONC`, `4` `SAGA`, `115` `TC`, `22` `SEC`, `102` `DIAG`. |
| `docs/architecture/` & `docs/audit/` & `docs/harness/` | `DECISION_LOG.md` (`DEC-001..007`), `CONFLICT_REGISTER.md` (`CONF-001..014`), `LEGACY_TO_CANONICAL_MAPPING.md`, Stage A–F audit/harness docs | **Verified Knowledge Assets (Preserve & Reuse)** | Existing architectural decisions and `T01`–`T66` conflicts are already documented; `.harness/DECISION_LOG.md` should reference/consolidate `docs/architecture/DECISION_LOG.md` without contradicting it. |
| Product Codebase (`backend/`, `frontend/`, `ai-service/`, `contracts/`, `infrastructure/`, `tests/contract/`) | Stage C foundation fixes + `:shared-kernel` + canonical JSON schemas (`13` modified, `91+` new files in `git status`) | **Product Codebase (STRICTLY PRESERVE)** | Python files in `ai-service/` (`app/*`, `tests/*`) and `tests/contract/validate_contracts.py` are **product/contract tooling**, NOT Harness runtime — MUST NOT be touched or deleted. |

---

## 2. Classification of Existing Capabilities & Files

### A. Capabilities Implemented in Python Runtime (To Replace with Markdown Workflow Rules + Excel)
- Intake / bootstrap (`harness_cli.py bootstrap`) -> Replace with mandatory 12-file startup reading protocol in `AGENTS.md` + `.harness/WORKFLOW.md` + `PROJECT_STATE.md`.
- Task Registry & Status Transitions (`import_excel.py`, `state_machine.py`) -> Replace with Excel `Procurement_Hub_Project_Plan.xlsx` (`A..M` preserved + appended `N..AC` Harness columns) + `.harness/task-management/{TASK_RULES.md, TASK_STATUS.md, TASK_DEPENDENCY_RULES.md, TASK_CHANGE_HISTORY.md}`.
- Session / Time / Execution Tracking (`manager.py`, `checkpoints/manager.py`, `crash_recovery.py`) -> Replace with `.harness/sessions/{SESSION_RULES.md, SESSION_LOG.md, AI_WORK_HISTORY.md}`, `Start Time` / `End Time` / `Duration` in Excel, and clean Git + Markdown interruption checks.
- Cross-AI Handoff (`handoff/engine.py`) -> Replace with `.harness/handoff/{HANDOFF_RULES.md, CURRENT_HANDOFF.md, HANDOFF_HISTORY.md}` & `.harness/templates/HANDOFF_TEMPLATE.md`.
- Self-Testing & Task Reporting (`testing/runner.py`, `orchestrator/engine.py`) -> Agents run project native build/test commands (`gradlew.bat`, `npm test`, `pytest`, `validate_contracts.py`) directly in terminal, paste verbatim evidence into `.harness/reports/tasks/TASK-<ID>-REPORT-v<N>.md` per templates, and update Excel.
- Human Approval Gate (`approvals/gate.py`) -> Replace with `.harness/approval/{HUMAN_APPROVAL_RULES.md, APPROVAL_HISTORY.md, PENDING_APPROVAL.md}` + `REVIEW_REQUIRED` stop rule + Human `ACCEPT / REQUEST CHANGES / REJECT / PAUSE / NEED DISCUSSION`.

### B. Complete Inventory of Python Harness Runtime Files Currently Present

**Must NOT be deleted during initial migration (Stage M requires inventory, backup, migration check, and human confirmation first):**
- `.harness/harness_cli.py`, `.harness/pyproject.toml`, `.harness/__init__.py`
- `.harness/cli/{__init__.py, main.py}`
- `.harness/core/{__init__.py, config_loader.py, models.py}`
- `.harness/core/{dependency/__init__.py, dependency/dag.py, execution/__init__.py, execution/manager.py, lifecycle/__init__.py, lifecycle/state_machine.py, orchestrator/__init__.py, orchestrator/engine.py, recovery/__init__.py, recovery/crash_recovery.py}`
- `.harness/agents/{__init__.py, shared/__init__.py, shared/runtime.py, development/__init__.py, development/registry.py, testing/__init__.py, testing/registry.py}`
- `.harness/approvals/{__init__.py, gate.py}`
- `.harness/checkpoints/{__init__.py, manager.py}`
- `.harness/handoff/{__init__.py, engine.py}`
- `.harness/policies/{__init__.py, enforcer.py}`
- `.harness/providers/{__init__.py, interfaces/__init__.py, interfaces/base.py, adapters/__init__.py, adapters/registry.py}`
- `.harness/registry/{__init__.py, tasks/__init__.py, tasks/import_excel.py}`
- `.harness/storage/{__init__.py, db.py, migrations/001_init_harness.sql, harness.db}`
- `.harness/testing/{__init__.py, runner.py}`
- `.harness/context/{__init__.py, generator.py}`
- `.harness/state/{__init__.py, context_lookup.py}`
- `.harness/scripts/{harness.ps1, harness.sh}`
- `.harness/tests/{__init__.py, test_harness_core.py, test_synthetic_e2e_and_cross_ai.py}`

**Product Python Files Explicitly Exempt (Preserve Forever):**
- `ai-service/**/*` (`SVC-11` FastAPI AI Procurement Assistant & `pytest`)
- `tests/contract/validate_contracts.py` (Contract schema validator)

---

## 3. Existing Task Data, Evidence & Conflicts Observed

1. **Task State (`T01`–`T66`)**:
   - All `66` Excel rows in `Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần` `rows 2..67`) are `Chưa bắt đầu` (`0` actual hours).
   - SQLite `.harness/storage/harness.db` mirrors `66 / 66` `BUSINESS_MVP` tasks strictly at `NOT_STARTED`, `0` human approvals on MVP tasks, `6` `TEST_PASSED` runs and `2` historical `TEST_FAILED` runs in `test_runs` (`tst_0f0664f370e5` `9/9` harness tests, `tst_cde90cfdfb56` backend Gradle, `tst_7598027b4054` frontend Vitest, `tst_1524fab66056` AI pytest, `tst_ca5cd28238de` contract schemas), plus `audit_events`.
2. **Conflicts & Schema Gaps Found Before Migration**:
   - **Conflict 1 (Status Vocabulary)**: Existing Excel `'Task theo tuần'!H` uses 5 Vietnamese strings (`Chưa bắt đầu`, `Đang làm`, `Chờ review`, `Bị chặn`, `Hoàn thành`) referenced by `COUNTIF`/`COUNTIFS` formulas on `Tổng quan`, `Tính năng`, `Kế hoạch tuần`, whereas Stage D 7.4 mandates 13 English statuses (`NOT_STARTED..APPROVED`). **Resolution**: Keep `'Task theo tuần'` columns `A..M` 100% intact for dashboard formulas (auto-mapped conservatively when Human decides), and append columns `N..AC` carrying ALL 20 Stage D fields + validated `Harness Status`!
   - **Conflict 2 (Missing Dependencies in Excel)**: `Procurement_Hub_Project_Plan.xlsx` lacks a `Dependencies` column (`SRS-SPEC-005`). **Resolution**: Populate `Dependencies` explicitly marked `NEEDS_HUMAN_CONFIRMATION (Proposed: ...)` or `UNRESOLVED_IN_EXCEL` based on SRS/Excel analysis without turning inferred edges into official approvals.
   - **Conflict 3 (Existing `.harness/handoff/` Overlap)**: Python runtime `handoff/engine.py` shares the `.harness/handoff/` folder with new Stage C Markdown files (`HANDOFF_RULES.md`, `CURRENT_HANDOFF.md`, `HANDOFF_HISTORY.md`). Both can coexist cleanly until user approves cleanup of proposed Python runtime files in Stage M!
   - **Conflict 4 (Historical Stage A–F `UH-001`–`UH-030` vs Markdown Migration)**: Preserve existing SQLite test/audit evidence (`HARNESS_TEST_RESULTS.md`, `.harness/logs/tests/*.log`, `git status` Stage C fixes) inside a backup archive and reference them cleanly in `.harness/DECISION_LOG.md` & `CHANGELOG.md`.

---

## 4. Safe Migration Plan (Stage B -> Stage O)

1. **Stage B**: Verify SRS baseline compliance & write `.harness/srs/{SRS_RULES.md, TRACEABILITY_RULES.md, SRS_TRACEABILITY_RULES.md}` linking to verified `docs/srs/requirement-index.json` (`712` items) and listing ambiguities needing human confirmation.
2. **Stage C**: Implement full Markdown-based `.harness/` architecture (`AGENTS.md`, `RULES.md`, `WORKFLOW.md`, `PROJECT_OVERVIEW.md`, `PROJECT_STATE.md`, `DECISION_LOG.md`, `CHANGELOG.md`, `task-management/`, `sessions/`, `handoff/`, `reports/`, `approval/`, `change-management/`, `templates/`) consolidated around **one single source of project truth** (`.harness/PROJECT_STATE.md` + Excel + `CURRENT_HANDOFF.md`).
3. **Stage D**: Create untouched binary backup of `Procurement_Hub_Project_Plan.xlsx` under `.harness/backups/`, inspect/preserve all `9` sheets & `114+` formulas, append `N..AC` (`20`-field compliance + SRS refs + `T01`–`T66` conservative dependency proposals marked `NEEDS_CONFIRMATION`), and test Excel formula/data-validation integrity programmatically.
4. **Stage M (Safe Non-Destructive Preparation)**: Export SQLite `harness.db` evidence snapshot to `.harness/backups/`, keep all product Python untouched (`ai-service/`, `validate_contracts.py`), mark Python Harness runtime **DEPRECATED** in `AGENTS.md` / `README.md`, and emit `.harness/reports/PYTHON_HARNESS_CLEANUP_PROPOSAL.md` **awaiting explicit human confirmation before deleting any Python Harness file**.
5. **Stage O**: Execute all `7` Migration Acceptance Tests (`AGENTS Bootstrap`, `Excel Task Management`, `Human Approval Gate`, `Self Testing & Reporting`, `Cross-AI Continuity`, `Interruption Recovery`, `SRS Compliance`) using isolated **synthetic tasks (`SYN-MIG-*`)** without starting `T01`–`T66`, record verifiable outputs/logs, clean up temporary synthetic mutations from production Excel/docs while keeping archived test evidence in `reports/`, and present the Section 20 Final Report stopping at **`MIGRATION_COMPLETED_AWAITING_HUMAN_ACCEPTANCE`**.
