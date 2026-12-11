# Chương 10. Mô hình dữ liệu và thiết kế cơ sở dữ liệu (Data Model and Database Design)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `260` – `375`

---

<!-- pdf-page: 260 -->
#### [Trang 260 / 687]

# CHƯƠNG 10. MÔ HÌNH DỮ LIỆU VÀ THIẾT KẾ CƠ SỞ DỮ LIỆU (DATA MODEL AND DATABASE DESIGN)

## 10.1. Tổng quan mô hình dữ liệu (Data Model Overview)

Mô hình dữ liệu của Procurement Hub tuân thủ kiến trúc Database per Service ([CONFIRMED]) trên nền tảng PostgreSQL 16 Cluster (tích hợp extension pgvector tại db_ai_vector), bao gồm 96 thực thể chuẩn hóa cao (3NF) phân tách rạch ròi vào 11 Logical Databases cô lập cùng 2 mẫu bảng hạ tầng Transactional Outbox /Processed Event (outbox_events, processed_events), minh họa qua 15 sơ đồ ERD Crow's Foot. Tuyệt đối không tạo SQL Foreign Key hay truy cập trực tiếp bảng xuyên ranh giới dịch vụ; mọi liên kết chéo dịch vụ sử dụng Logical UUID kết hợp Internal API Verify hoặc Kafka Read Projection.

## 10.2. Nguyên tắc thiết kế và kỷ luật CSDL 8 bước (Database Design Principles & 8-Step Discipline)

Mọi lược đồ bảng trong 11 cơ sở dữ liệu tuân thủ kỷ luật thiết kế 8 bước và phân quyền Database per Service:

- Bước 1–2 & 3–4 (Hiểu nghiệp vụ, Bounded Context và Phân rã quan hệ 1-1 / 1-N / N-N): Mọi bảng phản ánh đúng ranh giới nghiệp vụ Microservice (Users/Auth tại SVC-01, Catalog/PR/RFQ tại SVC-03, Order tại SVC-05, Budget/Invoice/Payment tại SVC-07). Quan hệ nhiều-nhiều bắt buộc chuẩn hóa qua bảng trung gian (user_roles, role_permissions, supplier_categories, payment_allocations).

- Bước 5–6 (Chuẩn hóa ID và Lá chắn Ràng buộc CSDL): Thay thế chuỗi tự do bằng mã/ID chuẩn hóa (tiêu biểu item_attribute_values ENT-034 sử dụng attribute_code + unit_id FK -> product_units.id).

Bảo vệ dữ liệu ở tầng PostgreSQL bằng NOT NULL, UNIQUE, 22 ràng buộc CHECK định danh rõ (CHK_* cho số lượng, thuế, chiết khấu, số dư không âm NUMERIC(19,4)), cùng SQL Foreign Key nội bộ dịch vụ dùng ON DELETE RESTRICT.

- Bước 7 (Xử lý vòng đời thực tế & Khôi phục sự cố): Phân tách 3 chính sách: Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) cho thực thể chủ (tenants, users, suppliers, buyer_suppliers, catalog_items, contracts, documents); Status-Locked cấm xóa chứng từ tài chính;

Append-Only bất biến cho sổ cái/Audit/Outbox. Giao dịch cục bộ đảm bảo Rollback an toàn khi server gián đoạn, phối hợp Transactional Outbox (ENT-091) chống mất sự kiện.

- Bước 8 (Chuẩn bị Scale 1 Triệu User & Tránh nghẽn JOIN): Bổ sung chỉ mục B-Tree cho mọi cột tìm kiếm thường xuyên (email, phone trên users, employees, supplier_contacts), sử dụng Composite Cursor Index (tenant_id, status, created_at DESC, id DESC) tránh OFFSET sâu, và sử dụng các bảng CQRS Projection (ENT-093..ENT-096) giúp tránh JOIN chéo DB hoặc JOIN phức tạp trên luồng đọc nóng.

- Tách biệt Xác thực thống nhất vs Hồ sơ Nhà cung cấp: SVC-01 Identity quản lý thống nhất đăng nhập qua users (BUYER_USER | SUPPLIER_USER) và platform_users; SVC-02 Supplier sở hữu suppliers (định danh pháp nhân chung), supplier_members (ENT-021 chỉ giữ identity_user_id logic, không giữ mật khẩu) và buyer_suppliers (trạng thái hợp tác độc lập từng Buyer).

**Bảng 169. Phân quyền sở hữu Cơ sở dữ liệu theo từng Microservice (Database per Service Ownership)**


| Service ID | Logical Database (PostgreSQL) | Least-Privilege DB Role | Modules Sở hữu | Thực thể đại diện (Entity Ownership) |
| --- | --- | --- | --- | --- |
| SVC-01 | db_identity_org (PostgreSQL 16 riêng biệt) | ph_svc_01_app | MOD-01, MOD-02, MOD-03, MOD-23 | ENT-001, ENT-002, ENT-003, ENT-004, ENT-005, ENT-006, ENT-007, ENT-008... |
| SVC-02 | db_supplier (PostgreSQL 16 riêng biệt) | ph_svc_02_app | MOD-05, MOD-20 | ENT-020, ENT-021, ENT-022, ENT-023, ENT-024, ENT-025, ENT-026, ENT-027... |

---

<!-- pdf-page: 261 -->
#### [Trang 261 / 687]


| Service ID | Logical Database (PostgreSQL) | Least-Privilege DB Role | Modules Sở hữu | Thực thể đại diện (Entity Ownership) |
| --- | --- | --- | --- | --- |
| SVC-03 | db_procurement (PostgreSQL 16 riêng biệt) | ph_svc_03_app | MOD-06, MOD-07, MOD-08, MOD-10, MOD-11, MOD-12 | ENT-031, ENT-032, ENT-033, ENT-034, ENT-035, ENT-036, ENT-037, ENT-038... |
| SVC-04 | db_approval (PostgreSQL 16 riêng biệt) | ph_svc_04_app | MOD-09 | ENT-040, ENT-041, ENT-042, ENT-043, ENT-044, ENT-045, ENT-046, ENT-047... |
| SVC-05 | db_order (PostgreSQL 16 riêng biệt) | ph_svc_05_app | MOD-13, MOD-14 | ENT-060, ENT-061, ENT-062, ENT-063, ENT-064, ENT-091, ENT-092 |
| SVC-06 | db_warehouse (PostgreSQL16 riêng biệt) | ph_svc_06_app | MOD-15 | ENT-065, ENT-066, ENT-067, ENT-068, ENT-069, ENT-070, ENT-091, ENT-092... |
| SVC-07 | db_finance (PostgreSQL 16 riêng biệt) | ph_svc_07_app | MOD-04, MOD-16, MOD-17 | ENT-016, ENT-017, ENT-018, ENT-019, ENT-071, ENT-072, ENT-073, ENT-074... |
| SVC-08 | db_document (PostgreSQL16) + MinIO Object Storage | ph_svc_08_app | MOD-18 | ENT-077, ENT-078, ENT-079, ENT-080, ENT-091, ENT-092 |
| SVC-09 | db_notification (PostgreSQL16 riêng biệt) | ph_svc_09_app | MOD-19 | ENT-081, ENT-082, ENT-092 |
| SVC-10 | db_analytics (PostgreSQL 16 CQRS Read Model) + Redis 7 Cache | ph_svc_10_app | MOD-21 | ENT-092, ENT-095 |
| SVC-11 | db_ai_vector (PostgreSQL16 + pgvector riêng biệt) | ph_svc_11_app | MOD-22 | ENT-083, ENT-084, ENT-085, ENT-086, ENT-087, ENT-091, ENT-092 |

## 10.3. ERD tổng thể (Overall Entity Relationship Diagram)

Sơ đồ ERD tổng thể thể hiện xương sống liên kết giữa 25 thực thể hạt nhân đại diện cho toàn bộ 14 nhóm miền của Procurement Hub:


![Hình 71. Sơ đồ thực thể liên kết tổng thể toàn hệ thống (Overall System ERD) [DIAG-ERD-01]](./assets/DIAG-ERD-01_fig071.jpeg)

**Hình 71. Sơ đồ thực thể liên kết tổng thể toàn hệ thống (Overall System ERD) [DIAG-ERD-01]**

---

<!-- pdf-page: 262 -->
#### [Trang 262 / 687]

## 10.4. Mô hình dữ liệu nền tảng (Platform Data Model)

Nhóm thực thể cấp nền tảng (Global/System Scope) phục vụ quản trị SaaS, gói thuê bao và cấu hình toàn cục (ENT-001, ENT-002, ENT-005), liên kết với cấu trúc Tenant tại mục 10.5:


![Hình 72. Sơ đồ ERD nhóm Nền tảng và Tenant (Platform and Tenant ERD) [DIAG-ERD-02]](./assets/DIAG-ERD-02_fig072.jpeg)

**Hình 72. Sơ đồ ERD nhóm Nền tảng và Tenant (Platform and Tenant ERD) [DIAG-ERD-02]**

### ENT-001. Thực thể PlatformUser (Entity: platform_users)

**Bảng 170. Hồ sơ thực thể ENT-001 – PlatformUser (Entity Profile: platform_users)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-001 \| PlatformUser → platform_users |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-02) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý tài khoản Quản trị viên nền tảng (Platform Admin) tách biệt hoàn toàn khỏi người dùng doanh nghiệp Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Platform (Global) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenants [1 : N via created_by] – Quản trị tạo/kích hoạt các Tenant |

---

<!-- pdf-page: 263 -->
#### [Trang 263 / 687]

