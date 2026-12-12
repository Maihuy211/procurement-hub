# COMMAND_STANDARD.md — Universal Cross-AI Command & Lifecycle Standard

> **Single Source of Truth**: All compatible AI coding agents MUST execute the commands below with identical semantics across `T01`–`T66` and any future human-approved tasks. No tool-specific business rules or prior chat-history assumptions are permitted.
>
> This document is subordinate to the governance boundaries in the repository-root `AGENTS.md`. If a conflict exists, follow the authoritative hierarchy in `AGENTS.md` and request human clarification when the conflict cannot be resolved safely.

---

## 1. Standalone User Commands

| User Command | Required Behavior | Gate / Precondition |
|---|---|---|
| `START Txx` | Validate the task and dependencies, then start only `Txx`. | Task exists, explicit human authorization is present, `Col AD` (`Execution Gate`) = `UNLOCKED`, `Col T` is eligible (`NOT_STARTED`/`READY`/`PAUSED`/`REVISION_REQUIRED`), all dependencies are satisfied, and no blocker exists. |
| `ACCEPT Txx` | Record explicit human acceptance, update `Txx` to `APPROVED`, evaluate downstream dependencies, and unlock (`Col AD = UNLOCKED`) only newly eligible tasks. **Do not auto-start another task; a separate `START Txx` is required.** | `Txx` is `REVIEW_REQUIRED`, or the human explicitly identifies a valid acceptance scope. |
| `REQUEST CHANGES Txx` | Record feedback verbatim, keep `Txx` unapproved (`REVISION_REQUIRED`), fix only the requested scope, rerun tests, issue a new versioned report, and return to review. | `Txx` is `REVIEW_REQUIRED` and human feedback is available. |
| `REJECT Txx` | Record the human decision and reason (`REJECTED`), keep downstream tasks locked, preserve all work, and stop. | Explicit human `REJECT Txx`. |
| `PAUSE Txx` | Save a safe checkpoint (`PAUSED`), including completed/pending subtasks, modified files, latest test results, blockers, and recovery instructions; then stop. | An active `Txx` session exists. |
| `NEED DISCUSSION Txx` | Stop work on the disputed point, record the question, evidence, impact, and decision needed, then wait. | An unresolved ambiguity, conflict, or decision requiring the human exists. |
| `LIST TASKS` | Read the authoritative Excel registry and report task IDs, titles, statuses, dependencies, and lock state. Read-only. | Startup/state inspection completed. |
| `TASK STATUS Txx` | Report the current registry status, dependencies, SRS/DoD readiness, latest evidence, approval state, and blockers. Read-only. | `Txx` exists in the authoritative registry. |
| `CREATE TASK` | Start the New Task Registration Protocol in Section 2. Do not implement the proposed task. | Startup/state inspection completed. |

`Txx` is a placeholder for an actual task ID found in the current authoritative registry. Never assume the next ID is `T67` or any other number.

Commands are explicit user instructions, not evidence that their preconditions are satisfied. The agent must verify every gate from the current project files before changing state or code.

---

## 2. New Task Registration Protocol — `CREATE TASK`

When the human enters `CREATE TASK`:

1. Complete the Mandatory Startup Protocol in `AGENTS.md`.
2. Inspect the current Excel workbook and relevant sheets, task ID sequence, formulas, references, validations, dropdowns, formatting, and existing task descriptions.
3. Inspect the official SRS and relevant architecture/decision records to identify the requirement(s) the proposed task supports.
4. Check for duplicate or overlapping tasks. If a likely duplicate exists, explain the overlap and ask whether to extend the existing task or create a distinct task.
5. Ask concise follow-up questions only for information necessary to define the task. Do not ask the user to repeat information already available in authoritative project sources.
6. Prepare a proposed task definition containing:
   - unique task ID assigned from the actual registry convention;
   - title, description, objective, and expected outcome;
   - SRS requirement IDs and traceability;
   - in-scope and out-of-scope boundaries;
   - dependencies and prerequisites;
   - acceptance criteria and Definition of Done (DoD);
   - implementation and verification approach;
   - required test cases/evidence;
   - risks, assumptions, and blockers.
