# DEPENDENCY_BEFORE_AFTER_ROUND1.md — Exact Excel Column `R` Diff (`T01`–`T66`)

- **Generated Timestamp**: `2026-12-11T10:50:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Workbook**: [`Procurement_Hub_Project_Plan.xlsx`](../../../Procurement_Hub_Project_Plan.xlsx) (`Task theo tuần` Column `R`)
- **Pre-Round-1 Backup**: [`Procurement_Hub_Project_Plan.pre-round1-dep-backup.xlsx`](../backups/Procurement_Hub_Project_Plan.pre-round1-dep-backup.xlsx)
- **Summary**: `66` rows updated in Column `R` | **`55` `VERIFIED`** | **`11` `NEEDS_CONFIRMATION`** | `0` business tasks started (`66/66` remain `NOT_STARTED`).

---

## Complete Before -> After Table (`T01`–`T66`)

| Task | Before (Round 0) | After (Round 1 Applied) | Status | Verified Rationale / Open Question |
|---|---|---|---|---|
| `T01` | `None [NEEDS_CONFIRMATION]` | `None [VERIFIED]` | `VERIFIED` | Root Monorepo & Docker Compose Infra (Postgres/Redis/RabbitMQ/Kafka/MinIO) |
| `T02` | `T01 [NEEDS_CONFIRMATION]` | `T01 [VERIFIED]` | `VERIFIED` | Postgres 16 container in T01 required to run 11-DB & role init SQL (DEC-001) |
| `T03` | `T01 [NEEDS_CONFIRMATION]` | `T01 [VERIFIED]` | `VERIFIED` | Ruling B.1: :shared-kernel Auth/Error requires backend/ build-logic & module layout from T01 |
| `T04` | `T01 [NEEDS_CONFIRMATION]` | `T01 [VERIFIED]` | `VERIFIED` | Ruling B.1: :shared-kernel Outbox/Dedup requires backend/ structure & Postgres/Kafka containers from T01 |
| `T05` | `T01 [NEEDS_CONFIRMATION]` | `None [VERIFIED]` | `VERIFIED` | Ruling B.2: Parallel with T01; verified frontend/package.json & Vite/TS standalone with zero Docker/backend file overlap |
| `T06` | `T01, T03 [NEEDS_CONFIRMATION]` | `T01, T03 [VERIFIED]` | `VERIFIED` | Direct artifact use: Redis container (T01) + ErrorEnvelope/CorrelationId (T03); align Appendix G routes |
| `T07` | `T06 [NEEDS_CONFIRMATION]` | `T06 [NEEDS_CONFIRMATION: Lock Redis user:auth_ver & API-INT-003 contract w/ SVC-01 T09/T11]` | `NEEDS_CONFIRMATION` | Ruling B.3: Consumer GW-01 (T07) vs Producer SVC-01 (T09/T11); keep contract-first lock pending human sequence confirmation |
| `T08` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_identity_org Flyway DDL on DB created in T02 (include DEC-005 Admin MFA columns) |
| `T09` | `T07, T08 [NEEDS_CONFIRMATION]` | `T07, T08 [NEEDS_CONFIRMATION: Redis auth_version schema & DEC-005 MFA / T07-T09 integration order]` | `NEEDS_CONFIRMATION` | Ruling B.3: SVC-01 Auth BE writes Redis auth_version; protected /auth/me & revoke sit behind T07 filter (verify DEC-005 MFA claim) |
| `T10` | `T05, T09 [NEEDS_CONFIRMATION]` | `T05, T09 [VERIFIED]` | `VERIFIED` | React Auth Interceptor & Dual-Portal Shell builds on T05 UI scaffold & T09 Auth APIs |
| `T11` | `T07, T08, T09 [NEEDS_CONFIRMATION]` | `T09 [VERIFIED]` | `VERIFIED` | Ruling D.5: SVC-01 Org/RBAC + API-INT-002/003 runs in SVC-01 BE app (T09 already includes T07, T08) |
| `T12` | `T10, T11 [NEEDS_CONFIRMATION]` | `T10, T11 [VERIFIED]` | `VERIFIED` | React Org/RBAC Admin UI integrates T10 Auth Shell + T11 APIs (+ DEC-005 MFA Admin UI) |
| `T13` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_supplier Flyway DDL on DB created in T02 |
| `T14` | `T04, T07, T11, T13 [NEEDS_CONFIRMATION]` | `T09, T11, T13 [NEEDS_CONFIRMATION: Verify API-INT-001 owner T09 vs T11, DEC-002 MinIO & Outbox scope]` | `NEEDS_CONFIRMATION` | Ruling B.4 & B.1: Consumes API-INT-001 (SVC-01 T09 Auth/Users identity vs T11 Org) + T11 Buyer scope + T13 DDL; pruned ungrounded T04 & transitive T07 |
| `T15` | `T10, T14 [NEEDS_CONFIRMATION]` | `T10, T14 [VERIFIED]` | `VERIFIED` | React Supplier Portal UI integrates T10 Shell + T14 Supplier BE (+ DEC-002 KYB upload) |
| `T16` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_finance P1 Budget DDL on DB created in T02 |
| `T17` | `T04, T07, T11, T16 [NEEDS_CONFIRMATION]` | `T11, T16 [VERIFIED]` | `VERIFIED` | Ruling B.1 & D.5: SVC-07 Budget BE uses API-INT-002 Org/Dept scope (T11, brings T07) + T16 DDL; sync REST/API-INT-010 has no Outbox publish in T17 DoD |
| `T18` | `T02 [NEEDS_CONFIRMATION]` | `T02 [NEEDS_CONFIRMATION: Confirm MOD-08 Purchase Planning MVP inclusion vs F10 deferral]` | `NEEDS_CONFIRMATION` | db_procurement P1 DDL on T02 DB; Sec C: confirm MOD-08 (ENT-036/037) placement in P2P flow |
| `T19` | `T04, T07, T11, T18 [NEEDS_CONFIRMATION]` | `T11, T18 [NEEDS_CONFIRMATION: Confirm MOD-08 API-PLAN-001..003 handling in SVC-03 P2P flow]` | `NEEDS_CONFIRMATION` | Ruling B.1 & D.5: SVC-03 Catalog & PR Draft uses T11 Org/Dept + T18 DDL (pruned ungrounded T04 & transitive T07); pending MOD-08 ruling |
| `T20` | `T10, T17, T19 [NEEDS_CONFIRMATION]` | `T10, T17, T19 [VERIFIED]` | `VERIFIED` | React Budget & Catalog UI integrates T10 Shell + T17 Budgets + T19 Catalog |
| `T21` | `T04, T17, T19 [NEEDS_CONFIRMATION]` | `T04, T17, T19 [VERIFIED]` | `VERIFIED` | Direct artifact use: T04 Outbox PRSubmitted / Dedup ApprovalCompleted + T17 API-INT-010 RESERVE/RELEASE + T19 PR draft |
| `T22` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_approval DDL on DB created in T02 |
| `T23` | `T04, T11, T21, T22 [NEEDS_CONFIRMATION]` | `T04, T11, T21, T22 [VERIFIED]` | `VERIFIED` | Direct cross-service use: SVC-04 consumes PRSubmitted (T21) via T04 Dedup, checks Dept/RBAC API-INT-002 (T11), writes db_approval (T22) |
| `T24` | `T10, T21 [NEEDS_CONFIRMATION]` | `T10, T21 [VERIFIED]` | `VERIFIED` | React PR UI integrates T10 Shell + T21 PR Draft/Submit/Cancel endpoints |
| `T25` | `T10, T23 [NEEDS_CONFIRMATION]` | `T10, T23 [VERIFIED]` | `VERIFIED` | React Approval Inbox UI integrates T10 Shell + T23 Approval APIs |
| `T26` | `T12, T15, T20, T24, T25 [NEEDS_CONFIRMATION]` | `T12, T15, T20, T24, T25 [VERIFIED]` | `VERIFIED` | UI Pagination, Loading/Empty/Error & Responsive polish across all 5 Week-1 UI portals |
| `T27` | `T17, T21, T23 [NEEDS_CONFIRMATION]` | `T23 [VERIFIED]` | `VERIFIED` | Ruling D.5: End-to-end Reject->Release compensation builds directly on Approval (T23 -> brings T21 & T17) |
| `T28` | `T04, T11, T21, T23 [NEEDS_CONFIRMATION]` | `T04, T11, T14, T21, T23 [NEEDS_CONFIRMATION: Verify Budget (T17) audit event inclusion vs W2]` | `NEEDS_CONFIRMATION` | Ruling B.5: Added T14 (BuyerSupplier explicitly in T28 DoD); excluded T17 because Budget is absent from T28 DoD verbatim text |
| `T29` | `T08, T13, T16, T18, T22 [NEEDS_CONFIRMATION]` | `T08, T13, T16, T18, T22 [VERIFIED]` | `VERIFIED` | PostgreSQL 8-step DB audit explicitly reviews all 5 Week-1 schemas |
| `T30` | `T01, T06, T09 [NEEDS_CONFIRMATION]` | `T01, T06, T09 [NEEDS_CONFIRMATION: Confirm whether Actuator/healthcheck checks wait for T14/T17/T21/T23 or run on W1 service bases]` | `NEEDS_CONFIRMATION` | Ruling B.6: Scoped strictly to structured JSON logging, trace context, Actuator /health /prometheus & Docker healthcheck |
| `T31` | `T07, T09, T11, T14 [NEEDS_CONFIRMATION]` | `T09, T14 [VERIFIED]` | `VERIFIED` | Ruling D.5: Automated Auth Refresh Reuse (T09) & BuyerSupplier SUSPENDED isolation (T14 -> implies T07, T11) |
| `T32` | `T21, T23, T27 [NEEDS_CONFIRMATION]` | `T27 [VERIFIED]` | `VERIFIED` | Ruling D.5: Distributed SAGA-01 & Idempotency tests TC-DIST-004/PRSubmitted/ERR-APR-001 (T27 implies T21, T23) |
| `T33` | `T08, T13, T16, T18, T22, T29 [NEEDS_CONFIRMATION]` | `T29 [VERIFIED]` | `VERIFIED` | Ruling D.5: Week-1 Seed Data script executes after T29 DB discipline audit passes (T29 enforces T08..T22) |
| `T34` | `T26, T28, T30, T31, T32, T33 [NEEDS_CONFIRMATION]` | `T26, T28, T30, T31, T32, T33 [VERIFIED]` | `VERIFIED` | Week-1 E2E Browser Milestone 1 integrates W1 UI, Audit, Obs, Security/Saga tests, and Seed |
| `T35` | `T18 [NEEDS_CONFIRMATION]` | `T18 [VERIFIED]` | `VERIFIED` | db_procurement P2 (RFQs & Quotations) extends T18 PR schema locally |
| `T36` | `T04, T14, T19, T35 [NEEDS_CONFIRMATION]` | `T04, T14, T19, T21, T23, T35 [VERIFIED]` | `VERIFIED` | Sec A ACCEPTED fix: Added T21 & T23 (PR reaches APPROVED via SAGA-01 + Approval) + T04 Outbox RFQPublished + T14 API-INT-004 + T19 Catalog + T35 DDL |
| `T37` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_notification DDL on DB created in T02 |
| `T38` | `T04, T07, T36, T37 [NEEDS_CONFIRMATION]` | `T04, T23, T36, T37 [NEEDS_CONFIRMATION: Align Excel PATCH vs SRS POST API-NOTI-004 read-all]` | `NEEDS_CONFIRMATION` | Ruling B.7: Consumes W1 ApprovalCompleted (T23) + W2 RFQPublished (T36) via T04 + T37 DDL; POIssued live E2E deferred cleanly to T65 |
| `T39` | `T07, T14, T36 [NEEDS_CONFIRMATION]` | `T36 [VERIFIED]` | `VERIFIED` | Ruling D.5: SVC-03 Quotation BE operates on Published RFQs (T36 already guarantees T07 GW-01 scope & T14 BuyerSupplier check) |
| `T40` | `T35 [NEEDS_CONFIRMATION]` | `T35 [VERIFIED]` | `VERIFIED` | db_procurement P3 (Evaluation & Award) extends T35 RFQ/Quotation schema locally |
| `T41` | `T39, T40 [NEEDS_CONFIRMATION]` | `T39, T40 [VERIFIED]` | `VERIFIED` | SVC-03 Award BE evaluates T39 quotations into T40 schema & provides API-INT-005 + Outbox SupplierAwarded |
| `T42` | `T24, T36 [NEEDS_CONFIRMATION]` | `T24, T36 [VERIFIED]` | `VERIFIED` | React Buyer RFQ UI integrates Buyer PR UI flow (T24 -> T10) + RFQ BE (T36) |
| `T43` | `T15, T39 [NEEDS_CONFIRMATION]` | `T15, T39 [VERIFIED]` | `VERIFIED` | React Supplier Quote UI integrates Supplier Shell (T15 -> T10) + Quotation BE (T39) |
| `T44` | `T41, T42, T43 [NEEDS_CONFIRMATION]` | `T41, T42, T43 [VERIFIED]` | `VERIFIED` | React Evaluation & Split Award UI integrates Award BE (T41) + Buyer/Supplier RFQ views (T42, T43) |
| `T45` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_order DDL on DB created in T02 |
| `T46` | `T04, T17, T41, T45 [NEEDS_CONFIRMATION]` | `T04, T17, T41, T45 [VERIFIED]` | `VERIFIED` | Direct cross-service artifacts: SVC-05 PO Issue uses T04 Outbox POIssued + T17 API-INT-010 COMMIT/RELEASE + T41 API-INT-005 + T45 db_order DDL |
| `T47` | `T46 [NEEDS_CONFIRMATION]` | `T46 [VERIFIED]` | `VERIFIED` | SVC-05 PO Lifecycle (Ack/Reject/Revision/Cancel) extends T46 |
| `T48` | `T02 [NEEDS_CONFIRMATION]` | `T02 [VERIFIED]` | `VERIFIED` | db_warehouse DDL on DB created in T02 |
| `T49` | `T04, T46, T48 [NEEDS_CONFIRMATION]` | `T04, T46, T48 [VERIFIED]` | `VERIFIED` | Ruling B.8: SVC-06 consumes POIssued + calls API-INT-008 (T46) via T04, writes T48 DDL, and OWNS API-INT-009 for T51 |
| `T50` | `T16 [NEEDS_CONFIRMATION]` | `T16 [VERIFIED]` | `VERIFIED` | db_finance P2 (Invoices, Matchings, Payments, Webhooks) extends T16 Budget schema locally |
| `T51` | `T46, T49, T50 [NEEDS_CONFIRMATION]` | `T04, T07, T46, T49, T50 [VERIFIED]` | `VERIFIED` | Ruling B.8 & B.9: Explicitly cites T04 Dedup & T07 GW-01 direct usage + T46 POIssued + T49 GRAccepted/API-INT-009 + T50 DDL |
| `T52` | `T17, T51 [NEEDS_CONFIRMATION]` | `T17, T51 [NEEDS_CONFIRMATION: Verify ENT-089 integrations webhook secret ownership T08 vs T50]` | `NEEDS_CONFIRMATION` | SVC-07 Payment BE transitions T17 Budget CONSUME & processes T51 matched invoices; verify ENT-089 HMAC secret store |
| `T53` | `T08, T28 [NEEDS_CONFIRMATION]` | `T04, T08, T09, T28 [VERIFIED]` | `VERIFIED` | Ruling B.9: Explicitly cites T04 Kafka consumer + T08 audit_logs DDL + T09 SVC-01 base + T28 ph.audit.events producers (W2 full E2E in T65) |
| `T54` | `T44, T46, T47 [NEEDS_CONFIRMATION]` | `T44, T47 [VERIFIED]` | `VERIFIED` | Ruling D.5: React Buyer PO UI uses T44 Award UI + T47 PO Lifecycle BE (pruned redundant T46 implied by T47) |
| `T55` | `T15, T47, T51 [NEEDS_CONFIRMATION]` | `T15, T47, T51 [VERIFIED]` | `VERIFIED` | React Supplier PO/Invoice UI integrates T15 Shell + T47 PO Ack + T51 Invoice (+ DEC-002 upload) |
| `T56` | `T49 [NEEDS_CONFIRMATION]` | `T10, T49 [VERIFIED]` | `VERIFIED` | Sec A ACCEPTED fix: Added T10 React Shell/Auth Interceptor + T49 Warehouse BE |
| `T57` | `T51, T52 [NEEDS_CONFIRMATION]` | `T10, T51, T52 [VERIFIED]` | `VERIFIED` | Sec A ACCEPTED fix: Added T10 React Shell/Auth Interceptor + T51 Match + T52 Payment BE |
| `T58` | `T38, T53 [NEEDS_CONFIRMATION]` | `T10, T38, T53 [VERIFIED]` | `VERIFIED` | Sec A ACCEPTED fix: Added T10 Header/Shell + T38 Bell Notification BE + T53 Audit Log Viewer BE |
| `T59` | `T07, T14, T39, T53 [NEEDS_CONFIRMATION]` | `T38, T47, T49, T52, T53 [NEEDS_CONFIRMATION: Confirm MVP 9-service target scope GW-01 + SVC-01..07,09 per DEC-001]` | `NEEDS_CONFIRMATION` | Ruling B.10: Covers all 9 active MVP services (GW-01, SVC-01..07,09; excludes F10 SVC-08/10/11); leaf BE tasks cover every endpoint group |
| `T60` | `T04, T46, T49, T51, T52 [NEEDS_CONFIRMATION]` | `T46, T49, T51, T52 [VERIFIED]` | `VERIFIED` | Distributed & invariant QA (TC-DIST-001/005, TC-GR-004, TC-INV-005) directly tests SVC-03/05/06/07 |
| `T61` | `T35, T37, T40, T45, T48, T50 [NEEDS_CONFIRMATION]` | `T35, T37, T40, T45, T48, T50 [VERIFIED]` | `VERIFIED` | PostgreSQL 8-step DB audit explicitly verifies all 6 Week-2 DDL tasks |
| `T62` | `T54, T55, T56, T57, T58 [NEEDS_CONFIRMATION]` | `T26, T54, T55, T56, T57, T58 [VERIFIED]` | `VERIFIED` | Cross-Browser & Responsive UI QA spans W1 UI polish (T26) + all 5 W2 portal screens (T54..T58) |
| `T63` | `T33, T61 [NEEDS_CONFIRMATION]` | `T33, T61 [VERIFIED]` | `VERIFIED` | Full E2E Seed extends W1 Seed (T33) cleanly after W2 DB audit (T61) |
| `T64` | `T01, T61, T62, T63 [NEEDS_CONFIRMATION]` | `T62, T63 [NEEDS_CONFIRMATION: Confirm packaging waits on T62/T63 or also gates on T59/T60]` | `NEEDS_CONFIRMATION` | Ruling D.5: Multi-stage Dockerfiles & Compose bundle complete UI (T62) + Full Seed (T63 -> brings W1/W2 schemas & T01); pruned redundant T01 & T61 |
| `T65` | `T59, T60, T63, T64 [NEEDS_CONFIRMATION]` | `T38, T59, T60, T64 [VERIFIED]` | `VERIFIED` | Ruling B.7 & D.5: Full Docker E2E includes T38 POIssued->RabbitMQ Email verification + T59 Security + T60 Dist + T64 Compose (pruned T63 implied via T64) |
| `T66` | `T65 [NEEDS_CONFIRMATION]` | `T65 [VERIFIED]` | `VERIFIED` | README/OpenAPI/Postman & secret hygiene after T65 E2E pass (DEC-007 blocks remote git push) |
