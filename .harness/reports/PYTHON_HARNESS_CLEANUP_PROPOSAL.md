# PYTHON_HARNESS_CLEANUP_PROPOSAL.md — Stage M Safe Cleanup Inventory

- **Status**: **PROPOSED ONLY — ZERO FILES DELETED YET (`REQUIRE_HUMAN_CONFIRMATION`)**
- **Proposal Date**: `2026-12-11` (`Asia/Ho_Chi_Minh`)
- **Stage M Safety Rule**: Before deleting ANY legacy Python Harness file or SQLite store, data must be backed up, migration verified, and human owner must explicitly approve this cleanup list.

---

## 1. Preserved Backups Already Created (Stage M Steps 2–4 Complete)

| Backup Artifact | Source | SHA-256 / Counts | Purpose |
|---|---|---|---|
| [../backups/Procurement_Hub_Project_Plan.pre-migration-backup.xlsx](../backups/Procurement_Hub_Project_Plan.pre-migration-backup.xlsx) | `../../Procurement_Hub_Project_Plan.xlsx` | `8e7f8be82d242df76b59f944184941fc86b4fb4570de095a4d41c6b08d30e073` (`9` sheets, `66` tasks, `165` formulas) | Restores exact pre-migration Excel baseline if ever needed. |
| [../backups/harness.pre-migration.db](../backups/harness.pre-migration.db) | `.harness/storage/harness.db` | `b80798a0c09c4cc053f11a73ff268eef9329f70082d267319c4d7c7759ac50de` | Exact binary SQLite snapshot before deprecation. |
| [../backups/harness_db_export.json](../backups/harness_db_export.json) | `.harness/storage/harness.db` | `96` tasks, `47` deps, `10` test_runs, `12` audit_events, `1` migration | Human-readable JSON archive of all historical SQLite evidence (`HARNESS_TEST_RESULTS.md` + prior verification runs). |

---

## 2. Classification of Existing Files (MUST KEEP vs PROPOSED TO DELETE)

### Category A — STRICTLY KEEP FOREVER (Product Code, SRS Traceability, Backups, Markdown Harness)

- **Product Python & Contracts (NEVER DELETE)**:
  - `ai-service/**/*` (`SVC-11` FastAPI AI Procurement Assistant & `pytest` suite)
  - `tests/contract/validate_contracts.py` (`ErrorEnvelope` / `EventEnvelope` JSON Schema verification)
- **SRS & Traceability Assets Kept Inside `.harness/`**:
  - `.harness/registry/requirement-task-mapping.json` *(used by SRS traceability & Excel `SRS Reference` lookup)*
- **Backups & Evidence Logs**:
  - `.harness/backups/*` (`Procurement_Hub_Project_Plan.pre-migration-backup.xlsx`, `harness.pre-migration.db`, `harness_db_export.json`)
  - `.harness/logs/tests/*.log` *(if `.harness/logs/` is removed later, recommend copying `tst_cde90cfdfb56.log`, `tst_7598027b4054.log`, `tst_1524fab66056.log`, `tst_ca5cd28238de.log` into `.harness/backups/legacy_test_logs/` first)*
- **All Markdown Harness Documentation (`42+` files)**:
  - `AGENTS.md`, `.harness/**/*.md` (`task-management/`, `sessions/`, `handoff/`, `reports/`, `srs/`, `approval/`, `change-management/`, `templates/`)

---

### Category B — PROPOSED FOR DELETION AFTER HUMAN APPROVAL (`55` Python Harness Runtime & CLI Script Files)

Replaced completely by `AGENTS.md` + Markdown governance (`.harness/**/*.md`) + `Procurement_Hub_Project_Plan.xlsx`:

