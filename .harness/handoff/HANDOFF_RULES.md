# HANDOFF_RULES.md — Cross-AI Continuity & Zero-Memory Transfer Protocol

Designed so **any** AI Coding Agent (Cursor, Claude Code, Codex, GitHub Copilot, Antigravity) can resume mid-project or mid-task cleanly without access to any previous conversation window, using [`../COMMAND_STANDARD.md`](../COMMAND_STANDARD.md) and [`../reports/TASK_REPORT_TEMPLATE.md`](../reports/TASK_REPORT_TEMPLATE.md).

---

## 1. Mandatory Startup Read Order (For Incoming AI Agent B)

When starting any new conversation or resuming work:
1. Read `../../AGENTS.md` and `../README.md`.
2. Read `../RULES.md`, `../WORKFLOW.md`, `../PROJECT_STATE.md`.
3. Read **`./CURRENT_HANDOFF.md`** (the exact state left by AI Agent A).
4. Read `../sessions/SESSION_LOG.md`, `../DECISION_LOG.md`, and `../approval/PENDING_APPROVAL.md`.
5. Read `../../Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần`).
6. Inspect actual Git working tree (`git status`, `git diff --stat`) and actual files touched.
7. Report understanding + open handoff acknowledgement BEFORE editing any file.

---

## 2. Required 14+ Mandatory Sections in `CURRENT_HANDOFF.md`

Per Master Prompt Section 13.3, every update to `CURRENT_HANDOFF.md` MUST preserve all sections below:
1. Metadata (`Last Agent`, `Session ID`, `Timestamp +07:00`, `Next AI Tool Assumption`)
2. Current Task Status (`Task ID`, `Harness Status`, `Excel H Status`, `Human Decision`)
3. Active SRS Requirements (`FR-*`, `BR-*`, `ENT-*`, `API-*`, `SEC-*`, `TC-*`)
4. Completed Work (strictly verified actions & deliverables)
5. Remaining Work (exact next unfinished steps)
6. Modified Files (exact paths + intent — NEVER fabricate)
7. Test Status & Evidence (commands, exit codes, log paths; `NOT_EXECUTED`/`BLOCKED` where applicable)
8. Known Issues / Blockers
9. Decisions & Ambiguities (human decisions vs open items requiring confirmation)
10. Recommended Next Step (for incoming AI or Human reviewer)
11. Required Human Decision (`NONE` / `ACCEPT / REQUEST CHANGES / REJECT / PAUSE / NEED DISCUSSION`)
12. Rules Reminder for Next AI (especially Task Lock + No Self-Approval + No Auto-Next)

---

## 3. When Handoff Update Is Mandatory

- Before ending ANY working session.
- Whenever a task transitions to `REVIEW_REQUIRED`, `PAUSED`, `BLOCKED`, `TEST_FAILED`, or `APPROVED`.
- Whenever switching AI tools/models (e.g., Antigravity -> Claude Code -> Cursor).
- After recovering from crash/timeout/partial edit (explicitly tag `[CRASH RECOVERY]` and mark unverified files).

Every completed or superseded handoff snapshot MUST be appended as an entry in [`./HANDOFF_HISTORY.md`](./HANDOFF_HISTORY.md).