7. Present the proposed task definition and obtain explicit human confirmation **before modifying the workbook or Harness state**.
8. After confirmation, add the task to the correct workbook location while preserving existing sheets, formulas, references, formatting, dropdowns, and data validation. Never renumber or rewrite existing tasks.
9. Update only the relevant Harness documentation/state/history required by `AGENTS.md` and `.harness/WORKFLOW.md`. Record the registration event and the human confirmation.
10. Validate the workbook after editing, including task count, unique IDs, formulas, dependencies, and dropdown/data validation where feasible. Report exact validation evidence.
11. Set the new task to the project's designated pending/locked state (`Col AD = LOCKED`, `Col T = NOT_STARTED`, `Col H = Chưa bắt đầu`, `Col AA = PENDING`). Registration is **not** authorization to implement it and must not mark it `APPROVED` or `UNLOCKED`.
12. Stop and wait. Implementation may begin only after the human explicitly issues `START <new-task-ID>` and all execution gates pass.

If the workbook structure, task-ID convention, status mapping, or insertion location is unclear, do not invent columns, IDs, formulas, or statuses. Report the ambiguity and ask for a human decision.

---

## 3. Exact Command Execution Protocols

### A. `START Txx`

When the user sends `START Txx`, including as a standalone message:

1. Recognize it as a complete standalone instruction.
2. Load the canonical project instructions: `AGENTS.md`, `.harness/RULES.md`, `.harness/WORKFLOW.md`, and this file.
3. Complete all startup checks in `AGENTS.md`, including project state, handoff, session log, approval state, SRS, Excel registry, and Git state.
4. Verify `Txx` exists in `../Procurement_Hub_Project_Plan.xlsx`, sheet `Task theo tuần`.
5. Verify Excel `Col AD` (`Execution Gate`) is exactly `UNLOCKED` and `Col T` (`Harness Status`) is in an eligible pre-execution state (`NOT_STARTED`, `READY`, or `PAUSED`/`REVISION_REQUIRED` when resuming). A `LOCKED` task or any task in an ineligible status MUST NOT be started.
6. Verify all prerequisites in Excel `Col R` (`Dependencies`) are satisfied. Accept only statuses/markers explicitly defined by the workbook and Harness rules (for example `APPROVED`, `ACCEPT`, `Hoàn thành`, or `None [VERIFIED]`). Any unresolved `[NEEDS_CONFIRMATION]`, missing dependency, or ambiguous dependency blocks execution.
7. Read the exact DoD (`Col E`, `Col F`) and SRS traceability (`Col P`, `docs/srs/requirement-index.json`) where those column mappings are confirmed in the current workbook.
8. Inspect relevant source files and the current working tree (`git status`, relevant files, and existing user changes).
9. If all gates pass, begin implementation immediately without asking the user to repeat the command or approve a routine implementation plan.
10. Execute **only** `Txx`. Do not start, implement, or bundle another task.
11. If a genuine blocker exists (locked gate, unmet dependency, SRS conflict, missing environment/configuration, unclear scope, or required approval), stop the blocked work and report the exact blocker and evidence. Do not bypass the gate.

### B. `ACCEPT Txx`

Only an explicit human `ACCEPT Txx` may authorize acceptance. The agent must:

1. Verify that `Txx` is awaiting human review and that the review package exists. Do not infer acceptance from silence, test success, or a previous conversation.
2. Record the human decision, reviewer identity as provided/known, and actual timestamp with `+07:00` offset in `.harness/approval/APPROVAL_HISTORY.md`. Never invent a reviewer identity or timestamp.
3. Create a backup of the Excel workbook in `.harness/backups/` before modifying it.
4. Update the task's approval fields according to the verified workbook schema. The known mapping, if confirmed in the current workbook, is `Col T = APPROVED`, `Col H = Hoàn thành`, and `Col AA = ACCEPT`.
5. Update the relevant approval and project records, including `.harness/approval/PENDING_APPROVAL.md`, `.harness/PROJECT_STATE.md`, `.harness/reports/PROJECT_PROGRESS_REPORT.md`, and `.harness/handoff/CURRENT_HANDOFF.md`, where applicable.
6. Evaluate downstream tasks' `Col R` dependencies against the newly approved task.
7. Unlock **only** downstream tasks that are eligible under the verified dependency and gate rules by setting `Col AD = UNLOCKED` while preserving their unstarted execution status (`Col T = NOT_STARTED` or `READY`, `Col H = Chưa bắt đầu`).
8. Never execute or automatically start the next task. A separate explicit `START Txx` command from the human is required.

