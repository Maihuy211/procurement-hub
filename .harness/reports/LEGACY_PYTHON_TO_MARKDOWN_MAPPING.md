# LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md — 1:1 Capability Mapping (Stage M Steps 1–4)

- **Audit Date**: `2026-12-11` (`Asia/Ho_Chi_Minh`)
- **Purpose**: Verify every function across all `55` Python Harness runtime files, `17` transitional config/context/policy/schema/catalog files, and `11` SQLite DB/log files (`83` total files) is completely replaced or archived BEFORE removing any file.

---

## 1. Pre-Cleanup Integrity Verification

| Check Item | Verified Fact | Reference |
|---|---|---|
| SQLite Binary Parity | Live `.harness/storage/harness.db` matches `.harness/backups/harness.pre-migration.db` byte-for-byte (`sha256=b80798a0c09c4cc053f11a73ff268eef9329f70082d267319c4d7c7759ac50de`) | [`harness.pre-migration.db`](../backups/harness.pre-migration.db) |
| SQLite JSON Export Parity | Every table count (`13` tables: `tasks=96`, `task_dependencies=47`, `audit_events=12`, `test_runs=10`, `schema_migrations=1`, `0` executions/handoffs/approvals) matches live DB 1:1 | [`harness_db_export.json`](../backups/harness_db_export.json) |
| Pre-Migration Excel Backup | `Procurement_Hub_Project_Plan.pre-migration-backup.xlsx` verified (`sha256=8e7f8be82d242df76b59f944184941fc86b4fb4570de095a4d41c6b08d30e073`) | [`Procurement_Hub_Project_Plan.pre-migration-backup.xlsx`](../backups/Procurement_Hub_Project_Plan.pre-migration-backup.xlsx) |
| Legacy Test Logs Archival | All `10` `.harness/logs/tests/*.log` files copied to `.harness/backups/legacy_test_logs/` before cleanup | [`../backups/legacy_test_logs/`](../backups/) |

---

## 2. Functional Mapping — All `55` Python Harness Runtime Files

