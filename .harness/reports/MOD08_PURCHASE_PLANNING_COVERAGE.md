# MOD08_PURCHASE_PLANNING_COVERAGE.md — SRS `MOD-08` Coverage & Options Analysis

- **Audit Date**: `2026-12-11T10:57:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Governance Rule (`Round 2 Sec C`)**: `MOD-08` (`Purchase Planning`) is NOT automatically deferred to `F10`. **Zero changes applied to `T18/T19` DoD and `T67` NOT created pending explicit Human Decision.**

---

## 1. SRS `MOD-08` Inventory vs Current Excel Tasks (`T18`, `T19`, `T35`, `T36`)

All `MOD-08` items belong to **`SVC-03` (`db_procurement`)** per SRS [`module-index.md`](../../docs/srs/indexes/module-index.md) (p.537):

| SRS Artifact ID | SRS Type & Spec (`PDF Page`) | `T18` (`db_procurement` P1) | `T19` (`Catalog & PR Draft`) | `T35` (`db_procurement` P2) | `T36` (`RFQ BE`) | Coverage Status | Uncovered Gap |
|---|---|---|---|---|---|---|---|
| **`ENT-036`** (`purchase_plans`) | `PurchasePlan` table (`p.305–306`, `budget_period_id`, `planned_start_date <= planned_end_date`, `DRAFT->PENDING_APPROVAL->APPROVED->IN_PROGRESS->COMPLETED`) | Not listed | — | Not listed | — | **UNCOVERED (`0%`)** | No DDL task creates `purchase_plans` |
| **`ENT-037`** (`purchase_plan_items`) | `PurchasePlanItem` table (`p.306–307`, `FK->purchase_plans.id`, `FK->purchase_requisition_items.id`, `planned_qty`, `estimated_amount`, `target_sourcing_date`) | Not listed | — | Not listed | — | **UNCOVERED (`0%`)** | No DDL task creates `purchase_plan_items` |
| **`API-PLAN-001`** (`POST /api/v1/purchase-plans`) | Create & group `APPROVED` PR items into Plan [`UC-18`, `BR-006`, `BR-014`] (`p.426–427`) | — | Not listed | — | Not listed | **UNCOVERED (`0%`)** | No BE task implements `API-PLAN-001` |
| **`API-PLAN-002`** (`POST /api/v1/purchase-plans/{planId}/submit`) | Submit Purchase Plan to Approval `ENT-044` [`UC-18`, `BR-017`] (`p.427`) | — | Not listed | — | Not listed | **UNCOVERED (`0%`)** | No BE task wires Plan approval submission (`API-INT-007`) |
| **`API-PLAN-003`** (`GET /api/v1/purchase-plans/{planId}`) | Track sourcing conversion % (`sourcedRatioPct`) into RFQ/PO [`UC-18`, `BR-001`] (`p.427–428`) | — | Not listed | — | Not listed | **UNCOVERED (`0%`)** | No BE task computes plan progress vs `T36` RFQs |
| **`FR-PLAN-001` / `FR-PLAN-002`** | Consolidate approved PRs, check budget period & approval tracking (`p.133–134`, `p.543`) | Not listed | Not listed | Not listed | RFQ reads PR directly, not Plan | **UNCOVERED (`0%`)** | No `F01–F10` Excel Feature row assigns `MOD-08` |
| **`UC-18` / `TC-PLAN-001`, `TC-PLAN-002`** | Use case (`p.556`) & functional/negative date-range tests (`p.659`) | — | — | — | — | **UNCOVERED (`0%`)** | No QA task covers `TC-PLAN-001/002` |

**Overall `MOD-08` Ownership Coverage in Current `T01`–`T66` Excel Plan**: **`0 / 7` artifacts covered (`100%` unmapped ownership gap)** — neither `F01`–`F09` (MVP) nor `F10` (Phase 2 Backlog) mentions `MOD-08`.

---

## 2. Three Controlled Options for Human Approval (Do NOT Auto-Apply)

| Option | Target Tasks / Action | Impact on Existing `T01`–`T66` | Pros / Risks |
|---|---|---|---|
| **Option 1 (Recommended if `MOD-08` stays in MVP P2P)**: Propose new Change Request task **`T67`** (`CR-TASK-ADD` in W2 depending on `T18, T21, T23`, upstream of `T36` / `T61`) | Creates Flyway `purchase_plans` & `purchase_plan_items` + `API-PLAN-001..003` + `TC-PLAN-001/002`, keeping `T18`/`T19` hour budgets clean | Adds `+1` CR row (`T67`) with new hours (~4-6h) without inflating Week-1 `T18/T19` | Cleanest separation of scope & metrics; requires explicit CR approval before creating `T67` |
| **Option 2**: Split `MOD-08` into existing **`T18` (`ENT-036/037`)** + **`T19`/`T36` (`API-PLAN-001..003`)** via `CR-TASK-EDIT` | Expands `T18` + `T19` DoD & hours; adds Plan sourcing link into `T36` | Directly alters original `T18/T19/T36` DoD & `140h` MVP baseline | Avoids adding `T67` ID, but increases Week-1 workload risk on `T18/T19` |
| **Option 3**: Formal Human Architecture Decision deferring `MOD-08` (`FR-PLAN-001/002`, `API-PLAN-001..003`) cleanly into Phase 2 (`F10`) | Leaves `T18/T19/T35/T36` focused strictly on Catalog -> PR (`SAGA-01`) -> RFQ | Removes `[NEEDS_CONFIRMATION]` on `T18` & `T19` immediately; `RFQs` launch strictly from `APPROVED` PRs per current `T36` DoD | Zero schedule slip in 2-week MVP, while preserving SRS `MOD-08` cleanly in `DECISION_LOG.md` & `F10` |
