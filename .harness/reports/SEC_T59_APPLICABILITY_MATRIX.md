# SEC_T59_APPLICABILITY_MATRIX.md — `T59` 9-Service MVP Security Applicability Matrix

- **Audit Date**: `2026-12-11T10:57:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Scope (`Round 2 Sec H` & `DEC-001`)**: `GW-01` + `8` MVP Domain Services (`SVC-01`, `SVC-02`, `SVC-03`, `SVC-04`, `SVC-05`, `SVC-06`, `SVC-07`, `SVC-09`). *(Excludes Phase 2 `F10`: `SVC-08`, `SVC-10`, `SVC-11`.)*
- **Non-Execution Rule**: All `27` matrix entries record `Actual result = NOT_EXECUTED` (`T59` remains locked at `NOT_STARTED`). Gateway `PASS` will NEVER be generalized to conclude downstream services passed.

---

## 1. Complete Applicability Matrix (`9` MVP HTTP Services x `3` Controls = `27` Checks)

### A. `SEC-006` — Buyer Tenant A vs Tenant B Isolation (`15-security-and-deployment.md` p.527)

| Test ID | Service | Security Boundary | Attack / Precondition | Expected Result | Actual Result | Evidence / Log | Status & Reason |
|---|---|---|---|---|---|---|---|
| `SEC-006` | `GW-01` (`api-gateway`) | Edge header vs JWT `tenant_id` check | Buyer Tenant B JWT + spoofed `X-Tenant-Id: TenantA` header on `/api/v1/purchase-requisitions/**` | `HTTP 403 ERR-PLAT-001`; client header stripped before signing `X-Internal-Context` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Gateway enforces `X-Tenant-Id` consistency (`12-api-and-messaging.md:55`) |
| `SEC-006` | `SVC-01` (`identity-org-service`) | `db_identity_org` Org / RBAC / Audit isolation | Tenant B JWT calls `/api/v1/org/departments`, `/employees`, `/audit-logs` targeting Tenant A IDs | `HTTP 403/404`; repository enforces `tenant_id = ctx.tenantId` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Tenant-scoped Org, Employee, RBAC, and Audit records |
| `SEC-006` | `SVC-02` (`supplier-service`) | `db_supplier` `buyer_suppliers` per-Tenant boundary | Tenant B calls `/api/v1/buyer-suppliers` targeting Tenant A's `BuyerSupplier` approval/notes | `HTTP 403/404`; zero leakage of Tenant A's supplier status (`SUSPENDED`/`APPROVED`) | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Independent `UNIQUE(tenant_id, supplier_id)` isolation |
| `SEC-006` | `SVC-03` (`procurement-service`) | `db_procurement` PR / Catalog / RFQ / Award isolation | Tenant B queries Tenant A `PR`, private `CatalogItem`, `RFQ`, or `SupplierAward` UUID | `HTTP 403/404`; shared catalog (`tenant_id IS NULL`) read-only, private blocked | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Primary `SEC-006` PR & Procurement data boundary |
| `SEC-006` | `SVC-04` (`approval-service`) | `db_approval` Workflow & Request isolation | Tenant B user tries reading or approving Tenant A `approval_requests` / `approval_tasks` | `HTTP 403/404`; zero cross-tenant task/workflow leakage | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Tenant-scoped `approval_workflows` & `approval_requests` |
| `SEC-006` | `SVC-05` (`order-service`) | `db_order` `purchase_orders` isolation | Tenant B reads/modifies Tenant A `PO` UUID | `HTTP 403/404`; DB query filters `tenant_id` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Core PO cross-tenant isolation target |
| `SEC-006` | `SVC-06` (`warehouse-service`) | `db_warehouse` GR / QC / PurchaseReturn isolation | Tenant B queries or posts QC against Tenant A `GoodsReceipt` UUID | `HTTP 403/404` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Tenant-scoped GR/QC records |
| `SEC-006` | `SVC-07` (`finance-service`) | `db_finance` Budget / Invoice / Payment isolation | Tenant B reads Tenant A `Budget`, `SupplierInvoice`, `InvoiceMatching`, or `Payment` UUID | `HTTP 403/404` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Primary financial & budget tenant boundary |
| `SEC-006` | `SVC-09` (`notification-service`) | `db_notification` `notifications` recipient/tenant boundary | Tenant B calls `/api/v1/notifications` or `PATCH read` targeting Tenant A `notificationId` | `HTTP 403/404` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Tenant-scoped & recipient-scoped `ENT-082` notifications |

---

### B. `SEC-007` — Supplier Competitive Isolation & Portal Scope (`15-security-and-deployment.md` p.527, `BR-012` p.551)

| Test ID | Service | Security Boundary | Attack / Precondition | Expected Result | Actual Result | Evidence / Log | Status & Reason |
|---|---|---|---|---|---|---|---|
| `SEC-007` | `GW-01` (`api-gateway`) | `SUPPLIER` JWT `portal_scope` & `supplier_id` guard | `SUPPLIER` JWT sends spoofed `X-Supplier-Id` or hits Buyer `/api/v1/purchase-requisitions/**` | `HTTP 403`; Gateway overrides/pins `X-Supplier-Id = JWT.supplier_id` (`12-api-and-messaging.md:57`) | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Edge portal scope & `supplier_id` integrity guard |
| `SEC-007` | `SVC-01` (`identity-org-service`) | Buyer Org/Audit vs `SUPPLIER` portal isolation | `SUPPLIER` JWT calls `/api/v1/org/**`, `/platform/**`, or `/audit-logs` | `HTTP 403 ERR-AUTH-003` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Prevents `SUPPLIER` from enumerating Buyer Org/Employees/Audit logs |
| `SEC-007` | `SVC-02` (`supplier-service`) | Supplier A vs Supplier B profile & per-Buyer confidentiality | Supplier 2 calls `/api/v1/supplier-portal/profile` or reads Buyer-private notes for Supplier 1 | `HTTP 403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Cross-supplier legal profile & KYB status boundary |
| `SEC-007` | `SVC-03` (`procurement-service`) | Competitor Quotation, uninvited RFQ & private Catalog boundary | Invited S2 reads S1's `QuotationVersion`; uninvited S3 reads/clarifies RFQ; S1 reads tenant-private Catalog | `HTTP 403 ERR-SUP-001 / ERR-QUO-001`; 0 competitor price/name leak | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Primary `SEC-007` target (`MOD-10, MOD-11` competitor bid confidentiality) |
| `SEC-007` | `SVC-04` (`approval-service`) | Buyer-only internal approval engine | Does `SVC-04` expose any Supplier quotation/bid/PO endpoint? No (`/approvals/**` is strictly internal Buyer/Manager actors; `SUPPLIER` blocked globally by RBAC `SEC-005`) | — *(RBAC blocks `SUPPLIER` at controller)* | `NOT_EXECUTED` | `NONE — N/A` | **NOT_APPLICABLE** — Zero Supplier portal or competitor bid resource exists in `SVC-04` |
| `SEC-007` | `SVC-05` (`order-service`) | Supplier PO confidentiality (`BR-012`) | Supplier 2 tries `GET /acknowledge /reject` on Supplier 1's PO at Buyer X | `HTTP 403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — `BR-012` explicitly lists `PurchaseOrder` supplier isolation |
| `SEC-007` | `SVC-06` (`warehouse-service`) | Buyer Warehouse GR/QC only | `appendix-g.md` has zero `/supplier-portal/goods-receipts` endpoints (all `API-GR-*` are Buyer Warehouse roles; Supplier blocked globally by RBAC `SEC-005`) | — *(RBAC blocks `SUPPLIER` at controller)* | `NOT_EXECUTED` | `NONE — N/A` | **NOT_APPLICABLE** — Zero Supplier portal surface in `SVC-06` |
| `SEC-007` | `SVC-07` (`finance-service`) | Competitor Invoice isolation (`BR-012`) | Supplier 2 reads Supplier 1's submitted `SupplierInvoice` or payment status | `HTTP 403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — `BR-012` explicitly lists `SupplierInvoice` supplier isolation |
| `SEC-007` | `SVC-09` (`notification-service`) | Supplier In-App Notification recipient isolation | Supplier 2 reads/marks Supplier 1's RFQ/PO notification via `/api/v1/notifications/**` | `HTTP 403/404` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — `ENT-082` notifications belong to specific authenticated Supplier user |

---

### C. `SEC-021` — Direct Downstream Bypass & Forged Signed Internal Context (`15-security-and-deployment.md` p.530)

| Test ID | Service | Security Boundary | Attack / Precondition | Expected Result | Actual Result | Evidence / Log | Status & Reason |
|---|---|---|---|---|---|---|---|
| `SEC-021` | `GW-01` (`api-gateway`) | Edge header sanitization + upstream block | Client sends forged `X-Internal-Context` / `X-User-Id` header directly to Gateway (`CorrelationAndTenantHeaderSanitizerFilter`) | Untrusted headers stripped at highest filter precedence (`Order = HIGHEST_PRECEDENCE`); unauth rejected | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Gateway is sole edge trust sanitizer (`unit baseline in api-gateway`) |
| `SEC-021` | `SVC-01` (`identity-org-service`) | Service HMAC `SignedInternalContextFilter` | Direct call to `SVC-01` bypassing Gateway without HMAC or with tampered `X-Internal-Context` | `HTTP 401/403` immediately | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Downstream internal signature check required |
| `SEC-021` | `SVC-02` (`supplier-service`) | Service HMAC `SignedInternalContextFilter` + `/internal/v1/**` | Direct call to `SVC-02` or `/internal/v1/buyer-suppliers/verify-eligibility` missing HMAC/service scope | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Blocks direct S2S/bypass calls |
| `SEC-021` | `SVC-03` (`procurement-service`) | Service HMAC `SignedInternalContextFilter` + `/internal/v1/awards/**` | Direct call to `/api/v1/purchase-requisitions` or `API-INT-005` missing HMAC | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Blocks direct S2S/bypass calls |
| `SEC-021` | `SVC-04` (`approval-service`) | Service HMAC `SignedInternalContextFilter` | Direct call to `/api/v1/approvals/**` without valid `SignedInternalContext` | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Prevents bypass of anti-self-approval identity context |
| `SEC-021` | `SVC-05` (`order-service`) | Service HMAC `SignedInternalContextFilter` + `API-INT-008` | Direct call to `/api/v1/purchase-orders` or `API-INT-008` without HMAC | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Protects PO & internal snapshot APIs |
| `SEC-021` | `SVC-06` (`warehouse-service`) | Service HMAC `SignedInternalContextFilter` + `API-INT-009` | Direct call to `/api/v1/goods-receipts` or `API-INT-009` without HMAC | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Protects GR/QC & internal accepted-summary API |
| `SEC-021` | `SVC-07` (`finance-service`) | Service HMAC `SignedInternalContextFilter` + `API-INT-010` | Direct call to `/api/v1/budgets`, `/payments`, or `API-INT-010` without HMAC *(excl. signed payment webhook path verified via `SEC-015`)* | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Protects financial ledger & budget lock APIs |
| `SEC-021` | `SVC-09` (`notification-service`) | Service HMAC `SignedInternalContextFilter` | Direct call to `/api/v1/notifications/**` bypassing `GW-01` without HMAC | `HTTP 401/403` | `NOT_EXECUTED` | `NONE — T59 NOT_STARTED` | **APPLICABLE** — Protects notification user context |

**Summary**: `25 APPLICABLE` + `2 NOT_APPLICABLE` (`SVC-04` & `SVC-06` under `SEC-007` competitor quote scope) = **`27` explicit checks across `9` MVP services**.
