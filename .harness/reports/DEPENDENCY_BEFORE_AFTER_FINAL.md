# DEPENDENCY_BEFORE_AFTER_FINAL.md — Exact Final (`APR-2026-008`) Workbook Cell Diff

- **Generated Timestamp**: `2026-12-12T02:58:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Decision Applied**: **`APR-2026-008 — CONTROLLED APPLICATION OF FINAL DEPENDENCY DECISIONS`** (`TCH-005`)
- **Workbook**: [`Procurement_Hub_Project_Plan.xlsx`](../../../Procurement_Hub_Project_Plan.xlsx) (`post_sha256`: `90a3a2c0225b21f4d2d544b2f2819b6f1269083a53cd2860a23817f61c602048`)
- **Pre-`APR-2026-008` Backup**: [`Procurement_Hub_Project_Plan.pre-apr-008-backup.xlsx`](../backups/Procurement_Hub_Project_Plan.pre-apr-008-backup.xlsx) (`pre_sha256`: `d828196eaebb9c49b315af86915f4bb3a80d8733207eb8da2243a719ce070db5`)
- **Exact JSON Machine Diff**: [`apr008_excel_diff.json`](../backups/apr008_excel_diff.json)
- **Summary Totals**: **`25` cells modified** (`4` cells in `'Tính năng'!B11,C11,K11,L11` + `20` `CR-PROP-001..006` cells in `'Task theo tuần'` + `1` `T01` gate unlock note in `'Task theo tuần'!AB2`) | **`62 VERIFIED`** | **`4 NEEDS_CONFIRMATION`** (`T07, T09, T14, T52`) | `9` sheets | `165` formulas preserved | `W1 = 70h`, `W2 = 70h`, `Total = 140h` (`0` overload) | `0` cycles | `66 / 66` `NOT_STARTED` | `HAS_T67 = False`.

---

## 1. Sheet `'Tính năng'` — `F10` Phase 2 Backlog Update (`4` Cells — Sec 4 Option 3)

| Cell | Field | Before | After | Rationale |
|---|---|---|---|---|
| `B11` | `Tên tính năng` | `Phase 2 Backlog: Hợp đồng Khung, MinIO Doc Adv, Analytics & AI FastAPI` | `Phase 2 Backlog: Kế hoạch Mua sắm (MOD-08), Hợp đồng Khung, MinIO Doc Adv, Analytics & AI FastAPI` | Sec 4 (`CR-PROP-004` Opt 3): Explicitly name `MOD-08` in `F10` |
| `C11` | `Module / Service` | `MOD-14,18,20,21,22` | `MOD-08,14,18,20,21,22` | Sec 4 (`CR-PROP-004` Opt 3): Assign `MOD-08` formally to `F10` |
| `K11` | `Mô tả / User story` | `Mở rộng toàn diện sau mốc MVP 2 tuần theo SRS v2.2: Hợp đồng trần giá trị, MinIO Pre-signed ACL nâng cao, Dashboard Analytics & SVC-11 AI OCR/RAG.` | `Mở rộng toàn diện sau mốc MVP 2 tuần theo SRS v2.2: Kế hoạch Mua sắm (MOD-08: PurchasePlan, API-PLAN-001..003), Hợp đồng trần giá trị, MinIO Pre-signed ACL nâng cao, Dashboard Analytics & SVC-11 AI OCR/RAG.` | Sec 4: Record deferred `MOD-08` SRS entities/APIs inside `F10` backlog story |
| `L11` | `Tiêu chí nghiệm thu` | `Giữ nguyên kiến trúc sẵn sàng mở rộng (Outbox/Kafka Topics sẵn sàng); triển khai sau khi hoàn tất M01–M03.` | `Giữ nguyên kiến trúc sẵn sàng mở rộng (Outbox/Kafka Topics sẵn sàng; giữ rfqs.purchase_plan_id UUID nullable không tạo FK tới purchase_plans ở MVP); triển khai sau khi hoàn tất M01–M03.` | Sec 4: Preserve `purchase_plan_id` nullable with no dangling FK to unimplemented table in MVP |

*(Formulas `'Tính năng'!H11:J11` remain completely untouched.)*

---

## 2. Sheet `'Task theo tuần'` — Column `R` (`Dependencies`) Changes (`6` Rows)

| Task | Cell | Before (`Round 2`) | After (`APR-2026-008`) | Verdict | Rationale |
|---|---|---|---|---|---|
| `T07` | `R8` | `T06, T09 [NEEDS_CONFIRMATION: Consumer GW-01 awaits locked Redis user:auth_ver spec & API-INT-003 contract parity; API-INT-003 currently in T11 DoD]` | `T06, T09 [NEEDS_CONFIRMATION: Ownership T09->T07 & API-INT-003@T09 approved; pending Redis user:auth_ver TTL/encoding/eviction/SET-DEL & API-INT-003 Gateway Service Token schema]` | `NEEDS_CONFIRMATION` | Sec 1 & Sec 8: `API-INT-003@T09` ownership settled; retains pending technical contract confirmation without inventing Redis/Token values |
| `T09` | `R10` | `T06, T08 [NEEDS_CONFIRMATION: Define Redis user:auth_ver schema/TTL/miss, DEC-005 MFA claims, & confirm API-INT-003 producer T09 vs T11]` | `T06, T08 [NEEDS_CONFIRMATION: Ownership T08->T09 & API-INT-001/003@T09 approved; pending Redis user:auth_ver TTL/encoding/eviction/SET-DEL, ENT-001 TOTP/revocation & API-INT-003 Gateway Service Token schema]` | `NEEDS_CONFIRMATION` | Sec 1, Sec 2 & Sec 8: Ownership settled; retains pending Redis, `ENT-001`, & Gateway Service Token decisions |
| `T14` | `R15` | `T09, T11, T13 [NEEDS_CONFIRMATION: Assign API-INT-001 producer T09 vs T11 in SVC-01; T04 Outbox excluded; confirm shared-kernel DEC-002 MinIO helper]` | `T09, T13 [NEEDS_CONFIRMATION: API-INT-001 assigned to T09 & unsupported T11 removed; pending separate CR assigning DEC-002 MinIO impl/upload tasks (T04/CR-MINIO-01 + API-SUP-004) & /auth/register route alignment]` | `NEEDS_CONFIRMATION` | Sec 2 & Sec 3: Dropped unsupported `T11` (`SVC-02` does not consume `API-INT-002`; `API-INT-001` moved to `T09`); kept pending CR for MinIO tasks & route parity |
| `T18` | `R19` | `T02 [NEEDS_CONFIRMATION: Confirm MOD-08 Purchase Planning MVP inclusion vs F10 deferral]` | `T02 [VERIFIED]` | **`VERIFIED`** | Sec 4: `MOD-08` formally deferred to `F10`; verified sole prerequisite `T02` (`db_procurement` DB/roles) |
| `T19` | `R20` | `T11, T18 [NEEDS_CONFIRMATION: Confirm MOD-08 API-PLAN-001..003 handling in SVC-03 P2P flow]` | `T11, T18 [VERIFIED]` | **`VERIFIED`** | Sec 4: `MOD-08` formally deferred to `F10`; verified prerequisites `T11` (`API-INT-002`/RBAC) & `T18` (DDL) |
| `T52` | `R53` | `T17, T51 [NEEDS_CONFIRMATION: ENT-089 integrations belongs to SVC-01 db_identity_org; gap in T08/T11/T53 & missing internal secret lookup for SVC-07 T52]` | `T17, T51 [NEEDS_CONFIRMATION: ENT-089@SVC-01(T08) & ENT-090@SVC-07(T50/T52) separated and cross-DB SQL prohibited; pending separate CR approval assigning API-AUD-003 & proposed API-INT-014 HMAC verification endpoint in SVC-01]` | `NEEDS_CONFIRMATION` | Sec 5 & Sec 8: Separation & `T08` DDL applied; keeps `NEEDS_CONFIRMATION` while `API-AUD-003` & proposed `API-INT-014` remain pending CR |

*(Note: `T28` (`T04, T11, T14, T21, T23 [VERIFIED]`) and `T53` (`T04, T08, T09, T28 [VERIFIED]`) were intentionally preserved **100% unchanged** per Sec 6.)*

---

## 3. Sheet `'Task theo tuần'` — Column `F` (`DoD`) & Column `P` (`SRS Reference`) Updates (`14` Cells)

### A. Column `F` (`DoD`) — `5` Approved Updates (`T07, T08, T09, T11, T35`)

| Task | Cell | Before | After | Authority |
|---|---|---|---|---|
| `T07` | `F8` | `Xóa sạch header X-Tenant-Id/X-Internal-* giả từ client; kiểm tra claim auth_version trên Redis; ký Signed Internal Context xuống service (đáp ứng SEC-021).` | `Xóa sạch header X-Tenant-Id/X-Internal-* giả từ client; kiểm tra Redis auth_version & fallback API-INT-003 với chính sách fail-closed; bắt buộc mfa_verified=true trên /api/v1/platform/*; ký Signed Internal Context xuống service (SEC-021).` | Sec 1 (`GW-01` auth-state consumer, fail-closed, `DEC-005`) |
| `T08` | `F9` | `Tạo đủ bảng MOD-01/02/03/23 + index email, phone, tenant_id; Partial Unique (email WHERE deleted_at IS NULL); giữ audit_logs append-only.` | `Tạo đủ bảng MOD-01/02/03/23 (bao gồm ENT-001 platform_users với mfa_enabled=TRUE CHECK theo DEC-005 & ENT-089 integrations trong db_identity_org) + index email, phone, tenant_id; Partial Unique (email/integrations WHERE deleted_at IS NULL); giữ audit_logs append-only.` | Sec 1 (`ENT-001`/`mfa_enabled`) & Sec 5 (`ENT-089` DDL) |
| `T09` | `F10` | `POST /api/v1/auth/login, /refresh (token family chống replay), /logout, /sessions/{id}/revoke, GET /auth/me; tăng Redis auth_version để vô hiệu JWT ngay khi khóa.` | `POST /api/v1/auth/login (API-AUTH-003 kèm MFA Admin mfa_verified=true theo DEC-005), /refresh (token family chống replay), /logout, /sessions/{id}/revoke (API-AUTH-011), GET /auth/me; cập nhật Redis auth_version để vô hiệu JWT ngay khi khóa; triển khai API-INT-001 (SUPPLIER_USER) & API-INT-003 (GET /internal/v1/auth/state/{userId}).` | Sec 1 (`Redis auth_version`, `API-AUTH-003`, `API-INT-003`) & Sec 2 (`API-INT-001`) |
| `T11` | `F12` | `CRUD /tenants, /companies, /departments/tree, /employees, /roles; enforce Actor-Scope (TENANT/DEPARTMENT/SELF/SUPPLIER_SELF) & API-INT-002/003.` | `CRUD /api/v1/platform/**, /api/v1/org/** (/departments/tree, /employees), /roles; enforce Actor-Scope (TENANT/DEPARTMENT/SELF/SUPPLIER_SELF), API-INT-002 & API-AUTH-009/014 tăng auth_version + invalidate cache khi đổi role (API-INT-003 đã chuyển sang T09 theo APR-2026-008).` | Sec 1 (`API-AUTH-009/014`, role-change `auth_version`, move `API-INT-003` -> `T09`) |
| `T35` | `F36` | `Lưu submission_deadline, UNIQUE(rfq_id, supplier_id, version_no) trên quotation_versions, index tenant_id & supplier_id phục vụ cách ly truy vấn.` | `Lưu submission_deadline, UNIQUE(rfq_id, supplier_id, version_no) trên quotation_versions, index tenant_id & supplier_id phục vụ cách ly truy vấn; giữ cột purchase_plan_id NULLABLE (chưa tạo FK tới purchase_plans ở MVP do MOD-08 hoãn sang F10).` | Sec 4 (`purchase_plan_id` nullable without dangling FK) |

### B. Column `P` (`SRS Reference`) — `9` Traceability Updates (`T07, T08, T09, T11, T14, T18, T19, T35, T52`)

- Verified exact cell-level before/after records in [`apr008_excel_diff.json`](../backups/apr008_excel_diff.json) (`P8`, `P9`, `P10`, `P12`, `P15`, `P19`, `P20`, `P36`, `P53`): each now accurately reflects SRS IDs, `APR-2026-008` decisions, and `[INSUFFICIENT_EVIDENCE]` / pending CR tags.

---

## 4. Untouched Baseline Guarantee (`APR-2026-008` Sec 7 & Sec 9)

- **Columns `A–E` (`Task ID`, `Week`, `Track`, `Service`, `Original Task Name`), `G–O` (`Deadlines`, `Trạng thái = Chưa bắt đầu`, `Priority`, `Feature`, `Hours = 140h`, `Warnings`, `Task Type`, `Phase`), `Q`, `S–AA`, `AC` (`Assigned Agent`, `Harness Status = NOT_STARTED`, `Human Decision = PENDING`, `Next Task`)**: **100% UNCHANGED** across all `66` rows `T01`–`T66`.
- **`T01` Gate Unlock Note (`'Task theo tuần'!AB2`)**: `[APR-2026-008] T01 Gate: UNLOCKED (READY_FOR_T01_EXECUTION); Status: NOT_STARTED — awaiting explicit human instruction to start T01.` (`AB3`–`AB67` unchanged).
- **`T67`**: **NOT created (`0` rows added)**.
- **Weekly Hours**: `Week 1 = 70h`, `Week 2 = 70h`, `Total = 140h` (`0` `"Quá tải"` alerts in `'Kế hoạch tuần'`).
