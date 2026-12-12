# DECISION_LOG.md — Architectural & Scope Decision Log

- **Project**: Procurement Hub – Intelligent Procurement Management System (MVP Core)
- **Baseline SRS**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004`, Version `2.2`, `2026-12-11 04:19 ICT`)
- **Project Plan**: `Procurement_Hub_Project_Plan.xlsx` (`T01`–`T66`, `F01`–`F09` MVP, `F10` Phase 2)
- **Last Updated**: `2026-12-11`

> Every decision below records explicit user rulings resolving the items in [CONFLICT_REGISTER.md](../audit/CONFLICT_REGISTER.md) and governs all subsequent phases (Phase B through Phase G).

---

## Decision Records

### DEC-001 — Database Architecture & MVP Runtime Scope (`CONF-001`, `CONF-010`)
- **Status**: **APPROVED BY USER** (`2026-12-11`)
- **Context**: SRS v2.2 specifies 11 Logical PostgreSQL Databases (`SVC-01..SVC-11`), while Excel `T02` specifies 8 Logical Databases (`db_identity_org`, `db_supplier`, `db_procurement`, `db_approval`, `db_order`, `db_warehouse`, `db_finance`, `db_notification`) and defers `MOD-14, 18, 20, 21, 22` (`SVC-08, 10, 11`) to Phase 2 (`F10`).
- **Decision**:
  1. Initialize the full **11 Logical Databases** structure (plus least-privilege roles) per SRS v2.2 without deleting or distorting the remaining Phase 2 databases (`db_document`, `db_analytics`, `db_ai_vector`).
  2. In MVP, implement, run, and operate only the **8 MVP services** (`SVC-01..07`, `SVC-09`) plus `GW-01` API Gateway (`F01`–`F09`).
  3. Phase 2 services (`SVC-08`, `SVC-10`, `SVC-11`, `MOD-14`, `MOD-20`) remain cleanly decoupled and integrable later without architectural redesign.
  4. `MOD-08` (Purchase Planning) remains deferred alongside `F10` unless explicitly scheduled by the user.

### DEC-002 — Minimal MinIO File Attachment Scope in MVP (`CONF-010`)
- **Status**: **APPROVED BY USER** (`2026-12-11`)
- **Context**: `T01` spins up MinIO in Week 1, while full Document Management (`MOD-18` / `SVC-08`) is deferred to `F10` Phase 2. MVP workflows (Supplier KYB, PR/RFQ attachments, Invoices) still require minimal file upload/download capability.
- **Decision**:
  1. Permit **minimal MinIO usage** in MVP strictly for essential attachment storage.
  2. Implement only core upload, download (private bucket + short-lived Pre-signed URL), essential metadata, magic-byte/size validation, and Tenant/Actor access control.
  3. Defer advanced document management capabilities (`MOD-18`: multi-version workflow, DocumentLink matrix, full malware scan pipeline, OCR indexing triggers) to `F10`.
  4. Avoid disposable local-disk temporary hacks that would block later integration with `SVC-08` / `db_document`.

### DEC-003 — Pure Technical `backend/shared-kernel` (`CONF-003`)
- **Status**: **APPROVED BY USER** (`2026-12-11`)
- **Context**: Excel `T01`, `T03`, `T04` require `backend/shared-kernel`, whereas `ADR-009` rejected shared domain model JARs.
- **Decision**:
  1. Create `backend/shared-kernel` as a Gradle module shared by `GW-01` and Java services.
  2. Restrict `shared-kernel` **strictly to cross-cutting technical infrastructure**:
     - Security (Signed Internal Context token parsing/signing/verification, HMAC verifier)
     - Request Context (`TenantContextHolder`, `CorrelationId` / MDC filter)
     - Error Handling (SRS v2.2 `ErrorEnvelope` & `ERR-*` catalog constants)
     - Outbox Infrastructure (`outbox_events` relay with `SELECT ... FOR UPDATE SKIP LOCKED`, `processed_events` consumer deduplication guard, `BaseAuditEntity` soft-delete metadata)
     - Audit Infrastructure (`AuditEvent` DTO / `ph.audit.events` emitter helpers)
  3. **Strictly forbidden** inside `shared-kernel`: any Domain Entity, Repository interface/adapter, Business Service, or Business Logic belonging to any domain bounded context.
  4. All domain services remain independent and enforce Database per Service.

### DEC-004 — SRS v2.2 Canonical Standardization & Mandatory Pre-Edit Mapping (`CONF-002`, `CONF-004`, `CONF-005`, `CONF-006`, `CONF-007`, `CONF-008`)
- **Status**: **APPROVED BY USER** (`2026-12-11`)
- **Context**: Existing repo was built against SRS v2.0 (`catalog_units`, `/api/v1/procurement/units`, `/api/v1/ai/assist/analyze`, custom `ERR-PROC-*`, simplified `event-envelope.v1.json`, Gateway `/identity/**`, app roles as DB `OWNER`), and Excel tasks use informal shorthands (`units`, `pr_items`, `/pr`, `rfq_questions`, `email_logs`).
- **Decision**:
  1. **SRS v2.2 (`PH-SRS-2026-004`) is the sole authoritative baseline** for business and technical specifications.
  2. Standardize all database naming (`ENT-001..096`, least-privilege `migrator` vs `_app` roles, `REVOKE UPDATE/DELETE/TRUNCATE` on append-only tables), API routes (110 Public APIs + 13 Internal APIs in Appendix G/G.1), Error Envelope (Ch. 12.6 + Appendix J `ERR-*`), and Event Envelope (Ch. 12.12 `schemaVersion: "1.0"` with 10 fields).
  3. Retire outdated v2.0 prototype names/routes and informal Excel shorthands wherever they conflict with SRS v2.2.
  4. **Mandatory Pre-Change Gate**: Before modifying any existing code or database migration in Phase C, produce an explicit **Legacy-to-Canonical Mapping Table** covering every renamed table, endpoint, schema, and route so no working test/functionality is broken silently.

### DEC-005 — Platform Admin Mandatory MFA in MVP (`CONF-011`)
- **Status**: **APPROVED BY USER** (`2026-12-11`)
- **Context**: SRS v2.2 (`M-005`, Ch. 7.2, Table 623, `TC-AUTH-010`) requires Platform Admin MFA (`MUST`), omitted from Excel `T08`/`T09`/`T12`.
- **Decision**:
  1. Include **Platform Admin MFA (TOTP RFC 6238 / WebAuthn, `mfa_enabled = TRUE`, `mfa_verified = true` JWT claim, hashed backup recovery codes, Break-glass audit)** inside MVP scope (`F02`, linked to `T08`, `T09`, `T12`).
  2. Do not bypass or downgrade to weaker authentication.

### DEC-006 — SRS PDF-to-Markdown Chapter Structure Mapping (Phase B)
- **Status**: **ACTIVE BASELINE ALIGNMENT** (`2026-12-11`)
- **Context**: Master Prompt Sec. 2 lists an illustrative file order (`03-user-roles-and-actors.md`, `04-business-processes.md`, `07-business-rules.md`, `08-system-architecture.md`, `11-system-integration.md`), whereas `Procurement_Hub_SRS.pdf` actually organizes its 15 chapters as Ch.3 Business Processes, Ch.4 Actors & Access Control, Ch.7 Security Requirements, Ch.8 Concurrency & Data Consistency, Ch.11 System Architecture & Integration, and Appendix D Business Rules.
- **Decision**: Map chapter files 1:1 to the **actual PDF chapter numbers (`01`..`15`)** while documenting the exact mapping in `docs/srs/README.md` and `docs/srs/CONVERSION_REPORT.md` so zero SRS content is moved or distorted.

### DEC-007 — Mandatory Engineering, Governance & Phase-Gate Rules (`CONF-009`, `CONF-012`, `CONF-013`, `CONF-014`)
- **Status**: **MANDATORY STANDING POLICY** (`2026-12-11`)
- **Rules**:
  1. Adopt `ex.ph.commands` as canonical RabbitMQ command exchange (`CONF-009`, SRS Table 380).
  2. Keep `[PROPOSED]` and `[OPEN]` thresholds explicitly labeled until Staging benchmark sign-off (`CONF-013`).
  3. Never rewrite the entire codebase blindly; inspect before editing and preserve working functionality.
  4. Every change must document rationale, impact scope, and **verified execution evidence** (never claim `PASS` without real command execution).
  5. Never alter SRS requirements, MVP scope (`F01`–`F09`), or Excel task definitions without user approval.
  6. Never self-approve, self-merge, auto-push (`T66`), or deploy to production.
  7. Any newly discovered conflict must be added to `docs/audit/CONFLICT_REGISTER.md` and paused for user decision.
### DEC-008 — `APR-2026-008` Controlled Architectural Directions (`2026-12-12`)
- **Status**: **APPLIED AS GOVERNANCE DECISIONS (`T01` LOCKED)** (`2026-12-12T02:50:33+07:00`)
- **Summary** *(detailed audit in [`.harness/DECISION_LOG.md`](../../.harness/DECISION_LOG.md) `DEC-013..018` and [FINAL_DECISION_APPLICATION_REPORT.md](../../.harness/reports/FINAL_DECISION_APPLICATION_REPORT.md))*:
  1. **Auth Contract Ownership (`T08`, `T09`, `T11`, `T07`)**: `T08` owns `ENT-001` (`mfa_enabled = TRUE`) & `ENT-089 integrations` DDL (`db_identity_org`); `T09` owns Redis `auth_version`, `API-AUTH-003` (`mfa_verified = true`), `API-INT-001`, and `API-INT-003`; `T11` owns `API-AUTH-009/014` & role-change `auth_version` invalidation (`API-INT-003` moved to `T09`); `T07` owns Gateway auth-state consumer & fail-closed enforcement. Unresolved Redis TTL/encoding/eviction/SET-DEL timing, Gateway Service Token schema, and `ENT-001` TOTP/revocation schema stay explicit pending technical decisions (`T07`/`T09` `[NEEDS_CONFIRMATION]`).
  2. **API-INT-001 (`T09` -> `T14`)**: `API-INT-001` assigned to `T09`; unsupported `T11` removed from `T14` (`T09, T13` kept).
  3. **MinIO `DEC-002`**: Approved minimal stateless MinIO helper (`ObjectStoragePort`, magic-bytes allowlist, filename sanitization, tenant/supplier prefixes, pre-signed GET `TTL <= 300s`, no JPA entities/domain logic, opt-in) inside `backend/shared-kernel`; zero MinIO code implemented yet; exact impl/upload task CR pending (`T14` keeps `[NEEDS_CONFIRMATION]`).
  4. **`MOD-08` Option 3 (`F10` Deferral)**: Formally deferred `MOD-08` Purchase Planning (`ENT-036/037`, `API-PLAN-001..003`, `FR-PLAN-001/002`, `UC-18`, `TC-PLAN-001/002`) to **`F10`**, updated Excel `'Tính năng'!B11:L11` (`MOD-08,14,18,20,21,22`), enforced `ENT-048 rfqs.purchase_plan_id` nullable without FK in `T35`, set `T18 -> T02 [VERIFIED]` & `T19 -> T11, T18 [VERIFIED]`, created **NO `T67`**, and preserved exact `140h` (`70h + 70h`) MVP baseline.
  5. **`ENT-089` / `ENT-090` & Proposed `API-INT-014`**: Strictly separated `ENT-089 integrations` (`SVC-01 db_identity_org`, DDL verified on `T08`) from `ENT-090 webhook_events` (`SVC-07 db_finance`, `T50/T52`); prohibited Cross-DB SQL; documented **`API-INT-014`** (`verify-webhook-hmac` inside `SVC-01`, zero `encrypted_secret`/plaintext leak) strictly as **PROPOSED CR**, keeping `T52` at `[NEEDS_CONFIRMATION]`.
  6. **`BR-032` Budget Audit (`SVC-07`)**: Kept `T28` & `T53` boundaries intact; documented `SVC-07` Budget Audit emission (`db_finance.outbox_events` -> `EventEnvelope "1.0"` -> `ph.audit.events` -> `SVC-01 T53`) as separate pending CR awaiting scope/effort authorization.

