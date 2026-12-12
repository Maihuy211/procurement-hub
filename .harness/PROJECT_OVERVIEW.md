# PROJECT_OVERVIEW.md — Procurement Hub Enterprise Context

- **Product**: Procurement Hub — Intelligent Procurement Management System (Enterprise Multi-Tenant B2B SaaS)
- **SRS Authority**: `../Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004`, Version `2.2`, Baseline `11/12/2026 04:19 ICT`, `687` pages, `15` chapters, `14` appendices)
- **Excel Master Plan**: `../Procurement_Hub_Project_Plan.xlsx` (`9` sheets, `2`-week sprint / `140` estimated hours, `66` official tasks `T01`–`T66` across `F01`–`F09` MVP; `F10` Phase 2 Backlog)

---

## 1. MVP (`F01`–`F09`) vs Phase 2 (`F10`)

| Feature ID | Scope Description | Sprint Window | Owner Modules / Services |
|---|---|---|---|
| `F01` | Infrastructure Docker, DB per Service & Dual Messaging (Kafka + RabbitMQ) | Week 1 | `MOD-23`, `:shared-kernel`, Infra |
| `F02` | `GW-01` API Gateway & `SVC-01` Identity-Org (incl. Platform Admin MFA per `DEC-005`) | Week 1 | `MOD-01, 02, 03` (`GW-01`, `SVC-01`) |
| `F03` | Supplier Management, Portal Members & Independent `BuyerSupplier` (`SVC-02`) | Week 1 | `MOD-05` (`SVC-02`) |
| `F04` | Catalog, Purchase Requisition & Budget Reservation (`SAGA-01`) | Week 1 | `MOD-04, 06, 07` (`SVC-03`, `SVC-07`) |
| `F05` | Multi-Level Approval Workflow via Kafka Outbox (`SVC-04`) | Week 1 | `MOD-09` (`SVC-04`) |
| `F06` | RFQ, Supplier Quotation Portal, Weighted Evaluation & Award | Week 2 | `MOD-10, 11, 12, 19` (`SVC-03`, `SVC-09`) |
| `F07` | Purchase Order, `SAGA-02` + Compensation & Warehouse QC (`CHK_QC_SUM_QTY`) | Week 2 | `MOD-13, 15` (`SVC-05`, `SVC-06`) |
| `F08` | Invoice, 3-Way Matching (`SM-08`), Idempotent Payment & Audit Log (`MOD-23`) | Week 2 | `MOD-16, 17, 23` (`SVC-07`, `SVC-01`) |
| `F09` | React Buyer/Supplier Portal UI, Security QA (`SEC-001..022`) & Demo Delivery | Week 1–2 | Frontend SPA, Security QA, Docs |
| **`F10` (Deferred)** | **Phase 2 Backlog**: `MOD-14` Contract, `MOD-18` Full Doc Mgmt (`DEC-002` allows minimal MinIO attachments only), `MOD-20` Supplier Perf, `MOD-21` Analytics, `MOD-22` AI Assistant (`SVC-11`) | *Phase 2* | *Out of MVP scope unless user unlocks* |

---

## 2. Target Architecture Stack

- **Gateway & Backend**: Java `21`, Spring Boot `3.4.1`, Spring Cloud Gateway `2024.0.0`, Gradle `9.9.3`, Flyway, ArchUnit, Clean Architecture (`domain` -> `application` -> `infrastructure` / `presentation`).
- **Frontend**: React `18.3`, TypeScript `5.6`, Vite `6`, Tailwind CSS, TanStack Query, React Hook Form, Zod, Vitest.
- **Product AI (`SVC-11`, Phase 2 `F10`)**: Python `3.12+`, FastAPI, Pydantic v2, pytest (`MockLLMProvider` baseline; isolated from `.harness/`).
- **Data & Messaging**: PostgreSQL `16` + `pgvector` (`11` Logical DBs initialized per `DEC-001`), Redis `7`, RabbitMQ `3.13`, Apache Kafka `3.8` KRaft, MinIO.
