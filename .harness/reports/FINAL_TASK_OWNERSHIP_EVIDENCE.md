# FINAL_TASK_OWNERSHIP_EVIDENCE.md — Grounded SRS, Excel DoD & Codebase Evidence Ledger

- **Review ID**: `APR-2026-007 / FINAL-REVIEW`
- **Audit Timestamp**: `2026-12-11T11:05:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Authoritative Sources Verified Directly**:
  1. `Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần` rows `2..67` [`T01..T66`], `'Tính năng'`, `'Kế hoạch tuần'`, `'Tổng quan'`)
  2. `docs/srs/` Markdown baseline (`PH-SRS-2026-004` v2.2 — Ch.4, 6, 7, 8, 10, 11, 12, 13, 15, Appendices C, D, F, G, H, K, L, M)
  3. Live repository source (`backend/shared-kernel/`, `backend/api-gateway/`, `backend/services/*/`, `backend/gradle/libs.versions.toml`, `docker-compose.yml`, `infrastructure/redis/redis.conf`, `contracts/`)
- **Integrity Constraint**: Every `INSUFFICIENT_EVIDENCE` finding reflects an observed omission in SRS v2.2, Excel DoDs, or repository contracts — zero guessed assignments.

---

## 1. Evidence for Section 1 (`T07` / `T09` / `T08` / `T11` / `T12` — Auth Contracts)

### 1.1 Verbatim Excel DoD Comparison (`T07`, `T08`, `T09`, `T11`, `T12`)

| Task | W / Hrs | Col `E` Task Name & Col `F` Exact DoD Text | Observed Coverage vs Missing Ownership |
|---|---|---|---|
| **`T07`** | `W1` / `2h` | **GW-01 Security Filter: Strip X-Tenant-Id giả từ client, kiểm tra Redis auth_version & ký Context Token**<br>`DoD`: *"Xóa sạch header X-Tenant-Id/X-Internal-* giả từ client; kiểm tra claim auth_version trên Redis; ký Signed Internal Context xuống service (đáp ứng SEC-021)."* (`Col P`: `SEC-021`) | Covers header strip (`CorrelationAndTenantHeaderSanitizerFilter.java` already exists for stripping!), Redis `auth_version` verification, and signing `X-Internal-Context`. **Omits**: `API-INT-003` cache-miss fallback HTTP client, fail-closed rule, `tenant:status:{tenantId}`, and `/api/v1/platform/*` `mfa_verified == true` guard (`12-api-and-messaging.md:56`). |
| **`T08`** | `W1` / `2h` | **Flyway DDL db_identity_org: tenants, companies, branches, departments, employees, users, refresh_tokens, RBAC & audit_logs**<br>`DoD`: *"Tạo đủ bảng MOD-01/02/03/23 + index email, phone, tenant_id; Partial Unique (email WHERE deleted_at IS NULL); giữ audit_logs append-only."* (`Col P`: `CONF-011 DEC-005`) | Covers `MOD-01/02/03/23` phrase broadly (`ENT-001..015, 088, 089`), Partial Unique index, append-only `audit_logs`. **Ambiguities**: Title omits `platform_users`, `oauth/mfa_secret/recovery_codes`, `integrations` (`ENT-089`), `outbox_events`, `processed_events`; DoD omits explicit `ENT-001 mfa_enabled = TRUE CHECK` required by `DEC-005`. |
| **`T09`** | `W1` / `2h` | **SVC-01 Auth BE: Đăng nhập JWT + Argon2id, Refresh Rotation, Logout/Revoke & Khóa User tức thì**<br>`DoD`: *"POST /api/v1/auth/login, /refresh (token family chống replay), /logout, /sessions/{id}/revoke, GET /auth/me; tăng Redis auth_version để vô hiệu JWT ngay khi khóa."* (`Col P`: `CONF-004/011`) | Owns login, Argon2id, refresh family, revoke, Redis `auth_version` bump on lock/revoke. **Omits**: `API-INT-003` (`GET /internal/v1/auth/state/{userId}` currently placed on `T11`!), `API-INT-001` (`SUPPLIER_USER` provisioning), TOTP enrollment/backup codes + `mfa_verified` claim (`DEC-005`), Redis `user:auth_ver:{userId}` TTL/eviction spec, and SRS note on `GET /auth/me` (SRS Appendix G defines `API-AUTH-001..014`, not `/auth/me`). |
| **`T11`** | `W1` / `2h` | **SVC-01 Org & RBAC BE: Tenant, Company, Cây Phòng ban, Nhân viên (API-INT-002) & RBAC Scope (API-INT-003)**<br>`DoD`: *"CRUD /tenants, /companies, /departments/tree, /employees, /roles; enforce Actor-Scope (TENANT/DEPARTMENT/SELF/SUPPLIER_SELF) & API-INT-002/003."* (`Col P`: `CONF-005`) | Currently owns Tenant/Company/Dept/Employee/RBAC CRUD + `API-INT-002` + **`API-INT-003`** (conflict with `T11` depending on `T07`!). Role updates (`API-AUTH-009/014`) also increment `users.auth_version` & evict Redis (`CONC-017`). **Omits**: `API-INT-001` and `API-AUD-003`. |
| **`T12`** | `W1` / `2h` | **React UI: Đăng nhập, Hồ sơ cá nhân & Màn hình Quản trị Công ty / Cây Phòng ban / Nhân viên / Vai trò RBAC**<br>`DoD`: *"Route /login, /profile, /org/departments (tree), /org/employees, /org/roles dùng React Hook Form + Zod..."* | **Omits**: Platform Admin TOTP MFA challenge (`HTTP 202`) & first-time enrollment / backup code download (`DEC-005`, `UC-02` A2). |

### 1.2 Verbatim Codebase & SRS Auth Evidence

- **Observed Code in `backend/`**:
  - `backend/shared-kernel/.../SignedInternalContext.java:12-33`: Record defines `userId`, `tenantId`, `supplierId`, `actorType`, `portalScope`, `permissions`, `long authVersion`, `boolean mfaVerified`, `correlationId`, `issuedAt`, `expiresAt`. **Notice lines `25-30`**: constructor asserts `Objects.requireNonNull(userId/actorType/portalScope/issuedAt/expiresAt)` -> **`GW-01` (`T07`) CANNOT use user `SignedInternalContext` as its S2S credential when calling `API-INT-003` (`GET /internal/v1/auth/state/{userId}`)** without either a dedicated Gateway service token / service `actorType` or HMAC gateway header!
  - `backend/api-gateway/.../GatewaySecurityConfig.java:24-27`: Currently `.pathMatchers("/api/v1/**").permitAll()` placeholder (zero JWT/Redis filter yet).
  - `backend/api-gateway/.../CorrelationAndTenantHeaderSanitizerFilter.java:20-38`: Strips `X-Tenant-Id`, `X-User-Id`, `X-Actor-Type`, `X-Internal-Context` (`Ordered.HIGHEST_PRECEDENCE`).
  - `backend/services/identity-org-service/`: ONLY `IdentityOrgServiceApplication.java`, `FoundationHealthController.java`, `V1__init_identity_foundation.sql` (`processed_events` only), `CleanArchitectureTest.java`. Zero auth/org/integration code yet.
  - `infrastructure/redis/redis.conf:2-3`: `appendonly yes` and **`maxmemory-policy allkeys-lru`** -> proves Redis CAN evict `user:auth_ver:{userId}` under memory pressure regardless of TTL, making `API-INT-003` fallback mandatory.

---

## 2. Evidence for Section 2 (`T14` — `API-INT-001` & MinIO `DEC-002`)

### 2.1 Verbatim DoD Comparison: `T09` vs `T11` vs `T14`

| Criterion | `T09` (`SVC-01 Auth BE`) | `T11` (`SVC-01 Org & RBAC BE`) | `T14` (`SVC-02 Supplier BE`) |
|---|---|---|---|
| **Explicit `API-INT-001` Mention in Excel?** | **NO** | **NO** | **YES — AS CONSUMER**: *"POST /suppliers/register gọi API-INT-001 tạo user SUPPLIER ở SVC-01"* |
| **Underlying SRS Entity Owned** | **`ENT-006 users`** (`account_scope = BUYER_USER\|SUPPLIER_USER`, `password_hash`, `email_verified_at`, `auth_version` — `10-database-design.md:481-518`) + **`ENT-007 user_sessions`** | **`ENT-002..005, 008..015`** (`tenants`, `companies`, `branches`, `departments`, `employees`, `roles`, `permissions`, `user_roles`) | **`ENT-020..027`** (`suppliers`, `supplier_members` with `identity_user_id REF->SVC-01:users.id`, `buyer_suppliers`, `invitations`) |
| **Consumes `API-INT-002` (`org-context`)?** | No | Producer (`SVC-01` Tenant/Dept) | **NO** (`12-api-and-messaging.md:2822` lists `API-INT-002` consumers as `SVC-03, SVC-04, SVC-07, SVC-08` ONLY — zero `SVC-02`) |
| **Domain Cohesion & Scheduling Effect** | **HIGH COHESION**: `API-INT-001` (`POST /internal/v1/identities/supplier-users`) creates/links `SUPPLIER_USER` in `users`, hashes password / checks email status, and returns `identity_user_id`. | Putting `API-INT-001` in `T11` creates an **artificial bottleneck** forcing `SVC-02` (`T14`) to block behind `T07 -> T11` Buyer Org/Dept/Employee CRUD (`unrelated bounded context`). | Consumer of `API-INT-001` (`SVC-01`) + Producer of `API-INT-004` (`verify-eligibility` consumed by `T36` & `T46`). |
| **Route Alignment Conflict (`CONF-005` / `API-AUTH-001`)** | SRS `API-AUTH-001` (`12-api-and-messaging.md:129-140`, p.405) routes `POST /api/v1/auth/register` to `MOD-01` (`SVC-01`) referencing `UC-01, UC-11` (`ENT-006, ENT-020, ENT-021`). | Not involved | Excel `T14` writes `POST /suppliers/register gọi API-INT-001`, whereas SRS `MOD-05` public endpoints are `/api/v1/supplier-portal/*` + `API-AUTH-001 /auth/register` (**`INSUFFICIENT_EVIDENCE`** on exact controller entry orchestration!). |

### 2.2 Verbatim Codebase & SRS Evidence for Minimal MinIO Helper (`DEC-002`)

1. **Docker & Gradle Baseline**:
   - `docker-compose.yml:91-110`: Service `minio` (`minio/minio:RELEASE.2024-12-18T13-15-44Z`, port `9000/9001`, `data_net`).
   - `backend/gradle/libs.versions.toml:10,22`: `minio = "8.5.14"` (`minio-client = { module = "io.minio:minio", version.ref = "minio" }`).
   - Currently **ZERO services import `libs.minio.client`** (`shared-kernel/build.gradle`, `identity-org-service/build.gradle`, `supplier-service/build.gradle`, `document-service/build.gradle`).
2. **SRS Security Constraints (`DEC-002`, `SEC-013`, `CHK-11`)**:
   - `07-security-requirements.md:92` (p.232) & `15-security-and-deployment.md:276,296-297,458` (p.520–521,528): allowlist (`PDF, DOCX, XLSX, PNG, JPG, XML`), real **magic bytes** validation (not filename/MIME header), UUIDv4 object key + path-traversal sanitization (`../`), tenant/supplier key prefixes (`11-system-architecture-and-integration.md:598`), **private bucket only**, pre-signed GET URL `TTL <= 300s` (`API-DOC-003`), returning `HTTP 415 ERR-DOC-001` on invalid payload.
3. **Why `backend/shared-kernel` Fits `DEC-002` + `DEC-003`**:
   - Under `DEC-003`, `shared-kernel` already holds stateless cross-cutting primitives (`ErrorCodes`, `ErrorEnvelope`, `EventEnvelope`, `AuditEventPayload`, `SignedInternalContextCodec`).
   - Placing `ObjectStorageClient` interface + `MinioObjectStorageAdapter` + `MagicBytesFileValidator` (zero JPA entities `ENT-077..080`, zero `DocumentLink` domain rules) in `shared-kernel` (as an opt-in autoconfig / optional dependency so `GW-01` stays light) prevents duplicating `SEC-013` security logic across `SVC-02`/`03`/`07` while keeping future `SVC-08` (`MOD-18` `F10`) extraction trivial.
   - **Observed Gap (`INSUFFICIENT_EVIDENCE`)**: Neither `T03`, `T04`, `T14`, `T15`, `T19`, `T51`, nor `T55` DoDs currently mention MinIO, `API-SUP-004`, file attachments, or magic-byte checks!

---

## 3. Evidence for Section 3 (`T18` / `T19` / `T35` / `T36` — `MOD-08` Purchase Planning)

- **Baseline Matrix Reference**: [`MOD08_PURCHASE_PLANNING_COVERAGE.md`](./MOD08_PURCHASE_PLANNING_COVERAGE.md) (`0 / 7` artifacts covered = `0%`).
- **Observed Schema Link in `ENT-048` (`rfqs`)**: `10-database-design.md:2126` (p.318):
  - `purchase_plan_id | UUID(36) | FK->purchase_plans.id (RESTRICT), IDX | NULL | - | FK tùy chọn | Kế hoạch mua sắm nguồn`
  - **Architectural Consequence**: `T35` DDL (`rfqs`) referencing `purchase_plans.id` requires `purchase_plans` (`ENT-036`) to exist FIRST if Option 1 keeps that SQL FK; under Option 3 (`F10`), `T35` keeps `purchase_plan_id UUID NULL` without the FK constraint until Phase 2 creates `purchase_plans`.
- **Observed Excel Plan Budget (`Procurement_Hub_Project_Plan.xlsx`)**:
  - `'Tổng quan'!C14` = `70` hours/week; `'Tổng quan'!C27` (`=SUM('Task theo tuần'!K2:K150)`) = `140h` (`70h W1` + `70h W2`).
  - `'Kế hoạch tuần'!K2:K3` formula: `=IF(I2>'Tổng quan'!$C$14,"Quá tải","")`. Adding `+4..6h` (`Option 1` or `Option 2`) without offsetting hours triggers `"Quá tải"`.
  - `'Tính năng'!B11:C11`: `"F10 | Phase 2 Backlog: Hợp đồng Khung, MinIO Doc Adv, Analytics & AI FastAPI | MOD-14,18,20,21,22"` — **`MOD-08` is ABSENT from `F10`** today!

---

## 4. Evidence for Section 4 (`T52` — `ENT-089` / `ENT-090` & Secret Retrieval)

- **`ENT-089` (`integrations`)** (`10-database-design.md:3990-4027`, p.370–371): Owned by **`SVC-01 -> db_identity_org`**, includes `tenant_id FK->tenants.id`, `provider_code`, `endpoint_url`, `encrypted_secret` (`AES-256-GCM`), `is_active`, `deleted_at`, `version`.
- **`ENT-090` (`webhook_events`)** (`10-database-design.md:4028-4062`, p.371–372): Owned by **`SVC-07 -> db_finance`**, uses **cross-service logical UUID refs ONLY** (`tenant_id REF->SVC-01:tenants.id`, `integration_id REF->SVC-01:integrations.id` — explicit `"Không FK SQL xuyên DB"`), append-only, `UQ_WEBHOOK_DEDUP(provider_code, external_event_id)`.
- **Direct Excel DoD Comparison (`T08`, `T11`, `T53` vs `T50`, `T52`)**:
  - **`T08` (`db_identity_org` DDL)**: Task Name lists `tenants, companies, branches, departments, employees, users, refresh_tokens, RBAC & audit_logs` (omits `integrations`), while DoD says *"Tạo đủ bảng MOD-01/02/03/23"* (`MOD-23` owns `ENT-088` + `ENT-089`).
  - **`T11` (`SVC-01` Org & RBAC BE)**: Explicitly scoped to `/tenants, /companies, /departments/tree, /employees, /roles`, Actor-Scope, `API-INT-002/003`. **Zero mention of `integrations` or `API-AUD-003`**.
  - **`T53` (`SVC-01` Centralized Audit Log BE)**: Explicitly scoped to Kafka Consumer `ph.audit.events -> audit_logs` + `GET /api/v1/audit-logs` (`API-AUD-001`). **Zero mention of `integrations` or `API-AUD-003`**.
  - **`T50` / `T52` (`SVC-07` `db_finance`)**: Own `ENT-090` (`webhook_events` + `UQ(provider_code, external_event_id)`) & `API-PAY-004` verification (`X-Signature-HMAC`), **explicitly barred by `SEC-019` (`15-security-and-deployment.md:266`) from querying `db_identity_org`**.
  - **SRS Appendix G.1 Check (`12-api-and-messaging.md:2816-2843`)**: `API-INT-001..013` contains **ZERO** API allowing `SVC-07` to verify or retrieve `ENT-089.encrypted_secret` from `SVC-01` (**`INSUFFICIENT_EVIDENCE`**).

---

## 5. Evidence for Section 5 (`T28` — `BR-032` Budget Audit Emission)

- **SRS Evidence**:
  - `BR-032` (`appendices/appendix-d.md:94`, p.554): *"Mọi Microservice ghi nhận sự kiện kiểm toán cục bộ kèm Outbox rồi phát qua Kafka ph.audit.events về SVC-01"*.
  - `NFR-AUD-001` (`requirements-index.md`): *"[CONFIRMED] Mọi service đều phát `AuditEventRecorded` qua Outbox -> Kafka `ph.audit.events`."*
  - `SVC-07` (`11-system-architecture-and-integration.md:259`): Explicitly lists `AuditEventRecorded (ph.audit.events)` as a topic produced by `SVC-07`.
  - Exact SRS Budget/Finance mutation Audit actions observed:
    - `UC-09` (`06-functional-requirements.md:1375`, p.180): **`BUDGET_ALLOCATED`** (`API-BUD-001/002`)
    - `UC-10` (`06-functional-requirements.md:1418`, p.181): *"Ghi `BudgetTransaction` bất biến + `AuditLog`"* (`API-BUD-004` adjustments + `API-INT-010`)
    - `CONC-004` (`08-concurrency-and-consistency.md:151`): `BudgetTransaction(RESERVE)` + `AuditEventRecorded -> ph.audit.events`
    - `UC-16` / `UC-27` / `UC-34` (`06-functional-requirements.md:1729,2269,2601`): `PR_SUBMITTED`, `BudgetTransaction(RESERVE)`, `PO_CREATED`, `PO_ISSUED`, `BudgetTransaction(COMMIT)`, `INVOICE_*`, `PAYMENT_CREATED/APPROVED/SUCCEEDED`, `BudgetTransaction(CONSUME)`
    - `UC-35` (`06-functional-requirements.md:2644`): `WEBHOOK_PROCESSED`, `WEBHOOK_REJECTED_BAD_SIG`.
- **Excel DoD Comparison**:
  - **`T16`** (`db_finance` P1 DDL): **Already creates `outbox_events` & `processed_events`**!
  - **`T17`** (`SVC-07` Budget BE): Depends ONLY on `T11, T16` (**NO `T04`**); DoD omits `AuditEvent`/`ph.audit.events`.
  - **`T28`** (`W1` Audit Event Emitter): Explicitly scoped ONLY to `Auth, Role, BuyerSupplier, PR & Approval` (`SVC-01..04`); DoD omits `Budget`/`SVC-07`.
  - **`T51`** (`SVC-07` Invoice & Match BE): Depends on `T04, T07, T46, T49, T50`; DoD omits `AuditEvent`/`ph.audit.events`.
  - **`T52`** (`SVC-07` Payment BE): Depends on `T17, T51`; DoD omits `AuditEvent`/`ph.audit.events`.
  - **`T53`** (`SVC-01` Centralized Audit Consumer): Strictly **consumer** of `ph.audit.events` + `API-AUD-001`, NOT producer for `SVC-07`.

---

## 6. Consolidated `INSUFFICIENT_EVIDENCE` Register (`INSUF-01`..`INSUF-10`)

| ID | Exact Artifact / Question | What Is Verified in SRS/Excel/Code | What Lacks Evidence (Cannot Be Guessed) |
|---|---|---|---|
| `INSUF-01` | Redis `user:auth_ver:{userId}` encoding & numeric TTL | Pattern + fail-closed + `API-INT-003` miss fallback + `allkeys-lru` | Value serialization format (plain int vs JSON), exact numeric TTL, write vs delete post-commit policy |
| `INSUF-02` | `ENT-001 platform_users` immediate revocation & MFA secret columns | `mfa_enabled = TRUE` CHECK in `ENT-001`; `mfa_verified = true` JWT claim | `platform_users` lacks `auth_version` column & TOTP secret/recovery-code storage schema in Bảng 171 |
| `INSUF-03` | `API-INT-003` request/response/error JSON & Gateway Service Auth | Method/path `GET /internal/v1/auth/state/{userId}` + `Gateway Service Token` | JSON payload/error schema absent from `contracts/openapi/`; `SignedInternalContext` requires non-null `userId`/`actorType` |
| `INSUF-04` | `T08`/`T09`/`T07`/`T11`/`T12` DoD ownership of `DEC-005` MFA | `DEC-005` approved (`CONF-011`) in `DECISION_LOG.md` | Not written into Col `F` DoDs of `T08`, `T09`, `T07`, `T11`, `T12` |
| `INSUF-05` | `API-INT-001` Excel task owner (`T09` vs `T11`) & register entry flow | `SVC-01 -> SVC-02` `POST /internal/v1/identities/supplier-users` | Absent from both `T09` & `T11` DoDs; `API-AUTH-001` vs `T14` `/suppliers/register` routing needs parity confirmation |
| `INSUF-06` | MVP tasks building MinIO helper (`DEC-002`) & calling upload endpoints | `MinIO` in `T01`/`docker-compose.yml` + `libs.minio.client` declared | Zero Excel task (`T03/T04/T14/T15/T19/T51/T55`) DoD names MinIO helper or attachment upload (`API-SUP-004`, PR/Invoice files) |
| `INSUF-07` | `MOD-08` Purchase Planning MVP vs `F10` assignment | `0/7` SRS `MOD-08` artifacts mapped; `F10` lists `MOD-14,18,20,21,22` only | Zero task owns `ENT-036/037`, `API-PLAN-001..003`, or `TC-PLAN-001/002`; zero React UI task covers `/purchase-plans` |
| `INSUF-08` | `ENT-089 integrations` & `API-AUD-003` Excel ownership | Both belong strictly to `SVC-01` (`db_identity_org`, `MOD-23`) | `T08` title omits `integrations`; neither `T11` nor `T53` owns `API-AUD-003`; no UI screen in `T58` |
| `INSUF-09` | `SVC-07` (`T52`) internal webhook HMAC secret verification/retrieval | Cross-DB SQL forbidden (`SEC-019`); `ENT-089` in `db_identity_org`, `ENT-090` in `db_finance` | SRS `API-INT-001..013` contains **ZERO** API for `SVC-07` to verify or retrieve `ENT-089.encrypted_secret`; RabbitMQ sync in Ch.11.3 lacks schema |
| `INSUF-10` | `SVC-07` (`T17`/`T51`/`T52`) `BR-032` `ph.audit.events` producer ownership | `BR-032`, `NFR-AUD-001`, `UC-09/10/33/34/35`, Ch.11 p.385 require `AuditEventRecorded` | `T17`, `T51`, `T52` DoDs omit `ph.audit.events`; `T28` targets W1 Auth/Role/Supplier/PR/Approval; `T53` is consumer only |
