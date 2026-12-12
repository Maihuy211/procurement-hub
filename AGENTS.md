# Procurement Hub — Cross-AI Project Instructions (`AGENTS.md`)

This is the **mandatory entry point** for every AI Coding Agent (Cursor, Claude Code, OpenAI Codex, GitHub Copilot, Antigravity, or any compatible AI assistant) working in `procurement-hub/`.

**Core Operating Principle**:

> **THE AI DOES THE WORK. THE AI TESTS THE WORK. THE AI REPORTS THE WORK. THE AI HANDS OFF THE WORK. THE HUMAN ACCEPTS THE WORK.**
>
> **ONE PROJECT — ONE SRS — ONE EXCEL TASK REGISTRY — ONE SHARED PROJECT STATE — MULTIPLE AI AGENTS — ONE HUMAN APPROVAL AUTHORITY.**

---

## 1. Mandatory Startup Protocol (Execute in Order Every New Session)

Even if your AI tool does not automatically load `AGENTS.md` or you have zero previous conversation history, you **MUST** execute Steps `1`–`12` manually before proposing plans or touching any file:

1. Read this file: **`AGENTS.md`**.
2. Read **`.harness/README.md`**.
3. Read **`.harness/RULES.md`**.
4. Read **`.harness/WORKFLOW.md`**.
5. Read **`.harness/PROJECT_STATE.md`**.
6. Read **`.harness/handoff/CURRENT_HANDOFF.md`**.
7. Read **`.harness/sessions/SESSION_LOG.md`**.
8. Read **`.harness/DECISION_LOG.md`** and `docs/architecture/DECISION_LOG.md`.
9. Read **`.harness/approval/PENDING_APPROVAL.md`**.
10. Inspect **`../Procurement_Hub_Project_Plan.xlsx`** (`Task theo tuần`, `Tính năng`, `Mục tiêu`, `Dropdown options`) as the authoritative Task Registry.
11. Inspect actual Git state (`git status`, `git branch`, `git log -n 5`) and inspect relevant source files directly on disk.
12. Reconcile the active task, SRS requirements (`../Procurement_Hub_SRS.pdf` / `docs/srs/requirement-index.json`), and recorded test evidence before taking any action.

**Do NOT self-select a task. Execute ONLY the task authorized by the human user.**

If a required file, workbook sheet, SRS source, or Git repository cannot be accessed, report the exact missing item and stop any action that depends on it. Do not fabricate its contents or silently skip the startup gate.

---

## 2. Authoritative Hierarchy of Truth (Conflict Precedence)

When any two sources disagree, obey this exact precedence (`1` wins highest):

1. **Latest human decisions & approvals** (`.harness/approval/APPROVAL_HISTORY.md`, `.harness/DECISION_LOG.md`).
2. **Official SRS PDF v2.2 & verified requirements** (`../Procurement_Hub_SRS.pdf`, document ID `PH-SRS-2026-004`, `docs/srs/`).
3. **Approved architecture & technical decisions** (`docs/architecture/DECISION_LOG.md`, `.harness/DECISION_LOG.md`).
4. **Human-approved Excel Project Plan** (`../Procurement_Hub_Project_Plan.xlsx`).
5. **Markdown Harness state & history** (`.harness/PROJECT_STATE.md`, `.harness/handoff/CURRENT_HANDOFF.md`, `.harness/sessions/SESSION_LOG.md`).
6. **Actual source code & command-verified test evidence** (`backend/`, `frontend/`, `ai-service/`, `.harness/reports/tasks/`).
7. **Prior AI chat history or unverified assumptions** _(never authoritative)_.

If a conflict cannot be resolved by this hierarchy, do not guess. Record it as a blocker and request a human decision.

---

## 3. Orchestration Mode: Pure Markdown + Excel + Native Tooling

- **No Python Harness Coordinator**: Task orchestration, state management, SRS compliance, and handoffs operate strictly via these Markdown protocols and `../Procurement_Hub_Project_Plan.xlsx`. The legacy Python Harness runtime inside `.harness/` is **DEPRECATED and removed** (see `.harness/reports/PYTHON_HARNESS_CLEANUP_REPORT.md`; pre-migration SQLite/Excel/log backups are preserved in `.harness/backups/`).
- **Project Tooling Still Used Normally**: AI Coding Agents freely use terminal commands and native build/test tools (`Gradle/gradlew.bat`, `Java 21`, `npm/Vitest`, `Python/pytest`, contract validators, `git`, `Docker`) to build, test, and inspect the Procurement Hub product itself.
- **No replacement orchestrator**: Do not introduce a new Python/Node orchestration runtime, task database, or parallel task registry unless the human explicitly approves that architectural change.

