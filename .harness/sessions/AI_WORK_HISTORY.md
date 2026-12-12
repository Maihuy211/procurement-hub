# AI_WORK_HISTORY.md — Cross-AI Contribution & Verification Ledger

Tracks every completed AI work block with verified deliverables, tools used, and test evidence (preserving `T01`–`T66` audit trail across Cursor, Claude Code, Codex, Copilot, and Antigravity).

---

## 1. Recorded Work History

### Block `WH-2026-001` — Pre-Migration Baseline & Foundation Repair (`SESSION-2026-001`)
- **Agent / Tool**: Antigravity
- **Scope**: SRS v2.2 PDF->Markdown Verification (`docs/srs/`), Architecture Conflict Resolution (`DEC-001..007`), Foundation Repair (`:shared-kernel`, Gradle multi-module build, contracts, Vitest/pytest baseline fixes).
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed)**.
- **Preserved Evidence**:
  - `docs/srs/SRS_INTEGRITY_AUDIT.md` (`687/687` PDF pages, `15/15` chapters, `14/14` appendices, `102/102` diagrams, `712` reqs)
  - `docs/audit/FOUNDATION_REPAIR_REPORT.md`
  - `.harness/backups/harness_db_export.json` *(full archived SQLite `test_runs` + `audit_events` exported during Stage M)*

### Block `WH-2026-002` — Markdown Unified AI Harness Migration (`SESSION-2026-002`)
- **Agent / Tool**: Antigravity
- **Scope**: Stage A Read-Only Audit -> Stage B SRS Traceability Rules -> Stage C Markdown Harness (`AGENTS.md`, `.harness/**/*.md`) -> Stage D Excel Extension (`N..AC` + backup) -> Stage M Safe Cleanup Proposal -> Stage O Self-Verification.
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed)**.
- **Pending Human Decision**: Superseded into `SESSION-2026-003` (`STAGE-M-CLEANUP`).

### Block `WH-2026-003` — Stage M Python Harness Runtime Cleanup & Post-Cleanup Verification (`SESSION-2026-003`)
- **Agent / Tool**: Antigravity
- **Scope**: Audited `55` runtime + `17` transitional/policy/config + `11` DB/log files, created 1:1 capability map ([`LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md`](../reports/LEGACY_PYTHON_TO_MARKDOWN_MAPPING.md)), verified SQLite + JSON + log SHA-256 backups, removed all Python Harness runtime artifacts under `.harness/` cleanly while keeping `ai-service/` & `validate_contracts.py` intact.
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed)**.
- **Pending Human Decision**: Formally **ACCEPTED** via `APR-2026-003` (`2026-12-11T10:27:09+07:00`).

### Block `WH-2026-004` — Stage M Acceptance Recording & Excel Column `R` Dependency Review (`SESSION-2026-004`)
- **Agent / Tool**: Antigravity
- **Scope**: Recorded Stage M `ACCEPT` (`DEC-008`, `DEC-009`, `APR-2026-003`), locked official Markdown Unified AI Harness mode, kept all backups/manifests/logs untouched, performed read-only audit of all `T01`–`T66` Column `R` dependencies against SRS v2.2 & actual codebase structure (`DEPENDENCY_REVIEW_REPORT.md`), verified zero product/DB/infra modifications.
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed)**.
- **Pending Human Decision**: Round 1 rulings issued (`APR-2026-004` at `2026-12-11T10:44:01+07:00`).

### Block `WH-2026-005` — Dependency Review Round 1 Application & Validation (`SESSION-2026-005`)
- **Agent / Tool**: Antigravity
- **Scope**: Verified SRS Appendix G (`API-INT-001/003/009`), `frontend/package.json` independence (`T05`), `T59` 9-service MVP inventory; applied Sec A (`T36, T56, T57, T58`) & Sec B (`#1..10`); backed up & updated Excel Col `R` (`55 VERIFIED`, `11 NEEDS_CONFIRMATION`); validated DAG integrity (`0` cycles, `0` self-refs, `165` formulas preserved).
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed)**.
- **Pending Human Decision**: Round 2 rulings issued (`APR-2026-005` at `2026-12-11T10:51:25+07:00`).

### Block `WH-2026-006` — Dependency Review Round 2 Verification & Matrix Reports (`SESSION-2026-006`)
- **Agent / Tool**: Antigravity
- **Scope**: Verified SRS `ENT-036/037`, `ENT-089/090`, `API-PLAN-001..003`, `API-NOTI-001..004`, `BR-032`, `SEC-006/007/021`, and `backend/services/*`; created `MOD08_PURCHASE_PLANNING_COVERAGE.md`, `SEC_T59_APPLICABILITY_MATRIX.md`, `DEPENDENCY_BEFORE_AFTER_ROUND2.md`; fixed approved `T38` Col `F` DoD & updated `11` Col `R` entries (`60 VERIFIED`, `6 NEEDS_CONFIRMATION`, `0` cycles, `165` formulas preserved).
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed; `T67` NOT created)**.
- **Pending Human Decision**: Final rulings on the `6` unresolved tasks + `MOD-08` option (`APR-2026-006`); **`T01` remains locked**.

### Block `WH-2026-007` — Final Dependency Ownership & Architecture Review Package (`SESSION-2026-007`)
- **Agent / Tool**: Antigravity
- **Scope**: Read-only audit producing `FINAL_DEPENDENCY_DECISION_MATRIX.md` (`FD-01..09`), `FINAL_TASK_OWNERSHIP_EVIDENCE.md` (`INSUF-01..10`), & `FINAL_CR_PROPOSALS.md` (`CR-PROP-001..006`); halted unclarified `ACCEPT APR-2026-008` safely without guessing.
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed; `T67` NOT created)**.
- **Pending Human Decision**: Superseded into `APR-2026-008`.

### Block `WH-2026-008` — Controlled Application of Final Dependency Decisions (`SESSION-2026-008`)
- **Agent / Tool**: Antigravity
- **Scope**: Applied approved `APR-2026-008` directives: backed up Excel to `Procurement_Hub_Project_Plan.pre-apr-008-backup.xlsx`, updated `24` cells (`MOD-08 -> F10` on `'Tính năng'!B11:L11`, `T18/T19 VERIFIED`, `T35 purchase_plan_id` nullable no FK, `T08/09/11/07` auth ownership, `API-INT-001@T09` + `T14` dropped `T11`, `ENT-089@T08`), kept `9` sheets / `165` formulas / `140h` (`70h+70h`, `0` overload) / `0` cycles / `0 T67` / `0/66 NOT_STARTED`. Preserved `T28` & `T53` untouched; documented proposed **`API-INT-014`** (`verify-webhook-hmac` 6-point spec) and **`CR-PROP-006`** (`BR-032` `SVC-07` Audit producer) cleanly as pending CRs in `DEPENDENCY_BEFORE_AFTER_FINAL.md` & `FINAL_DECISION_APPLICATION_REPORT.md`.
- **Business Tasks Modified**: **None (`0/66` `T01`–`T66` executed; `0` product/MinIO code changed)**.
- **Pending Human Decision**: Open tech specs (`INSUF-01..03`), `CR-PROP-003` MinIO tasks, `CR-PROP-005` `API-INT-014`/`API-AUD-003`, `CR-PROP-006` `BR-032` Audit CR, & `T01` unlock (`APR-2026-009`).
