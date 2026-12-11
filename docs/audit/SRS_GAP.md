# SRS_GAP.md — SRS v2.2 Coverage & Traceability Gap Analysis

- **Audit Date**: `2026-12-11`
- **Baseline Reference**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004`, Version 2.2)

---

## 1. Quantitative SRS Baseline vs Current Implementation

| SRS Dimension | SRS v2.2 Total | Implemented & Verified | Partial / Skeleton | Missing / Unverified | Notes |
|---|---:|---:|---:|---:|---|
| **Modules (`MOD-01..MOD-23`)** | 23 | 0 | 2 (`MOD-06`, `MOD-19`) | 21 | `MOD-06` has only `CatalogUnit` (`catalog_units` vs `product_units`); `MOD-19` has only RabbitMQ topology + `processed_events`. |
| **Functional Requirements (`FR-*`)** | 74 | 0 | 2 | 72 | Partial foundation code in `FR-CAT-002` (unit code only) and `FR-NOTI-001` (consumer skeleton). |
| **Business Rules (`BR-001..BR-032`)** | 32 | 0 | 0 | 32 | No cross-tenant, self-approval, budget, split-award, QC, or 3-way match rules implemented. |
| **Use Cases (`UC-01..UC-42`)** | 42 | 0 | 0 | 42 | No end-to-end use case is functional. |
| **Database Entities (`ENT-001..ENT-096`)** | 96 | 0 | 3 (`ENT-032*`, `091`, `092`) | 93 | `ENT-032` misnamed `catalog_units`; `ENT-091 outbox_events` in `SVC-03` only; `ENT-092 processed_events` across 10 Java services. |
| **Public REST APIs (`API-*`)** | 110 | 0 | 2 (`API-CAT-003*`, `API-AI-004*`) | 108 | `/api/v1/procurement/units` & `/api/v1/ai/assist/analyze` do not match SRS v2.2 paths/contracts (`/catalog/units`, `/ai/analyze`). |
| **Internal REST APIs (`API-INT-001..013`)** | 13 | 0 | 0 | 13 | None implemented. |
| **Error Codes (`ERR-*`, Appendix J)** | 35 | 0 | 0 | 35 | `GlobalExceptionHandler` uses custom `ERR-PROC-*` codes instead of Appendix J codes (`ERR-VAL-001`, etc.). |
| **NFRs (Ch. 9, 19 Aspects)** | 20 | 0 | 2 (`NFR-MAINT-001`, `NFR-TEST-001`) | 18 | ArchUnit rules exist; runtime NFRs (`NFR-DATA-001`, `NFR-ISO-001`, `NFR-AUD-001`, `NFR-DR-001`, `NFR-AI-002`, etc.) unimplemented/unverified. |
| **Concurrency Scenarios (`CONC-001..024`)** | 24 | 0 | 1 (`CONC-021*`) | 23 | `CONC-021` partially evidenced via `SVC-09` H2 unit test; remaining 23 (optimistic/pessimistic locking, outbox `SKIP LOCKED`, webhook dedup, auth revocation) missing. |
| **Distributed Sagas (`SAGA-01..04`)** | 4 | 0 | 0 | 4 | None implemented. |
| **Core/Distributed Test Cases (`TC-*`)** | 115 | 0 | 1 (`TC-DIST-001*`) | 114 | Only `SVC-09` H2 dedup test partially models `TC-DIST-001`. |
| **Security Test Cases (`SEC-001..022`)** | 22 | 0 | 1 (`SEC-021*`) | 21 | Only `CorrelationAndTenantHeaderSanitizerFilterTest` tests header stripping (no Signed Internal Context verification). |
| **Technical Diagrams (`DIAG-*`)** | 102 | 0 | 0 | 102 | Embedded in PDF; not yet extracted to `docs/srs/assets/` or `docs/srs/diagrams/`. |

---

## 2. Module-by-Module Gap Breakdown (`MOD-01..MOD-23`)

| Module ID | Module Name | Owner Service | MVP Feature | Phase | Current State & Key Gaps |
|---|---|---|---|---|---|
| `MOD-01` | Auth & RBAC (`API-AUTH-001..014`) | `SVC-01` | `F02` | **MVP** | **MISSING**: No `users`, `platform_users`, `user_sessions`, `roles`, `permissions`, Argon2id, JWT, Refresh Rotation, Redis `auth_version`, or **Platform Admin MFA (MUST)** (`TC-AUTH-010`). |
| `MOD-02` | Platform & Tenant Mgmt (`API-PLAT-001..006`) | `SVC-01` | `F02` | **MVP** | **MISSING**: No `tenants`, `subscription_plans`, `tenant_subscriptions`, `platform_settings`, quota checks, or tenant suspension propagation. |
| `MOD-03` | Organization Mgmt (`API-ORG-001..006`) | `SVC-01` | `F02` | **MVP** | **MISSING**: No `companies`, `company_branches`, `departments` tree, `employees`, or `API-INT-002`. |
| `MOD-04` | Budget Mgmt (`API-BUD-001..004`) | `SVC-07` | `F04` | **MVP** | **MISSING**: No `budget_periods`, `budgets`, `budget_allocations`, `budget_transactions`, `CHK_BUDGET_NON_NEGATIVE`, `FOR UPDATE` `API-INT-010`. |
| `MOD-05` | Supplier Mgmt (`API-SUP-001..007`) | `SVC-02` | `F03` | **MVP** | **MISSING**: No `suppliers`, `supplier_members` (`identity_user_id`), `buyer_suppliers`, `supplier_invitations`, KYB verification, `API-INT-001/004`. |
| `MOD-06` | Catalog (`API-CAT-001..004`) | `SVC-03` | `F04` | **MVP** | **PARTIAL**: Only `catalog_units` (misnamed vs `product_units`) on non-SRS endpoint `/procurement/units` with client-supplied `tenantId`. Missing categories, items, attributes (`unit_id` FK), supplier catalog items. |
| `MOD-07` | Purchase Requisition (`API-PR-001..006`) | `SVC-03` | `F04` | **MVP** | **MISSING**: No `purchase_requisitions`, `purchase_requisition_items`, `SAGA-01` submit/cancel, PR splitting, or `ApprovalCompleted` consumer. |
| `MOD-08` | Purchase Planning (`API-PLAN-001..003`) | `SVC-03` | *Unassigned* | **GAP** | **MISSING & UNALLOCATED**: Not explicitly mapped to `F01..F09` or `F10` in Excel `Tính năng` (see `TASK_GAP.md` & `CONFLICT_REGISTER.md`). |
| `MOD-09` | Approval Workflow (`API-APR-001..006`) | `SVC-04` | `F05` | **MVP** | **MISSING**: No versioned workflow tables, sequential/parallel steps, rules, delegations, `API-INT-007`, self-approval guard (`ERR-APR-001`), or Kafka consumer/producer. |
| `MOD-10` | RFQ Mgmt (`API-RFQ-001..005`) | `SVC-03` | `F06` | **MVP** | **MISSING**: No `rfqs`, `rfq_versions`, `rfq_items`, `rfq_suppliers`, `rfq_clarifications`, or `API-INT-004` check. |
| `MOD-11` | Quotation Mgmt (`API-QUO-001..004`) | `SVC-03` | `F06` | **MVP** | **MISSING**: No `quotations`, `quotation_versions`, `quotation_items`, UTC deadline lock (`ERR-RFQ-002`), or competitor isolation (`SEC-007`). |
| `MOD-12` | Evaluation & Award (`API-EVAL-001..004`) | `SVC-03` | `F06` | **MVP** | **MISSING**: No weighted criteria, scoring, split awards, `CHK_AWD_PO_QTY`, or `API-INT-005`. |
| `MOD-13` | Purchase Order (`API-PO-001..005`) | `SVC-05` | `F07` | **MVP** | **MISSING**: No `purchase_orders`, `purchase_order_items`, `purchase_order_revisions`, `SAGA-02` + compensation, supplier ack/reject, or `API-INT-008`. |
| `MOD-14` | Contract Mgmt (`API-CON-001..005`) | `SVC-05` | `F10` | **Phase 2** | **DEFERRED TO F10**: Correctly deferred from MVP per Excel `Tính năng`. |
| `MOD-15` | Goods Receiving & QC (`API-GR-001..004`) | `SVC-06` | `F07` | **MVP** | **MISSING**: No `po_receiving_snapshots`, `goods_receipts`, `quality_inspections`, `CHK_QC_SUM_QTY` (SRS v2.2 H-001), `purchase_returns`, or `API-INT-009`. |
| `MOD-16` | Invoice & 3-Way Match (`API-INV-001..005`) | `SVC-07` | `F08` | **MVP** | **MISSING**: No `supplier_invoices`, `invoice_items`, `invoice_matchings` (`SM-08`), `po_match_snapshots`, `gr_accepted_snapshots`, or `API-INT-008/009` verify. |
| `MOD-17` | Payment Mgmt (`API-PAY-001..004`) | `SVC-07` | `F08` | **MVP** | **MISSING**: No `payment_requests`, `payments`, `payment_allocations`, `webhook_events`, `Idempotency-Key`, SoD, HMAC-SHA256 verification, or Budget `CONSUME`. |
| `MOD-18` | Document Mgmt (`API-DOC-001..003`) | `SVC-08` | `F10` | **Phase 2** | **DEFERRED TO F10** (skeleton exists), creating a dependency gap for MVP KYB/Invoice file uploads (`T01` MinIO vs `T02` 8 DBs). |
| `MOD-19` | Notification Mgmt (`API-NOTI-001..004`) | `SVC-09` | `F06` | **MVP** | **PARTIAL**: Queue topology & dedup skeleton only; no DB tables, SMTP/template dispatch, retry backoff, or bell APIs. |
| `MOD-20` | Supplier Performance (`API-PERF-001..002`) | `SVC-02` | `F10` | **Phase 2** | **DEFERRED TO F10**: OTD/defect KPI & periodic evaluation deferred per Excel. |
| `MOD-21` | Dashboard & Analytics (`API-ANA-001..002`) | `SVC-10` | `F10` | **Phase 2** | **DEFERRED TO F10** (skeleton exists). |
| `MOD-22` | AI Procurement Assistant (`API-AI-001..004`) | `SVC-11` | `F10` | **Phase 2** | **DEFERRED TO F10** (FastAPI skeleton exists with non-SRS route `/assist/analyze` & mock provider). |
| `MOD-23` | System Admin & Audit (`API-AUD-001..003`) | `SVC-01` | `F01/08/09` | **MVP** | **MISSING**: No `ph.audit.events` emitter/consumer, `audit_logs` append-only storage, `integrations` (AES-256-GCM + SSRF guard), or `API-AUD-001..003`. |

---

## 3. Documentation & SRS Conversion Gap

- `docs/srs/` does **not exist** in `procurement-hub/docs/`.
- **0 / 15** SRS chapters, **0 / 14** appendices, and **0 / 102** technical diagrams (`DIAG-*`) have been converted to Markdown with cross-linked indexes and PDF page traceability.
- Existing `docs/` files (`SYSTEM_ARCHITECTURE.md`, `DATABASE_OWNERSHIP.md`, `ADR-001..009`, etc.) reference `SRS v2.0` rather than the approved `SRS v2.2` baseline.
