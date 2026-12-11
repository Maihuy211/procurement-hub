# Phụ lục K. Từ điển Dữ liệu (Data Dictionary)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `594` – `656`

---

<!-- pdf-page: 594 -->
#### [Trang 594 / 687]

# PHỤ LỤC K. TỪ ĐIỂN DỮ LIỆU (DATA DICTIONARY)

Phụ lục K tổng hợp từ điển dữ liệu chi tiết toàn hệ thống cho 1132 cột dữ liệu thuộc 96 bảng PostgreSQL:

**Bảng 666. Từ điển dữ liệu đầy đủ toàn hệ thống theo DB per Service (Complete System Data Dictionary)**


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-001 (platform_users \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-001 (platform_users \| SVC-01) | email | VARCHAR(255) | UQ(UQ_PLAT_EMAIL), IDX | NOT NULL \| Def: - | Email hợp lệ, lowercase — Email đăng nhập duy nhất toàn nền tảng |
| ENT-001 (platform_users \| SVC-01) | password_hash | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Argon2id/BCrypt hash — Mật khẩu băm một chiều |
| ENT-001 (platform_users \| SVC-01) | full_name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | 2-150 ký tự — Họ và tên quản trị viên |
| ENT-001 (platform_users \| SVC-01) | role_code | VARCHAR(50) | NOT NULL | NOT NULL \| Def: 'PLATFORM_ADMIN' | Enum hợp lệ — Vai trò cấp nền tảng |
| ENT-001 (platform_users \| SVC-01) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'ACTIVE' | ACTIVE\|LOCKED\|DISABLED — Trạng thái tài khoản |
| ENT-001 (platform_users \| SVC-01) | mfa_enabled | BOOLEAN | NOT NULL | NOT NULL \| Def: TRUE | = TRUE (CHECK CHK_PLAT_MFA_REQUIRED) — Bắt buộc xác thực đa yếu tố (MUST = TRUE cho mọi Platform Admin) |
| ENT-001 (platform_users \| SVC-01) | last_login_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Lần đăng nhập gần nhất |
| ENT-001 (platform_users \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-001 (platform_users \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-001 (platform_users \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-001 (platform_users \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-001 (platform_users \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-001 (platform_users \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-002 (subscription_plans \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-002 (subscription_plans \| SVC-01) | code | VARCHAR(50) | UQ(UQ_PLAN_CODE), IDX | NOT NULL \| Def: - | Alphanumeric uppercase — Mã gói dịch vụ duy nhất |
| ENT-002 (subscription_plans \| SVC-01) | name | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên gói dịch vụ |

---

<!-- pdf-page: 595 -->
#### [Trang 595 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-002 (subscription_plans \| SVC-01) | max_users | INTEGER | NOT NULL | NOT NULL \| Def: 50 | > 0 — Số người dùng Buyer tối đa |
| ENT-002 (subscription_plans \| SVC-01) | max_storage_gb | INTEGER | NOT NULL | NOT NULL \| Def: 50 | > 0 — Dung lượng lưu trữ MinIO tối đa (GB) |
| ENT-002 (subscription_plans \| SVC-01) | monthly_ai_token_limit | BIGINT | NOT NULL | NOT NULL \| Def: 1000000 | >= 0 — Hạn mức token AI/tháng |
| ENT-002 (subscription_plans \| SVC-01) | features_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | JSON hợp lệ — Cờ tính năng theo gói |
| ENT-002 (subscription_plans \| SVC-01) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Cho phép đăng ký mới |
| ENT-002 (subscription_plans \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-002 (subscription_plans \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-002 (subscription_plans \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-002 (subscription_plans \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-002 (subscription_plans \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-002 (subscription_plans \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-003 (tenants \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính (tenant_id toàn hệ thống) |
| ENT-003 (tenants \| SVC-01) | tenant_code | VARCHAR(50) | UQ(UQ_TENANT_CODE), IDX | NOT NULL \| Def: - | Slug/Code duy nhất — Mã định danh Tenant |
| ENT-003 (tenants \| SVC-01) | name | VARCHAR(200) | IDX | NOT NULL \| Def: - | Not blank — Tên tổ chức thuê bao |
| ENT-003 (tenants \| SVC-01) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'PENDING_ACTIVATION' | PENDING_ACTIVATION\| ACTIVE\|SUSPENDED\|TE RMINATED — Trạng thái vận hành Tenant |
| ENT-003 (tenants \| SVC-01) | isolation_mode | VARCHAR(40) | NOT NULL | NOT NULL \| Def: 'DB_PER_SERVICE_TENA NT_PREDICATE' | Enum — Chiến lược cách ly dữ liệu theo Database per Service & Tenant Predicate |
| ENT-003 (tenants \| SVC-01) | suspended_reason | TEXT | NULL | NULL \| Def: - | Bắt buộc khi SUSPENDED — Lý do tạm ngừng |
| ENT-003 (tenants \| SVC-01) | activated_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Ngày kích hoạt chính thức |
| ENT-003 (tenants \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-003 (tenants \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-003 (tenants \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |

---

<!-- pdf-page: 596 -->
#### [Trang 596 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-003 (tenants \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-003 (tenants \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-003 (tenants \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-004 (tenant_subscriptions \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-004 (tenant_subscriptions \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu thuê bao [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-004 (tenant_subscriptions \| SVC-01) | plan_id | UUID(36) | FK->subscription_plans.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Gói dịch vụ đăng ký [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-004 (tenant_subscriptions \| SVC-01) | start_date | DATE | IDX | NOT NULL \| Def: - | <= end_date (CHECK CHK_SUB_DATES) — Ngày bắt đầu chu kỳ |
| ENT-004 (tenant_subscriptions \| SVC-01) | end_date | DATE | IDX | NOT NULL \| Def: - | >= start_date (CHECK CHK_SUB_DATES) — Ngày kết thúc chu kỳ |
| ENT-004 (tenant_subscriptions \| SVC-01) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'ACTIVE' | TRIAL\|ACTIVE\|EXPIRED\| CANCELLED — Trạng thái gói thuê bao |
| ENT-004 (tenant_subscriptions \| SVC-01) | custom_quota_json | JSONB | NULL | NULL \| Def: - | JSON — Ghi đè hạn mức riêng nếu có |
| ENT-004 (tenant_subscriptions \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-004 (tenant_subscriptions \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-004 (tenant_subscriptions \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-004 (tenant_subscriptions \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-004 (tenant_subscriptions \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-004 (tenant_subscriptions \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-005 (platform_settings \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-005 (platform_settings \| SVC-01) | setting_key | VARCHAR(100) | UQ(UQ_PLAT_SET_KEY), IDX | NOT NULL \| Def: - | Namespace dot-key — Khóa cấu hình duy nhất |
| ENT-005 (platform_settings \| SVC-01) | setting_value | TEXT | NOT NULL | NOT NULL \| Def: - | Not null — Giá trị cấu hình (mã hóa nếu là secret) |
| ENT-005 (platform_settings \| SVC-01) | value_type | VARCHAR(20) | NOT NULL | NOT NULL \| Def: 'STRING' | STRING\|INT\|BOOL\|JSON \|SECRET — Kiểu dữ liệu diễn giải |

---

<!-- pdf-page: 597 -->
#### [Trang 597 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-005 (platform_settings \| SVC-01) | description | TEXT | NULL | NULL \| Def: - | Text — Giải thích ý nghĩa cấu hình |
| ENT-005 (platform_settings \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-005 (platform_settings \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-005 (platform_settings \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-005 (platform_settings \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-005 (platform_settings \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-005 (platform_settings \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-006 (users \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính (identity_user_id) |
| ENT-006 (users \| SVC-01) | account_scope | VARCHAR(30) | IDX | NOT NULL \| Def: 'BUYER_USER' | BUYER_USER\|SUPPLIER_USER (CHECK CHK_USER_SCOPE_BINDING) — Phân loại cổng đăng nhập |
| ENT-006 (users \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_USER_SCOPE_EMAIL), IDX | NULL \| Def: - | NOT NULL nếu BUYER_USER; NULL nếu SUPPLIER_USER — Tenant chứa tài khoản Buyer [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-006 (users \| SVC-01) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Supplier gắn kết cho đăng nhập Supplier Portal [Cross-Service Logical Ref -> SVC-02] |
| ENT-006 (users \| SVC-01) | email | VARCHAR(255) | UQ(UQ_USER_SCOPE_EMAIL), IDX | NOT NULL \| Def: - | Email chuẩn RFC, INDEX + Partial UQ WHERE deleted_at IS NULL — Email đăng nhập duy nhất theo scope |
| ENT-006 (users \| SVC-01) | phone | VARCHAR(40) | IDX | NULL \| Def: - | E.164, Indexed tra cứu nhanh quy mô 1M user — Số điện thoại liên hệ/xác thực |
| ENT-006 (users \| SVC-01) | password_hash | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Argon2id/BCrypt — Mật khẩu băm một chiều |
| ENT-006 (users \| SVC-01) | full_name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên hiển thị |
| ENT-006 (users \| SVC-01) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'PENDING_VERIFICATIO N' | PENDING_VERIFICATION \|ACTIVE\|LOCKED\|DISABLED — Trạng thái tài khoản |
| ENT-006 (users \| SVC-01) | auth_version | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 (CHECK CHK_AUTH_VER_POS) — Tăng khi thu hồi quyền/khóa tài khoản để vô hiệu hóa JWT tức thì |

---

<!-- pdf-page: 598 -->
#### [Trang 598 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-006 (users \| SVC-01) | failed_login_attempts | INTEGER | NOT NULL | NOT NULL \| Def: 0 | >= 0 (CHECK CHK_FAILED_ATTEMPTS) — Đếm sai mật khẩu chống brute-force |
| ENT-006 (users \| SVC-01) | locked_until | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm mở khóa tự động |
| ENT-006 (users \| SVC-01) | email_verified_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm xác minh email |
| ENT-006 (users \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-006 (users \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-006 (users \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-006 (users \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-006 (users \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-006 (users \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-007 (user_sessions \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-007 (user_sessions \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NULL \| Def: - | NULL nếu Supplier/Platform — Ngữ cảnh Tenant của phiên [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-007 (user_sessions \| SVC-01) | user_id | UUID(36) | FK->users.id (RESTRICT), IDX | NULL \| Def: - | FK tới users.id (CHECK CHK_SESSION_OWNER) — ID tài khoản Buyer hoặc Supplier [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-007 (user_sessions \| SVC-01) | platform_user_id | UUID(36) | FK->platform_users.id (RESTRICT), IDX | NULL \| Def: - | FK tới platform_users.id (CHECK CHK_SESSION_OWNER) — ID tài khoản Platform Admin [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-007 (user_sessions \| SVC-01) | refresh_token_hash | VARCHAR(128) | UQ(UQ_SESSION_TOKEN ), IDX | NOT NULL \| Def: - | SHA-256 hex — Mã băm Refresh Token |
| ENT-007 (user_sessions \| SVC-01) | family_id | UUID(36) | IDX | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Chuỗi phiên phát hiện Token Reuse |
| ENT-007 (user_sessions \| SVC-01) | ip_address | VARCHAR(45) | NULL | NULL \| Def: - | IPv4/IPv6 — Địa chỉ IP khởi tạo |
| ENT-007 (user_sessions \| SVC-01) | user_agent | VARCHAR(512) | NULL | NULL \| Def: - | Text — Thông tin trình duyệt/thiết bị |
| ENT-007 (user_sessions \| SVC-01) | expires_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: - | > created_at (CHECK CHK_SESSION_EXPIRY) — Hạn sử dụng phiên |
| ENT-007 (user_sessions \| SVC-01) | revoked_at | TIMESTAMPTZ | IDX | NULL \| Def: - | UTC — Thời điểm thu hồi phiên |
| ENT-007 (user_sessions \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm tạo phiên |
| ENT-008 (roles \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 599 -->
#### [Trang 599 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-008 (roles \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_ROLE_TENANT_CODE), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu vai trò [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-008 (roles \| SVC-01) | code | VARCHAR(60) | UQ(UQ_ROLE_TENANT_CODE), IDX | NOT NULL \| Def: - | Uppercase code — Mã vai trò duy nhất trong Tenant |
| ENT-008 (roles \| SVC-01) | name | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên vai trò |
| ENT-008 (roles \| SVC-01) | data_scope | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'OWN' | TENANT\|DEPARTMENT\| OWN — Phạm vi dữ liệu mặc định của vai trò |
| ENT-008 (roles \| SVC-01) | is_system_preset | BOOLEAN | NOT NULL | NOT NULL \| Def: FALSE | Boolean — Vai trò chuẩn hệ thống khởi tạo cho Tenant |
| ENT-008 (roles \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-008 (roles \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-008 (roles \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-008 (roles \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-008 (roles \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-008 (roles \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-009 (permissions \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-009 (permissions \| SVC-01) | code | VARCHAR(80) | UQ(UQ_PERM_CODE), IDX | NOT NULL \| Def: - | e.g., PR_CREATE — Mã quyền bất biến |
| ENT-009 (permissions \| SVC-01) | module_code | VARCHAR(20) | IDX | NOT NULL \| Def: - | MOD-01..MOD-23 — Module sở hữu quyền |
| ENT-009 (permissions \| SVC-01) | name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Mô tả quyền |
| ENT-009 (permissions \| SVC-01) | allowed_scope | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'TENANT' | SYSTEM\|TENANT\|DEPA RTMENT\|OWN\|SUPPLIE R\|TRANSACTION — Phạm vi áp dụng tối đa |
| ENT-010 (user_roles \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-010 (user_roles \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant của gán quyền [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-010 (user_roles \| SVC-01) | user_id | UUID(36) | FK->users.id (RESTRICT), UQ(UQ_USER_ROLE), IDX | NOT NULL \| Def: - | FK hợp lệ — Người dùng được gán [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-010 (user_roles \| SVC-01) | role_id | UUID(36) | FK->roles.id (RESTRICT), UQ(UQ_USER_ROLE), IDX | NOT NULL \| Def: - | FK hợp lệ — Vai trò được gán [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-010 (user_roles \| SVC-01) | department_scope_id | UUID(36) | FK->departments.id (RESTRICT), UQ(UQ_USER_ROLE) | NULL \| Def: - | NULL nếu theo phòng ban nhân viên — Giới hạn phạm vi phòng ban cụ thể [Intra-DB SQL FK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 600 -->
#### [Trang 600 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-010 (user_roles \| SVC-01) | assigned_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Ngày gán |
| ENT-010 (user_roles \| SVC-01) | assigned_by | UUID(36) | NULL | NULL \| Def: - | UUID — Người gán quyền |
| ENT-011 (role_permissions \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-011 (role_permissions \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-011 (role_permissions \| SVC-01) | role_id | UUID(36) | FK->roles.id (RESTRICT), UQ(UQ_ROLE_PERM), IDX | NOT NULL \| Def: - | FK hợp lệ — Vai trò [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-011 (role_permissions \| SVC-01) | permission_id | UUID(36) | FK->permissions.id (RESTRICT), UQ(UQ_ROLE_PERM), IDX | NOT NULL \| Def: - | FK hợp lệ — Quyền hạn [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-012 (companies \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-012 (companies \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_COMPANY_TENANT), IDX | NOT NULL \| Def: - | FK 1:1 với Tenant — Đảm bảo 1 Tenant = 1 hồ sơ pháp nhân chính [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-012 (companies \| SVC-01) | legal_name | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên pháp lý doanh nghiệp |
| ENT-012 (companies \| SVC-01) | tax_code | VARCHAR(50) | IDX | NOT NULL \| Def: - | Not blank — Mã số thuế doanh nghiệp |
| ENT-012 (companies \| SVC-01) | default_currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Đơn vị tiền tệ mặc định |
| ENT-012 (companies \| SVC-01) | fiscal_year_start_month | SMALLINT | NOT NULL | NOT NULL \| Def: 1 | 1..12 — Tháng bắt đầu năm tài chính |
| ENT-012 (companies \| SVC-01) | address | TEXT | NULL | NULL \| Def: - | Text — Địa chỉ xuất hóa đơn/trụ sở |
| ENT-012 (companies \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-012 (companies \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-012 (companies \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-012 (companies \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-012 (companies \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-012 (companies \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-013 (company_branches \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-013 (company_branches \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_BRANCH_CODE) , IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-013 (company_branches \| SVC-01) | company_id | UUID(36) | FK->companies.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Thuộc Company [Intra-DB SQLFK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 601 -->
#### [Trang 601 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-013 (company_branches \| SVC-01) | branch_code | VARCHAR(40) | UQ(UQ_BRANCH_CODE) , IDX | NOT NULL \| Def: - | Not blank — Mã chi nhánh/địa điểm |
| ENT-013 (company_branches \| SVC-01) | name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên chi nhánh/điểm nhận hàng |
| ENT-013 (company_branches \| SVC-01) | shipping_address | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Địa chỉ giao nhận hàng |
| ENT-013 (company_branches \| SVC-01) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Trạng thái hoạt động |
| ENT-013 (company_branches \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-013 (company_branches \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-013 (company_branches \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-013 (company_branches \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-013 (company_branches \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-013 (company_branches \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-014 (departments \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-014 (departments \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_DEPT_CODE), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-014 (departments \| SVC-01) | company_id | UUID(36) | FK->companies.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Công ty [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-014 (departments \| SVC-01) | parent_department_id | UUID(36) | FK->departments.id (RESTRICT), IDX | NULL \| Def: - | Không tự tham chiếu vòng — Phòng ban cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-014 (departments \| SVC-01) | department_code | VARCHAR(40) | UQ(UQ_DEPT_CODE), IDX | NOT NULL \| Def: - | Not blank — Mã phòng ban |
| ENT-014 (departments \| SVC-01) | name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên phòng ban |
| ENT-014 (departments \| SVC-01) | manager_employee_id | UUID(36) | FK->employees.id (RESTRICT) | NULL \| Def: - | FK nhân viên cùng Tenant — Trưởng phòng ban mặc định [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-014 (departments \| SVC-01) | cost_center_code | VARCHAR(50) | NULL | NULL \| Def: - | Alphanumeric — Mã trung tâm chi phí phục vụ ngân sách |
| ENT-014 (departments \| SVC-01) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Đang hoạt động |
| ENT-014 (departments \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |

---

<!-- pdf-page: 602 -->
#### [Trang 602 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-014 (departments \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-014 (departments \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-014 (departments \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-014 (departments \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-014 (departments \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-015 (employees \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-015 (employees \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), UQ(UQ_EMP_CODE), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-015 (employees \| SVC-01) | user_id | UUID(36) | FK->users.id (RESTRICT), UQ(UQ_EMP_USER), IDX | NULL \| Def: - | FK 1:1 tùy chọn — Tài khoản đăng nhập tương ứng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-015 (employees \| SVC-01) | department_id | UUID(36) | FK->departments.id (RESTRICT), IDX | NOT NULL \| Def: - | FK cùng Tenant — Phòng ban công tác [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-015 (employees \| SVC-01) | employee_code | VARCHAR(40) | UQ(UQ_EMP_CODE), IDX | NOT NULL \| Def: - | Not blank (Partial UQ WHERE deleted_at IS NULL) — Mã nhân viên duy nhất trong Tenant |
| ENT-015 (employees \| SVC-01) | full_name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Họ và tên |
| ENT-015 (employees \| SVC-01) | phone | VARCHAR(40) | IDX | NULL \| Def: - | E.164, Indexed tra cứu nhanh — Số điện thoại công vụ nhân viên |
| ENT-015 (employees \| SVC-01) | job_title | VARCHAR(100) | NULL | NULL \| Def: - | Text — Chức danh phục vụ quy tắc phê duyệt |
| ENT-015 (employees \| SVC-01) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'ACTIVE' | ACTIVE\|ON_LEAVE\|INACTIVE — Trạng thái làm việc |
| ENT-015 (employees \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-015 (employees \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-015 (employees \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-015 (employees \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-015 (employees \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-015 (employees \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-016 (budget_periods \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 603 -->
#### [Trang 603 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-016 (budget_periods \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_BUD_PER_CODE ), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-016 (budget_periods \| SVC-07) | period_code | VARCHAR(40) | UQ(UQ_BUD_PER_CODE ), IDX | NOT NULL \| Def: - | e.g., FY2026-Q4 — Mã kỳ ngân sách |
| ENT-016 (budget_periods \| SVC-07) | name | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên kỳ ngân sách |
| ENT-016 (budget_periods \| SVC-07) | start_date | DATE | IDX | NOT NULL \| Def: - | <= end_date — Ngày hiệu lực bắt đầu |
| ENT-016 (budget_periods \| SVC-07) | end_date | DATE | IDX | NOT NULL \| Def: - | >= start_date — Ngày kết thúc kỳ |
| ENT-016 (budget_periods \| SVC-07) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | DRAFT\|OPEN\|CLOSED — Chỉ kỳ OPEN mới cho phép giữ chỗ mới |
| ENT-016 (budget_periods \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-016 (budget_periods \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-016 (budget_periods \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-016 (budget_periods \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-016 (budget_periods \| SVC-07) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-016 (budget_periods \| SVC-07) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-017 (budgets \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-017 (budgets \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-017 (budgets \| SVC-07) | budget_period_id | UUID(36) | FK->budget_periods.id (RESTRICT), UQ(UQ_BUDGET_DIM), IDX | NOT NULL \| Def: - | FK hợp lệ — Kỳ ngân sách [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-017 (budgets \| SVC-07) | department_id | UUID(36) | REF->SVC-01:departments.id, UQ(UQ_BUDGET_DIM), IDX | NULL \| Def: - | Logical UUID -> SVC-01:departments.id (Không FK SQL xuyên DB) — Phòng ban áp dụng (NULL = toàn công ty) [Cross-Service Logical Ref -> SVC-01] |
| ENT-017 (budgets \| SVC-07) | category_id | UUID(36) | REF->SVC-03:catalog_categories.id, UQ(UQ_BUDGET_DIM), IDX | NULL \| Def: - | Logical UUID -> SVC-03:catalog_categories.id (Không FK SQL xuyên DB) — Danh mục áp dụng (NULL = mọi danh mục) [Cross-Service Logical Ref -> SVC-03] |

---

<!-- pdf-page: 604 -->
#### [Trang 604 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-017 (budgets \| SVC-07) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ ngân sách |
| ENT-017 (budgets \| SVC-07) | allocated_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng ngân sách phân bổ |
| ENT-017 (budgets \| SVC-07) | reserved_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số tiền đang giữ chỗ từ PR chờ duyệt |
| ENT-017 (budgets \| SVC-07) | committed_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số tiền đã cam kết qua PO phát hành |
| ENT-017 (budgets \| SVC-07) | consumed_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số tiền thực chi qua Payment thành công |
| ENT-017 (budgets \| SVC-07) | control_mode | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'HARD_BLOCK' | HARD_BLOCK\|WARN_O NLY\|OVERRIDE_WITH_APPROVAL — Chính sách xử lý vượt ngân sách |
| ENT-017 (budgets \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-017 (budgets \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-017 (budgets \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-017 (budgets \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-017 (budgets \| SVC-07) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-017 (budgets \| SVC-07) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-018 (budget_allocations \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-018 (budget_allocations \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-018 (budget_allocations \| SVC-07) | budget_id | UUID(36) | FK->budgets.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Ngân sách được điều chỉnh [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-018 (budget_allocations \| SVC-07) | allocation_type | VARCHAR(30) | NOT NULL | NOT NULL \| Def: - | INITIAL\|SUPPLEMENT\|R EDUCTION\|TRANSFER — Loại điều chỉnh |
| ENT-018 (budget_allocations \| SVC-07) | amount_delta | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | Khác 0; CHECK (amount_delta <> 0) [CHK_BUD_ALLOC_NONZERO] — Số tiền tăng/giảm |
| ENT-018 (budget_allocations \| SVC-07) | reason | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Lý do điều chỉnh bắt buộc |
| ENT-018 (budget_allocations \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-018 (budget_allocations \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-018 (budget_allocations \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |

---

<!-- pdf-page: 605 -->
#### [Trang 605 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-018 (budget_allocations \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-019 (budget_transactions \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-019 (budget_transactions \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-019 (budget_transactions \| SVC-07) | budget_id | UUID(36) | FK->budgets.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Ngân sách bị tác động [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-019 (budget_transactions \| SVC-07) | tx_type | VARCHAR(30) | IDX | NOT NULL \| Def: - | RESERVE\|RELEASE_RESE RVE\|COMMIT\|RELEASE_COMMIT\|CONSUME — Loại bút toán |
| ENT-019 (budget_transactions \| SVC-07) | source_type | VARCHAR(30) | IDX | NOT NULL \| Def: - | PR\|PO\|PAYMENT — Loại chứng từ nguồn |
| ENT-019 (budget_transactions \| SVC-07) | source_id | UUID(36) | IDX | NOT NULL \| Def: - | UUID chứng từ — ID chứng từ nguồn |
| ENT-019 (budget_transactions \| SVC-07) | amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số tiền tác động |
| ENT-019 (budget_transactions \| SVC-07) | balance_after | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | CHECK (balance_after >= 0) [CHK_BUD_TX_BAL] — Số dư khả dụng ngay sau giao dịch |
| ENT-019 (budget_transactions \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm hạch toán |
| ENT-019 (budget_transactions \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID — Người thực hiện |
| ENT-020 (suppliers \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-020 (suppliers \| SVC-02) | supplier_global_code | VARCHAR(40) | UQ(UQ_SUP_GCODE), IDX | NOT NULL \| Def: - | Auto-generated — Mã định danh nhà cung cấp toàn nền tảng |
| ENT-020 (suppliers \| SVC-02) | legal_name | VARCHAR(255) | IDX | NOT NULL \| Def: - | Not blank — Tên pháp lý nhà cung cấp |
| ENT-020 (suppliers \| SVC-02) | tax_code | VARCHAR(60) | UQ(UQ_SUP_TAX_COUNTRY), IDX | NOT NULL \| Def: - | Not blank — Mã số thuế/Đăng ký kinh doanh |
| ENT-020 (suppliers \| SVC-02) | country_code | CHAR(2) | IDX | NOT NULL \| Def: 'VN' | ISO 3166-1 alpha-2 — Quốc gia đăng ký (kết hợp tax_code chống trùng) |
| ENT-020 (suppliers \| SVC-02) | registration_source | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'SELF_REGISTERED' | SELF_REGISTERED\|INVITED — Nguồn tham gia nền tảng |
| ENT-020 (suppliers \| SVC-02) | kyb_status | VARCHAR(30) | IDX | NOT NULL \| Def: 'UNVERIFIED' | UNVERIFIED\|UNDER_RE VIEW\|VERIFIED\|REJECTED — Trạng thái xác minh hồ sơ chung |
| ENT-020 (suppliers \| SVC-02) | website | VARCHAR(255) | NULL | NULL \| Def: - | URL hợp lệ — Website doanh nghiệp |

---

<!-- pdf-page: 606 -->
#### [Trang 606 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-020 (suppliers \| SVC-02) | summary | TEXT | NULL | NULL \| Def: - | Text — Giới thiệu năng lực cung ứng |
| ENT-020 (suppliers \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-020 (suppliers \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-020 (suppliers \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-020 (suppliers \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-020 (suppliers \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-020 (suppliers \| SVC-02) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-021 (supplier_members \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-021 (supplier_members \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), UQ(UQ_SUP_MEM_IDUSER), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp sở hữu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-021 (supplier_members \| SVC-02) | identity_user_id | UUID(36) | REF->SVC-01:users.id, UQ(UQ_SUP_MEM_IDUSER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Tài khoản đăng nhập thống nhất tại Identity Service [Cross-Service Logical Ref -> SVC-01] |
| ENT-021 (supplier_members \| SVC-02) | full_name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên thành viên NCC |
| ENT-021 (supplier_members \| SVC-02) | member_role | VARCHAR(30) | IDX | NOT NULL \| Def: 'PORTAL_ADMIN' | PORTAL_ADMIN\|SALES_BIDDER\|FINANCE_BILLING — Vai trò nghiệp vụ nội bộ NCC |
| ENT-021 (supplier_members \| SVC-02) | is_primary_admin | BOOLEAN | NOT NULL | NOT NULL \| Def: FALSE | Boolean — Đầu mối quản trị chính của Supplier |
| ENT-021 (supplier_members \| SVC-02) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'ACTIVE' | PENDING_VERIFICATION \|ACTIVE\|DISABLED — Trạng thái thành viên |
| ENT-021 (supplier_members \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-021 (supplier_members \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-021 (supplier_members \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-021 (supplier_members \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-021 (supplier_members \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-021 (supplier_members \| SVC-02) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |

---

<!-- pdf-page: 607 -->
#### [Trang 607 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-022 (supplier_contacts \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-022 (supplier_contacts \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-022 (supplier_contacts \| SVC-02) | full_name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên người liên hệ |
| ENT-022 (supplier_contacts \| SVC-02) | contact_type | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'SALES' | SALES\|FINANCE\|LEGAL\| TECHNICAL — Vai trò liên hệ |
| ENT-022 (supplier_contacts \| SVC-02) | email | VARCHAR(255) | IDX | NOT NULL \| Def: - | Email RFC, Indexed — Email liên hệ (có B-Tree Index) |
| ENT-022 (supplier_contacts \| SVC-02) | phone | VARCHAR(40) | IDX | NULL \| Def: - | E.164, Indexed — Số điện thoại (có B-Tree Index) |
| ENT-022 (supplier_contacts \| SVC-02) | is_primary | BOOLEAN | NOT NULL | NOT NULL \| Def: FALSE | Boolean — Đầu mối chính |
| ENT-022 (supplier_contacts \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-022 (supplier_contacts \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-022 (supplier_contacts \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-022 (supplier_contacts \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-022 (supplier_contacts \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-023 (supplier_addresses \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-023 (supplier_addresses \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-023 (supplier_addresses \| SVC-02) | address_type | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'HEADQUARTER' | HEADQUARTER\|WAREH OUSE\|BILLING — Loại địa chỉ |
| ENT-023 (supplier_addresses \| SVC-02) | address_line | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Địa chỉ chi tiết |
| ENT-023 (supplier_addresses \| SVC-02) | city | VARCHAR(100) | NULL | NULL \| Def: - | Text — Tỉnh/Thành phố |
| ENT-023 (supplier_addresses \| SVC-02) | country_code | CHAR(2) | NOT NULL | NOT NULL \| Def: 'VN' | ISO 3166-1 — Mã quốc gia |
| ENT-023 (supplier_addresses \| SVC-02) | is_default | BOOLEAN | NOT NULL | NOT NULL \| Def: FALSE | Boolean — Địa chỉ mặc định |
| ENT-023 (supplier_addresses \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |

---

<!-- pdf-page: 608 -->
#### [Trang 608 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-023 (supplier_addresses \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-023 (supplier_addresses \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-023 (supplier_addresses \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-023 (supplier_addresses \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-024 (supplier_documents \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-024 (supplier_documents \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-024 (supplier_documents \| SVC-02) | document_id | UUID(36) | REF->SVC-08:documents.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-08:documents.id (Không FK SQL xuyên DB) — Tệp lưu trữ vật lý trên MinIO [Cross-Service Logical Ref -> SVC-08] |
| ENT-024 (supplier_documents \| SVC-02) | doc_category | VARCHAR(50) | IDX | NOT NULL \| Def: - | BUSINESS_LICENSE\|TAX _CERT\|ISO_CERT\|BANK_PROOF\|OTHER — Phân loại hồ sơ pháp lý |
| ENT-024 (supplier_documents \| SVC-02) | issue_date | DATE | NULL | NULL \| Def: - | Date — Ngày cấp |
| ENT-024 (supplier_documents \| SVC-02) | expiry_date | DATE | IDX | NULL \| Def: - | >= issue_date — Ngày hết hạn để hệ thống nhắc hạn |
| ENT-024 (supplier_documents \| SVC-02) | verification_status | VARCHAR(30) | IDX | NOT NULL \| Def: 'PENDING' | PENDING\|VERIFIED\|REJ ECTED\|EXPIRED — Trạng thái xác minh tài liệu |
| ENT-024 (supplier_documents \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-024 (supplier_documents \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-024 (supplier_documents \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-024 (supplier_documents \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-024 (supplier_documents \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-024 (supplier_documents \| SVC-02) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-025 (supplier_verifications \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 609 -->
#### [Trang 609 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-025 (supplier_verifications \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp được thẩm định [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-025 (supplier_verifications \| SVC-02) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Buyer thực hiện thẩm định riêng nếu có [Cross-Service Logical Ref -> SVC-01] |
| ENT-025 (supplier_verifications \| SVC-02) | verifier_id | UUID(36) | NOT NULL | NOT NULL \| Def: - | UUID — Người thẩm định |
| ENT-025 (supplier_verifications \| SVC-02) | decision | VARCHAR(30) | NOT NULL | NOT NULL \| Def: - | APPROVED\|REJECTED\|N EED_MORE_INFO — Kết quả kiểm tra |
| ENT-025 (supplier_verifications \| SVC-02) | notes | TEXT | NULL | NULL \| Def: - | Bắt buộc khi REJECTED — Nhận xét kiểm tra |
| ENT-025 (supplier_verifications \| SVC-02) | verified_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm quyết định |
| ENT-026 (buyer_suppliers \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-026 (buyer_suppliers \| SVC-02) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_BUYER_SUPPLIER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Buyer Tenant sở hữu quan hệ [Cross-Service Logical Ref -> SVC-01] |
| ENT-026 (buyer_suppliers \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), UQ(UQ_BUYER_SUPPLIER), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp liên kết [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-026 (buyer_suppliers \| SVC-02) | internal_supplier_code | VARCHAR(50) | IDX | NULL \| Def: - | Unique per tenant if set — Mã NCC nội bộ tại Buyer |
| ENT-026 (buyer_suppliers \| SVC-02) | relationship_status | VARCHAR(30) | IDX | NOT NULL \| Def: 'PENDING_APPROVAL' | INVITED\|PENDING_APP ROVAL\|APPROVED\|SUS PENDED\|BLACKLISTED — Trạng thái quan hệ độc lập tại Buyer này |
| ENT-026 (buyer_suppliers \| SVC-02) | payment_terms | VARCHAR(80) | NULL | NULL \| Def: 'NET_30' | Text — Điều khoản thanh toán thỏa thuận riêng |
| ENT-026 (buyer_suppliers \| SVC-02) | risk_level | VARCHAR(20) | IDX | NOT NULL \| Def: 'LOW' | LOW\|MEDIUM\|HIGH\|C RITICAL — Mức rủi ro tại Buyer |
| ENT-026 (buyer_suppliers \| SVC-02) | approved_by | UUID(36) | NULL | NULL \| Def: - | UUID — Người phê duyệt NCC |
| ENT-026 (buyer_suppliers \| SVC-02) | approved_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Ngày phê duyệt |
| ENT-026 (buyer_suppliers \| SVC-02) | status_reason | TEXT | NULL | NULL \| Def: - | Bắt buộc khi SUSPENDED/BLACKLISTED — Lý do thay đổi trạng thái |
| ENT-026 (buyer_suppliers \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |

---

<!-- pdf-page: 610 -->
#### [Trang 610 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-026 (buyer_suppliers \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-026 (buyer_suppliers \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-026 (buyer_suppliers \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-026 (buyer_suppliers \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-026 (buyer_suppliers \| SVC-02) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-027 (supplier_invitations \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-027 (supplier_invitations \| SVC-02) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Buyer gửi lời mời [Cross-Service Logical Ref -> SVC-01] |
| ENT-027 (supplier_invitations \| SVC-02) | invited_email | VARCHAR(255) | IDX | NOT NULL \| Def: - | Email hợp lệ, Indexed — Email người nhận lời mời |
| ENT-027 (supplier_invitations \| SVC-02) | invited_company_name | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên công ty dự kiến |
| ENT-027 (supplier_invitations \| SVC-02) | invitation_token_hash | VARCHAR(128) | UQ(UQ_INV_TOKEN), IDX | NOT NULL \| Def: - | SHA-256 hex — Mã băm token mời duy nhất |
| ENT-027 (supplier_invitations \| SVC-02) | access_scope | VARCHAR(40) | NOT NULL | NOT NULL \| Def: 'ONBOARDING_AND_RF Q' | ONBOARDING_ONLY\|O NBOARDING_AND_RFQ — Phạm vi quyền truy cập khi chấp nhận mời |
| ENT-027 (supplier_invitations \| SVC-02) | linked_rfq_id | UUID(36) | REF->SVC-03:rfqs.id | NULL \| Def: - | Logical UUID -> SVC-03:rfqs.id (Không FK SQL xuyên DB) — RFQ gắn kèm lời mời nếu mời trực tiếp cho RFQ [Cross-Service Logical Ref -> SVC-03] |
| ENT-027 (supplier_invitations \| SVC-02) | claimed_supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), IDX | NULL \| Def: - | FK khi đã liên kết — Supplier đã nhận lời mời (mới hoặc có sẵn) [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-027 (supplier_invitations \| SVC-02) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'PENDING' | PENDING\|ACCEPTED\|EX PIRED\|REVOKED — Trạng thái lời mời |
| ENT-027 (supplier_invitations \| SVC-02) | expires_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: - | > created_at (CHECK CHK_INV_EXPIRY) — Thời hạn hiệu lực lời mời |
| ENT-027 (supplier_invitations \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-027 (supplier_invitations \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |

---

<!-- pdf-page: 611 -->
#### [Trang 611 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-027 (supplier_invitations \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-027 (supplier_invitations \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-027 (supplier_invitations \| SVC-02) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-027 (supplier_invitations \| SVC-02) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-028 (supplier_categories \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-028 (supplier_categories \| SVC-02) | supplier_id | UUID(36) | FK->suppliers.id (RESTRICT), UQ(UQ_SUP_CAT), IDX | NOT NULL \| Def: - | FK hợp lệ — Nhà cung cấp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-028 (supplier_categories \| SVC-02) | category_id | UUID(36) | REF->SVC-03:catalog_categories.id, UQ(UQ_SUP_CAT), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-03:catalog_categories.id (Không FK SQL xuyên DB) — Danh mục ngành hàng [Cross-Service Logical Ref -> SVC-03] |
| ENT-029 (supplier_evaluations \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-029 (supplier_evaluations \| SVC-02) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant thực hiện đánh giá [Cross-Service Logical Ref -> SVC-01] |
| ENT-029 (supplier_evaluations \| SVC-02) | buyer_supplier_id | UUID(36) | FK->buyer_suppliers.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Quan hệ BuyerSupplier được đánh giá [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-029 (supplier_evaluations \| SVC-02) | period_label | VARCHAR(40) | IDX | NOT NULL \| Def: - | e.g., 2026-Q4 — Kỳ đánh giá |
| ENT-029 (supplier_evaluations \| SVC-02) | overall_score | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: - | 0..100; CHECK (overall_score BETWEEN0 AND 100) [CHK_SUP_EVAL_SCORE] — Điểm tổng hợp |
| ENT-029 (supplier_evaluations \| SVC-02) | criteria_scores_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | JSON — Điểm thành phần (OTD, chất lượng, phản hồi, giá) |
| ENT-029 (supplier_evaluations \| SVC-02) | grade | VARCHAR(10) | NOT NULL | NOT NULL \| Def: - | A\|B\|C\|D — Xếp hạng hiệu suất |
| ENT-029 (supplier_evaluations \| SVC-02) | comments | TEXT | NULL | NULL \| Def: - | Text — Nhận xét chi tiết |
| ENT-029 (supplier_evaluations \| SVC-02) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-029 (supplier_evaluations \| SVC-02) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |

---

<!-- pdf-page: 612 -->
#### [Trang 612 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-029 (supplier_evaluations \| SVC-02) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-029 (supplier_evaluations \| SVC-02) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-029 (supplier_evaluations \| SVC-02) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-030 (supplier_performance_records \| SVC-02) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-030 (supplier_performance_records \| SVC-02) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant ghi nhận [Cross-Service Logical Ref -> SVC-01] |
| ENT-030 (supplier_performance_records \| SVC-02) | buyer_supplier_id | UUID(36) | FK->buyer_suppliers.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Quan hệ BuyerSupplier [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-030 (supplier_performance_records \| SVC-02) | po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NULL \| Def: - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) — PO phát sinh sự kiện [Cross-Service Logical Ref -> SVC-05] |
| ENT-030 (supplier_performance_records \| SVC-02) | metric_type | VARCHAR(40) | IDX | NOT NULL \| Def: - | ON_TIME_DELIVERY\|DE FECT_RATE\|RESPONSE_HOURS\|DISPUTE — Loại chỉ số |
| ENT-030 (supplier_performance_records \| SVC-02) | metric_value | NUMERIC(12,4) | NOT NULL | NOT NULL \| Def: - | CHECK (metric_value >= 0) [CHK_SUP_PERF_VAL] — Giá trị đo đạc |
| ENT-030 (supplier_performance_records \| SVC-02) | recorded_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm phát sinh |
| ENT-031 (catalog_categories \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-031 (catalog_categories \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Phân biệt danh mục chuẩn dùng chung và nội bộ Tenant [Cross-Service Logical Ref -> SVC-01] |
| ENT-031 (catalog_categories \| SVC-03) | parent_category_id | UUID(36) | FK->catalog_categories.id (RESTRICT), IDX | NULL \| Def: - | FK tự tham chiếu — Danh mục cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-031 (catalog_categories \| SVC-03) | category_type | VARCHAR(20) | IDX | NOT NULL \| Def: 'GOODS' | GOODS\|SERVICE — Phân loại hàng hóa hoặc dịch vụ |
| ENT-031 (catalog_categories \| SVC-03) | code | VARCHAR(50) | IDX | NOT NULL \| Def: - | Unique per scope — Mã danh mục |
| ENT-031 (catalog_categories \| SVC-03) | name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên danh mục |
| ENT-031 (catalog_categories \| SVC-03) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Trạng thái sử dụng |

---

<!-- pdf-page: 613 -->
#### [Trang 613 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-031 (catalog_categories \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-031 (catalog_categories \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-031 (catalog_categories \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-031 (catalog_categories \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-031 (catalog_categories \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-031 (catalog_categories \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-032 (product_units \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-032 (product_units \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Phạm vi đơn vị tính [Cross-Service Logical Ref -> SVC-01] |
| ENT-032 (product_units \| SVC-03) | code | VARCHAR(20) | IDX | NOT NULL \| Def: - | e.g., PCS, KG, BOX — Mã đơn vị tính |
| ENT-032 (product_units \| SVC-03) | name | VARCHAR(80) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên đơn vị tính |
| ENT-032 (product_units \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-032 (product_units \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-032 (product_units \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-032 (product_units \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-032 (product_units \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-033 (catalog_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-033 (catalog_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Ranh giới sở hữu danh mục [Cross-Service Logical Ref -> SVC-01] |
| ENT-033 (catalog_items \| SVC-03) | category_id | UUID(36) | FK->catalog_categories.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Danh mục phân loại [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-033 (catalog_items \| SVC-03) | unit_id | UUID(36) | FK->product_units.id (RESTRICT) | NOT NULL \| Def: - | FK hợp lệ — Đơn vị tính mặc định [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-033 (catalog_items \| SVC-03) | item_type | VARCHAR(20) | IDX | NOT NULL \| Def: 'PRODUCT' | PRODUCT\|SERVICE — Phân biệt hàng hóa hữu hình và dịch vụ |

---

<!-- pdf-page: 614 -->
#### [Trang 614 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-033 (catalog_items \| SVC-03) | sku_code | VARCHAR(80) | IDX | NOT NULL \| Def: - | Unique per scope — Mã sản phẩm/dịch vụ chuẩn |
| ENT-033 (catalog_items \| SVC-03) | name | VARCHAR(255) | IDX | NOT NULL \| Def: - | Not blank — Tên sản phẩm/dịch vụ |
| ENT-033 (catalog_items \| SVC-03) | specification | TEXT | NULL | NULL \| Def: - | Text — Mô tả quy cách kỹ thuật |
| ENT-033 (catalog_items \| SVC-03) | reference_price | NUMERIC(19,4) | NULL | NULL \| Def: - | >= 0 — Đơn giá tham khảo phục vụ dự toán PR |
| ENT-033 (catalog_items \| SVC-03) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Trạng thái kích hoạt |
| ENT-033 (catalog_items \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-033 (catalog_items \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-033 (catalog_items \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-033 (catalog_items \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-033 (catalog_items \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-033 (catalog_items \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-034 (item_attribute_values \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-034 (item_attribute_values \| SVC-03) | catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT), UQ(UQ_ITEM_ATTR), IDX | NOT NULL \| Def: - | FK hợp lệ — Mặt hàng trong danh mục [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-034 (item_attribute_values \| SVC-03) | attribute_code | VARCHAR(60) | UQ(UQ_ITEM_ATTR), IDX | NOT NULL \| Def: - | Uppercase code (e.g., POWER_KW, SLA_HOURS) — Mã thuộc tính chuẩn hóa thay cho gõ chữ tự do |
| ENT-034 (item_attribute_values \| SVC-03) | attribute_value | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Giá trị thuộc tính |
| ENT-034 (item_attribute_values \| SVC-03) | unit_id | UUID(36) | FK->product_units.id (RESTRICT), IDX | NULL \| Def: - | FK tới product_units.id (chuẩn hóa ID thay chữ) — Đơn vị đo thuộc tính tham chiếu theo ID [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-035 (supplier_catalog_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-035 (supplier_catalog_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Phạm vi giá riêng cho Buyer nếu có [Cross-Service Logical Ref -> SVC-01] |
| ENT-035 (supplier_catalog_items \| SVC-03) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp [Cross-Service Logical Ref -> SVC-02] |

---

<!-- pdf-page: 615 -->
#### [Trang 615 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-035 (supplier_catalog_items \| SVC-03) | catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Sản phẩm/dịch vụ [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-035 (supplier_catalog_items \| SVC-03) | supplier_sku | VARCHAR(80) | NULL | NULL \| Def: - | Text — Mã hàng của nhà cung cấp |
| ENT-035 (supplier_catalog_items \| SVC-03) | unit_price | NUMERIC(19,4) | NULL | NULL \| Def: - | >= 0 — Đơn giá chào tham khảo |
| ENT-035 (supplier_catalog_items \| SVC-03) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ |
| ENT-035 (supplier_catalog_items \| SVC-03) | lead_time_days | INTEGER | NULL | NULL \| Def: - | >= 0 — Thời gian giao hàng dự kiến (ngày) |
| ENT-035 (supplier_catalog_items \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-035 (supplier_catalog_items \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-035 (supplier_catalog_items \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-035 (supplier_catalog_items \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-035 (supplier_catalog_items \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-035 (supplier_catalog_items \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-036 (purchase_plans \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-036 (purchase_plans \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PLAN_NUM), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-036 (purchase_plans \| SVC-03) | plan_number | VARCHAR(50) | UQ(UQ_PLAN_NUM), IDX | NOT NULL \| Def: - | Auto-seq — Mã kế hoạch mua sắm |
| ENT-036 (purchase_plans \| SVC-03) | title | VARCHAR(200) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên kế hoạch |
| ENT-036 (purchase_plans \| SVC-03) | budget_period_id | UUID(36) | REF->SVC-07:budget_periods.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-07:budget_periods.id (Không FK SQL xuyên DB) — Kỳ ngân sách dự kiến [Cross-Service Logical Ref -> SVC-07] |
| ENT-036 (purchase_plans \| SVC-03) | planned_start_date | DATE | NOT NULL | NOT NULL \| Def: - | Date — Ngày bắt đầu dự kiến |
| ENT-036 (purchase_plans \| SVC-03) | planned_end_date | DATE | NOT NULL | NOT NULL \| Def: - | >= start_date — Ngày kết thúc dự kiến |

---

<!-- pdf-page: 616 -->
#### [Trang 616 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-036 (purchase_plans \| SVC-03) | total_estimated_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng ngân sách dự kiến |
| ENT-036 (purchase_plans \| SVC-03) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | DRAFT\|PENDING_APPR OVAL\|APPROVED\|IN_PR OGRESS\|COMPLETED\|C ANCELLED — Trạng thái kế hoạch |
| ENT-036 (purchase_plans \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-036 (purchase_plans \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-036 (purchase_plans \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-036 (purchase_plans \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-036 (purchase_plans \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-036 (purchase_plans \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-037 (purchase_plan_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-037 (purchase_plan_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-037 (purchase_plan_items \| SVC-03) | purchase_plan_id | UUID(36) | FK->purchase_plans.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Kế hoạch mua sắm [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-037 (purchase_plan_items \| SVC-03) | pr_item_id | UUID(36) | FK->purchase_requisition_items.id (RESTRICT), IDX | NULL \| Def: - | FK PR đã duyệt — Dòng PR nguồn được gom [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-037 (purchase_plan_items \| SVC-03) | catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT) | NULL \| Def: - | FK danh mục — Mặt hàng tổng hợp [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-037 (purchase_plan_items \| SVC-03) | planned_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng dự kiến mua |
| ENT-037 (purchase_plan_items \| SVC-03) | estimated_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Dự toán chi phí |
| ENT-037 (purchase_plan_items \| SVC-03) | target_sourcing_date | DATE | NULL | NULL \| Def: - | Date — Mốc lịch tìm nguồn cung |
| ENT-038 (purchase_requisitions \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 617 -->
#### [Trang 617 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-038 (purchase_requisitions \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PR_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-038 (purchase_requisitions \| SVC-03) | pr_number | VARCHAR(50) | UQ(UQ_PR_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq PR-YYYY-NNNN — Số chứng từ PR duy nhất trong Tenant |
| ENT-038 (purchase_requisitions \| SVC-03) | title | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tiêu đề nhu cầu mua sắm |
| ENT-038 (purchase_requisitions \| SVC-03) | department_id | UUID(36) | REF->SVC-01:departments.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:departments.id (Không FK SQL xuyên DB) — Phòng ban phát sinh nhu cầu [Cross-Service Logical Ref -> SVC-01] |
| ENT-038 (purchase_requisitions \| SVC-03) | requester_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người yêu cầu tạo PR [Cross-Service Logical Ref -> SVC-01] |
| ENT-038 (purchase_requisitions \| SVC-03) | budget_id | UUID(36) | REF->SVC-07:budgets.id, IDX | NULL \| Def: - | Logical UUID -> SVC-07:budgets.id (Không FK SQL xuyên DB) — Hạng mục ngân sách kiểm tra [Cross-Service Logical Ref -> SVC-07] |
| ENT-038 (purchase_requisitions \| SVC-03) | delivery_branch_id | UUID(36) | REF->SVC-01:company_branches.i d | NULL \| Def: - | Logical UUID -> SVC-01:company_branches.i d (Không FK SQL xuyên DB) — Địa điểm nhận hàng dự kiến [Cross-Service Logical Ref -> SVC-01] |
| ENT-038 (purchase_requisitions \| SVC-03) | procurement_type | VARCHAR(30) | IDX | NOT NULL \| Def: 'STANDARD_RFQ' | STANDARD_RFQ\|DIRECT _PURCHASE\|EMERGENCY — Hình thức mua sắm (theo quy tắc vòng đời linh hoạt) |
| ENT-038 (purchase_requisitions \| SVC-03) | urgency_level | VARCHAR(20) | IDX | NOT NULL \| Def: 'NORMAL' | LOW\|NORMAL\|HIGH\|C RITICAL — Mức độ khẩn cấp |
| ENT-038 (purchase_requisitions \| SVC-03) | required_by_date | DATE | NOT NULL | NOT NULL \| Def: - | >= today when submitted — Ngày cần hàng |
| ENT-038 (purchase_requisitions \| SVC-03) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Đơn vị tiền tệ |
| ENT-038 (purchase_requisitions \| SVC-03) | total_estimated_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng giá trị dự toán |
| ENT-038 (purchase_requisitions \| SVC-03) | justification | TEXT | NULL | NULL \| Def: - | Bắt buộc nếu EMERGENCY/DIRECT — Lý do đề xuất mua sắm |
| ENT-038 (purchase_requisitions \| SVC-03) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-01 — Trạng thái PR |
| ENT-038 (purchase_requisitions \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |

---

<!-- pdf-page: 618 -->
#### [Trang 618 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-038 (purchase_requisitions \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-038 (purchase_requisitions \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-038 (purchase_requisitions \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-038 (purchase_requisitions \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-038 (purchase_requisitions \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-039 (purchase_requisition_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-039 (purchase_requisition_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-039 (purchase_requisition_items \| SVC-03) | pr_id | UUID(36) | FK->purchase_requisitions.i d (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Thuộc PR [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-039 (purchase_requisition_items \| SVC-03) | line_number | INTEGER | UQ(UQ_PR_LINE) | NOT NULL \| Def: - | > 0 — Số thứ tự dòng |
| ENT-039 (purchase_requisition_items \| SVC-03) | catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT), IDX | NULL \| Def: - | FK tùy chọn — Mặt hàng chuẩn nếu chọn từ Catalog [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-039 (purchase_requisition_items \| SVC-03) | item_description | VARCHAR(500) | NOT NULL | NOT NULL \| Def: - | Not blank — Mô tả mặt hàng/dịch vụ cần mua |
| ENT-039 (purchase_requisition_items \| SVC-03) | unit_id | UUID(36) | FK->product_units.id (RESTRICT) | NOT NULL \| Def: - | FK hợp lệ — Đơn vị tính [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-039 (purchase_requisition_items \| SVC-03) | requested_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng đề xuất |
| ENT-039 (purchase_requisition_items \| SVC-03) | sourced_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | 0 <= sourced_qty <= requested_qty; CHECK (sourced_qty >= 0 AND sourced_qty <= requested_qty) [CHK_PR_SOURCED_QTY ] — Tổng số lượng đã chia vào RFQ hoặc PO trực tiếp |
| ENT-039 (purchase_requisition_items \| SVC-03) | estimated_unit_price | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Đơn giá dự toán |
| ENT-039 (purchase_requisition_items \| SVC-03) | estimated_line_total | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Thành tiền dự toán |

---

<!-- pdf-page: 619 -->
#### [Trang 619 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-039 (purchase_requisition_items \| SVC-03) | preferred_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id | NULL \| Def: - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) — Gợi ý nhà cung cấp nếu mua trực tiếp [Cross-Service Logical Ref -> SVC-02] |
| ENT-040 (approval_workflows \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-040 (approval_workflows \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_WF_CODE), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-040 (approval_workflows \| SVC-04) | workflow_code | VARCHAR(60) | UQ(UQ_WF_CODE), IDX | NOT NULL \| Def: - | Not blank — Mã workflow |
| ENT-040 (approval_workflows \| SVC-04) | name | VARCHAR(150) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên quy trình phê duyệt |
| ENT-040 (approval_workflows \| SVC-04) | target_entity_type | VARCHAR(40) | IDX | NOT NULL \| Def: - | PR\|PURCHASE_PLAN\|A WARD\|PO\|CONTRACT\|I NVOICE\|PAYMENT — Đối tượng áp dụng |
| ENT-040 (approval_workflows \| SVC-04) | active_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT) | NULL \| Def: - | FK version phát hành — Phiên bản đang hiệu lực [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-040 (approval_workflows \| SVC-04) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Đang kích hoạt |
| ENT-040 (approval_workflows \| SVC-04) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-040 (approval_workflows \| SVC-04) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-040 (approval_workflows \| SVC-04) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-040 (approval_workflows \| SVC-04) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-040 (approval_workflows \| SVC-04) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-040 (approval_workflows \| SVC-04) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-041 (approval_workflow_versions \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-041 (approval_workflow_versions \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-041 (approval_workflow_versions \| SVC-04) | workflow_id | UUID(36) | FK->approval_workflows.id (RESTRICT), UQ(UQ_WF_VER), IDX | NOT NULL \| Def: - | FK hợp lệ — Workflow cha [Intra-DB SQL FK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 620 -->
#### [Trang 620 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-041 (approval_workflow_versions \| SVC-04) | version_number | INTEGER | UQ(UQ_WF_VER) | NOT NULL \| Def: - | >= 1 — Số phiên bản tăng dần |
| ENT-041 (approval_workflow_versions \| SVC-04) | status | VARCHAR(20) | IDX | NOT NULL \| Def: 'DRAFT' | DRAFT\|PUBLISHED\|ARCHIVED — Trạng thái phiên bản |
| ENT-041 (approval_workflow_versions \| SVC-04) | published_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm phát hành |
| ENT-041 (approval_workflow_versions \| SVC-04) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-041 (approval_workflow_versions \| SVC-04) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-041 (approval_workflow_versions \| SVC-04) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-041 (approval_workflow_versions \| SVC-04) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-041 (approval_workflow_versions \| SVC-04) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-042 (approval_steps \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-042 (approval_steps \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-042 (approval_steps \| SVC-04) | workflow_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên bản workflow [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-042 (approval_steps \| SVC-04) | step_order | INTEGER | IDX | NOT NULL \| Def: - | >= 1 — Thứ tự bước tuần tự |
| ENT-042 (approval_steps \| SVC-04) | step_name | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên bước duyệt |
| ENT-042 (approval_steps \| SVC-04) | completion_mode | VARCHAR(20) | NOT NULL | NOT NULL \| Def: 'ANY_ONE' | ANY_ONE\|ALL_PARALLEL — Một người hay tất cả cùng duyệt |
| ENT-042 (approval_steps \| SVC-04) | assignee_strategy | VARCHAR(40) | NOT NULL | NOT NULL \| Def: - | DEPT_MANAGER\|ROLE\| SPECIFIC_USER\|BUDGET_OWNER — Cách xác định người duyệt |
| ENT-042 (approval_steps \| SVC-04) | assignee_ref_id | UUID(36) | NULL | NULL \| Def: - | Role ID hoặc User ID — Đối tượng gán tương ứng chiến lược |
| ENT-042 (approval_steps \| SVC-04) | allow_self_approval | BOOLEAN | NOT NULL | NOT NULL \| Def: FALSE | FALSE theo mặc định bắt buộc — Chống tự phê duyệt trái phép |
| ENT-042 (approval_steps \| SVC-04) | sla_hours | INTEGER | NULL | NULL \| Def: 48 | > 0 — Thời hạn nhắc việc/quá hạn |
| ENT-043 (approval_rules \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 621 -->
#### [Trang 621 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-043 (approval_rules \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-043 (approval_rules \| SVC-04) | workflow_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên bản workflow [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-043 (approval_rules \| SVC-04) | step_id | UUID(36) | FK->approval_steps.id (RESTRICT) | NULL \| Def: - | NULL = điều kiện chọn toàn workflow — Bước có điều kiện rẽ nhánh nếu có [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-043 (approval_rules \| SVC-04) | priority | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 — Độ ưu tiên khớp điều kiện |
| ENT-043 (approval_rules \| SVC-04) | condition_expr_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | JSON rule AST — Biểu thức điều kiện (amount_gte, department_id, procurement_type...) |
| ENT-044 (approval_requests \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-044 (approval_requests \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-044 (approval_requests \| SVC-04) | workflow_version_id | UUID(36) | FK->approval_workflow_versions.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên bản quy trình được chốt lúc gửi [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-044 (approval_requests \| SVC-04) | target_entity_type | VARCHAR(40) | IDX | NOT NULL \| Def: - | PR\|PURCHASE_PLAN\|A WARD\|PO\|CONTRACT\|I NVOICE\|PAYMENT — Loại chứng từ |
| ENT-044 (approval_requests \| SVC-04) | target_entity_id | UUID(36) | IDX | NOT NULL \| Def: - | UUID chứng từ — ID chứng từ cần duyệt |
| ENT-044 (approval_requests \| SVC-04) | submitter_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người gửi yêu cầu duyệt (dùng để chặn tự duyệt) [Cross-Service Logical Ref -> SVC-01] |
| ENT-044 (approval_requests \| SVC-04) | current_step_order | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 — Bước hiện đang xử lý |
| ENT-044 (approval_requests \| SVC-04) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'IN_PROGRESS' | Theo SM-02 — Trạng thái phiên phê duyệt |
| ENT-044 (approval_requests \| SVC-04) | completed_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm hoàn tất |
| ENT-044 (approval_requests \| SVC-04) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-044 (approval_requests \| SVC-04) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |

---

<!-- pdf-page: 622 -->
#### [Trang 622 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-044 (approval_requests \| SVC-04) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-044 (approval_requests \| SVC-04) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-044 (approval_requests \| SVC-04) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-045 (approval_assignees \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-045 (approval_assignees \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-045 (approval_assignees \| SVC-04) | approval_request_id | UUID(36) | FK->approval_requests.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên duyệt [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-045 (approval_assignees \| SVC-04) | step_id | UUID(36) | FK->approval_steps.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Bước cấu hình [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-045 (approval_assignees \| SVC-04) | step_order | INTEGER | NOT NULL | NOT NULL \| Def: - | >= 1 — Thứ tự bước |
| ENT-045 (approval_assignees \| SVC-04) | assignee_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người có quyền bấm duyệt [Cross-Service Logical Ref -> SVC-01] |
| ENT-045 (approval_assignees \| SVC-04) | delegated_from_user_id | UUID(36) | REF->SVC-01:users.id | NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người gốc ủy quyền [Cross-Service Logical Ref -> SVC-01] |
| ENT-045 (approval_assignees \| SVC-04) | status | VARCHAR(20) | IDX | NOT NULL \| Def: 'PENDING' | PENDING\|ACTED\|SKIPPE D\|CANCELLED — Trạng thái nhiệm vụ duyệt |
| ENT-045 (approval_assignees \| SVC-04) | due_at | TIMESTAMPTZ | IDX | NULL \| Def: - | UTC — Hạn SLA xử lý bước |
| ENT-045 (approval_assignees \| SVC-04) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-045 (approval_assignees \| SVC-04) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-045 (approval_assignees \| SVC-04) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-046 (approval_actions \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-046 (approval_actions \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 623 -->
#### [Trang 623 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-046 (approval_actions \| SVC-04) | approval_request_id | UUID(36) | FK->approval_requests.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên duyệt [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-046 (approval_actions \| SVC-04) | step_order | INTEGER | NOT NULL | NOT NULL \| Def: - | >= 1 — Bước thực hiện |
| ENT-046 (approval_actions \| SVC-04) | actor_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người thực hiện quyết định [Cross-Service Logical Ref -> SVC-01] |
| ENT-046 (approval_actions \| SVC-04) | action_type | VARCHAR(30) | IDX | NOT NULL \| Def: - | APPROVE\|REJECT\|REQU EST_REVISION\|WITHDR AW\|REASSIGN — Hành động thực hiện |
| ENT-046 (approval_actions \| SVC-04) | comment | TEXT | NULL | NULL \| Def: - | Bắt buộc nếu REJECT/REQUEST_REVISION — Ý kiến/lý do |
| ENT-046 (approval_actions \| SVC-04) | acted_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm ra quyết định |
| ENT-047 (approval_delegations \| SVC-04) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-047 (approval_delegations \| SVC-04) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-047 (approval_delegations \| SVC-04) | delegator_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người ủy quyền [Cross-Service Logical Ref -> SVC-01] |
| ENT-047 (approval_delegations \| SVC-04) | delegatee_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người nhận ủy quyền [Cross-Service Logical Ref -> SVC-01] |
| ENT-047 (approval_delegations \| SVC-04) | start_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: - | < end_at — Bắt đầu hiệu lực |
| ENT-047 (approval_delegations \| SVC-04) | end_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: - | > start_at — Hết hiệu lực |
| ENT-047 (approval_delegations \| SVC-04) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Đang kích hoạt (hủy sớm được) |
| ENT-047 (approval_delegations \| SVC-04) | reason | TEXT | NULL | NULL \| Def: - | Text — Lý do ủy quyền |
| ENT-047 (approval_delegations \| SVC-04) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-047 (approval_delegations \| SVC-04) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-047 (approval_delegations \| SVC-04) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |

---

<!-- pdf-page: 624 -->
#### [Trang 624 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-047 (approval_delegations \| SVC-04) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-047 (approval_delegations \| SVC-04) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-048 (rfqs \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-048 (rfqs \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_RFQ_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-048 (rfqs \| SVC-03) | rfq_number | VARCHAR(50) | UQ(UQ_RFQ_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq RFQ-YYYY-NNNN — Mã RFQ duy nhất trong Tenant |
| ENT-048 (rfqs \| SVC-03) | title | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tiêu đề gói mời báo giá |
| ENT-048 (rfqs \| SVC-03) | purchase_plan_id | UUID(36) | FK->purchase_plans.id (RESTRICT), IDX | NULL \| Def: - | FK tùy chọn — Kế hoạch mua sắm nguồn [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-048 (rfqs \| SVC-03) | owner_officer_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Nhân viên mua sắm phụ trách [Cross-Service Logical Ref -> SVC-01] |
| ENT-048 (rfqs \| SVC-03) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ mời báo giá |
| ENT-048 (rfqs \| SVC-03) | allow_partial_quotation | BOOLEAN | NOT NULL | NOT NULL \| Def: TRUE | Boolean — Cho phép NCC báo giá một phần hạng mục |
| ENT-048 (rfqs \| SVC-03) | submission_deadline | TIMESTAMPTZ | IDX | NOT NULL \| Def: - | > NOW() khi phát hành — Hạn chót nộp báo giá (UTC) |
| ENT-048 (rfqs \| SVC-03) | current_version_number | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 — Phiên bản phát hành hiện tại |
| ENT-048 (rfqs \| SVC-03) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-03 — Trạng thái RFQ |
| ENT-048 (rfqs \| SVC-03) | cancel_reason | TEXT | NULL | NULL \| Def: - | Bắt buộc khi CANCELLED — Lý do hủy RFQ |
| ENT-048 (rfqs \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-048 (rfqs \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-048 (rfqs \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-048 (rfqs \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-048 (rfqs \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-048 (rfqs \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-049 (rfq_versions \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 625 -->
#### [Trang 625 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-049 (rfq_versions \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-049 (rfq_versions \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), UQ(UQ_RFQ_VER), IDX | NOT NULL \| Def: - | FK hợp lệ — RFQ cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-049 (rfq_versions \| SVC-03) | version_number | INTEGER | UQ(UQ_RFQ_VER) | NOT NULL \| Def: - | >= 1 — Số phiên bản |
| ENT-049 (rfq_versions \| SVC-03) | submission_deadline | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: - | UTC — Hạn nộp tại phiên bản này |
| ENT-049 (rfq_versions \| SVC-03) | change_summary | TEXT | NULL | NULL \| Def: - | Text — Tóm tắt nội dung thay đổi/gia hạn |
| ENT-049 (rfq_versions \| SVC-03) | snapshot_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | JSON — Bản chụp cấu trúc hạng mục & điều khoản |
| ENT-049 (rfq_versions \| SVC-03) | published_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm phát hành phiên bản |
| ENT-050 (rfq_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-050 (rfq_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-050 (rfq_items \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Thuộc RFQ [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-050 (rfq_items \| SVC-03) | pr_item_id | UUID(36) | FK->purchase_requisition_items.id (RESTRICT), IDX | NULL \| Def: - | FK dòng PR nguồn — Truy vết về nhu cầu PR gốc [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-050 (rfq_items \| SVC-03) | catalog_item_id | UUID(36) | FK->catalog_items.id (RESTRICT) | NULL \| Def: - | FK danh mục — Mặt hàng chuẩn [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-050 (rfq_items \| SVC-03) | line_number | INTEGER | UQ(UQ_RFQ_LINE) | NOT NULL \| Def: - | > 0 — Số thứ tự dòng |
| ENT-050 (rfq_items \| SVC-03) | item_description | VARCHAR(500) | NOT NULL | NOT NULL \| Def: - | Not blank — Mô tả quy cách kỹ thuật |
| ENT-050 (rfq_items \| SVC-03) | unit_id | UUID(36) | FK->product_units.id (RESTRICT) | NOT NULL \| Def: - | FK đơn vị tính — Đơn vị tính [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-050 (rfq_items \| SVC-03) | requested_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng mời chào giá |
| ENT-050 (rfq_items \| SVC-03) | target_delivery_date | DATE | NULL | NULL \| Def: - | Date — Ngày giao hàng mong muốn |
| ENT-051 (rfq_suppliers \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-051 (rfq_suppliers \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-051 (rfq_suppliers \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), UQ(UQ_RFQ_SUP), IDX | NOT NULL \| Def: - | FK hợp lệ — RFQ [Intra-DB SQL FK: ON DELETERESTRICT] |

---

<!-- pdf-page: 626 -->
#### [Trang 626 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-051 (rfq_suppliers \| SVC-03) | buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, UQ(UQ_RFQ_SUP), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) — NCC được mời [Cross-Service Logical Ref -> SVC-02] |
| ENT-051 (rfq_suppliers \| SVC-03) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — ID Supplier tương ứng [Cross-Service Logical Ref -> SVC-02] |
| ENT-051 (rfq_suppliers \| SVC-03) | invited_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm gửi lời mời |
| ENT-051 (rfq_suppliers \| SVC-03) | response_status | VARCHAR(30) | IDX | NOT NULL \| Def: 'INVITED' | INVITED\|VIEWED\|DECLI NED\|QUOTED — Trạng thái phản hồi mời |
| ENT-051 (rfq_suppliers \| SVC-03) | decline_reason | TEXT | NULL | NULL \| Def: - | Text — Lý do từ chối chào giá nếu có |
| ENT-052 (rfq_clarifications \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-052 (rfq_clarifications \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-052 (rfq_clarifications \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — RFQ liên quan [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-052 (rfq_clarifications \| SVC-03) | asked_by_supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — NCC đặt câu hỏi [Cross-Service Logical Ref -> SVC-02] |
| ENT-052 (rfq_clarifications \| SVC-03) | question_text | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Nội dung câu hỏi/thông báo |
| ENT-052 (rfq_clarifications \| SVC-03) | answer_text | TEXT | NULL | NULL \| Def: - | Text — Nội dung trả lời của Buyer |
| ENT-052 (rfq_clarifications \| SVC-03) | visibility | VARCHAR(20) | IDX | NOT NULL \| Def: 'PRIVATE' | PRIVATE\|ALL_INVITED — Hiển thị riêng hay phát tới tất cả NCC được mời |
| ENT-052 (rfq_clarifications \| SVC-03) | answered_by | UUID(36) | REF->SVC-01:users.id | NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Nhân viên mua sắm trả lời [Cross-Service Logical Ref -> SVC-01] |
| ENT-052 (rfq_clarifications \| SVC-03) | created_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm hỏi |
| ENT-052 (rfq_clarifications \| SVC-03) | answered_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm trả lời |
| ENT-053 (quotations \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 627 -->
#### [Trang 627 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-053 (quotations \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Buyer Tenant sở hữu RFQ [Cross-Service Logical Ref -> SVC-01] |
| ENT-053 (quotations \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), UQ(UQ_QUO_RFQ_SUP) , IDX | NOT NULL \| Def: - | FK hợp lệ — RFQ được báo giá [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-053 (quotations \| SVC-03) | buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) — Quan hệ NCC của Buyer [Cross-Service Logical Ref -> SVC-02] |
| ENT-053 (quotations \| SVC-03) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, UQ(UQ_QUO_RFQ_SUP) , IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — NCC nộp báo giá [Cross-Service Logical Ref -> SVC-02] |
| ENT-053 (quotations \| SVC-03) | quotation_number | VARCHAR(50) | IDX | NOT NULL \| Def: - | Auto-seq — Mã tham chiếu báo giá |
| ENT-053 (quotations \| SVC-03) | current_version_id | UUID(36) | FK->quotation_versions.id (RESTRICT) | NULL \| Def: - | FK phiên bản mới nhất — Phiên bản hiện hành [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-053 (quotations \| SVC-03) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-04 — Trạng thái báo giá |
| ENT-053 (quotations \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-053 (quotations \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-053 (quotations \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-053 (quotations \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-053 (quotations \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-053 (quotations \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-054 (quotation_versions \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-054 (quotation_versions \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-054 (quotation_versions \| SVC-03) | quotation_id | UUID(36) | FK->quotations.id (RESTRICT), UQ(UQ_QUO_VER), IDX | NOT NULL \| Def: - | FK hợp lệ — Báo giá cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-054 (quotation_versions \| SVC-03) | version_number | INTEGER | UQ(UQ_QUO_VER) | NOT NULL \| Def: - | >= 1 — Số phiên bản (1, 2...) |
| ENT-054 (quotation_versions \| SVC-03) | rfq_version_number | INTEGER | NOT NULL | NOT NULL \| Def: - | >= 1 — Phiên bản RFQ mà báo giá này trả lời |

---

<!-- pdf-page: 628 -->
#### [Trang 628 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-054 (quotation_versions \| SVC-03) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ báo giá |
| ENT-054 (quotation_versions \| SVC-03) | subtotal_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng trước thuế/chiết khấu |
| ENT-054 (quotation_versions \| SVC-03) | discount_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Chiết khấu tổng |
| ENT-054 (quotation_versions \| SVC-03) | tax_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng thuế |
| ENT-054 (quotation_versions \| SVC-03) | total_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng giá trị chào thầu |
| ENT-054 (quotation_versions \| SVC-03) | payment_terms | VARCHAR(120) | NULL | NULL \| Def: - | Text — Điều kiện thanh toán đề xuất |
| ENT-054 (quotation_versions \| SVC-03) | validity_until | DATE | NULL | NULL \| Def: - | Date — Hiệu lực báo giá |
| ENT-054 (quotation_versions \| SVC-03) | submitted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | <= rfq.submission_deadline — Thời điểm nộp chính thức |
| ENT-054 (quotation_versions \| SVC-03) | submitted_by_account_id | UUID(36) | REF->SVC-01:users.id | NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người nộp phía NCC [Cross-Service Logical Ref -> SVC-01] |
| ENT-055 (quotation_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-055 (quotation_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-055 (quotation_items \| SVC-03) | quotation_version_id | UUID(36) | FK->quotation_versions.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên bản báo giá [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-055 (quotation_items \| SVC-03) | rfq_item_id | UUID(36) | FK->rfq_items.id (RESTRICT), UQ(UQ_QITEM_VER_RFQITEM), IDX | NOT NULL \| Def: - | FK hợp lệ — Dòng RFQ được báo giá [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-055 (quotation_items \| SVC-03) | quoted_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng chào giá (hỗ trợ chào một phần nếu RFQ cho phép) |
| ENT-055 (quotation_items \| SVC-03) | unit_price | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Đơn giá chào |
| ENT-055 (quotation_items \| SVC-03) | discount_pct | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: 0.00 | 0..100; CHECK (discount_pct BETWEEN0 AND 100) [CHK_QUO_DISC_PCT] — Tỷ lệ chiết khấu dòng (%) |
| ENT-055 (quotation_items \| SVC-03) | tax_rate_pct | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: 0.00 | 0..100; CHECK (tax_rate_pct BETWEEN0 AND 100) [CHK_QUO_TAX_PCT] — Thuế suất VAT (%) |

---

<!-- pdf-page: 629 -->
#### [Trang 629 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-055 (quotation_items \| SVC-03) | line_total | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Thành tiền sau chiết khấu & thuế |
| ENT-055 (quotation_items \| SVC-03) | lead_time_days | INTEGER | NOT NULL | NOT NULL \| Def: - | >= 0 — Thời gian giao hàng cam kết (ngày) |
| ENT-055 (quotation_items \| SVC-03) | notes | TEXT | NULL | NULL \| Def: - | Text — Ghi chú kỹ thuật/bảo hành |
| ENT-056 (evaluation_criteria \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-056 (evaluation_criteria \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-056 (evaluation_criteria \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NULL \| Def: - | NULL = mẫu chuẩn Tenant — Gắn riêng cho RFQ hoặc mẫu chung [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-056 (evaluation_criteria \| SVC-03) | criteria_type | VARCHAR(30) | NOT NULL | NOT NULL \| Def: - | PRICE\|QUALITY\|DELIVER Y_TIME\|PAYMENT_TER MS\|SUPPLIER_HISTORY\| CUSTOM — Nhóm tiêu chí |
| ENT-056 (evaluation_criteria \| SVC-03) | name | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên tiêu chí |
| ENT-056 (evaluation_criteria \| SVC-03) | weight_pct | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: - | 0 < weight_pct <= 100 (CHECK CHK_CRIT_WEIGHT); tổng RFQ=100 — Trọng số (%) |
| ENT-056 (evaluation_criteria \| SVC-03) | max_score | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: 100.00 | > 0 (CHECK CHK_CRIT_MAX_SCORE) — Thang điểm tối đa |
| ENT-056 (evaluation_criteria \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-056 (evaluation_criteria \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-056 (evaluation_criteria \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-056 (evaluation_criteria \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-056 (evaluation_criteria \| SVC-03) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-057 (quotation_evaluations \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-057 (quotation_evaluations \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 630 -->
#### [Trang 630 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-057 (quotation_evaluations \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — RFQ [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-057 (quotation_evaluations \| SVC-03) | quotation_version_id | UUID(36) | FK->quotation_versions.id (RESTRICT), UQ(UQ_EVAL_VER_CRIT_USER), IDX | NOT NULL \| Def: - | FK hợp lệ — Đúng phiên bản báo giá được chấm [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-057 (quotation_evaluations \| SVC-03) | criteria_id | UUID(36) | FK->evaluation_criteria.id (RESTRICT), UQ(UQ_EVAL_VER_CRIT_USER), IDX | NOT NULL \| Def: - | FK hợp lệ — Tiêu chí đánh giá [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-057 (quotation_evaluations \| SVC-03) | evaluator_user_id | UUID(36) | REF->SVC-01:users.id, UQ(UQ_EVAL_VER_CRIT_USER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người chấm điểm [Cross-Service Logical Ref -> SVC-01] |
| ENT-057 (quotation_evaluations \| SVC-03) | raw_score | NUMERIC(6,2) | NOT NULL | NOT NULL \| Def: - | 0 <= raw_score <= max_score; CHECK (raw_score >= 0) [CHK_EVAL_RAW_SCORE] — Điểm thành phần |
| ENT-057 (quotation_evaluations \| SVC-03) | weighted_score | NUMERIC(6,2) | NOT NULL | NOT NULL \| Def: - | >= 0 — Điểm quy đổi trọng số |
| ENT-057 (quotation_evaluations \| SVC-03) | rationale | TEXT | NULL | NULL \| Def: - | Text — Nhận xét đánh giá |
| ENT-057 (quotation_evaluations \| SVC-03) | is_stale | BOOLEAN | NOT NULL | NOT NULL \| Def: FALSE | Boolean — Đánh dấu cũ nếu RFQ mở gia hạn lại |
| ENT-057 (quotation_evaluations \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-057 (quotation_evaluations \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-057 (quotation_evaluations \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-057 (quotation_evaluations \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-057 (quotation_evaluations \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-058 (supplier_awards \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-058 (supplier_awards \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_AWARD_NUM), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-058 (supplier_awards \| SVC-03) | award_number | VARCHAR(50) | UQ(UQ_AWARD_NUM), IDX | NOT NULL \| Def: - | Auto-seq — Mã quyết định trao thầu |
| ENT-058 (supplier_awards \| SVC-03) | rfq_id | UUID(36) | FK->rfqs.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — RFQ nguồn [Intra-DB SQL FK: ON DELETE RESTRICT] |

---

<!-- pdf-page: 631 -->
#### [Trang 631 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-058 (supplier_awards \| SVC-03) | selection_rationale | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Lý do lựa chọn nhà cung cấp (bắt buộc để kiểm toán) |
| ENT-058 (supplier_awards \| SVC-03) | total_awarded_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng giá trị trao thầu |
| ENT-058 (supplier_awards \| SVC-03) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | DRAFT\|PENDING_APPR OVAL\|APPROVED\|REJEC TED\|CANCELLED — Trạng thái phê duyệt trao thầu |
| ENT-058 (supplier_awards \| SVC-03) | approved_by | UUID(36) | REF->SVC-01:users.id | NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người phê duyệt cuối [Cross-Service Logical Ref -> SVC-01] |
| ENT-058 (supplier_awards \| SVC-03) | approved_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm duyệt trao thầu |
| ENT-058 (supplier_awards \| SVC-03) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-058 (supplier_awards \| SVC-03) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-058 (supplier_awards \| SVC-03) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-058 (supplier_awards \| SVC-03) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-058 (supplier_awards \| SVC-03) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-059 (supplier_award_items \| SVC-03) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-059 (supplier_award_items \| SVC-03) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-059 (supplier_award_items \| SVC-03) | supplier_award_id | UUID(36) | FK->supplier_awards.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Quyết định Award [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-059 (supplier_award_items \| SVC-03) | rfq_item_id | UUID(36) | FK->rfq_items.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Hạng mục RFQ [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-059 (supplier_award_items \| SVC-03) | quotation_item_id | UUID(36) | FK->quotation_items.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Dòng báo giá trúng thầu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-059 (supplier_award_items \| SVC-03) | buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp được chọn [Cross-Service Logical Ref -> SVC-02] |
| ENT-059 (supplier_award_items \| SVC-03) | awarded_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng trao cho NCC này |

---

<!-- pdf-page: 632 -->
#### [Trang 632 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-059 (supplier_award_items \| SVC-03) | po_created_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | <= awarded_qty; CHECK (po_created_qty >= 0 AND po_created_qty <= awarded_qty) [CHK_AWD_PO_QTY] — Số lượng đã chuyển thành PO (chống tạo PO trùng) |
| ENT-059 (supplier_award_items \| SVC-03) | awarded_unit_price | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Đơn giá chốt theo báo giá |
| ENT-059 (supplier_award_items \| SVC-03) | awarded_line_total | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Giá trị trao thầu dòng |
| ENT-060 (contracts \| SVC-05) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-060 (contracts \| SVC-05) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_CON_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-060 (contracts \| SVC-05) | contract_number | VARCHAR(50) | UQ(UQ_CON_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq CON-YYYY-NNNN — Số hợp đồng |
| ENT-060 (contracts \| SVC-05) | title | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên/trích yếu hợp đồng |
| ENT-060 (contracts \| SVC-05) | buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) — Quan hệ NCC của Buyer [Cross-Service Logical Ref -> SVC-02] |
| ENT-060 (contracts \| SVC-05) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — ID Supplier [Cross-Service Logical Ref -> SVC-02] |
| ENT-060 (contracts \| SVC-05) | contract_type | VARCHAR(30) | IDX | NOT NULL \| Def: 'STANDARD' | MASTER_FRAMEWORK\| STANDARD\|SERVICE_SLA — Hợp đồng khung (trước PO) hay hợp đồng đơn hàng |
| ENT-060 (contracts \| SVC-05) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ hợp đồng |
| ENT-060 (contracts \| SVC-05) | max_value_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Giá trị trần hợp đồng |
| ENT-060 (contracts \| SVC-05) | consumed_value_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | <= max_value_amount; CHECK (consumed_value_amount >= 0 AND consumed_value_amount <= max_value_amount) [CHK_CON_CAP] — Tổng giá trị PO đã giải tỏa theo hợp đồng |
| ENT-060 (contracts \| SVC-05) | start_date | DATE | IDX | NOT NULL \| Def: - | <= end_date — Ngày bắt đầu hiệu lực |
| ENT-060 (contracts \| SVC-05) | end_date | DATE | IDX | NOT NULL \| Def: - | >= start_date — Ngày hết hạn |
| ENT-060 (contracts \| SVC-05) | current_version_number | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 — Phiên bản điều khoản hiện tại |
| ENT-060 (contracts \| SVC-05) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-06 — Trạng thái hợp đồng |

---

<!-- pdf-page: 633 -->
#### [Trang 633 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-060 (contracts \| SVC-05) | termination_reason | TEXT | NULL | NULL \| Def: - | Bắt buộc khi TERMINATED — Lý do chấm dứt sớm |
| ENT-060 (contracts \| SVC-05) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-060 (contracts \| SVC-05) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-060 (contracts \| SVC-05) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-060 (contracts \| SVC-05) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-060 (contracts \| SVC-05) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-060 (contracts \| SVC-05) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-061 (contract_versions \| SVC-05) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-061 (contract_versions \| SVC-05) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-061 (contract_versions \| SVC-05) | contract_id | UUID(36) | FK->contracts.id (RESTRICT), UQ(UQ_CON_VER), IDX | NOT NULL \| Def: - | FK hợp lệ — Hợp đồng cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-061 (contract_versions \| SVC-05) | version_number | INTEGER | UQ(UQ_CON_VER) | NOT NULL \| Def: - | >= 1 — Số phiên bản |
| ENT-061 (contract_versions \| SVC-05) | terms_summary | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Tóm tắt điều khoản / phụ lục |
| ENT-061 (contract_versions \| SVC-05) | effective_from | DATE | NOT NULL | NOT NULL \| Def: - | Date — Ngày hiệu lực bản sửa đổi |
| ENT-061 (contract_versions \| SVC-05) | effective_to | DATE | NOT NULL | NOT NULL \| Def: - | >= effective_from — Ngày kết thúc hiệu lực |
| ENT-061 (contract_versions \| SVC-05) | max_value_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Giá trị trần tại phiên bản |
| ENT-061 (contract_versions \| SVC-05) | created_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Ngày tạo phiên bản |
| ENT-061 (contract_versions \| SVC-05) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID — Người tạo |
| ENT-062 (purchase_orders \| SVC-05) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-062 (purchase_orders \| SVC-05) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PO_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-062 (purchase_orders \| SVC-05) | po_number | VARCHAR(50) | UQ(UQ_PO_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq PO-YYYY-NNNN — Số đơn đặt hàng duy nhất |

---

<!-- pdf-page: 634 -->
#### [Trang 634 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-062 (purchase_orders \| SVC-05) | buyer_supplier_id | UUID(36) | REF->SVC-02:buyer_suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:buyer_suppliers.id (Không FK SQL xuyên DB) — Quan hệ NCC của Buyer [Cross-Service Logical Ref -> SVC-02] |
| ENT-062 (purchase_orders \| SVC-05) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp nhận PO [Cross-Service Logical Ref -> SVC-02] |
| ENT-062 (purchase_orders \| SVC-05) | award_id | UUID(36) | REF->SVC-03:supplier_awards.id, IDX | NULL \| Def: - | Logical UUID -> SVC-03:supplier_awards.id (Không FK SQL xuyên DB) — Kết quả trao thầu nguồn [Cross-Service Logical Ref -> SVC-03] |
| ENT-062 (purchase_orders \| SVC-05) | contract_id | UUID(36) | FK->contracts.id (RESTRICT), IDX | NULL \| Def: - | FK tùy chọn — Hợp đồng liên kết (nếu có) [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-062 (purchase_orders \| SVC-05) | budget_id | UUID(36) | REF->SVC-07:budgets.id, IDX | NULL \| Def: - | Logical UUID -> SVC-07:budgets.id (Không FK SQL xuyên DB) — Ngân sách cam kết [Cross-Service Logical Ref -> SVC-07] |
| ENT-062 (purchase_orders \| SVC-05) | delivery_branch_id | UUID(36) | REF->SVC-01:company_branches.i d | NOT NULL \| Def: - | Logical UUID -> SVC-01:company_branches.i d (Không FK SQL xuyên DB) — Kho/Chi nhánh nhận hàng [Cross-Service Logical Ref -> SVC-01] |
| ENT-062 (purchase_orders \| SVC-05) | po_source_type | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'FROM_AWARD' | FROM_AWARD\|DIRECT_PURCHASE\|EMERGENCY \|CALL_OFF_CONTRACT — Nguồn gốc lập PO |
| ENT-062 (purchase_orders \| SVC-05) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Đơn vị tiền tệ |
| ENT-062 (purchase_orders \| SVC-05) | total_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng giá trị đơn hàng |
| ENT-062 (purchase_orders \| SVC-05) | payment_terms | VARCHAR(120) | NOT NULL | NOT NULL \| Def: 'NET_30' | Not blank — Điều kiện thanh toán |
| ENT-062 (purchase_orders \| SVC-05) | expected_delivery_date | DATE | IDX | NOT NULL \| Def: - | Date — Ngày giao hàng cam kết |
| ENT-062 (purchase_orders \| SVC-05) | current_revision_number | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 — Số phiên bản sửa đổi PO |
| ENT-062 (purchase_orders \| SVC-05) | acknowledged_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm NCC xác nhận PO |
| ENT-062 (purchase_orders \| SVC-05) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-05 — Trạng thái PO |
| ENT-062 (purchase_orders \| SVC-05) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |

---

<!-- pdf-page: 635 -->
#### [Trang 635 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-062 (purchase_orders \| SVC-05) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-062 (purchase_orders \| SVC-05) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-062 (purchase_orders \| SVC-05) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-062 (purchase_orders \| SVC-05) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-062 (purchase_orders \| SVC-05) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-063 (purchase_order_items \| SVC-05) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-063 (purchase_order_items \| SVC-05) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-063 (purchase_order_items \| SVC-05) | po_id | UUID(36) | FK->purchase_orders.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — PO cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-063 (purchase_order_items \| SVC-05) | award_item_id | UUID(36) | REF->SVC-03:supplier_award_items.id, IDX | NULL \| Def: - | Logical UUID -> SVC-03:supplier_award_items.id (Không FK SQL xuyên DB) — Dòng trao thầu nguồn [Cross-Service Logical Ref -> SVC-03] |
| ENT-063 (purchase_order_items \| SVC-05) | pr_item_id | UUID(36) | REF->SVC-03:purchase_requisition_items.id, IDX | NULL \| Def: - | Logical UUID -> SVC-03:purchase_requisition_items.id (Không FK SQL xuyên DB) — Dòng PR nguồn (khi mua trực tiếp) [Cross-Service Logical Ref -> SVC-03] |
| ENT-063 (purchase_order_items \| SVC-05) | catalog_item_id | UUID(36) | REF->SVC-03:catalog_items.id | NULL \| Def: - | Logical UUID -> SVC-03:catalog_items.id (Không FK SQL xuyên DB) — Mặt hàng [Cross-Service Logical Ref -> SVC-03] |
| ENT-063 (purchase_order_items \| SVC-05) | line_number | INTEGER | UQ(UQ_PO_LINE) | NOT NULL \| Def: - | > 0 — Số thứ tự dòng |
| ENT-063 (purchase_order_items \| SVC-05) | item_description | VARCHAR(500) | NOT NULL | NOT NULL \| Def: - | Not blank — Mô tả mặt hàng |
| ENT-063 (purchase_order_items \| SVC-05) | unit_id | UUID(36) | REF->SVC-03:product_units.id | NOT NULL \| Def: - | Logical UUID -> SVC-03:product_units.id (Không FK SQL xuyên DB) — Đơn vị tính [Cross-Service Logical Ref -> SVC-03] |
| ENT-063 (purchase_order_items \| SVC-05) | ordered_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng đặt hàng |
| ENT-063 (purchase_order_items \| SVC-05) | received_pending_qc_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số lượng đã nhận đang chờ QC |

---

<!-- pdf-page: 636 -->
#### [Trang 636 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-063 (purchase_order_items \| SVC-05) | accepted_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số lượng đạt QC cho phép nhập/đối chiếu hóa đơn |
| ENT-063 (purchase_order_items \| SVC-05) | rejected_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số lượng lỗi bị từ chối |
| ENT-063 (purchase_order_items \| SVC-05) | invoiced_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Số lượng đã lập hóa đơn hợp lệ |
| ENT-063 (purchase_order_items \| SVC-05) | unit_price | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Đơn giá cam kết |
| ENT-063 (purchase_order_items \| SVC-05) | tax_rate_pct | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: 0.00 | 0..100; CHECK (tax_rate_pct BETWEEN0 AND 100) [CHK_PO_TAX_PCT] — Thuế suất (%) |
| ENT-063 (purchase_order_items \| SVC-05) | line_total | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Tổng thành tiền dòng |
| ENT-064 (purchase_order_revisions \| SVC-05) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-064 (purchase_order_revisions \| SVC-05) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-064 (purchase_order_revisions \| SVC-05) | po_id | UUID(36) | FK->purchase_orders.id (RESTRICT), UQ(UQ_PO_REV), IDX | NOT NULL \| Def: - | FK hợp lệ — PO cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-064 (purchase_order_revisions \| SVC-05) | revision_number | INTEGER | UQ(UQ_PO_REV) | NOT NULL \| Def: - | >= 1 — Số phiên bản |
| ENT-064 (purchase_order_revisions \| SVC-05) | change_reason | TEXT | NULL | NULL \| Def: - | Bắt buộc từ revision >= 2 — Lý do chỉnh sửa PO |
| ENT-064 (purchase_order_revisions \| SVC-05) | snapshot_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | JSON — Dữ liệu PO và dòng hàng tại phiên bản |
| ENT-064 (purchase_order_revisions \| SVC-05) | created_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm tạo phiên bản |
| ENT-064 (purchase_order_revisions \| SVC-05) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID — Người tạo |
| ENT-065 (goods_receipts \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-065 (goods_receipts \| SVC-06) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_GR_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-065 (goods_receipts \| SVC-06) | gr_number | VARCHAR(50) | UQ(UQ_GR_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq GR-YYYY-NNNN — Số phiếu nhận hàng |

---

<!-- pdf-page: 637 -->
#### [Trang 637 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-065 (goods_receipts \| SVC-06) | po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) — PO được giao [Cross-Service Logical Ref -> SVC-05] |
| ENT-065 (goods_receipts \| SVC-06) | received_by_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người lập phiếu nhận [Cross-Service Logical Ref -> SVC-01] |
| ENT-065 (goods_receipts \| SVC-06) | received_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm nhận hàng thực tế |
| ENT-065 (goods_receipts \| SVC-06) | delivery_note_number | VARCHAR(80) | NULL | NULL \| Def: - | Text — Số phiếu giao hàng của NCC |
| ENT-065 (goods_receipts \| SVC-06) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-07 — Trạng thái phiếu nhận |
| ENT-065 (goods_receipts \| SVC-06) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-065 (goods_receipts \| SVC-06) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-065 (goods_receipts \| SVC-06) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-065 (goods_receipts \| SVC-06) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-065 (goods_receipts \| SVC-06) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-066 (goods_receipt_items \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-066 (goods_receipt_items \| SVC-06) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-066 (goods_receipt_items \| SVC-06) | gr_id | UUID(36) | FK->goods_receipts.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiếu nhận hàng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-066 (goods_receipt_items \| SVC-06) | po_item_id | UUID(36) | REF->SVC-05:purchase_order_items.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05:purchase_order_items.id (Không FK SQL xuyên DB) — Dòng PO tương ứng [Cross-Service Logical Ref -> SVC-05] |
| ENT-066 (goods_receipt_items \| SVC-06) | received_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng giao đợt này |
| ENT-066 (goods_receipt_items \| SVC-06) | accepted_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | <= received_qty; CHECK (accepted_qty >= 0 AND accepted_qty <= received_qty) [CHK_GR_ACC_QTY] — Số lượng đạt sau QC |

---

<!-- pdf-page: 638 -->
#### [Trang 638 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-066 (goods_receipt_items \| SVC-06) | rejected_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | accepted + rejected <= received; CHECK (rejected_qty >= 0 AND accepted_qty + rejected_qty <= received_qty) [CHK_GR_REJ_QTY] — Số lượng lỗi/từ chối |
| ENT-066 (goods_receipt_items \| SVC-06) | notes | TEXT | NULL | NULL \| Def: - | Text — Ghi chú tình trạng bao bì/hàng hóa |
| ENT-067 (quality_inspections \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-067 (quality_inspections \| SVC-06) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_QC_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-067 (quality_inspections \| SVC-06) | qc_number | VARCHAR(50) | UQ(UQ_QC_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq QC-YYYY-NNNN — Mã biên bản QC |
| ENT-067 (quality_inspections \| SVC-06) | gr_id | UUID(36) | FK->goods_receipts.id (RESTRICT), UQ(UQ_QC_GR), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiếu nhận hàng được kiểm [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-067 (quality_inspections \| SVC-06) | inspector_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người kiểm tra chất lượng [Cross-Service Logical Ref -> SVC-01] |
| ENT-067 (quality_inspections \| SVC-06) | inspected_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm hoàn tất kiểm tra |
| ENT-067 (quality_inspections \| SVC-06) | overall_result | VARCHAR(30) | IDX | NOT NULL \| Def: - | PASSED\|PARTIAL_FAIL\|F AILED — Kết luận QC tổng thể |
| ENT-067 (quality_inspections \| SVC-06) | summary | TEXT | NULL | NULL \| Def: - | Text — Nhận xét kiểm định |
| ENT-067 (quality_inspections \| SVC-06) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-067 (quality_inspections \| SVC-06) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-067 (quality_inspections \| SVC-06) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-067 (quality_inspections \| SVC-06) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-067 (quality_inspections \| SVC-06) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-068 (quality_inspection_items \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 639 -->
#### [Trang 639 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-068 (quality_inspection_items \| SVC-06) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-068 (quality_inspection_items \| SVC-06) | qc_id | UUID(36) | FK->quality_inspections.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Biên bản QC [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-068 (quality_inspection_items \| SVC-06) | gr_item_id | UUID(36) | FK->goods_receipt_items.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Dòng phiếu nhận hàng [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-068 (quality_inspection_items \| SVC-06) | inspected_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng kiểm tra |
| ENT-068 (quality_inspection_items \| SVC-06) | passed_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Số lượng đạt |
| ENT-068 (quality_inspection_items \| SVC-06) | failed_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | passed_qty + failed_qty = inspected_qty (NUMERIC(18,4), khớp CHK_QC_SUM_QTY); CHECK (failed_qty >= 0 AND passed_qty + failed_qty = inspected_qty) [CHK_QC_SUM_QTY] — Số lượng không đạt |
| ENT-068 (quality_inspection_items \| SVC-06) | defect_code | VARCHAR(60) | NULL | NULL \| Def: - | DAMAGED\|WRONG_SPE C\|EXPIRED\|SHORTAGE — Phân loại lỗi |
| ENT-068 (quality_inspection_items \| SVC-06) | defect_notes | TEXT | NULL | NULL \| Def: - | Text — Mô tả lỗi chi tiết |
| ENT-069 (purchase_returns \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-069 (purchase_returns \| SVC-06) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_RET_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-069 (purchase_returns \| SVC-06) | return_number | VARCHAR(50) | UQ(UQ_RET_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq PRN-YYYY-NNNN — Mã phiếu trả hàng |
| ENT-069 (purchase_returns \| SVC-06) | po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) — PO gốc [Cross-Service Logical Ref -> SVC-05] |
| ENT-069 (purchase_returns \| SVC-06) | gr_id | UUID(36) | FK->goods_receipts.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiếu nhận hàng phát sinh lỗi [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-069 (purchase_returns \| SVC-06) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp nhận hoàn trả [Cross-Service Logical Ref -> SVC-02] |
| ENT-069 (purchase_returns \| SVC-06) | reason | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Lý do trả hàng |

---

<!-- pdf-page: 640 -->
#### [Trang 640 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-069 (purchase_returns \| SVC-06) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | DRAFT\|ISSUED\|SHIPPED \|ACKNOWLEDGED_BY_S UPPLIER\|COMPLETED — Trạng thái trả hàng |
| ENT-069 (purchase_returns \| SVC-06) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-069 (purchase_returns \| SVC-06) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-069 (purchase_returns \| SVC-06) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-069 (purchase_returns \| SVC-06) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-069 (purchase_returns \| SVC-06) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-070 (purchase_return_items \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-070 (purchase_return_items \| SVC-06) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-070 (purchase_return_items \| SVC-06) | purchase_return_id | UUID(36) | FK->purchase_returns.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiếu trả hàng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-070 (purchase_return_items \| SVC-06) | gr_item_id | UUID(36) | FK->goods_receipt_items.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Dòng phiếu nhận hàng nguồn [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-070 (purchase_return_items \| SVC-06) | return_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | 0 < return_qty <= gr_item.rejected_qty; CHECK (return_qty > 0) [CHK_RET_QTY_POS] — Số lượng hoàn trả |
| ENT-070 (purchase_return_items \| SVC-06) | resolution_action | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'REPLACEMENT' | REPLACEMENT\|CREDIT_NOTE\|REFUND — Phương án xử lý bù hàng hoặc giảm trừ hóa đơn |
| ENT-071 (supplier_invoices \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-071 (supplier_invoices \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_INV_DUP_CHECK), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-071 (supplier_invoices \| SVC-07) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, UQ(UQ_INV_DUP_CHECK), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp phát hành [Cross-Service Logical Ref -> SVC-02] |
| ENT-071 (supplier_invoices \| SVC-07) | invoice_number | VARCHAR(80) | UQ(UQ_INV_DUP_CHECK), IDX | NOT NULL \| Def: - | Unique per (tenant, supplier) — Số hóa đơn VAT/thương mại chống trùng |

---

<!-- pdf-page: 641 -->
#### [Trang 641 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-071 (supplier_invoices \| SVC-07) | po_id | UUID(36) | REF->SVC-05:purchase_orders.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05:purchase_orders.id (Không FK SQL xuyên DB) — Đơn đặt hàng đối chiếu [Cross-Service Logical Ref -> SVC-05] |
| ENT-071 (supplier_invoices \| SVC-07) | invoice_date | DATE | IDX | NOT NULL \| Def: - | Date — Ngày xuất hóa đơn |
| ENT-071 (supplier_invoices \| SVC-07) | due_date | DATE | IDX | NOT NULL \| Def: - | >= invoice_date — Hạn thanh toán |
| ENT-071 (supplier_invoices \| SVC-07) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ hóa đơn |
| ENT-071 (supplier_invoices \| SVC-07) | subtotal_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Tiền hàng trước thuế |
| ENT-071 (supplier_invoices \| SVC-07) | tax_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Tiền thuế |
| ENT-071 (supplier_invoices \| SVC-07) | total_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Tổng tiền phải thanh toán |
| ENT-071 (supplier_invoices \| SVC-07) | paid_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | 0 <= paid_amount <= total_amount; CHECK (paid_amount >= 0 AND paid_amount <= total_amount) [CHK_INV_PAID_CAP] — Tổng tiền đã giải ngân thành công |
| ENT-071 (supplier_invoices \| SVC-07) | allocated_pending_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | paid + pending <= total_amount; CHECK (allocated_pending_amount >= 0 AND paid_amount + allocated_pending_amount <= total_amount) [CHK_INV_ALLOC_CAP] — Số tiền đang nằm trong Payment chờ xử lý |
| ENT-071 (supplier_invoices \| SVC-07) | extraction_id | UUID(36) | REF->SVC-11:document_extractions.id | NULL \| Def: - | Logical UUID -> SVC-11:document_extractions.id (Không FK SQL xuyên DB) — Liên kết dữ liệu OCR trích xuất [Cross-Service Logical Ref -> SVC-11] |
| ENT-071 (supplier_invoices \| SVC-07) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | Theo SM-08 — Trạng thái hóa đơn |
| ENT-071 (supplier_invoices \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-071 (supplier_invoices \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-071 (supplier_invoices \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-071 (supplier_invoices \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |

---

<!-- pdf-page: 642 -->
#### [Trang 642 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-071 (supplier_invoices \| SVC-07) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-071 (supplier_invoices \| SVC-07) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-072 (invoice_items \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-072 (invoice_items \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-072 (invoice_items \| SVC-07) | invoice_id | UUID(36) | FK->supplier_invoices.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Hóa đơn cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-072 (invoice_items \| SVC-07) | po_item_id | UUID(36) | REF->SVC-05:purchase_order_items.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05:purchase_order_items.id (Không FK SQL xuyên DB) — Dòng PO đối chiếu [Cross-Service Logical Ref -> SVC-05] |
| ENT-072 (invoice_items \| SVC-07) | gr_item_id | UUID(36) | REF->SVC-06:goods_receipt_items. id, IDX | NULL \| Def: - | Logical UUID -> SVC-06:goods_receipt_items. id (Không FK SQL xuyên DB) — Dòng phiếu nhận hàng [Cross-Service Logical Ref -> SVC-06] |
| ENT-072 (invoice_items \| SVC-07) | invoiced_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng ghi trên hóa đơn |
| ENT-072 (invoice_items \| SVC-07) | unit_price | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Đơn giá hóa đơn |
| ENT-072 (invoice_items \| SVC-07) | tax_rate_pct | NUMERIC(5,2) | NOT NULL | NOT NULL \| Def: 0.00 | 0..100; CHECK (tax_rate_pct BETWEEN0 AND 100) [CHK_INV_TAX_PCT] — Thuế suất (%) |
| ENT-072 (invoice_items \| SVC-07) | line_total | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 — Thành tiền dòng |
| ENT-073 (invoice_matchings \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-073 (invoice_matchings \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-073 (invoice_matchings \| SVC-07) | invoice_id | UUID(36) | FK->supplier_invoices.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Hóa đơn được đối chiếu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-073 (invoice_matchings \| SVC-07) | matching_status | VARCHAR(30) | IDX | NOT NULL \| Def: 'PENDING' | PENDING\|MATCHED\|VA RIANCE_DETECTED\|OVE RRIDDEN\|REJECTED (đồng bộ với SupplierInvoice.status SM-08) — Kết luận đối chiếu |
| ENT-073 (invoice_matchings \| SVC-07) | qty_variance | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | NUMERIC(18,4) — sai lệch so với PO/GR snapshot — Chênh lệch tổng lượng (Invoice - GR accepted) |

---

<!-- pdf-page: 643 -->
#### [Trang 643 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-073 (invoice_matchings \| SVC-07) | amount_variance | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | NUMERIC(19,4) — sai lệch thành tiền so với PO — Chênh lệch tổng tiền (Invoice - PO) |
| ENT-073 (invoice_matchings \| SVC-07) | discrepancy_details_json | JSONB | NOT NULL | NOT NULL \| Def: '[]' | JSON array — Chi tiết sai lệch từng dòng |
| ENT-073 (invoice_matchings \| SVC-07) | resolved_by | UUID(36) | REF->SVC-01:users.id | NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người xử lý sai lệch [Cross-Service Logical Ref -> SVC-01] |
| ENT-073 (invoice_matchings \| SVC-07) | resolution_note | TEXT | NULL | NULL \| Def: - | Bắt buộc nếu OVERRIDDEN — Giải trình chấp nhận/từ chối sai lệch |
| ENT-073 (invoice_matchings \| SVC-07) | matched_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm chạy đối chiếu |
| ENT-073 (invoice_matchings \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-073 (invoice_matchings \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-073 (invoice_matchings \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-073 (invoice_matchings \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-073 (invoice_matchings \| SVC-07) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-074 (payment_requests \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-074 (payment_requests \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PAYREQ_NUM), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-074 (payment_requests \| SVC-07) | request_number | VARCHAR(50) | UQ(UQ_PAYREQ_NUM), IDX | NOT NULL \| Def: - | Auto-seq PRQ-YYYY-NNNN — Mã đề nghị thanh toán |
| ENT-074 (payment_requests \| SVC-07) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp thụ hưởng [Cross-Service Logical Ref -> SVC-02] |
| ENT-074 (payment_requests \| SVC-07) | requested_by | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người lập đề nghị [Cross-Service Logical Ref -> SVC-01] |
| ENT-074 (payment_requests \| SVC-07) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ |

---

<!-- pdf-page: 644 -->
#### [Trang 644 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-074 (payment_requests \| SVC-07) | requested_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Tổng số tiền đề nghị chi |
| ENT-074 (payment_requests \| SVC-07) | scheduled_pay_date | DATE | IDX | NOT NULL \| Def: - | Date — Ngày thanh toán dự kiến |
| ENT-074 (payment_requests \| SVC-07) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'DRAFT' | DRAFT\|PENDING_APPR OVAL\|APPROVED\|REJEC TED\|PAID — Trạng thái đề nghị |
| ENT-074 (payment_requests \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-074 (payment_requests \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-074 (payment_requests \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-074 (payment_requests \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-074 (payment_requests \| SVC-07) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-075 (payments \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-075 (payments \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_PAY_NUMBER), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-075 (payments \| SVC-07) | payment_number | VARCHAR(50) | UQ(UQ_PAY_NUMBER), IDX | NOT NULL \| Def: - | Auto-seq PAY-YYYY-NNNN — Mã giao dịch thanh toán |
| ENT-075 (payments \| SVC-07) | payment_request_id | UUID(36) | FK->payment_requests.id (RESTRICT), IDX | NULL \| Def: - | FK tùy chọn — Đề nghị thanh toán nguồn [Intra-DB SQL FK: ON DELETERESTRICT] |
| ENT-075 (payments \| SVC-07) | supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Nhà cung cấp nhận tiền [Cross-Service Logical Ref -> SVC-02] |
| ENT-075 (payments \| SVC-07) | idempotency_key | VARCHAR(128) | UQ(UQ_PAY_IDEM), IDX | NOT NULL \| Def: - | UUID/Client key duy nhất theo Tenant — Khóa chống tạo giao dịch thanh toán trùng |
| ENT-075 (payments \| SVC-07) | payment_method | VARCHAR(30) | NOT NULL | NOT NULL \| Def: 'BANK_TRANSFER' | BANK_TRANSFER\|PAYM ENT_GATEWAY\|CHECK — Phương thức thanh toán |
| ENT-075 (payments \| SVC-07) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ |
| ENT-075 (payments \| SVC-07) | total_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Tổng số tiền chi đợt này |
| ENT-075 (payments \| SVC-07) | external_reference | VARCHAR(120) | IDX | NULL \| Def: - | Mã tham chiếu ngân hàng/gateway — Mã đối soát ngoài |

---

<!-- pdf-page: 645 -->
#### [Trang 645 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-075 (payments \| SVC-07) | paid_at | TIMESTAMPTZ | IDX | NULL \| Def: - | UTC — Thời điểm xác nhận tiền đi thành công |
| ENT-075 (payments \| SVC-07) | status | VARCHAR(30) | IDX | NOT NULL \| Def: 'INITIATED' | Theo SM-09 — Trạng thái thanh toán |
| ENT-075 (payments \| SVC-07) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-075 (payments \| SVC-07) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-075 (payments \| SVC-07) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-075 (payments \| SVC-07) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-075 (payments \| SVC-07) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-076 (payment_allocations \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-076 (payment_allocations \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-076 (payment_allocations \| SVC-07) | payment_id | UUID(36) | FK->payments.id (RESTRICT), UQ(UQ_PAY_ALLOC), IDX | NOT NULL \| Def: - | FK hợp lệ — Giao dịch thanh toán [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-076 (payment_allocations \| SVC-07) | invoice_id | UUID(36) | FK->supplier_invoices.id (RESTRICT), UQ(UQ_PAY_ALLOC), IDX | NOT NULL \| Def: - | FK hợp lệ — Hóa đơn được phân bổ [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-076 (payment_allocations \| SVC-07) | allocated_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số tiền phân bổ cho hóa đơn này |
| ENT-076 (payment_allocations \| SVC-07) | created_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm phân bổ |
| ENT-077 (documents \| SVC-08) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-077 (documents \| SVC-08) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu tài liệu [Cross-Service Logical Ref -> SVC-01] |
| ENT-077 (documents \| SVC-08) | owner_supplier_id | UUID(36) | REF->SVC-02:suppliers.id, IDX | NULL \| Def: - | Logical UUID -> SVC-02:suppliers.id (Không FK SQL xuyên DB) — Supplier tải lên nếu là hồ sơ NCC [Cross-Service Logical Ref -> SVC-02] |
| ENT-077 (documents \| SVC-08) | doc_type | VARCHAR(40) | IDX | NOT NULL \| Def: - | PR_ATTACHMENT\|RFQ_SPEC\|QUOTATION_FILE\| CONTRACT_PDF\|GR_EVI DENCE\|INVOICE_PDF\|S UPPLIER_KYB — Phân loại tài liệu |
| ENT-077 (documents \| SVC-08) | title | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên tài liệu hiển thị |

---

<!-- pdf-page: 646 -->
#### [Trang 646 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-077 (documents \| SVC-08) | current_version_id | UUID(36) | FK->document_versions.id (RESTRICT) | NULL \| Def: - | FK phiên bản mới nhất — Phiên bản hiện hành [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-077 (documents \| SVC-08) | retention_until | DATE | NULL | NULL \| Def: - | Date — Thời hạn lưu trữ bắt buộc trước khi thanh lọc |
| ENT-077 (documents \| SVC-08) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-077 (documents \| SVC-08) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-077 (documents \| SVC-08) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-077 (documents \| SVC-08) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-077 (documents \| SVC-08) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-077 (documents \| SVC-08) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-078 (document_versions \| SVC-08) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-078 (document_versions \| SVC-08) | document_id | UUID(36) | FK->documents.id (RESTRICT), UQ(UQ_DOC_VER), IDX | NOT NULL \| Def: - | FK hợp lệ — Tài liệu cha [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-078 (document_versions \| SVC-08) | version_number | INTEGER | UQ(UQ_DOC_VER) | NOT NULL \| Def: - | >= 1 — Số phiên bản |
| ENT-078 (document_versions \| SVC-08) | original_filename | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Sanitized filename — Tên file gốc đã làm sạch |
| ENT-078 (document_versions \| SVC-08) | mime_type | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Allowlist magic-byte verified — Định dạng MIME thực tế |
| ENT-078 (document_versions \| SVC-08) | file_size_bytes | BIGINT | NOT NULL | NOT NULL \| Def: - | 1 <= size <= max_limit — Dung lượng tệp (bytes) |
| ENT-078 (document_versions \| SVC-08) | sha256_checksum | CHAR(64) | IDX | NOT NULL \| Def: - | 64 hex chars — Mã băm kiểm tra toàn vẹn & chống trùng |
| ENT-078 (document_versions \| SVC-08) | storage_bucket | VARCHAR(80) | NOT NULL | NOT NULL \| Def: - | Not blank — Bucket MinIO |
| ENT-078 (document_versions \| SVC-08) | storage_object_key | VARCHAR(512) | UQ(UQ_OBJ_KEY) | NOT NULL \| Def: - | Tenant-prefixed path — Khóa đối tượng trên MinIO |
| ENT-078 (document_versions \| SVC-08) | scan_status | VARCHAR(20) | IDX | NOT NULL \| Def: 'CLEAN' | PENDING\|CLEAN\|INFECTED — Kết quả quét an toàn tệp |
| ENT-078 (document_versions \| SVC-08) | uploaded_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm tải lên |
| ENT-078 (document_versions \| SVC-08) | uploaded_by | UUID(36) | NOT NULL | NOT NULL \| Def: - | UUID — Người tải lên |
| ENT-079 (document_links \| SVC-08) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 647 -->
#### [Trang 647 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-079 (document_links \| SVC-08) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu liên kết [Cross-Service Logical Ref -> SVC-01] |
| ENT-079 (document_links \| SVC-08) | document_id | UUID(36) | FK->documents.id (RESTRICT), UQ(UQ_DOC_LINK), IDX | NOT NULL \| Def: - | FK hợp lệ — Tài liệu [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-079 (document_links \| SVC-08) | entity_type | VARCHAR(40) | UQ(UQ_DOC_LINK), IDX | NOT NULL \| Def: - | PR\|RFQ\|QUOTATION_V ERSION\|PO\|CONTRACT_VERSION\|GR\|INVOICE — Loại đối tượng nghiệp vụ |
| ENT-079 (document_links \| SVC-08) | entity_id | UUID(36) | UQ(UQ_DOC_LINK), IDX | NOT NULL \| Def: - | UUID chứng từ — ID chứng từ gắn tài liệu |
| ENT-079 (document_links \| SVC-08) | linked_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Thời điểm gắn |
| ENT-080 (document_access_logs \| SVC-08) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-080 (document_access_logs \| SVC-08) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Ngữ cảnh Tenant [Cross-Service Logical Ref -> SVC-01] |
| ENT-080 (document_access_logs \| SVC-08) | document_id | UUID(36) | FK->documents.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Tài liệu bị truy cập [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-080 (document_access_logs \| SVC-08) | version_id | UUID(36) | FK->document_versions.id (RESTRICT) | NOT NULL \| Def: - | FK hợp lệ — Phiên bản cụ thể [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-080 (document_access_logs \| SVC-08) | actor_type | VARCHAR(30) | NOT NULL | NOT NULL \| Def: - | BUYER_USER\|SUPPLIER_ACCOUNT\|AI_SERVICE\|P LATFORM_USER — Tác nhân truy cập |
| ENT-080 (document_access_logs \| SVC-08) | actor_id | UUID(36) | IDX | NOT NULL \| Def: - | UUID — ID người/dịch vụ truy cập |
| ENT-080 (document_access_logs \| SVC-08) | access_action | VARCHAR(20) | NOT NULL | NOT NULL \| Def: 'DOWNLOAD' | VIEW\|DOWNLOAD\|OCR_READ — Hành động |
| ENT-080 (document_access_logs \| SVC-08) | ip_address | VARCHAR(45) | NULL | NULL \| Def: - | IP — Địa chỉ IP |
| ENT-080 (document_access_logs \| SVC-08) | accessed_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm truy cập |
| ENT-081 (notification_templates \| SVC-09) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-081 (notification_templates \| SVC-09) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, UQ(UQ_TPL_CODE), IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Ghi đè mẫu theo Tenant nếu cần [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 648 -->
#### [Trang 648 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-081 (notification_templates \| SVC-09) | template_code | VARCHAR(60) | UQ(UQ_TPL_CODE), IDX | NOT NULL \| Def: - | e.g., PR_APPROVAL_REQUIRED — Mã mẫu thông báo |
| ENT-081 (notification_templates \| SVC-09) | channel | VARCHAR(20) | NOT NULL | NOT NULL \| Def: 'BOTH' | IN_APP\|EMAIL\|BOTH — Kênh phát |
| ENT-081 (notification_templates \| SVC-09) | subject_template | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Mẫu tiêu đề |
| ENT-081 (notification_templates \| SVC-09) | body_template | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Mẫu nội dung hỗ trợ biến {{...}} |
| ENT-081 (notification_templates \| SVC-09) | is_active | BOOLEAN | NOT NULL | NOT NULL \| Def: TRUE | Boolean — Kích hoạt |
| ENT-081 (notification_templates \| SVC-09) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-081 (notification_templates \| SVC-09) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-081 (notification_templates \| SVC-09) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-081 (notification_templates \| SVC-09) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-081 (notification_templates \| SVC-09) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-081 (notification_templates \| SVC-09) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-082 (notifications \| SVC-09) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-082 (notifications \| SVC-09) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Ngữ cảnh Tenant [Cross-Service Logical Ref -> SVC-01] |
| ENT-082 (notifications \| SVC-09) | recipient_type | VARCHAR(30) | IDX | NOT NULL \| Def: - | BUYER_USER\|SUPPLIER_ACCOUNT\|PLATFORM_USER — Loại người nhận |
| ENT-082 (notifications \| SVC-09) | recipient_id | UUID(36) | IDX | NOT NULL \| Def: - | UUID tài khoản nhận — Người nhận thông báo |
| ENT-082 (notifications \| SVC-09) | template_id | UUID(36) | FK->notification_templates. id (RESTRICT) | NULL \| Def: - | FK mẫu — Mẫu đã dùng [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-082 (notifications \| SVC-09) | event_type | VARCHAR(60) | IDX | NOT NULL \| Def: - | APPROVAL\|RFQ\|QUOTA TION\|PO\|GR\|INVOICE\|P AYMENT\|REMINDER — Loại sự kiện |
| ENT-082 (notifications \| SVC-09) | title | VARCHAR(255) | NOT NULL | NOT NULL \| Def: - | Not blank — Tiêu đề đã kết xuất |
| ENT-082 (notifications \| SVC-09) | message_body | TEXT | NOT NULL | NOT NULL \| Def: - | Not blank — Nội dung thông báo |
| ENT-082 (notifications \| SVC-09) | action_url | VARCHAR(512) | NULL | NULL \| Def: - | Relative route — Đường dẫn mở nhanh chứng từ |

---

<!-- pdf-page: 649 -->
#### [Trang 649 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-082 (notifications \| SVC-09) | is_read | BOOLEAN | IDX | NOT NULL \| Def: FALSE | Boolean — Trạng thái đã đọc trong ứng dụng |
| ENT-082 (notifications \| SVC-09) | read_at | TIMESTAMPTZ | NULL | NULL \| Def: - | UTC — Thời điểm đánh dấu đã đọc |
| ENT-082 (notifications \| SVC-09) | email_status | VARCHAR(20) | IDX | NOT NULL \| Def: 'NOT_REQUIRED' | NOT_REQUIRED\|QUEUE D\|SENT\|FAILED — Trạng thái gửi Email qua RabbitMQ |
| ENT-082 (notifications \| SVC-09) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm tạo |
| ENT-083 (document_extractions \| SVC-11) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-083 (document_extractions \| SVC-11) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-083 (document_extractions \| SVC-11) | document_version_id | UUID(36) | REF->SVC-08:document_versions.i d, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-08:document_versions.i d (Không FK SQL xuyên DB) — Phiên bản tệp được trích xuất [Cross-Service Logical Ref -> SVC-08] |
| ENT-083 (document_extractions \| SVC-11) | extraction_target | VARCHAR(30) | IDX | NOT NULL \| Def: - | INVOICE\|QUOTATION\|C ONTRACT\|SUPPLIER_LICENSE — Loại nghiệp vụ trích xuất |
| ENT-083 (document_extractions \| SVC-11) | extracted_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | Validated Pydantic JSON — Dữ liệu trích xuất có cấu trúc |
| ENT-083 (document_extractions \| SVC-11) | confidence_score | NUMERIC(4,3) | NULL | NULL \| Def: - | 0.000..1.000; CHECK (confidence_score BETWEEN 0.000 AND 1.000) [CHK_OCR_CONF] — Độ tin cậy trích xuất |
| ENT-083 (document_extractions \| SVC-11) | status | VARCHAR(20) | IDX | NOT NULL \| Def: 'PENDING' | PENDING\|COMPLETED\| FAILED\|SUPERSEDED — Trạng thái xử lý |
| ENT-083 (document_extractions \| SVC-11) | error_message | TEXT | NULL | NULL \| Def: - | Text — Chi tiết lỗi nếu AI/OCR thất bại |
| ENT-083 (document_extractions \| SVC-11) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-083 (document_extractions \| SVC-11) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-083 (document_extractions \| SVC-11) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-083 (document_extractions \| SVC-11) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-083 (document_extractions \| SVC-11) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-084 (ai_conversations \| SVC-11) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 650 -->
#### [Trang 650 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-084 (ai_conversations \| SVC-11) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-084 (ai_conversations \| SVC-11) | user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người dùng sở hữu hội thoại [Cross-Service Logical Ref -> SVC-01] |
| ENT-084 (ai_conversations \| SVC-11) | title | VARCHAR(200) | NOT NULL | NOT NULL \| Def: 'Hội thoại mới' | Not blank — Tiêu đề cuộc trò chuyện |
| ENT-084 (ai_conversations \| SVC-11) | context_entity_type | VARCHAR(40) | NULL | NULL \| Def: - | PR\|RFQ\|QUOTATION\|C ONTRACT\|GENERAL — Ngữ cảnh mở trợ lý |
| ENT-084 (ai_conversations \| SVC-11) | context_entity_id | UUID(36) | NULL | NULL \| Def: - | UUID — Chứng từ đang mở kèm |
| ENT-084 (ai_conversations \| SVC-11) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-084 (ai_conversations \| SVC-11) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-084 (ai_conversations \| SVC-11) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-085 (ai_messages \| SVC-11) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-085 (ai_messages \| SVC-11) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |
| ENT-085 (ai_messages \| SVC-11) | conversation_id | UUID(36) | FK->ai_conversations.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Phiên hội thoại [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-085 (ai_messages \| SVC-11) | sender_role | VARCHAR(20) | NOT NULL | NOT NULL \| Def: - | USER\|ASSISTANT\|TOOL — Vai trò gửi |
| ENT-085 (ai_messages \| SVC-11) | content_text | TEXT | NOT NULL | NOT NULL \| Def: - | Text — Nội dung thông điệp |
| ENT-085 (ai_messages \| SVC-11) | citations_json | JSONB | NULL | NULL \| Def: - | JSON array — Danh sách chứng từ nguồn đã truy xuất |
| ENT-085 (ai_messages \| SVC-11) | tool_calls_json | JSONB | NULL | NULL \| Def: - | JSON — Chi tiết tool call đã kiểm tra quyền |
| ENT-085 (ai_messages \| SVC-11) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm tạo |
| ENT-086 (ai_analyses \| SVC-11) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-086 (ai_analyses \| SVC-11) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant sở hữu [Cross-Service Logical Ref -> SVC-01] |

---

<!-- pdf-page: 651 -->
#### [Trang 651 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-086 (ai_analyses \| SVC-11) | requested_by_user_id | UUID(36) | REF->SVC-01:users.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người yêu cầu phân tích [Cross-Service Logical Ref -> SVC-01] |
| ENT-086 (ai_analyses \| SVC-11) | analysis_type | VARCHAR(40) | IDX | NOT NULL \| Def: - | PR_SUMMARY\|QUOTAT ION_COMPARE\|PRICE_A NOMALY\|SUPPLIER_REC OMMEND\|CONTRACT_S UMMARY\|RISK_ALERT — Loại phân tích |
| ENT-086 (ai_analyses \| SVC-11) | target_entity_type | VARCHAR(40) | IDX | NOT NULL \| Def: - | PR\|RFQ\|CONTRACT\|INV OICE\|SUPPLIER — Đối tượng phân tích |
| ENT-086 (ai_analyses \| SVC-11) | target_entity_id | UUID(36) | IDX | NOT NULL \| Def: - | UUID — ID đối tượng |
| ENT-086 (ai_analyses \| SVC-11) | result_payload_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | Pydantic validated JSON — Kết quả phân tích & danh sách gợi ý có cấu trúc |
| ENT-086 (ai_analyses \| SVC-11) | user_feedback_status | VARCHAR(20) | NOT NULL | NOT NULL \| Def: 'PENDING_REVIEW' | PENDING_REVIEW\|ACCE PTED\|DISMISSED — Phản hồi xác nhận của con người |
| ENT-086 (ai_analyses \| SVC-11) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm tạo phân tích |
| ENT-087 (ai_model_usages \| SVC-11) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-087 (ai_model_usages \| SVC-11) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant tiêu thụ quota [Cross-Service Logical Ref -> SVC-01] |
| ENT-087 (ai_model_usages \| SVC-11) | user_id | UUID(36) | REF->SVC-01:users.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:users.id (Không FK SQL xuyên DB) — Người kích hoạt [Cross-Service Logical Ref -> SVC-01] |
| ENT-087 (ai_model_usages \| SVC-11) | analysis_id | UUID(36) | FK->ai_analyses.id (RESTRICT) | NULL \| Def: - | FK tùy chọn — Phân tích liên quan [Intra-DB SQLFK: ON DELETE RESTRICT] |
| ENT-087 (ai_model_usages \| SVC-11) | model_name | VARCHAR(80) | IDX | NOT NULL \| Def: - | Text — Tên mô hình AI/OCR đã dùng |
| ENT-087 (ai_model_usages \| SVC-11) | operation_type | VARCHAR(40) | NOT NULL | NOT NULL \| Def: - | CHAT\|OCR\|EMBEDDING \|ANALYSIS — Tác vụ AI |
| ENT-087 (ai_model_usages \| SVC-11) | prompt_tokens | INTEGER | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Số token đầu vào |
| ENT-087 (ai_model_usages \| SVC-11) | completion_tokens | INTEGER | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Số token đầu ra |
| ENT-087 (ai_model_usages \| SVC-11) | latency_ms | INTEGER | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Thời gian xử lý (ms) |

---

<!-- pdf-page: 652 -->
#### [Trang 652 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-087 (ai_model_usages \| SVC-11) | status | VARCHAR(20) | IDX | NOT NULL \| Def: 'SUCCESS' | SUCCESS\|BLOCKED_POLI CY\|SCHEMA_ERROR\|PR OVIDER_ERROR — Kết quả gọi AI |
| ENT-087 (ai_model_usages \| SVC-11) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm ghi nhận |
| ENT-088 (audit_logs \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-088 (audit_logs \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NULL \| Def: - | NULL nếu sự kiện cấp Platform — Tenant liên quan [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-088 (audit_logs \| SVC-01) | actor_type | VARCHAR(30) | IDX | NOT NULL \| Def: - | PLATFORM_USER\|BUYE R_USER\|SUPPLIER_ACC OUNT\|SYSTEM\|AI_SERVICE — Loại tác nhân |
| ENT-088 (audit_logs \| SVC-01) | actor_id | UUID(36) | IDX | NULL \| Def: - | UUID tác nhân — ID tác nhân thực hiện |
| ENT-088 (audit_logs \| SVC-01) | action | VARCHAR(80) | IDX | NOT NULL \| Def: - | Uppercase action code — Hành động (e.g. PR_APPROVED, TENANT_SUSPENDED) |
| ENT-088 (audit_logs \| SVC-01) | entity_type | VARCHAR(50) | IDX | NOT NULL \| Def: - | Tên thực thể — Loại đối tượng bị tác động |
| ENT-088 (audit_logs \| SVC-01) | entity_id | UUID(36) | IDX | NULL \| Def: - | UUID đối tượng — ID đối tượng |
| ENT-088 (audit_logs \| SVC-01) | old_value_json | JSONB | NULL | NULL \| Def: - | Masked JSON (no secrets) — Giá trị trước thay đổi |
| ENT-088 (audit_logs \| SVC-01) | new_value_json | JSONB | NULL | NULL \| Def: - | Masked JSON (no secrets) — Giá trị sau thay đổi |
| ENT-088 (audit_logs \| SVC-01) | correlation_id | VARCHAR(64) | IDX | NULL \| Def: - | Trace/Correlation ID — Mã truy vết request đầu cuối |
| ENT-088 (audit_logs \| SVC-01) | ip_address | VARCHAR(45) | NULL | NULL \| Def: - | IP — Địa chỉ IP nguồn |
| ENT-088 (audit_logs \| SVC-01) | occurred_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm phát sinh |
| ENT-089 (integrations \| SVC-01) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-089 (integrations \| SVC-01) | tenant_id | UUID(36) | FK->tenants.id (RESTRICT), IDX | NOT NULL \| Def: - | FK hợp lệ — Tenant sở hữu cấu hình [Intra-DB SQL FK: ON DELETE RESTRICT] |
| ENT-089 (integrations \| SVC-01) | provider_code | VARCHAR(50) | IDX | NOT NULL \| Def: - | PAYMENT_GATEWAY\|ER P_WEBHOOK\|SMTP_CUSTOM — Loại tích hợp |
| ENT-089 (integrations \| SVC-01) | name | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Not blank — Tên kết nối |
| ENT-089 (integrations \| SVC-01) | endpoint_url | VARCHAR(512) | NULL | NULL \| Def: - | HTTPS URL — Địa chỉ nhận Webhook / API |
| ENT-089 (integrations \| SVC-01) | encrypted_secret | TEXT | NULL | NULL \| Def: - | AES-256-GCM encrypted — Webhook HMAC secret hoặc API credential đã mã hóa |
| ENT-089 (integrations \| SVC-01) | is_active | BOOLEAN | IDX | NOT NULL \| Def: TRUE | Boolean — Bật/tắt tích hợp |

---

<!-- pdf-page: 653 -->
#### [Trang 653 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-089 (integrations \| SVC-01) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm khởi tạo bản ghi |
| ENT-089 (integrations \| SVC-01) | updated_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | ISO-8601 UTC — Thời điểm cập nhật cuối |
| ENT-089 (integrations \| SVC-01) | created_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID tạo bản ghi |
| ENT-089 (integrations \| SVC-01) | updated_by | UUID(36) | NULL | NULL \| Def: - | UUID hợp lệ — Actor ID cập nhật cuối |
| ENT-089 (integrations \| SVC-01) | deleted_at | TIMESTAMPTZ | IDX | NULL \| Def: - | NULL nếu active — Hỗ trợ xóa mềm, bảo toàn lịch sử |
| ENT-089 (integrations \| SVC-01) | version | BIGINT | NOT NULL | NOT NULL \| Def: 0 | >= 0 — Optimistic Locking (@Version) |
| ENT-090 (webhook_events \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-090 (webhook_events \| SVC-07) | tenant_id | UUID(36) | REF->SVC-01:tenants.id, IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01:tenants.id (Không FK SQL xuyên DB) — Tenant liên quan [Cross-Service Logical Ref -> SVC-01] |
| ENT-090 (webhook_events \| SVC-07) | integration_id | UUID(36) | REF->SVC-01:integrations.id, IDX | NULL \| Def: - | Logical UUID -> SVC-01:integrations.id (Không FK SQL xuyên DB) — Cấu hình tích hợp [Cross-Service Logical Ref -> SVC-01] |
| ENT-090 (webhook_events \| SVC-07) | direction | VARCHAR(15) | IDX | NOT NULL \| Def: 'INBOUND' | INBOUND\|OUTBOUND — Chiều sự kiện |
| ENT-090 (webhook_events \| SVC-07) | provider_code | VARCHAR(50) | UQ(UQ_WEBHOOK_DEDUP), IDX | NOT NULL \| Def: - | Not blank — Nhà cung cấp phát sự kiện |
| ENT-090 (webhook_events \| SVC-07) | external_event_id | VARCHAR(128) | UQ(UQ_WEBHOOK_DEDUP), IDX | NOT NULL \| Def: - | Unique per provider — Mã sự kiện chống lặp |
| ENT-090 (webhook_events \| SVC-07) | event_type | VARCHAR(60) | IDX | NOT NULL \| Def: - | e.g. payment.succeeded — Loại sự kiện |
| ENT-090 (webhook_events \| SVC-07) | event_timestamp | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: - | UTC — Thời điểm phát sinh từ nguồn để chống lệch thứ tự |
| ENT-090 (webhook_events \| SVC-07) | payload_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | JSON — Nội dung sự kiện |
| ENT-090 (webhook_events \| SVC-07) | processing_status | VARCHAR(30) | IDX | NOT NULL \| Def: 'RECEIVED' | RECEIVED\|PROCESSED\| DEDUPLICATED\|IGNORE D_OUT_OF_ORDER\|FAILED — Trạng thái xử lý |
| ENT-090 (webhook_events \| SVC-07) | received_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm nhận |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 (= eventId) — Mã sự kiện chống lặp đầu cuối |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | tenant_id | UUID(36) | IDX | NULL \| Def: - | UUID hợp lệ — Ngữ cảnh Tenant (làm Partition Key Kafka) |

---

<!-- pdf-page: 654 -->
#### [Trang 654 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | aggregate_type | VARCHAR(60) | IDX | NOT NULL \| Def: - | Not blank — Loại đối tượng phát sinh (PR, PO, Payment...) |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | aggregate_id | UUID(36) | IDX | NOT NULL \| Def: - | UUIDv4 — ID đối tượng nguồn |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | broker_target | VARCHAR(20) | IDX | NOT NULL \| Def: 'KAFKA' | KAFKA\|RABBITMQ — Broker đích theo Bảng phân loại |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | destination | VARCHAR(120) | NOT NULL | NOT NULL \| Def: - | Topic /Exchange:RoutingKey — Tên Kafka Topic hoặc RabbitMQ Routing |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | event_type | VARCHAR(80) | IDX | NOT NULL \| Def: - | e.g., POIssued — Tên sự kiện / lệnh |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | schema_version | VARCHAR(10) | NOT NULL | NOT NULL \| Def: 'v1' | Semver short — Phiên bản hợp đồng Schema |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | payload_json | JSONB | NOT NULL | NOT NULL \| Def: '{}' | Validated JSON — Nội dung thông điệp đã chuẩn hóa |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | correlation_id | VARCHAR(64) | IDX | NULL \| Def: - | Trace ID — Mã truy vết phân tán |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | status | VARCHAR(20) | IDX | NOT NULL \| Def: 'PENDING' | PENDING\|PUBLISHED\|F AILED — Trạng thái Outbox Relayer (SKIPLOCKED) |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | retry_count | INTEGER | NOT NULL | NOT NULL \| Def: 0 | >= 0 (CHECK CHK_OUTBOX_RETRY) — Số lần thử phát lại |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | next_retry_at | TIMESTAMPTZ | IDX | NULL \| Def: NOW() | UTC, Partial Index WHERE status='PENDING' — Mốc polling lần tiếp theo |
| ENT-091 (outbox_events \| TEMPLATE-OUTBOX) | created_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm tạo bản ghi Outbox |
| ENT-092 (processed_events \| TEMPLATE-INBOX) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-092 (processed_events \| TEMPLATE-INBOX) | consumer_group | VARCHAR(80) | UQ(UQ_PROCESSED_EVT), IDX | NOT NULL \| Def: - | Not blank — Tên Kafka Consumer Group hoặc Worker Queue |
| ENT-092 (processed_events \| TEMPLATE-INBOX) | event_id | UUID(36) | UQ(UQ_PROCESSED_EVT), IDX | NOT NULL \| Def: - | UUID từ Event Envelope — Mã sự kiện duy nhất đã xử lý |
| ENT-092 (processed_events \| TEMPLATE-INBOX) | event_type | VARCHAR(80) | NOT NULL | NOT NULL \| Def: - | Not blank — Loại sự kiện |
| ENT-092 (processed_events \| TEMPLATE-INBOX) | tenant_id | UUID(36) | IDX | NULL \| Def: - | UUID — Tenant liên quan |
| ENT-092 (processed_events \| TEMPLATE-INBOX) | processed_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Thời điểm hoàn tất xử lý idempotent |
| ENT-093 (po_match_snapshots \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |

---

<!-- pdf-page: 655 -->
#### [Trang 655 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-093 (po_match_snapshots \| SVC-07) | tenant_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01 — Tenant sở hữu |
| ENT-093 (po_match_snapshots \| SVC-07) | po_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05 — ID PO nguồn |
| ENT-093 (po_match_snapshots \| SVC-07) | po_item_id | UUID(36) | UQ(UQ_FIN_POITEM_SNAP), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05 — ID dòng PO nguồn |
| ENT-093 (po_match_snapshots \| SVC-07) | supplier_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02 — Nhà cung cấp |
| ENT-093 (po_match_snapshots \| SVC-07) | revision_number | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 (chống sự kiện lệch thứ tự) — Phiên bản PO mới nhất đã đồng bộ |
| ENT-093 (po_match_snapshots \| SVC-07) | ordered_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 (CHECK CHK_SNAP_ORD_QTY) — Số lượng đặt hàng trên PO |
| ENT-093 (po_match_snapshots \| SVC-07) | agreed_unit_price | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: - | >= 0 (CHECK CHK_SNAP_PRICE) — Đơn giá thống nhất trên PO |
| ENT-093 (po_match_snapshots \| SVC-07) | currency | CHAR(3) | NOT NULL | NOT NULL \| Def: 'VND' | ISO 4217 — Tiền tệ PO |
| ENT-093 (po_match_snapshots \| SVC-07) | po_status | VARCHAR(30) | IDX | NOT NULL \| Def: - | PO Status — Trạng thái PO hiện hành |
| ENT-093 (po_match_snapshots \| SVC-07) | synced_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Mốc cập nhật từ Kafka |
| ENT-094 (gr_accepted_snapshots \| SVC-07) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-094 (gr_accepted_snapshots \| SVC-07) | tenant_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01 — Tenant sở hữu |
| ENT-094 (gr_accepted_snapshots \| SVC-07) | po_item_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05 — Dòng PO tương ứng |
| ENT-094 (gr_accepted_snapshots \| SVC-07) | gr_item_id | UUID(36) | UQ(UQ_FIN_GRITEM_SNAP), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-06 — Dòng GR nguồn |
| ENT-094 (gr_accepted_snapshots \| SVC-07) | net_accepted_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 (CHECK CHK_SNAP_ACC_QTY) — Số lượng đạt QC trừ hàng trả lại |
| ENT-094 (gr_accepted_snapshots \| SVC-07) | synced_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Mốc đồng bộ từ Kafka |
| ENT-095 (analytics_spend_projections \| SVC-10) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-095 (analytics_spend_projections \| SVC-10) | tenant_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01 — Tenant sở hữu |
| ENT-095 (analytics_spend_projections \| SVC-10) | period_month | CHAR(7) | UQ(UQ_ANA_SPEND_DIM), IDX | NOT NULL \| Def: - | YYYY-MM — Tháng tổng hợp |

---

<!-- pdf-page: 656 -->
#### [Trang 656 / 687]


| Thực thể / Bảng /Service | Tên trường (Field) | Kiểu dữ liệu | Khóa / FK / REF / UQ | Null & Mặc định | Validation & Mô tả nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-095 (analytics_spend_projections \| SVC-10) | department_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NULL \| Def: - | Logical UUID -> SVC-01 — Phòng ban |
| ENT-095 (analytics_spend_projections \| SVC-10) | category_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NULL \| Def: - | Logical UUID -> SVC-03 — Danh mục chi tiêu |
| ENT-095 (analytics_spend_projections \| SVC-10) | supplier_id | UUID(36) | UQ(UQ_ANA_SPEND_DIM), IDX | NULL \| Def: - | Logical UUID -> SVC-02 — Nhà cung cấp |
| ENT-095 (analytics_spend_projections \| SVC-10) | total_pr_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng giá trị PR đã duyệt |
| ENT-095 (analytics_spend_projections \| SVC-10) | total_po_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng cam kết PO |
| ENT-095 (analytics_spend_projections \| SVC-10) | total_paid_amount | NUMERIC(19,4) | NOT NULL | NOT NULL \| Def: 0.0000 | >= 0 — Tổng thanh toán thực tế |
| ENT-095 (analytics_spend_projections \| SVC-10) | updated_at | TIMESTAMPTZ | IDX | NOT NULL \| Def: NOW() | UTC — Mốc cập nhật Read Model |
| ENT-096 (po_receiving_snapshots \| SVC-06) | id | UUID(36) | PK | NOT NULL \| Def: gen_random_uuid() | UUIDv4 — Khóa chính |
| ENT-096 (po_receiving_snapshots \| SVC-06) | tenant_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-01 — Tenant sở hữu |
| ENT-096 (po_receiving_snapshots \| SVC-06) | po_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05 — ID PO |
| ENT-096 (po_receiving_snapshots \| SVC-06) | po_item_id | UUID(36) | UQ(UQ_WH_POITEM_SNAP), IDX | NOT NULL \| Def: - | Logical UUID -> SVC-05 — ID dòng PO |
| ENT-096 (po_receiving_snapshots \| SVC-06) | supplier_id | UUID(36) | IDX | NOT NULL \| Def: - | Logical UUID -> SVC-02 — Nhà cung cấp giao hàng |
| ENT-096 (po_receiving_snapshots \| SVC-06) | revision_number | INTEGER | NOT NULL | NOT NULL \| Def: 1 | >= 1 — Revision PO mới nhất |
| ENT-096 (po_receiving_snapshots \| SVC-06) | ordered_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | > 0 — Số lượng đặt hàng |
| ENT-096 (po_receiving_snapshots \| SVC-06) | remaining_receivable_qty | NUMERIC(18,4) | NOT NULL | NOT NULL \| Def: - | >= 0 (CHECK CHK_WH_REM_QTY) — Số lượng còn được phép nhận |
| ENT-096 (po_receiving_snapshots \| SVC-06) | po_status | VARCHAR(30) | IDX | NOT NULL \| Def: - | PO Status — Trạng thái PO (ISSUED/PARTIALLY_RECEIVED) |
| ENT-096 (po_receiving_snapshots \| SVC-06) | synced_at | TIMESTAMPTZ | NOT NULL | NOT NULL \| Def: NOW() | UTC — Mốc cập nhật |

---
