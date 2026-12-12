# SRS_GAP_REGISTER.md — SRS Conversion & Specification Gap Register

- **Audit Date**: `2026-12-11`
- **Task IDs**: `UH-002`, `UH-004`
- **Authoritative Source**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004`, v2.2)

---

## 1. Conversion Issues Discovered & Disposition

| Issue ID | Location | Description | Resolution / Status |
|---|---|---|---|
| **SRS-CONV-001** | `docs/srs/indexes/requirements-index.md` (`L7, L86, L123`) | Column headers for Section 1 (`FR`), Section 2 (`BR`), and Section 3 (`UC`) were shifted/swapped relative to row cell order. | **FIXED in Stage B**: Aligned headers to exact column contents; re-verified `0` table issues. |
| **SRS-CONV-002** | `docs/srs/indexes/requirements-index.md` (`L173, L175, L186, L188, L190, L191`) | Six NFR rows (`NFR-PERF-002`, `NFR-AVAIL-001`, `NFR-AUD-001`, `NFR-ISO-001`, `NFR-DR-001`, `NFR-AI-002`) had blank fields due to PDF page-break splits inside Chapter 9. | **FIXED in Stage B**: Populated verbatim from [09-non-functional-requirements.md](./09-non-functional-requirements.md). |
| **SRS-CONV-003** | `docs/srs/09-non-functional-requirements.md` (`L198`) | Bottom of `p.252` had a non-table text echo (`Thuộc tính NFR (NFR Attribute) Đặc tả chi tiết – NFR-COMP-001`) before the full Markdown table on `p.253`. | **RECORDED (Benign)**: Preserved faithful page-by-page extraction; full `NFR-COMP-001` table is intact at `p.253` (`L206–216`). |
| **SRS-CONV-004** | Narrow PDF table columns (`appendix-k.md` `p.595`, `12-api-and-messaging.md` `p.405`, `15-security-and-deployment.md` `p.531`) | PDF narrow column wrapping produced isolated space splits inside prose/enum tokens (`TE RMINATED`, `"full Name"`, `Webh ook`, `ph_s vcXX_app`, `old_value_json/new_val ue_json`). | **RECORDED (Known Wrap Artifacts)**: Documented per Rule 5.2; canonical machine schemas belong in `contracts/` (`openapi`, `schemas/`) rather than copying wrapped prose from wide PDF tables. |
| **SRS-CONV-005** | `79 / 102` Non-SM Diagrams | Architecture, BPMN, ERD, Sequence, Use-Case, Security, and Class diagrams are raster `.jpeg` images in the source PDF. | **PRESERVED AS ASSETS**: Stored verbatim in `docs/srs/assets/` + linked in `docs/srs/diagrams/*/` without speculative AI redrawing (`23` State Machines rendered via Appendix H tables). |

---

## 2. Source-Document Internal Discrepancies & Planning Gaps (Escalated to `DECISION_LOG.md`)

| Spec Gap ID | SRS Reference | Observed Inconsistency / Gap | Cross-Reference |
|---|---|---|---|
| **SRS-SPEC-001** | `11-system-architecture-and-integration.md` (Table 373 `p.387` vs Table 380 `p.396`) | Internal RabbitMQ command exchange typo (`ex.procurement.commands` in Table 373 vs `ex.ph.commands` in Table 380 & AsyncAPI). | Resolved via **`CONF-009` / `DEC-007`**: `ex.ph.commands` is canonical. |
| **SRS-SPEC-002** | `appendix-b.md` `MOD-08` (Purchase Planning) vs Excel `Tính năng` | `MOD-08` (`FR-PLAN-001..002`, `API-PLAN-001..003`) is defined in SRS v2.2 under `SVC-03` (`F04`), yet omitted from Excel `F01..F10` feature table. | Recorded under **`CONF-010` / `DEC-001`**: deferred with `F10` unless user schedules an MVP task. |
| **SRS-SPEC-003** | Ch. 1, Ch. 9 (`NFR-PERF-001/002`, `NFR-AVAIL-001`, `NFR-REC-001`, `NFR-DR-001`), Ch. 15 | SLA targets (`p95 <= 500ms/1200ms`, `Availability >= 99.9%`, `RPO <= 15m`, `RTO <= 2h`, `Graceful Shutdown 30s`) are explicitly marked **`[PROPOSED]` / `[OPEN]`** pending Staging benchmarks. | Preserved verbatim under **`CONF-013` / `DEC-007`** (never promoted to confirmed SLAs). |
| **SRS-SPEC-004** | Ch. 11 Table 169/620 vs `15-security-and-deployment.md` (`p.524`) | Minor role naming formatting variants across SRS tables (`ph_svc_01_app` vs `ph_svc01_app` vs `ph_identity_app`). | Standardized under **`CONF-007` / `DEC-004`** (`ph_svc_XX_migrator` + `ph_svc_XX_app` + `ph_svc_11_ai_ro`). |
| **SRS-SPEC-005** | `Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần`) | Excel task backlog (`T01`–`T66`) omits a dedicated `Dependencies` column, leaving task dependencies to be mapped explicitly in `.harness/registry/requirement-task-mapping.json` with conservative status flags (`UNRESOLVED` / `VERIFIED_MAPPING`). | Tracked under `UH-010`, `UH-011`. |