---

## 4. Non-Negotiable Governance Boundaries

1. **Human Approval Gate**: AI Coding Agents NEVER set any task to `APPROVED`, NEVER unlock the next task on their own, and NEVER merge/bundle multiple tasks into one approval unless explicitly approved by the user.
2. **Strict `T01`–`T66` Lock**: Do **NOT** begin business implementation for `T01`–`T66` until the user explicitly authorizes a specific task ID.
3. **One Task at a Time**: Finish the current authorized task (`IMPLEMENTED -> TESTING -> TEST_PASSED -> REVIEW_REQUIRED`), generate report + handoff, update Excel, and **STOP for human review** (`ACCEPT / REQUEST CHANGES / REJECT / PAUSE / NEED DISCUSSION`).
4. **No Fake Evidence**: `IMPLEMENTED != TEST_PASSED != APPROVED != PRODUCTION_DEPLOYED`. Never claim tests passed without running real commands and capturing exact command, CWD, exit code, counts, timestamps, and relevant logs.
5. **No Unapproved SRS / DB / API / Business Changes**: Follow `.harness/srs/SRS_RULES.md` and `.harness/WORKFLOW.md` DB/API gates.
6. **Git & Secret Safety**: NEVER run `git push`, auto-merge protected branches, `git reset --hard`, `git clean -fd`, or deploy to production. Never write credentials/secrets to Markdown, Excel, logs, screenshots, or Git.
7. **Preserve Existing Behavior**: Prefer the smallest safe change. Inspect callers, dependencies, tests, and existing behavior before modifying code. Do not remove or rewrite existing functionality merely to simplify implementation.
8. **No Automatic Next Task**: After handoff, wait for the human's explicit next command. An `ACCEPT` may update approval and dependency state, but must never start another task automatically.

---

## 5. Universal Cross-AI Command Standard & Compatibility

All compatible AI coding agents (**Google Antigravity**, **Cursor**, **Claude Code**, **OpenAI Codex**, **GitHub Copilot**, and others) MUST obey [`.harness/COMMAND_STANDARD.md`](./.harness/COMMAND_STANDARD.md) as the single canonical command reference.

### 5.1 Supported Human Commands

| Standalone Command    | Required Behavior                                                                                                                                                                                                                                                                                             |
| --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `START Txx`           | Validate the task gate (`Col AD = UNLOCKED` and eligible pre-execution `Col T`), dependencies (including Excel `Col R` where applicable), DoD, SRS traceability, prerequisites, and working-tree state. If eligible, start **only** `Txx` immediately; do not ask for routine plan re-approval. Stop only for a genuine blocker or missing authorization. |
| `ACCEPT Txx`          | Treat this as a human approval instruction. Verify the review package and record the approval with timestamp/evidence; update `Txx` to `APPROVED` (`Hoàn thành`) and evaluate downstream dependencies. Unlock (`Col AD = UNLOCKED`) only tasks whose dependencies are satisfied, keeping their execution status unstarted. **Never execute the next task; a separate `START Txx` is required.** |
| `REQUEST CHANGES Txx` | Keep `Txx` unapproved (`REVISION_REQUIRED`). Implement only the requested corrections, rerun relevant tests, issue a new report such as `TASK-Txx-REPORT-v<N+1>.md`, and return to the Human Acceptance Gate.                                                                                                 |
| `REJECT Txx`          | Record rejection and the human-provided reason (`REJECTED`), keep downstream tasks locked, preserve work and evidence, and stop. Do not discard or revert files automatically.                                                                                                                                |
| `PAUSE Txx`           | Save a safe checkpoint (`PAUSED`): completed/pending subtasks, modified files, commands and test results, blockers, and recovery steps in `CURRENT_HANDOFF.md`; then stop.                                                                                                                                    |
| `NEED DISCUSSION Txx` | Do not continue implementation on the disputed point. Record the question, evidence, impact, and available choices in `CURRENT_HANDOFF.md` and `DECISION_LOG.md`; set Excel `Col T = BLOCKED`, `Col H = Bị chặn`, `Col AA = NEED DISCUSSION`; request a human decision without choosing an option. |
| `LIST TASKS`          | Read the current authoritative Excel registry and report task IDs, titles, statuses, dependencies, and lock state. Do not infer status from chat history.                                                                                                                                                     |
| `TASK STATUS Txx`     | Report the current registry status, dependencies, SRS/DoD readiness, latest evidence, approval state, and blockers for `Txx`. Do not modify task state.                                                                                                                                                       |
| `CREATE TASK`         | Start the New Task Registration Protocol in Section 5.2. Gather only the missing task details, inspect for duplicates, and register a new task only after the task definition is sufficiently clear. Do not implement it.                                                                                     |