| # | Legacy Python / Script File | Legacy Symbols / Capability | Markdown / Excel / Native Replacement | Status |
|---:|---|---|---|---|
| 1 | `.harness/__init__.py` | Python package marker | Not needed in pure Markdown `.harness/` | `REPLACED` |
| 2 | `.harness/harness_cli.py` | Entry wrapper invoking `cli.main` | [`AGENTS.md`](../../AGENTS.md) 12-step session startup + terminal native tools | `REPLACED` |
| 3 | `.harness/pyproject.toml` | Package build metadata for `harness_cli` | Replaced by project native toolchains (`Gradle`, `npm`, `ai-service/.venv`) | `REPLACED` |
| 4 | `.harness/scripts/harness.ps1` | PowerShell wrapper for `harness_cli.py` | Direct AI agent execution via `AGENTS.md` + [`WORKFLOW.md`](../WORKFLOW.md) | `REPLACED` |
| 5 | `.harness/scripts/harness.sh` | Bash wrapper for `harness_cli.py` | Direct AI agent execution via `AGENTS.md` + [`WORKFLOW.md`](../WORKFLOW.md) | `REPLACED` |
| 6 | `.harness/cli/__init__.py` | CLI subpackage init | Replaced by `AGENTS.md` human-readable commands/prompts | `REPLACED` |
| 7 | `.harness/cli/main.py` | CLI subcommands (`bootstrap`, `start`, `test`, `handoff`, `approve`, `recovery-scan`) | [`WORKFLOW.md`](../WORKFLOW.md), [`SESSION_RULES.md`](../sessions/SESSION_RULES.md), [`HANDOFF_RULES.md`](../handoff/HANDOFF_RULES.md), [`HUMAN_APPROVAL_RULES.md`](../approval/HUMAN_APPROVAL_RULES.md) | `REPLACED` |
| 8 | `.harness/core/__init__.py` | Core subpackage init | Replaced by Markdown core files | `REPLACED` |
| 9 | `.harness/core/config_loader.py` | YAML loader + gate config flags (`srs_verified_complete`, `business_tasks_execution_enabled`, `forbid_phase2_f10_in_mvp`) | [`PROJECT_STATE.md`](../PROJECT_STATE.md), [`RULES.md`](../RULES.md), [`PROJECT_OVERVIEW.md`](../PROJECT_OVERVIEW.md), [`SRS_RULES.md`](../srs/SRS_RULES.md) | `REPLACED` |
| 10 | `.harness/core/models.py` | Enum & dataclass definitions (`TaskKind`, `TaskStatus`, `TestStatus`, `TraceabilityStatus`, `ApprovalDecision`, `HandoffPackage`, `CheckpointRecord`) | [`TASK_STATUS.md`](../task-management/TASK_STATUS.md), [`SRS_TRACEABILITY_RULES.md`](../srs/SRS_TRACEABILITY_RULES.md), [`HANDOFF_RULES.md`](../handoff/HANDOFF_RULES.md), [`SESSION_RULES.md`](../sessions/SESSION_RULES.md), Excel `Dropdown options!J..M` | `REPLACED` |
| 11 | `.harness/core/dependency/__init__.py` | Dependency subpackage init | [`TASK_DEPENDENCY_RULES.md`](../task-management/TASK_DEPENDENCY_RULES.md) | `REPLACED` |
| 12 | `.harness/core/dependency/dag.py` | `DependencyCycleError`, `UnsatisfiedDependenciesError`, prerequisite checks | [`TASK_DEPENDENCY_RULES.md`](../task-management/TASK_DEPENDENCY_RULES.md) + Excel Col `R` (`Dependencies`) + human confirmation gate | `REPLACED` |
| 13 | `.harness/core/execution/__init__.py` | Execution subpackage init | [`SESSION_RULES.md`](../sessions/SESSION_RULES.md) | `REPLACED` |
| 14 | `.harness/core/execution/manager.py` | `OwnershipConflictError`, execution lease lock, execution ID tracking | [`SESSION_RULES.md`](../sessions/SESSION_RULES.md) + [`SESSION_LOG.md`](../sessions/SESSION_LOG.md) Active Lock check | `REPLACED` |
| 15 | `.harness/core/lifecycle/__init__.py` | Lifecycle subpackage init | [`TASK_STATUS.md`](../task-management/TASK_STATUS.md) | `REPLACED` |
| 16 | `.harness/core/lifecycle/state_machine.py` | Valid transitions, `BusinessTaskLockedError`, `IllegalTransitionError` | [`TASK_STATUS.md`](../task-management/TASK_STATUS.md) 13-state transition matrix + Excel Col `T`/`H`/`AA` + [`RULES.md`](../RULES.md) | `REPLACED` |
| 17 | `.harness/core/orchestrator/__init__.py` | Orchestrator subpackage init | [`WORKFLOW.md`](../WORKFLOW.md) | `REPLACED` |
| 18 | `.harness/core/orchestrator/engine.py` | `UnifiedOrchestrator` routing task intake -> plan -> impl -> test -> review -> handoff -> human gate | [`WORKFLOW.md`](../WORKFLOW.md) Stage F loop + [`AGENTS.md`](../../AGENTS.md) executed directly by active AI coding tool | `REPLACED` |
| 19 | `.harness/core/recovery/__init__.py` | Recovery subpackage init | [`HANDOFF_RULES.md`](../handoff/HANDOFF_RULES.md) | `REPLACED` |
| 20 | `.harness/core/recovery/crash_recovery.py` | `RecoveryPlan`, `CrashRecoveryEngine` detecting dangling `IN_PROGRESS`, preserving dirty edits | [`SESSION_RULES.md`](../sessions/SESSION_RULES.md) crash lock check + [`HANDOFF_RULES.md`](../handoff/HANDOFF_RULES.md) `[CRASH RECOVERY]` + `git status` check + Rule 7 (no destructive reset) | `REPLACED` |
| 21 | `.harness/agents/__init__.py` | Agents package init | [`RULES.md`](../RULES.md) Sec. 3C Role Matrix | `REPLACED` |
| 22 | `.harness/agents/development/__init__.py` | Dev agents init | [`RULES.md`](../RULES.md) Sec. 3C Role Matrix | `REPLACED` |
| 23 | `.harness/agents/development/registry.py` | `register_development_agents` (8 dev roles & write scopes) | [`RULES.md`](../RULES.md) Sec. 3C Role Write-Scope Matrix | `REPLACED` |
| 24 | `.harness/agents/shared/__init__.py` | Shared agent init | [`WORKFLOW.md`](../WORKFLOW.md) | `REPLACED` |
| 25 | `.harness/agents/shared/runtime.py` | `AgentInput`, `AgentOutput`, `AgentRuntime` | Host AI Coding Tool runtime (Cursor, Claude Code, Codex, Copilot, Antigravity) following `AGENTS.md` | `REPLACED` |
| 26 | `.harness/agents/testing/__init__.py` | Testing agents init | [`REPORT_RULES.md`](./REPORT_RULES.md) + [`REVIEW_REPORT_TEMPLATE.md`](./REVIEW_REPORT_TEMPLATE.md) | `REPLACED` |
| 27 | `.harness/agents/testing/registry.py` | `register_testing_agents` (test planner/executor/security/QA/regression) | [`RULES.md`](../RULES.md) Sec. 3C + [`REPORT_RULES.md`](./REPORT_RULES.md) + [`TEST_REPORT_TEMPLATE.md`](./TEST_REPORT_TEMPLATE.md) | `REPLACED` |
| 28 | `.harness/approvals/__init__.py` | Approvals subpackage init | [`.harness/approval/`](../approval/HUMAN_APPROVAL_RULES.md) | `REPLACED` |
| 29 | `.harness/approvals/gate.py` | `HumanApprovalGate` blocking AI self-approval, recording decisions | [`HUMAN_APPROVAL_RULES.md`](../approval/HUMAN_APPROVAL_RULES.md), [`APPROVAL_HISTORY.md`](../approval/APPROVAL_HISTORY.md), [`PENDING_APPROVAL.md`](../approval/PENDING_APPROVAL.md), Excel Col `AA`/`AB` | `REPLACED` |
| 30 | `.harness/checkpoints/__init__.py` | Checkpoints subpackage init | [`HANDOFF_RULES.md`](../handoff/HANDOFF_RULES.md) | `REPLACED` |
| 31 | `.harness/checkpoints/manager.py` | `CheckpointManager`, `sha256_file`, `probe_git_state` | [`CURRENT_HANDOFF.md`](../handoff/CURRENT_HANDOFF.md) + [`SESSION_LOG.md`](../sessions/SESSION_LOG.md) + direct `git status`/`git diff` verification | `REPLACED` |
| 32 | `.harness/handoff/__init__.py` | Python handoff subpackage init *(MD files live alongside in `.harness/handoff/`)* | [`.harness/handoff/`](../handoff/HANDOFF_RULES.md) | `REPLACED` |
| 33 | `.harness/handoff/engine.py` | `HandoffEngine` 20-field JSON handoff serializer & ack | [`HANDOFF_RULES.md`](../handoff/HANDOFF_RULES.md), [`CURRENT_HANDOFF.md`](../handoff/CURRENT_HANDOFF.md), [`HANDOFF_HISTORY.md`](../handoff/HANDOFF_HISTORY.md), [`HANDOFF_TEMPLATE.md`](../templates/HANDOFF_TEMPLATE.md) | `REPLACED` |
| 34 | `.harness/policies/__init__.py` | Policies package init | [`RULES.md`](../RULES.md) | `REPLACED` |
| 35 | `.harness/policies/enforcer.py` | `PermissionEnforcer`, `HarnessSecurityError`, `SECRET_PATTERNS`, `redact_secrets`, blocked commands | [`RULES.md`](../RULES.md) Sec. 1 & Sec. 3 (Protected files, Blocked command patterns, Secret hygiene, Role Write Scopes) | `REPLACED` |
| 36 | `.harness/providers/__init__.py` | LLM providers subpackage init | No in-process LLM API wrapper needed; human chooses any AI Coding Agent (`AGENTS.md` Sec. 5) | `REPLACED` |
| 37 | `.harness/providers/interfaces/__init__.py` | Provider interface init | Obsolete under multi-AI Markdown Harness (`AGENTS.md`) | `REPLACED` |
| 38 | `.harness/providers/interfaces/base.py` | `LLMProvider` abstract interface | Obsolete (Cursor / Claude Code / Codex / Copilot / Antigravity run natively) | `REPLACED` |
| 39 | `.harness/providers/adapters/__init__.py` | Provider adapters init | Obsolete under Markdown Harness | `REPLACED` |
| 40 | `.harness/providers/adapters/registry.py` | `RemoteEnvLLMProvider`, `LocalHostCLIProvider`, `DeterministicOfflineAdapter` | Replaced by tool-agnostic onboarding cheat sheet in [`AGENTS.md`](../../AGENTS.md) Sec. 5 | `REPLACED` |
| 41 | `.harness/registry/__init__.py` | Registry package init | Keep [`requirement-task-mapping.json`](../registry/requirement-task-mapping.json) directly as static JSON reference | `REPLACED` |
| 42 | `.harness/registry/tasks/__init__.py` | Registry tasks init | Obsolete (Excel is direct source of truth per Stage D) | `REPLACED` |
| 43 | `.harness/registry/tasks/import_excel.py` | `_extract_srs_ids`, `_expand_feature_mods`, importing Excel into SQLite | Direct Excel governance in [`TASK_RULES.md`](../task-management/TASK_RULES.md) + `../Procurement_Hub_Project_Plan.xlsx` cols `A..AC` | `REPLACED` |
| 44 | `.harness/state/__init__.py` | State package init | [`PROJECT_STATE.md`](../PROJECT_STATE.md) | `REPLACED` |
| 45 | `.harness/state/context_lookup.py` | `lookup_context` querying SRS & dependency JSON | Direct read of [`PROJECT_STATE.md`](../PROJECT_STATE.md), [`docs/srs/requirement-index.json`](../../docs/srs/requirement-index.json), [`SRS_TRACEABILITY_RULES.md`](../srs/SRS_TRACEABILITY_RULES.md) | `REPLACED` |
| 46 | `.harness/context/__init__.py` | Context generator package init | Direct Markdown maintenance per [`WORKFLOW.md`](../WORKFLOW.md) | `REPLACED` |
| 47 | `.harness/context/generator.py` | `generate_context_bundle` rendering DB snapshots | Replaced by canonical Markdown state files (`PROJECT_STATE.md`, `CURRENT_HANDOFF.md`, `SESSION_LOG.md`) | `REPLACED` |
| 48 | `.harness/storage/__init__.py` | SQLite storage init | Archived cleanly in `.harness/backups/` | `REPLACED` |
| 49 | `.harness/storage/db.py` | `HarnessDatabase` SQLite WAL wrapper | Replaced by Excel + Markdown files + Git history; data preserved in [`harness_db_export.json`](../backups/harness_db_export.json) | `REPLACED` |
| 50 | `.harness/storage/migrations/001_init_harness.sql` | SQLite schema DDL for Harness DB | Archived via `.harness/backups/harness.pre-migration.db` & JSON export | `REPLACED` |
| 51 | `.harness/testing/__init__.py` | Testing package init | [`REPORT_RULES.md`](./REPORT_RULES.md) Sec. 3 & [`TEST_REPORT_TEMPLATE.md`](./TEST_REPORT_TEMPLATE.md) | `REPLACED` |
| 52 | `.harness/testing/runner.py` | `IndependentTestRunner` executing `testing.yaml` subprocesses | AI agents execute native commands from [`REPORT_RULES.md`](./REPORT_RULES.md) Sec. 3 directly & record real evidence per [`TEST_REPORT_TEMPLATE.md`](./TEST_REPORT_TEMPLATE.md) | `REPLACED` |
| 53 | `.harness/tests/__init__.py` | Harness Python unit test pkg | Replaced by Stage O isolated verification & native project test suites | `REPLACED` |
| 54 | `.harness/tests/test_harness_core.py` | Unit tests for Python FSM/DAG/Enforcer | Verified prior to deprecation (`9/9`); now superseded by Markdown workflow tests | `REPLACED` |
| 55 | `.harness/tests/test_synthetic_e2e_and_cross_ai.py` | Synthetic tests for Python CLI | Superseded by Stage O real Markdown/Excel/Handoff/Recovery verification tests | `REPLACED` |

