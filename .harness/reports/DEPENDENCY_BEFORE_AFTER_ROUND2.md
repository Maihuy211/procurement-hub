# DEPENDENCY_BEFORE_AFTER_ROUND2.md — Exact Round 2 Excel Diff Report

- **Generated Timestamp**: `2026-12-11T10:57:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Workbook**: [`Procurement_Hub_Project_Plan.xlsx`](../../../Procurement_Hub_Project_Plan.xlsx)
- **Pre-Round-2 Backup**: [`Procurement_Hub_Project_Plan.pre-round2-dep-backup.xlsx`](../backups/Procurement_Hub_Project_Plan.pre-round2-dep-backup.xlsx)
- **Summary**: `11` Column `R` changes + `1` Column `F` DoD fix (`T38 API-NOTI-004`) | **`60` `VERIFIED`** | **`6` `NEEDS_CONFIRMATION`** | `0` cycles | `66/66` remain `NOT_STARTED`.

---

## 1. Column `R` (`Dependencies`) Changes (`11` Modified Rows)

| Task | Before (Round 1) | After (Round 2) | Round 2 Status | Rationale / SRS & DoD Basis |
|---|---|---|---|---|
| `T07` | `T06 [NEEDS_CONFIRMATION: Lock Redis user:auth_ver & API-INT-003 contract w/ SVC-01 T09/T11]` | `T06, T09 [NEEDS_CONFIRMATION: Consumer GW-01 awaits locked Redis user:auth_ver spec & API-INT-003 contract parity; API-INT-003 currently in T11 DoD]` | `NEEDS_CONFIRMATION` | Sec A: Adopted T06, T08 -> T09 -> T07 target flow, kept NEEDS_CONFIRMATION because T09 DoD omits Redis TTL/invalidation/cache-miss & API-INT-003 (named on T11) |
| `T09` | `T07, T08 [NEEDS_CONFIRMATION: Redis auth_version schema & DEC-005 MFA / T07-T09 integration order]` | `T06, T08 [NEEDS_CONFIRMATION: Define Redis user:auth_ver schema/TTL/miss, DEC-005 MFA claims, & confirm API-INT-003 producer T09 vs T11]` | `NEEDS_CONFIRMATION` | Sec A: Ordered after T06 & T08 (removed T07 cycle), kept NEEDS_CONFIRMATION because T08/T09 DoDs lack Redis key spec, API-INT-003 ownership, & DEC-005 MFA schema |
| `T10` | `T05, T09 [VERIFIED]` | `T05, T07 [VERIFIED]` | `VERIFIED` | Sec A adjustment: Under T06, T08 -> T09 -> T07 flow, React Auth Shell calls /auth/* through GW-01 filter (T07 -> brings T09); 0 cycle |
| `T11` | `T09 [VERIFIED]` | `T07 [VERIFIED]` | `VERIFIED` | Sec A adjustment: SVC-01 Org/RBAC + API-INT-002/003 runs after T07 (T07 already implies T09 -> T08, T06); 0 cycle & 0 redundant edges |
| `T14` | `T09, T11, T13 [NEEDS_CONFIRMATION: Verify API-INT-001 owner T09 vs T11, DEC-002 MinIO & Outbox scope]` | `T09, T11, T13 [NEEDS_CONFIRMATION: Assign API-INT-001 producer T09 vs T11 in SVC-01; T04 Outbox excluded; confirm shared-kernel DEC-002 MinIO helper]` | `NEEDS_CONFIRMATION` | Sec B: Verified SVC-01 owns API-INT-001 (SRS Table 639), neither T09/T11 DoD claims it; T13/T14 DoDs have no Outbox so T04 excluded |
| `T28` | `T04, T11, T14, T21, T23 [NEEDS_CONFIRMATION: Verify Budget (T17) audit event inclusion vs W2]` | `T04, T11, T14, T21, T23 [VERIFIED]` | `VERIFIED` | Sec D: Current T28 DoD kept unchanged (Auth, Role, BuyerSupplier, PR, Approval); T17 not added (advisory BR-032 Budget audit note logged separately) |
| `T30` | `T01, T06, T09 [NEEDS_CONFIRMATION: Confirm whether Actuator/healthcheck checks wait for T14/T17/T21/T23 or run on W1 service bases]` | `T01, T06, T09 [VERIFIED: Stage 1 shared Observability base; Stage 2 full W1 integration checks T14/T17/T21/T23 before T34]` | `VERIFIED` | Sec E: Staged W1 Observability starts on T01/T06/T09 foundation without waiting for T14..T23; full W1 closure remains gated ahead of T34 |
| `T38` | `T04, T23, T36, T37 [NEEDS_CONFIRMATION: Align Excel PATCH vs SRS POST API-NOTI-004 read-all]` | `T04, T23, T36, T37 [VERIFIED]` | `VERIFIED` | Sec F: Human accepted fixing Excel T38 DoD from PATCH read-all to SRS API-NOTI-004 POST /api/v1/notifications/read-all |
| `T52` | `T17, T51 [NEEDS_CONFIRMATION: Verify ENT-089 integrations webhook secret ownership T08 vs T50]` | `T17, T51 [NEEDS_CONFIRMATION: ENT-089 integrations belongs to SVC-01 db_identity_org; gap in T08/T11/T53 & missing internal secret lookup for SVC-07 T52]` | `NEEDS_CONFIRMATION` | Sec G: Separated ENT-089 (SVC-01) from ENT-090 webhook_events (SVC-07 T50); awaiting CR assigning ENT-089 & secret-access contract |
| `T59` | `T38, T47, T49, T52, T53 [NEEDS_CONFIRMATION: Confirm MVP 9-service target scope GW-01 + SVC-01..07,09 per DEC-001]` | `T38, T47, T49, T52, T53 [VERIFIED]` | `VERIFIED` | Sec H: Human approved SEC-006/007/021 across all 9 MVP services (GW-01, SVC-01..07, SVC-09) per SEC_T59_APPLICABILITY_MATRIX.md |
| `T64` | `T62, T63 [NEEDS_CONFIRMATION: Confirm packaging waits on T62/T63 or also gates on T59/T60]` | `T62, T63 [VERIFIED]` | `VERIFIED` | Sec I: Approved running T64 Docker packaging after T62/T63 artifacts in parallel with T59/T60 QA; final gate remains on T65 |

---

## 2. Accepted Column `F` (`DoD`) Fix (`1` Row — Sec F)

| Task | Column | Before | After | Grounded Authority |
|---|---|---|---|---|
| `T38` | `F (DoD)` | `Consume RFQPublished/ApprovalCompleted/POIssued đẩy q.notifications.email retry Exponential Backoff 3 lần -> dlq.notifications.email; PATCH read-all (API-NOTI-004).` | `Consume RFQPublished/ApprovalCompleted/POIssued đẩy q.notifications.email retry Exponential Backoff 3 lần -> dlq.notifications.email; POST /api/v1/notifications/read-all (API-NOTI-004).` | Human Decision Round 2 Sec F + SRS `API-NOTI-004` (`docs/srs/12-api-and-messaging.md:2481-2504`, `appendix-g.md:160`) |

---

## 3. Remaining Unconfirmed Tasks (`6 / 66` Kept `[NEEDS_CONFIRMATION]` per Sec J.5)

- Tasks: `T07, T09, T14, T18, T19, T52` *(plus non-blocking `BR-032` Budget audit advisory documented separately for `T28` -> see [`DEPENDENCY_REVIEW_REPORT.md`](./DEPENDENCY_REVIEW_REPORT.md))*.
