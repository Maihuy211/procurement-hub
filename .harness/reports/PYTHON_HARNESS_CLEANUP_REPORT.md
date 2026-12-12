# PYTHON_HARNESS_CLEANUP_REPORT.md — Stage M Execution Report

- **Executed Timestamp**: `2026-12-11T10:13:35+07:00` (`Asia/Ho_Chi_Minh`)
- **Session ID**: `SESSION-2026-003`
- **Authorization**: User instruction `"Tiếp tục hoàn thiện Stage M – Python Harness Runtime Cleanup"`
- **Capability Mapping Table**: [LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md](./LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md)
- **Verification Manifest**: [stage_m_cleanup_manifest.json](../backups/stage_m_cleanup_manifest.json)

---

## 1. Pre-Cleanup Integrity Verification (Completed Before Any Deletion)

1. **SQLite Parity**: Verified `.harness/storage/harness.db` matched [`.harness/backups/harness.pre-migration.db`](../backups/harness.pre-migration.db) byte-for-byte (`sha256=b80798a0c09c4cc053f11a73ff268eef9329f70082d267319c4d7c7759ac50de`).
2. **SQLite -> JSON Export Parity**: Verified [`.harness/backups/harness_db_export.json`](../backups/harness_db_export.json) matched live SQLite table row counts 1:1 (`13` tables: `tasks=96`, `task_dependencies=47`, `audit_events=12`, `test_runs=10`, `schema_migrations=1`).
3. **Excel Plan Backup**: Verified [`.harness/backups/Procurement_Hub_Project_Plan.pre-migration-backup.xlsx`](../backups/Procurement_Hub_Project_Plan.pre-migration-backup.xlsx) (`sha256=8e7f8be82d242df76b59f944184941fc86b4fb4570de095a4d41c6b08d30e073`).
4. **Gap Closure Before Removal**: Merged protected paths, blocked commands, and role write scopes into [`RULES.md`](../RULES.md) Sec. 3; merged concrete build/runtime/test command matrix into [`REPORT_RULES.md`](./REPORT_RULES.md) Sec. 3; added historical notice in [`docs/harness/README.md`](../../docs/harness/README.md).
5. **Legacy Test Logs Archived**: Copied all `10` `.harness/logs/tests/*.log` files to `.harness/backups/legacy_test_logs/` and verified identical SHA-256 checksums before removal.

---

## 2. Exact List of Removed Deprecated Files & Directories

### A. `55` Python Harness Runtime & Script Files (Removed)
- `.harness/__init__.py`, `.harness/harness_cli.py`, `.harness/pyproject.toml`
- `.harness/scripts/{harness.ps1, harness.sh}`
- `.harness/cli/{__init__.py, main.py}`
- `.harness/core/{__init__.py, config_loader.py, models.py}`
- `.harness/core/dependency/{__init__.py, dag.py}`, `.harness/core/execution/{__init__.py, manager.py}`, `.harness/core/lifecycle/{__init__.py, state_machine.py}`, `.harness/core/orchestrator/{__init__.py, engine.py}`, `.harness/core/recovery/{__init__.py, crash_recovery.py}`
- `.harness/agents/{__init__.py}`, `.harness/agents/development/{__init__.py, registry.py}`, `.harness/agents/shared/{__init__.py, runtime.py}`, `.harness/agents/testing/{__init__.py, registry.py}`
- `.harness/approvals/{__init__.py, gate.py}`
- `.harness/checkpoints/{__init__.py, manager.py}`
- `.harness/handoff/{__init__.py, engine.py}`
- `.harness/policies/{__init__.py, enforcer.py}`
- `.harness/providers/{__init__.py}`, `.harness/providers/interfaces/{__init__.py, base.py}`, `.harness/providers/adapters/{__init__.py, registry.py}`
- `.harness/registry/{__init__.py}`, `.harness/registry/tasks/{__init__.py, import_excel.py}`
- `.harness/state/{__init__.py, context_lookup.py}`
- `.harness/context/{__init__.py, generator.py}`
- `.harness/storage/{__init__.py, db.py, migrations/001_init_harness.sql}`
- `.harness/testing/{__init__.py, runner.py}`
- `.harness/tests/{__init__.py, test_harness_core.py, test_synthetic_e2e_and_cross_ai.py}`

### B. `17` Transitional Config, Context, Policy, Schema & Catalog Files (Removed)
- `.harness/config/{agents.yaml, environments.yaml, harness.yaml, models.yaml, permissions.yaml, testing.yaml}` (`6` files)
- `.harness/context/{CURRENT_PROJECT_STATE.json, PROJECT_CONTEXT.md, ACTIVE_TASK_CONTEXT.md, NEXT_ACTIONS.md, LAST_HANDOFF.md}` (`5` files)
- `.harness/registry/schemas/{checkpoint.schema.json, handoff.schema.json}` (`2` files)
- `.harness/registry/tasks/{t01_t66_catalog.json, uh_backlog.json}` (`2` files)
- `.harness/policies/{approval-policy.md, security-policy.md}` (`2` files)

### C. Legacy SQLite DB, Archived Logs & Empty Legacy Folders (Removed)
- `.harness/storage/harness.db` *(plus `-wal`/`-shm` if present)*
- `.harness/logs/tests/{tst_0f0664f370e5, tst_1524fab66056, tst_7598027b4054, tst_761a53036bb4, tst_bed2c49b66ae, tst_c79f56e289e8, tst_ca5cd28238de, tst_cde90cfdfb56, tst_ec6b171560e6, tst_f252b43574b6}.log` (`10` files — preserved with matching SHA-256 in `.harness/backups/legacy_test_logs/`)
- Removed all `25` `__pycache__` folders and empty legacy subfolders under `.harness/` (`agents/`, `approvals/`, `checkpoints/`, `cli/`, `config/`, `context/`, `core/`, `logs/`, `policies/`, `providers/`, `registry/schemas/`, `registry/tasks/`, `scripts/`, `state/`, `storage/`, `testing/`, `tests/`).

---

## 3. Strictly Preserved Assets (`0` Deletions)

- **Product Python & Contracts (`100%` Untouched)**:
  - `ai-service/**/*` (`SVC-11` FastAPI product code + `pytest`)
  - [`tests/contract/validate_contracts.py`](../../tests/contract/validate_contracts.py)
  - All `backend/`, `frontend/`, `contracts/`, `infrastructure/`, `docs/`
- **SRS & Traceability**:
  - [`docs/srs/requirement-index.json`](../../docs/srs/requirement-index.json) (`712` reqs)
  - [`.harness/registry/requirement-task-mapping.json`](../registry/requirement-task-mapping.json) (`66` tasks mapped)
- **Backups & Migration Evidence**:
  - `.harness/backups/Procurement_Hub_Project_Plan.pre-migration-backup.xlsx`
  - `.harness/backups/harness.pre-migration.db` & `harness_db_export.json` & `stage_m_cleanup_manifest.json`
  - `.harness/backups/legacy_test_logs/*.log` (`10` logs)
- **Stray Legacy Files Remaining Inside `.harness/` (Outside `.harness/backups/`)**: **`0`** (`.py`, `.pyc`, `.yaml`, `.sql`, `.ps1`, `.sh`, `.db`).
