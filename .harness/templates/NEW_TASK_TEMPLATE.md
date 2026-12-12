# NEW_TASK_TEMPLATE.md — Change Request Entry for Adding a Task

Before inserting a new row in `../../Procurement_Hub_Project_Plan.xlsx`, complete this checklist and obtain Human Authorization (`CR-*`).

- **Change Request ID**: `CR-YYYY-NNN`
- **Proposed Task ID**: `<T67+ | HOTFIX-* | DOC-* | CHORE-*>`
- **Requested By**: `Human Project Owner`
- **Task Type**: `<Foundation | Business | Testing | Documentation | Change>`
- **Phase / Week / Feature**: `<M01..M03 / Week / F01..F09 or CR>`
- **SRS References Verified (`docs/srs/requirement-index.json`)**: `<FR-*, BR-*, ENT-*, API-* or APPROVED_HUMAN_AMENDMENT>`
- **Module**: `<MOD-* | GW-01 | INFRA>`
- **Dependencies**: `<Task IDs>`
- **Priority / Estimated Hours / Deadline**: `<P0..P2 | hours | YYYY-MM-DD>`
- **Acceptance Criteria (DoD)**:
  1. `<Criterion 1>`
  2. `<Criterion 2>`
- **Excel Impact Verified**: Backup created in `.harness/backups/` before adding row cleanly below last populated row (`H = Chưa bắt đầu`, `T = NOT_STARTED`, `AA = PENDING`, drag/extend formula `M` down accurately).
