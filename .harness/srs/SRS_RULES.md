# SRS_RULES.md — Mandatory SRS Compliance Rules (Procurement Hub)

- **Authoritative Baseline**: `../Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2, `687` pages, `VERIFIED_COMPLETE`)
- **Verified Markdown & Index**: `docs/srs/` (`docs/srs/README.md`, `docs/srs/requirement-index.json`, `docs/srs/SRS_TRACEABILITY_MATRIX.md`, `docs/srs/SRS_INTEGRITY_AUDIT.md`, `docs/srs/SRS_GAP_REGISTER.md`)
- **Resolved Conflicts & Amendments**: `docs/architecture/DECISION_LOG.md` (`DEC-001`–`DEC-007`) & `.harness/DECISION_LOG.md`

---

## 1. Mandatory Hierarchy & Authority

1. `Procurement_Hub_SRS.pdf` (v2.2) is the single highest authority for **business requirements, functional behavior, business rules (`BR-001..032`), data entities (`ENT-001..096`), public/internal APIs (`110 + 13`), error codes (`ERR-*`), concurrency guards (`CONC-001..024`), sagas (`SAGA-01..04`), and security (`SEC-001..022`)**.
2. `docs/srs/` is verified `1:1` against PDF pages `1..687` ([SRS_INTEGRITY_AUDIT.md](../../docs/srs/SRS_INTEGRITY_AUDIT.md)). If any ambiguity arises inside Markdown narrow-table wraps ([SRS_GAP_REGISTER.md](../../docs/srs/SRS_GAP_REGISTER.md)), check `Procurement_Hub_SRS.pdf` at the cited `<!-- pdf-page: N -->` marker.

## 2. Hard Prohibitions (`Never Allowed Without Human Approval`)

AI Coding Agents MUST NEVER:
- Invent business requirements, new endpoints, new DB tables/columns, or invent Requirement IDs.
- Omit or weaken an SRS mandatory control (such as Platform Admin MFA `DEC-005`, `CHK_QC_SUM_QTY`, Tenant Isolation `SEC-006`, Supplier Confidentiality `SEC-007`, or Anti Self-Approval `ERR-APR-001`).
- Alter `BR-001..BR-032` or SRS API/Event/Error Envelopes (`Ch. 12.6`, `Ch. 12.12`).
- Treat legacy `v2.0` prototype code (e.g., `catalog_units`, `/procurement/units`) as authoritative over SRS `v2.2`.
- Promote `[PROPOSED]` or `[OPEN]` NFR SLA thresholds (Ch. 9) to signed production SLAs without benchmark sign-off (`CONF-013`).

## 3. Escalation Rule (`NEED DISCUSSION`)

Whenever an AI encounters an unclear SRS requirement, missing Excel dependency, or conflict between Excel shorthand (`CONF-008`) and SRS v2.2:
1. STOP work on the affected sub-scope.
2. Quote exact Requirement IDs, SRS chapters/pages, and Excel row details.
3. Log the options & impact analysis for human resolution.
4. Wait for the user's explicit ruling before coding.

## 4. SRS / Plan Status & Open Ambiguities (`APR-2026-008` / `APR-2026-009`)

1. **`MOD-08` Purchase Planning (`FR-PLAN-001..002`, `API-PLAN-001..003`)**: Formally deferred to `F10` (`DEC-016` / `APR-2026-008`, recorded in Excel `'Tính năng'!C11 = MOD-08,14,18,20,21,22`); all SRS `MOD-08` artifacts & traceability remain preserved in `docs/srs/`.
2. **Excel `Dependencies` (`T01`–`T66`)**: `62/66` tasks are `[VERIFIED]` in Excel `Col R`; `4` downstream tasks (`T07`, `T09`, `T14`, `T52`) remain `[NEEDS_CONFIRMATION]` pending `APR-2026-009` technical specs/CRs.
3. **`[PROPOSED]` / `[OPEN]` Metrics (`CONF-013`)**: Keep `p95`, `RPO`, `RTO`, `Graceful Shutdown 30s`, and replica sizing labeled `[PROPOSED]` pending staging benchmarks.
