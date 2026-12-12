# PROJECT_STATE.md — Single Live Project State Overview

- **Last Updated**: `2026-12-12T09:24:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Official Orchestration Mode**: **Markdown-Based Unified AI Development Harness (`ACCEPTED`)** *(Python Harness runtime permanently retired; backups preserved)*
- **Current Project Phase**: **`T01_APPROVED_AWAITING_NEXT_START`** (`APR-2026-012` **ACCEPTED** — `T01`: **`APPROVED`** | `T02`–`T05` `Col AD`: **`UNLOCKED`** / `Col T`: **`NOT_STARTED`** | `T06`–`T66`: **`LOCKED`**)
- **Current Authorized Task**: `None` *(`T01` `APPROVED`; awaiting separate human `START T02` / `T03` / `T04` / `T05`; GitHub Publication authorized)*
- **Git Branch / Anchor Commit**: `main` at `5c0ed9b` (`baseline/pre-repair` tag; `0` remotes configured)

---

## 1. Baseline & Verification Summary

| Component | Verified Status | Evidence Summary |
|---|---|---|
| **SRS v2.2 Baseline (`docs/srs/`)** | **VERIFIED_COMPLETE** | `15/15` chapters, `14/14` appendices, `687/687` PDF pages, `712` indexed requirements ([requirement-index.json](../docs/srs/requirement-index.json)). `MOD-08` SRS artifacts & traceability preserved 100%. |
| **Markdown Unified AI Harness & Stage M Cleanup** | **ACCEPTED** (`2026-12-11T10:27:09+07:00`) | Zero Python Harness runtime files remain inside `.harness/` outside `.harness/backups/`. |
| **`APR-2026-008` Excel & Dependency State** | **APPLIED (`62 VERIFIED / 4 NEEDS_CONFIRMATION`)** | Applied `MOD-08 -> F10` (`'Tính năng'!C11 = MOD-08,14,18,20,21,22`, `T18/T19 VERIFIED`, `T35` nullable `purchase_plan_id` no FK), auth ownership (`T08/T09/T11/T07`), `API-INT-001@T09` (`T14` dropped `T11`), `ENT-089@T08`; preserved `9` sheets, `165` formulas, `140h` (`70h+70h`, `0` overload), `0` cycles ([FINAL_DECISION_APPLICATION_REPORT.md](./reports/FINAL_DECISION_APPLICATION_REPORT.md)). |
| **Product Code, DB & Docker Infrastructure** | **UNTOUCHED / `NOT_EXECUTED`** | Zero product/DB/infra/MinIO code modified; Docker containers intentionally not started. |
| **Business MVP Backlog (`T01`–`T66`)** | **`1 / 66` Approved (`T01`)** | `Total=66`, `Approved=1 (T01)`, `Not Started=65 (T02–T66)`, `Unlocked=4 (T02–T05)`, `Locked=61 (T06–T66)`, `In Progress=0`, `Awaiting Review=0`, `Blocked=0`; `T67` absent. See [PROJECT_PROGRESS_REPORT.md](./reports/PROJECT_PROGRESS_REPORT.md). |

---

## 2. Active Gate & Downstream Pending Items (`APR-2026-009` / `PENDING_APPROVAL.md`)

1. **`T07` & `T09` (`[NEEDS_CONFIRMATION]`)**: Finalize Redis `user:auth_ver:{userId}` schema/TTL/eviction/`SET-vs-DEL` timing, `ENT-001 platform_users` TOTP secret & revocation counter schema, and `API-INT-003` Gateway Service Token / JSON payload contract (`INSUF-01..03`).
2. **`T14` (`[NEEDS_CONFIRMATION]`)**: Approve separate CR (`CR-PROP-003`) assigning `DEC-002` MinIO helper implementation (`T04` vs `CR-MINIO-01`) and upload integration (`T14/T15` `API-SUP-004` + `/auth/register` route parity).
3. **`T52` (`[NEEDS_CONFIRMATION]`)**: Approve separate CR (`CR-PROP-005`) assigning `API-AUD-003` owner in `SVC-01` and proposed **`API-INT-014`** (`verify-webhook-hmac`, zero secret exposure) + dependency onto `T52`.
4. **`SVC-07 BR-032` Budget Audit (`CR-PROP-006`)**: Authorize scope & effort for `SVC-07` (`db_finance.outbox_events` -> `ph.audit.events`) producer CR without touching `T28` or `T53`.
5. **`T02`–`T05` Execution Gates (`UNLOCKED — NOT_STARTED`)**: **`T01`** is **`APPROVED`** (`APR-2026-012`). **`T02`, `T03`, `T04`, `T05`** are **`UNLOCKED`** (`Col AD = UNLOCKED`, `Col T = NOT_STARTED`). **DO NOT start any task** until the user issues a separate explicit `START Txx` command. **`T06`–`T66` remain `LOCKED`**.
