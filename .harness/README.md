# Procurement Hub — Markdown-Based Unified AI Development Harness

- **Mode**: Pure Markdown Workflow + Excel Master Plan + Git Evidence + Native Product Tooling
- **Entry Point**: [../AGENTS.md](../AGENTS.md)
- **Status Hierarchy**: Read -> Verify -> Implement Authorized Task Only -> Self-Test -> Report -> Handoff -> Update Excel -> **Wait for Human Review**

---

## 1. Directory Navigation Map

| Path | Responsibility | Authority |
|---|---|---|
| [../AGENTS.md](../AGENTS.md) | Mandatory 12-step AI session startup & cross-tool prompt rules | All AI Coding Agents |
| [COMMAND_STANDARD.md](./COMMAND_STANDARD.md) | Universal Cross-AI standalone commands (`START/ACCEPT/REQUEST CHANGES/REJECT/PAUSE Txx`) & compatibility matrix | Command Standard |
| [RULES.md](./RULES.md) | 15 non-negotiable governance, security, testing & anti-drift rules | Global Enforcement |
| [WORKFLOW.md](./WORKFLOW.md) | Stage E SRS-driven development order + Stage F Task Execution Loop + Design Gates | Process Engine |
| [PROJECT_OVERVIEW.md](./PROJECT_OVERVIEW.md) | Project scope, SRS v2.2 baseline (`PH-SRS-2026-004`), `F01`–`F09` MVP vs `F10` Phase 2, tech stack | Context Anchor |
| [PROJECT_STATE.md](./PROJECT_STATE.md) | Single live project-level summary snapshot (synced with Excel & `CURRENT_HANDOFF.md`) | Live State Snapshot |
| [DECISION_LOG.md](./DECISION_LOG.md) | Human-approved architectural & migration decisions (`DEC-001`–`DEC-008`) | Approved Bindings |
| [CHANGELOG.md](./CHANGELOG.md) | Append-only chronological history of repository & harness milestones | Historical Log |
| [task-management/](./task-management/TASK_RULES.md) | Rules for Excel task lifecycle, 13 unified statuses, dependencies & changes | Task Control |
| [sessions/](./sessions/SESSION_RULES.md) | Session IDs (`SESSION-YYYY-NNN`), real wall-clock logging & crash recovery rules | Continuity |
| [handoff/](./handoff/HANDOFF_RULES.md) | Cross-AI handover rules, [CURRENT_HANDOFF.md](./handoff/CURRENT_HANDOFF.md), [HANDOFF_HISTORY.md](./handoff/HANDOFF_HISTORY.md) | Cross-AI Handover |
| [reports/](./reports/REPORT_RULES.md) | Report templates (`TASK`, `TEST`, `REVIEW`), `tasks/TASK-<ID>-REPORT-v<N>.md`, progress report | Evidence & Reporting |
| [srs/](./srs/SRS_RULES.md) | SRS v2.2 mandatory compliance & [SRS_TRACEABILITY_RULES.md](./srs/SRS_TRACEABILITY_RULES.md) | Business & Contract Truth |
| [approval/](./approval/HUMAN_APPROVAL_RULES.md) | Human Approval Gate (`ACCEPT / REQUEST CHANGES / REJECT / PAUSE / NEED DISCUSSION`), history & pending queue | Final Human Gate |
| [change-management/](./change-management/CHANGE_REQUEST_RULES.md) | Rules & history for user-requested task additions, reprioritizations & scope changes | Controlled Scope |
| [templates/](./templates/NEW_TASK_TEMPLATE.md) | Ready-to-copy templates (`NEW_TASK`, `SESSION`, `HANDOFF`; `TASK_REPORT_TEMPLATE.md` here is a pointer to `reports/TASK_REPORT_TEMPLATE.md`) | Standardization |

---

## 2. Deprecated Python Harness Runtime Removed (`Stage M Completed`)

Prior Python Harness modules (`harness_cli.py`, `core/`, `cli/`, `agents/`, `approvals/`, `checkpoints/`, `storage/`, etc.) are **DEPRECATED and have been removed cleanly**. Pre-migration SQLite DB snapshots, JSON exports, pre-migration Excel backup, and legacy test logs remain permanently archived under `.harness/backups/` (see [reports/PYTHON_HARNESS_CLEANUP_REPORT.md](./reports/PYTHON_HARNESS_CLEANUP_REPORT.md) and [reports/LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md](./reports/LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md)). Product Python code (`../ai-service/` and `../tests/contract/validate_contracts.py`) remains untouched and active.
