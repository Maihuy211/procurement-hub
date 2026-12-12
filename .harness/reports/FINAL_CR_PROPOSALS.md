# FINAL_CR_PROPOSALS.md — Post-`APR-2026-008` CR Status & Remaining Proposed CRs

> **POST-`APR-2026-008` STATUS**: Controlled ownership & `MOD-08 -> F10` directives from `APR-2026-008` have been applied cleanly to Excel & docs (`62 VERIFIED`, `4 NEEDS_CONFIRMATION`). **Unresolved technical specs, new-task/effort CRs, `API-INT-014`, MinIO code/task hours, and `BR-032` `SVC-07` Audit producers remain `PROPOSED / PENDING HUMAN APPROVAL` — ZERO unapproved scope, hours, `T67`, or product code changes have been applied.**

- **Updated Timestamp**: `2026-12-12T02:50:33+07:00` (`Asia/Ho_Chi_Minh`)
- **Governance Process**: [`../change-management/CHANGE_REQUEST_RULES.md`](../change-management/CHANGE_REQUEST_RULES.md)

---

## Summary Status of CRs (`CR-PROP-001`..`CR-PROP-006`) After `APR-2026-008`

| CR ID | Review Topic | `APR-2026-008` Outcome | Remaining Pending Scope (`NEEDS_CONFIRMATION` / CR) | Current Status |
|---|---|---|---|---|
| **`CR-PROP-001`** | Auth Contracts (`T07`/`T08`/`T09`/`T11`) | **Ownership Applied w/ Conditions**: `T08` (`ENT-001 mfa_enabled`), `T09` (`Redis auth_version`, `API-INT-003`, `API-AUTH-003`), `T11` (`API-AUTH-009/014` + role-change `auth_version`; removed `API-INT-003`), `T07` (`fail-closed + mfa_verified`). | Freeze Redis `user:auth_ver:{userId}` encoding/numeric TTL/`allkeys-lru`/`SET-vs-DEL` timing, `ENT-001` TOTP/revocation schema, & `API-INT-003` Gateway Service Token + JSON contract (`T07`, `T09` remain `[NEEDS_CONFIRMATION]`). | **`PARTIAL_APPLIED / TECHNICAL_DECISION_PENDING`** |
| **`CR-PROP-002`** | `API-INT-001` -> `T09` (`T14`) | **APPLIED**: Assigned `API-INT-001` contract & impl to `T09`; removed unsupported `T11` from `T14` (`T09, T13`). | Confirm `/api/v1/auth/register` (`API-AUTH-001`) vs `/suppliers/register` controller wiring; resolve `CR-PROP-003` so `T14` can exit `[NEEDS_CONFIRMATION]`. | **`APPLIED`** *(Dependency gate awaits `CR-PROP-003`)* |
| **`CR-PROP-003`** | MinIO `DEC-002` Helper (`shared-kernel`) | **Placement & 8-Point Scope Approved** (`0` code written). | Authorize exact impl task (`T04 +1h` vs `CR-MINIO-01`) and upload integration tasks (`T14/T15 API-SUP-004`, optional `T19/T51/T55`) + `T14 -> T04` edge if placed in `T04`. | **`PLACEMENT_APPROVED / TASK_CR_PENDING`** |
| **`CR-PROP-004`** | `MOD-08` Option 3 (`F10` Deferral) | **FULLY APPLIED**: `MOD-08` deferred to `F10`; `'Tính năng'!B11:L11` updated (`C11 = MOD-08,14,18,20,21,22`); `T18 -> T02 [VERIFIED]`, `T19 -> T11, T18 [VERIFIED]`; `T35 purchase_plan_id` nullable (no FK); `140h` intact (`0` `T67`). | None for Option 3 (`MOD-08` SRS artifacts preserved 100%). | **`APPLIED_CLOSED`** |
| **`CR-PROP-005`** | `ENT-089`/`ENT-090` & `API-INT-014` (`T52`) | **Separation + `T08` DDL Applied**: `ENT-089` DDL assigned to `T08` (`db_identity_org`); `ENT-090` on `T50/52` (`db_finance`); Cross-DB SQL prohibited. | **`API-INT-014`** & **`API-AUD-003`** remain **PROPOSED CR ONLY**: assign `SVC-01` owner task (`T53` vs `CR-INT-01`), approve 6-point `API-INT-014` contract, and add dependency to `T52`. | **`SEPARATION_APPLIED / API-INT-014_CR_PENDING`** |
| **`CR-PROP-006`** | `BR-032` Budget Audit (`SVC-07`) | **Untouched `T28` & `T53` Preserved**: Isolated into separate pending CR proposal. | Choose **Option A (`T17 + T51 + T52` producers)** vs **Option B (`CR-AUD-W2` task)** and authorize effort (`+0.5–1.5h`). | **`PENDING_HUMAN_APPROVAL`** |

---

