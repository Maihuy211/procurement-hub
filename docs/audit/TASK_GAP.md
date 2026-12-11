# TASK_GAP.md — Excel Project Plan (`T01`–`T66`) Audit & Gap Analysis

- **Audit Date**: `2026-12-11`
- **Task Source**: `Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần`, `Tính năng`, `Mục tiêu`, `Kế hoạch tuần`)
- **Scope Rules**: MVP covers `F01`–`F09` (`66` tasks: `T01`–`T66`, `140h` over 2 weeks `2026-12-14..2026-12-27`). `F10` (`MOD-14, 18, 20, 21, 22`) is deferred to Phase 2. Original Task IDs, Feature IDs, Deadlines, Estimated Hours, and DoD must NOT be unilaterally altered.

---

## 1. Current Completion Status Across `T01`–`T66`

- **Excel Recorded Status**: All `66` tasks (`T01`–`T66`) are `Chưa bắt đầu` (`0` actual hours).
- **Codebase Reality vs Excel DoD**:
  - **COMPLETED**: `0 / 66` tasks meet full Excel DoD + SRS v2.2 + verified runtime execution.
  - **PARTIAL / SCAFFOLDED (DoD Incomplete)**: `7` tasks have partial artifacts present in the extracted repo:
    - `T01` (Infra compose exists, but missing `shared-kernel` and app services; Docker daemon offline)
    - `T02` (SQL init script exists, but uses 11 DBs instead of 8 and gives app roles `OWNER` rights)
    - `T05` (React/Vite/Tailwind/TS/Router/TanStack Query exist, but `shadcn/ui` primitives, ESLint config, and 12 feature modules are missing)
    - `T19` (Only `CatalogUnit` subset exists on wrong route `/procurement/units` and table `catalog_units`)
    - `T38` (Only RabbitMQ DLQ topology + `processed_events` skeleton; no Kafka->Email/In-app pipeline or `API-NOTI-*`)
    - `T64` (Per-service basic Dockerfiles exist, but single-stage, no `-XX:MaxRAMPercentage`, not wired into `docker-compose.yml`)
    - `T66` (`.env.example`, `README.md`, and minimal OpenAPI exist, but not MVP-complete)
  - **MISSING**: `59 / 66` tasks have no meaningful implementation yet.

---

## 2. Specific Gaps & Misalignments Between Excel Tasks and SRS v2.2

### 2.1. Route, Endpoint, and Table Naming Drifts (Excel vs SRS v2.2)

Implementing Excel text literally without reconciling against SRS v2.2 will break OpenAPI 3.1 / Appendix F & G compliance:

| Task ID | Excel Text | Authoritative SRS v2.2 Spec | Gap / Risk |
|---|---|---|---|
| `T06` | Gateway routes `/pr/**`, `/po/**`, `/gr/**`, `/finance/**` | Appendix G: `/purchase-requisitions/**`, `/purchase-plans/**`, `/purchase-orders/**`, `/goods-receipts/**`, `/purchase-returns/**`, `/budgets/**`, `/invoices/**`, `/payment-requests/**`, `/payments/**`, `/webhooks/**`, `/platform/**`, `/org/**`, `/supplier-portal/**`, `/buyer-suppliers/**`, `/catalog/**`, `/audit-logs/**`, `/admin/**` | Route mismatch between GW-01, Frontend, and SRS Appendix G. |
| `T09` | `/sessions/{id}/revoke` | `API-AUTH-011`: `DELETE /api/v1/auth/sessions/{id}` | HTTP method/path mismatch. |
| `T11` | `/tenants`, `/companies`, `/departments/tree`, `/employees` | `API-PLAT-001..006` (`/platform/tenants`), `API-ORG-001..006` (`/org/company`, `/org/departments/tree`, `/org/employees`) | Prefix mismatch (`/platform/*` & `/org/*`). |
| `T14` | `/suppliers/register`, `/invitations` + `/claim` | `API-AUTH-001` (`/auth/register`), `API-SUP-001` (`/supplier-portal/profile`), `API-SUP-002` (`/suppliers/invitations`), `API-SUP-003` (`/supplier-portal/invitations/accept`) | Endpoint & portal prefix mismatch. |
| `T18` | Tables `units`, `categories`, `pr_items` | `ENT-032 product_units`, `ENT-031 catalog_categories`, `ENT-039 purchase_requisition_items` | Table naming drift vs SRS 96-entity catalog. |
| `T19` | `/pr` endpoints | `API-PR-001..006`: `/api/v1/purchase-requisitions/**` | Path mismatch. |
| `T22` | `workflow_steps`, `approval_instances`, `approval_tasks` | `ENT-042 approval_steps`, `ENT-044 approval_requests`, `ENT-045 approval_assignees` (plus `ENT-041 approval_workflow_versions`, `ENT-043 approval_rules`, `ENT-047 approval_delegations`) | Table names & missing version/rule/delegation entities. |
| `T23` | `POST /approvals/tasks/{id}/decide` | `API-APR-003`: `POST /api/v1/approvals/{requestId}/actions` | Endpoint mismatch. |
| `T35` | `rfq_questions` | `ENT-052 rfq_clarifications` (plus `ENT-049 rfq_versions`) | Table naming drift & missing `rfq_versions`. |
| `T37` | `email_logs` | SRS ENT-081 `notification_templates`, ENT-082 `notifications` (`email_logs` is not in ENT-001..096) | Unspecified table `email_logs` vs missing `notification_templates`. |
| `T38` | `PATCH read-all (API-NOTI-004)` | `API-NOTI-004`: `POST /api/v1/notifications/read-all` (Appendix G p.574) | HTTP method drift (`PATCH` vs `POST`). |
| `T40` | `quotation_scores`, `award_items` | `ENT-057 quotation_evaluations`, `ENT-059 supplier_award_items` | Table naming drift. |
| `T45` | `po_items`, `po_acknowledgements` | `ENT-063 purchase_order_items` (and ack tracked via `purchase_orders` / `purchase_order_revisions`) | Table naming drift. |
| `T48` | `gr_items` | `ENT-066 goods_receipt_items` | Table naming drift. |
| `T50` | `po_finance_snapshots`, `gr_finance_snapshots`, `matchings`, `webhooks` | `ENT-093 po_match_snapshots`, `ENT-094 gr_accepted_snapshots`, `ENT-073 invoice_matchings`, `ENT-090 webhook_events` (plus `ENT-074 payment_requests`, `ENT-076 payment_allocations`) | Table naming drift & missing payment request/allocation tables. |

