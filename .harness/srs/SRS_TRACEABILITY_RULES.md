# SRS_TRACEABILITY_RULES.md — Mandatory SRS Traceability Standard

- **Primary Index**: [docs/srs/requirement-index.json](../../docs/srs/requirement-index.json) (`712` indexed SRS artifacts)
- **End-to-End Matrix**: [docs/srs/SRS_TRACEABILITY_MATRIX.md](../../docs/srs/SRS_TRACEABILITY_MATRIX.md)
- **Task-to-SRS Mapping Reference**: `.harness/registry/requirement-task-mapping.json` & Column `P: SRS Reference` in `../Procurement_Hub_Project_Plan.xlsx`

---

## 1. Required Traceability Chain Per Task

Before starting any task in `Procurement_Hub_Project_Plan.xlsx`, the AI Coding Agent MUST trace and verify every applicable link:

| Traceability Link | Mandatory Fields to Inspect | Authoritative Lookup Target |
|---|---|---|
| 1. **Requirement ID** | `MOD-*`, `FR-*`, `BR-*`, `UC-*`, `NFR-*`, `CONC-*`, `SAGA-*`, `SEC-*` | `docs/srs/requirement-index.json` / `docs/srs/indexes/requirements-index.md` |
| 2. **SRS Chapter & Page** | Chapter/Section + exact `pdf_page` number (`1..687`) | `docs/srs/01..15` & `appendices/appendix-a..n.md` |
| 3. **Business Description & Acceptance** | Exact functional description, constraints & rules | `docs/srs/06-functional-requirements.md`, `appendices/appendix-d.md` |
| 4. **Module & Excel Task Link** | `MOD-01..23` + Excel Task ID + `Feature ID` (`F01..F09`) | `Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần` & `Tính năng`) |
| 5. **Database Alignment** | `ENT-001..096`, table/column types, `CHECK`/`UNIQUE` constraints | `docs/srs/10-database-design.md`, `appendices/appendix-f.md`, `appendix-k.md` |
| 6. **API & Messaging Contract** | Public `API-*` (`110`), Internal `API-INT-*` (`13`), `ERR-*` (`35`), `EventEnvelope` | `docs/srs/12-api-and-messaging.md`, `appendices/appendix-g.md`, `appendix-j.md` |
| 7. **Test Case Alignment** | Core/Concurrency `TC-*` (`115`), Security `SEC-*` (`22`) | `docs/srs/13-testing-and-acceptance.md`, `appendices/appendix-l.md` |
| 8. **Verification & Open Issues** | Observed test evidence status (`NOT_EXECUTED`/`TEST_PASSED`) + gaps | `.harness/reports/tasks/TASK-<ID>-REPORT-v<N>.md` |

## 2. How AI Agents Query SRS Without Extra Runtime Tools

Agents use standard file reading or search directly against structured Markdown/JSON:
- Search by ID inside `docs/srs/requirement-index.json` to jump straight to `markdown_file`, `markdown_heading`, `pdf_page`, `related_apis`, `related_entities`, `related_test_cases`.
- Cross-check `SRS_TRACEABILITY_MATRIX.md` for full `MOD -> FR -> UC -> BR -> ENT -> API -> TC` linkage.
- Cross-check `docs/architecture/LEGACY_TO_CANONICAL_MAPPING.md` so Excel `v2.0` shorthands (e.g., `units`, `pr_items`, `/pr`) are always implemented using canonical `v2.2` names (`product_units`, `purchase_requisition_items`, `/purchase-requisitions`).

## 3. Rules Against Fabrication

- Never invent an ID that does not appear in `docs/srs/requirement-index.json`.
- If a task in Excel is pure infrastructure/setup (e.g., `T01`, `T05`), map it transparently to applicable `NFR-*` / `SEC-*` / `MOD-*` or label non-SRS build criteria explicitly as `Excel Task DoD` without fabricating fake `FR-*` IDs.
- Mark any unclear requirement mapping as `UNVERIFIED — REQUIRES HUMAN CONFIRMATION` and escalate via `NEED DISCUSSION`.
