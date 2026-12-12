# CHANGE_REQUEST_RULES.md — Adding, Modifying, Splitting, or Reprioritizing Tasks

Allows the Human User to flexibly add new tasks, edit scope, reprioritize MVP backlog, or propose SRS/architecture adjustments without breaking traceability or losing baseline history.

---

## 1. Change Request Types

- `CR-TASK-ADD`: Add a new user-requested task (`T67+`, `HOTFIX-*`, `DOC-*`, `CHORE-*`).
- `CR-TASK-EDIT`: Modify Task Name, Description, DoD, Estimated Hours, Deadline, or Priority of an unstarted task.
- `CR-REPRIORITIZE`: Reorder implementation priority or Week assignment (`Week 1 <-> Week 2`).
- `CR-DEPENDENCY`: Confirm or update Column `R` dependencies in Excel.
- `CR-REWORK-APPROVED`: Any change impacting an already `APPROVED` task, approved DB schema, approved API contract, or SRS Business Rule.

---

## 2. Mandatory Change Request Workflow

1. **Human Request / Impact Analysis**: Record the requested change, affected Task IDs, SRS Requirement IDs, Module/DB/API impact, and backward-compatibility risks using a new Change Request entry (`CR-YYYY-NNN`) in [`./CHANGE_REQUEST_HISTORY.md`](./CHANGE_REQUEST_HISTORY.md).
2. **SRS Conflict Check**: Verify the change does NOT violate `Procurement_Hub_SRS.pdf` v2.2 unless the user explicitly approves an SRS Amendment in `DECISION_LOG.md`.
3. **Backup Excel Before Edit**: Save a timestamped backup of `Procurement_Hub_Project_Plan.xlsx` under `.harness/backups/`.
4. **Update Excel & Log History**: Apply approved task row/priority/metadata edits cleanly to `Procurement_Hub_Project_Plan.xlsx`, then log the update in `../task-management/TASK_CHANGE_HISTORY.md` and `./CHANGE_REQUEST_HISTORY.md`.
5. **Re-Check Gate Dependencies**: Confirm affected `Task theo tuần` dependencies cleanly before unlocking execution.
