# HUMAN_APPROVAL_RULES.md — Human Acceptance Gate & Decision Protocol

> **Supreme Authority**: The Human User is the sole final approver for ALL tasks, scope changes, architecture decisions, and deletions. **AI agents NEVER self-approve (`APPROVED`).** See [`../COMMAND_STANDARD.md`](../COMMAND_STANDARD.md) for standalone `ACCEPT Txx`, `REQUEST CHANGES Txx`, `REJECT Txx`, and `PAUSE Txx` command rules.

---

## 1. Strict Equality Prohibitions

- `IMPLEMENTED` != `TEST_PASSED`
- `TEST_PASSED` != `APPROVED`
- `APPROVED` != `PRODUCTION_DEPLOYED`

Completing implementation and passing automated tests reaches **`REVIEW_REQUIRED`** ONLY.

---

## 2. The 6 Official Human Decisions & Mandatory AI Actions

When a task enters `REVIEW_REQUIRED`, AI MUST present the Task Report (`TASK-<ID>-REPORT-v<N>.md`) + Excel/Handoff updates and STOP until the user issues one of the following:

### A. `ACCEPT`
- Log reviewer, exact decision timestamp (`+07:00`), and notes in [`./APPROVAL_HISTORY.md`](./APPROVAL_HISTORY.md).
- Update Excel (`Procurement_Hub_Project_Plan.xlsx`):
  - `AA` (`Human Decision`) = `ACCEPT`
  - `T` (`Harness Status`) = `APPROVED`
  - `H` (`Trạng thái`) = `Hoàn thành` *(ONLY now — keeps `Tổng quan` progress formulas honest!)*
- Update [`./PENDING_APPROVAL.md`](./PENDING_APPROVAL.md) and [`../PROJECT_STATE.md`](../PROJECT_STATE.md).
- Evaluate eligible next tasks against confirmed Excel Column `R` (`Dependencies`); only set `Col AD` (`Execution Gate`) = `UNLOCKED` for newly unblocked tasks (preserving their unstarted `Col T = NOT_STARTED` / `READY` status). **Never auto-start the next task; a separate explicit `START Txx` command from the user is always required.**

### B. `REQUEST CHANGES`
- Capture verbatim feedback in Excel `AB` (`Review Notes`) and `PENDING_APPROVAL.md` / `APPROVAL_HISTORY.md`.
- Set Excel `AA` = `REQUEST CHANGES`, `T` = `REVISION_REQUIRED`, `H` = `Đang làm`.
- Do NOT start any next task.
- Implement requested fixes cleanly within task scope (or open a Change Request if changes impact approved SRS/schemas/earlier tasks).
- Re-run tests and emit **new report version** `TASK-<ID>-REPORT-v<N+1>.md`. Return to `REVIEW_REQUIRED`. No limit on revision cycles.

### C. `REJECT`
- Record rejection rationale in `APPROVAL_HISTORY.md` and Excel `AB`.
- Preserve all code diffs, reports, logs, and evidence (NEVER silently delete or `git reset --hard`).
- Set Excel `AA` = `REJECT`, `T` = `REJECTED`, `H` = `Bị chặn`.
- Stop cleanly and wait for human instruction (rework, cancel, or scope revision).

### D. `PAUSE`
- Stop safely immediately. Do NOT discard uncommitted work.
- Set Excel `AA` = `PAUSE`, `T` = `PAUSED`, `H` = `Đang làm`.
- Record exact completed vs unfinished subtasks + changed files in `CURRENT_HANDOFF.md`, `SESSION_LOG.md`, and `PROJECT_STATE.md`.
- Wait for explicit human resume authorization.

### E. `NEED DISCUSSION` *(Triggered by SRS Ambiguity, Conflict, or Impact)*
- Halt the affected scope immediately (`Col T` = `BLOCKED`, `Col H` = `Bị chặn`, `Col AA` = `NEED DISCUSSION`).
- Cite exact SRS IDs / Excel rows / code files, present analyzed options, evidence, and impact analysis in `CURRENT_HANDOFF.md` and `DECISION_LOG.md`, and ask the human for a binding ruling.
- NEVER silently guess, pick an unapproved business rule, or mark `APPROVED`/`ACCEPT` on the human's behalf.

### F. `No Response` *(Silence)*
- **Silence is NOT `ACCEPT`.**
- Keep `T` = `REVIEW_REQUIRED`, `H` = `Chờ review`, `AA` = `PENDING`.
- Do NOT transition state or start the next task.