If workbook columns or status semantics differ from this document, stop before editing and request reconciliation. Do not force the listed values into an unverified schema.

### C. `REQUEST CHANGES Txx`

1. Read and record the user's feedback verbatim in Excel `Col AB` (`Review Notes`) and `.harness/approval/APPROVAL_HISTORY.md`, if these mappings are confirmed in the workbook.
2. Keep `Txx` unapproved. The expected mapping, if verified, is `Col AA = REQUEST CHANGES`, `Col T = REVISION_REQUIRED`, and `Col H = Đang làm`.
3. Correct **only** the requested scope. If feedback requires an SRS change, DB/API contract change, change to an already-approved task, or material scope expansion, stop and open a Change Request under the project's change-control process.
4. Rerun relevant tests and capture real command output.
5. Produce a revised report, such as `TASK-Txx-REPORT-v<N+1>.md`. Never overwrite a previous report version.
6. Return the task to the Human Acceptance Gate (`REVIEW_REQUIRED` / `Chờ review`) and stop for review.

### D. `REJECT Txx`

1. Record the rejection decision and the human-provided reason in `.harness/approval/APPROVAL_HISTORY.md` and Excel. The expected mapping, if verified, is `Col AA = REJECT`, `Col T = REJECTED`, `Col H = Bị chặn`, and `Col AB = <reason>`.
2. Keep all downstream tasks `LOCKED`.
3. **Do not discard work or automatically revert/delete files.** `git reset --hard` and `git clean -fd` are forbidden.
4. Stop and wait for explicit human instruction.

### E. `PAUSE Txx`

1. Stop implementation safely without discarding uncommitted work.
2. Update Excel only if the workbook's status mapping is verified. The previously defined mapping is `Col AA = PAUSE`, `Col T = PAUSED`, and `Col H = Đang làm`.
3. Save current state, completed/pending subtasks, modified files, latest test results, blockers, and recovery instructions in `.harness/handoff/CURRENT_HANDOFF.md`, `.harness/PROJECT_STATE.md`, and `.harness/sessions/SESSION_LOG.md`.
4. Stop. Do not resume automatically in a later session without a new explicit human instruction.

### F. `NEED DISCUSSION Txx`

1. Stop work only on the disputed decision or affected scope; preserve safe, unrelated work.
2. Record the exact question, relevant source/requirement, evidence, impact, and available choices in `.harness/handoff/CURRENT_HANDOFF.md` and `.harness/DECISION_LOG.md`.
3. Record consistent Excel state for the halted task: `Col T = BLOCKED`, `Col H = Bị chặn`, and `Col AA = NEED DISCUSSION`. Do not choose an option, alter approved requirements, or mark the task `APPROVED`/`ACCEPT` on the human's behalf.
4. Ask the human for a decision and wait.

### G. `LIST TASKS`

1. Complete the relevant startup/state checks in `AGENTS.md`.
2. Read the current authoritative Excel registry; do not use chat history or stale reports as the source of current status.
3. Report task ID, title, execution gate, implementation status, dependencies, and approval/review state where available.
4. Clearly label missing, ambiguous, or unverified fields. Do not edit the workbook or Harness state.

### H. `TASK STATUS Txx`

1. Verify `Txx` exists in the current authoritative Excel registry.
2. Report its current gate/status, dependencies, SRS traceability, DoD readiness, latest test/report evidence, approval state, and blockers.
3. Distinguish verified facts from missing or stale evidence.
4. Do not change task status, unlock tasks, or modify files.

---

## 4. Mandatory Human Acceptance Lifecycle