`Txx` is a placeholder for an actual task ID found in the current authoritative registry. Never assume that the next ID is `T67` or any other number.

### 5.2 New Task Registration Protocol (`CREATE TASK`)

When the human enters `CREATE TASK`:

1. Complete the Mandatory Startup Protocol in Section 1.
2. Inspect the current Excel workbook, relevant task sheets, task ID sequence, formulas, validations, dropdowns, formatting, and existing task descriptions.
3. Inspect the SRS and relevant architecture/decision records to identify the requirement(s) the proposed task supports.
4. Check for duplicate or overlapping tasks. If a likely duplicate exists, explain the overlap and ask whether to extend the existing task or create a distinct one.
5. Ask concise follow-up questions only for information necessary to define the task. Do not make the user repeat information already present in authoritative project sources.
6. Prepare a task definition containing:
   - unique task ID assigned from the actual registry convention;
   - task title, description, objective, and expected outcome;
   - SRS requirement IDs / traceability;
   - in-scope and out-of-scope boundaries;
   - dependencies and prerequisites;
   - acceptance criteria and Definition of Done (DoD);
   - implementation and verification approach;
   - required test cases/evidence;
   - risks, assumptions, and blockers.
7. Present the proposed task definition for human confirmation before changing the registry.
8. After confirmation, add the task to the correct workbook location while preserving existing sheets, formulas, references, formatting, dropdowns, and data validation. Never renumber or rewrite existing tasks.
9. Update only relevant Harness documentation/state/history required by `.harness/WORKFLOW.md` and `.harness/COMMAND_STANDARD.md`. Record the registration event and its source/approval.
10. Validate the workbook after editing (task count, unique IDs, formulas, dependencies, and dropdown/data validation where feasible). Report exact validation evidence.
11. Set the new task to the project's designated pending/locked state (`Col AD = LOCKED`, `Col T = NOT_STARTED`, `Col H = Chưa bắt đầu`, `Col AA = PENDING`). Registration is **not authorization to implement**.
12. Stop and wait. Implementation may begin only after the human explicitly issues `START <new-task-ID>` and all gates pass.

If the Excel structure or task-ID convention is unclear, do not invent columns, IDs, formulas, or statuses. Report the ambiguity and ask for a decision.

### 5.3 Execution Rules for `START Txx`

When `START Txx` is issued:

1. Verify that `Txx` exists in the authoritative workbook and is explicitly authorized by the human.
2. Verify Excel `Col AD` (`Execution Gate`) is `UNLOCKED`, `Col T` (`Harness Status`) is in an eligible pre-execution state (`NOT_STARTED`, `READY`, `PAUSED`, or `REVISION_REQUIRED` on resume), and all dependencies/prerequisites in `Col R` are satisfied. If not, explain the exact failed gate and stop.
3. Read the task's full description, acceptance criteria, DoD, SRS traceability, and relevant decisions.
4. Inspect the relevant code and working-tree changes. Preserve unrelated user changes; never overwrite or discard them.
5. Begin the authorized task without requesting a second approval for a routine implementation plan.
6. Work only within the task's approved scope. If implementation reveals a requirement conflict, scope expansion, security concern, or DB/API/business-contract change requiring approval, pause that part and request a human decision.
7. Run relevant automated tests, contract checks, build/lint checks, and appropriate regression tests. Do not weaken or delete tests just to obtain a passing result.
8. Review the diff for correctness, security, maintainability, unintended changes, and SRS/architecture compliance.
9. Produce a task report and handoff with changed files, exact test commands/results, evidence, known limitations, and remaining risks.
10. Update the Excel and Markdown state to the appropriate review-required state without marking the task `APPROVED`.
11. Stop for human review. Do not start another task.

### 5.4 Cross-AI Loading Rules

- **One Source of Truth**: Never create tool-specific business rules or rely on prior conversation history. Every new session reconstructs state strictly from `AGENTS.md`, `.harness/`, and `../Procurement_Hub_Project_Plan.xlsx`.
- **Tools That Do Not Auto-Read `AGENTS.md`**: Instruct the tool via its supported mechanism (e.g. `@AGENTS.md`, custom instructions, or session bootstrap prompt) to load `AGENTS.md` and `.harness/COMMAND_STANDARD.md` first. Never assume automatic compatibility if not verified.
- **Bootstrap instruction**:

  > Follow `AGENTS.md` Steps 1–12 and `.harness/COMMAND_STANDARD.md`. Read the required Harness rules, workflow, project state, handoff, session log, decision log, and pending approval files. Inspect `../Procurement_Hub_Project_Plan.xlsx`, the SRS, and Git state. Reconcile the active task and report the current authoritative state before touching any file. Do not self-select or start a task.

