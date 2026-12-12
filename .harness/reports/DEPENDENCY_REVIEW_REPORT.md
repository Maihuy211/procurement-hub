# DEPENDENCY_REVIEW_REPORT.md — Post-`APR-2026-008` State & Evidence Ledger (`T01`–`T66`)

- **Updated Timestamp**: `2026-12-12T02:50:33+07:00` (`Asia/Ho_Chi_Minh`)
- **Decision Applied**: **`APR-2026-008 — CONTROLLED APPLICATION OF FINAL DEPENDENCY DECISIONS`** (`DEC-013..018`)
- **Exact Cell Diff (`24` Cells Modified)**: [`DEPENDENCY_BEFORE_AFTER_FINAL.md`](./DEPENDENCY_BEFORE_AFTER_FINAL.md)
- **Complete Governance Report**: [`FINAL_DECISION_APPLICATION_REPORT.md`](./FINAL_DECISION_APPLICATION_REPORT.md)
- **Strict Non-Execution Gate**: **`T01`–`T66` remain `0 / 66` `NOT_STARTED`**. Zero product code, MinIO code, DB migration, Docker, commit, merge, or push performed; `T67` NOT created; `140h` (`70h + 70h`) unchanged.

---

## 1. Executive Summary (`62 VERIFIED` vs `4 NEEDS_CONFIRMATION`)

| Category | Count | Exact Tasks | Status |
|---|---:|---|---|
| **`VERIFIED`** | **`62`** | `T01..T06, T08, T10..T13, T15..T51, T53..T66` | Verified directly against SRS v2.2 contracts, `APR-2026-004`/`005`/`008` rulings, and codebase inspection. **`T18` and `T19` newly verified via `MOD-08` Option 3 `F10` deferral.** |
| **`NEEDS_CONFIRMATION`** | **`4`** | **`T07, T09, T14, T52`** | Ownership settled cleanly, while unresolved technical specs (`INSUF-01..03`), `DEC-002` MinIO task CR (`CR-PROP-003`), & proposed `API-INT-014`/`API-AUD-003` CR (`CR-PROP-005`) intentionally stay explicit `[NEEDS_CONFIRMATION]`. |

---

## 2. Section-by-Section Verified Outcomes (`APR-2026-008` Sec 1–6)

1. **Sec 1 — Auth Contract Ownership (`T08`, `T09`, `T11`, `T07`)**:
   - Applied approved ownership: `T08` (`ENT-001 mfa_enabled=TRUE` CHECK), `T09` (Redis `auth_version`, `API-AUTH-003`, `API-INT-003`), `T11` (`API-AUTH-009/014` role-change `auth_version` updates; `API-INT-003` removed -> `T09`), `T07` (Gateway fail-closed `API-INT-003` consumer + `mfa_verified=true` guard).
   - Retained `[NEEDS_CONFIRMATION]` on `T07` & `T09` without inventing Redis numeric TTL, encoding, eviction, `SET/DEL` timing, `ENT-001` TOTP/revocation column, or Gateway Service Token schema (`INSUFFICIENT_EVIDENCE`).
2. **Sec 2 — `API-INT-001` (`T09`, `T14`)**:
   - Assigned `API-INT-001` (`SUPPLIER_USER` provisioning) contract & impl to **`T09`**.
   - Removed unsupported **`T11`** dependency from **`T14`** (proven unnecessary since `SVC-02` does not consume `API-INT-002`). Preserved `T09, T13`.
3. **Sec 3 — MinIO `DEC-002` (`shared-kernel`)**:
   - Recorded approved placement/8-point scope inside `backend/shared-kernel` (`0` code implemented yet); identified `T04` vs `CR-MINIO-01` (helper impl) & `T14/T15` `API-SUP-004` / `T19` / `T51/T55` (upload integration) as separate pending CR (`T14` retains `[NEEDS_CONFIRMATION]`).
4. **Sec 4 — `MOD-08` Option 3 (`F10` Deferral)**:
   - Updated Excel `'Tính năng'!B11:L11` (`C11 = MOD-08,14,18,20,21,22`), kept `rfqs.purchase_plan_id` nullable without FK in `T35`, transitioned **`T18 -> T02 [VERIFIED]`** and **`T19 -> T11, T18 [VERIFIED]`**, created **NO `T67`**, preserved all SRS `MOD-08` docs/index entries & `140h` (`70h+70h`, `0` overload).
5. **Sec 5 — `ENT-089` / `ENT-090` & Proposed `API-INT-014` (`T08`, `T50`, `T52`)**:
   - Separated `ENT-089` (`SVC-01 / db_identity_org` — verified into **`T08` DoD**) from `ENT-090` (`SVC-07 / db_finance` `T50/T52`); prohibited Cross-DB SQL. Documented **`API-INT-014`** (`verify-webhook-hmac` inside `SVC-01`, 6 mandatory security specs, zero secret leakage) strictly as **PROPOSED CR**, keeping **`T52`** at `[NEEDS_CONFIRMATION]`.
6. **Sec 6 — `BR-032` Budget Audit (`CR-PROP-006`)**:
   - Preserved `T28` & `T53` untouched; documented separate **`PENDING`** CR (`CR-PROP-006`) defining `SVC-07` producer, `db_finance.outbox_events`, `EventEnvelope "1.0"`, `SVC-01 T53` consumer, & per-tenant Kafka ordering.

---

## 3. Remaining Open Items (`4` `[NEEDS_CONFIRMATION]` Tasks + Pending CRs)

- Full actionable checklist in [`../approval/PENDING_APPROVAL.md`](../approval/PENDING_APPROVAL.md) (`T07/T09` Redis/Gateway Service Token/`ENT-001`, `T14` MinIO task CR + `/auth/register` parity, `T52` `API-AUD-003`/`API-INT-014` CR, `SVC-07 BR-032` Audit CR, and `T01` unlock authorization).
