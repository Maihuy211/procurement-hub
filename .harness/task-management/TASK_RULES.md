# TASK_RULES.md — Excel Task Management & Execution Governance

- **Authoritative Task Registry**: [`../../../Procurement_Hub_Project_Plan.xlsx`](../../../Procurement_Hub_Project_Plan.xlsx) (`Task theo tuần` worksheet).
- **Command Standard**: [`../COMMAND_STANDARD.md`](../COMMAND_STANDARD.md) (`START Txx`, `ACCEPT Txx`, `REQUEST CHANGES Txx`, `REJECT Txx`, `PAUSE Txx`).
- **Traceability Complement**: [../srs/SRS_TRACEABILITY_RULES.md](../srs/SRS_TRACEABILITY_RULES.md) & [`docs/srs/requirement-index.json`](../../docs/srs/requirement-index.json).

---

## 1. Mandatory Excel Rules

1. **Preserve Original Data**: Never delete, renumber, merge, or overwrite original `T01`–`T66` definitions (`A`–`M`), feature groups `F01`–`F10`, or MVP deadline/hour baselines without an approved Change Request (`.harness/change-management/`).
2. **Preserve Dashboard Formulas**: Columns `A`–`M` of `Task theo tuần` feed `COUNTIF`/`COUNTIFS`/`SUM` formulas on `Tổng quan`, `Mục tiêu`, `Tính năng`, and `Kế hoạch tuần`. Do not rename `A`–`M` headers or move column letters.
3. **Always Backup Before Writing**: Create a timestamped backup copy in `.harness/backups/` before modifying `Procurement_Hub_Project_Plan.xlsx`, and verify row counts + formulas after every write.
4. **Scope Separation (`F01`–`F09` vs `F10`)**: `T01`–`T66` cover `F01`–`F09` (MVP). Features under `F10` are Phase 2 Backlog and are strictly forbidden in MVP tasks unless formally promoted via Human Decision.
5. **Independent Review Loop**: Work on ONE explicitly authorized task at a time. Stopping at `REVIEW_REQUIRED` blocks starting any next task until the user responds `ACCEPT`.

---

## 2. Canonical 20+ Fields in `Task theo tuần`

Columns `A`–`M` remain in their original spreadsheet positions; Columns `N`–`AD` supply the unified Markdown Harness governance columns (`DEC-008`, `FND-001` Option A):

| Excel Col | Field Name | Owner | Purpose |
|---|---|---|---|
| `A`–`G`, `I`–`K` | Original Plan Baseline | Human / Plan | Task ID (`T01`–`T66`), Week, Discipline, Service/Layer, Title, Tech Details & DoD, Deadline, Priority, Feature ID, Estimated Hours |
| `H` | `Trạng thái` *(Summary UI)* | AI -> Human final `Hoàn thành` | Vietnamese dashboard summary (`Chưa bắt đầu`, `Đang làm`, `Chờ review`, `Bị chặn`, `Hoàn thành` — updated from `Chờ review` to `Hoàn thành` ONLY after `ACCEPT`) |
| `L` | `Giờ thực tế` | AI (Actual) | Recorded actual execution hours (real timestamps, never guessed) |
| `M` | `Cảnh báo` | Formula | Automatic overdue warning formula (`=IF(...)`) — DO NOT OVERWRITE |
| `N` | `Task Type` | AI / Human | `Foundation` / `Business` / `Testing` / `Documentation` / `Change` |
| `O` | `Phase` | Plan | `M01` / `M02` / `M03` or `Week 1` / `Week 2` milestone alignment |
| `P` | `SRS Reference` | AI + Traceability | Verified `FR-*`, `BR-*`, `ENT-*`, `API-*`, `NFR-*`, `SEC-*`, `TC-*` IDs |
| `Q` | `Module` | AI + SRS | Canonical SRS module (`MOD-01..MOD-23`, `GW-01`, `INFRA`) |
| `R` | `Dependencies` | Proposed -> Human | Prerequisite Task IDs (tagged `NEEDS_CONFIRMATION` until user approves) |
| `S` | `Assigned Agent` | AI | Tool + Agent role currently holding task lock (e.g. `ClaudeCode/Backend`) |
| `T` | `Harness Status` | AI + Human Gate | Exact 13-state status (`NOT_STARTED..APPROVED`; see `TASK_STATUS.md`) |
| `U` | `Start Time` | AI (Actual) | ISO-8601 timestamp with timezone (`+07:00`) |
| `V` | `End Time` | AI (Actual) | ISO-8601 completion/stop timestamp (`+07:00`) |
| `W` | `Duration` | AI (Computed) | Actual elapsed time between `Start Time` and `End Time` |
| `X` | `Test Status` | AI (Verified) | `NOT_EXECUTED`, `TEST_PASSED`, `TEST_FAILED`, `BLOCKED`, `NOT_VERIFIED` |
| `Y` | `Evidence` | AI | Paths to test logs, commit hash / working revision, report files |
| `Z` | `Report` | AI | `.harness/reports/tasks/TASK-<ID>-REPORT-v<N>.md` |
| `AA` | `Human Decision` | **HUMAN ONLY** | `PENDING`, `ACCEPT`, `REQUEST CHANGES`, `REJECT`, `PAUSE`, `NEED DISCUSSION` |
| `AB` | `Review Notes` | Human / AI Quote | Verbatim human decision feedback and change instructions |
| `AC` | `Next Task` | AI Proposal | Next eligible candidate task subject to dependencies + human authorization |
| `AD` | `Execution Gate` | Human Gate / `ACCEPT` Eval | `LOCKED` or `UNLOCKED` (`'Dropdown options'!$N$2:$N$3`; required `UNLOCKED` before `START Txx`) |

---

## 3. Adding, Editing, or Reprioritizing Tasks

1. User requests for new tasks, edits, reprioritizations, or scope changes follow [`.harness/change-management/CHANGE_REQUEST_RULES.md`](../change-management/CHANGE_REQUEST_RULES.md).
2. New tasks receive sequential unique IDs (e.g., `T67+` for approved extensions, `CHG-*` / `DOC-*` / `HOTFIX-*` as directed by user).
3. Every task addition, split, merge, priority change, or dependency update MUST be logged in [TASK_CHANGE_HISTORY.md](./TASK_CHANGE_HISTORY.md).