---

## 3. Transitional Configs, Context Projections, Catalogs & DB/Log Files

| Group | Files | Action Taken / Disposition | Rationale |
|---|---|---|---|
| **YAML Configs (`6`)** | `.harness/config/{agents, environments, harness, models, permissions, testing}.yaml` | Rules merged into `RULES.md`, `REPORT_RULES.md`, `PROJECT_STATE.md`; files **SAFE TO DELETE** | Eliminates obsolete Python runner configs & empty directory |
| **Transitional Context (`5`)** | `.harness/context/{CURRENT_PROJECT_STATE.json, PROJECT_CONTEXT.md, ACTIVE_TASK_CONTEXT.md, NEXT_ACTIONS.md, LAST_HANDOFF.md}` | **SAFE TO DELETE** | Eliminates stale `2026-12-11T01:42Z` snapshot that referenced SQLite & `harness_cli.py` (`Single Source of Truth`) |
| **JSON Schemas & Catalogs (`4`)** | `.harness/registry/schemas/{checkpoint, handoff}.schema.json`, `.harness/registry/tasks/{t01_t66_catalog, uh_backlog}.json` | **SAFE TO DELETE** *(KEEP `requirement-task-mapping.json`!)* | `96` tasks (`T01..T66` + `UH-001..030`) already exported in `harness_db_export.json` & Excel |
| **Legacy Policy Docs (`2`)** | `.harness/policies/{approval-policy.md, security-policy.md}` | **SAFE TO DELETE** *(Merged into `RULES.md` Sec. 3 & `HUMAN_APPROVAL_RULES.md`)* | Eliminates stale `PermissionEnforcer` / `permissions.yaml` refs |
| **Legacy SQLite DB (`1`)** | `.harness/storage/harness.db` | **SAFE TO DELETE** | Byte-identical backup in [`harness.pre-migration.db`](../backups/harness.pre-migration.db) & [`harness_db_export.json`](../backups/harness_db_export.json) |
| **Legacy Test Logs (`10`)** | `.harness/logs/tests/*.log` | **ARCHIVE TO `.harness/backups/legacy_test_logs/` THEN REMOVE `.harness/logs/`** | Preserves all pre-migration foundation test outputs (`tst_cde90cfdfb56.log`, etc.) in tracked backup archive |
| **Product Python & Traceability (EXEMPT)** | `ai-service/**/*`, `tests/contract/validate_contracts.py`, `.harness/registry/requirement-task-mapping.json` | **100% PRESERVED** | Strictly exempt per Stage M Rule 7 & SRS traceability |
