# TASK_DEPENDENCY_RULES.md — Dependency Checking & Confirmation Protocol

---

## 1. Core Rules

1. **Mandatory Prerequisite Check**: Before starting any task `T_k`, AI MUST read Excel Column `R` (`Dependencies`) and confirm every prerequisite `T_p` is in `APPROVED` (`AA = ACCEPT`, `H = Hoàn thành`).
2. **Never Bypass Unconfirmed Dependencies**: If Column `R` contains `[NEEDS_CONFIRMATION]` or `UNRESOLVED`, AI MUST NOT assume the task is safe to start autonomously. AI presents the proposed dependency chain to the user and waits for confirmation.
3. **Database & Contract Gates Precedence**: No backend feature task requiring database migrations or API contracts may start implementation before:
   - Its referenced `ENT-*` / schema design passes `.harness/WORKFLOW.md` Database Design Gate (`8.1`).
   - Its referenced `API-*` / event schema passes `.harness/WORKFLOW.md` API Design Gate (`8.2`).
4. **Architectural Foundation Dependencies**:
   - No domain service migration or business endpoint task may run ahead of infrastructure database/broker provisioning (`T01`–`T02`) and `:shared-kernel` contract alignment (`T03`–`T04`).
   - No downstream authenticated service task may bypass Gateway + Identity-Org context signing (`T06`–`T12`).
5. **Cross-Task Impact Guard**: If fixing a bug in task `T_k` requires changing an API, schema, or rule delivered in an already `APPROVED` task `T_a`, AI MUST STOP and open a Change Request in `.harness/change-management/` rather than silently altering `T_a`.

---

## 2. Excel Dependency Registry Status (`APR-2026-008`)

- The original `Procurement_Hub_Project_Plan.xlsx` (`Task theo tuần` columns `A`–`M`) had **no Dependencies column**.
- Column `R` (`Dependencies`) was added under `DEC-008` and audited across Round 1, Round 2, and `APR-2026-008`: **`62/66` tasks are `[VERIFIED]`** (acyclic DAG, `0` cycles) and **`4` downstream tasks (`T07`, `T09`, `T14`, `T52`) remain `[NEEDS_CONFIRMATION]`** under `APR-2026-009`.
- **`T01` Gate**: `T01` (`Col R = None [VERIFIED]`) is **`UNLOCKED`** in `Col AD` (`READY_FOR_T01_EXECUTION`, status `NOT_STARTED`), while `T02`–`T66` remain **`LOCKED`** in `Col AD`.
