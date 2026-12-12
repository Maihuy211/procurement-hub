# FINAL_DECISION_APPLICATION_REPORT.md — `APR-2026-008` Controlled Application Audit Report

- **Decision ID**: **`APR-2026-008`** (`DEC-013..DEC-018`)
- **Execution Timestamp**: `2026-12-12T02:50:33+07:00` – `2026-12-12T03:00:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Strict Non-Execution Gate**: **`T01` LOCKED | `T01`–`T66` ALL `0 / 66` `NOT_STARTED` | `0` `T67` | `0` Product/MinIO Code Edits | `0` Docker/DB/Git Push/Merge/Commit Actions**

---

## 1. Before / After Workbook & Dependency Summary

| Metric | Pre-`APR-2026-008` (`Round 2`) | Post-`APR-2026-008` (`Current`) | Verification Method |
|---|---|---|---|
| **Backup File Created** | `pre-round2-dep-backup.xlsx` preserved | **`pre-apr-008-backup.xlsx`** (`SHA-256: d828196e...0db5`) | Verified SHA-256 pre/post match |
| **Excel Worksheets** | `9` sheets | **`9` sheets** | Checked via `openpyxl` |
| **Formulas Preserved** | `165` formulas | **`165` formulas (100% byte-identical)** | `formulas_before == formulas_after` |
| **Official Tasks** | `66` (`T01`–`T66`) | **`66` (`T01`–`T66`, NO `T67`)** | Exact row scan `2..67` |
| **Execution Status** | `66/66 NOT_STARTED` (`Chưa bắt đầu`) | **`66/66 NOT_STARTED` (`Chưa bắt đầu`, `PENDING`)** | Excel Col `H`, `T`, `AA` checked |
| **Weekly Workload (`K`)** | `W1 = 70h`, `W2 = 70h`, `Total = 140h` | **`W1 = 70h`, `W2 = 70h`, `Total = 140h` (`0` overload)** | Summed `Col K` + formula parity (`'Kế hoạch tuần'!K2:K3`) |
| **`F10` Phase 2 Scope (`'Tính năng'!C11`)** | `MOD-14,18,20,21,22` | **`MOD-08,14,18,20,21,22`** | `'Tính năng'!B11,C11,K11,L11` verified |
| **Dependency Verdict (`Col R`)** | `60 VERIFIED` / `6 NEEDS_CONFIRMATION` | **`62 VERIFIED` / `4 NEEDS_CONFIRMATION`** (`T07, T09, T14, T52`) | DAG + status scan (`T18`, `T19` newly `VERIFIED`) |
| **DAG Cycles / Self-Refs / Missing IDs** | `0` / `0` / `0` | **`0` / `0` / `0`** | Full DFS cycle detector |

Exact cell-by-cell (`24` modified cells) table: [`./DEPENDENCY_BEFORE_AFTER_FINAL.md`](./DEPENDENCY_BEFORE_AFTER_FINAL.md).

---

## 2. Application Results per `APR-2026-008` Section (`1`–`6`)

### Section 1 — Authentication Contracts (`T08`, `T09`, `T11`, `T07`)
- **Applied Ownership**:
  - **`T08`**: Added explicit `ENT-001 platform_users` (`mfa_enabled = TRUE` CHECK per `DEC-005`) into `Col F` DoD.
  - **`T09`**: Assigned Redis `auth_version` update, **`API-AUTH-003`** (`mfa_verified = true` per `DEC-005`), and **`API-INT-003`** (`GET /internal/v1/auth/state/{userId}`) backend implementation into `Col F` DoD.
  - **`T11`**: Assigned **`API-AUTH-009/014`** & role-change `users.auth_version` update + cache invalidation (`CONC-017`) into `Col F` DoD, and **removed `API-INT-003` from `T11` DoD & SRS ref** (preserving `Col E` original title per Master Prompt Sec 1.2 while clarifying move in `Col F/P`).
  - **`T07`**: Added fail-closed `API-INT-003` cache-miss consumer & `/api/v1/platform/*` `mfa_verified = true` enforcement into `Col F` DoD.
- **Pre-Auth Gateway Service Token Architecture (`API-INT-003`)**: Documented in [`FINAL_CR_PROPOSALS.md`](./FINAL_CR_PROPOSALS.md) Sec. 1 — explains why `GW-01` cannot pass a user `SignedInternalContext` (whose constructor in `SignedInternalContext.java:25-30` requires non-null `userId`, `actorType`, `portalScope`) and therefore requires a dedicated `Gateway Service Token` (`SCOPE: GW_AUTH_STATE_READ`, verified before `SignedInternalContextFilter`, fail-closed HTTP `503`/`401`).
- **Strictly Avoided Guesses (`NEEDS_CONFIRMATION` Retained on `T07` & `T09`)**:
  - **DID NOT invent** Redis `user:auth_ver:{userId}` numeric TTL, serialization format (plain int vs JSON), `allkeys-lru` eviction timing vs `SET`/`DEL` order, `Gateway Service Token` wire header format, or `ENT-001` TOTP secret/revocation column schema (`INSUF-01..03`).

### Section 2 — `API-INT-001` (`T09`, `T14`)
- Assigned **`API-INT-001`** (`POST /internal/v1/identities/supplier-users`) contract & implementation responsibility directly to **`T09`**.
- **Verified Removal of `T11` from `T14`**: Confirmed `12-api-and-messaging.md:2822` lists `API-INT-002` consumers as `SVC-03, SVC-04, SVC-07, SVC-08` only (**not `SVC-02`**), and with `API-INT-001` owned by **`T09`**, **`T11`** has zero producer–consumer link to `T14`. Updated `T14 Col R` to **`T09, T13`** *(retaining `[NEEDS_CONFIRMATION]` for MinIO CR & `/auth/register` parity)*.

### Section 3 — MinIO `DEC-002` in `backend/shared-kernel`
- **Approved Placement & Scope Logged (`DEC-015`, `0` MinIO Code Implemented Now)**: Stateless MinIO client, magic-byte allowlist validation (`PDF, DOCX, XLSX, PNG, JPG, XML`, `HTTP 415 ERR-DOC-001`), filename path-traversal sanitization, tenant/supplier object key prefixes (`tenants/{tid}/...`, `suppliers/{sid}/kyb/...`), pre-signed GET URL `TTL <= 300s`, **no JPA entities**, **no domain logic**, **opt-in configuration**.
- **Exact Task Identification (Pending Separate CR `CR-PROP-003`)**:
  - **Helper Implementation Task**: **`T04 +1h`** (`CR-TASK-EDIT` on existing `:shared-kernel` infrastructure after `T01` starts MinIO) **or** new dedicated task **`CR-MINIO-01`** (`deps: T01, T03`).
  - **Upload Integration Tasks**: **`T14` + `T15`** (`SVC-02 API-SUP-004` Supplier KYB legal docs — adds `T04` dep to `T14` if helper sits in `T04`), plus optional PR (`T19/T24`) & Invoice PDF (`T51/T55`) upload wiring. Because adding hours/scope requires explicit CR approval, **`T14` remains `[NEEDS_CONFIRMATION]`** and `T04`/`T14` DoDs/hours were NOT silently expanded.

### Section 4 — `MOD-08` Purchase Planning Option 3 (`F10` Deferral)
- Formally deferred `MOD-08` (`ENT-036/037`, `API-PLAN-001..003`, `FR-PLAN-001/002`, `UC-18`, `TC-PLAN-001/002`) to **`F10`**.
- Updated Excel **`'Tính năng'!B11, C11, K11, L11`** (`C11 = MOD-08,14,18,20,21,22`), preserved all SRS `MOD-08` files & index mappings 100%, updated **`T18 -> T02 [VERIFIED]`** and **`T19 -> T11, T18 [VERIFIED]`**, explicitly guarded **`T35` (`ENT-048 rfqs.purchase_plan_id` NULLABLE, ZERO FK to unimplemented `purchase_plans` in MVP)**, created **NO `T67`**, and verified `140h` (`70h + 70h`, `0` `"Quá tải"` warnings).

### Section 5 — `ENT-089` / `ENT-090` & Proposed `API-INT-014` (`T08`, `T50`, `T52`)
- Separated ownership strictly: **`ENT-089 integrations` (`SVC-01 / db_identity_org` — verified into `T08` DoD)** vs **`ENT-090 webhook_events` (`SVC-07 / db_finance` — `T50/T52`)**. Explicitly prohibited Cross-DB SQL access (`SEC-019`).
- Documented **`API-INT-014` (`POST /internal/v1/integrations/verify-webhook-hmac`)** strictly as a **PROPOSED CR (`CR-PROP-005`)** in [`FINAL_CR_PROPOSALS.md`](./FINAL_CR_PROPOSALS.md) covering all 6 mandatory specs (internal caller auth, tenant/integration identity validation, `<=5m` replay protection, strict AES-256-GCM secret isolation inside `SVC-01`, constant-time `HMAC-SHA256` check, and safe error/audit behavior — zero `encrypted_secret` or plaintext exposure). **`T52` retains `[NEEDS_CONFIRMATION]`** pending approval of `API-AUD-003` & `API-INT-014` owner CR.

### Section 6 — `BR-032` Budget Audit (`CR-PROP-006`)
- Left **`T28`** (`W1` Auth/Role/Supplier/PR/Approval emitter) and **`T53`** (`SVC-01` central Kafka consumer & query API) completely untouched.
- Maintained separate **PENDING CR (`CR-PROP-006`)** specifying **`SVC-07` (`finance-service`) producer**, **`db_finance.outbox_events` transactional outbox** (`T16`), **`EventEnvelope schemaVersion "1.0"`** (`ph.audit.events`), **`SVC-01 T53` idempotent consumer**, and **per-tenant Kafka partitioning ordering**, pending Human approval on **Option A (`T17 + T51 + T52`) vs Option B (`CR-AUD-W2`)** & hours.

---

## 3. Unresolved Items Retained Honestly (`NEEDS_CONFIRMATION` / `INSUFFICIENT_EVIDENCE` / Pending CRs)

1. **`T07` & `T09` (`[NEEDS_CONFIRMATION]`, `INSUF-01..03`)**: Redis `user:auth_ver:{userId}` encoding, numeric TTL, `allkeys-lru` vs eviction handling, `SET` vs `DEL` timing; `API-INT-003` Gateway Service Token & JSON schema; `ENT-001` TOTP storage & Platform Admin revocation counter.
2. **`T14` (`[NEEDS_CONFIRMATION]`, `CR-PROP-003`, `INSUF-05/06`)**: Separate CR for `DEC-002` MinIO helper impl task (`T04` vs `CR-MINIO-01`), upload integration (`T14/T15` `API-SUP-004` + optional PR/Invoice), & `API-AUTH-001` (`/api/v1/auth/register`) vs `/suppliers/register` routing.
3. **`T52` (`[NEEDS_CONFIRMATION]`, `CR-PROP-005`, `INSUF-08/09`)**: Approval of separate CR assigning `API-AUD-003` + proposed **`API-INT-014`** (`verify-webhook-hmac`) to `SVC-01` (`T53` vs `CR-INT-01`) and adding its dependency to `T52`.
4. **`SVC-07 BR-032` (`CR-PROP-006` Pending, `INSUF-10`)**: Approval of Option A (`T17 + T51 + T52`) vs Option B (`CR-AUD-W2`) and effort delta.
5. **`T01` Gate**: Locked (`0 / 66` `NOT_STARTED`).

---

## 4. Verification Summary (Populated Strictly from Final Suite Execution)

*(To be confirmed verbatim in the execution turn immediately following report completion — see Section 8 validation results reported in chat.)*