**Bảng 171. Cấu trúc cột bảng `platform_users` (PlatformUser Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| email | VARCHAR(255) | UQ(UQ_PLAT_EMAIL), IDX | NOT NULL | - | Email hợp lệ, lowercase \| Email đăng nhập duy nhất toàn nền tảng |
| password_hash | VARCHAR(255) | - | NOT NULL | - | Argon2id/BCrypt hash \| Mật khẩu băm một chiều |
| full_name | VARCHAR(150) | - | NOT NULL | - | 2-150 ký tự \| Họ và tên quản trị viên |
| role_code | VARCHAR(50) | - | NOT NULL | 'PLATFORM_ADMIN' | Enum hợp lệ \| Vai trò cấp nền tảng |
| status | VARCHAR(30) | IDX | NOT NULL | 'ACTIVE' | ACTIVE\|LOCKED\|DISABLED \| Trạng thái tài khoản |
| mfa_enabled | BOOLEAN | - | NOT NULL | TRUE | = TRUE (CHECK CHK_PLAT_MFA_REQUIRED) \| Bắt buộc xác thực đa yếu tố (MUST = TRUE cho mọi Platform Admin) |
| last_login_at | TIMESTAMPTZ | - | NULL | - | UTC \| Lần đăng nhập gần nhất |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-002. Thực thể SubscriptionPlan (Entity: subscription_plans)

**Bảng 172. Hồ sơ thực thể ENT-002 – SubscriptionPlan (Entity Profile: subscription_plans)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-002 \| SubscriptionPlan → subscription_plans |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Cấu hình (Config) (ERD-02) |
| Mục đích nghiệp vụ (Business Purpose) | Định nghĩa các gói thuê bao SaaS và giới hạn tài nguyên (users, storage, AI tokens, active suppliers). |
| Sở hữu Tenant (Tenant Ownership) | Platform (Global) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenant_subscriptions [1 : N via plan_id] – Áp dụng cho nhiều hợp đồng thuê bao Tenant |

---

<!-- pdf-page: 264 -->
#### [Trang 264 / 687]

**Bảng 173. Cấu trúc cột bảng `subscription_plans` (SubscriptionPlan Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| code | VARCHAR(50) | UQ(UQ_PLAN_CODE), IDX | NOT NULL | - | Alphanumeric uppercase \| Mã gói dịch vụ duy nhất |
| name | VARCHAR(120) | - | NOT NULL | - | Not blank \| Tên gói dịch vụ |
| max_users | INTEGER | - | NOT NULL | 50 | > 0 \| Số người dùng Buyer tối đa |
| max_storage_gb | INTEGER | - | NOT NULL | 50 | > 0 \| Dung lượng lưu trữ MinIO tối đa (GB) |
| monthly_ai_token_limit | BIGINT | - | NOT NULL | 1000000 | >= 0 \| Hạn mức token AI/tháng |
| features_json | JSONB | - | NOT NULL | '{}' | JSON hợp lệ \| Cờ tính năng theo gói |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Cho phép đăng ký mới |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-003. Thực thể Tenant (Entity: tenants)

**Bảng 174. Hồ sơ thực thể ENT-003 – Tenant (Entity Profile: tenants)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-003 \| Tenant → tenants |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-02) |
| Mục đích nghiệp vụ (Business Purpose) | Đại diện cho một Tổ chức mua hàng thuê bao trên nền tảng SaaS; khóa gốc để cách ly toàn bộ dữ liệu nghiệp vụ. |
| Sở hữu Tenant (Tenant Ownership) | Platform Root Entity |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenant_subscriptions [1 : N via tenant_id] – Lịch sử gói thuê bao của Tenant; companies [1 : 1 via tenant_id] – Hồ sơ pháp nhân mua hàng tương ứng; users [1 : N via tenant_id] – Tập người dùng thuộc Tenant |

---

<!-- pdf-page: 265 -->
#### [Trang 265 / 687]

**Bảng 175. Cấu trúc cột bảng `tenants` (Tenant Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính (tenant_id toàn hệ thống) |
| tenant_code | VARCHAR(50) | UQ(UQ_TENANT_CODE), IDX | NOT NULL | - | Slug/Code duy nhất \| Mã định danh Tenant |
| name | VARCHAR(200) | IDX | NOT NULL | - | Not blank \| Tên tổ chức thuê bao |
| status | VARCHAR(30) | IDX | NOT NULL | 'PENDING_ACTIVATIO N' | PENDING_ACTIVATION \|ACTIVE\|SUSPENDED\| TERMINATED \| Trạng thái vận hành Tenant |
| isolation_mode | VARCHAR(40) | - | NOT NULL | 'DB_PER_SERVICE_TEN ANT_PREDICATE' | Enum \| Chiến lược cách ly dữ liệu theo Database per Service & Tenant Predicate |
| suspended_reason | TEXT | - | NULL | - | Bắt buộc khi SUSPENDED \| Lý do tạm ngừng |
| activated_at | TIMESTAMPTZ | - | NULL | - | UTC \| Ngày kích hoạt chính thức |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-004. Thực thể TenantSubscription (Entity: tenant_subscriptions)

**Bảng 176. Hồ sơ thực thể ENT-004 – TenantSubscription (Entity Profile: tenant_subscriptions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-004 \| TenantSubscription → tenant_subscriptions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Giao dịch (Transaction) (ERD-02) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý chu kỳ thuê bao, gia hạn gói dịch vụ và hạn mức áp dụng hiện thời cho mỗi Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenants [N : 1 via tenant_id] – Thuộc về một Tenant; subscription_plans [N : 1 via plan_id] – Tham chiếu một SubscriptionPlan |

---

<!-- pdf-page: 266 -->
#### [Trang 266 / 687]

**Bảng 177. Cấu trúc cột bảng `tenant_subscriptions` (TenantSubscription Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu thuê bao [Intra-DB SQL FK: ON DELETE RESTRICT] |
| plan_id | UUID(36) | FK->subscription_plans.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Gói dịch vụ đăng ký [Intra-DB SQLFK: ON DELETE RESTRICT] |
| start_date | DATE | IDX | NOT NULL | - | <= end_date (CHECK CHK_SUB_DATES) \| Ngày bắt đầu chu kỳ |
| end_date | DATE | IDX | NOT NULL | - | >= start_date (CHECK CHK_SUB_DATES) \| Ngày kết thúc chu kỳ |
| status | VARCHAR(30) | IDX | NOT NULL | 'ACTIVE' | TRIAL\|ACTIVE\|EXPIRE D\|CANCELLED \| Trạng thái gói thuê bao |
| custom_quota_json | JSONB | - | NULL | - | JSON \| Ghi đè hạn mức riêng nếu có |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-005. Thực thể PlatformSetting (Entity: platform_settings)

**Bảng 178. Hồ sơ thực thể ENT-005 – PlatformSetting (Entity Profile: platform_settings)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-005 \| PlatformSetting → platform_settings |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Cấu hình (Config) (ERD-02) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu cấu hình toàn cục của nền tảng (chính sách mật khẩu, kích thước tệp tối đa, cấu hình LLM mặc định). |
| Sở hữu Tenant (Tenant Ownership) | Platform (Global) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

---

<!-- pdf-page: 267 -->
#### [Trang 267 / 687]

**Bảng 179. Cấu trúc cột bảng `platform_settings` (PlatformSetting Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| setting_key | VARCHAR(100) | UQ(UQ_PLAT_SET_KEY ), IDX | NOT NULL | - | Namespace dot-key \| Khóa cấu hình duy nhất |
| setting_value | TEXT | - | NOT NULL | - | Not null \| Giá trị cấu hình (mã hóa nếu là secret) |
| value_type | VARCHAR(20) | - | NOT NULL | 'STRING' | STRING\|INT\|BOOL\|JSO N\|SECRET \| Kiểu dữ liệu diễn giải |
| description | TEXT | - | NULL | - | Text \| Giải thích ý nghĩa cấu hình |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

## 10.5. Mô hình dữ liệu Tenant (Tenant Data Model)

Thực thể Tenant (ENT-003) và TenantSubscription (ENT-004) đã được đặc tả chi tiết ở cụm bảng 10.4 là gốc cách ly dữ liệu cho toàn bộ hệ thống. Mọi bảng nghiệp vụ của Buyer đều tham chiếu tới tenants.id để bảo đảm truy vấn cô lập và áp hạn mức gói thuê bao.

## 10.6. Mô hình tổ chức (Organization Data Model)

Quản lý pháp nhân doanh nghiệp (companies), chi nhánh/điểm nhận hàng (company_branches), cây phòng ban (departments) và nhân viên (employees). Do quan hệ gắn kết trực tiếp với ngân sách phòng ban, nhóm tổ chức và ngân sách được trình bày chung trên Sơ đồ ERD-04:

---

<!-- pdf-page: 268 -->
#### [Trang 268 / 687]


![Hình 73. Sơ đồ ERD nhóm Tổ chức và Ngân sách (Organization and Budget ERD) [DIAG-ERD-04]](./assets/DIAG-ERD-04_fig073.jpeg)

**Hình 73. Sơ đồ ERD nhóm Tổ chức và Ngân sách (Organization and Budget ERD) [DIAG-ERD-04]**

### ENT-012. Thực thể Company (Entity: companies)

**Bảng 180. Hồ sơ thực thể ENT-012 – Company (Entity Profile: companies)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-012 \| Company → companies |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Hồ sơ pháp nhân doanh nghiệp mua hàng tương ứng với một Tenant (mã số thuế, tiền tệ mặc định, địa chỉ trụ sở). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id UNIQUE) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenants [1 : 1 via tenant_id] – Liên kết 1-1 với Tenant; company_branches [1 : N via company_id] – Có nhiều chi nhánh/địa điểm nhận hàng; departments [1 : N via company_id] – Có nhiều phòng ban |

**Bảng 181. Cấu trúc cột bảng `companies` (Company Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 269 -->
#### [Trang 269 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_COMPANY_TENANT), IDX | NOT NULL | - | FK 1:1 với Tenant \| Đảm bảo 1 Tenant = 1 hồ sơ pháp nhân chính [Intra-DB SQL FK: ON DELETE RESTRICT] |
| legal_name | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tên pháp lý doanh nghiệp |
| tax_code | VARCHAR(50) | IDX | NOT NULL | - | Not blank \| Mã số thuế doanh nghiệp |
| default_currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Đơn vị tiền tệ mặc định |
| fiscal_year_start_month | SMALLINT | - | NOT NULL | 1 | 1..12 \| Tháng bắt đầu năm tài chính |
| address | TEXT | - | NULL | - | Text \| Địa chỉ xuất hóa đơn/trụ sở |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-013. Thực thể CompanyBranch (Entity: company_branches)

**Bảng 182. Hồ sơ thực thể ENT-013 – CompanyBranch (Entity Profile: company_branches)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-013 \| CompanyBranch → company_branches |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý chi nhánh, văn phòng hoặc điểm nhận hàng (kho) phục vụ địa chỉ giao hàng trên PR/PO và Goods Receipt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | companies [N : 1 via company_id] – Thuộc về Company |

**Bảng 183. Cấu trúc cột bảng `company_branches` (CompanyBranch Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 270 -->
#### [Trang 270 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_BRANCH_CODE), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| company_id | UUID(36) | FK->companies.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Thuộc Company [Intra-DB SQL FK: ON DELETE RESTRICT] |
| branch_code | VARCHAR(40) | UQ(UQ_BRANCH_CODE), IDX | NOT NULL | - | Not blank \| Mã chi nhánh/địa điểm |
| name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên chi nhánh/điểm nhận hàng |
| shipping_address | TEXT | - | NOT NULL | - | Not blank \| Địa chỉ giao nhận hàng |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Trạng thái hoạt động |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-014. Thực thể Department (Entity: departments)

**Bảng 184. Hồ sơ thực thể ENT-014 – Department (Entity Profile: departments)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-014 \| Department → departments |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Cơ cấu phòng ban phân cấp dạng cây phục vụ phân quyền phạm vi phòng ban, phê duyệt cấp phòng và ngân sách. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | employees [1 : N via department_id] – Nhân viên thuộc phòng ban; budgets [1 : N via department_id] – Ngân sách gán cho phòng ban |

**Bảng 185. Cấu trúc cột bảng `departments` (Department Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 271 -->
#### [Trang 271 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_DEPT_CODE), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| company_id | UUID(36) | FK->companies.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Công ty [Intra-DB SQL FK: ON DELETE RESTRICT] |
| parent_department_id | UUID(36) | FK->departments.id (RESTRICT), IDX | NULL | - | Không tự tham chiếu vòng \| Phòng ban cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| department_code | VARCHAR(40) | UQ(UQ_DEPT_CODE), IDX | NOT NULL | - | Not blank \| Mã phòng ban |
| name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên phòng ban |
| manager_employee_id | UUID(36) | FK->employees.id (RESTRICT) | NULL | - | FK nhân viên cùng Tenant \| Trưởng phòng ban mặc định [Intra-DB SQL FK: ON DELETE RESTRICT] |
| cost_center_code | VARCHAR(50) | - | NULL | - | Alphanumeric \| Mã trung tâm chi phí phục vụ ngân sách |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Đang hoạt động |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-015. Thực thể Employee (Entity: employees)

**Bảng 186. Hồ sơ thực thể ENT-015 – Employee (Entity Profile: employees)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-015 \| Employee → employees |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Hồ sơ nhân viên trong phạm vi phục vụ mua sắm (gắn phòng ban, chức danh, quản lý trực tiếp và tài khoản User). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | departments [N : 1 via department_id] – Thuộc một phòng ban; users [0..1 : 1 via user_id] – Liên kết tài khoản hệ thống |

---

<!-- pdf-page: 272 -->
#### [Trang 272 / 687]

**Bảng 187. Cấu trúc cột bảng `employees` (Employee Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_EMP_CODE), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| user_id | UUID(36) | FK->users.id (RESTRICT), UQ(UQ_EMP_USER), IDX | NULL | - | FK 1:1 tùy chọn \| Tài khoản đăng nhập tương ứng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| department_id | UUID(36) | FK->departments.id (RESTRICT), IDX | NOT NULL | - | FK cùng Tenant \| Phòng ban công tác [Intra-DB SQL FK: ON DELETE RESTRICT] |
| employee_code | VARCHAR(40) | UQ(UQ_EMP_CODE), IDX | NOT NULL | - | Not blank (Partial UQ WHERE deleted_at IS NULL) \| Mã nhân viên duy nhất trong Tenant |
| full_name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Họ và tên |
| phone | VARCHAR(40) | IDX | NULL | - | E.164, Indexed tra cứu nhanh \| Số điện thoại công vụ nhân viên |
| job_title | VARCHAR(100) | - | NULL | - | Text \| Chức danh phục vụ quy tắc phê duyệt |
| status | VARCHAR(30) | IDX | NOT NULL | 'ACTIVE' | ACTIVE\|ON_LEAVE\|IN ACTIVE \| Trạng thái làm việc |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 273 -->
#### [Trang 273 / 687]

## 10.7. Mô hình người dùng và phân quyền (Identity and Access Data Model)


![Hình 74. Sơ đồ ERD nhóm Người dùng và Phân quyền (Identity and Authorization ERD) [DIAG-ERD-03]](./assets/DIAG-ERD-03_fig074.jpeg)

**Hình 74. Sơ đồ ERD nhóm Người dùng và Phân quyền (Identity and Authorization ERD) [DIAG-ERD-03]**

Quản lý tài khoản Buyer (users), phiên thiết bị (user_sessions), vai trò (roles), danh mục quyền toàn hệ thống (permissions) và các bảng gán quyền.

### ENT-006. Thực thể User (Entity: users)

**Bảng 188. Hồ sơ thực thể ENT-006 – User (Entity Profile: users)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-006 \| User → users |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Danh mục (Master) (ERD-03) |
| Mục đích nghiệp vụ (Business Purpose) | Tài khoản đăng nhập thống nhất do Identity Service sở hữu cho cả Buyer User (gắn tenant_id) và Supplier Portal User (gắn supplier_id logic), bảo đảm một cổng cấp JWT và một cơ chế khóa/thu hồi duy nhất. |
| Sở hữu Tenant (Tenant Ownership) | Scoped Auth Account (BUYER_USER hoặc SUPPLIER_USER) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenants [N : 0..1 via tenant_id] – Thuộc về một Tenant (với Buyer User); employees [1 : 0..1 via user_id] – Liên kết hồ sơ nhân viên trong tổ chức; user_roles [1 : N via user_id] – Các vai trò được gán; user_sessions [1 : N via user_id] – Phiên làm việc Refresh Token (FK chuẩn) |

**Bảng 189. Cấu trúc cột bảng `users` (User Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính (identity_user_id) |

---

<!-- pdf-page: 274 -->
#### [Trang 274 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| account_scope | VARCHAR(30) | IDX | NOT NULL | 'BUYER_USER' | BUYER_USER\|SUPPLIER_USER (CHECK CHK_USER_SCOPE_BINDING) \| Phân loại cổng đăng nhập |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_USER_SCOPE_EMAIL), IDX | NULL | - | NOT NULL nếu BUYER_USER; NULL nếu SUPPLIER_USER \| Tenant chứa tài khoản Buyer [Intra-DB SQL FK: ON DELETE RESTRICT] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Supplier gắn kết cho đăng nhập Supplier Portal [Cross-Service Logical Ref -> SVC-02] |
| email | VARCHAR(255) | UQ(UQ_USER_SCOPE_EMAIL), IDX | NOT NULL | - | Email chuẩn RFC, INDEX + Partial UQ WHERE deleted_at IS NULL \| Email đăng nhập duy nhất theo scope |
| phone | VARCHAR(40) | IDX | NULL | - | E.164, Indexed tra cứu nhanh quy mô 1M user \| Số điện thoại liên hệ/xác thực |
| password_hash | VARCHAR(255) | - | NOT NULL | - | Argon2id/BCrypt \| Mật khẩu băm một chiều |
| full_name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên hiển thị |
| status | VARCHAR(30) | IDX | NOT NULL | 'PENDING_VERIFICATI ON' | PENDING_VERIFICATIO N\|ACTIVE\|LOCKED\|DISABLED \| Trạng thái tài khoản |
| auth_version | INTEGER | - | NOT NULL | 1 | >= 1 (CHECK CHK_AUTH_VER_POS) \| Tăng khi thu hồi quyền/khóa tài khoản để vô hiệu hóa JWT tức thì |
| failed_login_attempts | INTEGER | - | NOT NULL | 0 | >= 0 (CHECK CHK_FAILED_ATTEMPTS) \| Đếm sai mật khẩu chống brute-force |
| locked_until | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm mở khóa tự động |
| email_verified_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm xác minh email |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |

---

<!-- pdf-page: 275 -->
#### [Trang 275 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-007. Thực thể UserSession (Entity: user_sessions)

**Bảng 190. Hồ sơ thực thể ENT-007 – UserSession (Entity Profile: user_sessions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-007 \| UserSession → user_sessions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Giao dịch (Transaction) (ERD-03) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý Refresh Token Rotation theo thiết bị với khóa ngoại SQL chặt chẽ về bảng users hoặc platform_users (loại bỏ tham chiếu đa hình không kiểm chứng). |
| Sở hữu Tenant (Tenant Ownership) | Identity Service Owned (Buyer / Supplier / Platform) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | users [N : 0..1 via user_id] – Phiên làm việc của Buyer/Supplier User (SQL FK); platform_users [N : 0..1 via platform_user_id] – Phiên làm việc của Platform Admin (SQL FK) |

**Bảng 191. Cấu trúc cột bảng `user_sessions` (UserSession Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NULL | - | NULL nếu Supplier/Platform \| Ngữ cảnh Tenant của phiên [Intra-DB SQL FK: ON DELETE RESTRICT] |
| user_id | UUID(36) | FK->users.id (RESTRICT), IDX | NULL | - | FK tới users.id (CHECK CHK_SESSION_OWNER ) \| ID tài khoản Buyer hoặc Supplier [Intra-DB SQL FK: ON DELETE RESTRICT] |
| platform_user_id | UUID(36) | FK->platform_users.id (RESTRICT), IDX | NULL | - | FK tới platform_users.id (CHECK CHK_SESSION_OWNER ) \| ID tài khoản Platform Admin [Intra-DB SQL FK: ON DELETERESTRICT] |
| refresh_token_hash | VARCHAR(128) | UQ(UQ_SESSION_TOKEN), IDX | NOT NULL | - | SHA-256 hex \| Mã băm Refresh Token |
| family_id | UUID(36) | IDX | NOT NULL | gen_random_uuid() | UUIDv4 \| Chuỗi phiên phát hiện Token Reuse |
| ip_address | VARCHAR(45) | - | NULL | - | IPv4/IPv6 \| Địa chỉ IP khởi tạo |

---

<!-- pdf-page: 276 -->
#### [Trang 276 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| user_agent | VARCHAR(512) | - | NULL | - | Text \| Thông tin trình duyệt/thiết bị |
| expires_at | TIMESTAMPTZ | IDX | NOT NULL | - | > created_at (CHECK CHK_SESSION_EXPIRY) \| Hạn sử dụng phiên |
| revoked_at | TIMESTAMPTZ | IDX | NULL | - | UTC \| Thời điểm thu hồi phiên |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm tạo phiên |

### ENT-008. Thực thể Role (Entity: roles)

**Bảng 192. Hồ sơ thực thể ENT-008 – Role (Entity Profile: roles)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-008 \| Role → roles |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Cấu hình (Config) (ERD-03) |
| Mục đích nghiệp vụ (Business Purpose) | Định nghĩa vai trò RBAC trong từng Tenant (bao gồm vai trò mẫu chuẩn và vai trò tùy chỉnh). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | user_roles [1 : N via role_id] – Gán cho nhiều người dùng; role_permissions [1 : N via role_id] – Chứa tập quyền hạn |

**Bảng 193. Cấu trúc cột bảng `roles` (Role Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_ROLE_TENANT_CODE), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu vai trò [Intra-DB SQL FK: ON DELETE RESTRICT] |
| code | VARCHAR(60) | UQ(UQ_ROLE_TENANT_CODE), IDX | NOT NULL | - | Uppercase code \| Mã vai trò duy nhất trong Tenant |
| name | VARCHAR(120) | - | NOT NULL | - | Not blank \| Tên vai trò |
| data_scope | VARCHAR(30) | - | NOT NULL | 'OWN' | TENANT\|DEPARTMENT \|OWN \| Phạm vi dữ liệu mặc định của vai trò |
| is_system_preset | BOOLEAN | - | NOT NULL | FALSE | Boolean \| Vai trò chuẩn hệ thống khởi tạo cho Tenant |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |

---

<!-- pdf-page: 277 -->
#### [Trang 277 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-009. Thực thể Permission (Entity: permissions)

**Bảng 194. Hồ sơ thực thể ENT-009 – Permission (Entity Profile: permissions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-009 \| Permission → permissions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Cấu hình (Config) (ERD-03) |
| Mục đích nghiệp vụ (Business Purpose) | Danh mục quyền nguyên tử cấp hệ thống (PERM-*) ánh xạ trực tiếp vào kiểm tra @PreAuthorize ở Backend. |
| Sở hữu Tenant (Tenant Ownership) | Platform (Global Catalog) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | role_permissions [1 : N via permission_id] – Được gán vào nhiều Role |

**Bảng 195. Cấu trúc cột bảng `permissions` (Permission Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| code | VARCHAR(80) | UQ(UQ_PERM_CODE), IDX | NOT NULL | - | e.g., PR_CREATE \| Mã quyền bất biến |
| module_code | VARCHAR(20) | IDX | NOT NULL | - | MOD-01..MOD-23 \| Module sở hữu quyền |
| name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Mô tả quyền |
| allowed_scope | VARCHAR(30) | - | NOT NULL | 'TENANT' | SYSTEM\|TENANT\|DEP ARTMENT\|OWN\|SUPP LIER\|TRANSACTION \| Phạm vi áp dụng tối đa |

### ENT-010. Thực thể UserRole (Entity: user_roles)

**Bảng 196. Hồ sơ thực thể ENT-010 – UserRole (Entity Profile: user_roles)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-010 \| UserRole → user_roles |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Quan hệ (Junction) (ERD-03) |
| Mục đích nghiệp vụ (Business Purpose) | Bảng nối gán vai trò cho User kèm phạm vi phòng ban tùy chọn. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |

---

<!-- pdf-page: 278 -->
#### [Trang 278 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Quan hệ nội bộ & Logical Ref | users [N : 1 via user_id] – Gán cho User; roles [N : 1 via role_id] – Tham chiếu Role |

**Bảng 197. Cấu trúc cột bảng `user_roles` (UserRole Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Tenant của gán quyền [Intra-DB SQL FK: ON DELETE RESTRICT] |
| user_id | UUID(36) | FK->users.id (RESTRICT), UQ(UQ_USER_ROLE), IDX | NOT NULL | - | FK hợp lệ \| Người dùng được gán [Intra-DB SQL FK: ON DELETE RESTRICT] |
| role_id | UUID(36) | FK->roles.id (RESTRICT), UQ(UQ_USER_ROLE), IDX | NOT NULL | - | FK hợp lệ \| Vai trò được gán [Intra-DB SQL FK: ON DELETE RESTRICT] |
| department_scope_id | UUID(36) | FK->departments.id (RESTRICT), UQ(UQ_USER_ROLE) | NULL | - | NULL nếu theo phòng ban nhân viên \| Giới hạn phạm vi phòng ban cụ thể [Intra-DB SQL FK: ON DELETE RESTRICT] |
| assigned_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Ngày gán |
| assigned_by | UUID(36) | - | NULL | - | UUID \| Người gán quyền |

### ENT-011. Thực thể RolePermission (Entity: role_permissions)

**Bảng 198. Hồ sơ thực thể ENT-011 – RolePermission (Entity Profile: role_permissions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-011 \| RolePermission → role_permissions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Quan hệ (Junction) (ERD-03) |
| Mục đích nghiệp vụ (Business Purpose) | Bảng nối xác định tập Permission được cấp cho từng Role của Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | roles [N : 1 via role_id] – Thuộc Role; permissions [N : 1 via permission_id] – Tham chiếu Permission |

**Bảng 199. Cấu trúc cột bảng `role_permissions` (RolePermission Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 279 -->
#### [Trang 279 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| role_id | UUID(36) | FK->roles.id (RESTRICT), UQ(UQ_ROLE_PERM), IDX | NOT NULL | - | FK hợp lệ \| Vai trò [Intra-DB SQL FK: ON DELETE RESTRICT] |
| permission_id | UUID(36) | FK->permissions.id (RESTRICT), UQ(UQ_ROLE_PERM), IDX | NOT NULL | - | FK hợp lệ \| Quyền hạn [Intra-DB SQL FK: ON DELETE RESTRICT] |

## 10.8. Mô hình ngân sách và tổng hợp chi tiêu (Budget & Analytics Projection Data Model)

Nhóm thực thể ngân sách thuộc SVC-07 trên Sơ đồ ERD-04 quản lý kỳ ngân sách, hạn mức theo phòng ban/danh mục, sổ cái biến động budget_transactions bất biến kèm bảng Read Projection analytics_spend_projections (ENT-095, SVC-10):

### ENT-016. Thực thể BudgetPeriod (Entity: budget_periods)

**Bảng 200. Hồ sơ thực thể ENT-016 – BudgetPeriod (Entity Profile: budget_periods)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-016 \| BudgetPeriod → budget_periods |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Cấu hình (Config) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý các kỳ ngân sách (theo năm, quý hoặc tháng) và trạng thái đóng/mở kỳ. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | budgets [1 : N via budget_period_id] – Chứa các hạng mục ngân sách |

**Bảng 201. Cấu trúc cột bảng `budget_periods` (BudgetPeriod Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_BUD_PER_CODE), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| period_code | VARCHAR(40) | UQ(UQ_BUD_PER_CODE), IDX | NOT NULL | - | e.g., FY2026-Q4 \| Mã kỳ ngân sách |
| name | VARCHAR(120) | - | NOT NULL | - | Not blank \| Tên kỳ ngân sách |
| start_date | DATE | IDX | NOT NULL | - | <= end_date \| Ngày hiệu lực bắt đầu |
| end_date | DATE | IDX | NOT NULL | - | >= start_date \| Ngày kết thúc kỳ |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | DRAFT\|OPEN\|CLOSED \| Chỉ kỳ OPEN mới cho phép giữ chỗ mới |

---

<!-- pdf-page: 280 -->
#### [Trang 280 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-017. Thực thể Budget (Entity: budgets)

**Bảng 202. Hồ sơ thực thể ENT-017 – Budget (Entity Profile: budgets)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-017 \| Budget → budgets |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Giao dịch (Transaction) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Theo dõi hạn mức ngân sách theo kỳ, phòng ban và/hoặc danh mục; khóa bi quan khi phát sinh giữ chỗ/cam kết. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | budget_allocations [1 : N via budget_id] – Lịch sử cấp và điều chỉnh hạn mức; budget_transactions [1 : N via budget_id] – Sổ cái biến động giữ chỗ/cam kết/giải ngân |

**Bảng 203. Cấu trúc cột bảng `budgets` (Budget Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| budget_period_id | UUID(36) | FK->budget_periods.id (RESTRICT), UQ(UQ_BUDGET_DIM) , IDX | NOT NULL | - | FK hợp lệ \| Kỳ ngân sách [Intra-DB SQL FK: ON DELETE RESTRICT] |
| department_id | UUID(36) | REF->SVC-01:departments.id, UQ(UQ_BUDGET_DIM) , IDX | NULL | - | Logical UUID -> SVC-01:departments.id (Không FK SQL xuyên DB) \| Phòng ban áp dụng (NULL = toàn công ty) [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 281 -->
#### [Trang 281 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| category_id | UUID(36) | REF->SVC-03:catalog_categories.i d, UQ(UQ_BUDGET_DIM) , IDX | NULL | - | Logical UUID -> SVC-03:catalog_categories.i d (Không FK SQL xuyên DB) \| Danh mục áp dụng (NULL = mọi danh mục) [Cross-Service Logical Ref -> SVC-03] |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ ngân sách |
| allocated_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng ngân sách phân bổ |
| reserved_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Số tiền đang giữ chỗ từ PR chờ duyệt |
| committed_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Số tiền đã cam kết qua PO phát hành |
| consumed_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Số tiền thực chi qua Payment thành công |
| control_mode | VARCHAR(30) | - | NOT NULL | 'HARD_BLOCK' | HARD_BLOCK\|WARN_ONLY\|OVERRIDE_WITH_APPROVAL \| Chính sách xử lý vượt ngân sách |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-018. Thực thể BudgetAllocation (Entity: budget_allocations)

**Bảng 204. Hồ sơ thực thể ENT-018 – BudgetAllocation (Entity Profile: budget_allocations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-018 \| BudgetAllocation → budget_allocations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Lịch sử (History) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Ghi nhận lịch sử cấp mới, bổ sung hoặc điều chuyển ngân sách giữa các phòng ban/danh mục. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | budgets [N : 1 via budget_id] – Thuộc về Budget |

---

<!-- pdf-page: 282 -->
#### [Trang 282 / 687]

**Bảng 205. Cấu trúc cột bảng `budget_allocations` (BudgetAllocation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| budget_id | UUID(36) | FK->budgets.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Ngân sách được điều chỉnh [Intra-DB SQL FK: ON DELETERESTRICT] |
| allocation_type | VARCHAR(30) | - | NOT NULL | - | INITIAL\|SUPPLEMENT\| REDUCTION\|TRANSFER \| Loại điều chỉnh |
| amount_delta | NUMERIC(19,4) | - | NOT NULL | - | Khác 0; CHECK (amount_delta <> 0) [CHK_BUD_ALLOC_NONZERO] \| Số tiền tăng/giảm |
| reason | TEXT | - | NOT NULL | - | Not blank \| Lý do điều chỉnh bắt buộc |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |

### ENT-019. Thực thể BudgetTransaction (Entity: budget_transactions)

**Bảng 206. Hồ sơ thực thể ENT-019 – BudgetTransaction (Entity Profile: budget_transactions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-019 \| BudgetTransaction → budget_transactions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Lịch sử (Ledger) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Sổ cái bất biến ghi nhận mọi giao dịch RESERVE, COMMIT, RELEASE, CONSUME gắn chứng từ PR/PO/Payment. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | budgets [N : 1 via budget_id] – Cập nhật số dư của Budget |

**Bảng 207. Cấu trúc cột bảng `budget_transactions` (BudgetTransaction Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 283 -->
#### [Trang 283 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| budget_id | UUID(36) | FK->budgets.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Ngân sách bị tác động [Intra-DB SQL FK: ON DELETE RESTRICT] |
| tx_type | VARCHAR(30) | IDX | NOT NULL | - | RESERVE\|RELEASE_RES ERVE\|COMMIT\|RELEA SE_COMMIT\|CONSUME \| Loại bút toán |
| source_type | VARCHAR(30) | IDX | NOT NULL | - | PR\|PO\|PAYMENT \| Loại chứng từ nguồn |
| source_id | UUID(36) | IDX | NOT NULL | - | UUID chứng từ \| ID chứng từ nguồn |
| amount | NUMERIC(19,4) | - | NOT NULL | - | > 0 \| Số tiền tác động |
| balance_after | NUMERIC(19,4) | - | NOT NULL | - | CHECK (balance_after >= 0) [CHK_BUD_TX_BAL] \| Số dư khả dụng ngay sau giao dịch |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm hạch toán |
| created_by | UUID(36) | - | NULL | - | UUID \| Người thực hiện |

### ENT-095. Thực thể AnalyticsSpendProjection (Entity: analytics_spend_projections)

**Bảng 208. Hồ sơ thực thể ENT-095 – AnalyticsSpendProjection (Entity Profile: analytics_spend_projections)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-095 \| AnalyticsSpendProjection → analytics_spend_projections |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-10 → db_analytics \| Nhóm: CQRS Read Model (db_analytics) (ERD-04) |
| Mục đích nghiệp vụ (Business Purpose) | Bảng tổng hợp chi tiêu & chỉ số Dashboard được cập nhật bất đồng bộ qua Kafka để triệt tiêu các câu lệnh JOIN 8–10 bảng ở quy mô 1M user. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (SVC-10 Analytics DB) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

**Bảng 209. Cấu trúc cột bảng `analytics_spend_projections` (AnalyticsSpendProjection Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NOT NULL | - | Logical UUID -> SVC-01 \| Tenant sở hữu |

---

<!-- pdf-page: 284 -->
#### [Trang 284 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| period_month | CHAR(7) | UQ(UQ_ANA_SPEND_DIM), IDX | NOT NULL | - | YYYY-MM \| Tháng tổng hợp |
| department_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NULL | - | Logical UUID -> SVC-01 \| Phòng ban |
| category_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NULL | - | Logical UUID -> SVC-03 \| Danh mục chi tiêu |
| supplier_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NULL | - | Logical UUID -> SVC-02 \| Nhà cung cấp |
| total_pr_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng giá trị PR đã duyệt |
| total_po_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng cam kết PO |
| total_paid_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng thanh toán thực tế |
| updated_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Mốc cập nhật Read Model |

## 10.9. Mô hình nhà cung cấp (Supplier Data Model)


![Hình 75. Sơ đồ ERD nhóm Nhà cung cấp và Quan hệ BuyerSupplier (Supplier ERD) [DIAG-ERD-05]](./assets/DIAG-ERD-05_fig075.jpeg)

**Hình 75. Sơ đồ ERD nhóm Nhà cung cấp và Quan hệ BuyerSupplier (Supplier ERD) [DIAG-ERD-05]**

Phân tách chặt chẽ định danh chung của nhà cung cấp (suppliers, supplier_members liên kết identity_user_id logic tới SVC-01, supplier_documents) khỏi quan hệ độc lập từng Buyer (buyer_suppliers, supplier_invitations, supplier_evaluations).

### ENT-020. Thực thể Supplier (Entity: suppliers)

**Bảng 210. Hồ sơ thực thể ENT-020 – Supplier (Entity Profile: suppliers)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-020 \| Supplier → suppliers |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Danh mục (Master) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Hồ sơ định danh pháp nhân chung của Nhà cung cấp (tách khỏi dữ liệu giao dịch và trạng thái riêng của từng Buyer). |

---

<!-- pdf-page: 285 -->
#### [Trang 285 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Sở hữu Tenant (Tenant Ownership) | Supplier Global Identity (Định danh chung toàn nền tảng) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | supplier_members [1 : N via supplier_id] – Thành viên Portal của Supplier; supplier_contacts [1 : N via supplier_id] – Người liên hệ; supplier_addresses [1 : N via supplier_id] – Địa chỉ văn phòng/kho; supplier_documents [1 : N via supplier_id] – Hồ sơ pháp lý, chứng chỉ; buyer_suppliers [1 : N via supplier_id] – Quan hệ độc lập với từng Buyer Tenant |

**Bảng 211. Cấu trúc cột bảng `suppliers` (Supplier Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_global_code | VARCHAR(40) | UQ(UQ_SUP_GCODE), IDX | NOT NULL | - | Auto-generated \| Mã định danh nhà cung cấp toàn nền tảng |
| legal_name | VARCHAR(255) | IDX | NOT NULL | - | Not blank \| Tên pháp lý nhà cung cấp |
| tax_code | VARCHAR(60) | UQ(UQ_SUP_TAX_COUNTRY), IDX | NOT NULL | - | Not blank \| Mã số thuế/Đăng ký kinh doanh |
| country_code | CHAR(2) | IDX | NOT NULL | 'VN' | ISO 3166-1 alpha-2 \| Quốc gia đăng ký (kết hợp tax_code chống trùng) |
| registration_source | VARCHAR(30) | - | NOT NULL | 'SELF_REGISTERED' | SELF_REGISTERED\|INVITED \| Nguồn tham gia nền tảng |
| kyb_status | VARCHAR(30) | IDX | NOT NULL | 'UNVERIFIED' | UNVERIFIED\|UNDER_R EVIEW\|VERIFIED\|REJECTED \| Trạng thái xác minh hồ sơ chung |
| website | VARCHAR(255) | - | NULL | - | URL hợp lệ \| Website doanh nghiệp |
| summary | TEXT | - | NULL | - | Text \| Giới thiệu năng lực cung ứng |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 286 -->
#### [Trang 286 / 687]

### ENT-021. Thực thể SupplierMember (Entity: supplier_members)

**Bảng 212. Hồ sơ thực thể ENT-021 – SupplierMember (Entity Profile: supplier_members)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-021 \| SupplierMember → supplier_members |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Danh mục (Master) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Hồ sơ thành viên doanh nghiệp của Nhà cung cấp trên Supplier Portal; tách biệt chức năng đăng nhập/mật khẩu về Identity Service (SVC-01) và chỉ giữ khóa định danh logic identity_user_id. |
| Sở hữu Tenant (Tenant Ownership) | Supplier-Owned (supplier_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Thuộc một Supplier (Intra-DB SQL FK) |

**Bảng 213. Cấu trúc cột bảng `supplier_members` (SupplierMember Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), UQ(UQ_SUP_MEM_IDUSER), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| identity_user_id | UUID(36) | REF->SVC-01:users.id, UQ(UQ_SUP_MEM_IDUSER), IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Tài khoản đăng nhập thống nhất tại Identity Service [Cross-Service Logical Ref -> SVC-01] |
| full_name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên thành viên NCC |
| member_role | VARCHAR(30) | IDX | NOT NULL | 'PORTAL_ADMIN' | PORTAL_ADMIN\|SALES _BIDDER\|FINANCE_BILLING \| Vai trò nghiệp vụ nội bộ NCC |
| is_primary_admin | BOOLEAN | - | NOT NULL | FALSE | Boolean \| Đầu mối quản trị chính của Supplier |
| status | VARCHAR(30) | IDX | NOT NULL | 'ACTIVE' | PENDING_VERIFICATIO N\|ACTIVE\|DISABLED \| Trạng thái thành viên |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 287 -->
#### [Trang 287 / 687]

### ENT-022. Thực thể SupplierContact (Entity: supplier_contacts)

**Bảng 214. Hồ sơ thực thể ENT-022 – SupplierContact (Entity Profile: supplier_contacts)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-022 \| SupplierContact → supplier_contacts |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Danh mục (Master) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu danh sách đầu mối kinh doanh, kỹ thuật và kế toán của nhà cung cấp (tối ưu Index cho email và phone). |
| Sở hữu Tenant (Tenant Ownership) | Supplier-Owned |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Thuộc Supplier |

**Bảng 215. Cấu trúc cột bảng `supplier_contacts` (SupplierContact Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| full_name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên người liên hệ |
| contact_type | VARCHAR(30) | - | NOT NULL | 'SALES' | SALES\|FINANCE\|LEGAL \|TECHNICAL \| Vai trò liên hệ |
| email | VARCHAR(255) | IDX | NOT NULL | - | Email RFC, Indexed \| Email liên hệ (có B-Tree Index) |
| phone | VARCHAR(40) | IDX | NULL | - | E.164, Indexed \| Số điện thoại (có B-Tree Index) |
| is_primary | BOOLEAN | - | NOT NULL | FALSE | Boolean \| Đầu mối chính |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |

### ENT-023. Thực thể SupplierAddress (Entity: supplier_addresses)

**Bảng 216. Hồ sơ thực thể ENT-023 – SupplierAddress (Entity Profile: supplier_addresses)**

Thuộc tính thực thể (Entity Metadata) Đặc tả chi tiết (Specification)

---

<!-- pdf-page: 288 -->
#### [Trang 288 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-023 \| SupplierAddress → supplier_addresses |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Danh mục (Master) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu trụ sở chính, kho xuất hàng và địa chỉ thanh toán của nhà cung cấp. |
| Sở hữu Tenant (Tenant Ownership) | Supplier-Owned |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Thuộc Supplier |

**Bảng 217. Cấu trúc cột bảng `supplier_addresses` (SupplierAddress Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| address_type | VARCHAR(30) | - | NOT NULL | 'HEADQUARTER' | HEADQUARTER\|WARE HOUSE\|BILLING \| Loại địa chỉ |
| address_line | TEXT | - | NOT NULL | - | Not blank \| Địa chỉ chi tiết |
| city | VARCHAR(100) | - | NULL | - | Text \| Tỉnh/Thành phố |
| country_code | CHAR(2) | - | NOT NULL | 'VN' | ISO 3166-1 \| Mã quốc gia |
| is_default | BOOLEAN | - | NOT NULL | FALSE | Boolean \| Địa chỉ mặc định |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |

### ENT-024. Thực thể SupplierDocument (Entity: supplier_documents)

**Bảng 218. Hồ sơ thực thể ENT-024 – SupplierDocument (Entity Profile: supplier_documents)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-024 \| SupplierDocument → supplier_documents |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Danh mục (Master) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý giấy phép kinh doanh, chứng chỉ ISO/chất lượng và hồ sơ năng lực gắn với tệp trong bảng documents. |
| Sở hữu Tenant (Tenant Ownership) | Supplier-Owned (Optional Tenant Share) |

---

<!-- pdf-page: 289 -->
#### [Trang 289 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Thuộc Supplier; documents [N : 1 via document_id] – Tham chiếu tệp gốc |

**Bảng 219. Cấu trúc cột bảng `supplier_documents` (SupplierDocument Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| document_id | UUID(36) | REF->SVC-08:documents.id, IDX | NOT NULL | - | Logical UUID -> SVC-08:documents.id (Không FK SQL xuyên DB) \| Tệp lưu trữ vật lý trên MinIO [Cross-Service Logical Ref -> SVC-08] |
| doc_category | VARCHAR(50) | IDX | NOT NULL | - | BUSINESS_LICENSE\|TA X_CERT\|ISO_CERT\|BA NK_PROOF\|OTHER \| Phân loại hồ sơ pháp lý |
| issue_date | DATE | - | NULL | - | Date \| Ngày cấp |
| expiry_date | DATE | IDX | NULL | - | >= issue_date \| Ngày hết hạn để hệ thống nhắc hạn |
| verification_status | VARCHAR(30) | IDX | NOT NULL | 'PENDING' | PENDING\|VERIFIED\|RE JECTED\|EXPIRED \| Trạng thái xác minh tài liệu |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-025. Thực thể SupplierVerification (Entity: supplier_verifications)

**Bảng 220. Hồ sơ thực thể ENT-025 – SupplierVerification (Entity Profile: supplier_verifications)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-025 \| SupplierVerification → supplier_verifications |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Lịch sử (History) (ERD-05) |

---

<!-- pdf-page: 290 -->
#### [Trang 290 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Lưu lịch sử thẩm định hồ sơ pháp lý và phê duyệt xác minh nhà cung cấp (KYB). |
| Sở hữu Tenant (Tenant Ownership) | Platform or Buyer-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Ghi vết xác minh Supplier |

**Bảng 221. Cấu trúc cột bảng `supplier_verifications` (SupplierVerification Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp được thẩm định [Intra-DB SQL FK: ON DELETE RESTRICT] |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Buyer thực hiện thẩm định riêng nếu có [Cross-Service Logical Ref -> SVC-01] |
| verifier_id | UUID(36) | - | NOT NULL | - | UUID \| Người thẩm định |
| decision | VARCHAR(30) | - | NOT NULL | - | APPROVED\|REJECTED\| NEED_MORE_INFO \| Kết quả kiểm tra |
| notes | TEXT | - | NULL | - | Bắt buộc khi REJECTED \| Nhận xét kiểm tra |
| verified_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm quyết định |

### ENT-026. Thực thể BuyerSupplier (Entity: buyer_suppliers)

**Bảng 222. Hồ sơ thực thể ENT-026 – BuyerSupplier (Entity Profile: buyer_suppliers)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-026 \| BuyerSupplier → buyer_suppliers |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Quan hệ (Relationship) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Thực thể then chốt quản lý quan hệ độc lập giữa từng Buyer Tenant với Supplier (trạng thái APPROVED/SUSPENDED riêng biệt không ảnh hưởng Buyer khác). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenants [N : 1 via tenant_id] – Thuộc một Buyer Tenant; suppliers [N : 1 via supplier_id] – Liên kết hồ sơ chung Supplier; supplier_evaluations [1 : N via buyer_supplier_id] – Các kỳ đánh giá riêng của Buyer; supplier_performance_records [1 : N via buyer_supplier_id] – Chỉ số giao hàng/chất lượng theo Buyer |

---

<!-- pdf-page: 291 -->
#### [Trang 291 / 687]

**Bảng 223. Cấu trúc cột bảng `buyer_suppliers` (BuyerSupplier Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_BUYER_SUPPLIER), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Buyer Tenant sở hữu quan hệ [Cross-Service Logical Ref -> SVC-01] |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), UQ(UQ_BUYER_SUPPLIER), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp liên kết [Intra-DB SQL FK: ON DELETE RESTRICT] |
| internal_supplier_code | VARCHAR(50) | IDX | NULL | - | Unique per tenant if set \| Mã NCC nội bộ tại Buyer |
| relationship_status | VARCHAR(30) | IDX | NOT NULL | 'PENDING_APPROVAL' | INVITED\|PENDING_AP PROVAL\|APPROVED\|S USPENDED\|BLACKLISTED \| Trạng thái quan hệ độc lập tại Buyer này |
| payment_terms | VARCHAR(80) | - | NULL | 'NET_30' | Text \| Điều khoản thanh toán thỏa thuận riêng |
| risk_level | VARCHAR(20) | IDX | NOT NULL | 'LOW' | LOW\|MEDIUM\|HIGH\| CRITICAL \| Mức rủi ro tại Buyer |
| approved_by | UUID(36) | - | NULL | - | UUID \| Người phê duyệt NCC |
| approved_at | TIMESTAMPTZ | - | NULL | - | UTC \| Ngày phê duyệt |
| status_reason | TEXT | - | NULL | - | Bắt buộc khi SUSPENDED/BLACKLISTED \| Lý do thay đổi trạng thái |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-027. Thực thể SupplierInvitation (Entity: supplier_invitations)

**Bảng 224. Hồ sơ thực thể ENT-027 – SupplierInvitation (Entity Profile: supplier_invitations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-027 \| SupplierInvitation → supplier_invitations |

---

<!-- pdf-page: 292 -->
#### [Trang 292 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Giao dịch (Transaction) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý lời mời tham gia có mã định danh duy nhất, thời hạn sử dụng và phạm vi truy cập cho Supplier bên ngoài. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | tenants [N : 1 via tenant_id] – Buyer phát hành lời mời; suppliers [N : 0..1 via claimed_supplier_id] – Supplier liên kết sau xác minh |

**Bảng 225. Cấu trúc cột bảng `supplier_invitations` (SupplierInvitation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Buyer gửi lời mời [Cross-Service Logical Ref -> SVC-01] |
| invited_email | VARCHAR(255) | IDX | NOT NULL | - | Email hợp lệ, Indexed \| Email người nhận lời mời |
| invited_company_name | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tên công ty dự kiến |
| invitation_token_hash | VARCHAR(128) | UQ(UQ_INV_TOKEN), IDX | NOT NULL | - | SHA-256 hex \| Mã băm token mời duy nhất |
| access_scope | VARCHAR(40) | - | NOT NULL | 'ONBOARDING_AND_R FQ' | ONBOARDING_ONLY\| ONBOARDING_AND_RFQ \| Phạm vi quyền truy cập khi chấp nhận mời |
| linked_rfq_id | UUID(36) | REF->SVC-03:rfqs.id | NULL | - | Logical UUID -> SVC-03:rfqs.id (Không FK SQL xuyên DB) \| RFQ gắn kèm lời mời nếu mời trực tiếp cho RFQ [Cross-Service Logical Ref -> SVC-03] |
| claimed_supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NULL | - | FK khi đã liên kết \| Supplier đã nhận lời mời (mới hoặc có sẵn) [Intra-DB SQL FK: ON DELETE RESTRICT] |
| status | VARCHAR(30) | IDX | NOT NULL | 'PENDING' | PENDING\|ACCEPTED\|E XPIRED\|REVOKED \| Trạng thái lời mời |
| expires_at | TIMESTAMPTZ | IDX | NOT NULL | - | > created_at (CHECK CHK_INV_EXPIRY) \| Thời hạn hiệu lực lời mời |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |

---

<!-- pdf-page: 293 -->
#### [Trang 293 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-028. Thực thể SupplierCategory (Entity: supplier_categories)

**Bảng 226. Hồ sơ thực thể ENT-028 – SupplierCategory (Entity Profile: supplier_categories)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-028 \| SupplierCategory → supplier_categories |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Quan hệ (Junction) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Ánh xạ các ngành hàng sản phẩm/dịch vụ mà Supplier có năng lực cung ứng. |
| Sở hữu Tenant (Tenant Ownership) | Supplier-Owned |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Thuộc Supplier; catalog_categories [N : 1 via category_id] – Thuộc danh mục |

**Bảng 227. Cấu trúc cột bảng `supplier_categories` (SupplierCategory Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), UQ(UQ_SUP_CAT), IDX | NOT NULL | - | FK hợp lệ \| Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| category_id | UUID(36) | REF->SVC-03:catalog_categories.i d, UQ(UQ_SUP_CAT), IDX | NOT NULL | - | Logical UUID -> SVC-03:catalog_categories.i d (Không FK SQL xuyên DB) \| Danh mục ngành hàng [Cross-Service Logical Ref -> SVC-03] |

### ENT-029. Thực thể SupplierEvaluation (Entity: supplier_evaluations)

**Bảng 228. Hồ sơ thực thể ENT-029 – SupplierEvaluation (Entity Profile: supplier_evaluations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-029 \| SupplierEvaluation → supplier_evaluations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Giao dịch (Transaction) (ERD-05) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu kết quả đánh giá định kỳ hiệu suất nhà cung cấp theo từng Buyer. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |

---

<!-- pdf-page: 294 -->
#### [Trang 294 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | buyer_suppliers [N : 1 via buyer_supplier_id] – Đánh giá trên quan hệ BuyerSupplier |

**Bảng 229. Cấu trúc cột bảng `supplier_evaluations` (SupplierEvaluation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant thực hiện đánh giá [Cross-Service Logical Ref -> SVC-01] |
| buyer_supplier_id | UUID(36) | FK->buyer_suppliers.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Quan hệ BuyerSupplier được đánh giá [Intra-DB SQLFK: ON DELETE RESTRICT] |
| period_label | VARCHAR(40) | IDX | NOT NULL | - | e.g., 2026-Q4 \| Kỳ đánh giá |
| overall_score | NUMERIC(5,2) | - | NOT NULL | - | 0..100; CHECK (overall_score BETWEEN 0 AND 100) [CHK_SUP_EVAL_SCORE] \| Điểm tổng hợp |
| criteria_scores_json | JSONB | - | NOT NULL | '{}' | JSON \| Điểm thành phần (OTD, chất lượng, phản hồi, giá) |
| grade | VARCHAR(10) | - | NOT NULL | - | A\|B\|C\|D \| Xếp hạng hiệu suất |
| comments | TEXT | - | NULL | - | Text \| Nhận xét chi tiết |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-030. Thực thể SupplierPerformanceRecord (Entity: supplier_performance_records)

**Bảng 230. Hồ sơ thực thể ENT-030 – SupplierPerformanceRecord (Entity Profile: supplier_performance_records)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-030 \| SupplierPerformanceRecord → supplier_performance_records |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-02 → db_supplier \| Nhóm: Lịch sử (Metric) (ERD-05) |

---

<!-- pdf-page: 295 -->
#### [Trang 295 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Ghi nhận chỉ số vận hành thực tế theo từng sự kiện PO/GR/QC/Tranh chấp phục vụ tính KPI và cảnh báo rủi ro. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | buyer_suppliers [N : 1 via buyer_supplier_id] – Tích lũy cho BuyerSupplier |

**Bảng 231. Cấu trúc cột bảng `supplier_performance_records` (SupplierPerformanceRecord Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant ghi nhận [Cross-Service Logical Ref -> SVC-01] |
| buyer_supplier_id | UUID(36) | FK->buyer_suppliers.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Quan hệ BuyerSupplier [Intra-DB SQL FK: ON DELETERESTRICT] |
| po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NULL | - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) \| PO phát sinh sự kiện [Cross-Service Logical Ref -> SVC-05] |
| metric_type | VARCHAR(40) | IDX | NOT NULL | - | ON_TIME_DELIVERY\|D EFECT_RATE\|RESPONS E_HOURS\|DISPUTE \| Loại chỉ số |
| metric_value | NUMERIC(12,4) | - | NOT NULL | - | CHECK (metric_value >= 0) [CHK_SUP_PERF_VAL] \| Giá trị đo đạc |
| recorded_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm phát sinh |

---

<!-- pdf-page: 296 -->
#### [Trang 296 / 687]

## 10.10. Mô hình danh mục (Catalog Data Model)


![Hình 76. Sơ đồ ERD nhóm Danh mục sản phẩm và dịch vụ (Catalog ERD) [DIAG-ERD-06]](./assets/DIAG-ERD-06_fig076.jpeg)

**Hình 76. Sơ đồ ERD nhóm Danh mục sản phẩm và dịch vụ (Catalog ERD) [DIAG-ERD-06]**

Mô hình hợp nhất sản phẩm và dịch vụ dùng chung/nội bộ kèm đơn vị tính, thuộc tính kỹ thuật và giá tham chiếu theo nhà cung cấp.

### ENT-031. Thực thể CatalogCategory (Entity: catalog_categories)

**Bảng 232. Hồ sơ thực thể ENT-031 – CatalogCategory (Entity Profile: catalog_categories)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-031 \| CatalogCategory → catalog_categories |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Danh mục (Master) (ERD-06) |
| Mục đích nghiệp vụ (Business Purpose) | Hợp nhất danh mục sản phẩm và dịch vụ phân cấp (GOODS/SERVICE) hỗ trợ cả danh mục dùng chung nền tảng và danh mục nội bộ Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Shared (tenant_id NULL) hoặc Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | catalog_items [1 : N via category_id] – Chứa các sản phẩm/dịch vụ |

**Bảng 233. Cấu trúc cột bảng `catalog_categories` (CatalogCategory Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 297 -->
#### [Trang 297 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Phân biệt danh mục chuẩn dùng chung và nội bộ Tenant [Cross-Service Logical Ref -> SVC-01] |
| parent_category_id | UUID(36) | FK->catalog_categories.id (RESTRICT), IDX | NULL | - | FK tự tham chiếu \| Danh mục cha [Intra-DB SQL FK: ON DELETERESTRICT] |
| category_type | VARCHAR(20) | IDX | NOT NULL | 'GOODS' | GOODS\|SERVICE \| Phân loại hàng hóa hoặc dịch vụ |
| code | VARCHAR(50) | IDX | NOT NULL | - | Unique per scope \| Mã danh mục |
| name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên danh mục |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Trạng thái sử dụng |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-032. Thực thể ProductUnit (Entity: product_units)

**Bảng 234. Hồ sơ thực thể ENT-032 – ProductUnit (Entity Profile: product_units)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-032 \| ProductUnit → product_units |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Danh mục (Master) (ERD-06) |
| Mục đích nghiệp vụ (Business Purpose) | Đơn vị tính chuẩn (Cái, Hộp, Kg, Tháng, Gói dịch vụ) dùng chung hoặc tùy chỉnh theo Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Shared (tenant_id NULL) hoặc Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | catalog_items [1 : N via unit_id] – Áp dụng cho CatalogItem |

**Bảng 235. Cấu trúc cột bảng `product_units` (ProductUnit Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 298 -->
#### [Trang 298 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Phạm vi đơn vị tính [Cross-Service Logical Ref -> SVC-01] |
| code | VARCHAR(20) | IDX | NOT NULL | - | e.g., PCS, KG, BOX \| Mã đơn vị tính |
| name | VARCHAR(80) | - | NOT NULL | - | Not blank \| Tên đơn vị tính |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |

### ENT-033. Thực thể CatalogItem (Entity: catalog_items)

**Bảng 236. Hồ sơ thực thể ENT-033 – CatalogItem (Entity Profile: catalog_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-033 \| CatalogItem → catalog_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Danh mục (Master) (ERD-06) |
| Mục đích nghiệp vụ (Business Purpose) | Hợp nhất sản phẩm (Product) và dịch vụ (Service) thành một thực thể thống nhất có trường item_type và scope, tránh trùng cấu trúc bảng. |
| Sở hữu Tenant (Tenant Ownership) | Shared (tenant_id NULL) hoặc Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | catalog_categories [N : 1 via category_id] – Thuộc danh mục; product_units [N : 1 via unit_id] – Đơn vị tính; item_attribute_values [1 : N via catalog_item_id] – Thuộc tính kỹ thuật chi tiết; supplier_catalog_items [1 : N via catalog_item_id] – Nhà cung cấp cung ứng mặt hàng |

**Bảng 237. Cấu trúc cột bảng `catalog_items` (CatalogItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Ranh giới sở hữu danh mục [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 299 -->
#### [Trang 299 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| category_id | UUID(36) | FK->catalog_categories.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Danh mục phân loại [Intra-DB SQLFK: ON DELETE RESTRICT] |
| unit_id | UUID(36) | FK->product_units.id (RESTRICT) | NOT NULL | - | FK hợp lệ \| Đơn vị tính mặc định [Intra-DB SQLFK: ON DELETE RESTRICT] |
| item_type | VARCHAR(20) | IDX | NOT NULL | 'PRODUCT' | PRODUCT\|SERVICE \| Phân biệt hàng hóa hữu hình và dịch vụ |
| sku_code | VARCHAR(80) | IDX | NOT NULL | - | Unique per scope \| Mã sản phẩm/dịch vụ chuẩn |
| name | VARCHAR(255) | IDX | NOT NULL | - | Not blank \| Tên sản phẩm/dịch vụ |
| specification | TEXT | - | NULL | - | Text \| Mô tả quy cách kỹ thuật |
| reference_price | NUMERIC(19,4) | - | NULL | - | >= 0 \| Đơn giá tham khảo phục vụ dự toán PR |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Trạng thái kích hoạt |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-034. Thực thể ItemAttributeValue (Entity: item_attribute_values)

**Bảng 238. Hồ sơ thực thể ENT-034 – ItemAttributeValue (Entity Profile: item_attribute_values)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-034 \| ItemAttributeValue → item_attribute_values |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Danh mục (Detail) (ERD-06) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu cặp mã thuộc tính chuẩn hóa - giá trị kỹ thuật và liên kết ID đơn vị đo (tránh lưu chuỗi chữ tự do) cho từng CatalogItem. |
| Sở hữu Tenant (Tenant Ownership) | Kế thừa từ CatalogItem |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | catalog_items [N : 1 via catalog_item_id] – Mô tả thuộc tính cho CatalogItem; product_units [N : 0..1 via unit_id] – Chuẩn hóa đơn vị đo qua ID |

---

<!-- pdf-page: 300 -->
#### [Trang 300 / 687]

**Bảng 239. Cấu trúc cột bảng `item_attribute_values` (ItemAttributeValue Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT), UQ(UQ_ITEM_ATTR), IDX | NOT NULL | - | FK hợp lệ \| Mặt hàng trong danh mục [Intra-DB SQL FK: ON DELETERESTRICT] |
| attribute_code | VARCHAR(60) | UQ(UQ_ITEM_ATTR), IDX | NOT NULL | - | Uppercase code (e.g., POWER_KW, SLA_HOURS) \| Mã thuộc tính chuẩn hóa thay cho gõ chữ tự do |
| attribute_value | VARCHAR(255) | - | NOT NULL | - | Not blank \| Giá trị thuộc tính |
| unit_id | UUID(36) | FK->product_units.id (RESTRICT), IDX | NULL | - | FK tới product_units.id (chuẩn hóa ID thay chữ) \| Đơn vị đo thuộc tính tham chiếu theo ID [Intra-DB SQL FK: ON DELETE RESTRICT] |

### ENT-035. Thực thể SupplierCatalogItem (Entity: supplier_catalog_items)

**Bảng 240. Hồ sơ thực thể ENT-035 – SupplierCatalogItem (Entity Profile: supplier_catalog_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-035 \| SupplierCatalogItem → supplier_catalog_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Quan hệ (Relationship) (ERD-06) |
| Mục đích nghiệp vụ (Business Purpose) | Liên kết Supplier (và BuyerSupplier tùy chọn) với sản phẩm/dịch vụ cung ứng kèm giá tham chiếu và lead time. |
| Sở hữu Tenant (Tenant Ownership) | Supplier or Buyer-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | suppliers [N : 1 via supplier_id] – Do Supplier cung ứng; catalog_items [N : 1 via catalog_item_id] – Ánh xạ mặt hàng |

**Bảng 241. Cấu trúc cột bảng `supplier_catalog_items` (SupplierCatalogItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Phạm vi giá riêng cho Buyer nếu có [Cross-Service Logical Ref -> SVC-01] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp [Cross-Service Logical Ref -> SVC-02] |

---

<!-- pdf-page: 301 -->
#### [Trang 301 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Sản phẩm/dịch vụ [Intra-DB SQL FK: ON DELETERESTRICT] |
| supplier_sku | VARCHAR(80) | - | NULL | - | Text \| Mã hàng của nhà cung cấp |
| unit_price | NUMERIC(19,4) | - | NULL | - | >= 0 \| Đơn giá chào tham khảo |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ |
| lead_time_days | INTEGER | - | NULL | - | >= 0 \| Thời gian giao hàng dự kiến (ngày) |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 302 -->
#### [Trang 302 / 687]

## 10.11. Mô hình PR (Purchase Requisition Data Model)


![Hình 77. Sơ đồ ERD nhóm Yêu cầu mua hàng và Kế hoạch mua sắm (PR and Planning ERD) [DIAG-ERD-07]](./assets/DIAG-ERD-07_fig077.jpeg)

**Hình 77. Sơ đồ ERD nhóm Yêu cầu mua hàng và Kế hoạch mua sắm (PR and Planning ERD) [DIAG-ERD-07]**

### ENT-038. Thực thể PurchaseRequisition (Entity: purchase_requisitions)

**Bảng 242. Hồ sơ thực thể ENT-038 – PurchaseRequisition (Entity Profile: purchase_requisitions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-038 \| PurchaseRequisition → purchase_requisitions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Transaction) (ERD-07) |
| Mục đích nghiệp vụ (Business Purpose) | Chứng từ Yêu cầu mua hàng (PR) từ phòng ban, hỗ trợ mua sắm qua RFQ, mua trực tiếp và mua khẩn cấp. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | purchase_requisition_items [1 : N via pr_id] – Gồm nhiều dòng mặt hàng PR; budgets [N : 0..1 via budget_id] – Kiểm tra & giữ chỗ ngân sách |

**Bảng 243. Cấu trúc cột bảng `purchase_requisitions` (PurchaseRequisition Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 303 -->
#### [Trang 303 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PR_NUMBER), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| pr_number | VARCHAR(50) | UQ(UQ_PR_NUMBER), IDX | NOT NULL | - | Auto-seq PR-YYYY-NNNN \| Số chứng từ PR duy nhất trong Tenant |
| title | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tiêu đề nhu cầu mua sắm |
| department_id | UUID(36) | REF->SVC-01:departments.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:departments.id (Không FK SQL xuyên DB) \| Phòng ban phát sinh nhu cầu [Cross-Service Logical Ref -> SVC-01] |
| requester_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người yêu cầu tạo PR [Cross-Service Logical Ref -> SVC-01] |
| budget_id | UUID(36) | REF->SVC-07:budgets.id, IDX | NULL | - | Logical UUID -> SVC-07:budgets.id (Không FK SQL xuyên DB) \| Hạng mục ngân sách kiểm tra [Cross-Service Logical Ref -> SVC-07] |
| delivery_branch_id | UUID(36) | REF->SVC-01:company_branches. id | NULL | - | Logical UUID -> SVC-01:company_branches. id (Không FK SQL xuyên DB) \| Địa điểm nhận hàng dự kiến [Cross-Service Logical Ref -> SVC-01] |
| procurement_type | VARCHAR(30) | IDX | NOT NULL | 'STANDARD_RFQ' | STANDARD_RFQ\|DIRE CT_PURCHASE\|EMERGENCY \| Hình thức mua sắm (theo quy tắc vòng đời linh hoạt) |
| urgency_level | VARCHAR(20) | IDX | NOT NULL | 'NORMAL' | LOW\|NORMAL\|HIGH\| CRITICAL \| Mức độ khẩn cấp |
| required_by_date | DATE | - | NOT NULL | - | >= today when submitted \| Ngày cần hàng |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Đơn vị tiền tệ |
| total_estimated_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng giá trị dự toán |
| justification | TEXT | - | NULL | - | Bắt buộc nếu EMERGENCY/DIRECT \| Lý do đề xuất mua sắm |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-01 \| Trạng thái PR |

---

<!-- pdf-page: 304 -->
#### [Trang 304 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-039. Thực thể PurchaseRequisitionItem (Entity: purchase_requisition_items)

**Bảng 244. Hồ sơ thực thể ENT-039 – PurchaseRequisitionItem (Entity Profile: purchase_requisition_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-039 \| PurchaseRequisitionItem → purchase_requisition_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Detail) (ERD-07) |
| Mục đích nghiệp vụ (Business Purpose) | Dòng hàng hóa/dịch vụ của PR; lưu sourced_qty cho phép tách một PR thành nhiều RFQ hoặc nhiều PO độc lập. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | purchase_requisitions [N : 1 via pr_id] – Thuộc PR; rfq_items [1 : N via pr_item_id] – Phân tách sang nhiều RFQ; purchase_order_items [1 : N via pr_item_id] – Hoặc tạo thẳng PO trực tiếp |

**Bảng 245. Cấu trúc cột bảng `purchase_requisition_items` (PurchaseRequisitionItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| pr_id | UUID(36) | FK->purchase_requisitions .id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Thuộc PR [Intra-DB SQL FK: ON DELETE RESTRICT] |
| line_number | INTEGER | UQ(UQ_PR_LINE) | NOT NULL | - | > 0 \| Số thứ tự dòng |
| catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT), IDX | NULL | - | FK tùy chọn \| Mặt hàng chuẩn nếu chọn từ Catalog [Intra-DB SQL FK: ON DELETE RESTRICT] |
| item_description | VARCHAR(500) | - | NOT NULL | - | Not blank \| Mô tả mặt hàng/dịch vụ cần mua |

---

<!-- pdf-page: 305 -->
#### [Trang 305 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| unit_id | UUID(36) | FK->product_units.id (RESTRICT) | NOT NULL | - | FK hợp lệ \| Đơn vị tính [Intra-DB SQL FK: ON DELETE RESTRICT] |
| requested_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng đề xuất |
| sourced_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | 0 <= sourced_qty <= requested_qty; CHECK (sourced_qty >= 0 AND sourced_qty <= requested_qty) [CHK_PR_SOURCED_QTY] \| Tổng số lượng đã chia vào RFQ hoặc PO trực tiếp |
| estimated_unit_price | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Đơn giá dự toán |
| estimated_line_total | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Thành tiền dự toán |
| preferred_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id | NULL | - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) \| Gợi ý nhà cung cấp nếu mua trực tiếp [Cross-Service Logical Ref -> SVC-02] |

## 10.12. Mô hình kế hoạch mua sắm (Purchase Planning Data Model)

Gom nhóm nhu cầu từ các dòng purchase_requisition_items đã duyệt vào kế hoạch theo kỳ ngân sách (minh họa chung trên Sơ đồ ERD-07):

### ENT-036. Thực thể PurchasePlan (Entity: purchase_plans)

**Bảng 246. Hồ sơ thực thể ENT-036 – PurchasePlan (Entity Profile: purchase_plans)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-036 \| PurchasePlan → purchase_plans |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Transaction) (ERD-07) |
| Mục đích nghiệp vụ (Business Purpose) | Kế hoạch mua sắm gom nhóm nhiều nhu cầu mua hàng theo kỳ, dự toán ngân sách và lịch tìm nguồn cung. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | purchase_plan_items [1 : N via purchase_plan_id] – Chi tiết nhu cầu gom nhóm |

**Bảng 247. Cấu trúc cột bảng `purchase_plans` (PurchasePlan Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 306 -->
#### [Trang 306 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PLAN_NUM), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| plan_number | VARCHAR(50) | UQ(UQ_PLAN_NUM), IDX | NOT NULL | - | Auto-seq \| Mã kế hoạch mua sắm |
| title | VARCHAR(200) | - | NOT NULL | - | Not blank \| Tên kế hoạch |
| budget_period_id | UUID(36) | REF->SVC-07:budget_periods.id, IDX | NOT NULL | - | Logical UUID -> SVC-07:budget_periods.id (Không FK SQL xuyên DB) \| Kỳ ngân sách dự kiến [Cross-Service Logical Ref -> SVC-07] |
| planned_start_date | DATE | - | NOT NULL | - | Date \| Ngày bắt đầu dự kiến |
| planned_end_date | DATE | - | NOT NULL | - | >= start_date \| Ngày kết thúc dự kiến |
| total_estimated_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng ngân sách dự kiến |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | DRAFT\|PENDING_APP ROVAL\|APPROVED\|IN _PROGRESS\|COMPLET ED\|CANCELLED \| Trạng thái kế hoạch |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-037. Thực thể PurchasePlanItem (Entity: purchase_plan_items)

**Bảng 248. Hồ sơ thực thể ENT-037 – PurchasePlanItem (Entity Profile: purchase_plan_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-037 \| PurchasePlanItem → purchase_plan_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Detail) (ERD-07) |
| Mục đích nghiệp vụ (Business Purpose) | Liên kết dòng kế hoạch mua sắm với dòng PR gốc và danh mục hàng hóa để tổng hợp nhu cầu. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |

---

<!-- pdf-page: 307 -->
#### [Trang 307 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Quan hệ nội bộ & Logical Ref | purchase_plans [N : 1 via purchase_plan_id] – Thuộc PurchasePlan; purchase_requisition_items [N : 0..1 via pr_item_id] – Liên kết dòng PR |

**Bảng 249. Cấu trúc cột bảng `purchase_plan_items` (PurchasePlanItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| purchase_plan_id | UUID(36) | FK->purchase_plans.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Kế hoạch mua sắm [Intra-DB SQLFK: ON DELETE RESTRICT] |
| pr_item_id | UUID(36) | FK->purchase_requisition_items.id (RESTRICT), IDX | NULL | - | FK PR đã duyệt \| Dòng PR nguồn được gom [Intra-DB SQL FK: ON DELETE RESTRICT] |
| catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT) | NULL | - | FK danh mục \| Mặt hàng tổng hợp [Intra-DB SQL FK: ON DELETERESTRICT] |
| planned_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng dự kiến mua |
| estimated_amount | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Dự toán chi phí |
| target_sourcing_date | DATE | - | NULL | - | Date \| Mốc lịch tìm nguồn cung |

---

<!-- pdf-page: 308 -->
#### [Trang 308 / 687]

## 10.13. Mô hình phê duyệt (Approval Data Model)


![Hình 78. Sơ đồ ERD nhóm Quy trình phê duyệt (Approval Workflow ERD) [DIAG-ERD-08]](./assets/DIAG-ERD-08_fig078.jpeg)

**Hình 78. Sơ đồ ERD nhóm Quy trình phê duyệt (Approval Workflow ERD) [DIAG-ERD-08]**

Hỗ trợ phiên bản hóa workflow, quy tắc rẽ nhánh, bước tuần tự/song song (ALL_PARALLEL/ANY_ONE), ủy quyền và lịch sử hành động bất biến.

### ENT-040. Thực thể ApprovalWorkflow (Entity: approval_workflows)

**Bảng 250. Hồ sơ thực thể ENT-040 – ApprovalWorkflow (Entity Profile: approval_workflows)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-040 \| ApprovalWorkflow → approval_workflows |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Cấu hình (Config) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Định nghĩa quy trình phê duyệt theo đối tượng nghiệp vụ (PR, PurchasePlan, Award, PO, Contract, Invoice, Payment). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | approval_workflow_versions [1 : N via workflow_id] – Các phiên bản quy trình |

---

<!-- pdf-page: 309 -->
#### [Trang 309 / 687]

**Bảng 251. Cấu trúc cột bảng `approval_workflows` (ApprovalWorkflow Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_WF_CODE), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| workflow_code | VARCHAR(60) | UQ(UQ_WF_CODE), IDX | NOT NULL | - | Not blank \| Mã workflow |
| name | VARCHAR(150) | - | NOT NULL | - | Not blank \| Tên quy trình phê duyệt |
| target_entity_type | VARCHAR(40) | IDX | NOT NULL | - | PR\|PURCHASE_PLAN\| AWARD\|PO\|CONTRAC T\|INVOICE\|PAYMENT \| Đối tượng áp dụng |
| active_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT) | NULL | - | FK version phát hành \| Phiên bản đang hiệu lực [Intra-DB SQL FK: ON DELETE RESTRICT] |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Đang kích hoạt |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-041. Thực thể ApprovalWorkflowVersion (Entity: approval_workflow_versions)

**Bảng 252. Hồ sơ thực thể ENT-041 – ApprovalWorkflowVersion (Entity Profile: approval_workflow_versions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-041 \| ApprovalWorkflowVersion → approval_workflow_versions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Cấu hình (Version) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Đóng băng cấu trúc bước và điều kiện rẽ nhánh theo phiên bản để các hồ sơ đang duyệt không bị xáo trộn khi Admin sửa cấu hình. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | approval_workflows [N : 1 via workflow_id] – Thuộc Workflow; approval_steps [1 : N via workflow_version_id] – Chứa các bước duyệt; approval_rules [1 : N via workflow_version_id] – Chứa điều kiện kích hoạt/rẽ nhánh |

---

<!-- pdf-page: 310 -->
#### [Trang 310 / 687]

**Bảng 253. Cấu trúc cột bảng `approval_workflow_versions` (ApprovalWorkflowVersion Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| workflow_id | UUID(36) | FK->approval_workflows.i d (RESTRICT), UQ(UQ_WF_VER), IDX | NOT NULL | - | FK hợp lệ \| Workflow cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| version_number | INTEGER | UQ(UQ_WF_VER) | NOT NULL | - | >= 1 \| Số phiên bản tăng dần |
| status | VARCHAR(20) | IDX | NOT NULL | 'DRAFT' | DRAFT\|PUBLISHED\|AR CHIVED \| Trạng thái phiên bản |
| published_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm phát hành |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-042. Thực thể ApprovalStep (Entity: approval_steps)

**Bảng 254. Hồ sơ thực thể ENT-042 – ApprovalStep (Entity Profile: approval_steps)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-042 \| ApprovalStep → approval_steps |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Cấu hình (Detail) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Cấu hình từng bước duyệt (tuần tự theo step_order, hỗ trợ nhiều người cùng cấp với chế độ ALL hoặc ANY_ONE). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | approval_workflow_versions [N : 1 via workflow_version_id] – Thuộc ApprovalWorkflowVersion |

**Bảng 255. Cấu trúc cột bảng `approval_steps` (ApprovalStep Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 311 -->
#### [Trang 311 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| workflow_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên bản workflow [Intra-DB SQL FK: ON DELETE RESTRICT] |
| step_order | INTEGER | IDX | NOT NULL | - | >= 1 \| Thứ tự bước tuần tự |
| step_name | VARCHAR(120) | - | NOT NULL | - | Not blank \| Tên bước duyệt |
| completion_mode | VARCHAR(20) | - | NOT NULL | 'ANY_ONE' | ANY_ONE\|ALL_PARALLEL \| Một người hay tất cả cùng duyệt |
| assignee_strategy | VARCHAR(40) | - | NOT NULL | - | DEPT_MANAGER\|ROLE \|SPECIFIC_USER\|BUDGET_OWNER \| Cách xác định người duyệt |
| assignee_ref_id | UUID(36) | - | NULL | - | Role ID hoặc User ID \| Đối tượng gán tương ứng chiến lược |
| allow_self_approval | BOOLEAN | - | NOT NULL | FALSE | FALSE theo mặc định bắt buộc \| Chống tự phê duyệt trái phép |
| sla_hours | INTEGER | - | NULL | 48 | > 0 \| Thời hạn nhắc việc/quá hạn |

### ENT-043. Thực thể ApprovalRule (Entity: approval_rules)

**Bảng 256. Hồ sơ thực thể ENT-043 – ApprovalRule (Entity Profile: approval_rules)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-043 \| ApprovalRule → approval_rules |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Cấu hình (Detail) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Định nghĩa điều kiện động (ngưỡng giá trị, phòng ban, loại mua sắm khẩn cấp/trực tiếp) để áp dụng bước hoặc phiên bản workflow. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | approval_workflow_versions [N : 1 via workflow_version_id] – Thuộc phiên bản workflow |

**Bảng 257. Cấu trúc cột bảng `approval_rules` (ApprovalRule Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 312 -->
#### [Trang 312 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| workflow_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên bản workflow [Intra-DB SQL FK: ON DELETE RESTRICT] |
| step_id | UUID(36) | FK->approval_steps.id (RESTRICT) | NULL | - | NULL = điều kiện chọn toàn workflow \| Bước có điều kiện rẽ nhánh nếu có [Intra-DB SQLFK: ON DELETE RESTRICT] |
| priority | INTEGER | - | NOT NULL | 1 | >= 1 \| Độ ưu tiên khớp điều kiện |
| condition_expr_json | JSONB | - | NOT NULL | '{}' | JSON rule AST \| Biểu thức điều kiện (amount_gte, department_id, procurement_type...) |

### ENT-044. Thực thể ApprovalRequest (Entity: approval_requests)

**Bảng 258. Hồ sơ thực thể ENT-044 – ApprovalRequest (Entity Profile: approval_requests)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-044 \| ApprovalRequest → approval_requests |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Giao dịch (Transaction) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Phiên chạy thực tế của một quy trình phê duyệt gắn với chứng từ mục tiêu (PR, PO, Award, Contract, Invoice, Payment). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | approval_assignees [1 : N via approval_request_id] – Danh sách người được giao duyệt; approval_actions [1 : N via approval_request_id] – Nhật ký hành động phê duyệt |

**Bảng 259. Cấu trúc cột bảng `approval_requests` (ApprovalRequest Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| workflow_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên bản quy trình được chốt lúc gửi [Intra-DB SQL FK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 313 -->
#### [Trang 313 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| target_entity_type | VARCHAR(40) | IDX | NOT NULL | - | PR\|PURCHASE_PLAN\| AWARD\|PO\|CONTRAC T\|INVOICE\|PAYMENT \| Loại chứng từ |
| target_entity_id | UUID(36) | IDX | NOT NULL | - | UUID chứng từ \| ID chứng từ cần duyệt |
| submitter_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người gửi yêu cầu duyệt (dùng để chặn tự duyệt) [Cross-Service Logical Ref -> SVC-01] |
| current_step_order | INTEGER | - | NOT NULL | 1 | >= 1 \| Bước hiện đang xử lý |
| status | VARCHAR(30) | IDX | NOT NULL | 'IN_PROGRESS' | Theo SM-02 \| Trạng thái phiên phê duyệt |
| completed_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm hoàn tất |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-045. Thực thể ApprovalAssignee (Entity: approval_assignees)

**Bảng 260. Hồ sơ thực thể ENT-045 – ApprovalAssignee (Entity Profile: approval_assignees)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-045 \| ApprovalAssignee → approval_assignees |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Giao dịch (Detail) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Ghi nhận từng cá nhân cụ thể (kể cả người nhận ủy quyền/thay thế) được giao xử lý ở mỗi bước của ApprovalRequest. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | approval_requests [N : 1 via approval_request_id] – Thuộc ApprovalRequest |

**Bảng 261. Cấu trúc cột bảng `approval_assignees` (ApprovalAssignee Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 314 -->
#### [Trang 314 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| approval_request_id | UUID(36) | FK->approval_requests.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên duyệt [Intra-DB SQL FK: ON DELETE RESTRICT] |
| step_id | UUID(36) | FK->approval_steps.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Bước cấu hình [Intra-DB SQL FK: ON DELETE RESTRICT] |
| step_order | INTEGER | - | NOT NULL | - | >= 1 \| Thứ tự bước |
| assignee_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người có quyền bấm duyệt [Cross-Service Logical Ref -> SVC-01] |
| delegated_from_user_id | UUID(36) | REF->SVC-01:users.id | NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người gốc ủy quyền [Cross-Service Logical Ref -> SVC-01] |
| status | VARCHAR(20) | IDX | NOT NULL | 'PENDING' | PENDING\|ACTED\|SKIP PED\|CANCELLED \| Trạng thái nhiệm vụ duyệt |
| due_at | TIMESTAMPTZ | IDX | NULL | - | UTC \| Hạn SLA xử lý bước |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-046. Thực thể ApprovalAction (Entity: approval_actions)

**Bảng 262. Hồ sơ thực thể ENT-046 – ApprovalAction (Entity Profile: approval_actions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-046 \| ApprovalAction → approval_actions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Lịch sử (History) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu lịch sử bất biến mọi quyết định phê duyệt, từ chối, yêu cầu chỉnh sửa, thu hồi hoặc thay thế người duyệt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | approval_requests [N : 1 via approval_request_id] – Ghi nhận hành động của phiên duyệt |

---

<!-- pdf-page: 315 -->
#### [Trang 315 / 687]

**Bảng 263. Cấu trúc cột bảng `approval_actions` (ApprovalAction Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| approval_request_id | UUID(36) | FK->approval_requests.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên duyệt [Intra-DB SQL FK: ON DELETE RESTRICT] |
| step_order | INTEGER | - | NOT NULL | - | >= 1 \| Bước thực hiện |
| actor_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người thực hiện quyết định [Cross-Service Logical Ref -> SVC-01] |
| action_type | VARCHAR(30) | IDX | NOT NULL | - | APPROVE\|REJECT\|REQ UEST_REVISION\|WITH DRAW\|REASSIGN \| Hành động thực hiện |
| comment | TEXT | - | NULL | - | Bắt buộc nếu REJECT/REQUEST_REVISION \| Ý kiến/lý do |
| acted_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm ra quyết định |

### ENT-047. Thực thể ApprovalDelegation (Entity: approval_delegations)

**Bảng 264. Hồ sơ thực thể ENT-047 – ApprovalDelegation (Entity Profile: approval_delegations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-047 \| ApprovalDelegation → approval_delegations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-04 → db_approval \| Nhóm: Cấu hình (Transaction) (ERD-08) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý ủy quyền phê duyệt có thời hạn (khi quản lý đi công tác/nghỉ phép), bảo đảm không tạo chuỗi ủy quyền vòng hoặc tự duyệt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | users [N : 1 via delegator_user_id] – Người ủy quyền; users [N : 1 via delegatee_user_id] – Người nhận ủy quyền |

**Bảng 265. Cấu trúc cột bảng `approval_delegations` (ApprovalDelegation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 316 -->
#### [Trang 316 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| delegator_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người ủy quyền [Cross-Service Logical Ref -> SVC-01] |
| delegatee_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người nhận ủy quyền [Cross-Service Logical Ref -> SVC-01] |
| start_at | TIMESTAMPTZ | IDX | NOT NULL | - | < end_at \| Bắt đầu hiệu lực |
| end_at | TIMESTAMPTZ | IDX | NOT NULL | - | > start_at \| Hết hiệu lực |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Đang kích hoạt (hủy sớm được) |
| reason | TEXT | - | NULL | - | Text \| Lý do ủy quyền |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 317 -->
#### [Trang 317 / 687]

## 10.14. Mô hình RFQ (RFQ Data Model)


![Hình 79. Sơ đồ ERD nhóm Yêu cầu báo giá và Báo giá (RFQ and Quotation ERD) [DIAG-ERD-09]](./assets/DIAG-ERD-09_fig079.jpeg)

**Hình 79. Sơ đồ ERD nhóm Yêu cầu báo giá và Báo giá (RFQ and Quotation ERD) [DIAG-ERD-09]**

### ENT-048. Thực thể RFQ (Entity: rfqs)

**Bảng 266. Hồ sơ thực thể ENT-048 – RFQ (Entity Profile: rfqs)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-048 \| RFQ → rfqs |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Transaction) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Yêu cầu báo giá gửi cho một hoặc nhiều nhà cung cấp hợp lệ; hỗ trợ gia hạn, làm rõ, đa phiên bản và đóng thầu. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | rfq_versions [1 : N via rfq_id] – Lịch sử phiên bản chỉnh sửa/gia hạn; rfq_items [1 : N via rfq_id] – Danh sách mặt hàng mời báo giá; rfq_suppliers [1 : N via rfq_id] – Danh sách nhà cung cấp được mời; rfq_clarifications [1 : N via rfq_id] – Hỏi đáp làm rõ kỹ thuật; quotations [1 : N via rfq_id] – Các báo giá nhận được |

**Bảng 267. Cấu trúc cột bảng `rfqs` (RFQ Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 318 -->
#### [Trang 318 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_RFQ_NUMBER ), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_number | VARCHAR(50) | UQ(UQ_RFQ_NUMBER ), IDX | NOT NULL | - | Auto-seq RFQ-YYYY-NNNN \| Mã RFQ duy nhất trong Tenant |
| title | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tiêu đề gói mời báo giá |
| purchase_plan_id | UUID(36) | FK->purchase_plans.id (RESTRICT), IDX | NULL | - | FK tùy chọn \| Kế hoạch mua sắm nguồn [Intra-DB SQL FK: ON DELETERESTRICT] |
| owner_officer_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Nhân viên mua sắm phụ trách [Cross-Service Logical Ref -> SVC-01] |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ mời báo giá |
| allow_partial_quotation | BOOLEAN | - | NOT NULL | TRUE | Boolean \| Cho phép NCC báo giá một phần hạng mục |
| submission_deadline | TIMESTAMPTZ | IDX | NOT NULL | - | > NOW() khi phát hành \| Hạn chót nộp báo giá (UTC) |
| current_version_number | INTEGER | - | NOT NULL | 1 | >= 1 \| Phiên bản phát hành hiện tại |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-03 \| Trạng thái RFQ |
| cancel_reason | TEXT | - | NULL | - | Bắt buộc khi CANCELLED \| Lý do hủy RFQ |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 319 -->
#### [Trang 319 / 687]

### ENT-049. Thực thể RFQVersion (Entity: rfq_versions)

**Bảng 268. Hồ sơ thực thể ENT-049 – RFQVersion (Entity Profile: rfq_versions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-049 \| RFQVersion → rfq_versions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Lịch sử (Snapshot) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu chụp bất biến nội dung và thời hạn RFQ ở mỗi lần phát hành hoặc gia hạn/phát hành phụ lục. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 1 via rfq_id] – Thuộc RFQ |

**Bảng 269. Cấu trúc cột bảng `rfq_versions` (RFQVersion Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), UQ(UQ_RFQ_VER), IDX | NOT NULL | - | FK hợp lệ \| RFQ cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| version_number | INTEGER | UQ(UQ_RFQ_VER) | NOT NULL | - | >= 1 \| Số phiên bản |
| submission_deadline | TIMESTAMPTZ | - | NOT NULL | - | UTC \| Hạn nộp tại phiên bản này |
| change_summary | TEXT | - | NULL | - | Text \| Tóm tắt nội dung thay đổi/gia hạn |
| snapshot_json | JSONB | - | NOT NULL | '{}' | JSON \| Bản chụp cấu trúc hạng mục & điều khoản |
| published_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm phát hành phiên bản |

### ENT-050. Thực thể RFQItem (Entity: rfq_items)

**Bảng 270. Hồ sơ thực thể ENT-050 – RFQItem (Entity Profile: rfq_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-050 \| RFQItem → rfq_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Detail) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Mặt hàng mời báo giá trong RFQ; liên kết về từng dòng PR gốc để bảo đảm khả năng tách 1 PR thành nhiều RFQ. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 1 via rfq_id] – Thuộc RFQ; purchase_requisition_items [N : 0..1 via pr_item_id] – Tham chiếu dòng PR gốc |

---

<!-- pdf-page: 320 -->
#### [Trang 320 / 687]

**Bảng 271. Cấu trúc cột bảng `rfq_items` (RFQItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Thuộc RFQ [Intra-DB SQL FK: ON DELETE RESTRICT] |
| pr_item_id | UUID(36) | FK->purchase_requisition_items.id (RESTRICT), IDX | NULL | - | FK dòng PR nguồn \| Truy vết về nhu cầu PR gốc [Intra-DB SQL FK: ON DELETE RESTRICT] |
| catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT) | NULL | - | FK danh mục \| Mặt hàng chuẩn [Intra-DB SQL FK: ON DELETE RESTRICT] |
| line_number | INTEGER | UQ(UQ_RFQ_LINE) | NOT NULL | - | > 0 \| Số thứ tự dòng |
| item_description | VARCHAR(500) | - | NOT NULL | - | Not blank \| Mô tả quy cách kỹ thuật |
| unit_id | UUID(36) | FK->product_units.id (RESTRICT) | NOT NULL | - | FK đơn vị tính \| Đơn vị tính [Intra-DB SQL FK: ON DELETE RESTRICT] |
| requested_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng mời chào giá |
| target_delivery_date | DATE | - | NULL | - | Date \| Ngày giao hàng mong muốn |

### ENT-051. Thực thể RFQSupplier (Entity: rfq_suppliers)

**Bảng 272. Hồ sơ thực thể ENT-051 – RFQSupplier (Entity Profile: rfq_suppliers)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-051 \| RFQSupplier → rfq_suppliers |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Quan hệ (Access Control) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Danh sách nhà cung cấp được mời vào RFQ (phải có BuyerSupplier APPROVED); dùng kiểm tra quyền xem RFQ và nộp báo giá. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 1 via rfq_id] – Thuộc RFQ; buyer_suppliers [N : 1 via buyer_supplier_id] – Quan hệ NCC hợp lệ của Buyer |

**Bảng 273. Cấu trúc cột bảng `rfq_suppliers` (RFQSupplier Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 321 -->
#### [Trang 321 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), UQ(UQ_RFQ_SUP), IDX | NOT NULL | - | FK hợp lệ \| RFQ [Intra-DB SQL FK: ON DELETERESTRICT] |
| buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, UQ(UQ_RFQ_SUP), IDX | NOT NULL | - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) \| NCC được mời [Cross-Service Logical Ref -> SVC-02] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| ID Supplier tương ứng [Cross-Service Logical Ref -> SVC-02] |
| invited_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm gửi lời mời |
| response_status | VARCHAR(30) | IDX | NOT NULL | 'INVITED' | INVITED\|VIEWED\|DEC LINED\|QUOTED \| Trạng thái phản hồi mời |
| decline_reason | TEXT | - | NULL | - | Text \| Lý do từ chối chào giá nếu có |

### ENT-052. Thực thể RFQClarification (Entity: rfq_clarifications)

**Bảng 274. Hồ sơ thực thể ENT-052 – RFQClarification (Entity Profile: rfq_clarifications)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-052 \| RFQClarification → rfq_clarifications |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Q&A) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý câu hỏi làm rõ yêu cầu của Supplier và trả lời công khai/riêng tư của Buyer trong thời hạn RFQ. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 1 via rfq_id] – Thuộc RFQ |

**Bảng 275. Cấu trúc cột bảng `rfq_clarifications` (RFQClarification Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 322 -->
#### [Trang 322 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| RFQ liên quan [Intra-DB SQL FK: ON DELETE RESTRICT] |
| asked_by_supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| NCC đặt câu hỏi [Cross-Service Logical Ref -> SVC-02] |
| question_text | TEXT | - | NOT NULL | - | Not blank \| Nội dung câu hỏi/thông báo |
| answer_text | TEXT | - | NULL | - | Text \| Nội dung trả lời của Buyer |
| visibility | VARCHAR(20) | IDX | NOT NULL | 'PRIVATE' | PRIVATE\|ALL_INVITED \| Hiển thị riêng hay phát tới tất cả NCC được mời |
| answered_by | UUID(36) | REF->SVC-01:users.id | NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Nhân viên mua sắm trả lời [Cross-Service Logical Ref -> SVC-01] |
| created_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm hỏi |
| answered_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm trả lời |

## 10.15. Mô hình báo giá (Quotation Data Model)

Lưu trữ hồ sơ báo giá đa phiên bản bất biến cách ly theo từng nhà cung cấp trên Sơ đồ ERD-09:

### ENT-053. Thực thể Quotation (Entity: quotations)

**Bảng 276. Hồ sơ thực thể ENT-053 – Quotation (Entity Profile: quotations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-053 \| Quotation → quotations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Transaction) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Hồ sơ báo giá chính của một Supplier cho một RFQ; cách ly tuyệt đối khỏi các Supplier cạnh tranh khác. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Isolated |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 1 via rfq_id] – Phản hồi cho RFQ; quotation_versions [1 : N via quotation_id] – Lịch sử các phiên bản nộp báo giá |

---

<!-- pdf-page: 323 -->
#### [Trang 323 / 687]

**Bảng 277. Cấu trúc cột bảng `quotations` (Quotation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Buyer Tenant sở hữu RFQ [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), UQ(UQ_QUO_RFQ_SUP), IDX | NOT NULL | - | FK hợp lệ \| RFQ được báo giá [Intra-DB SQLFK: ON DELETE RESTRICT] |
| buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) \| Quan hệ NCC của Buyer [Cross-Service Logical Ref -> SVC-02] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, UQ(UQ_QUO_RFQ_SUP), IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| NCC nộp báo giá [Cross-Service Logical Ref -> SVC-02] |
| quotation_number | VARCHAR(50) | IDX | NOT NULL | - | Auto-seq \| Mã tham chiếu báo giá |
| current_version_id | UUID(36) | FK->quotation_versions.id (RESTRICT) | NULL | - | FK phiên bản mới nhất \| Phiên bản hiện hành [Intra-DB SQL FK: ON DELETE RESTRICT] |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-04 \| Trạng thái báo giá |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-054. Thực thể QuotationVersion (Entity: quotation_versions)

**Bảng 278. Hồ sơ thực thể ENT-054 – QuotationVersion (Entity Profile: quotation_versions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-054 \| QuotationVersion → quotation_versions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Lịch sử (Snapshot) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Phiên bản cụ thể bất biến của báo giá tại thời điểm nộp; chấm điểm đánh giá luôn gắn chặt vào quotation_version_id. |

---

<!-- pdf-page: 324 -->
#### [Trang 324 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Isolated |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | quotations [N : 1 via quotation_id] – Thuộc Quotation; quotation_items [1 : N via quotation_version_id] – Chi tiết đơn giá từng mặt hàng |

**Bảng 279. Cấu trúc cột bảng `quotation_versions` (QuotationVersion Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| quotation_id | UUID(36) | FK->quotations.id (RESTRICT), UQ(UQ_QUO_VER), IDX | NOT NULL | - | FK hợp lệ \| Báo giá cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| version_number | INTEGER | UQ(UQ_QUO_VER) | NOT NULL | - | >= 1 \| Số phiên bản (1, 2...) |
| rfq_version_number | INTEGER | - | NOT NULL | - | >= 1 \| Phiên bản RFQ mà báo giá này trả lời |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ báo giá |
| subtotal_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng trước thuế/chiết khấu |
| discount_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Chiết khấu tổng |
| tax_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng thuế |
| total_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng giá trị chào thầu |
| payment_terms | VARCHAR(120) | - | NULL | - | Text \| Điều kiện thanh toán đề xuất |
| validity_until | DATE | - | NULL | - | Date \| Hiệu lực báo giá |
| submitted_at | TIMESTAMPTZ | IDX | NULL | - | <= rfq.submission_deadline \| Thời điểm nộp chính thức |
| submitted_by_accoun t_id | UUID(36) | REF->SVC-01:users.id | NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người nộp phía NCC [Cross-Service Logical Ref -> SVC-01] |

### ENT-055. Thực thể QuotationItem (Entity: quotation_items)

**Bảng 280. Hồ sơ thực thể ENT-055 – QuotationItem (Entity Profile: quotation_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-055 \| QuotationItem → quotation_items |

---

<!-- pdf-page: 325 -->
#### [Trang 325 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Detail) (ERD-09) |
| Mục đích nghiệp vụ (Business Purpose) | Chi tiết đơn giá, thuế, chiết khấu, số lượng có thể đáp ứng và thời gian giao hàng của từng dòng RFQ trong một phiên bản báo giá. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Isolated |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | quotation_versions [N : 1 via quotation_version_id] – Thuộc QuotationVersion; rfq_items [N : 1 via rfq_item_id] – Ánh xạ về dòng RFQ |

**Bảng 281. Cấu trúc cột bảng `quotation_items` (QuotationItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| quotation_version_id | UUID(36) | FK->quotation_versions.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên bản báo giá [Intra-DB SQLFK: ON DELETE RESTRICT] |
| rfq_item_id | UUID(36) | FK->rfq_items.id (RESTRICT), UQ(UQ_QITEM_VER_RFQITEM), IDX | NOT NULL | - | FK hợp lệ \| Dòng RFQ được báo giá [Intra-DB SQL FK: ON DELETE RESTRICT] |
| quoted_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng chào giá (hỗ trợ chào một phần nếu RFQ cho phép) |
| unit_price | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Đơn giá chào |
| discount_pct | NUMERIC(5,2) | - | NOT NULL | 0.00 | 0..100; CHECK (discount_pct BETWEEN 0 AND 100) [CHK_QUO_DISC_PCT] \| Tỷ lệ chiết khấu dòng (%) |
| tax_rate_pct | NUMERIC(5,2) | - | NOT NULL | 0.00 | 0..100; CHECK (tax_rate_pct BETWEEN 0 AND 100) [CHK_QUO_TAX_PCT] \| Thuế suất VAT (%) |
| line_total | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Thành tiền sau chiết khấu & thuế |
| lead_time_days | INTEGER | - | NOT NULL | - | >= 0 \| Thời gian giao hàng cam kết (ngày) |
| notes | TEXT | - | NULL | - | Text \| Ghi chú kỹ thuật/bảo hành |

---

<!-- pdf-page: 326 -->
#### [Trang 326 / 687]

## 10.16. Mô hình đánh giá và lựa chọn (Evaluation and Award Data Model)


![Hình 80. Sơ đồ ERD nhóm Đánh giá và Lựa chọn nhà cung cấp (Evaluation and Award ERD) [DIAG-ERD-10]](./assets/DIAG-ERD-10_fig080.jpeg)

**Hình 80. Sơ đồ ERD nhóm Đánh giá và Lựa chọn nhà cung cấp (Evaluation and Award ERD) [DIAG-ERD-10]**

Hỗ trợ chấm điểm trọng số gắn chính xác quotation_version_id và phân bổ khối lượng cho một hoặc nhiều nhà cung cấp (supplier_award_items).

### ENT-056. Thực thể EvaluationCriteria (Entity: evaluation_criteria)

**Bảng 282. Hồ sơ thực thể ENT-056 – EvaluationCriteria (Entity Profile: evaluation_criteria)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-056 \| EvaluationCriteria → evaluation_criteria |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Cấu hình (Config) (ERD-10) |

---

<!-- pdf-page: 327 -->
#### [Trang 327 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Bộ tiêu chí chấm điểm báo giá theo trọng số (Giá, Chất lượng, Thời gian giao hàng, Điều kiện thanh toán, Hiệu suất lịch sử). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 0..1 via rfq_id] – Áp dụng cho RFQ |

**Bảng 283. Cấu trúc cột bảng `evaluation_criteria` (EvaluationCriteria Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NULL | - | NULL = mẫu chuẩn Tenant \| Gắn riêng cho RFQ hoặc mẫu chung [Intra-DB SQL FK: ON DELETE RESTRICT] |
| criteria_type | VARCHAR(30) | - | NOT NULL | - | PRICE\|QUALITY\|DELIV ERY_TIME\|PAYMENT_TERMS\|SUPPLIER_HIST ORY\|CUSTOM \| Nhóm tiêu chí |
| name | VARCHAR(120) | - | NOT NULL | - | Not blank \| Tên tiêu chí |
| weight_pct | NUMERIC(5,2) | - | NOT NULL | - | 0 < weight_pct <= 100 (CHECK CHK_CRIT_WEIGHT); tổng RFQ=100 \| Trọng số (%) |
| max_score | NUMERIC(5,2) | - | NOT NULL | 100.00 | > 0 (CHECK CHK_CRIT_MAX_SCORE) \| Thang điểm tối đa |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |

### ENT-057. Thực thể QuotationEvaluation (Entity: quotation_evaluations)

**Bảng 284. Hồ sơ thực thể ENT-057 – QuotationEvaluation (Entity Profile: quotation_evaluations)**

Thuộc tính thực thể (Entity Metadata) Đặc tả chi tiết (Specification)

---

<!-- pdf-page: 328 -->
#### [Trang 328 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-057 \| QuotationEvaluation → quotation_evaluations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Transaction) (ERD-10) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu bảng chấm điểm chi tiết của cán bộ đánh giá cho từng phiên bản báo giá theo tiêu chí. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | quotation_versions [N : 1 via quotation_version_id] – Chấm điểm phiên bản báo giá; evaluation_criteria [N : 1 via criteria_id] – Theo tiêu chí |

**Bảng 285. Cấu trúc cột bảng `quotation_evaluations` (QuotationEvaluation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| RFQ [Intra-DB SQL FK: ON DELETERESTRICT] |
| quotation_version_id | UUID(36) | FK->quotation_versions.id (RESTRICT), UQ(UQ_EVAL_VER_CRIT_USER), IDX | NOT NULL | - | FK hợp lệ \| Đúng phiên bản báo giá được chấm [Intra-DB SQL FK: ON DELETE RESTRICT] |
| criteria_id | UUID(36) | FK->evaluation_criteria.id (RESTRICT), UQ(UQ_EVAL_VER_CRIT_USER), IDX | NOT NULL | - | FK hợp lệ \| Tiêu chí đánh giá [Intra-DB SQLFK: ON DELETE RESTRICT] |
| evaluator_user_id | UUID(36) | REF->SVC-01:users.id, UQ(UQ_EVAL_VER_CRIT_USER), IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người chấm điểm [Cross-Service Logical Ref -> SVC-01] |
| raw_score | NUMERIC(6,2) | - | NOT NULL | - | 0 <= raw_score <= max_score; CHECK (raw_score >= 0) [CHK_EVAL_RAW_SCORE] \| Điểm thành phần |
| weighted_score | NUMERIC(6,2) | - | NOT NULL | - | >= 0 \| Điểm quy đổi trọng số |
| rationale | TEXT | - | NULL | - | Text \| Nhận xét đánh giá |
| is_stale | BOOLEAN | - | NOT NULL | FALSE | Boolean \| Đánh dấu cũ nếu RFQ mở gia hạn lại |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |

---

<!-- pdf-page: 329 -->
#### [Trang 329 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-058. Thực thể SupplierAward (Entity: supplier_awards)

**Bảng 286. Hồ sơ thực thể ENT-058 – SupplierAward (Entity Profile: supplier_awards)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-058 \| SupplierAward → supplier_awards |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Transaction) (ERD-10) |
| Mục đích nghiệp vụ (Business Purpose) | Quyết định lựa chọn nhà cung cấp cho RFQ (hỗ trợ trao 1 nhà cung cấp hoặc phân bổ nhiều nhà cung cấp) kèm phê duyệt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | rfqs [N : 1 via rfq_id] – Thuộc RFQ; supplier_award_items [1 : N via supplier_award_id] – Phân bổ từng hạng mục cho từng NCC |

**Bảng 287. Cấu trúc cột bảng `supplier_awards` (SupplierAward Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_AWARD_NUM ), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| award_number | VARCHAR(50) | UQ(UQ_AWARD_NUM ), IDX | NOT NULL | - | Auto-seq \| Mã quyết định trao thầu |
| rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| RFQ nguồn [Intra-DB SQL FK: ON DELETE RESTRICT] |
| selection_rationale | TEXT | - | NOT NULL | - | Not blank \| Lý do lựa chọn nhà cung cấp (bắt buộc để kiểm toán) |
| total_awarded_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng giá trị trao thầu |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | DRAFT\|PENDING_APP ROVAL\|APPROVED\|RE JECTED\|CANCELLED \| Trạng thái phê duyệt trao thầu |

---

<!-- pdf-page: 330 -->
#### [Trang 330 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| approved_by | UUID(36) | REF->SVC-01:users.id | NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người phê duyệt cuối [Cross-Service Logical Ref -> SVC-01] |
| approved_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm duyệt trao thầu |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-059. Thực thể SupplierAwardItem (Entity: supplier_award_items)

**Bảng 288. Hồ sơ thực thể ENT-059 – SupplierAwardItem (Entity Profile: supplier_award_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-059 \| SupplierAwardItem → supplier_award_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-03 → db_procurement \| Nhóm: Giao dịch (Detail) (ERD-10) |
| Mục đích nghiệp vụ (Business Purpose) | Chi tiết phân bổ khối lượng trúng thầu cho từng Supplier theo từng dòng RFQ (hỗ trợ Split Award giữa nhiều NCC). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (tenant_id NOT NULL) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | supplier_awards [N : 1 via supplier_award_id] – Thuộc SupplierAward; purchase_order_items [1 : N via award_item_id] – Sinh dòng PO tương ứng |

**Bảng 289. Cấu trúc cột bảng `supplier_award_items` (SupplierAwardItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| supplier_award_id | UUID(36) | FK->supplier_awards.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Quyết định Award [Intra-DB SQLFK: ON DELETE RESTRICT] |
| rfq_item_id | UUID(36) | FK->rfq_items.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Hạng mục RFQ [Intra-DB SQL FK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 331 -->
#### [Trang 331 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| quotation_item_id | UUID(36) | FK->quotation_items.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Dòng báo giá trúng thầu [Intra-DB SQL FK: ON DELETERESTRICT] |
| buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp được chọn [Cross-Service Logical Ref -> SVC-02] |
| awarded_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng trao cho NCC này |
| po_created_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | <= awarded_qty; CHECK (po_created_qty >= 0 AND po_created_qty <= awarded_qty) [CHK_AWD_PO_QTY] \| Số lượng đã chuyển thành PO (chống tạo PO trùng) |
| awarded_unit_price | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Đơn giá chốt theo báo giá |
| awarded_line_total | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Giá trị trao thầu dòng |

---

<!-- pdf-page: 332 -->
#### [Trang 332 / 687]

## 10.17. Mô hình PO (Purchase Order Data Model)


![Hình 81. Sơ đồ ERD nhóm Đơn đặt hàng và Hợp đồng (Purchase Order and Contract ERD) [DIAG-ERD-11]](./assets/DIAG-ERD-11_fig081.jpeg)

**Hình 81. Sơ đồ ERD nhóm Đơn đặt hàng và Hợp đồng (Purchase Order and Contract ERD) [DIAG-ERD-11]**

### ENT-062. Thực thể PurchaseOrder (Entity: purchase_orders)

**Bảng 290. Hồ sơ thực thể ENT-062 – PurchaseOrder (Entity Profile: purchase_orders)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-062 \| PurchaseOrder → purchase_orders |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-05 → db_order \| Nhóm: Giao dịch (Transaction) (ERD-11) |
| Mục đích nghiệp vụ (Business Purpose) | Đơn đặt hàng chính thức sinh từ SupplierAward, hợp đồng khung hoặc mua sắm trực tiếp/khẩn cấp hợp lệ. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |

---

<!-- pdf-page: 333 -->
#### [Trang 333 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Quan hệ nội bộ & Logical Ref | purchase_order_items [1 : N v |

purchase_order_items [1 : N via po_id] – Các dòng hàng hóa/dịch vụ của PO; purchase_order_revisions [1 : N via po_id] – Lịch sử phiên bản chỉnh sửa PO; goods_receipts [1 : N via po_id] – Nhiều đợt giao nhận hàng; supplier_invoices [1 : N via po_id] – Nhiều hóa đơn gắn với PO

**Bảng 291. Cấu trúc cột bảng `purchase_orders` (PurchaseOrder Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PO_NUMBER), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| po_number | VARCHAR(50) | UQ(UQ_PO_NUMBER), IDX | NOT NULL | - | Auto-seq PO-YYYY-NNNN \| Số đơn đặt hàng duy nhất |
| buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) \| Quan hệ NCC của Buyer [Cross-Service Logical Ref -> SVC-02] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp nhận PO [Cross-Service Logical Ref -> SVC-02] |
| award_id | UUID(36) | REF->SVC-03:supplier_awards.id, IDX | NULL | - | Logical UUID -> SVC-03:supplier_awards.id (Không FK SQL xuyên DB) \| Kết quả trao thầu nguồn [Cross-Service Logical Ref -> SVC-03] |
| contract_id | UUID(36) | FK->contracts.id (RESTRICT), IDX | NULL | - | FK tùy chọn \| Hợp đồng liên kết (nếu có) [Intra-DB SQL FK: ON DELETE RESTRICT] |
| budget_id | UUID(36) | REF->SVC-07:budgets.id, IDX | NULL | - | Logical UUID -> SVC-07:budgets.id (Không FK SQL xuyên DB) \| Ngân sách cam kết [Cross-Service Logical Ref -> SVC-07] |
| delivery_branch_id | UUID(36) | REF->SVC-01:company_branches. id | NOT NULL | - | Logical UUID -> SVC-01:company_branches. id (Không FK SQL xuyên DB) \| Kho/Chi nhánh nhận hàng [Cross-Service Logical Ref -> SVC-01] |
| po_source_type | VARCHAR(30) | - | NOT NULL | 'FROM_AWARD' | FROM_AWARD\|DIREC T_PURCHASE\|EMERGE NCY\|CALL_OFF_CONTRACT \| Nguồn gốc lập PO |

---

<!-- pdf-page: 334 -->
#### [Trang 334 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Đơn vị tiền tệ |
| total_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | >= 0 \| Tổng giá trị đơn hàng |
| payment_terms | VARCHAR(120) | - | NOT NULL | 'NET_30' | Not blank \| Điều kiện thanh toán |
| expected_delivery_date | DATE | IDX | NOT NULL | - | Date \| Ngày giao hàng cam kết |
| current_revision_number | INTEGER | - | NOT NULL | 1 | >= 1 \| Số phiên bản sửa đổi PO |
| acknowledged_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm NCC xác nhận PO |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-05 \| Trạng thái PO |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-063. Thực thể PurchaseOrderItem (Entity: purchase_order_items)

**Bảng 292. Hồ sơ thực thể ENT-063 – PurchaseOrderItem (Entity Profile: purchase_order_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-063 \| PurchaseOrderItem → purchase_order_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-05 → db_order \| Nhóm: Giao dịch (Detail) (ERD-11) |
| Mục đích nghiệp vụ (Business Purpose) | Dòng hàng hóa trên PO; lưu lũy kế received_pending_qc_qty, accepted_qty, rejected_qty, invoiced_qty phục vụ kiểm soát giao nhận nhiều đợt và đối chiếu 3 bên. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | purchase_orders [N : 1 via po_id] – Thuộc PurchaseOrder |

**Bảng 293. Cấu trúc cột bảng `purchase_order_items` (PurchaseOrderItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 335 -->
#### [Trang 335 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| po_id | UUID(36) | FK->purchase_orders.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| PO cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| award_item_id | UUID(36) | REF->SVC-03:supplier_award_items.id, IDX | NULL | - | Logical UUID -> SVC-03:supplier_award_items.id (Không FK SQL xuyên DB) \| Dòng trao thầu nguồn [Cross-Service Logical Ref -> SVC-03] |
| pr_item_id | UUID(36) | REF->SVC-03:purchase_requisitio n_items.id, IDX | NULL | - | Logical UUID -> SVC-03:purchase_requisitio n_items.id (Không FK SQL xuyên DB) \| Dòng PR nguồn (khi mua trực tiếp) [Cross-Service Logical Ref -> SVC-03] |
| catalog_item_id | UUID(36) | REF->SVC-03:catalog_items.id | NULL | - | Logical UUID -> SVC-03:catalog_items.id (Không FK SQL xuyên DB) \| Mặt hàng [Cross-Service Logical Ref -> SVC-03] |
| line_number | INTEGER | UQ(UQ_PO_LINE) | NOT NULL | - | > 0 \| Số thứ tự dòng |
| item_description | VARCHAR(500) | - | NOT NULL | - | Not blank \| Mô tả mặt hàng |
| unit_id | UUID(36) | REF->SVC-03:product_units.id | NOT NULL | - | Logical UUID -> SVC-03:product_units.id (Không FK SQL xuyên DB) \| Đơn vị tính [Cross-Service Logical Ref -> SVC-03] |
| ordered_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng đặt hàng |
| received_pending_qc_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | >= 0 \| Số lượng đã nhận đang chờ QC |
| accepted_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | >= 0 \| Số lượng đạt QC cho phép nhập/đối chiếu hóa đơn |
| rejected_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | >= 0 \| Số lượng lỗi bị từ chối |
| invoiced_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | >= 0 \| Số lượng đã lập hóa đơn hợp lệ |
| unit_price | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Đơn giá cam kết |
| tax_rate_pct | NUMERIC(5,2) | - | NOT NULL | 0.00 | 0..100; CHECK (tax_rate_pct BETWEEN 0 AND 100) [CHK_PO_TAX_PCT] \| Thuế suất (%) |
| line_total | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Tổng thành tiền dòng |

---

<!-- pdf-page: 336 -->
#### [Trang 336 / 687]

### ENT-064. Thực thể PurchaseOrderRevision (Entity: purchase_order_revisions)

**Bảng 294. Hồ sơ thực thể ENT-064 – PurchaseOrderRevision (Entity Profile: purchase_order_revisions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-064 \| PurchaseOrderRevision → purchase_order_revisions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-05 → db_order \| Nhóm: Lịch sử (Snapshot) (ERD-11) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu bản chụp bất biến từng phiên bản PO phát hành/sửa đổi để truy vết và đối chiếu xác nhận của Supplier. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | purchase_orders [N : 1 via po_id] – Thuộc PurchaseOrder |

**Bảng 295. Cấu trúc cột bảng `purchase_order_revisions` (PurchaseOrderRevision Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| po_id | UUID(36) | FK->purchase_orders.id (RESTRICT), UQ(UQ_PO_REV), IDX | NOT NULL | - | FK hợp lệ \| PO cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| revision_number | INTEGER | UQ(UQ_PO_REV) | NOT NULL | - | >= 1 \| Số phiên bản |
| change_reason | TEXT | - | NULL | - | Bắt buộc từ revision >= 2 \| Lý do chỉnh sửa PO |
| snapshot_json | JSONB | - | NOT NULL | '{}' | JSON \| Dữ liệu PO và dòng hàng tại phiên bản |
| created_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm tạo phiên bản |
| created_by | UUID(36) | - | NULL | - | UUID \| Người tạo |

## 10.18. Mô hình hợp đồng (Contract Data Model)

Quản lý hợp đồng khung trước PO và hợp đồng đơn hàng kèm giá trị trần, thời hạn và lịch sử phiên bản trên Sơ đồ ERD-11:

### ENT-060. Thực thể Contract (Entity: contracts)

**Bảng 296. Hồ sơ thực thể ENT-060 – Contract (Entity Profile: contracts)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-060 \| Contract → contracts |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-05 → db_order \| Nhóm: Giao dịch (Transaction) (ERD-11) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý hợp đồng mua sắm (hợp đồng khung có trước PO hoặc hợp đồng gắn PO), giá trị trần, thời hạn, điều khoản, gia hạn và chấm dứt. |

---

<!-- pdf-page: 337 -->
#### [Trang 337 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | contract_versions [1 : N via contract_id] – Quản lý phiên bản sửa đổi/gia hạn; purchase_orders [1 : N via contract_id] – Các PO phát hành theo hợp đồng |

**Bảng 297. Cấu trúc cột bảng `contracts` (Contract Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_CON_NUMBER ), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| contract_number | VARCHAR(50) | UQ(UQ_CON_NUMBER ), IDX | NOT NULL | - | Auto-seq CON-YYYY-NNNN \| Số hợp đồng |
| title | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tên/trích yếu hợp đồng |
| buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) \| Quan hệ NCC của Buyer [Cross-Service Logical Ref -> SVC-02] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| ID Supplier [Cross-Service Logical Ref -> SVC-02] |
| contract_type | VARCHAR(30) | IDX | NOT NULL | 'STANDARD' | MASTER_FRAMEWORK \|STANDARD\|SERVICE_SLA \| Hợp đồng khung (trước PO) hay hợp đồng đơn hàng |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ hợp đồng |
| max_value_amount | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Giá trị trần hợp đồng |
| consumed_value_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | <= max_value_amount; CHECK (consumed_value_amount >= 0 AND consumed_value_amount <= max_value_amount) [CHK_CON_CAP] \| Tổng giá trị PO đã giải tỏa theo hợp đồng |
| start_date | DATE | IDX | NOT NULL | - | <= end_date \| Ngày bắt đầu hiệu lực |
| end_date | DATE | IDX | NOT NULL | - | >= start_date \| Ngày hết hạn |

---

<!-- pdf-page: 338 -->
#### [Trang 338 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| current_version_number | INTEGER | - | NOT NULL | 1 | >= 1 \| Phiên bản điều khoản hiện tại |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-06 \| Trạng thái hợp đồng |
| termination_reason | TEXT | - | NULL | - | Bắt buộc khi TERMINATED \| Lý do chấm dứt sớm |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-061. Thực thể ContractVersion (Entity: contract_versions)

**Bảng 298. Hồ sơ thực thể ENT-061 – ContractVersion (Entity Profile: contract_versions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-061 \| ContractVersion → contract_versions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-05 → db_order \| Nhóm: Lịch sử (Snapshot) (ERD-11) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu lịch sử phiên bản điều khoản, gia hạn thời gian hoặc tăng giảm giá trị trần hợp đồng (tài liệu đính kèm liên kết qua document_links). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | contracts [N : 1 via contract_id] – Thuộc Contract |

**Bảng 299. Cấu trúc cột bảng `contract_versions` (ContractVersion Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| contract_id | UUID(36) | FK->contracts.id (RESTRICT), UQ(UQ_CON_VER), IDX | NOT NULL | - | FK hợp lệ \| Hợp đồng cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| version_number | INTEGER | UQ(UQ_CON_VER) | NOT NULL | - | >= 1 \| Số phiên bản |

---

<!-- pdf-page: 339 -->
#### [Trang 339 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| terms_summary | TEXT | - | NOT NULL | - | Not blank \| Tóm tắt điều khoản / phụ lục |
| effective_from | DATE | - | NOT NULL | - | Date \| Ngày hiệu lực bản sửa đổi |
| effective_to | DATE | - | NOT NULL | - | >= effective_from \| Ngày kết thúc hiệu lực |
| max_value_amount | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Giá trị trần tại phiên bản |
| created_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Ngày tạo phiên bản |
| created_by | UUID(36) | - | NULL | - | UUID \| Người tạo |

## 10.19. Mô hình nhận hàng và Snapshot PO (Goods Receiving & Snapshot Data Model)


![Hình 82. Sơ đồ ERD nhóm Nhận hàng, Kiểm tra chất lượng và Trả hàng (Receiving, QC and Return ERD) [DIAG-ERD-12]](./assets/DIAG-ERD-12_fig082.jpeg)

**Hình 82. Sơ đồ ERD nhóm Nhận hàng, Kiểm tra chất lượng và Trả hàng (Receiving, QC and Return ERD) [DIAG-ERD-12]**

### ENT-065. Thực thể GoodsReceipt (Entity: goods_receipts)

**Bảng 300. Hồ sơ thực thể ENT-065 – GoodsReceipt (Entity Profile: goods_receipts)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-065 \| GoodsReceipt → goods_receipts |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Giao dịch (Transaction) (ERD-12) |
| Mục đích nghiệp vụ (Business Purpose) | Phiếu nhận hàng xác nhận từng đợt giao hàng thực tế tại kho/chi nhánh cho một PO. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |

---

<!-- pdf-page: 340 -->
#### [Trang 340 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Quan hệ nội bộ & Logical Ref | purchase_orders [N : 1 via po |

goods_receipt_items [1 : N via gr_id] – Chi tiết số lượng từng dòng;

quality_inspections [1 : 0..1 via gr_id] – Phiếu kiểm tra chất lượng

**Bảng 301. Cấu trúc cột bảng `goods_receipts` (GoodsReceipt Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_GR_NUMBER), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| gr_number | VARCHAR(50) | UQ(UQ_GR_NUMBER), IDX | NOT NULL | - | Auto-seq GR-YYYY-NNNN \| Số phiếu nhận hàng |
| po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NOT NULL | - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) \| PO được giao [Cross-Service Logical Ref -> SVC-05] |
| received_by_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người lập phiếu nhận [Cross-Service Logical Ref -> SVC-01] |
| received_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm nhận hàng thực tế |
| delivery_note_number | VARCHAR(80) | - | NULL | - | Text \| Số phiếu giao hàng của NCC |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-07 \| Trạng thái phiếu nhận |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-066. Thực thể GoodsReceiptItem (Entity: goods_receipt_items)

**Bảng 302. Hồ sơ thực thể ENT-066 – GoodsReceiptItem (Entity Profile: goods_receipt_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-066 \| GoodsReceiptItem → goods_receipt_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Giao dịch (Detail) (ERD-12) |

---

<!-- pdf-page: 341 -->
#### [Trang 341 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Số lượng nhận thực tế, đạt chuẩn và bị từ chối trên từng dòng PO trong một đợt giao hàng. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | goods_receipts [N : 1 via gr_id] – Thuộc GoodsReceipt; purchase_order_items [N : 1 via po_item_id] – Cập nhật lũy kế dòng PO |

**Bảng 303. Cấu trúc cột bảng `goods_receipt_items` (GoodsReceiptItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| gr_id | UUID(36) | FK->goods_receipts.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiếu nhận hàng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| po_item_id | UUID(36) | REF->SVC-05:purchase_order_items.id, IDX | NOT NULL | - | Logical UUID -> SVC-05:purchase_order_items.id (Không FK SQL xuyên DB) \| Dòng PO tương ứng [Cross-Service Logical Ref -> SVC-05] |
| received_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng giao đợt này |
| accepted_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | <= received_qty; CHECK (accepted_qty >= 0 AND accepted_qty <= received_qty) [CHK_GR_ACC_QTY] \| Số lượng đạt sau QC |
| rejected_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | accepted + rejected <= received; CHECK (rejected_qty >= 0 AND accepted_qty + rejected_qty <= received_qty) [CHK_GR_REJ_QTY] \| Số lượng lỗi/từ chối |
| notes | TEXT | - | NULL | - | Text \| Ghi chú tình trạng bao bì/hàng hóa |

### ENT-096. Thực thể POReceivingSnapshot (Entity: po_receiving_snapshots)

**Bảng 304. Hồ sơ thực thể ENT-096 – POReceivingSnapshot (Entity Profile: po_receiving_snapshots)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-096 \| POReceivingSnapshot → po_receiving_snapshots |

---

<!-- pdf-page: 342 -->
#### [Trang 342 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Read Projection (Eventual Sync in db_warehouse) (ERD-12) |
| Mục đích nghiệp vụ (Business Purpose) | Bản chiếu các dòng PO đang mở giao hàng đồng bộ qua Kafka vào db_warehouse giúp nhân viên kho kiểm tra nhanh lượng đặt còn lại trước khi tạo GR. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (SVC-06 Warehouse DB) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

**Bảng 305. Cấu trúc cột bảng `po_receiving_snapshots` (POReceivingSnapshot Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-01 \| Tenant sở hữu |
| po_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-05 \| ID PO |
| po_item_id | UUID(36) | UQ(UQ_WH_POITEM_SNAP), IDX | NOT NULL | - | Logical UUID -> SVC-05 \| ID dòng PO |
| supplier_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-02 \| Nhà cung cấp giao hàng |
| revision_number | INTEGER | - | NOT NULL | 1 | >= 1 \| Revision PO mới nhất |
| ordered_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng đặt hàng |
| remaining_receivable_qty | NUMERIC(18,4) | - | NOT NULL | - | >= 0 (CHECK CHK_WH_REM_QTY) \| Số lượng còn được phép nhận |
| po_status | VARCHAR(30) | IDX | NOT NULL | - | PO Status \| Trạng thái PO (ISSUED/PARTIALLY_RECEIVED) |
| synced_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Mốc cập nhật |

## 10.20. Mô hình kiểm tra chất lượng (Quality Inspection Data Model)

Biên bản kiểm định chất lượng gắn 1:1 với Phiếu nhận hàng trên Sơ đồ ERD-12; mỗi dòng kiểm tra bắt buộc tuân thủ ràng buộc CHK_QC_SUM_QTY (passed_qty + failed_qty = inspected_qty, không tồn tại phần chưa phân loại):

### ENT-067. Thực thể QualityInspection (Entity: quality_inspections)

**Bảng 306. Hồ sơ thực thể ENT-067 – QualityInspection (Entity Profile: quality_inspections)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-067 \| QualityInspection → quality_inspections |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Giao dịch (Transaction) (ERD-12) |

---

<!-- pdf-page: 343 -->
#### [Trang 343 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Biên bản kiểm tra chất lượng (QC) hàng hóa tiếp nhận từ Goods Receipt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | goods_receipts [1 : 1 via gr_id] – Kiểm định cho GoodsReceipt; quality_inspection_items [1 : N via qc_id] – Chi tiết kết quả từng mặt hàng |

**Bảng 307. Cấu trúc cột bảng `quality_inspections` (QualityInspection Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_QC_NUMBER), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| qc_number | VARCHAR(50) | UQ(UQ_QC_NUMBER), IDX | NOT NULL | - | Auto-seq QC-YYYY-NNNN \| Mã biên bản QC |
| gr_id | UUID(36) | FK->goods_receipts.id (RESTRICT), UQ(UQ_QC_GR), IDX | NOT NULL | - | FK hợp lệ \| Phiếu nhận hàng được kiểm [Intra-DB SQL FK: ON DELETERESTRICT] |
| inspector_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người kiểm tra chất lượng [Cross-Service Logical Ref -> SVC-01] |
| inspected_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm hoàn tất kiểm tra |
| overall_result | VARCHAR(30) | IDX | NOT NULL | - | PASSED\|PARTIAL_FAIL \|FAILED \| Kết luận QC tổng thể |
| summary | TEXT | - | NULL | - | Text \| Nhận xét kiểm định |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 344 -->
#### [Trang 344 / 687]

### ENT-068. Thực thể QualityInspectionItem (Entity: quality_inspection_items)

**Bảng 308. Hồ sơ thực thể ENT-068 – QualityInspectionItem (Entity Profile: quality_inspection_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-068 \| QualityInspectionItem → quality_inspection_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Giao dịch (Detail) (ERD-12) |
| Mục đích nghiệp vụ (Business Purpose) | Ghi nhận chi tiết số lượng đạt/hỏng và mã lỗi cho từng dòng hàng trong phiếu nhận hàng. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | quality_inspections [N : 1 via qc_id] – Thuộc QualityInspection |

**Bảng 309. Cấu trúc cột bảng `quality_inspection_items` (QualityInspectionItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| qc_id | UUID(36) | FK->quality_inspections.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Biên bản QC [Intra-DB SQL FK: ON DELETE RESTRICT] |
| gr_item_id | UUID(36) | FK->goods_receipt_items.i d (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Dòng phiếu nhận hàng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| inspected_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng kiểm tra |
| passed_qty | NUMERIC(18,4) | - | NOT NULL | - | >= 0 \| Số lượng đạt |
| failed_qty | NUMERIC(18,4) | - | NOT NULL | - | passed_qty + failed_qty = inspected_qty (NUMERIC(18,4), khớp CHK_QC_SUM_QTY); CHECK (failed_qty >= 0 AND passed_qty + failed_qty = inspected_qty) [CHK_QC_SUM_QTY] \| Số lượng không đạt |
| defect_code | VARCHAR(60) | - | NULL | - | DAMAGED\|WRONG_S PEC\|EXPIRED\|SHORTAGE \| Phân loại lỗi |
| defect_notes | TEXT | - | NULL | - | Text \| Mô tả lỗi chi tiết |

## 10.21. Mô hình trả hàng (Purchase Return Data Model)

Phiếu hoàn trả hàng không đạt chất lượng cho nhà cung cấp trên Sơ đồ ERD-12:

---

<!-- pdf-page: 345 -->
#### [Trang 345 / 687]

### ENT-069. Thực thể PurchaseReturn (Entity: purchase_returns)

**Bảng 310. Hồ sơ thực thể ENT-069 – PurchaseReturn (Entity Profile: purchase_returns)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-069 \| PurchaseReturn → purchase_returns |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Giao dịch (Transaction) (ERD-12) |
| Mục đích nghiệp vụ (Business Purpose) | Phiếu trả hàng cho nhà cung cấp đối với hàng hóa không đạt chất lượng hoặc giao nhầm từ Goods Receipt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | purchase_return_items [1 : N via purchase_return_id] – Chi tiết hàng trả lại |

**Bảng 311. Cấu trúc cột bảng `purchase_returns` (PurchaseReturn Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_RET_NUMBER) , IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| return_number | VARCHAR(50) | UQ(UQ_RET_NUMBER) , IDX | NOT NULL | - | Auto-seq PRN-YYYY-NNNN \| Mã phiếu trả hàng |
| po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NOT NULL | - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) \| PO gốc [Cross-Service Logical Ref -> SVC-05] |
| gr_id | UUID(36) | FK->goods_receipts.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiếu nhận hàng phát sinh lỗi [Intra-DB SQL FK: ON DELETE RESTRICT] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp nhận hoàn trả [Cross-Service Logical Ref -> SVC-02] |
| reason | TEXT | - | NOT NULL | - | Not blank \| Lý do trả hàng |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | DRAFT\|ISSUED\|SHIPPE D\|ACKNOWLEDGED_B Y_SUPPLIER\|COMPLETED \| Trạng thái trả hàng |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |

---

<!-- pdf-page: 346 -->
#### [Trang 346 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-070. Thực thể PurchaseReturnItem (Entity: purchase_return_items)

**Bảng 312. Hồ sơ thực thể ENT-070 – PurchaseReturnItem (Entity Profile: purchase_return_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-070 \| PurchaseReturnItem → purchase_return_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-06 → db_warehouse \| Nhóm: Giao dịch (Detail) (ERD-12) |
| Mục đích nghiệp vụ (Business Purpose) | Chi tiết số lượng mặt hàng trả về nhà cung cấp gắn đúng dòng hàng bị từ chối trong GR. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | purchase_returns [N : 1 via purchase_return_id] – Thuộc PurchaseReturn |

**Bảng 313. Cấu trúc cột bảng `purchase_return_items` (PurchaseReturnItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| purchase_return_id | UUID(36) | FK->purchase_returns.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiếu trả hàng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| gr_item_id | UUID(36) | FK->goods_receipt_items.i d (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Dòng phiếu nhận hàng nguồn [Intra-DB SQL FK: ON DELETE RESTRICT] |
| return_qty | NUMERIC(18,4) | - | NOT NULL | - | 0 < return_qty <= gr_item.rejected_qty; CHECK (return_qty > 0) [CHK_RET_QTY_POS] \| Số lượng hoàn trả |
| resolution_action | VARCHAR(30) | - | NOT NULL | 'REPLACEMENT' | REPLACEMENT\|CREDIT _NOTE\|REFUND \| Phương án xử lý bù hàng hoặc giảm trừ hóa đơn |

---

<!-- pdf-page: 347 -->
#### [Trang 347 / 687]

## 10.22. Mô hình hóa đơn, đối chiếu và Read Snapshots (Invoice, Matching & Projection Data Model)

Nhóm thực thể tài chính tách bạch rõ trạng thái vòng đời chứng từ trên supplier_invoices.status (SM-08:

MATCHING_PENDING, DISCREPANCY_HOLD, MATCHED, APPROVED...) khỏi kết luận từng phiên đối chiếu trên invoice_matchings.matching_status (PENDING, MATCHED, VARIANCE_DETECTED, OVERRIDDEN, REJECTED — xem bảng ánh xạ 1-1 tại Mục 6.2.16 & API-INV-003/004):


![Hình 83. Sơ đồ ERD nhóm Hóa đơn, Đối chiếu và Thanh toán (Invoice, Matching and Payment ERD) [DIAG-ERD-13]](./assets/DIAG-ERD-13_fig083.jpeg)

**Hình 83. Sơ đồ ERD nhóm Hóa đơn, Đối chiếu và Thanh toán (Invoice, Matching and Payment ERD) [DIAG-ERD-13]**

### ENT-071. Thực thể SupplierInvoice (Entity: supplier_invoices)

**Bảng 314. Hồ sơ thực thể ENT-071 – SupplierInvoice (Entity Profile: supplier_invoices)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-071 \| SupplierInvoice → supplier_invoices |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Giao dịch (Transaction) (ERD-13) |

---

<!-- pdf-page: 348 -->
#### [Trang 348 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Hóa đơn nhà cung cấp gắn với PO và phiếu nhận hàng; thực thi ràng buộc chống trùng hóa đơn theo (tenant_id, supplier_id, invoice_number). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | purchase_orders [N : 1 via po_id] – Gắn với PO; invoice_items [1 : N via invoice_id] – Chi tiết dòng hóa đơn; invoice_matchings [1 : N via invoice_id] – Kết quả đối chiếu ba bên; payment_allocations [1 : N via invoice_id] – Các đợt phân bổ thanh toán |

**Bảng 315. Cấu trúc cột bảng `supplier_invoices` (SupplierInvoice Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_INV_DUP_CHECK), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, UQ(UQ_INV_DUP_CHECK), IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp phát hành [Cross-Service Logical Ref -> SVC-02] |
| invoice_number | VARCHAR(80) | UQ(UQ_INV_DUP_CHECK), IDX | NOT NULL | - | Unique per (tenant, supplier) \| Số hóa đơn VAT/thương mại chống trùng |
| po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NOT NULL | - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) \| Đơn đặt hàng đối chiếu [Cross-Service Logical Ref -> SVC-05] |
| invoice_date | DATE | IDX | NOT NULL | - | Date \| Ngày xuất hóa đơn |
| due_date | DATE | IDX | NOT NULL | - | >= invoice_date \| Hạn thanh toán |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ hóa đơn |
| subtotal_amount | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Tiền hàng trước thuế |
| tax_amount | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Tiền thuế |
| total_amount | NUMERIC(19,4) | - | NOT NULL | - | > 0 \| Tổng tiền phải thanh toán |
| paid_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | 0 <= paid_amount <= total_amount; CHECK (paid_amount >= 0 AND paid_amount <= total_amount) [CHK_INV_PAID_CAP] \| Tổng tiền đã giải ngân thành công |

---

<!-- pdf-page: 349 -->
#### [Trang 349 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| allocated_pending_amount | NUMERIC(19,4) | - | NOT NULL | 0.0000 | paid + pending <= total_amount; CHECK (allocated_pending_amount >= 0 AND paid_amount + allocated_pending_amount <= total_amount) [CHK_INV_ALLOC_CAP] \| Số tiền đang nằm trong Payment chờ xử lý |
| extraction_id | UUID(36) | REF->SVC-11:document_extractions.id | NULL | - | Logical UUID -> SVC-11:document_extractions.id (Không FK SQL xuyên DB) \| Liên kết dữ liệu OCR trích xuất [Cross-Service Logical Ref -> SVC-11] |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | Theo SM-08 \| Trạng thái hóa đơn |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-072. Thực thể InvoiceItem (Entity: invoice_items)

**Bảng 316. Hồ sơ thực thể ENT-072 – InvoiceItem (Entity Profile: invoice_items)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-072 \| InvoiceItem → invoice_items |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Giao dịch (Detail) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Dòng hàng hóa trên hóa đơn nhà cung cấp phục vụ đối chiếu chi tiết theo từng dòng PO và Goods Receipt. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | supplier_invoices [N : 1 via invoice_id] – Thuộc SupplierInvoice |

**Bảng 317. Cấu trúc cột bảng `invoice_items` (InvoiceItem Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 350 -->
#### [Trang 350 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| invoice_id | UUID(36) | FK->supplier_invoices.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Hóa đơn cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| po_item_id | UUID(36) | REF->SVC-05:purchase_order_items.id, IDX | NOT NULL | - | Logical UUID -> SVC-05:purchase_order_items.id (Không FK SQL xuyên DB) \| Dòng PO đối chiếu [Cross-Service Logical Ref -> SVC-05] |
| gr_item_id | UUID(36) | REF->SVC-06:goods_receipt_items.id, IDX | NULL | - | Logical UUID -> SVC-06:goods_receipt_items.id (Không FK SQL xuyên DB) \| Dòng phiếu nhận hàng [Cross-Service Logical Ref -> SVC-06] |
| invoiced_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 \| Số lượng ghi trên hóa đơn |
| unit_price | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Đơn giá hóa đơn |
| tax_rate_pct | NUMERIC(5,2) | - | NOT NULL | 0.00 | 0..100; CHECK (tax_rate_pct BETWEEN 0 AND 100) [CHK_INV_TAX_PCT] \| Thuế suất (%) |
| line_total | NUMERIC(19,4) | - | NOT NULL | - | >= 0 \| Thành tiền dòng |

### ENT-073. Thực thể InvoiceMatching (Entity: invoice_matchings)

**Bảng 318. Hồ sơ thực thể ENT-073 – InvoiceMatching (Entity Profile: invoice_matchings)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-073 \| InvoiceMatching → invoice_matchings |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Giao dịch (Audit/Control) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Ghi nhận kết quả đối chiếu ba bên (PO vs Goods Receipt vs Supplier Invoice), mức sai lệch và quyết định xử lý. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | supplier_invoices [N : 1 via invoice_id] – Đối chiếu cho SupplierInvoice |

**Bảng 319. Cấu trúc cột bảng `invoice_matchings` (InvoiceMatching Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 351 -->
#### [Trang 351 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| invoice_id | UUID(36) | FK->supplier_invoices.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Hóa đơn được đối chiếu [Intra-DB SQL FK: ON DELETERESTRICT] |
| matching_status | VARCHAR(30) | IDX | NOT NULL | 'PENDING' | PENDING\|MATCHED\|V ARIANCE_DETECTED\|O VERRIDDEN\|REJECTED (đồng bộ với SupplierInvoice.status SM-08) \| Kết luận đối chiếu |
| qty_variance | NUMERIC(18,4) | - | NOT NULL | 0.0000 | NUMERIC(18,4) — sai lệch so với PO/GR snapshot \| Chênh lệch tổng lượng (Invoice - GR accepted) |
| amount_variance | NUMERIC(19,4) | - | NOT NULL | 0.0000 | NUMERIC(19,4) — sai lệch thành tiền so với PO \| Chênh lệch tổng tiền (Invoice - PO) |
| discrepancy_details_json | JSONB | - | NOT NULL | '[]' | JSON array \| Chi tiết sai lệch từng dòng |
| resolved_by | UUID(36) | REF->SVC-01:users.id | NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người xử lý sai lệch [Cross-Service Logical Ref -> SVC-01] |
| resolution_note | TEXT | - | NULL | - | Bắt buộc nếu OVERRIDDEN \| Giải trình chấp nhận/từ chối sai lệch |
| matched_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm chạy đối chiếu |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-093. Thực thể POMatchSnapshot (Entity: po_match_snapshots)

**Bảng 320. Hồ sơ thực thể ENT-093 – POMatchSnapshot (Entity Profile: po_match_snapshots)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-093 \| POMatchSnapshot → po_match_snapshots |

---

<!-- pdf-page: 352 -->
#### [Trang 352 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Read Projection (Eventual Sync in db_finance) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Bản chiếu dữ liệu PO Item đồng bộ qua Kafka từ Order Service vào db_finance giúp Finance Service thực hiện Three-Way Matching cục bộ nhanh chóng không JOIN xuyên DB. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (SVC-07 Finance DB) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

**Bảng 321. Cấu trúc cột bảng `po_match_snapshots` (POMatchSnapshot Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-01 \| Tenant sở hữu |
| po_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-05 \| ID PO nguồn |
| po_item_id | UUID(36) | UQ(UQ_FIN_POITEM_SNAP), IDX | NOT NULL | - | Logical UUID -> SVC-05 \| ID dòng PO nguồn |
| supplier_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-02 \| Nhà cung cấp |
| revision_number | INTEGER | - | NOT NULL | 1 | >= 1 (chống sự kiện lệch thứ tự) \| Phiên bản PO mới nhất đã đồng bộ |
| ordered_qty | NUMERIC(18,4) | - | NOT NULL | - | > 0 (CHECK CHK_SNAP_ORD_QTY) \| Số lượng đặt hàng trên PO |
| agreed_unit_price | NUMERIC(19,4) | - | NOT NULL | - | >= 0 (CHECK CHK_SNAP_PRICE) \| Đơn giá thống nhất trên PO |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ PO |
| po_status | VARCHAR(30) | IDX | NOT NULL | - | PO Status \| Trạng thái PO hiện hành |
| synced_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Mốc cập nhật từ Kafka |

### ENT-094. Thực thể GRAcceptedSnapshot (Entity: gr_accepted_snapshots)

**Bảng 322. Hồ sơ thực thể ENT-094 – GRAcceptedSnapshot (Entity Profile: gr_accepted_snapshots)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-094 \| GRAcceptedSnapshot → gr_accepted_snapshots |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Read Projection (Eventual Sync in db_finance) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Bản chiếu số lượng thực nhận đạt chuẩn QC từ Warehouse Service vào db_finance qua Kafka (ph.warehouse.events) phục vụ đối chiếu ba bên. |

---

<!-- pdf-page: 353 -->
#### [Trang 353 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped (SVC-07 Finance DB) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

**Bảng 323. Cấu trúc cột bảng `gr_accepted_snapshots` (GRAcceptedSnapshot Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-01 \| Tenant sở hữu |
| po_item_id | UUID(36) | IDX | NOT NULL | - | Logical UUID -> SVC-05 \| Dòng PO tương ứng |
| gr_item_id | UUID(36) | UQ(UQ_FIN_GRITEM_SNAP), IDX | NOT NULL | - | Logical UUID -> SVC-06 \| Dòng GR nguồn |
| net_accepted_qty | NUMERIC(18,4) | - | NOT NULL | 0.0000 | >= 0 (CHECK CHK_SNAP_ACC_QTY) \| Số lượng đạt QC trừ hàng trả lại |
| synced_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Mốc đồng bộ từ Kafka |

## 10.23. Mô hình thanh toán (Payment Data Model)

Quản lý đề nghị chi, giao dịch thanh toán có idempotency_key và phân bổ nhiều đợt cho một hoặc nhiều hóa đơn trên Sơ đồ ERD-13:

### ENT-074. Thực thể PaymentRequest (Entity: payment_requests)

**Bảng 324. Hồ sơ thực thể ENT-074 – PaymentRequest (Entity Profile: payment_requests)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-074 \| PaymentRequest → payment_requests |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Giao dịch (Transaction) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Đề nghị thanh toán nội bộ gom một hoặc nhiều hóa đơn đã duyệt gửi qua quy trình phê duyệt tài chính trước khi giải ngân. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | payments [1 : N via payment_request_id] – Các đợt thanh toán thực hiện |

**Bảng 325. Cấu trúc cột bảng `payment_requests` (PaymentRequest Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 354 -->
#### [Trang 354 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PAYREQ_NUM ), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| request_number | VARCHAR(50) | UQ(UQ_PAYREQ_NUM ), IDX | NOT NULL | - | Auto-seq PRQ-YYYY-NNNN \| Mã đề nghị thanh toán |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp thụ hưởng [Cross-Service Logical Ref -> SVC-02] |
| requested_by | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người lập đề nghị [Cross-Service Logical Ref -> SVC-01] |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ |
| requested_amount | NUMERIC(19,4) | - | NOT NULL | - | > 0 \| Tổng số tiền đề nghị chi |
| scheduled_pay_date | DATE | IDX | NOT NULL | - | Date \| Ngày thanh toán dự kiến |
| status | VARCHAR(30) | IDX | NOT NULL | 'DRAFT' | DRAFT\|PENDING_APP ROVAL\|APPROVED\|RE JECTED\|PAID \| Trạng thái đề nghị |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-075. Thực thể Payment (Entity: payments)

**Bảng 326. Hồ sơ thực thể ENT-075 – Payment (Entity Profile: payments)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-075 \| Payment → payments |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Giao dịch (Transaction) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Giao dịch thanh toán thực tế hỗ trợ thanh toán một phần/nhiều đợt, đối soát ngân hàng và Idempotency Key chống chi trùng. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + Supplier-Visible |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Có |

---

<!-- pdf-page: 355 -->
#### [Trang 355 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Quan hệ nội bộ & Logical Ref | payment_allocations [1 : N via payment_id] – Phân bổ số tiền chi cho từng hóa đơn |

**Bảng 327. Cấu trúc cột bảng `payments` (Payment Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PAY_NUMBER ), IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| payment_number | VARCHAR(50) | UQ(UQ_PAY_NUMBER ), IDX | NOT NULL | - | Auto-seq PAY-YYYY-NNNN \| Mã giao dịch thanh toán |
| payment_request_id | UUID(36) | FK->payment_requests.id (RESTRICT), IDX | NULL | - | FK tùy chọn \| Đề nghị thanh toán nguồn [Intra-DB SQL FK: ON DELETE RESTRICT] |
| supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Nhà cung cấp nhận tiền [Cross-Service Logical Ref -> SVC-02] |
| idempotency_key | VARCHAR(128) | UQ(UQ_PAY_IDEM), IDX | NOT NULL | - | UUID/Client key duy nhất theo Tenant \| Khóa chống tạo giao dịch thanh toán trùng |
| payment_method | VARCHAR(30) | - | NOT NULL | 'BANK_TRANSFER' | BANK_TRANSFER\|PAY MENT_GATEWAY\|CHECK \| Phương thức thanh toán |
| currency | CHAR(3) | - | NOT NULL | 'VND' | ISO 4217 \| Tiền tệ |
| total_amount | NUMERIC(19,4) | - | NOT NULL | - | > 0 \| Tổng số tiền chi đợt này |
| external_reference | VARCHAR(120) | IDX | NULL | - | Mã tham chiếu ngân hàng/gateway \| Mã đối soát ngoài |
| paid_at | TIMESTAMPTZ | IDX | NULL | - | UTC \| Thời điểm xác nhận tiền đi thành công |
| status | VARCHAR(30) | IDX | NOT NULL | 'INITIATED' | Theo SM-09 \| Trạng thái thanh toán |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 356 -->
#### [Trang 356 / 687]

### ENT-076. Thực thể PaymentAllocation (Entity: payment_allocations)

**Bảng 328. Hồ sơ thực thể ENT-076 – PaymentAllocation (Entity Profile: payment_allocations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-076 \| PaymentAllocation → payment_allocations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Quan hệ (Ledger) (ERD-13) |
| Mục đích nghiệp vụ (Business Purpose) | Phân bổ số tiền của một Payment cho một hoặc nhiều Hóa đơn (cho phép 1 hóa đơn trả nhiều đợt hoặc 1 đợt trả gộp nhiều hóa đơn). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | payments [N : 1 via payment_id] – Thuộc Payment; supplier_invoices [N : 1 via invoice_id] – Trừ dư nợ SupplierInvoice |

**Bảng 329. Cấu trúc cột bảng `payment_allocations` (PaymentAllocation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| payment_id | UUID(36) | FK->payments.id (RESTRICT), UQ(UQ_PAY_ALLOC), IDX | NOT NULL | - | FK hợp lệ \| Giao dịch thanh toán [Intra-DB SQL FK: ON DELETE RESTRICT] |
| invoice_id | UUID(36) | FK->supplier_invoices.id (RESTRICT), UQ(UQ_PAY_ALLOC), IDX | NOT NULL | - | FK hợp lệ \| Hóa đơn được phân bổ [Intra-DB SQL FK: ON DELETERESTRICT] |
| allocated_amount | NUMERIC(19,4) | - | NOT NULL | - | > 0 \| Số tiền phân bổ cho hóa đơn này |
| created_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm phân bổ |

---

<!-- pdf-page: 357 -->
#### [Trang 357 / 687]

## 10.24. Mô hình tài liệu (Document Data Model)


![Hình 84. Sơ đồ ERD nhóm Tài liệu và Thông báo (Document and Notification ERD) [DIAG-ERD-14]](./assets/DIAG-ERD-14_fig084.jpeg)

**Hình 84. Sơ đồ ERD nhóm Tài liệu và Thông báo (Document and Notification ERD) [DIAG-ERD-14]**

### ENT-077. Thực thể Document (Entity: documents)

**Bảng 330. Hồ sơ thực thể ENT-077 – Document (Entity Profile: documents)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-077 \| Document → documents |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-08 → db_document \| Nhóm: Danh mục (Metadata) (ERD-14) |
| Mục đích nghiệp vụ (Business Purpose) | Thực thể quản lý tài liệu thống nhất trên MinIO cho toàn bộ hệ thống (hỗ trợ phiên bản, phân loại, kiểm soát loại file & dung lượng). |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped hoặc Supplier-Owned |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | document_versions [1 : N via document_id] – Quản lý nhiều phiên bản tệp; document_links [1 : N via document_id] – Liên kết đa hình tới chứng từ nghiệp vụ; document_access_logs [1 : N via document_id] – Nhật ký tải xuống/xem tài liệu |

**Bảng 331. Cấu trúc cột bảng `documents` (Document Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu tài liệu [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 358 -->
#### [Trang 358 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| owner_supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NULL | - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) \| Supplier tải lên nếu là hồ sơ NCC [Cross-Service Logical Ref -> SVC-02] |
| doc_type | VARCHAR(40) | IDX | NOT NULL | - | PR_ATTACHMENT\|RFQ _SPEC\|QUOTATION_FI LE\|CONTRACT_PDF\|G R_EVIDENCE\|INVOICE_PDF\|SUPPLIER_KYB \| Phân loại tài liệu |
| title | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tên tài liệu hiển thị |
| current_version_id | UUID(36) | FK->document_versions.id (RESTRICT) | NULL | - | FK phiên bản mới nhất \| Phiên bản hiện hành [Intra-DB SQL FK: ON DELETE RESTRICT] |
| retention_until | DATE | - | NULL | - | Date \| Thời hạn lưu trữ bắt buộc trước khi thanh lọc |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-078. Thực thể DocumentVersion (Entity: document_versions)

**Bảng 332. Hồ sơ thực thể ENT-078 – DocumentVersion (Entity Profile: document_versions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-078 \| DocumentVersion → document_versions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-08 → db_document \| Nhóm: Lịch sử (File Version) (ERD-14) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu metadata bất biến cho mỗi phiên bản tệp vật lý trên MinIO (đường dẫn object key, SHA-256, MIME type, kích thước). |
| Sở hữu Tenant (Tenant Ownership) | Kế thừa từ Document |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | documents [N : 1 via document_id] – Thuộc Document |

---

<!-- pdf-page: 359 -->
#### [Trang 359 / 687]

**Bảng 333. Cấu trúc cột bảng `document_versions` (DocumentVersion Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| document_id | UUID(36) | FK->documents.id (RESTRICT), UQ(UQ_DOC_VER), IDX | NOT NULL | - | FK hợp lệ \| Tài liệu cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| version_number | INTEGER | UQ(UQ_DOC_VER) | NOT NULL | - | >= 1 \| Số phiên bản |
| original_filename | VARCHAR(255) | - | NOT NULL | - | Sanitized filename \| Tên file gốc đã làm sạch |
| mime_type | VARCHAR(120) | - | NOT NULL | - | Allowlist magic-byte verified \| Định dạng MIME thực tế |
| file_size_bytes | BIGINT | - | NOT NULL | - | 1 <= size <= max_limit \| Dung lượng tệp (bytes) |
| sha256_checksum | CHAR(64) | IDX | NOT NULL | - | 64 hex chars \| Mã băm kiểm tra toàn vẹn & chống trùng |
| storage_bucket | VARCHAR(80) | - | NOT NULL | - | Not blank \| Bucket MinIO |
| storage_object_key | VARCHAR(512) | UQ(UQ_OBJ_KEY) | NOT NULL | - | Tenant-prefixed path \| Khóa đối tượng trên MinIO |
| scan_status | VARCHAR(20) | IDX | NOT NULL | 'CLEAN' | PENDING\|CLEAN\|INFECTED \| Kết quả quét an toàn tệp |
| uploaded_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm tải lên |
| uploaded_by | UUID(36) | - | NOT NULL | - | UUID \| Người tải lên |

### ENT-079. Thực thể DocumentLink (Entity: document_links)

**Bảng 334. Hồ sơ thực thể ENT-079 – DocumentLink (Entity Profile: document_links)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-079 \| DocumentLink → document_links |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-08 → db_document \| Nhóm: Quan hệ (Polymorphic Link) (ERD-14) |
| Mục đích nghiệp vụ (Business Purpose) | Liên kết thống nhất một tài liệu với PR, RFQ, QuotationVersion, Contract, GoodsReceipt hoặc Invoice, loại bỏ các bảng đính kèm lặp lại. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | documents [N : 1 via document_id] – Liên kết Document tới chứng từ |

**Bảng 335. Cấu trúc cột bảng `document_links` (DocumentLink Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |

---

<!-- pdf-page: 360 -->
#### [Trang 360 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu liên kết [Cross-Service Logical Ref -> SVC-01] |
| document_id | UUID(36) | FK->documents.id (RESTRICT), UQ(UQ_DOC_LINK), IDX | NOT NULL | - | FK hợp lệ \| Tài liệu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| entity_type | VARCHAR(40) | UQ(UQ_DOC_LINK), IDX | NOT NULL | - | PR\|RFQ\|QUOTATION_VERSION\|PO\|CONTRA CT_VERSION\|GR\|INVOICE \| Loại đối tượng nghiệp vụ |
| entity_id | UUID(36) | UQ(UQ_DOC_LINK), IDX | NOT NULL | - | UUID chứng từ \| ID chứng từ gắn tài liệu |
| linked_at | TIMESTAMPTZ | - | NOT NULL | NOW() | UTC \| Thời điểm gắn |

### ENT-080. Thực thể DocumentAccessLog (Entity: document_access_logs)

**Bảng 336. Hồ sơ thực thể ENT-080 – DocumentAccessLog (Entity Profile: document_access_logs)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-080 \| DocumentAccessLog → document_access_logs |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-08 → db_document \| Nhóm: Lịch sử (Audit) (ERD-14) |
| Mục đích nghiệp vụ (Business Purpose) | Ghi vết mọi lần xem, cấp pre-signed URL hoặc tải xuống tài liệu nhạy cảm. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | documents [N : 1 via document_id] – Theo dõi truy cập Document |

**Bảng 337. Cấu trúc cột bảng `document_access_logs` (DocumentAccessLog Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Ngữ cảnh Tenant [Cross-Service Logical Ref -> SVC-01] |
| document_id | UUID(36) | FK->documents.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Tài liệu bị truy cập [Intra-DB SQLFK: ON DELETE RESTRICT] |
| version_id | UUID(36) | FK->document_versions.id (RESTRICT) | NOT NULL | - | FK hợp lệ \| Phiên bản cụ thể [Intra-DB SQLFK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 361 -->
#### [Trang 361 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| actor_type | VARCHAR(30) | - | NOT NULL | - | BUYER_USER\|SUPPLIE R_ACCOUNT\|AI_SERVI CE\|PLATFORM_USER \| Tác nhân truy cập |
| actor_id | UUID(36) | IDX | NOT NULL | - | UUID \| ID người/dịch vụ truy cập |
| access_action | VARCHAR(20) | - | NOT NULL | 'DOWNLOAD' | VIEW\|DOWNLOAD\|OC R_READ \| Hành động |
| ip_address | VARCHAR(45) | - | NULL | - | IP \| Địa chỉ IP |
| accessed_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm truy cập |

## 10.25. Mô hình thông báo (Notification Data Model)

Quản lý mẫu thông báo đa kênh và hộp thư thông báo người dùng trên Sơ đồ ERD-14:

### ENT-081. Thực thể NotificationTemplate (Entity: notification_templates)

**Bảng 338. Hồ sơ thực thể ENT-081 – NotificationTemplate (Entity Profile: notification_templates)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-081 \| NotificationTemplate → notification_templates |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-09 → db_notification \| Nhóm: Cấu hình (Config) (ERD-14) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý mẫu thông báo In-app và Email song ngữ/biến động theo từng sự kiện nghiệp vụ. |
| Sở hữu Tenant (Tenant Ownership) | Platform Default hoặc Tenant Override |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | notifications [1 : N via template_id] – Sinh các thông báo thực tế |

**Bảng 339. Cấu trúc cột bảng `notification_templates` (NotificationTemplate Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_TPL_CODE), IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Ghi đè mẫu theo Tenant nếu cần [Cross-Service Logical Ref -> SVC-01] |
| template_code | VARCHAR(60) | UQ(UQ_TPL_CODE), IDX | NOT NULL | - | e.g., PR_APPROVAL_REQUIRED \| Mã mẫu thông báo |
| channel | VARCHAR(20) | - | NOT NULL | 'BOTH' | IN_APP\|EMAIL\|BOTH \| Kênh phát |
| subject_template | VARCHAR(255) | - | NOT NULL | - | Not blank \| Mẫu tiêu đề |
| body_template | TEXT | - | NOT NULL | - | Not blank \| Mẫu nội dung hỗ trợ biến {{...}} |
| is_active | BOOLEAN | - | NOT NULL | TRUE | Boolean \| Kích hoạt |

---

<!-- pdf-page: 362 -->
#### [Trang 362 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-082. Thực thể Notification (Entity: notifications)

**Bảng 340. Hồ sơ thực thể ENT-082 – Notification (Entity Profile: notifications)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-082 \| Notification → notifications |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-09 → db_notification \| Nhóm: Giao dịch (Message) (ERD-14) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu hộp thư thông báo trong hệ thống và trạng thái gửi email bất đồng bộ cho người dùng/Supplier. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped hoặc Supplier-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | notification_templates [N : 0..1 via template_id] – Kết xuất từ mẫu |

**Bảng 341. Cấu trúc cột bảng `notifications` (Notification Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Ngữ cảnh Tenant [Cross-Service Logical Ref -> SVC-01] |
| recipient_type | VARCHAR(30) | IDX | NOT NULL | - | BUYER_USER\|SUPPLIE R_ACCOUNT\|PLATFORM_USER \| Loại người nhận |
| recipient_id | UUID(36) | IDX | NOT NULL | - | UUID tài khoản nhận \| Người nhận thông báo |
| template_id | UUID(36) | FK->notification_templates.id (RESTRICT) | NULL | - | FK mẫu \| Mẫu đã dùng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| event_type | VARCHAR(60) | IDX | NOT NULL | - | APPROVAL\|RFQ\|QUOT ATION\|PO\|GR\|INVOIC E\|PAYMENT\|REMINDER \| Loại sự kiện |

---

<!-- pdf-page: 363 -->
#### [Trang 363 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| title | VARCHAR(255) | - | NOT NULL | - | Not blank \| Tiêu đề đã kết xuất |
| message_body | TEXT | - | NOT NULL | - | Not blank \| Nội dung thông báo |
| action_url | VARCHAR(512) | - | NULL | - | Relative route \| Đường dẫn mở nhanh chứng từ |
| is_read | BOOLEAN | IDX | NOT NULL | FALSE | Boolean \| Trạng thái đã đọc trong ứng dụng |
| read_at | TIMESTAMPTZ | - | NULL | - | UTC \| Thời điểm đánh dấu đã đọc |
| email_status | VARCHAR(20) | IDX | NOT NULL | 'NOT_REQUIRED' | NOT_REQUIRED\|QUEU ED\|SENT\|FAILED \| Trạng thái gửi Email qua RabbitMQ |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm tạo |

---

<!-- pdf-page: 364 -->
#### [Trang 364 / 687]

## 10.26. Mô hình AI (AI Data Model)


![Hình 85. Sơ đồ ERD nhóm Trợ lý AI, Kiểm toán và Tích hợp (AI, Audit and Integration ERD) [DIAG-ERD-15]](./assets/DIAG-ERD-15_fig085.jpeg)

**Hình 85. Sơ đồ ERD nhóm Trợ lý AI, Kiểm toán và Tích hợp (AI, Audit and Integration ERD) [DIAG-ERD-15]**

### ENT-083. Thực thể DocumentExtraction (Entity: document_extractions)

**Bảng 342. Hồ sơ thực thể ENT-083 – DocumentExtraction (Entity Profile: document_extractions)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-083 \| DocumentExtraction → document_extractions |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-11 → db_ai_vector \| Nhóm: Giao dịch (AI/OCR) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Lưu kết quả OCR và trích xuất cấu trúc JSON (hóa đơn, báo giá, hợp đồng) gắn với document_version_id bất biến. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |

---

<!-- pdf-page: 365 -->
#### [Trang 365 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | document_versions [N : 1 via document_version_id] – Trích xuất từ DocumentVersion |

**Bảng 343. Cấu trúc cột bảng `document_extractions` (DocumentExtraction Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| document_version_id | UUID(36) | REF->SVC-08:document_versions .id, IDX | NOT NULL | - | Logical UUID -> SVC-08:document_versions .id (Không FK SQL xuyên DB) \| Phiên bản tệp được trích xuất [Cross-Service Logical Ref -> SVC-08] |
| extraction_target | VARCHAR(30) | IDX | NOT NULL | - | INVOICE\|QUOTATION\| CONTRACT\|SUPPLIER_LICENSE \| Loại nghiệp vụ trích xuất |
| extracted_json | JSONB | - | NOT NULL | '{}' | Validated Pydantic JSON \| Dữ liệu trích xuất có cấu trúc |
| confidence_score | NUMERIC(4,3) | - | NULL | - | 0.000..1.000; CHECK (confidence_score BETWEEN 0.000 AND1.000) [CHK_OCR_CONF] \| Độ tin cậy trích xuất |
| status | VARCHAR(20) | IDX | NOT NULL | 'PENDING' | PENDING\|COMPLETED \|FAILED\|SUPERSEDED \| Trạng thái xử lý |
| error_message | TEXT | - | NULL | - | Text \| Chi tiết lỗi nếu AI/OCR thất bại |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

---

<!-- pdf-page: 366 -->
#### [Trang 366 / 687]

### ENT-084. Thực thể AIConversation (Entity: ai_conversations)

**Bảng 344. Hồ sơ thực thể ENT-084 – AIConversation (Entity Profile: ai_conversations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-084 \| AIConversation → ai_conversations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-11 → db_ai_vector \| Nhóm: Giao dịch (AI Session) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý phiên hội thoại với Trợ lý mua sắm AI, khóa chặt theo tenant_id và user_id. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped + User-Owned |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | ai_messages [1 : N via conversation_id] – Các lượt hỏi đáp trong phiên |

**Bảng 345. Cấu trúc cột bảng `ai_conversations` (AIConversation Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người dùng sở hữu hội thoại [Cross-Service Logical Ref -> SVC-01] |
| title | VARCHAR(200) | - | NOT NULL | 'Hội thoại mới' | Not blank \| Tiêu đề cuộc trò chuyện |
| context_entity_type | VARCHAR(40) | - | NULL | - | PR\|RFQ\|QUOTATION\| CONTRACT\|GENERAL \| Ngữ cảnh mở trợ lý |
| context_entity_id | UUID(36) | - | NULL | - | UUID \| Chứng từ đang mở kèm |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |

### ENT-085. Thực thể AIMessage (Entity: ai_messages)

**Bảng 346. Hồ sơ thực thể ENT-085 – AIMessage (Entity Profile: ai_messages)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-085 \| AIMessage → ai_messages |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-11 → db_ai_vector \| Nhóm: Lịch sử (AI Chat) (ERD-15) |

---

<!-- pdf-page: 367 -->
#### [Trang 367 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Lưu từng thông điệp người dùng, tool calls được phép thực thi và phản hồi có trích dẫn nguồn của AI. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | ai_conversations [N : 1 via conversation_id] – Thuộc AIConversation |

**Bảng 347. Cấu trúc cột bảng `ai_messages` (AIMessage Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| conversation_id | UUID(36) | FK->ai_conversations.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Phiên hội thoại [Intra-DB SQL FK: ON DELETE RESTRICT] |
| sender_role | VARCHAR(20) | - | NOT NULL | - | USER\|ASSISTANT\|TOOL \| Vai trò gửi |
| content_text | TEXT | - | NOT NULL | - | Text \| Nội dung thông điệp |
| citations_json | JSONB | - | NULL | - | JSON array \| Danh sách chứng từ nguồn đã truy xuất |
| tool_calls_json | JSONB | - | NULL | - | JSON \| Chi tiết tool call đã kiểm tra quyền |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm tạo |

### ENT-086. Thực thể AIAnalysis (Entity: ai_analyses)

**Bảng 348. Hồ sơ thực thể ENT-086 – AIAnalysis (Entity Profile: ai_analyses)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-086 \| AIAnalysis → ai_analyses |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-11 → db_ai_vector \| Nhóm: Giao dịch (AI Insight) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Hợp nhất kết quả phân tích thông minh và đề xuất AI (so sánh báo giá, tóm tắt hợp đồng, phát hiện bất thường giá, gợi ý NCC) luôn đòi hỏi xác nhận con người. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Status-Locked (Không xóa vật lý khi đã phát hành; quản lý hủy theo State Machine) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | ai_model_usages [1 : N via analysis_id] – Theo dõi chi phí/token sinh ra phân tích |

---

<!-- pdf-page: 368 -->
#### [Trang 368 / 687]

**Bảng 349. Cấu trúc cột bảng `ai_analyses` (AIAnalysis Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| requested_by_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người yêu cầu phân tích [Cross-Service Logical Ref -> SVC-01] |
| analysis_type | VARCHAR(40) | IDX | NOT NULL | - | PR_SUMMARY\|QUOTA TION_COMPARE\|PRICE _ANOMALY\|SUPPLIER_RECOMMEND\|CONTR ACT_SUMMARY\|RISK_ALERT \| Loại phân tích |
| target_entity_type | VARCHAR(40) | IDX | NOT NULL | - | PR\|RFQ\|CONTRACT\|IN VOICE\|SUPPLIER \| Đối tượng phân tích |
| target_entity_id | UUID(36) | IDX | NOT NULL | - | UUID \| ID đối tượng |
| result_payload_json | JSONB | - | NOT NULL | '{}' | Pydantic validated JSON \| Kết quả phân tích & danh sách gợi ý có cấu trúc |
| user_feedback_status | VARCHAR(20) | - | NOT NULL | 'PENDING_REVIEW' | PENDING_REVIEW\|AC CEPTED\|DISMISSED \| Phản hồi xác nhận của con người |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm tạo phân tích |

### ENT-087. Thực thể AIModelUsage (Entity: ai_model_usages)

**Bảng 350. Hồ sơ thực thể ENT-087 – AIModelUsage (Entity Profile: ai_model_usages)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-087 \| AIModelUsage → ai_model_usages |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-11 → db_ai_vector \| Nhóm: Lịch sử (Telemetry) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Theo dõi chi tiết lượt gọi LLM/OCR, token đầu vào/đầu ra, độ trễ và kiểm soát Quota AI theo từng Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | ai_analyses [N : 0..1 via analysis_id] – Gắn với phân tích |

**Bảng 351. Cấu trúc cột bảng `ai_model_usages` (AIModelUsage Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 369 -->
#### [Trang 369 / 687]


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant tiêu thụ quota [Cross-Service Logical Ref -> SVC-01] |
| user_id | UUID(36) | REF->SVC-01:users.id, IDX | NULL | - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) \| Người kích hoạt [Cross-Service Logical Ref -> SVC-01] |
| analysis_id | UUID(36) | FK->ai_analyses.id (RESTRICT) | NULL | - | FK tùy chọn \| Phân tích liên quan [Intra-DB SQLFK: ON DELETE RESTRICT] |
| model_name | VARCHAR(80) | IDX | NOT NULL | - | Text \| Tên mô hình AI/OCR đã dùng |
| operation_type | VARCHAR(40) | - | NOT NULL | - | CHAT\|OCR\|EMBEDDIN G\|ANALYSIS \| Tác vụ AI |
| prompt_tokens | INTEGER | - | NOT NULL | 0 | >= 0 \| Số token đầu vào |
| completion_tokens | INTEGER | - | NOT NULL | 0 | >= 0 \| Số token đầu ra |
| latency_ms | INTEGER | - | NOT NULL | 0 | >= 0 \| Thời gian xử lý (ms) |
| status | VARCHAR(20) | IDX | NOT NULL | 'SUCCESS' | SUCCESS\|BLOCKED_PO LICY\|SCHEMA_ERROR\| PROVIDER_ERROR \| Kết quả gọi AI |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm ghi nhận |

## 10.27. Mô hình kiểm toán, Tích hợp và Outbox/Inbox (Audit, Integration & Outbox Data Model)

Lưu trữ nhật ký kiểm toán tập trung bất biến (SVC-01), quản lý Webhook (SVC-07) cùng cặp bảng mẫu Transactional Outbox (ENT-091) & Consumer Deduplication (ENT-092) trên Sơ đồ ERD-15:

### ENT-088. Thực thể AuditLog (Entity: audit_logs)

**Bảng 352. Hồ sơ thực thể ENT-088 – AuditLog (Entity Profile: audit_logs)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-088 \| AuditLog → audit_logs |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Lịch sử (Immutable Audit) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Nhật ký kiểm toán bất biến (append-only) lưu mọi thay đổi dữ liệu, quyết định phê duyệt, truy cập bảo mật và tương tác AI. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped hoặc Platform-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |

---

<!-- pdf-page: 370 -->
#### [Trang 370 / 687]

Thuộc tính thực thể (Entity Metadata) Đặc tả chi tiết (Specification) Quan hệ nội bộ & Logical Ref Không có quan hệ phụ thuộc đi ra

**Bảng 353. Cấu trúc cột bảng `audit_logs` (AuditLog Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NULL | - | NULL nếu sự kiện cấp Platform \| Tenant liên quan [Intra-DB SQL FK: ON DELETE RESTRICT] |
| actor_type | VARCHAR(30) | IDX | NOT NULL | - | PLATFORM_USER\|BUY ER_USER\|SUPPLIER_A CCOUNT\|SYSTEM\|AI_SERVICE \| Loại tác nhân |
| actor_id | UUID(36) | IDX | NULL | - | UUID tác nhân \| ID tác nhân thực hiện |
| action | VARCHAR(80) | IDX | NOT NULL | - | Uppercase action code \| Hành động (e.g. PR_APPROVED, TENANT_SUSPENDED) |
| entity_type | VARCHAR(50) | IDX | NOT NULL | - | Tên thực thể \| Loại đối tượng bị tác động |
| entity_id | UUID(36) | IDX | NULL | - | UUID đối tượng \| ID đối tượng |
| old_value_json | JSONB | - | NULL | - | Masked JSON (no secrets) \| Giá trị trước thay đổi |
| new_value_json | JSONB | - | NULL | - | Masked JSON (no secrets) \| Giá trị sau thay đổi |
| correlation_id | VARCHAR(64) | IDX | NULL | - | Trace/Correlation ID \| Mã truy vết request đầu cuối |
| ip_address | VARCHAR(45) | - | NULL | - | IP \| Địa chỉ IP nguồn |
| occurred_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm phát sinh |

### ENT-089. Thực thể Integration (Entity: integrations)

**Bảng 354. Hồ sơ thực thể ENT-089 – Integration (Entity Profile: integrations)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-089 \| Integration → integrations |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-01 → db_identity_org \| Nhóm: Cấu hình (Config) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý cấu hình tích hợp cổng thanh toán, Webhook ERP/Kế toán và bí mật ký HMAC theo từng Tenant. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Soft Delete (deleted_at + Partial Unique Index WHERE deleted_at IS NULL) \| Optimistic Lock (version): Có |
| Quan hệ nội bộ & Logical Ref | webhook_events [1 : N via integration_id] – Các sự kiện Webhook gắn cấu hình |

---

<!-- pdf-page: 371 -->
#### [Trang 371 / 687]

**Bảng 355. Cấu trúc cột bảng `integrations` (Integration Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL | - | FK hợp lệ \| Tenant sở hữu cấu hình [Intra-DB SQL FK: ON DELETE RESTRICT] |
| provider_code | VARCHAR(50) | IDX | NOT NULL | - | PAYMENT_GATEWAY\| ERP_WEBHOOK\|SMTP_CUSTOM \| Loại tích hợp |
| name | VARCHAR(120) | - | NOT NULL | - | Not blank \| Tên kết nối |
| endpoint_url | VARCHAR(512) | - | NULL | - | HTTPS URL \| Địa chỉ nhận Webhook / API |
| encrypted_secret | TEXT | - | NULL | - | AES-256-GCM encrypted \| Webhook HMAC secret hoặc API credential đã mã hóa |
| is_active | BOOLEAN | IDX | NOT NULL | TRUE | Boolean \| Bật/tắt tích hợp |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm khởi tạo bản ghi |
| updated_at | TIMESTAMPTZ | - | NOT NULL | NOW() | ISO-8601 UTC \| Thời điểm cập nhật cuối |
| created_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID tạo bản ghi |
| updated_by | UUID(36) | - | NULL | - | UUID hợp lệ \| Actor ID cập nhật cuối |
| deleted_at | TIMESTAMPTZ | IDX | NULL | - | NULL nếu active \| Hỗ trợ xóa mềm, bảo toàn lịch sử |
| version | BIGINT | - | NOT NULL | 0 | >= 0 \| Optimistic Locking (@Version) |

### ENT-090. Thực thể WebhookEvent (Entity: webhook_events)

**Bảng 356. Hồ sơ thực thể ENT-090 – WebhookEvent (Entity Profile: webhook_events)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-090 \| WebhookEvent → webhook_events |
| Dịch vụ & CSDL Sở hữu (Service & DB) | SVC-07 → db_finance \| Nhóm: Lịch sử (Deduplication/Outbox) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Chống xử lý trùng (Deduplication) và sai thứ tự đối với Webhook thanh toán/ERP đến hoặc gửi đi. |
| Sở hữu Tenant (Tenant Ownership) | Tenant-Scoped |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | integrations [N : 0..1 via integration_id] – Thuộc Integration |

---

<!-- pdf-page: 372 -->
#### [Trang 372 / 687]

**Bảng 357. Cấu trúc cột bảng `webhook_events` (WebhookEvent Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL | - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) \| Tenant liên quan [Cross-Service Logical Ref -> SVC-01] |
| integration_id | UUID(36) | REF->SVC-01:integrations.id, IDX | NULL | - | Logical UUID -> SVC-01:integrations.id (Không FK SQL xuyên DB) \| Cấu hình tích hợp [Cross-Service Logical Ref -> SVC-01] |
| direction | VARCHAR(15) | IDX | NOT NULL | 'INBOUND' | INBOUND\|OUTBOUND \| Chiều sự kiện |
| provider_code | VARCHAR(50) | UQ(UQ_WEBHOOK_DEDUP), IDX | NOT NULL | - | Not blank \| Nhà cung cấp phát sự kiện |
| external_event_id | VARCHAR(128) | UQ(UQ_WEBHOOK_DEDUP), IDX | NOT NULL | - | Unique per provider \| Mã sự kiện chống lặp |
| event_type | VARCHAR(60) | IDX | NOT NULL | - | e.g. payment.succeeded \| Loại sự kiện |
| event_timestamp | TIMESTAMPTZ | - | NOT NULL | - | UTC \| Thời điểm phát sinh từ nguồn để chống lệch thứ tự |
| payload_json | JSONB | - | NOT NULL | '{}' | JSON \| Nội dung sự kiện |
| processing_status | VARCHAR(30) | IDX | NOT NULL | 'RECEIVED' | RECEIVED\|PROCESSED \|DEDUPLICATED\|IGNO RED_OUT_OF_ORDER\| FAILED \| Trạng thái xử lý |
| received_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm nhận |

### ENT-091. Thực thể OutboxEvent (Entity: outbox_events)

**Bảng 358. Hồ sơ thực thể ENT-091 – OutboxEvent (Entity Profile: outbox_events)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-091 \| OutboxEvent → outbox_events |
| Dịch vụ & CSDL Sở hữu (Service & DB) | TEMPLATE-OUTBOX → Per-Producer Service DB (Bảng vật lý riêng từng DB) \| Nhóm: Hạ tầng Phân tán (Transactional Outbox Pattern) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Bảo đảm ghi dữ liệu nghiệp vụ và phát sự kiện Kafka / lệnh RabbitMQ nguyên tử trong cùng ACID Transaction cục bộ của từng service. |
| Sở hữu Tenant (Tenant Ownership) | Per-Producer Service DB (SVC-01..SVC-08, SVC-11) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

---

<!-- pdf-page: 373 -->
#### [Trang 373 / 687]

**Bảng 359. Cấu trúc cột bảng `outbox_events` (OutboxEvent Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 (= eventId) \| Mã sự kiện chống lặp đầu cuối |
| tenant_id | UUID(36) | IDX | NULL | - | UUID hợp lệ \| Ngữ cảnh Tenant (làm Partition Key Kafka) |
| aggregate_type | VARCHAR(60) | IDX | NOT NULL | - | Not blank \| Loại đối tượng phát sinh (PR, PO, Payment...) |
| aggregate_id | UUID(36) | IDX | NOT NULL | - | UUIDv4 \| ID đối tượng nguồn |
| broker_target | VARCHAR(20) | IDX | NOT NULL | 'KAFKA' | KAFKA\|RABBITMQ \| Broker đích theo Bảng phân loại |
| destination | VARCHAR(120) | - | NOT NULL | - | Topic /Exchange:RoutingKey \| Tên Kafka Topic hoặc RabbitMQ Routing |
| event_type | VARCHAR(80) | IDX | NOT NULL | - | e.g., POIssued \| Tên sự kiện / lệnh |
| schema_version | VARCHAR(10) | - | NOT NULL | 'v1' | Semver short \| Phiên bản hợp đồng Schema |
| payload_json | JSONB | - | NOT NULL | '{}' | Validated JSON \| Nội dung thông điệp đã chuẩn hóa |
| correlation_id | VARCHAR(64) | IDX | NULL | - | Trace ID \| Mã truy vết phân tán |
| status | VARCHAR(20) | IDX | NOT NULL | 'PENDING' | PENDING\|PUBLISHED\| FAILED \| Trạng thái Outbox Relayer (SKIPLOCKED) |
| retry_count | INTEGER | - | NOT NULL | 0 | >= 0 (CHECK CHK_OUTBOX_RETRY) \| Số lần thử phát lại |
| next_retry_at | TIMESTAMPTZ | IDX | NULL | NOW() | UTC, Partial Index WHERE status='PENDING' \| Mốc polling lần tiếp theo |
| created_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm tạo bản ghi Outbox |

### ENT-092. Thực thể ProcessedEvent (Entity: processed_events)

**Bảng 360. Hồ sơ thực thể ENT-092 – ProcessedEvent (Entity Profile: processed_events)**


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Mã Entity / Tên bảng (ID & Table) | ENT-092 \| ProcessedEvent → processed_events |
| Dịch vụ & CSDL Sở hữu (Service & DB) | TEMPLATE-INBOX → Per-Consumer Service DB (Bảng vật lý riêng từng DB) \| Nhóm: Hạ tầng Phân tán (Consumer Idempotency Inbox) (ERD-15) |
| Mục đích nghiệp vụ (Business Purpose) | Chống xử lý trùng sự kiện Kafka hoặc thông điệp RabbitMQ do cơ chế giao nhận At-Least-Once bằng ràng buộc UNIQUE. |

---

<!-- pdf-page: 374 -->
#### [Trang 374 / 687]


| Thuộc tính thực thể (Entity Metadata) | Đặc tả chi tiết (Specification) |
| --- | --- |
| Sở hữu Tenant (Tenant Ownership) | Per-Consumer Service DB (SVC-01..SVC-11) |
| Chính sách xóa & Đồng thời (Lifecycle & Lock) | Append-Only Bất biến (Cấm xóa vật lý/mềm; sửa sai bằng bút toán/trạng thái đảo ngược) \| Optimistic Lock (version): Không |
| Quan hệ nội bộ & Logical Ref | Không có quan hệ phụ thuộc đi ra |

**Bảng 361. Cấu trúc cột bảng `processed_events` (ProcessedEvent Columns)**


| Tên cột (Column) | Kiểu dữ liệu (Type) | PK / FK / REF / UQ /IDX | Nullable | Default | Validation & Business Rule |
| --- | --- | --- | --- | --- | --- |
| id | UUID(36) | PK | NOT NULL | gen_random_uuid() | UUIDv4 \| Khóa chính |
| consumer_group | VARCHAR(80) | UQ(UQ_PROCESSED_EVT), IDX | NOT NULL | - | Not blank \| Tên Kafka Consumer Group hoặc Worker Queue |
| event_id | UUID(36) | UQ(UQ_PROCESSED_EVT), IDX | NOT NULL | - | UUID từ Event Envelope \| Mã sự kiện duy nhất đã xử lý |
| event_type | VARCHAR(80) | - | NOT NULL | - | Not blank \| Loại sự kiện |
| tenant_id | UUID(36) | IDX | NULL | - | UUID \| Tenant liên quan |
| processed_at | TIMESTAMPTZ | IDX | NOT NULL | NOW() | UTC \| Thời điểm hoàn tất xử lý idempotent |

## 10.28. Từ điển dữ liệu (Data Dictionary)

Toàn bộ cấu trúc chi tiết 1132 trường dữ liệu trên 96 thực thể thuộc 11 Logical Databases đã được trình bày ngay trong từng bảng thực thể từ mục 10.4 đến 10.27 và được tổng hợp tra cứu tập trung tại Phụ lục K (Data Dictionary).

## 10.29. Ràng buộc và chỉ mục (Constraints and Indexes)

Các ràng buộc toàn vẹn (NOT NULL, UNIQUE, CHECK, Intra-Service FK RESTRICT) và chỉ mục hiệu năng quy mô 1 triệu người dùng cấp cơ sở dữ liệu PostgreSQL:

**Bảng 362. Danh mục ràng buộc toàn vẹn và chỉ mục trọng yếu (Critical Constraints & Indexes)**


| Loại ràng buộc / Chỉ mục | Bảng áp dụng & Biểu thức | Mục đích kỹ thuật & Nghiệp vụ |
| --- | --- | --- |
| Unique chống trùng Tenant/User | UQ_USER_TENANT_EMAIL ON users(tenant_id, LOWER(email)) WHERE deleted_at IS NULL | Đảm bảo mỗi email duy nhất trong một phạm vi đăng nhập và cho phép tái sử dụng sau xóa mềm. |
| Unique chống trùng Supplier | UQ_SUP_TAX_COUNTRY ON suppliers(country_code, tax_code) WHERE deleted_at IS NULL | Chống tạo trùng hồ sơ pháp nhân Nhà cung cấp. |
| Unique quan hệ BuyerSupplier | UQ_BUYER_SUPPLIER ON buyer_suppliers(tenant_id, supplier_id) WHERE deleted_at IS NULL | Mỗi Buyer chỉ duy trì 1 bản ghi quan hệ độc lập với 1 Supplier. |
| Unique chống trùng Hóa đơn | UQ_INV_DUP_CHECK ON supplier_invoices(tenant_id, supplier_id, LOWER(invoice_number)) WHERE deleted_at IS NULL | Chặn tuyệt đối nhập trùng số hóa đơn của cùng một NCC. |
| Unique chống thanh toán trùng | UQ_PAY_IDEM ON payments(tenant_id, idempotency_key) | Bảo đảm giao dịch thanh toán chỉ tạo tối đa 1 lần cho mỗi Idempotency-Key. |

---

<!-- pdf-page: 375 -->
#### [Trang 375 / 687]


| Loại ràng buộc / Chỉ mục | Bảng áp dụng & Biểu thức | Mục đích kỹ thuật & Nghiệp vụ |
| --- | --- | --- |
| Unique chống trùng Outbox/Inbox | UQ_PROC_EVT ON processed_events(consumer_group, event_id) \| IDX_OUTBOX_POLL ON outbox_events(status, next_retry_at) | Đảm bảo Kafka Idempotent Consumer và truy vấn Relay hiệu suất cao (SKIP LOCKED). |
| Named CHECK Constraints (22 quy tắc) | CHK_PR_SOURCED_QTY (sourced_qty BETWEEN 0 AND requested_qty); CHK_QC_SUM_QTY (passed_qty + failed_qty = inspected_qty); CHK_QUO_DISC_PCT (0..100); CHK_PAY_ALLOC (>= 0) | Chốt chặn cuối cùng tại DB cho số dư, phần trăm, tỷ giá và tổng số lượng kiểm định chất lượng. |
| Index tìm kiếm Contact quy mô 1M | IDX_USER_PHONE, IDX_EMP_EMAIL, IDX_EMP_PHONE, IDX_SUP_CTC_EMAIL, IDX_SUP_CTC_PHONE | Tối ưu tra cứu nhanh theo Email/Số điện thoại trên 1 triệu tài khoản không quét toàn bảng. |
| Cursor Pagination Index (No-OFFSET) | IDX_*_CURSOR ON (tenant_id, status, created_at DESC, id DESC) tại PR, RFQ, PO, Contract, Invoice, Payment, AuditLog | Tối ưu truy vấn Keyset Cursor Pagination ổn định ở độ sâu dữ liệu lớn. |
| Vector HNSW Index (pgvector) | INDEX USING hnsw (embedding vector_cosine_ops) trên db_ai_vector kèm lọc tenant_id | Tối ưu tìm kiếm ngữ nghĩa cô lập Tenant trong AI Service. |

## 10.30. Chiến lược lưu trữ dữ liệu (Data Retention Strategy)

**Bảng 363. Chiến lược lưu trữ và vòng đời dữ liệu (Data Retention Strategy)**


| Nhóm dữ liệu | Chiến lược lưu trữ & Thanh lọc (Retention & Archival Strategy) |
| --- | --- |
| Chứng từ giao dịch mua sắm & tài chính (PR, RFQ, Award, Contract, PO, GR, Invoice, Payment) | Không xóa vật lý (deleted_at cho bản nháp hợp lệ; chứng từ đã phát hành khóa xóa). Lưu trữ tối thiểu 07–10 năm theo quy định kế toán/kiểm toán doanh nghiệp (retention_until), hỗ trợ phân vùng bảng (table partitioning) theo năm nếu dữ liệu lớn. |
| Nhật ký kiểm toán (AuditLog & DocumentAccessLog) | Chính sách Append-only bất biến; tự động nén/đẩy sang kho lưu trữ lạnh (Cold Archive trên Object Storage có kiểm chứng hash) sau 24 tháng truy cập nóng. |
| Phiên đăng nhập & Token tạm thời (UserSession, OTP, Verification Token) | Dọn dẹp tự động qua batch job định kỳ sau 30 ngày kể từ khi hết hạn hoặc bị thu hồi. |
| Dữ liệu hội thoại và nhật ký sử dụng AI (AIConversation, AIModelUsage) | Lưu lịch sử usage theo chu kỳ thanh toán Tenant; ẩn danh hóa hoặc xóa theo yêu cầu đóng Tenant sau thời hạn bảo lưu. |

---