- `.harness/__init__.py`, `.harness/harness_cli.py`, `.harness/pyproject.toml`
- `.harness/cli/__init__.py`, `.harness/cli/main.py`
- `.harness/core/__init__.py`, `.harness/core/config_loader.py`, `.harness/core/models.py`
- `.harness/core/dependency/{__init__.py, dag.py}`
- `.harness/core/execution/{__init__.py, manager.py}`
- `.harness/core/lifecycle/{__init__.py, state_machine.py}`
- `.harness/core/orchestrator/{__init__.py, engine.py}`
- `.harness/core/recovery/{__init__.py, crash_recovery.py}`
- `.harness/agents/__init__.py`, `.harness/agents/development/{__init__.py, registry.py}`, `.harness/agents/shared/{__init__.py, runtime.py}`, `.harness/agents/testing/{__init__.py, registry.py}`
- `.harness/approvals/__init__.py`, `.harness/approvals/gate.py`
- `.harness/checkpoints/__init__.py`, `.harness/checkpoints/manager.py`
- `.harness/handoff/__init__.py`, `.harness/handoff/engine.py` *(keep `HANDOFF_RULES.md`, `CURRENT_HANDOFF.md`, `HANDOFF_HISTORY.md`)*
- `.harness/policies/__init__.py`, `.harness/policies/enforcer.py`
- `.harness/providers/__init__.py`, `.harness/providers/adapters/{__init__.py, registry.py}`, `.harness/providers/interfaces/{__init__.py, base.py}`
- `.harness/registry/__init__.py`, `.harness/registry/tasks/{__init__.py, import_excel.py}` *(keep `requirement-task-mapping.json`)*
- `.harness/state/__init__.py`, `.harness/state/context_lookup.py`
- `.harness/context/__init__.py`, `.harness/context/generator.py`
- `.harness/storage/__init__.py`, `.harness/storage/db.py`, `.harness/storage/migrations/001_init_harness.sql`
- `.harness/testing/__init__.py`, `.harness/testing/runner.py`
- `.harness/scripts/harness.ps1`, `.harness/scripts/harness.sh`
- `.harness/tests/__init__.py`, `.harness/tests/test_harness_core.py`, `.harness/tests/test_synthetic_e2e_and_cross_ai.py`

### Category C — PROPOSED FOR ARCHIVE / REMOVAL AFTER HUMAN APPROVAL (`17` Transitional Files + `11` Legacy SQLite/Log Files)

Replaced cleanly by single source of truth (`.harness/PROJECT_STATE.md`, `CURRENT_HANDOFF.md`, `Procurement_Hub_Project_Plan.xlsx`), with SQLite evidence already archived in `.harness/backups/`:

- **Transitional Auto-Generated Context Projections (`5` files)**:
  - `.harness/context/CURRENT_PROJECT_STATE.json`
  - `.harness/context/PROJECT_CONTEXT.md`
  - `.harness/context/ACTIVE_TASK_CONTEXT.md`
  - `.harness/context/NEXT_ACTIONS.md`
  - `.harness/context/LAST_HANDOFF.md`
- **Legacy Python-Harness YAML/JSON Schemas & Duplicate Policies (`12` files)**:
  - `.harness/config/{agents.yaml, environments.yaml, harness.yaml, models.yaml, permissions.yaml, testing.yaml}`
  - `.harness/registry/schemas/{checkpoint.schema.json, handoff.schema.json}`
  - `.harness/registry/tasks/{t01_t66_catalog.json, uh_backlog.json}`
  - `.harness/policies/{approval-policy.md, permission-policy.md}` *(rules superseded cleanly by `.harness/RULES.md` + `.harness/approval/HUMAN_APPROVAL_RULES.md`)*
- **Legacy SQLite DB & Test Logs (`11` files — archive logs to `.harness/backups/legacy_test_logs/` before removal)**:
  - `.harness/storage/harness.db` *(already backed up & JSON-exported in `.harness/backups/`)*
  - `.harness/logs/tests/*.log` (`10` `.log` files from pre-migration checks)

---

## 3. Human Confirmation Required

Reply with one of:
- **`APPROVE PYTHON HARNESS CLEANUP`**: Delete Category B (`.harness/` Python runtime files) + archive Category C after moving legacy test logs to `.harness/backups/legacy_test_logs/`. Keep `ai-service/`, `validate_contracts.py`, `requirement-task-mapping.json`, `.harness/backups/`, and ALL Markdown Harness files 100% intact.
- **`KEEP LEGACY FILES ARCHIVED`**: Retain legacy files read-only inside an archive folder for now; all AI tools still follow `AGENTS.md` and ignore them.
