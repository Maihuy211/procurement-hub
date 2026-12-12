# TASK_REGISTRY_IMPLEMENTATION.md

- **Task IDs**: `UH-010`, `UH-011`
- **Importer**: `.harness/registry/tasks/import_excel.py`
- **Outputs**: `.harness/storage/harness.db` (`tasks` & `task_dependencies`), `.harness/registry/tasks/t01_t66_catalog.json`, `.harness/registry/tasks/uh_backlog.json`, `.harness/registry/requirement-task-mapping.json`

---

## 1. Excel Import Verification (`T01`–`T66` + `UH-001`–`UH-030`)

- Executed `python .harness/harness_cli.py --json init` (`INIT_EXIT:0`):
  - `imported_t_tasks`: **`66`** (`T01`–`T66`, `100%` matching `Procurement_Hub_Project_Plan.xlsx`, untouched original file)
  - `imported_uh_tasks`: **`30`** (`UH-001`–`UH-030`)
  - Business Task Lock Check (`health` & direct SQLite query): **`66 / 66` `BUSINESS_MVP` tasks strictly at `NOT_STARTED`**.
  - Attempting `python .harness/harness_cli.py start --task T01 --agent backend_developer` exits **`2`** (`SECURITY_OR_POLICY_BLOCK`).

## 2. SRS Traceability Distribution (`.harness/registry/requirement-task-mapping.json`)

| Traceability Status | Task Count | Basis |
|---|---:|---|
| `VERIFIED_MAPPING` | `15` | Explicit SRS IDs present in Excel task description/DoD and verified in `docs/srs/requirement-index.json` |
| `PARTIAL_MAPPING` | `33` | Linked to verified SRS `MOD-*` modules via Excel Feature (`F01`–`F09`) without explicit IDs on the Excel row |
| `CONFLICT` | `18` | Tasks with documented Excel-vs-SRS naming/scope conflicts (`CONFLICT_REGISTER.md` / `TASK_GAP.md`: `T02, T06, T08, T09, T11, T14, T18, T19, T22, T23, T35, T37, T38, T40, T45, T48, T50, T66`) |
| `UNMAPPED` / `NOT_VERIFIED` | `0` | — |