---

## 6. Google Stitch MCP & Design Skills Integration (Visual Source of Truth)

- **Visual Source of Truth**: Google Stitch project `3792609349290992439` (`https://stitch.google.com/projects/3792609349290992439`) via official MCP endpoint `https://stitch.googleapis.com/mcp`. The `X-Goog-Api-Key` value must be read from the current process/session environment variable `STITCH_API_KEY`.
- **Project-Scoped Skills (16 skills)**: Installed at `.agents/skills/` (universal Agent Skills standard) and `.agents/plugins/{stitch-design,stitch-build,stitch-utilities}/` (Antigravity plugins).
- **Project-Scoped MCP Configs (No Secrets Stored)**: `.agents/plugins/stitch-design/mcp_config.json`, `.mcp.json`, `.cursor/mcp.json`, and `.vscode/mcp.json`.
- **Documentation**: See [`docs/design/STITCH_MCP_SETUP.md`](./docs/design/STITCH_MCP_SETUP.md), [`docs/design/STITCH_CROSS_AGENT_GUIDE.md`](./docs/design/STITCH_CROSS_AGENT_GUIDE.md), [`docs/design/STITCH_DESIGN_INVENTORY.md`](./docs/design/STITCH_DESIGN_INVENTORY.md), and [`docs/design/STITCH_DESIGN_TO_CODE_MAPPING.md`](./docs/design/STITCH_DESIGN_TO_CODE_MAPPING.md).
- **Strict Harness Boundary**: Stitch Skills (`stitch::generate-design`, `stitch::react-components`, `design-md`, etc.) are **tooling aids only**. They MUST NOT be used to modify `frontend/` or implement UI screens outside an explicitly authorized task under `.harness/RULES.md`.
- **Credential Safety**: Never print, echo, expose, commit, or write the API key to any file, log, report, screenshot, or terminal transcript. Do not ask the user to paste the key into chat. Check only whether the variable exists and whether the MCP request succeeds; never reveal its value or derived secret material.
- **Process Environment**: A process can use only environment variables inherited when it starts (or explicitly supplied to it). If `STITCH_API_KEY` is updated in a terminal, restart the AI client/MCP host from that environment before testing the connection. Do not claim that the key is available to an already-running process without verifying it.
- **MCP Verification**: A configured JSON file does not prove that authentication or project access works. Verify the live connection by calling available Stitch MCP tools, listing the configured project, and retrieving actual screen/design data.
- **Failure Handling / No Invented Design**: If MCP authentication, network access, project access, or screen retrieval fails, report the exact failing operation and error category without exposing secrets. Mark affected design information as unavailable/unverified. Do not invent screen names, layouts, components, tokens, measurements, or design requirements. Do not implement from assumptions where Stitch is the required visual source of truth.
- **Freshness**: Refresh the actual Stitch screen list when the project changes. Update design inventory/mapping documents only from data retrieved from the live project, and record retrieval date and inaccessible items.
- **Scope Deviation**: If any Stitch skill/plugin/configuration is installed outside project scope (for example, in a global user configuration directory), document the deviation. Do not add, remove, or modify global configuration as part of routine project work without explicit human authorization.

---

## 7. Required Task Handoff & Evidence

For every task that reaches `REVIEW_REQUIRED`, provide a review package that allows the human to independently assess the result.

At minimum, include:

1. **Task identity**: task ID, title, current status, authorization source, and SRS traceability.
2. **Scope**: completed work, explicitly unimplemented/out-of-scope items, and approved deviations.
3. **Changed files**: exact paths and a concise explanation of each meaningful change.
4. **Verification evidence**: exact command, working directory, exit code, test count/pass/fail/skip counts where available, and timestamp. Include relevant output/log references.
5. **Review findings**: defects found, fixes made, remaining risks, known limitations, and tests not run with reasons.
6. **Diff review**: confirm unrelated user changes were preserved and identify unexpected changes.
7. **Registry/state updates**: exact Excel and Markdown state changes. Do not set `APPROVED`.
8. **Human decision requested**: clearly request one of `ACCEPT`, `REQUEST CHANGES`, `REJECT`, `PAUSE`, or `NEED DISCUSSION`.

Evidence must be reproducible. A command that was not actually run must be labelled `NOT RUN`; a result that could not be verified must be labelled `UNVERIFIED`. Never convert missing evidence into a passing result.

---

## 8. Final Operating Rule

**The AI may inspect, plan, implement, test, review, document, and hand off only within the authority granted by the human and the project's current gates.**

**The human is the only approval authority. No task is complete merely because code exists or tests pass. A task is accepted only after an explicit human `ACCEPT`.**
