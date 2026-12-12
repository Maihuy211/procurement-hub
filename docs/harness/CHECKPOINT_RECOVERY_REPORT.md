# CHECKPOINT_RECOVERY_REPORT.md

- **Task IDs**: `UH-016`, `UH-017`
- **Implementations**: `.harness/checkpoints/manager.py`, `.harness/core/recovery/crash_recovery.py`
- **Schema**: `.harness/registry/schemas/checkpoint.schema.json`

---

## 1. Checkpoint Architecture (`chk_<hex12>`)

- Captures `execution_id`, `task_id`, `assigned_agent`, `status`, `execution_stage`, `completed_subtasks`, `pending_subtasks`, `changed_files`, real per-file `SHA-256` digests, `git rev-parse HEAD`, `git status --short`, `last_operation`, `last_test_run_id`, `logs`, `errors`, and `recovery_metadata`.
- Validated via JSON Schema before atomic persistence into SQLite (`checkpoints`) and `.harness/checkpoints/<task_id>/<checkpoint_id>.json`.

## 2. Crash Recovery Protocol (`recovery-scan` / `recovery-plan` / `resume`)

1. `scan_incomplete_executions()` finds all `INTERRUPTED`, `PAUSED`, and stale-lease `RUNNING` executions across restarts.
2. `build_recovery_plan()` recomputes `SHA-256` on disk for every tracked file, flags post-crash file drift cleanly, verifies Git `HEAD`, reports exact completed vs pending subtasks to prevent duplicate work, and sets `preserve_dirty_changes = True` (never deletes user modifications).
3. Verified via automated unit tests (`test_recovery_detects_dirty_edit_without_discarding` & `test_harness_demo_001_full_crash_recovery_lifecycle` in `tst_761a53036bb4` — full crash -> discard in-memory state -> fresh orchestrator restart -> scan -> recover -> finish remaining work -> independent test -> approval).
