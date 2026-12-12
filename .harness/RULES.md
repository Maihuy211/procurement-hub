# RULES.md — Non-Negotiable Governance, Security & Engineering Rules

All AI Coding Agents (Cursor, Claude Code, Codex, GitHub Copilot, Antigravity) MUST follow every rule below without exception.

---

## 1. The 15 Absolute Governance Rules

1. **No AI Self-Approval**: AI agents NEVER set any task to `APPROVED`. Only explicit human response (`ACCEPT`) approves a task.
2. **No Self-Unlocking of Tasks**: AI agents NEVER start the next task on their own; completing one task stops at `REVIEW_REQUIRED` until human `ACCEPT` + dependency verification unlocks the next task.
3. **No Unauthorized Execution**: Never begin coding any `T01`–`T66` or user task unless explicitly authorized by the human user.
4. **No Unilateral SRS Modification**: `../Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2) cannot be rewritten or trimmed to fit incomplete code.
5. **No Changing Approved Business Logic**: Never alter `BR-001`–`BR-032` or previously `APPROVED` task behavior without an approved Change Request (`.harness/change-management/`).
6. **No Unauthorized Deletion**: Never delete files, Excel rows, test evidence, logs, or SQLite/backup snapshots without explicit human approval.
7. **No Destructive Git Commands**: NEVER run `git reset --hard`, `git clean -fd`, `git checkout -- .`, or force operations destroying uncommitted work.
8. **No Auto-Merge**: Never merge into `main` or protected branches autonomously.
9. **No Remote Push**: Never run `git push` or configure remotes autonomously (`CONF-012` / `DEC-007`).
10. **No Production Deployment**: Never run Kubernetes/Helm/Terraform/production deploy commands.
11. **Zero Secret Leakage**: NEVER store API keys, passwords, tokens, JWTs, or `.env` values inside Markdown, Excel, logs, reports, or Git commits.
12. **Zero Fabricated Test Evidence**: Never mark `TEST_PASSED` without running actual commands, reading real exit codes, and recording exact log/output evidence.
13. **Zero Premature Completion Claims**: `IMPLEMENTED` != `TEST_PASSED` != `APPROVED` != `PRODUCTION_DEPLOYED`. Silence from the user is NOT approval.
14. **Persistent State Over Chat Memory**: Never rely on prior conversation memory as project state; read `PROJECT_STATE.md`, `CURRENT_HANDOFF.md`, `SESSION_LOG.md`, `Procurement_Hub_Project_Plan.xlsx`, and actual code.
15. **Immutability of `APPROVED`**: Never modify a previously `APPROVED` task to simplify a new task; open a formal Change Request instead.

---

## 2. Clean Architecture & Product Guardrails

- **Database per Service**: Zero cross-service SQL Foreign Keys or joins across the 11 logical PostgreSQL databases (`ENT-001..ENT-096`). Use logical UUID references, Outbox + Kafka events, and scoped Internal APIs (`API-INT-001..013`).
- **`shared-kernel` Discipline (`DEC-003`)**: `backend/shared-kernel/` is strictly technical infrastructure (HMAC internal context, correlation ID, canonical SRS `ErrorEnvelope`, SRS `EventEnvelope`, outbox/inbox primitives) — zero domain entities or business services.
- **No Unapproved Scope Creep (`F10`)**: `MOD-14, 18 (advanced), 20, 21, 22` belong to Phase 2 (`F10`) and MUST NOT be built inside MVP tasks unless approved.
- **Honest Status on Unrun Environment Checks**: Report `NOT_EXECUTED` or `BLOCKED` whenever Docker Engine, external APIs, or live brokers cannot run.

---

## 3. Protected Files, Blocked Commands & Least-Privilege Role Boundaries

Migrated cleanly from deprecated `.harness/config/{permissions.yaml, agents.yaml}` and `policies/enforcer.py`:

### A. Protected Source & Archive Files
- **NEVER overwrite or corrupt**: `../Procurement_Hub_SRS.pdf`, `../procurement-hub.rar`, `.harness/backups/*`, `.env`, `.env.local`
- **Backup Before Edit**: `../Procurement_Hub_Project_Plan.xlsx` (only update via controlled workflow + verify formulas; never delete `T01`–`T66`).
- **Secret Redaction Hygiene**: Never emit patterns matching `sk-*`, `AIza*`, `ghp_*`, `Bearer *`, passwords, or HMAC signing keys into logs, reports, Excel, or Git.

### B. Strictly Blocked Command Patterns (Unless Explicit Human Emergency Override)
- `git push`, `git merge --no-ff main`, `git reset --hard`, `git clean -fd`, `git checkout -- .`
- `rm -rf /`, `kubectl apply`, `helm upgrade`, `terraform apply`, `docker push`, OS disk `format ` commands

### C. Role Write-Scope Matrix (All AI Tools — `can_approve: NEVER`)

| Role | Primary Responsibility | Permitted Write Scope |
|---|---|---|
| `Requirement Analyst` | Check SRS `FR/BR/UC/API/ENT` & conflict detection | `.harness/reports/` |
| `Software Architect` | Bounded context, Clean Architecture 4 layers, zero cross-DB FK, `DEC-003` checks | `.harness/reports/`, `docs/architecture/` |
| `Database Engineer` | Flyway DDLs (`ENT-001..096`), least-privilege DB roles (`_migrator`/`_app`) | `backend/`, `infrastructure/postgres/`, `docs/database/` |
| `Backend Developer` | Java 21 / Spring Boot / `:shared-kernel` / Flyway within approved plan | `backend/`, `contracts/`, `infrastructure/` |
| `Frontend Developer` | React 18 / TypeScript / Tailwind / Vitest within approved plan | `frontend/`, `contracts/` |
| `AI Service Developer` | FastAPI `SVC-11` product features (isolated trust domain from `.harness/`) | `ai-service/` |
| `Test Planner` / `Executor` / `Security` / `QA` / `Regression` | Independent verification, security `SEC-001..022`, logs & reports (NEVER self-approve) | `.harness/reports/`, automated test suites |
| `Code Reviewer` / `Documentation Agent` | Diff/quality/security audit & docs sync (`AGENTS.md`, `docs/`, `.harness/`) | `docs/`, `.harness/`, `AGENTS.md` |