## Detailed Pending Technical Decisions & Proposed CR Specifications

### 1. Pending Technical Sub-Spec Under `CR-PROP-001` — Pre-Auth Gateway Service Token (`API-INT-003`) & Redis Spec
- **Why Gateway Service Token Is Required**: `backend/shared-kernel/.../SignedInternalContext.java:25-30` rejects null `userId`, `actorType`, `portalScope`. When `GW-01` (`T07`) hits a Redis cache miss for `user:auth_ver:{userId}`, it has NOT yet authenticated the caller's session against Redis, so `GW-01` must authenticate directly to `SVC-01` (`T09` `GET /internal/v1/auth/state/{userId}` per SRS `12-api-and-messaging.md:2823` `"Gateway Service Token"`).
- **Proposed Service-Token Spec (`PENDING CONFIRMATION`)**:
  - Dedicated internal service assertion header (e.g., `X-Gateway-Service-Token`, signed HMAC-SHA256 / dedicated Gateway keypair or short-lived service JWT scoped strictly `SCOPE: GW_AUTH_STATE_READ`, `iss = GW-01`, `aud = SVC-01`, `ttl <= 60s`, validated BEFORE `SignedInternalContextFilter` on `/internal/v1/auth/state/**` ONLY, enforcing Fail-Closed HTTP `503`/`401` on failure or upstream outage).
- **Remaining Pending Sub-Decisions (`NO INVENTED DEFAULTS`)**:
  1. Redis `user:auth_ver:{userId}` encoding (`plain integer string` vs JSON `{authVersion, userStatus, tenantId, tenantStatus}` alongside `tenant:status:{tenantId}`), numeric TTL under `redis.conf` `allkeys-lru`, and post-commit `SET` vs `DEL` timing rule.
  2. `ENT-001 platform_users` TOTP secret + single-use backup recovery code storage table/columns and whether `platform_users` gains `auth_version`.

### 2. Pending Task Assignment CR Under `CR-PROP-003` — MinIO `DEC-002` Tasks (`0` Code Written Now)
- **Approved Placement & Scope**: Pure stateless helper in `backend/shared-kernel` (`com.procurementhub.shared.storage`), including ONLY: (1) Stateless MinIO client wrapper, (2) Magic-byte allowlist validation (`PDF, DOCX, XLSX, PNG, JPG, XML`, `HTTP 415 ERR-DOC-001`), (3) Filename sanitization (strip path traversal `../`), (4) Tenant/Supplier-scoped object key prefixes (`tenants/{tenantId}/...`, `suppliers/{supplierId}/kyb/...`), (5) Pre-signed GET URL (`TTL <= 300s`), (6) Zero JPA entities, (7) Zero domain logic (`DEC-003`), (8) Opt-in Spring Boot configuration so `GW-01` does not activate S3 runtime.
- **Exact Identified Tasks Requiring Separate CR Authorization (`+1–2h`)**:
  - **Helper Implementation Task**: Recommend **`T04 +1h`** (`CR-TASK-EDIT`: already owns `:shared-kernel` infra after `T01` starts MinIO) **OR** new foundation CR **`CR-MINIO-01`** (`deps: T01, T03`, `+1.5h`).
  - **Upload Integration Tasks**: Primary MVP upload consumer = **`T14` + `T15`** (`SVC-02` `API-SUP-004` Supplier KYB documents — adds `T04` dep to `T14` if helper sits in `T04`); secondary optional attachment wiring = **`T19`/`T24`** (PR) and **`T51`/`T55`** (Invoice PDF, all already downstream of `T04`).

### 3. Proposed CR Spec Under `CR-PROP-005` — Proposed **`API-INT-014`** (`POST /internal/v1/integrations/verify-webhook-hmac`) & `API-AUD-003`
> **DOCUMENTED STRICTLY AS PROPOSED CR — NOT APPROVED IMPLEMENTATION**