```text
IMPLEMENTATION
    -> SELF-TEST
    -> CODE REVIEW
    -> HANDOFF
    -> AWAITING HUMAN ACCEPTANCE (REVIEW_REQUIRED)
    -> HUMAN DECISION
       (ACCEPT | REQUEST CHANGES | REJECT | PAUSE | NEED DISCUSSION)
```

- AI agents NEVER self-approve or set a task to `APPROVED`, `ACCEPT`, or `Hoàn thành`.
- Passing automated tests reaches `REVIEW_REQUIRED` only, never `APPROVED`.
- Every completed task reaching `REVIEW_REQUIRED` MUST produce `.harness/reports/tasks/TASK-<ID>-REPORT-v<N>.md` using [`.harness/reports/TASK_REPORT_TEMPLATE.md`](./reports/TASK_REPORT_TEMPLATE.md), and update `.harness/handoff/CURRENT_HANDOFF.md`.
- The report must contain reproducible evidence: exact command, working directory, exit code, test counts/results where available, timestamp, changed files, review findings, risks, and tests not run.
- After handoff, stop and wait. Never automatically start another task.

---

## 5. Cross-AI Compatibility Matrix

All supported tools share **one canonical source of truth** (`AGENTS.md` + `.harness/` + `../Procurement_Hub_Project_Plan.xlsx`) and MUST NOT rely on prior chat history.

| AI Coding Agent | Loading Mechanism for Canonical Instructions | Verification Note |
|---|---|---|
| **Google Antigravity** | Load `AGENTS.md` from workspace root; read `.harness/` and Excel on session start. | Verify actual workspace/session behavior; do not assume a plugin config proves instructions were loaded. |
| **Claude Code** | Load `AGENTS.md` / use a session bootstrap prompt pointing to `AGENTS.md` Steps 1–12. | Configure or explicitly prompt the agent if auto-loading is not verified. |
| **Cursor** | Attach `@AGENTS.md` or use a project rule pointing to `AGENTS.md`. | Require explicit `@AGENTS.md` or verified project rule; do not assume auto-load. |
| **OpenAI Codex** | Load `AGENTS.md` in the repository or use an explicit bootstrap instruction. | Follow `AGENTS.md` Steps 1–12 and verify the files were read. |
| **GitHub Copilot** | Use supported repository instructions/custom instructions or an explicit chat pointer to `AGENTS.md`. | Do not assume auto-load unless verified for the active mode. |
| **Other Compatible Agents** | Load `AGENTS.md` and `.harness/COMMAND_STANDARD.md` at session start. | Reconstruct state strictly from project files and report any unsupported capability. |

---

## 6. Safety, Consistency, and Evidence Rules

1. **Human authority**: Only the human can authorize task execution and acceptance. A command does not override unmet dependencies, SRS gates, or safety restrictions.
2. **One task at a time**: Never implement multiple tasks under one `START` command.
3. **No silent schema assumptions**: Verify workbook columns, status values, formulas, and validations before editing. If they differ from examples in this document, stop and reconcile.
4. **No fabricated evidence**: Never claim a command ran, a test passed, a file changed, a task unlocked, or a human approved unless directly verified.
5. **Preserve user work**: Inspect Git status before changes. Do not overwrite unrelated modifications or discard user work.
6. **No destructive Git operations**: Never run `git reset --hard` or `git clean -fd`; never push, auto-merge protected branches, or deploy production without explicit authorization and applicable project approval.
7. **No secret exposure**: Never write credentials or API keys to Markdown, Excel, logs, reports, screenshots, or Git.
8. **Source-of-truth discipline**: SRS defines business requirements; Excel defines task registry; Harness Markdown defines workflow/state; actual command output defines test evidence; human decisions define approval.
9. **No automatic progression**: Acceptance may make dependent tasks eligible, but does not authorize their execution. A separate `START Txx` is required.
10. **Audit trail**: Every state-changing command must leave a trace in the required approval, project-state, session, handoff, and Excel records as applicable.

---

## 7. Final Rule

**The AI may inspect, plan, implement, test, review, document, and hand off only within the authority granted by the human and the project's current gates.**

**The human is the only approval authority. No task is complete merely because code exists or tests pass. A task is accepted only after an explicit human `ACCEPT`.**