### 2.2. SRS v2.2 Requirements Omitted or Underspecified in `T01`–`T66`

1. **Platform Admin Mandatory MFA (`M-005`, `TC-AUTH-010`)**: SRS v2.2 requires `mfa_enabled = TRUE` (TOTP/WebAuthn) and `mfa_verified = true` JWT claim for Platform Admin. Not mentioned in `T07`, `T08`, `T09`, or `T12`.
2. **Buyer `X-Tenant-Id` Consistency Rule (`M-004`, Table 382)**: `T07` says "Strip X-Tenant-Id giả từ client", whereas SRS v2.2 specifies Buyer Portal may optionally send `X-Tenant-Id` and GW-01 must return `HTTP 403 ERR-PLAT-001` if it mismatches `JWT.tenant_id`, forbid spoofing on `/platform/**`, and never overwrite `JWT.supplier_id` on `/supplier-portal/**`, THEN strip client headers before signing `X-Internal-Context`.
3. **Purchase Planning (`MOD-08`: `ENT-036/037`, `API-PLAN-001..003`)**: Exists in SRS `SVC-03`, but Excel `Tính năng` (`F01`–`F10`) assigns `MOD-04, 06, 07` to `F04`, `MOD-10, 11, 12` to `F06`, and `MOD-14, 18, 20, 21, 22` to `F10` — leaving `MOD-08` unassigned.
4. **Document Attachment Dependency (`MOD-18` / `SVC-08` / MinIO)**: `F10` defers `MOD-18` to Phase 2, yet `T01` spins up MinIO in Week 1 and `T14`/`T15`/`T50`/`T55` involve supplier KYB and invoices. Need explicit decision on whether MVP stores metadata-only references or minimal attachment URLs without `SVC-08`.
5. **Identity/Platform/Org Tables in `T08`**: `T08` omits explicit mention of `platform_users`, `subscription_plans`, `tenant_subscriptions`, `platform_settings`, `permissions`, `role_permissions`, `integrations` (`ENT-089` needed for `T52` Webhook HMAC secrets!).
6. **Git Auto-Push in `T66`**: `T66` mentions `push sạch lên github.com/Maihuy211/procurement-hub`, whereas Workspace/Master Prompt governance strictly prohibits autonomous `git push`.

---

## 3. Dependency Graph Observations (`T01`–`T66`)

- **Critical Path Bottlenecks**:
  - `T01` (Infra + Build Repair) & `T02` (DB Init) & `T03`/`T04` (`shared-kernel`) block ALL backend service tasks (`T06`–`T53`).
  - `T06`–`T09`, `T11` (`GW-01` + `SVC-01` Auth/Org/Signed Context) block ALL authenticated Frontend (`T10`–`T58`) and Downstream Service security enforcement.
  - `T16`–`T17` (`SVC-07` Budget `RESERVE/COMMIT/RELEASE`) block `T21` (`SAGA-01`) and `T46` (`SAGA-02`).
  - `T22`–`T23` (`SVC-04` Approval) block `T27` (Compensation) and `T32`/`T34` (Milestone 1 E2E).
- **Missing Explicit Prerequisites in Current Source**:
  - Fixing Windows `gradlew.bat` Unicode issue, stripping RAR `ReadOnly`/stale `.gradle` caches, and starting Docker Desktop are **pre-T01 base repairs** required before any task can verify build/integration tests.