- **Current state**: `ENT-089 integrations` (`db_identity_org`, DDL assigned to `T08`) and `ENT-090 webhook_events` (`db_finance`, `T50`/`T52`) are separated; Cross-DB SQL from `SVC-07` to `db_identity_org` is **strictly forbidden** (`SEC-019`). Zero task owns `API-AUD-003`, and SRS Appendix G.1 lacks any `API-INT-*` to verify webhook HMAC signatures.
- **Proposed `API-INT-014` (`POST /internal/v1/integrations/verify-webhook-hmac` — `Provider: SVC-01`, `Consumer: SVC-07 T52`)**:
  1. **Authentication of internal callers**: Require valid internal service signature / `Signed Internal Service Token` (`SCOPE: INT_WEBHOOK_VERIFY`, caller identity strictly restricted to `SVC-07`; missing/invalid caller rejected HTTP `401`/`403` `ERR-AUTH-003`).
  2. **Tenant and integration identity validation**: Resolve active `ENT-089 integrations` (`deleted_at IS NULL AND is_active = TRUE`) matching `{providerCode, tenantId/integrationId}` (where `SVC-07` resolves `tenantId` locally from `paymentReference` / webhook route binding) and verify parent `Tenant` status is `ACTIVE`.
  3. **Replay protection**: Validate webhook `X-Timestamp` header inside verification call against `<= 5 minutes` (`300s`) anti-replay window (`UC-35`, `SEC-015`) before signature pass; reject stale/future timestamps HTTP `401`.
  4. **Secret isolation**: `SVC-01` fetches `integrations.encrypted_secret` from `db_identity_org`, decrypts `AES-256-GCM` solely inside `SVC-01` memory, **NEVER returns `encrypted_secret` or plaintext HMAC key to `SVC-07`**, logs, or error payloads, and returns only `{verified: true, tenantId, integrationId}`.
  5. **Request signature verification**: Compute `HMAC-SHA256` over canonical request payload (`X-Timestamp` + raw payload bytes) inside `SVC-01` and compare via constant-time equality (`MessageDigest.isEqual`) against `X-Signature-HMAC`.
  6. **Error and audit behavior**: Return minimal generic `HTTP 401 ERR-AUTH-001` on invalid signature/timestamp/inactive integration (zero cryptographic detail leakage); emit `WEBHOOK_REJECTED_BAD_SIG` (`SVC-07`) / security audit event (`ph.audit.events`) cleanly.
- **Required Task Ownership CR (Pending Human Choice)**: Assign `API-AUD-003` (`POST /api/v1/admin/integrations` + `SEC-014` SSRF validation + `AES-256-GCM`) & proposed `API-INT-014` either to **`T53` (`+1.5–2h`)** or new task **`CR-INT-01`**, then add that `SVC-01` dependency to **`T52`**.

### 4. Proposed Separate CR `CR-PROP-006` — `SVC-07` `BR-032` Budget Audit Emission
> **PENDING HUMAN APPROVAL — `T28` & `T53` REMAIN UNTOUCHED**

- **Current state**: `T28` covers W1 `Auth/Role/BuyerSupplier/PR/Approval` only; `T53` is strictly `SVC-01` centralized Kafka consumer (`cg-central-audit`) + query API; `T16` already creates `db_finance.outbox_events`, but `T17`, `T51`, `T52` lack `ph.audit.events` emission.
- **Technical Contract Specification**:
  - **Producer**: **`SVC-07` (`finance-service`)** emitting `BUDGET_ALLOCATED` (`API-BUD-001/002`), `BUDGET_ADJUSTED` (`API-BUD-004`), `BudgetTransaction(RESERVE/COMMIT/RELEASE/CONSUME)` (`API-INT-010`), plus Finance W2 events (`INVOICE_SUBMITTED`, `INVOICE_3WAY_MATCHED`, `INVOICE_DISCREPANCY_FLAGGED`, `INVOICE_APPROVED`, `PAYMENT_CREATED/APPROVED/SUCCEEDED`, `WEBHOOK_PROCESSED/REJECTED_BAD_SIG`).
  - **Transactional Outbox**: Atomic insert into **`db_finance.outbox_events`** (created by `T16`) within the same ACID DB transaction as `budgets`/`budget_transactions` mutations, relayed via `:shared-kernel` `SKIP LOCKED` relay (`T04`).
  - **Event Envelope (`SRS 12.12` / `contracts/schemas/event-envelope.v1.json`)**: `schemaVersion: "1.0"`, `eventType: "AuditEventRecorded"`, `producerService: "SVC-07"`, `aggregateType: "Budget" | "BudgetTransaction" | "SupplierInvoice" | "Payment"`, `tenantId`, `correlationId`, `payload` matching `AuditEventPayload.java` (`zero plaintext secrets`).
  - **Consumer**: **`SVC-01` (`T53` `cg-central-audit`)** consuming `ph.audit.events` with idempotent `db_identity_org.processed_events` dedup and append-only `INSERT` into `audit_logs` (`REVOKE UPDATE/DELETE/TRUNCATE`).
  - **Ordering Requirements**: Partition key = `tenantId` guarantees per-tenant FIFO delivery across `RESERVE -> COMMIT -> CONSUME` / `RELEASE` lifecycle; ledger `occurredAt` + transaction sequence preserve deterministic audit trail order; `SVC-07` producer task(s) must complete ahead of E2E verification **`T65`** (`"Audit Log chính xác 100%"`), while **`T53`** itself stays decoupled on Kafka (`no cyclic dependency`).
- **Pending Human Selection**: Authorize **Option A** (add `T04` dep + Budget/Finance audit emission into `T17`, `T51`, `T52`) **OR Option B** (new Week-2 task `CR-AUD-W2` covering `SVC-07/05/06/03` remaining audit producers, `+1.5h`) before unlocking affected tasks.
