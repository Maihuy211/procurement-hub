# Chương 6. Yêu cầu chức năng (Functional Requirements)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `115` – `229`

---

<!-- pdf-page: 115 -->
#### [Trang 115 / 687]

# CHƯƠNG 6. YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENTS)

## 6.1. Quy ước mã yêu cầu (Requirement Identification)

Mỗi yêu cầu chức năng được gán một mã định danh duy nhất có cấu trúc FR-<TIỀN_TỐ>-<STT> (3 chữ số) gắn trực tiếp với từng module nghiệp vụ để bảo đảm truy vết không nhập nhằng giữa tài liệu đặc tả, mã nguồn, API và ca kiểm thử:

**Bảng 57. Quy ước tiền tố mã yêu cầu chức năng trên 23 Module (FR ID Prefix Convention)**


| Module ID | Tiền tố FR | Tên Module (Tiếng Việt / English) | Ví dụ mã định danh |
| --- | --- | --- | --- |
| MOD-01 | FR-AUTH | Quản lý xác thực và phân quyền (Authentication and Authorization) | FR-AUTH-001 .. |
| MOD-02 | FR-PLAT | Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management) | FR-PLAT-001 .. |
| MOD-03 | FR-ORG | Quản lý tổ chức doanh nghiệp (Organization Management) | FR-ORG-001 .. |
| MOD-04 | FR-BUD | Quản lý ngân sách (Budget Management) | FR-BUD-001 .. |
| MOD-05 | FR-SUP | Quản lý nhà cung cấp (Supplier Management) | FR-SUP-001 .. |
| MOD-06 | FR-CAT | Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog) | FR-CAT-001 .. |
| MOD-07 | FR-PR | Quản lý yêu cầu mua hàng (Purchase Requisition Management) | FR-PR-001 .. |
| MOD-08 | FR-PLAN | Quản lý kế hoạch mua sắm (Purchase Planning) | FR-PLAN-001 .. |
| MOD-09 | FR-APR | Quản lý quy trình phê duyệt (Approval Workflow Management) | FR-APR-001 .. |
| MOD-10 | FR-RFQ | Quản lý yêu cầu báo giá (RFQ Management) | FR-RFQ-001 .. |
| MOD-11 | FR-QUO | Quản lý báo giá (Quotation Management) | FR-QUO-001 .. |
| MOD-12 | FR-EVAL | Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection) | FR-EVAL-001 .. |
| MOD-13 | FR-PO | Quản lý đơn đặt hàng (Purchase Order Management) | FR-PO-001 .. |
| MOD-14 | FR-CON | Quản lý hợp đồng (Contract Management) | FR-CON-001 .. |
| MOD-15 | FR-GR | Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection) | FR-GR-001 .. |
| MOD-16 | FR-INV | Quản lý hóa đơn (Invoice Management) | FR-INV-001 .. |
| MOD-17 | FR-PAY | Quản lý thanh toán (Payment Management) | FR-PAY-001 .. |

---

<!-- pdf-page: 116 -->
#### [Trang 116 / 687]


| Module ID | Tiền tố FR | Tên Module (Tiếng Việt / English) | Ví dụ mã định danh |
| --- | --- | --- | --- |
| MOD-18 | FR-DOC | Quản lý tài liệu mua sắm (Procurement Document Management) | FR-DOC-001 .. |
| MOD-19 | FR-NOTI | Quản lý thông báo (Notification Management) | FR-NOTI-001 .. |
| MOD-20 | FR-PERF | Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management) | FR-PERF-001 .. |
| MOD-21 | FR-ANA | Quản lý bảng điều khiển và phân tích (Dashboard and Analytics) | FR-ANA-001 .. |
| MOD-22 | FR-AI | Trợ lý mua sắm AI (AI Procurement Assistant) | FR-AI-001 .. |
| MOD-23 | FR-AUD | Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management) | FR-AUD-001 .. |

## 6.2. Đặc tả chức năng theo module (Module Functional Specification)

Phần này đặc tả chi tiết toàn bộ 74 yêu cầu chức năng phân bổ trên đầy đủ 23 module nghiệp vụ đã thống nhất (MOD-01..MOD-23), kèm liên kết tới Use Case, Quy tắc nghiệp vụ, Quyền hạn, Thực thể dữ liệu, API và Test Case kiểm chứng. Mỗi module trong Chương 6 bảo đảm có ĐẦY ĐỦ CẢ HAI LOẠI SƠ ĐỒ: 01 Sơ đồ trạng thái (DIAG-SM-01..DIAG-SM-23, nhúng trực tiếp tại Mục 6.2) và 01 Sơ đồ tuần tự liên dịch vụ (DIAG-SEQ-01..DIAG-SEQ-23, nhúng cạnh Use Case đại diện tại Mục 6.3):

**Bảng 58. Ma trận bảo đảm đủ 2 sơ đồ Trạng thái và Tuần tự trên toàn bộ 23 Module (23-Module Dual State & Sequence Diagram Coverage Matrix)**


| Module (Mục) | Tên chức năng (Capability) | Sơ đồ Trạng thái (Nhúng Mục 6.2) | Sơ đồ Tuần tự (Nhúng Mục 6.3) | Use Case Cluster |
| --- | --- | --- | --- | --- |
| MOD-01 (6.2.1) | Xác thực & Phân quyền (Auth & RBAC) | DIAG-SM-11 (User & Session) | DIAG-SEQ-13 (Mục 6.3.1 – UC-04) | DIAG-UC-01 |
| MOD-02 (6.2.2) | Nền tảng & Tenant (Platform & Tenant) | DIAG-SM-12 (Tenant Lifecycle) | DIAG-SEQ-05 (Mục 6.3.1 – UC-06) | DIAG-UC-01 |
| MOD-03 (6.2.3) | Tổ chức doanh nghiệp (Organization) | DIAG-SM-13 (Employee & Unit) | DIAG-SEQ-14 (Mục 6.3.2 – UC-08) | DIAG-UC-02 |
| MOD-04 (6.2.4) | Quản lý ngân sách (Budget) | DIAG-SM-14 (Budget Execution) | DIAG-SEQ-06 (Mục 6.3.2 – UC-10) | DIAG-UC-02 |
| MOD-05 (6.2.5) | Quản lý nhà cung cấp (Supplier) | DIAG-SM-10 (BuyerSupplier) | DIAG-SEQ-07 (Mục 6.3.3 – UC-13) | DIAG-UC-03 |
| MOD-06 (6.2.6) | Danh mục Sản phẩm/Dịch vụ (Catalog) | DIAG-SM-15 (CatalogItem) | DIAG-SEQ-15 (Mục 6.3.3 – UC-14) | DIAG-UC-03 |
| MOD-07 (6.2.7) | Yêu cầu mua hàng (Purchase Requisition) | DIAG-SM-01 (PurchaseRequisition) | DIAG-SEQ-01 (Mục 6.3.4 – UC-16) | DIAG-UC-04 |
| MOD-08 (6.2.8) | Kế hoạch mua sắm (Purchase Plan) | DIAG-SM-16 (PurchasePlan) | DIAG-SEQ-16 (Mục 6.3.4 – UC-18) | DIAG-UC-04 |
| MOD-09 (6.2.9) | Quy trình phê duyệt (Approval Workflow) | DIAG-SM-02 (ApprovalRequest) | DIAG-SEQ-08 (Mục 6.3.4 – UC-21) | DIAG-UC-04 |
| MOD-10 (6.2.10) | Yêu cầu báo giá (Sourcing & RFQ) | DIAG-SM-03 (RFQ) | DIAG-SEQ-17 (Mục 6.3.5 – UC-23) | DIAG-UC-05 |
| MOD-11 (6.2.11) | Báo giá NCC (Supplier Quotation) | DIAG-SM-04 (Quotation) | DIAG-SEQ-02 (Mục 6.3.5 – UC-24) | DIAG-UC-05 |

---

<!-- pdf-page: 117 -->
#### [Trang 117 / 687]


| Module (Mục) | Tên chức năng (Capability) | Sơ đồ Trạng thái (Nhúng Mục 6.2) | Sơ đồ Tuần tự (Nhúng Mục 6.3) | Use Case Cluster |
| --- | --- | --- | --- | --- |
| MOD-12 (6.2.12) | Đánh giá & Chọn NCC (Eval & Award) | DIAG-SM-17 (SupplierAward) | DIAG-SEQ-09 (Mục 6.3.5 – UC-26) | DIAG-UC-05 |
| MOD-13 (6.2.13) | Đơn đặt hàng (Purchase Order) | DIAG-SM-05 (PurchaseOrder) | DIAG-SEQ-18 (Mục 6.3.6 – UC-28) | DIAG-UC-06 |
| MOD-14 (6.2.14) | Quản lý hợp đồng (Contract) | DIAG-SM-06 (Contract) | DIAG-SEQ-10 (Mục 6.3.6 – UC-29) | DIAG-UC-06 |
| MOD-15 (6.2.15) | Nhận hàng & QC (Goods Receipt & QC) | DIAG-SM-07 (GoodsReceipt) | DIAG-SEQ-11 (Mục 6.3.6 – UC-31) | DIAG-UC-06 |
| MOD-16 (6.2.16) | Hóa đơn & Đối chiếu 3 bên (Invoice) | DIAG-SM-08 (SupplierInvoice) | DIAG-SEQ-19 (Mục 6.3.6 – UC-33) | DIAG-UC-06 |
| MOD-17 (6.2.17) | Quản lý thanh toán (Payment) | DIAG-SM-09 (Payment) | DIAG-SEQ-03 (Mục 6.3.6 – UC-35) | DIAG-UC-06 |
| MOD-18 (6.2.18) | Tài liệu mua sắm (Document) | DIAG-SM-18 (Document & Scan) | DIAG-SEQ-20 (Mục 6.3.7 – UC-36) | DIAG-UC-07 |
| MOD-19 (6.2.19) | Quản lý thông báo (Notification) | DIAG-SM-19 (Notification & Email) | DIAG-SEQ-21 (Mục 6.3.7 – UC-37) | DIAG-UC-07 |
| MOD-20 (6.2.20) | Hiệu suất & Rủi ro NCC (Performance) | DIAG-SM-20 (Supplier Risk/Eval) | DIAG-SEQ-22 (Mục 6.3.7 – UC-38) | DIAG-UC-07 |
| MOD-21 (6.2.21) | Dashboard & Phân tích (Analytics) | DIAG-SM-21 (Projection/Export) | DIAG-SEQ-23 (Mục 6.3.7 – UC-39) | DIAG-UC-07 |
| MOD-22 (6.2.22) | Trợ lý mua sắm AI (AI Assistant) | DIAG-SM-22 (AI Human-in-the-Loop) | DIAG-SEQ-04 (Mục 6.3.7 – UC-40) | DIAG-UC-07 |
| MOD-23 (6.2.23) | Kiểm toán & Tích hợp (Audit/Admin) | DIAG-SM-23 (Webhook/Integration) | DIAG-SEQ-12 (Mục 6.3.7 – UC-42) | DIAG-UC-07 |

### 6.2.1. Module 1. Quản lý xác thực và phân quyền (Authentication and Authorization)

[MOD-01 | FR-AUTH] Quản lý đăng ký, đăng nhập, xác thực email, bắt buộc MFA (MUST) cho Platform Admin, quản lý phiên JWT/Refresh Token, vai trò RBAC, phân quyền theo phạm vi dữ liệu và cách ly truy cập theo Tenant.

**Bảng 59. Đặc tả yêu cầu chức năng MOD-01 – Quản lý xác thực và phân quyền (Authentication and Authorization)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-AUTH-001 | Đăng ký tài khoản Buyer Admin /Supplier (Account Registration) Hệ thống cho phép đăng ký tài khoản mới cho doanh nghiệp (khi tạo Tenant) hoặc tài khoản Nhà cung cấp tự đăng ký với kiểm tra email hợp lệ và độ mạnh mật khẩu. | Critical | UC-01, UC-05 | BR-003 | API-AUTH-001 | TC-AUTH-001, TC-AUTH-002 |

---

<!-- pdf-page: 118 -->
#### [Trang 118 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-AUTH-002 | Xác thực tài khoản qua email (Account Email Verification) Gửi token xác minh có thời hạn về email đã đăng ký để kích hoạt trạng thái ACTIVE trước khi đăng nhập lần đầu. | High | UC-01 | BR-003 | API-AUTH-002 | TC-AUTH-003 |
| FR-AUTH-003 | Đăng nhập và cấp phát cặp JWT Access/Refresh Token (Login, Mandatory Platform MFA & Token Issuance) Xác thực thông tin đăng nhập (Buyer User, Supplier User, Platform Admin — BẮT BUỘC MFA/TOTP cho Platform Admin trước khi cấp phiên đầy đủ), áp dụng khóa tạm thời khi sai quá ngưỡng, cấp Access Token ngắn hạn và Refresh Token lưu trong user_sessions. | Critical | UC-02 | BR-001, BR-003 | API-AUTH-003 | TC-AUTH-004, TC-AUTH-005, TC-AUTH-010 |
| FR-AUTH-004 | Đăng xuất và quản lý phiên làm việc (Logout & Session Management) Cho phép người dùng xem danh sách phiên thiết bị đang hoạt động, đăng xuất phiên hiện tại hoặc thu hồi từ xa toàn bộ phiên. | High | UC-02 | BR-002 | API-AUTH-004, API-AUTH-005, API-AUTH-010, API-AUTH-011 | TC-AUTH-006 |

---

<!-- pdf-page: 119 -->
#### [Trang 119 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-AUTH-005 | Quên mật khẩu và đặt lại mật khẩu (Forgot & Reset Password) Gửi liên kết đặt lại mật khẩu dùng một lần có thời hạn ngắn qua email; sau khi đặt lại mật khẩu thành công phải vô hiệu hóa toàn bộ phiên cũ. | High | UC-03 | BR-002 | API-AUTH-006, API-AUTH-012 | TC-AUTH-007 |
| FR-AUTH-006 | Đổi mật khẩu (Change Password) Người dùng đang đăng nhập đổi mật khẩu khi nhập đúng mật khẩu hiện tại; tăng auth_version để ép đăng nhập lại các thiết bị khác. | Medium | UC-03 | BR-002 | API-AUTH-007 | TC-AUTH-008 |
| FR-AUTH-007 | Quản lý vai trò, quyền hạn, gán và thu hồi quyền (RBAC Role & Permission Management) Company Admin tạo/sửa vai trò trong Tenant, gán/thu hồi tập quyền Permission cho Role và gán/thu hồi Role cho User (kèm phạm vi phòng ban nếu có), cập nhật auth_version tức thì. | Critical | UC-04 | BR-001, BR-002, BR-005 | API-AUTH-008, API-AUTH-009, API-AUTH-013, API-AUTH-014 | TC-AUTH-009, TC-CONC-017 |
| FR-AUTH-008 | Kiểm soát truy cập theo ngữ cảnh Tenant (Tenant-Scoped Access Control) Bộ lọc bảo mật trích xuất tenant_id từ JWT, xác minh Tenant đang ACTIVE và chặn mọi truy vấn chéo Tenant ngay tại lớp ứng dụng và dữ liệu. | Critical | UC-02, UC-04 | BR-001, BR-002 | API-AUTH-003 | TC-SEC-001, TC-CONC-019 |

---

<!-- pdf-page: 120 -->
#### [Trang 120 / 687]


![Hình 16. Sơ đồ trạng thái Tài khoản Người dùng và Phiên JWT [MOD-01] (User Account & Session State Machine) [DIAG-SM-11]](./assets/DIAG-SM-11_fig016.jpeg)

**Hình 16. Sơ đồ trạng thái Tài khoản Người dùng và Phiên JWT [MOD-01] (User Account & Session State Machine) [DIAG-SM-11]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-01): Trạng thái DIAG-SM-11 (nhúng trực tiếp Mục 6.2.1); Tuần tự DIAG-SEQ-13 (Mục 6.3.1 – UC-04); Use Case DIAG-UC-01 (Mục 6.3.1).

### 6.2.2. Module 2. Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management)

[MOD-02 | FR-PLAT] Quản lý vòng đời Tenant (đăng ký, kích hoạt, tạm ngừng, hủy), gói dịch vụ (Subscription Plan), hạn mức sử dụng (Quota) và cấu hình nền tảng toàn cục.

**Bảng 60. Đặc tả yêu cầu chức năng MOD-02 – Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 121 -->
#### [Trang 121 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PLAT-001 | Đăng ký và quản lý Tenant doanh nghiệp (Tenant Registration & Lifecycle Management) Platform Admin khởi tạo hoặc phê duyệt đăng ký doanh nghiệp mới (Tenant), cấp tài khoản Company Admin đầu tiên và tạo cấu trúc mặc định. | Critical | UC-05 | BR-001, BR-003 | API-PLAT-001, API-PLAT-002 | TC-PLAT-001 |
| FR-PLAT-002 | Kích hoạt và tạm ngừng Tenant (Tenant Activation & Suspension) Platform Admin chuyển trạng thái Tenant (PENDING_ACTIVATION -> ACTIVE -> SUSPENDED /TERMINATED) kèm lý do bắt buộc và đồng bộ xóa cache Redis tức thì. | Critical | UC-06 | BR-002 | API-PLAT-003 | TC-PLAT-002, TC-CONC-019 |
| FR-PLAT-003 | Quản lý gói dịch vụ và thông tin thuê bao (Subscription Plan & Tenant Subscription Management) Quản lý gói dịch vụ (SubscriptionPl an), gán/gia hạn chu kỳ thuê bao (TenantSubscrip tion) cho từng Tenant. | High | UC-05 | BR-004 | API-PLAT-004 | TC-PLAT-003 |
| FR-PLAT-004 | Quản lý giới hạn sử dụng và cấu hình nền tảng (Quota & Platform Settings Management) Thực thi kiểm tra hạn mức số người dùng, dung lượng lưu trữ và token AI hàng tháng của Tenant; quản lý tham số cấu hình toàn cục. | High | UC-06 | BR-004 | API-PLAT-005 | TC-PLAT-004 |

---

<!-- pdf-page: 122 -->
#### [Trang 122 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PLAT-005 | Theo dõi hoạt động và sức khỏe nền tảng (Platform Activity Monitoring) Platform Admin xem thống kê tổng quan các Tenant (trạng thái, tỷ lệ dùng quota, lỗi hệ thống, AI usage) mà không lộ nội dung báo giá/PR mật của Tenant. | Medium | UC-06 | BR-001 | API-PLAT-006 | TC-PLAT-005 |


![Hình 17. Sơ đồ trạng thái Tổ chức Thuê bao Tenant [MOD-02] (Tenant Lifecycle State Machine) [DIAG-SM-12]](./assets/DIAG-SM-12_fig017.jpeg)

**Hình 17. Sơ đồ trạng thái Tổ chức Thuê bao Tenant [MOD-02] (Tenant Lifecycle State Machine) [DIAG-SM-12]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-02): Trạng thái DIAG-SM-12 (nhúng trực tiếp Mục 6.2.2); Tuần tự DIAG-SEQ-05 (Mục 6.3.1 – UC-06); Use Case DIAG-UC-01 (Mục 6.3.1).

### 6.2.3. Module 3. Quản lý tổ chức doanh nghiệp (Organization Management)

[MOD-03 | FR-ORG] Quản lý hồ sơ doanh nghiệp mua hàng (Company), chi nhánh, phòng ban, chức danh, nhân viên, sơ đồ cơ cấu tổ chức và gán nhân sự vào phòng ban phục vụ mua sắm.

---

<!-- pdf-page: 123 -->
#### [Trang 123 / 687]

**Bảng 61. Đặc tả yêu cầu chức năng MOD-03 – Quản lý tổ chức doanh nghiệp (Organization Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-ORG-001 | Quản lý thông tin doanh nghiệp và chi nhánh (Company & Branch Management) Company Admin cập nhật thông tin pháp nhân doanh nghiệp (MST, tiền tệ mặc định, năm tài chính) và quản lý các chi nhánh/địa điểm giao nhận hàng. | High | UC-07 | BR-001 | API-ORG-001, API-ORG-002 | TC-ORG-001 |
| FR-ORG-002 | Quản lý phòng ban và cơ cấu tổ chức phân cấp (Department & Org Tree Management) Tạo/sửa phòng ban dạng cây (parent_departm ent_id), gán trưởng phòng ban (manager_employ ee_id), mã trung tâm chi phí và hiển thị sơ đồ cơ cấu tổ chức. | High | UC-07 | BR-005 | API-ORG-003, API-ORG-006 | TC-ORG-002 |
| FR-ORG-003 | Quản lý nhân viên, chức danh và trạng thái (Employee & Job Title Management) Quản lý hồ sơ nhân viên trong phạm vi phục vụ mua sắm, chức danh, gắn tài khoản User, chuyển phòng ban và cập nhật trạng thái (ACTIVE/ON_LEAVE /INACTIVE). | High | UC-08 | BR-005 | API-ORG-004, API-ORG-005 | TC-ORG-003 |

---

<!-- pdf-page: 124 -->
#### [Trang 124 / 687]


![Hình 18. Sơ đồ trạng thái Nhân sự và Đơn vị Tổ chức [MOD-03] (Employee & Organization Unit State Machine) [DIAG-SM-13]](./assets/DIAG-SM-13_fig018.jpeg)

**Hình 18. Sơ đồ trạng thái Nhân sự và Đơn vị Tổ chức [MOD-03] (Employee & Organization Unit State Machine) [DIAG-SM-13]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-03): Trạng thái DIAG-SM-13 (nhúng trực tiếp Mục 6.2.3); Tuần tự DIAG-SEQ-14 (Mục 6.3.2 – UC-08); Use Case DIAG-UC-02 (Mục 6.3.2).

### 6.2.4. Module 4. Quản lý ngân sách (Budget Management)

[MOD-04 | FR-BUD] Quản lý kỳ ngân sách, phân bổ ngân sách theo phòng ban và danh mục, kiểm tra hạn mức tự động trước cam kết chi, giữ chỗ (Reserve), cam kết (Commit), giải phóng và chống vượt ngân sách đồng thời.

**Bảng 62. Đặc tả yêu cầu chức năng MOD-04 – Quản lý ngân sách (Budget Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-BUD-001 | Quản lý kỳ ngân sách (Budget Period Management) Finance Officer thiết lập kỳ ngân sách (năm/quý/tháng), mở (OPEN) hoặc đóng (CLOSED) kỳ ngân sách. | High | UC-09 | BR-006 | API-BUD-001 | TC-BUD-001 |

---

<!-- pdf-page: 125 -->
#### [Trang 125 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-BUD-002 | Tạo và phân bổ ngân sách theo phòng ban và danh mục (Budget Creation & Allocation) Tạo bản ghi ngân sách theo kỳ, phòng ban và danh mục hàng hóa/dịch vụ; thiết lập chế độ kiểm soát vượt ngân sách (HARD_BLOCK, WARN_ONLY, OVERRIDE_WITH_APPROVAL). | Critical | UC-09 | BR-006 | API-BUD-002 | TC-BUD-002 |
| FR-BUD-003 | Kiểm tra, giữ chỗ và cam kết ngân sách an toàn đồng thời (Budget Validation, Reserve & Commit) Tự động kiểm tra số dư khả dụng khi gửi duyệt PR và khi phát hành PO; dùng Pessimistic Locking (SELECTFOR UPDATE) ghi sổ BudgetTransacti on chống vượt ngân sách đồng thời. | Critical | UC-10 | BR-006, BR-007, BR-008 | API-BUD-003 | TC-BUD-003, TC-CONC-004 |
| FR-BUD-004 | Điều chỉnh ngân sách và theo dõi lịch sử sử dụng (Budget Adjustment & Ledger History) Cho phép bổ sung, giảm trừ hoặc điều chuyển ngân sách giữa các hạng mục có lý do bắt buộc và xem toàn bộ lịch sử biến động RESERVE/COMMI T/RELEASE/CONSUME. | High | UC-10 | BR-006, BR-008 | API-BUD-004 | TC-BUD-004 |

---

<!-- pdf-page: 126 -->
#### [Trang 126 / 687]


![Hình 19. Sơ đồ trạng thái Kỳ và Vòng đời Thực thi Ngân sách [MOD-04] (Budget Period & Execution State Machine) [DIAG-SM-14]](./assets/DIAG-SM-14_fig019.jpeg)

**Hình 19. Sơ đồ trạng thái Kỳ và Vòng đời Thực thi Ngân sách [MOD-04] (Budget Period & Execution State Machine) [DIAG-SM-14]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-04): Trạng thái DIAG-SM-14 (nhúng trực tiếp Mục 6.2.4); Tuần tự DIAG-SEQ-01 (Mục 6.3.4 – UC-16), DIAG-SEQ-06 (Mục 6.3.2 – UC-10); Use Case DIAG-UC-02 (Mục 6.3.2).

### 6.2.5. Module 5. Quản lý nhà cung cấp (Supplier Management)

[MOD-05 | FR-SUP] Quản lý nhà cung cấp tự đăng ký và được mời qua token, hồ sơ pháp lý, xác minh KYB, quan hệ độc lập BuyerSupplier theo từng Buyer, phê duyệt/tạm ngừng và lịch sử giao dịch.

**Bảng 63. Đặc tả yêu cầu chức năng MOD-05 – Quản lý nhà cung cấp (Supplier Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 127 -->
#### [Trang 127 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-SUP-001 | Nhà cung cấp tự đăng ký hồ sơ (Supplier Self-Registration) Nhà cung cấp tự tạo tài khoản trên Supplier Portal, khai báo thông tin pháp lý, người liên hệ, địa chỉ, ngành hàng và tải tài liệu xác minh trước khi được một Buyer phê duyệt. | Critical | UC-11 | BR-009, BR-010 | API-SUP-001 | TC-SUP-001 |
| FR-SUP-002 | Mời nhà cung cấp bằng token định danh (Invitation-based Supplier Registration) Buyer gửi lời mời chứa token duy nhất, thời hạn và phạm vi truy cập; Supplier có thể tạo tài khoản mới hoặc dùng tài khoản đã tồn tại để liên kết đúng hồ sơ Supplier chống trùng. | Critical | UC-12 | BR-009, BR-010 | API-SUP-002, API-SUP-003 | TC-SUP-002, TC-SUP-003 |
| FR-SUP-003 | Quản lý hồ sơ, liên hệ, địa chỉ, chứng chỉ và tài liệu pháp lý NCC (Supplier Profile & Legal Docs) Supplier cập nhật thông tin doanh nghiệp, đầu mối liên hệ, địa chỉ kho/trụ sở, chứng chỉ năng lực và theo dõi hạn hiệu lực tài liệu pháp lý. | High | UC-11 | BR-009, BR-030 | API-SUP-004 | TC-SUP-004 |

---

<!-- pdf-page: 128 -->
#### [Trang 128 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-SUP-004 | Xác minh, phê duyệt và quản lý quan hệ BuyerSupplier độc lập (Verification & Independent Relationship Management) Platform/Buyer thẩm định hồ sơ (SupplierVerifi cation); từng Buyer quản lý độc lập trạng thái BuyerSupplier (PENDING_APPROVAL, APPROVED, SUSPENDED, BLACKLISTED), không ảnh hưởng các Buyer khác. | Critical | UC-13 | BR-009, BR-011, BR-012 | API-SUP-005, API-SUP-006 | TC-SUP-005, TC-CONC-020 |
| FR-SUP-005 | Xem lịch sử giao dịch và đánh giá nhà cung cấp theo Buyer (Buyer-Scoped Supplier History) Buyer xem lịch sử RFQ, báo giá, PO, hợp đồng, hóa đơn và đánh giá của Supplier trong đúng phạm vi Tenant của mình. | Medium | UC-13 | BR-001, BR-012 | API-SUP-007 | TC-SUP-006 |

---

<!-- pdf-page: 129 -->
#### [Trang 129 / 687]


![Hình 20. Sơ đồ trạng thái Quan hệ Buyer – Supplier [MOD-05] (BuyerSupplier State Machine) [DIAG-SM-10]](./assets/DIAG-SM-10_fig020.jpeg)

**Hình 20. Sơ đồ trạng thái Quan hệ Buyer – Supplier [MOD-05] (BuyerSupplier State Machine) [DIAG-SM-10]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-05): Trạng thái DIAG-SM-10 (nhúng trực tiếp Mục 6.2.5); Tuần tự DIAG-SEQ-07 (Mục 6.3.3 – UC-13); Use Case DIAG-UC-03 (Mục 6.3.3); Quy trình DIAG-BPMN-02, DIAG-BPMN-03 (Chương 3).

### 6.2.6. Module 6. Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog)

[MOD-06 | FR-CAT] Quản lý danh mục sản phẩm/dịch vụ chuẩn dùng chung và nội bộ Tenant, đơn vị tính, thuộc tính kỹ thuật, mã SKU và liên kết sản phẩm với nhà cung cấp.

**Bảng 64. Đặc tả yêu cầu chức năng MOD-06 – Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-CAT-001 | Quản lý danh mục sản phẩm và dịch vụ dùng chung và nội bộ (Shared & Internal Catalog Management) Platform Admin quản lý danh mục chuẩn dùng chung (tenant_id IS NULL); Company Admin /Procurement Manager quản lý danh mục sản phẩm/dịch vụ nội bộ Tenant (tenant_id riêng). | High | UC-14 | BR-013 | API-CAT-001, API-CAT-002 | TC-CAT-001 |

---

<!-- pdf-page: 130 -->
#### [Trang 130 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-CAT-002 | Quản lý đơn vị tính, mã SKU và thuộc tính sản phẩm/dịch vụ (UOM, SKU & Attributes Management) Quản lý đơn vị tính (ProductUnit), mã sản phẩm/dịch vụ và các cặp thuộc tính kỹ thuật (ItemAttributeValue). | Medium | UC-14 | BR-013 | API-CAT-003 | TC-CAT-002 |
| FR-CAT-003 | Liên kết nhà cung cấp với sản phẩm và tra cứu Catalog (Supplier-Catalog Mapping & Search) Liên kết Supplier với CatalogItem kèm mã hàng NCC, đơn giá tham chiếu và thời gian giao hàng dự kiến để hỗ trợ lập PR và tìm nguồn cung nhanh. | Medium | UC-14 | BR-011, BR-013 | API-CAT-004 | TC-CAT-003 |

---

<!-- pdf-page: 131 -->
#### [Trang 131 / 687]


![Hình 21. Sơ đồ trạng thái Danh mục Sản phẩm và Dịch vụ [MOD-06] (Product & Service Catalog State Machine) [DIAG-SM-15]](./assets/DIAG-SM-15_fig021.jpeg)

**Hình 21. Sơ đồ trạng thái Danh mục Sản phẩm và Dịch vụ [MOD-06] (Product & Service Catalog State Machine) [DIAG-SM-15]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-06): Trạng thái DIAG-SM-15 (nhúng trực tiếp Mục 6.2.6); Tuần tự DIAG-SEQ-15 (Mục 6.3.3 – UC-14); Use Case DIAG-UC-03 (Mục 6.3.3).

### 6.2.7. Module 7. Quản lý yêu cầu mua hàng (Purchase Requisition Management)

[MOD-07 | FR-PR] Khởi tạo, chỉnh sửa, sao chép, đính kèm tài liệu, kiểm tra ngân sách, gửi phê duyệt, theo dõi trạng thái và tách một PR thành nhiều nhu cầu mua sắm / RFQ / PO.

**Bảng 65. Đặc tả yêu cầu chức năng MOD-07 – Quản lý yêu cầu mua hàng (Purchase Requisition Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 132 -->
#### [Trang 132 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PR-001 | Tạo, sửa, sao chép và hủy Yêu cầu mua hàng (Create, Edit, Clone & Cancel PR) Requester tạo PR nhiều mặt hàng (từ Catalog hoặc nhập tự do), đính kèm tài liệu, sao chép từ PR cũ, chỉnh sửa khi còn ở DRAFT/RETURNED_FOR_REVISION hoặc hủy theo điều kiện. | Critical | UC-15 | BR-014, BR-015, BR-016 | API-PR-001, API-PR-002, API-PR-006 | TC-PR-001, TC-PR-002 |
| FR-PR-002 | Gửi phê duyệt PR kèm kiểm tra ngân sách tự động (Submit PR with Budget Check) Khi Requester gửi duyệt PR, hệ thống xác thực tối thiểu 1 mặt hàng, kiểm tra & giữ chỗ ngân sách nguyên tử, khởi tạo ApprovalRequest và khóa sửa PR. | Critical | UC-16 | BR-006, BR-007, BR-016 | API-PR-003 | TC-PR-003, TC-CONC-001, TC-CONC-004 |
| FR-PR-003 | Theo dõi trạng thái và lịch sử PR (PR Status Tracking & History) Hiển thị tiến độ phê duyệt, ngân sách đã giữ chỗ, tỷ lệ đã phân bổ sang RFQ/PO và toàn bộ lịch sử thay đổi của PR. | High | UC-15 | BR-005 | API-PR-004 | TC-PR-004 |
| FR-PR-004 | Tách một PR thành nhiều nhu cầu mua sắm /RFQ / PO (Split PR Allocation) Procurement Officer phân chia các mặt hàng hoặc số lượng của một PR đã duyệt vào nhiều RFQ khác nhau hoặc kết hợp với PO mua trực tiếp, kiểm soát chống phân bổ vượt requested_qty. | Critical | UC-17 | BR-014 | API-PR-005 | TC-PR-005, TC-CONC-005 |

---

<!-- pdf-page: 133 -->
#### [Trang 133 / 687]


![Hình 22. Sơ đồ trạng thái Yêu cầu mua hàng [MOD-07] (Purchase Requisition State Machine) [DIAG-SM-01]](./assets/DIAG-SM-01_fig022.jpeg)

**Hình 22. Sơ đồ trạng thái Yêu cầu mua hàng [MOD-07] (Purchase Requisition State Machine) [DIAG-SM-01]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-07): Trạng thái DIAG-SM-01 (nhúng trực tiếp Mục 6.2.7); Tuần tự DIAG-SEQ-01 (Mục 6.3.4 – UC-16); Use Case DIAG-UC-04 (Mục 6.3.4); Quy trình DIAG-BPMN-04 (Chương 3).

### 6.2.8. Module 8. Quản lý kế hoạch mua sắm (Purchase Planning)

[MOD-08 | FR-PLAN] Lập kế hoạch mua sắm định kỳ, gom nhóm nhu cầu từ nhiều PR đã duyệt, dự kiến ngân sách, lập lịch tìm nguồn cung và theo dõi tiến độ thực hiện kế hoạch.

**Bảng 66. Đặc tả yêu cầu chức năng MOD-08 – Quản lý kế hoạch mua sắm (Purchase Planning)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PLAN-001 | Lập kế hoạch mua sắm và gom nhóm nhu cầu từ PR (Purchase Plan Creation & Demand Consolidation) Procurement Officer/Manager tạo kế hoạch mua sắm theo kỳ ngân sách, tổng hợp nhiều dòng PR đã duyệt cùng nhóm danh mục và lập lịch tìm nguồn cung. | High | UC-18 | BR-014 | API-PLAN-001, API-PLAN-002 | TC-PLAN-001 |

---

<!-- pdf-page: 134 -->
#### [Trang 134 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PLAN-002 | Dự kiến ngân sách, phê duyệt và theo dõi tiến độ kế hoạch (Plan Budget & Progress Tracking) Tính tổng dự toán kế hoạch đối chiếu ngân sách kỳ, trình phê duyệt kế hoạch và theo dõi tỷ lệ hoàn thành tìm nguồn cung từ kế hoạch sang RFQ/PO. | Medium | UC-18 | BR-006, BR-017 | API-PLAN-003 | TC-PLAN-002 |

---

<!-- pdf-page: 135 -->
#### [Trang 135 / 687]


![Hình 23. Sơ đồ trạng thái Kế hoạch Mua sắm [MOD-08] (Purchase Plan State Machine) [DIAG-SM-16]](./assets/DIAG-SM-16_fig023.jpeg)

**Hình 23. Sơ đồ trạng thái Kế hoạch Mua sắm [MOD-08] (Purchase Plan State Machine) [DIAG-SM-16]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-08): Trạng thái DIAG-SM-16 (nhúng trực tiếp Mục 6.2.8); Tuần tự DIAG-SEQ-16 (Mục 6.3.4 – UC-18); Use Case DIAG-UC-04 (Mục 6.3.4).

### 6.2.9. Module 9. Quản lý quy trình phê duyệt (Approval Workflow Management)

[MOD-09 | FR-APR] Động cơ phê duyệt đa cấp có phiên bản (workflow versioning), điều kiện rẽ nhánh, phê duyệt tuần tự/song song (ALL/ANY), ủy quyền, thay thế, thu hồi, yêu cầu chỉnh sửa và chống tự phê duyệt.

**Bảng 67. Đặc tả yêu cầu chức năng MOD-09 – Quản lý quy trình phê duyệt (Approval Workflow Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 136 -->
#### [Trang 136 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-APR-001 | Cấu hình và quản lý phiên bản quy trình phê duyệt (Approval Workflow & Version Configuration) Company Admin thiết kế quy trình phê duyệt nhiều cấp theo điều kiện (giá trị, phòng ban, loại mua sắm khẩn cấp/trực tiếp), hỗ trợ tuần tự và song song (ALL/ANY_ONE), phát hành phiên bản bất biến. | Critical | UC-19 | BR-017, BR-018 | API-APR-001, API-APR-002 | TC-APR-001 |
| FR-APR-002 | Thực hiện phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi (Execute Approval Decision & Withdraw) Approver thực hiện phê duyệt/từ chối/trả về chỉnh sửa kèm nhận xét; người gửi có thể thu hồi trước khi bước cuối hoàn tất; xử lý đồng thời bước ANY_ONE/ALL_PARALLEL an toàn. | Critical | UC-20 | BR-016, BR-018 | API-APR-003, API-APR-004 | TC-APR-002, TC-CONC-002, TC-CONC-003 |
| FR-APR-003 | Ủy quyền, thay thế người phê duyệt và chống tự phê duyệt (Delegation, Reassignment & Anti-Self-Approval) Hỗ trợ thiết lập ủy quyền có thời hạn (ApprovalDelega tion), thay thế người duyệt khi vắng đột xuất, ghi đầy đủ lịch sử và chặn tuyệt đối người tạo tự phê duyệt cho chính mình. | Critical | UC-21 | BR-018, BR-019 | API-APR-005, API-APR-006 | TC-APR-003, TC-SEC-004 |

---

<!-- pdf-page: 137 -->
#### [Trang 137 / 687]


![Hình 24. Sơ đồ trạng thái Yêu cầu phê duyệt [MOD-09] (Approval Request State Machine) [DIAG-SM-02]](./assets/DIAG-SM-02_fig024.jpeg)

**Hình 24. Sơ đồ trạng thái Yêu cầu phê duyệt [MOD-09] (Approval Request State Machine) [DIAG-SM-02]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-09): Trạng thái DIAG-SM-02 (nhúng trực tiếp Mục 6.2.9); Tuần tự DIAG-SEQ-08 (Mục 6.3.4 – UC-21); Use Case DIAG-UC-04 (Mục 6.3.4); Quy trình DIAG-BPMN-05 (Chương 3).

### 6.2.10. Module 10. Quản lý yêu cầu báo giá (RFQ Management)

[MOD-10 | FR-RFQ] Tạo và phát hành RFQ cho nhiều nhà cung cấp hợp lệ từ PR/Plan, quản lý phiên bản phụ lục, gia hạn/đóng/hủy RFQ và trao đổi làm rõ yêu cầu kỹ thuật (Clarification).

**Bảng 68. Đặc tả yêu cầu chức năng MOD-10 – Quản lý yêu cầu báo giá (RFQ Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-RFQ-001 | Tạo và phát hành RFQ cho nhiều nhà cung cấp hợp lệ (Create & Publish Multi-Supplier RFQ) Procurement Officer tạo RFQ từ một/nhiều PR đã duyệt hoặc Kế hoạch mua sắm, chọn các BuyerSupplier ở trạng thái APPROVED, đặt hạn chót nộp và phát hành RFQ. | Critical | UC-22 | BR-011, BR-014, BR-020 | API-RFQ-001, API-RFQ-002 | TC-RFQ-001 |

---

<!-- pdf-page: 138 -->
#### [Trang 138 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-RFQ-002 | Quản lý phiên bản, gia hạn, đóng và hủy RFQ (RFQ Versioning, Extension, Closure & Cancellation) Cho phép gia hạn thời hạn nộp hoặc phát hành phụ lục làm tăng RFQVersion, đóng nhận báo giá đúng hạn hoặc hủy RFQ có lý do và giải phóng lượng PR liên kết. | High | UC-23 | BR-020 | API-RFQ-003, API-RFQ-004 | TC-RFQ-002, TC-RFQ-003 |
| FR-RFQ-003 | Làm rõ yêu cầu và theo dõi phản hồi RFQ (RFQ Clarification Q&A & Response Tracking) Supplier được mời đặt câu hỏi làm rõ; Buyer trả lời riêng tư hoặc công bố chung cho toàn bộ danh sách NCC được mời; theo dõi trạng thái đã xem/từ chối/đã báo giá. | Medium | UC-23 | BR-012, BR-020 | API-RFQ-005 | TC-RFQ-004 |

---

<!-- pdf-page: 139 -->
#### [Trang 139 / 687]


![Hình 25. Sơ đồ trạng thái Yêu cầu báo giá [MOD-10] (RFQ State Machine) [DIAG-SM-03]](./assets/DIAG-SM-03_fig025.jpeg)

**Hình 25. Sơ đồ trạng thái Yêu cầu báo giá [MOD-10] (RFQ State Machine) [DIAG-SM-03]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-10): Trạng thái DIAG-SM-03 (nhúng trực tiếp Mục 6.2.10); Tuần tự DIAG-SEQ-17 (Mục 6.3.5 – UC-23); Use Case DIAG-UC-05 (Mục 6.3.5); Quy trình DIAG-BPMN-06 (Chương 3).

### 6.2.11. Module 11. Quản lý báo giá (Quotation Management)

[MOD-11 | FR-QUO] Cổng nhà cung cấp tiếp nhận RFQ, lập báo giá đầy đủ hoặc một phần theo quy định, quản lý đơn giá/thuế/chiết khấu/giao hàng/thanh toán, đa phiên bản trước hạn và rút báo giá có điều kiện.

**Bảng 69. Đặc tả yêu cầu chức năng MOD-11 – Quản lý báo giá (Quotation Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 140 -->
#### [Trang 140 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-QUO-001 | Tiếp nhận RFQ và lập báo giá nhiều mặt hàng/một phần (Receive RFQ & Create Quotation) Supplier được mời xem thông số RFQ, lập báo giá đầy đủ hoặc một phần mặt hàng (nếu RFQ cho phép) với đơn giá, thuế, chiết khấu, thời gian giao hàng, điều kiện thanh toán và tệp đính kèm. | Critical | UC-24 | BR-012, BR-021 | API-QUO-001 | TC-QUO-001, TC-SEC-002 |
| FR-QUO-002 | Gửi báo giá, cập nhật phiên bản và rút báo giá trước hạn (Submit, Revise & Withdraw Quotation) Supplier gửi báo giá chính thức, nộp phiên bản mới trước hạn chót (tạo QuotationVersio n kế tiếp) hoặc rút báo giá khi RFQ chưa đóng/chưa mở đánh giá. | Critical | UC-24 | BR-021 | API-QUO-002, API-QUO-003 | TC-QUO-002, TC-CONC-006 |
| FR-QUO-003 | Theo dõi và xem báo giá cách ly bảo mật (Isolated Quotation Viewing) Supplier chỉ xem các báo giá và lịch sử phiên bản của chính mình; Buyer chỉ xem báo giá hợp lệ trong phạm vi RFQ thuộc Tenant của mình. | Critical | UC-25 | BR-001, BR-012 | API-QUO-004 | TC-SEC-002 |

---

<!-- pdf-page: 141 -->
#### [Trang 141 / 687]


![Hình 26. Sơ đồ trạng thái Báo giá [MOD-11] (Quotation State Machine) [DIAG-SM-04]](./assets/DIAG-SM-04_fig026.jpeg)

**Hình 26. Sơ đồ trạng thái Báo giá [MOD-11] (Quotation State Machine) [DIAG-SM-04]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-11): Trạng thái DIAG-SM-04 (nhúng trực tiếp Mục 6.2.11); Tuần tự DIAG-SEQ-02 (Mục 6.3.5 – UC-24); Use Case DIAG-UC-05 (Mục 6.3.5); Quy trình DIAG-BPMN-06 (Chương 3).

### 6.2.12. Module 12. Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection)

[MOD-12 | FR-EVAL] So sánh ma trận báo giá theo tiêu chí có trọng số (giá, chất lượng, tiến độ, điều khoản thanh toán, lịch sử), chấm điểm, chia khối lượng cho nhiều nhà cung cấp (Split Award) và phê duyệt trao thầu.

**Bảng 70. Đặc tả yêu cầu chức năng MOD-12 – Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 142 -->
#### [Trang 142 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-EVAL-001 | So sánh báo giá và thiết lập tiêu chí trọng số (Quotation Comparison & Weighted Criteria) Hiển thị ma trận so sánh báo giá từ nhiều Supplier theo từng mặt hàng (đơn giá, tổng tiền, giao hàng, thanh toán, hiệu suất lịch sử NCC) và cấu hình bộ tiêu chí có trọng số tổng 100%. | High | UC-25 | BR-022 | API-EVAL-001, API-EVAL-004 | TC-EVAL-001 |
| FR-EVAL-002 | Chấm điểm báo giá theo tiêu chí đa chiều (Multi-Criteria Quotation Scoring) Cán bộ mua sắm/chuyên môn chấm điểm từng phiên bản báo giá theo giá, chất lượng, thời gian giao hàng, điều kiện thanh toán và lịch sử NCC; tự tính điểm quy đổi trọng số. | High | UC-25 | BR-022 | API-EVAL-002 | TC-EVAL-002, TC-CONC-007 |
| FR-EVAL-003 | Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award (Supplier Award, Split Award & Approval) Đề xuất trao thầu toàn phần hoặc chia khối lượng cho nhiều NCC (Split Award), bắt buộc ghi lý do lựa chọn và trình phê duyệt kết quả trao thầu qua Approval Workflow. | Critical | UC-26 | BR-022 | API-EVAL-003, API-APR-003 | TC-EVAL-003, TC-CONC-008 |

---

<!-- pdf-page: 143 -->
#### [Trang 143 / 687]


![Hình 27. Sơ đồ trạng thái Đánh giá và Lựa chọn Nhà cung cấp [MOD-12] (Supplier Award State Machine) [DIAG-SM-17]](./assets/DIAG-SM-17_fig027.jpeg)

**Hình 27. Sơ đồ trạng thái Đánh giá và Lựa chọn Nhà cung cấp [MOD-12] (Supplier Award State Machine) [DIAG-SM-17]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-12): Trạng thái DIAG-SM-17 (nhúng trực tiếp Mục 6.2.12); Tuần tự DIAG-SEQ-09 (Mục 6.3.5 – UC-26); Use Case DIAG-UC-05 (Mục 6.3.5); Quy trình DIAG-BPMN-07 (Chương 3).

### 6.2.13. Module 13. Quản lý đơn đặt hàng (Purchase Order Management)

[MOD-13 | FR-PO] Tạo PO từ kết quả trao thầu hoặc mua sắm trực tiếp/khẩn cấp hợp lệ, quản lý dòng PO, phát hành cho Supplier xác nhận, quản lý phiên bản chỉnh sửa (Revision) và theo dõi tiến độ giao nhận.

**Bảng 71. Đặc tả yêu cầu chức năng MOD-13 – Quản lý đơn đặt hàng (Purchase Order Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 144 -->
#### [Trang 144 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PO-001 | Tạo PO từ kết quả lựa chọn hoặc mua sắm trực tiếp/khẩn cấp (Create PO from Award or Direct/Emergency ) Tạo đơn đặt hàng từ SupplierAward đã duyệt (chống tạo vượt lượng trao thầu), từ Hợp đồng khung hiệu lực hoặc từ PR mua sắm trực tiếp/khẩn cấp hợp lệ. | Critical | UC-27 | BR-011, BR-015, BR-023 | API-PO-001 | TC-PO-001, TC-CONC-009 |
| FR-PO-002 | Quản lý dòng PO, phê duyệt và phát hành PO (PO Item Management, Approval & Issuance) Quản lý mặt hàng PO, trình phê duyệt PO theo hạn mức, thực hiện bút toán COMMIT ngân sách và phát hành PO tới Supplier qua Supplier Portal & Email. | Critical | UC-27 | BR-006, BR-024 | API-PO-002 | TC-PO-002 |
| FR-PO-003 | Xác nhận PO bởi nhà cung cấp (Supplier PO Acknowledgemen t) Supplier xem PO được phát hành cho mình, xác nhận tiếp nhận đơn hàng đúng current_revisio n_number hoặc gửi phản hồi cần điều chỉnh. | High | UC-28 | BR-012, BR-024 | API-PO-003 | TC-PO-003, TC-CONC-010 |

---

<!-- pdf-page: 145 -->
#### [Trang 145 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PO-004 | Sửa đổi phiên bản, hủy PO và theo dõi tiến độ giao hàng (PO Revision, Cancellation & Delivery Tracking) Cho phép sửa PO phát sinh PurchaseOrderRevision mới (yêu cầu duyệt lại và NCC xác nhận lại), hủy PO khi chưa có GR/Invoice và theo dõi lũy kế giao nhận/hóa đơn. | High | UC-28 | BR-008, BR-024 | API-PO-004, API-PO-005 | TC-PO-004, TC-CONC-010 |

---

<!-- pdf-page: 146 -->
#### [Trang 146 / 687]


![Hình 28. Sơ đồ trạng thái Đơn đặt hàng [MOD-13] (Purchase Order State Machine) [DIAG-SM-05]](./assets/DIAG-SM-05_fig028.jpeg)

**Hình 28. Sơ đồ trạng thái Đơn đặt hàng [MOD-13] (Purchase Order State Machine) [DIAG-SM-05]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-13): Trạng thái DIAG-SM-05 (nhúng trực tiếp Mục 6.2.13); Tuần tự DIAG-SEQ-18 (Mục 6.3.6 – UC-28); Use Case DIAG-UC-06 (Mục 6.3.6); Quy trình DIAG-BPMN-08 (Chương 3).

### 6.2.14. Module 14. Quản lý hợp đồng (Contract Management)

[MOD-14 | FR-CON] Khởi tạo và quản lý hợp đồng khung/hợp đồng mua sắm trước hoặc sau PO, kiểm soát giá trị trần, thời hạn hiệu lực, điều khoản, phiên bản, gia hạn, chấm dứt và cảnh báo hết hạn.

**Bảng 72. Đặc tả yêu cầu chức năng MOD-14 – Quản lý hợp đồng (Contract Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 147 -->
#### [Trang 147 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-CON-001 | Tạo và quản lý hợp đồng gắn Supplier và PO (Contract Creation & Linking) Tạo hợp đồng khung (trước PO) hoặc hợp đồng gắn PO, thiết lập giá trị trần (max_value_amount), thời hạn hiệu lực, điều khoản và tài liệu hợp đồng đính kèm. | High | UC-29 | BR-011, BR-023 | API-CON-001, API-CON-002 | TC-CON-001 |
| FR-CON-002 | Quản lý phiên bản, gia hạn, chấm dứt và cảnh báo hết hạn hợp đồng (Contract Versioning, Renewal & Expiry Alerts) Quản lý phụ lục sửa đổi theo ContractVersion, thực hiện gia hạn, chấm dứt hợp đồng có lý do, kiểm soát không cho PO mới vượt trần/hết hạn và tự động nhắc hạn sắp hết hiệu lực. | High | UC-29 | BR-023 | API-CON-003, API-CON-004, API-CON-005 | TC-CON-002 |

---

<!-- pdf-page: 148 -->
#### [Trang 148 / 687]


![Hình 29. Sơ đồ trạng thái Hợp đồng [MOD-14] (Contract State Machine) [DIAG-SM-06]](./assets/DIAG-SM-06_fig029.jpeg)

**Hình 29. Sơ đồ trạng thái Hợp đồng [MOD-14] (Contract State Machine) [DIAG-SM-06]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-14): Trạng thái DIAG-SM-06 (nhúng trực tiếp Mục 6.2.14); Tuần tự DIAG-SEQ-10 (Mục 6.3.6 – UC-29); Use Case DIAG-UC-06 (Mục 6.3.6).

### 6.2.15. Module 15. Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection)

[MOD-15 | FR-GR] Ghi nhận phiếu nhập/nhận hàng từng phần hoặc nhiều đợt theo PO, kiểm tra chất lượng (QC), ghi nhận hàng lỗi/từ chối, chống nhận vượt số lượng đặt và lập phiếu trả hàng (Purchase Return).

**Bảng 73. Đặc tả yêu cầu chức năng MOD-15 – Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-GR-001 | Lập phiếu nhận hàng một phần hoặc nhiều đợt (Partial & Multi-Delivery Goods Receipt) Warehouse Staff ghi nhận phiếu nhận hàng cho một PO (một phần hoặc nhiều lần), áp dụng khóa bi quan trên dòng PO để chặn nhận vượt số lượng đặt. | Critical | UC-30 | BR-025 | API-GR-001 | TC-GR-001, TC-CONC-011, TC-CONC-012 |

---

<!-- pdf-page: 149 -->
#### [Trang 149 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-GR-002 | Kiểm tra chất lượng, ghi nhận hàng lỗi và xác nhận nhận hàng (Quality Inspection & GR Confirmation) Thực hiện biên bản QC cho từng dòng phiếu nhận, ghi nhận số lượng đạt (passed_qty) và lỗi (failed_qty) kèm mã lỗi thỏa mãn bất biến passed_qty + failed_qty = inspected_qty (CHK_QC_SUM_QTY) ; chỉ cộng accepted_qty vào PO khi xác nhận GR. | Critical | UC-31 | BR-026 | API-GR-002, API-GR-003 | TC-GR-002, TC-GR-004 |
| FR-GR-003 | Lập phiếu trả hàng và xử lý hàng từ chối (Purchase Return Processing) Tạo phiếu trả hàng (PurchaseReturn) tối đa bằng số lượng rejected_qty, ghi nhận phương án đổi bù hàng/ghi có và cập nhật lịch sử chất lượng nhà cung cấp. | High | UC-31 | BR-026 | API-GR-004 | TC-GR-003 |

---

<!-- pdf-page: 150 -->
#### [Trang 150 / 687]


![Hình 30. Sơ đồ trạng thái Phiếu nhận hàng [MOD-15] (Goods Receipt State Machine) [DIAG-SM-07]](./assets/DIAG-SM-07_fig030.jpeg)

**Hình 30. Sơ đồ trạng thái Phiếu nhận hàng [MOD-15] (Goods Receipt State Machine) [DIAG-SM-07]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-15): Trạng thái DIAG-SM-07 (nhúng trực tiếp Mục 6.2.15); Tuần tự DIAG-SEQ-11 (Mục 6.3.6 – UC-31); Use Case DIAG-UC-06 (Mục 6.3.6); Quy trình DIAG-BPMN-09 (Chương 3).

### 6.2.16. Module 16. Quản lý hóa đơn (Invoice Management)

[MOD-16 | FR-INV] Tiếp nhận hóa đơn từ Supplier hoặc Buyer, hỗ trợ OCR trích xuất dữ liệu, kiểm tra trùng hóa đơn, thực hiện đối chiếu ba bên (PO – Goods Receipt – Invoice), xử lý sai lệch và phê duyệt hóa đơn.

**Bảng 74. Đặc tả yêu cầu chức năng MOD-16 – Quản lý hóa đơn (Invoice Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 151 -->
#### [Trang 151 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-INV-001 | Tiếp nhận hóa đơn, tải tài liệu và trích xuất OCR (Invoice Intake & OCR Extraction) Supplier hoặc Finance Officer tạo hóa đơn gắn với PO, tải tệp hóa đơn PDF/ảnh/XML; hỗ trợ gọi AI/OCR trích xuất cấu trúc các trường và dòng hàng hóa đơn để đối chiếu trước khi lưu. | Critical | UC-32 | BR-027, BR-030 | API-INV-001, API-INV-002 | TC-INV-001, TC-AI-002 |
| FR-INV-002 | Kiểm tra trùng hóa đơn và thực hiện đối chiếu ba bên (Duplicate Detection & Three-way Matching) Chặn hóa đơn trùng theo (tenant_id, supplier_id, invoice_number); tự động đối chiếu số lượng, đơn giá, thuế giữa PO Item, GR Accepted Qty và Invoice Item; đồng bộ kết quả InvoiceMatching .matching_status (MATCHED/VARIANC E_DETECTED) sang SupplierInvoice .status (MATCHED/DISCREP ANCY_HOLD). | Critical | UC-33 | BR-027 | API-INV-003 | TC-INV-002, TC-INV-003, TC-INV-005 |

---

<!-- pdf-page: 152 -->
#### [Trang 152 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-INV-003 | Xử lý sai lệch đối chiếu và phê duyệt hóa đơn (Discrepancy Resolution & Invoice Approval) Đưa hóa đơn có sai lệch (VARIANCE_DETECTED) vào trạng thái DISCREPANCY_HOLD, cho phép giải trình/chấp nhận ngoại lệ (OVERRIDDEN -> MATCHED) hoặc từ chối (REJECTED) hoặc đối chiếu lại khi bổ sung GR và trình phê duyệt thanh toán. | High | UC-33 | BR-027 | API-INV-004, API-INV-005 | TC-INV-004, TC-INV-005, TC-CONC-013 |

---

<!-- pdf-page: 153 -->
#### [Trang 153 / 687]


![Hình 31. Sơ đồ trạng thái Hóa đơn nhà cung cấp [MOD-16] (Supplier Invoice State Machine) [DIAG-SM-08]](./assets/DIAG-SM-08_fig031.jpeg)

**Hình 31. Sơ đồ trạng thái Hóa đơn nhà cung cấp [MOD-16] (Supplier Invoice State Machine) [DIAG-SM-08]**

Bảng dưới đây chuẩn hóa ánh xạ 1-1 giữa trạng thái quy trình của Hóa đơn (SupplierInvoice.status theo SM-08) và kết luận đối chiếu ba bên (InvoiceMatching.matching_status trên ENT-073), bảo đảm mọi API và báo cáo phân biệt rạch ròi hai lớp trạng thái:

**Bảng 75. Bảng ánh xạ đồng bộ trạng thái Hóa đơn (SM-08) và Kết quả Đối chiếu ba bên (ENT-073 Matching Status Mapping)**


| Bước nghiệp vụ / API | InvoiceMatching.matching_status (ENT-073) | SupplierInvoice.status (SM-08) | Quy tắc chuyển tiếp & Ý nghĩa kiểm soát |
| --- | --- | --- | --- |
| Khởi tạo đối chiếu (API-INV-003) | PENDING | MATCHING_PENDING | Bắt đầu phiên đối chiếu 3 bên mới; khóa thanh toán hóa đơn. |
| Đối chiếu khớp trong dung sai (API-INV-003) | MATCHED | MATCHED | Mọi dòng hàng khớp PO & GR CONFIRMED; sẵn sàng gửi phê duyệt chi (API-INV-005). |
| Phát hiện sai lệch vượt dung sai (API-INV-003) | VARIANCE_DETECTED | DISCREPANCY_HOLD | Ghi chi tiết chênh lệch lượng/giá; chặn tuyệt đối lập Đề nghị thanh toán (PaymentRequest). |

---

<!-- pdf-page: 154 -->
#### [Trang 154 / 687]


| Bước nghiệp vụ / API | InvoiceMatching.matching_status (ENT-073) | SupplierInvoice.status (SM-08) | Quy tắc chuyển tiếp & Ý nghĩa kiểm soát |
| --- | --- | --- | --- |
| Đối chiếu lại sau bổ sung GR (API-INV-003) | MATCHED (bản ghi mới) | MATCHED (hoặc giữ DISCREPANCY_HOLD) | Cho phép chạy lại đối chiếu từ DISCREPANCY_HOLD; bản ghi InvoiceMatching trước được lưu lịch sử bất biến. |
| Chấp nhận ngoại lệ (API-INV-004 OVERRIDE_MATCH) | OVERRIDDEN | MATCHED | Bắt buộc resolutionNote & ghi resolved_by; mở khóa để trình phê duyệt thanh toán. |
| Từ chối hóa đơn sai lệch (API-INV-004 REJECT) | REJECTED | REJECTED | Kết thúc vòng đời hóa đơn sai lệch; thông báo NCC phát hành hóa đơn điều chỉnh. |

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-16): Trạng thái DIAG-SM-08 (nhúng trực tiếp Mục 6.2.16); Tuần tự DIAG-SEQ-03 (Mục 6.3.6 – UC-35), DIAG-SEQ-19 (Mục 6.3.6 – UC-33); Use Case DIAG-UC-06 (Mục 6.3.6); Quy trình DIAG-BPMN-10 (Chương 3).

### 6.2.17. Module 17. Quản lý thanh toán (Payment Management)

[MOD-17 | FR-PAY] Tạo yêu cầu thanh toán từ hóa đơn đã duyệt, kiểm tra chứng từ, phê duyệt chi, thanh toán một phần hoặc nhiều đợt, phân bổ thanh toán, chống thanh toán trùng qua Idempotency và đối soát giao dịch.

**Bảng 76. Đặc tả yêu cầu chức năng MOD-17 – Quản lý thanh toán (Payment Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PAY-001 | Tạo yêu cầu thanh toán và kiểm tra chứng từ (Payment Request & Document Verification) Finance Officer lập PaymentRequest từ các hóa đơn đã APPROVED, tự động kiểm tra đủ chứng từ PO/GR/Invoice và trình phê duyệt chi. | Critical | UC-34 | BR-028 | API-PAY-001 | TC-PAY-001 |

---

<!-- pdf-page: 155 -->
#### [Trang 155 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PAY-002 | Thanh toán một phần/nhiều đợt, phân bổ và chống thanh toán trùng (Partial/Installme nt Payment & Idempotency) Thực hiện giải ngân một phần hoặc nhiều đợt với Idempotency-Key bắt buộc, khóa bi quan trên hóa đơn chống vượt dư nợ, phân bổ chi tiết (PaymentAllocat ion) và ghi sổ ngân sách CONSUME. | Critical | UC-34 | BR-007, BR-028 | API-PAY-002, API-PAY-003 | TC-PAY-002, TC-CONC-014 |
| FR-PAY-003 | Đối soát thanh toán và tiếp nhận Webhook kết quả (Payment Reconciliation & Webhook Handling) Xử lý Webhook xác nhận kết quả chuyển khoản từ cổng thanh toán/ngân hàng với xác thực HMAC, khử trùng external_event_id và chống đảo thứ tự sự kiện. | High | UC-35 | BR-029 | API-PAY-004 | TC-PAY-003, TC-CONC-015, TC-CONC-016 |

---

<!-- pdf-page: 156 -->
#### [Trang 156 / 687]


![Hình 32. Sơ đồ trạng thái Thanh toán [MOD-17] (Payment State Machine) [DIAG-SM-09]](./assets/DIAG-SM-09_fig032.jpeg)

**Hình 32. Sơ đồ trạng thái Thanh toán [MOD-17] (Payment State Machine) [DIAG-SM-09]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-17): Trạng thái DIAG-SM-09 (nhúng trực tiếp Mục 6.2.17); Tuần tự DIAG-SEQ-03 (Mục 6.3.6 – UC-35); Use Case DIAG-UC-06 (Mục 6.3.6); Quy trình DIAG-BPMN-11 (Chương 3).

### 6.2.18. Module 18. Quản lý tài liệu mua sắm (Procurement Document Management)

[MOD-18 | FR-DOC] Lưu trữ tập trung tài liệu mua sắm trên MinIO, kiểm tra định dạng/dung lượng/mã độc, quản lý phiên bản, liên kết đa nghiệp vụ, phân quyền tải xuống theo Tenant/Supplier và ghi nhật ký truy cập.

**Bảng 77. Đặc tả yêu cầu chức năng MOD-18 – Quản lý tài liệu mua sắm (Procurement Document Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 157 -->
#### [Trang 157 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-DOC-001 | Tải lên, kiểm soát định dạng/dung lượng và phân loại tài liệu (Document Upload, Validation & Classification) Kiểm tra định dạng allowlist, magic bytes, giới hạn dung lượng, lưu tệp lên MinIO theo tiền tố Tenant và quản lý nhiều phiên bản tài liệu. | High | UC-36 | BR-004, BR-030 | API-DOC-001 | TC-DOC-001, TC-SEC-006 |
| FR-DOC-002 | Liên kết nghiệp vụ, phân quyền truy cập, tìm kiếm và nhật ký tải xuống (Document Linking, ACL & Access Audit) Liên kết tài liệu với chứng từ nghiệp vụ (DocumentLink), cấp pre-signed URL tải xuống ngắn hạn theo đúng Tenant/Supplier Scope và ghi DocumentAccessLog. | High | UC-36 | BR-001, BR-012, BR-030 | API-DOC-002, API-DOC-003 | TC-DOC-002 |

---

<!-- pdf-page: 158 -->
#### [Trang 158 / 687]


![Hình 33. Sơ đồ trạng thái Tài liệu và Quét An toàn Tệp [MOD-18] (Document & Malware Scan State Machine) [DIAG-SM-18]](./assets/DIAG-SM-18_fig033.jpeg)

**Hình 33. Sơ đồ trạng thái Tài liệu và Quét An toàn Tệp [MOD-18] (Document & Malware Scan State Machine) [DIAG-SM-18]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-18): Trạng thái DIAG-SM-18 (nhúng trực tiếp Mục 6.2.18); Tuần tự DIAG-SEQ-20 (Mục 6.3.7 – UC-36); Use Case DIAG-UC-07 (Mục 6.3.7).

### 6.2.19. Module 19. Quản lý thông báo (Notification Management)

[MOD-19 | FR-NOTI] Gửi thông báo trong ứng dụng (In-app) và Email qua hàng đợi bất đồng bộ RabbitMQ cho toàn bộ sự kiện phê duyệt, RFQ, báo giá, PO, nhận hàng, hóa đơn, thanh toán và nhắc hạn.

**Bảng 78. Đặc tả yêu cầu chức năng MOD-19 – Quản lý thông báo (Notification Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 159 -->
#### [Trang 159 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-NOTI-001 | Gửi thông báo trong hệ thống và Email cho các sự kiện vòng đời mua sắm (In-app & Async Email Notifications) Phát thông báo bất đồng bộ qua RabbitMQ cho phê duyệt, RFQ, báo giá, PO, nhận hàng, hóa đơn, thanh toán và nhắc hạn hợp đồng/chứng chỉ; quản lý trạng thái đã đọc. | High | UC-37 | BR-001 | API-NOTI-001, API-NOTI-002, API-NOTI-004 | TC-NOTI-001 |
| FR-NOTI-002 | Quản lý mẫu thông báo và tác vụ nhắc hạn tự động (Notification Templates & Scheduled Reminders) Company Admin/Platform Admin tùy biến nội dung mẫu thông báo; hệ thống chạy lịch nhắc hạn SLA phê duyệt, RFQ sắp đóng và hợp đồng sắp hết hạn. | Medium | UC-37 | BR-001 | API-NOTI-003 | TC-NOTI-002 |

---

<!-- pdf-page: 160 -->
#### [Trang 160 / 687]


![Hình 34. Sơ đồ trạng thái Thông báo Đa kênh và Gửi Email [MOD-19] (Notification & Email Delivery State Machine) [DIAG-SM-19]](./assets/DIAG-SM-19_fig034.jpeg)

**Hình 34. Sơ đồ trạng thái Thông báo Đa kênh và Gửi Email [MOD-19] (Notification & Email Delivery State Machine) [DIAG-SM-19]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-19): Trạng thái DIAG-SM-19 (nhúng trực tiếp Mục 6.2.19); Tuần tự DIAG-SEQ-21 (Mục 6.3.7 – UC-37); Use Case DIAG-UC-07 (Mục 6.3.7).

### 6.2.20. Module 20. Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management)

[MOD-20 | FR-PERF] Tổng hợp tự động tỷ lệ giao đúng hạn (OTD), tỷ lệ lỗi chất lượng, thời gian phản hồi, lịch sử tranh chấp, chấm điểm định kỳ, phân tích và cảnh báo rủi ro nhà cung cấp.

**Bảng 79. Đặc tả yêu cầu chức năng MOD-20 – Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 161 -->
#### [Trang 161 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-PERF-001 | Tổng hợp chỉ số giao hàng, chất lượng, đáp ứng và tranh chấp NCC (Automated Supplier KPI Aggregation) Tự động ghi nhận các sự kiện từ PO, GR, QC và Purchase Return để tính tỷ lệ giao đúng hạn (OTD), tỷ lệ hàng lỗi và điểm hiệu suất theo từng BuyerSupplier. | Medium | UC-38 | BR-009 | API-PERF-001 | TC-PERF-001 |
| FR-PERF-002 | Đánh giá định kỳ, phân tích và cảnh báo rủi ro nhà cung cấp (Supplier Scorecard & Risk Alerts) Tạo bảng chấm điểm định kỳ (SupplierEvalua tion), cập nhật mức rủi ro (LOW..CRITICAL) và cảnh báo khi hồ sơ pháp lý hết hạn hoặc tỷ lệ lỗi tăng cao. | Medium | UC-38 | BR-009 | API-PERF-002 | TC-PERF-002 |

---

<!-- pdf-page: 162 -->
#### [Trang 162 / 687]


![Hình 35. Sơ đồ trạng thái Hiệu suất và Mức Rủi ro Nhà cung cấp [MOD-20] (Supplier Performance & Risk State Machine) [DIAG-SM-20]](./assets/DIAG-SM-20_fig035.jpeg)

**Hình 35. Sơ đồ trạng thái Hiệu suất và Mức Rủi ro Nhà cung cấp [MOD-20] (Supplier Performance & Risk State Machine) [DIAG-SM-20]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-20): Trạng thái DIAG-SM-20 (nhúng trực tiếp Mục 6.2.20); Tuần tự DIAG-SEQ-22 (Mục 6.3.7 – UC-38); Use Case DIAG-UC-07 (Mục 6.3.7).

### 6.2.21. Module 21. Quản lý bảng điều khiển và phân tích (Dashboard and Analytics)

[MOD-21 | FR-ANA] Cung cấp bảng điều khiển theo vai trò, thống kê tổng giá trị mua sắm, tiến độ PR/RFQ/PO/Hóa đơn/Thanh toán, mức tiêu thụ ngân sách, hiệu suất nhà cung cấp và xuất báo cáo Excel/PDF/CSV.

**Bảng 80. Đặc tả yêu cầu chức năng MOD-21 – Quản lý bảng điều khiển và phân tích (Dashboard and Analytics)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 163 -->
#### [Trang 163 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-ANA-001 | Bảng điều khiển tổng quan mua sắm theo vai trò và phạm vi dữ liệu (Role-Based Procurement Dashboard) Hiển thị KPI theo đúng phạm vi quyền: tổng giá trị mua sắm, số PR/PR chờ duyệt, RFQ đang mở, báo giá đã nhận, PO đang thực hiện, hàng chờ nhận, hóa đơn chờ xử lý, thanh toán và ngân sách đã dùng. | High | UC-39 | BR-001, BR-005 | API-ANA-001 | TC-ANA-001 |
| FR-ANA-002 | Báo cáo phân tích theo phòng ban, danh mục, thời gian, hiệu suất NCC và xuất tệp (Analytical Reports & Export) Tổng hợp báo cáo chi tiêu theo phòng ban, danh mục sản phẩm, chuỗi thời gian và hiệu suất nhà cung cấp; hỗ trợ xuất CSV/Excel (.xlsx)/PDF theo đúng Tenant Scope. | Medium | UC-39 | BR-001, BR-005 | API-ANA-002 | TC-ANA-002 |

---

<!-- pdf-page: 164 -->
#### [Trang 164 / 687]


![Hình 36. Sơ đồ trạng thái Phân tích Read Model và Xuất Báo cáo [MOD-21] (Analytics Projection & Report Export State Machine) [DIAG-SM-21]](./assets/DIAG-SM-21_fig036.jpeg)

**Hình 36. Sơ đồ trạng thái Phân tích Read Model và Xuất Báo cáo [MOD-21] (Analytics Projection & Report Export State Machine) [DIAG-SM-21]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-21): Trạng thái DIAG-SM-21 (nhúng trực tiếp Mục 6.2.21); Tuần tự DIAG-SEQ-23 (Mục 6.3.7 – UC-39); Use Case DIAG-UC-07 (Mục 6.3.7).

### 6.2.22. Module 22. Trợ lý mua sắm AI (AI Procurement Assistant)

[MOD-22 | FR-AI] Trợ lý AI qua Python/FastAPI hỗ trợ hỏi đáp ngôn ngữ tự nhiên có kiểm soát quyền, tóm tắt PR/Hợp đồng, hỗ trợ soạn PR/RFQ, so sánh báo giá, phân tích lịch sử giá/rủi ro, OCR tài liệu và phát hiện bất thường; tuyệt đối không tự phê duyệt hay giải ngân.

**Bảng 81. Đặc tả yêu cầu chức năng MOD-22 – Trợ lý mua sắm AI (AI Procurement Assistant)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 165 -->
#### [Trang 165 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-AI-001 | Tra cứu dữ liệu mua sắm bằng ngôn ngữ tự nhiên và hỏi đáp nghiệp vụ có kiểm soát quyền (Scoped AI NL Query & Q&A) Người dùng trò chuyện với Trợ lý AI để tra cứu PR/PO/RFQ/Ngân sách và hỏi đáp quy trình; AI chỉ truy vấn qua công cụ áp đặt đúng tenant_id và permissions của user, trích dẫn chứng từ nguồn. | High | UC-40 | BR-001, BR-031 | API-AI-001 | TC-AI-001, TC-SEC-008, TC-SEC-009 |
| FR-AI-002 | Hỗ trợ soạn PR/RFQ, tóm tắt PR/Hợp đồng và trích xuất tài liệu (AI Drafting, Summarization & Extraction) AI hỗ trợ gợi ý cấu trúc PR/RFQ từ mô tả, tóm tắt nội dung PR hoặc điều khoản Hợp đồng dài và trích xuất dữ liệu từ hóa đơn/báo giá/giấy phép (cần người dùng kiểm tra trước khi lưu chính thức). | High | UC-41 | BR-031 | API-AI-002, API-AI-003 | TC-AI-002, TC-AI-003 |
| FR-AI-003 | Phân tích so sánh báo giá, lịch sử giá, gợi ý NCC, phát hiện bất thường và báo cáo AI (AI Procurement Intelligence) AI phân tích chênh lệch báo giá, so sánh với lịch sử giá mua cũ của Tenant, gợi ý nhà cung cấp phù hợp, cảnh báo rủi ro hoặc số liệu bất thường và hỗ trợ tạo tóm tắt báo cáo. | High | UC-41 | BR-001, BR-031 | API-AI-004 | TC-AI-004, TC-CONC-018 |

---

<!-- pdf-page: 166 -->
#### [Trang 166 / 687]


![Hình 37. Sơ đồ trạng thái Đầu ra Trợ lý AI và Kiểm soát Con người [MOD-22] (AI Output & Human Review State Machine) [DIAG-SM-22]](./assets/DIAG-SM-22_fig037.jpeg)

**Hình 37. Sơ đồ trạng thái Đầu ra Trợ lý AI và Kiểm soát Con người [MOD-22] (AI Output & Human Review State Machine) [DIAG-SM-22]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-22): Trạng thái DIAG-SM-22 (nhúng trực tiếp Mục 6.2.22); Tuần tự DIAG-SEQ-04 (Mục 6.3.7 – UC-40); Use Case DIAG-UC-07 (Mục 6.3.7); Quy trình DIAG-BPMN-12 (Chương 3).

### 6.2.23. Module 23. Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management)

[MOD-23 | FR-AUD] Quản trị cấu hình hệ thống, danh mục chuẩn, giám sát lỗi và tác vụ nền, lưu trữ bất biến Audit Log, theo dõi AI Usage/Quota và cấu hình tích hợp/Webhook.

**Bảng 82. Đặc tả yêu cầu chức năng MOD-23 – Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management)**


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 167 -->
#### [Trang 167 / 687]


| Mã FR | Tên & Đặc tả yêu cầu chức năng (Requirement Specification) | Ưu tiên | Use Case | BR liên quan | API liên quan | Test Case |
| --- | --- | --- | --- | --- | --- | --- |
| FR-AUD-001 | Quản lý Nhật ký kiểm toán bất biến và lịch sử thay đổi (Immutable Audit Log & Change History) Ghi nhận và cung cấp giao diện tra cứu lọc đa tiêu chí nhật ký thao tác nghiệp vụ, thay đổi trước/sau (old_value_json/new_value_json), sự kiện bảo mật và sự kiện hệ thống. | Critical | UC-42 | BR-001, BR-032 | API-AUD-001 | TC-AUD-001 |
| FR-AUD-002 | Theo dõi AI Usage, giám sát lỗi, quản lý cấu hình hệ thống và tích hợp Webhook (AI Usage, Monitoring & Integration Admin) Theo dõi lượng token/chi phí/trạng thái gọi AI theo Tenant, xem sự kiện lỗi/DLQ, quản lý danh mục chuẩn và cấu hình kết nối ERP/Payment Webhook kèm bí mật mã hóa. | High | UC-42 | BR-004, BR-029, BR-032 | API-AUD-002, API-AUD-003 | TC-AUD-002 |

---

<!-- pdf-page: 168 -->
#### [Trang 168 / 687]


![Hình 38. Sơ đồ trạng thái Sự kiện Webhook và Tích hợp Hệ thống [MOD-23] (Webhook Event & Integration State Machine) [DIAG-SM-23]](./assets/DIAG-SM-23_fig038.jpeg)

**Hình 38. Sơ đồ trạng thái Sự kiện Webhook và Tích hợp Hệ thống [MOD-23] (Webhook Event & Integration State Machine) [DIAG-SM-23]**

Sơ đồ trực quan liên quan – Đủ cả State & Sequence (MOD-23): Trạng thái DIAG-SM-23 (nhúng trực tiếp Mục 6.2.23); Tuần tự DIAG-SEQ-12 (Mục 6.3.7 – UC-42); Use Case DIAG-UC-07 (Mục 6.3.7).

## 6.3. Đặc tả chi tiết Use Case (Use Case Specification)

Toàn bộ 42 Use Case cốt lõi bao phủ 23 module được phân nhóm thành 7 cụm chức năng (Mục 6.3.1–6.3.7).

Mỗi cụm nhúng trực tiếp sơ đồ Use Case tương ứng (DIAG-UC-01..DIAG-UC-07) ngay đầu cụm, đi kèm đầy đủ các bảng đặc tả 28 trường và đầy đủ 23 sơ đồ tuần tự liên dịch vụ (DIAG-SEQ-01..DIAG-SEQ-23) đặt ngay dưới Use Case đại diện của từng module (kết hợp 23 sơ đồ trạng thái DIAG-SM-01..DIAG-SM-23 ở Mục 6.2).

### 6.3.1. Cụm chức năng 1: Quản trị nền tảng, Tenant và Xác thực (Platform, Tenant & Authentication – MOD-01, MOD-02)

Bao phủ xác thực đa cổng, MFA Platform Admin và phân quyền RBAC (UC-01..UC-04 – trạng thái DIAG-SM-11 Mục 6.2.1; nhúng DIAG-SEQ-13 ngay dưới UC-04) cùng quản trị vòng đời Tenant/Quota (UC-05, UC-06 – trạng thái DIAG-SM-12 Mục 6.2.2; nhúng DIAG-SEQ-05 ngay dưới UC-06).

---

<!-- pdf-page: 169 -->
#### [Trang 169 / 687]


![Hình 39. Sơ đồ Use Case Quản trị nền tảng, Tenant và Xác thực (MOD-01, MOD-02) [DIAG-UC-01]](./assets/DIAG-UC-01_fig039.jpeg)

**Hình 39. Sơ đồ Use Case Quản trị nền tảng, Tenant và Xác thực (MOD-01, MOD-02) [DIAG-UC-01]**

**Bảng 83. Đặc tả Use Case UC-01 – Đăng ký và xác minh tài khoản (Account Registration & Verification)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-01 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-01 |
| Tên Use Case (Use Case Name) | Đăng ký và xác minh tài khoản (Account Registration & Verification) |
| Module (Module) | MOD-01 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Company Admin / Supplier |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Tạo tài khoản mới cho người dùng doanh nghiệp hoặc nhà cung cấp tự đăng ký và xác minh email kích hoạt. |
| Sự kiện kích hoạt (Trigger) | Người dùng truy cập trang đăng ký hoặc được admin tạo tài khoản mới. |
| Điều kiện tiên quyết (Preconditions) | Email chưa từng tồn tại trong phạm vi tài khoản tương ứng. |
| Đầu vào (Inputs) | email, password, full_name, loại tài khoản (BUYER/SUPPLIER), thông tin tổ chức. |
| Kiểm tra dữ liệu (Validation Rules) | Email đúng định dạng RFC; mật khẩu >= 10 ký tự gồm chữ hoa, chữ thường, số và ký tự đặc biệt. |
| Luồng chính (Main Flow) | 1. Người dùng nhập thông tin đăng ký. 2. Hệ thống kiểm tra trùng email trong phạm vi tương ứng. 3. Băm mật khẩu bằng Argon2id/BCrypt, lưu trạng thái PENDING_VERIFICATION. 4. Tạo token xác minh email TTL 24 giờ và đẩy RabbitMQ gửi email. 5. Người dùng nhấn liên kết xác minh; hệ thống chuyển trạng thái ACTIVE. |

---

<!-- pdf-page: 170 -->
#### [Trang 170 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-01 |
| --- | --- |
| Luồng thay thế (Alternative Flow) | A1: Người dùng yêu cầu gửi lại email xác minh nếu token hết hạn (rate-limited). |
| Luồng ngoại lệ (Exception Flow) | E1: Email đã tồn tại -> HTTP 409 ERR-VAL-001. E2: Token xác minh hết hạn/sai -> HTTP 410. |
| Quy tắc nghiệp vụ (Business Rules) | BR-003 |
| Quyền truy cập (Authorization) | Public endpoint có bảo vệ Rate Limit và email verification token. |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope (Buyer) / Supplier Scope (Supplier) |
| Thay đổi trạng thái (State Changes) | PENDING_VERIFICATION -> ACTIVE |
| Dữ liệu đầu ra (Output Data) | user_id / supplier_account_id, verification_status |
| Điều kiện sau thực hiện (Postconditions) | Tài khoản kích hoạt hợp lệ, sẵn sàng đăng nhập. |
| Nhật ký kiểm toán (Audit Log) | Ghi USER_REGISTERED, USER_EMAIL_VERIFIED. |
| Thông báo (Notifications) | Email kích hoạt tài khoản. |
| Xử lý đồng thời (Concurrency) | Ràng buộc UNIQUE trên email theo Tenant/SupplierAccount. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 |
| Entity liên quan (Related Entities) | ENT-006, ENT-021 |
| API liên quan (Related APIs) | API-AUTH-001, API-AUTH-002 |
| Test Case liên quan (Related Test Cases) | TC-AUTH-001, TC-AUTH-002, TC-AUTH-003 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Tài khoản chưa xác minh không thể đăng nhập; sau khi bấm đúng token hợp lệ thì đăng nhập được. |

**Bảng 84. Đặc tả Use Case UC-02 – Đăng nhập, MFA Platform Admin, làm mới token và quản lý phiên (Login, Mandatory Platform MFA & Session Management)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-02 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-02 |
| Tên Use Case (Use Case Name) | Đăng nhập, MFA Platform Admin, làm mới token và quản lý phiên (Login, Mandatory Platform MFA & Session Management) |
| Module (Module) | MOD-01 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | All Authenticated Actors |
| Tác nhân phụ (Secondary Actor) | Redis Cache |
| Mô tả (Description) | Xác thực người dùng (bắt buộc MFA/TOTP cho Platform Admin), cấp cặp JWT Access/Refresh Token gắn ngữ cảnh Tenant/Supplier và quản lý phiên làm việc. |
| Sự kiện kích hoạt (Trigger) | Người dùng nhập email/mật khẩu tại màn hình Đăng nhập. |
| Điều kiện tiên quyết (Preconditions) | Tài khoản ở trạng thái ACTIVE; nếu là Buyer User thì Tenant ACTIVE; nếu là Platform Admin thì mfa_enabled = TRUE (bắt buộc enrollment TOTP trước khi dùng quyền hệ thống). |
| Đầu vào (Inputs) | email, password, tenant_code (hoặc portal type), otp_code /mfa_challenge_token (bắt buộc nếu Platform Admin), device metadata. |
| Kiểm tra dữ liệu (Validation Rules) | Không để trống email/password; khóa tài khoản tạm thời sau 5 lần sai liên tiếp; từ chối cấp JWT đầy đủ nếu Platform Admin chưa vượt qua MFA (mfa_verified=true). |

---

<!-- pdf-page: 171 -->
#### [Trang 171 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-02 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Backend xác định phạm vi tài khoản (platform_users, BUYER_USER, hoặc SUPPLIER_USER). 2. Kiểm tra trạng thái Tenant (nếu Buyer ACTIVE) và đối chiếu password_hash. 3. Nếu là Platform Admin: BẮT BUỘC kiểm tra TOTP (RFC 6238) hoặc WebAuthn trước khi hoàn tất đăng nhập (hỗ trợ cấp backup recovery code dùng 1 lần và kích hoạt/đặt lại MFA qua kiểm duyệt + AuditLog CRITICAL khi break-glass). 4. Nạp vai trò, quyền và auth_version vào Redis; sinh Access JWT (gắn mfa_verified=true với Platform Admin) và Refresh Token (SHA-256 trong user_sessions). 5. Trả Access Token (RAM) và Refresh Token qua HttpOnly; Secure; SameSite=Strict Cookie. |
| Luồng thay thế (Alternative Flow) | A1: Access Token hết hạn -> gọi /auth/refresh thực hiện Refresh Token Rotation. A2: Platform Admin đăng nhập lần đầu -> chuyển bước bắt buộc thiết lập TOTP (MFA Enrollment) và tải backup recovery codes trước khi mở quyền /api/v1/platform/*. |
| Luồng ngoại lệ (Exception Flow) | E1: Sai mật khẩu >= 5 lần -> khóa 15 phút (HTTP 423 ERR-AUTH-005). E2: Tenant bị SUSPENDED -> từ chối HTTP 403 ERR-PLAT-002. E3: Phát hiện dùng lại Refresh Token cũ -> thu hồi toàn bộ chuỗi phiên. E4: Platform Admin nhập sai/thiếu mã MFA hoặc dùng token chưa xác thực MFA gọi /api/v1/platform/* -> HTTP 401/403 ERR-AUTH-001/003. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-002, BR-003 |
| Quyền truy cập (Authorization) | Public login endpoint + Rate limiting theo IP/Account + Mandatory MFA (Platform Admin). |
| Phạm vi dữ liệu (Data Scope) | System / Tenant / Supplier Scope |
| Thay đổi trạng thái (State Changes) | Session: NEW -> ACTIVE -> REVOKED/EXPIRED |
| Dữ liệu đầu ra (Output Data) | access_token, user_profile, mfa_verified, active_permissions |
| Điều kiện sau thực hiện (Postconditions) | Phiên hợp lệ được tạo và sẵn sàng gọi các API được phân quyền. |
| Nhật ký kiểm toán (Audit Log) | Ghi LOGIN_SUCCEEDED, MFA_CHALLENGE_FAILED, MFA_BREAK_GLASS_USED hoặc LOGIN_FAILED kèm IP. |
| Thông báo (Notifications) | Cảnh báo email nếu đăng nhập từ thiết bị lạ, sai MFA hoặc bị khóa tài khoản. |
| Xử lý đồng thời (Concurrency) | Token Rotation khóa bi quan trên bản ghi user_sessions. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-11, DIAG-SEQ-13, DIAG-SEC-02, DIAG-UC-01 |
| Entity liên quan (Related Entities) | ENT-001, ENT-006, ENT-007, ENT-021 |
| API liên quan (Related APIs) | API-AUTH-003, API-AUTH-004, API-AUTH-005, API-AUTH-010, API-AUTH-011 |
| Test Case liên quan (Related Test Cases) | TC-AUTH-004, TC-AUTH-005, TC-AUTH-006, TC-AUTH-010 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | JWT luôn chứa ngữ cảnh chính xác; Platform Admin bắt buộc vượt qua MFA mới truy cập được System Scope. |

**Bảng 85. Đặc tả Use Case UC-03 – Quên mật khẩu và đổi mật khẩu (Forgot, Reset & Change Password)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-03 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-03 |
| Tên Use Case (Use Case Name) | Quên mật khẩu và đổi mật khẩu (Forgot, Reset & Change Password) |
| Module (Module) | MOD-01 |
| Mức ưu tiên (Priority) | High |

---

<!-- pdf-page: 172 -->
#### [Trang 172 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-03 |
| --- | --- |
| Tác nhân chính (Primary Actor) | All Authenticated Actors |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Cho phép khôi phục mật khẩu an toàn qua token email dùng một lần hoặc đổi mật khẩu khi đang đăng nhập. |
| Sự kiện kích hoạt (Trigger) | Người dùng chọn 'Quên mật khẩu' hoặc 'Đổi mật khẩu' trong hồ sơ cá nhân. |
| Điều kiện tiên quyết (Preconditions) | Tài khoản đang tồn tại và ở trạng thái ACTIVE. |
| Đầu vào (Inputs) | email (cho Forgot) hoặc old_password + new_password (cho Change). |
| Kiểm tra dữ liệu (Validation Rules) | Mật khẩu mới khác mật khẩu hiện tại và đạt chính sách độ mạnh. |
| Luồng chính (Main Flow) | 1. Yêu cầu Forgot Password luôn trả thông báo trung tính tránh lộ danh sách email tồn tại. 2. Nếu hợp lệ, sinh token reset dùng 1 lần TTL 30 phút và gửi email. 3. Người dùng đặt mật khẩu mới; hệ thống tăng auth_version và thu hồi mọi user_sessions đang mở. |
| Luồng thay thế (Alternative Flow) | A1: Đổi mật khẩu trực tiếp khi đã đăng nhập sau khi xác thực đúng old_password. |
| Luồng ngoại lệ (Exception Flow) | E1: Token reset sai/hết hạn -> HTTP 400/410. E2: Mật khẩu cũ không đúng -> HTTP 400. |
| Quy tắc nghiệp vụ (Business Rules) | BR-002 |
| Quyền truy cập (Authorization) | Đã xác thực (Change) hoặc Public Rate-limited (Forgot). |
| Phạm vi dữ liệu (Data Scope) | Own Data Scope |
| Thay đổi trạng thái (State Changes) | auth_version += 1; old sessions -> REVOKED |
| Dữ liệu đầu ra (Output Data) | status=OK |
| Điều kiện sau thực hiện (Postconditions) | Mật khẩu mới có hiệu lực và mọi phiên cũ bị vô hiệu. |
| Nhật ký kiểm toán (Audit Log) | Ghi PASSWORD_RESET / PASSWORD_CHANGED (không log mật khẩu). |
| Thông báo (Notifications) | Email thông báo mật khẩu vừa được thay đổi. |
| Xử lý đồng thời (Concurrency) | Atomic update password_hash, auth_version và user_sessions.revoked_at. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 |
| Entity liên quan (Related Entities) | ENT-006, ENT-007 |
| API liên quan (Related APIs) | API-AUTH-006, API-AUTH-007, API-AUTH-012 |
| Test Case liên quan (Related Test Cases) | TC-AUTH-007, TC-AUTH-008 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Mọi Access/Refresh Token phát hành trước thời điểm đổi mật khẩu đều bị từ chối. |

**Bảng 86. Đặc tả Use Case UC-04 – Quản lý vai trò, phân quyền RBAC và gán quyền (RBAC Role & Assignment Management)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-04 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-04 |
| Tên Use Case (Use Case Name) | Quản lý vai trò, phân quyền RBAC và gán quyền (RBAC Role & Assignment Management) |
| Module (Module) | MOD-01 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Company Admin |

---

<!-- pdf-page: 173 -->
#### [Trang 173 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-04 |
| --- | --- |
| Tác nhân phụ (Secondary Actor) | Redis Cache, Audit Log |
| Mô tả (Description) | Tạo/sửa vai trò, gắn quyền nguyên tử và phân công vai trò cho nhân viên theo phạm vi phòng ban/toàn công ty. |
| Sự kiện kích hoạt (Trigger) | Company Admin mở màn hình Quản lý vai trò & nhân sự. |
| Điều kiện tiên quyết (Preconditions) | Company Admin đang đăng nhập trong Tenant ACTIVE. |
| Đầu vào (Inputs) | role_code, role_name, data_scope, permission_ids[], user_id, department_scope_id. |
| Kiểm tra dữ liệu (Validation Rules) | Không cho phép gán quyền cấp SYSTEM cho Role Tenant; mỗi user giữ ít nhất 1 Company Admin trong Tenant. |
| Luồng chính (Main Flow) | 1. Admin tạo hoặc chỉnh sửa Role và chọn tập Permission hợp lệ. 2. Admin gán hoặc thu hồi Role cho User. 3. Backend lưu role_permissions / user_roles, tăng auth_version của các user bị ảnh hưởng và xóa cache Redis tức thì. |
| Luồng thay thế (Alternative Flow) | A1: Thu hồi quyền ngay lập tức với nhân viên nghỉ việc/chuyển công tác. |
| Luồng ngoại lệ (Exception Flow) | E1: Cố thu hồi quyền Company Admin cuối cùng -> HTTP 422. E2: Cố gán quyền ngoài Tenant Scope -> HTTP 403. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-002, BR-005 |
| Quyền truy cập (Authorization) | PERM-AUTH-ROLE-MANAGE, PERM-AUTH-USER-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | User auth_version += 1 |
| Dữ liệu đầu ra (Output Data) | Updated Role / UserRole DTO |
| Điều kiện sau thực hiện (Postconditions) | Quyền mới có hiệu lực tức thì ở request tiếp theo. |
| Nhật ký kiểm toán (Audit Log) | Ghi ROLE_UPDATED, USER_ROLE_ASSIGNED/REVOKED. |
| Thông báo (Notifications) | Thông báo thay đổi quyền hạn nếu cấu hình. |
| Xử lý đồng thời (Concurrency) | Xóa cache đồng bộ trong Transaction Commit Listener. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-01, DIAG-ARC-05, DIAG-SM-11, DIAG-SEQ-13 |
| Entity liên quan (Related Entities) | ENT-008, ENT-009, ENT-010, ENT-011 |
| API liên quan (Related APIs) | API-AUTH-008, API-AUTH-009, API-AUTH-013, API-AUTH-014 |
| Test Case liên quan (Related Test Cases) | TC-AUTH-009, TC-CONC-017 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Người dùng bị thu hồi quyền bị chặn HTTP 403 ngay lập tức dù JWT cũ chưa hết hạn. |

---

<!-- pdf-page: 174 -->
#### [Trang 174 / 687]


![Hình 40. Sơ đồ tuần tự [MOD-01]: Đăng ký, Xác minh Email, MFA Platform Admin, RBAC và Thu hồi Phiên tức thì (UC-01..UC-04) [DIAG-SEQ-13]](./assets/DIAG-SEQ-13_fig040.jpeg)

**Hình 40. Sơ đồ tuần tự [MOD-01]: Đăng ký, Xác minh Email, MFA Platform Admin, RBAC và Thu hồi Phiên tức thì (UC-01..UC-04) [DIAG-SEQ-13]**

**Bảng 87. Đặc tả Use Case UC-05 – Đăng ký doanh nghiệp Tenant và thiết lập gói thuê bao (Tenant Onboarding & Subscription)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-05 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-05 |
| Tên Use Case (Use Case Name) | Đăng ký doanh nghiệp Tenant và thiết lập gói thuê bao (Tenant Onboarding & Subscription) |
| Module (Module) | MOD-02 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Platform Admin |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Tạo mới Tổ chức mua hàng (Tenant), gán gói dịch vụ, khởi tạo Company, các vai trò mẫu và tài khoản Company Admin đầu tiên. |
| Sự kiện kích hoạt (Trigger) | Platform Admin tạo doanh nghiệp thuê bao mới hoặc duyệt hồ sơ đăng ký Tenant. |
| Điều kiện tiên quyết (Preconditions) | Platform Admin đã hoàn tất xác thực MFA bắt buộc (mfa_verified=true); tenant_code chưa tồn tại. |
| Đầu vào (Inputs) | tenant_code, name, legal_name, tax_code, plan_id, admin_email, admin_full_name. |
| Kiểm tra dữ liệu (Validation Rules) | tenant_code duy nhất; gói SubscriptionPlan phải đang active. |
| Luồng chính (Main Flow) | 1. Platform Admin nhập thông tin Tenant và gói thuê bao. 2. Trong 1 Transaction, hệ thống tạo Tenant, TenantSubscription, Company, bộ Role mẫu chuẩn và User Company Admin. 3. Gửi email mời kích hoạt tài khoản tới Company Admin. |
| Luồng thay thế (Alternative Flow) | A1: Gia hạn hoặc nâng cấp gói TenantSubscription cho Tenant hiện hữu. |
| Luồng ngoại lệ (Exception Flow) | E1: Trùng tenant_code -> HTTP 409. E2: Gói dịch vụ ngưng phát hành -> HTTP 422. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-003, BR-004 |
| Quyền truy cập (Authorization) | PERM-PLAT-MANAGE |

---

<!-- pdf-page: 175 -->
#### [Trang 175 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-05 |
| --- | --- |
| Phạm vi dữ liệu (Data Scope) | System Scope |
| Thay đổi trạng thái (State Changes) | Tenant: PENDING_ACTIVATION / ACTIVE |
| Dữ liệu đầu ra (Output Data) | tenant_id, company_id, subscription_id |
| Điều kiện sau thực hiện (Postconditions) | Tenant sẵn sàng cấu hình tổ chức và sử dụng hệ thống. |
| Nhật ký kiểm toán (Audit Log) | Ghi TENANT_CREATED, SUBSCRIPTION_ASSIGNED. |
| Thông báo (Notifications) | Email chào mừng và kích hoạt Company Admin. |
| Xử lý đồng thời (Concurrency) | Unique constraint trên tenants.tenant_code. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-01, DIAG-ERD-02, DIAG-SM-12, DIAG-SEQ-05 |
| Entity liên quan (Related Entities) | ENT-002, ENT-003, ENT-004, ENT-012, ENT-006 |
| API liên quan (Related APIs) | API-PLAT-001, API-PLAT-002, API-PLAT-004 |
| Test Case liên quan (Related Test Cases) | TC-PLAT-001, TC-PLAT-003 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Tenant mới có đầy đủ Role chuẩn và Company Admin riêng mà không chạm dữ liệu Tenant khác. |

**Bảng 88. Đặc tả Use Case UC-06 – Kích hoạt, tạm ngừng Tenant và kiểm soát Quota (Tenant Lifecycle & Quota Control)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-06 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-06 |
| Tên Use Case (Use Case Name) | Kích hoạt, tạm ngừng Tenant và kiểm soát Quota (Tenant Lifecycle & Quota Control) |
| Module (Module) | MOD-02 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Platform Admin |
| Tác nhân phụ (Secondary Actor) | Redis Cache, Audit Log |
| Mô tả (Description) | Chuyển trạng thái vận hành của Tenant (kích hoạt, tạm ngừng, mở lại) và giám sát mức sử dụng hạn mức gói dịch vụ. |
| Sự kiện kích hoạt (Trigger) | Platform Admin thay đổi trạng thái Tenant hoặc hệ thống kiểm tra quota khi Tenant tạo tài nguyên mới. |
| Điều kiện tiên quyết (Preconditions) | Tenant tồn tại. |
| Đầu vào (Inputs) | tenant_id, target_status, reason (bắt buộc khi SUSPEND/TERMINATE). |
| Kiểm tra dữ liệu (Validation Rules) | Không chuyển lùi từ TERMINATED; bắt buộc lý do khi tạm ngừng. |
| Luồng chính (Main Flow) | 1. Platform Admin chọn tạm ngừng Tenant kèm lý do. 2. Backend cập nhật tenants.status = SUSPENDED, đẩy sự kiện xóa ngay cache trạng thái Tenant trên Redis. 3. Mọi API của Tenant đó lập tức bị chặn với HTTP 403 ERR-PLAT-002. |
| Luồng thay thế (Alternative Flow) | A1: Platform Admin kích hoạt lại Tenant từ SUSPENDED -> ACTIVE. |
| Luồng ngoại lệ (Exception Flow) | E1: Thiếu lý do khi tạm ngừng -> HTTP 400. |
| Quy tắc nghiệp vụ (Business Rules) | BR-002, BR-004 |
| Quyền truy cập (Authorization) | PERM-PLAT-MANAGE, PERM-PLAT-READ |
| Phạm vi dữ liệu (Data Scope) | System Scope |
| Thay đổi trạng thái (State Changes) | PENDING_ACTIVATION/ACTIVE <-> SUSPENDED -> TERMINATED |
| Dữ liệu đầu ra (Output Data) | Updated Tenant status |
| Điều kiện sau thực hiện (Postconditions) | Trạng thái Tenant đồng nhất giữa DB và toàn bộ node ứng dụng. |
| Nhật ký kiểm toán (Audit Log) | Ghi TENANT_STATUS_CHANGED. |

---

<!-- pdf-page: 176 -->
#### [Trang 176 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-06 |
| --- | --- |
| Thông báo (Notifications) | Email thông báo tới Company Admin của Tenant. |
| Xử lý đồng thời (Concurrency) | Invalidate cache Redis ngay sau commit DB. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-01, DIAG-ARC-05, DIAG-SM-12, DIAG-SEQ-05 |
| Entity liên quan (Related Entities) | ENT-003, ENT-004, ENT-005 |
| API liên quan (Related APIs) | API-PLAT-003, API-PLAT-005, API-PLAT-006 |
| Test Case liên quan (Related Test Cases) | TC-PLAT-002, TC-PLAT-004, TC-CONC-019 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Ngay sau khi SUSPEND, các request đang thao tác của Tenant bị từ chối nhất quán. |


![Hình 41. Sơ đồ tuần tự [MOD-02]: Khởi tạo Tenant, Quản lý Gói thuê bao, Quota và Đồng bộ Gateway (UC-05, UC-06) [DIAG-SEQ-05]](./assets/DIAG-SEQ-05_fig041.jpeg)

**Hình 41. Sơ đồ tuần tự [MOD-02]: Khởi tạo Tenant, Quản lý Gói thuê bao, Quota và Đồng bộ Gateway (UC-05, UC-06) [DIAG-SEQ-05]**

### 6.3.2. Cụm chức năng 2: Quản lý tổ chức và Ngân sách (Organization & Budget – MOD-03, MOD-04)

Bao phủ cơ cấu công ty, chi nhánh, cây phòng ban, nhân sự (UC-07, UC-08 – trạng thái DIAG-SM-13 Mục 6.2.3;

nhúng DIAG-SEQ-14 dưới UC-08) và kỳ/phân bổ/điều chỉnh ngân sách (UC-09, UC-10 – trạng thái DIAG-SM-14 Mục 6.2.4; nhúng DIAG-SEQ-06 dưới UC-10).

---

<!-- pdf-page: 177 -->
#### [Trang 177 / 687]


![Hình 42. Sơ đồ Use Case Quản lý tổ chức và Ngân sách (MOD-03, MOD-04) [DIAG-UC-02]](./assets/DIAG-UC-02_fig042.jpeg)

**Hình 42. Sơ đồ Use Case Quản lý tổ chức và Ngân sách (MOD-03, MOD-04) [DIAG-UC-02]**

**Bảng 89. Đặc tả Use Case UC-07 – Quản lý cơ cấu doanh nghiệp, chi nhánh và phòng ban (Organization Structure Management)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-07 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-07 |
| Tên Use Case (Use Case Name) | Quản lý cơ cấu doanh nghiệp, chi nhánh và phòng ban (Organization Structure Management) |
| Module (Module) | MOD-03 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Company Admin |
| Tác nhân phụ (Secondary Actor) | Audit Log |
| Mô tả (Description) | Cập nhật thông tin công ty, thiết lập chi nhánh/kho giao nhận và cây phòng ban phục vụ mua sắm. |
| Sự kiện kích hoạt (Trigger) | Company Admin cấu hình tổ chức doanh nghiệp sau onboarding hoặc khi tái cơ cấu phòng ban. |
| Điều kiện tiên quyết (Preconditions) | Tenant ở trạng thái ACTIVE. |
| Đầu vào (Inputs) | Company legal_name, tax_code; Branch code/shipping_address; Department code, name, parent_id, manager_employee_id. |
| Kiểm tra dữ liệu (Validation Rules) | Không được tạo quan hệ vòng trong cây phòng ban (parent_department_id); mã phòng ban/chi nhánh duy nhất trong Tenant. |

---

<!-- pdf-page: 178 -->
#### [Trang 178 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-07 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Admin cập nhật thông tin Company và thêm chi nhánh/điểm giao hàng. 2. Admin tạo cây phòng ban và chỉ định Trưởng phòng ban (manager_employee_id). 3. Hệ thống kiểm tra không tạo vòng lặp cây và lưu dữ liệu theo tenant_id. |
| Luồng thay thế (Alternative Flow) | A1: Ngưng kích hoạt phòng ban không còn dùng (không xóa cứng nếu đã gắn PR/Ngân sách). |
| Luồng ngoại lệ (Exception Flow) | E1: Phát hiện vòng lặp phòng ban cha-con -> HTTP 422. E2: Trùng mã phòng ban trong Tenant -> HTTP 409. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-005 |
| Quyền truy cập (Authorization) | PERM-ORG-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | Department active <-> inactive |
| Dữ liệu đầu ra (Output Data) | Company, Branch, Department Tree DTO |
| Điều kiện sau thực hiện (Postconditions) | Cơ cấu tổ chức sẵn sàng cho gán nhân sự, ngân sách và workflow duyệt. |
| Nhật ký kiểm toán (Audit Log) | Ghi ORG_STRUCTURE_UPDATED. |
| Thông báo (Notifications) | Không bắt buộc. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking trên Company, Branch, Department. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-02, DIAG-ERD-04, DIAG-SM-13, DIAG-SEQ-14 |
| Entity liên quan (Related Entities) | ENT-012, ENT-013, ENT-014 |
| API liên quan (Related APIs) | API-ORG-001, API-ORG-002, API-ORG-003, API-ORG-006 |
| Test Case liên quan (Related Test Cases) | TC-ORG-001, TC-ORG-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Cây phòng ban hiển thị đúng phân cấp và Trưởng phòng được tự động nhận diện trong bước duyệt DEPT_MANAGER. |

**Bảng 90. Đặc tả Use Case UC-08 – Quản lý nhân viên và gán phòng ban (Employee & Department Assignment)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-08 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-08 |
| Tên Use Case (Use Case Name) | Quản lý nhân viên và gán phòng ban (Employee & Department Assignment) |
| Module (Module) | MOD-03 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Company Admin |
| Tác nhân phụ (Secondary Actor) | Audit Log |
| Mô tả (Description) | Tạo hồ sơ nhân viên trong phạm vi mua sắm, gán vào phòng ban, chức danh và liên kết tài khoản đăng nhập. |
| Sự kiện kích hoạt (Trigger) | Company Admin thêm nhân viên mới hoặc điều chuyển phòng ban nhân viên. |
| Điều kiện tiên quyết (Preconditions) | Phòng ban đích đang active trong cùng Tenant. |
| Đầu vào (Inputs) | employee_code, full_name, department_id, job_title, status, user_id (tùy chọn). |
| Kiểm tra dữ liệu (Validation Rules) | Mã nhân viên duy nhất trong Tenant; user_id nếu gắn phải thuộc cùng Tenant và chưa gắn nhân viên khác. |

---

<!-- pdf-page: 179 -->
#### [Trang 179 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-08 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Admin nhập thông tin nhân viên và phòng ban công tác. 2. Nếu có tài khoản đăng nhập, hệ thống tạo/liên kết User và kiểm tra Quota user của gói thuê bao. 3. Lưu hồ sơ nhân viên và đồng bộ phạm vi phòng ban. |
| Luồng thay thế (Alternative Flow) | A1: Điều chuyển nhân viên sang phòng ban mới; PR cũ vẫn giữ department_id lịch sử tại thời điểm tạo. |
| Luồng ngoại lệ (Exception Flow) | E1: Vượt max_users của gói SaaS -> HTTP 429 ERR-PLAT-003. |
| Quy tắc nghiệp vụ (Business Rules) | BR-004, BR-005 |
| Quyền truy cập (Authorization) | PERM-ORG-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | Employee: ACTIVE / ON_LEAVE / INACTIVE |
| Dữ liệu đầu ra (Output Data) | Employee DTO |
| Điều kiện sau thực hiện (Postconditions) | Nhân viên sẵn sàng tạo PR hoặc tham gia quy trình phê duyệt. |
| Nhật ký kiểm toán (Audit Log) | Ghi EMPLOYEE_SAVED, EMPLOYEE_DEPT_CHANGED. |
| Thông báo (Notifications) | Email kích hoạt nếu tạo kèm User mới. |
| Xử lý đồng thời (Concurrency) | Kiểm tra quota và unique employee_code trong transaction. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-02, DIAG-SM-13, DIAG-SEQ-14 |
| Entity liên quan (Related Entities) | ENT-015, ENT-006, ENT-014 |
| API liên quan (Related APIs) | API-ORG-004, API-ORG-005 |
| Test Case liên quan (Related Test Cases) | TC-ORG-003, TC-PLAT-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Nhân viên chỉ truy cập được PR/ngân sách đúng phạm vi vai trò và phòng ban được gán. |


![Hình 43. Sơ đồ tuần tự [MOD-03]: Quản lý Hồ sơ Công ty, Chi nhánh, Cây Phòng ban và Điều chuyển Nhân sự (UC-07, UC-08) [DIAG-SEQ-14]](./assets/DIAG-SEQ-14_fig043.jpeg)

**Hình 43. Sơ đồ tuần tự [MOD-03]: Quản lý Hồ sơ Công ty, Chi nhánh, Cây Phòng ban và Điều chuyển Nhân sự (UC-07, UC-08) [DIAG-SEQ-14]**

**Bảng 91. Đặc tả Use Case UC-09 – Thiết lập kỳ và phân bổ ngân sách (Budget Period & Allocation Setup)**

Trường đặc tả (Use Case Field) Nội dung đặc tả – UC-09

---

<!-- pdf-page: 180 -->
#### [Trang 180 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-09 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-09 |
| Tên Use Case (Use Case Name) | Thiết lập kỳ và phân bổ ngân sách (Budget Period & Allocation Setup) |
| Module (Module) | MOD-04 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Finance Officer |
| Tác nhân phụ (Secondary Actor) | Company Admin |
| Mô tả (Description) | Khởi tạo kỳ ngân sách, mở kỳ và phân bổ ngân sách theo phòng ban và/hoặc danh mục hàng hóa/dịch vụ. |
| Sự kiện kích hoạt (Trigger) | Finance Officer lập ngân sách đầu năm/quý hoặc bổ sung ngân sách. |
| Điều kiện tiên quyết (Preconditions) | Phòng ban và danh mục (nếu chỉ định) thuộc cùng Tenant. |
| Đầu vào (Inputs) | period_code, start_date, end_date, department_id, category_id, allocated_amount, control_mode. |
| Kiểm tra dữ liệu (Validation Rules) | start_date <= end_date; allocated_amount >= 0; không trùng tổ hợp (budget_period_id, department_id, category_id). |
| Luồng chính (Main Flow) | 1. Finance Officer tạo và mở (OPEN) một BudgetPeriod. 2. Tạo các hạng mục Budget cho phòng ban/danh mục kèm số tiền phân bổ ban đầu và chính sách kiểm soát. 3. Hệ thống tự động ghi dòng BudgetAllocation(INITIAL). |
| Luồng thay thế (Alternative Flow) | A1: Đóng kỳ ngân sách (CLOSED) khi kết thúc năm tài chính. |
| Luồng ngoại lệ (Exception Flow) | E1: Trùng tổ hợp phòng ban + danh mục trong cùng kỳ -> HTTP 409. |
| Quy tắc nghiệp vụ (Business Rules) | BR-006 |
| Quyền truy cập (Authorization) | PERM-BUD-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | BudgetPeriod: DRAFT -> OPEN -> CLOSED |
| Dữ liệu đầu ra (Output Data) | BudgetPeriod & Budget DTOs |
| Điều kiện sau thực hiện (Postconditions) | Ngân sách sẵn sàng cho kiểm tra tự động khi phát sinh PR/PO. |
| Nhật ký kiểm toán (Audit Log) | Ghi BUDGET_ALLOCATED. |
| Thông báo (Notifications) | Thông báo cho Trưởng phòng ban khi ngân sách được mở/phân bổ. |
| Xử lý đồng thời (Concurrency) | Unique Index trên (tenant_id, budget_period_id, department_id, category_id). |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-02, DIAG-ERD-04, DIAG-SM-14, DIAG-SEQ-06 |
| Entity liên quan (Related Entities) | ENT-016, ENT-017, ENT-018 |
| API liên quan (Related APIs) | API-BUD-001, API-BUD-002 |
| Test Case liên quan (Related Test Cases) | TC-BUD-001, TC-BUD-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Số dư khả dụng ban đầu bằng đúng allocated_amount và hiển thị chính xác cho các phòng ban được cấp quyền. |

**Bảng 92. Đặc tả Use Case UC-10 – Kiểm tra, giữ chỗ, điều chỉnh và theo dõi ngân sách (Budget Validation, Reservation & Adjustment)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-10 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-10 |
| Tên Use Case (Use Case Name) | Kiểm tra, giữ chỗ, điều chỉnh và theo dõi ngân sách (Budget Validation, Reservation & Adjustment) |
| Module (Module) | MOD-04 |

---

<!-- pdf-page: 181 -->
#### [Trang 181 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-10 |
| --- | --- |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Finance Officer / System (via PR & PO) |
| Tác nhân phụ (Secondary Actor) | Department Manager |
| Mô tả (Description) | Thực hiện kiểm tra số dư khả dụng, giữ chỗ (Reserve) khi duyệt PR, cam kết (Commit) khi phát hành PO, giải phóng khi hủy và điều chỉnh hạn mức. |
| Sự kiện kích hoạt (Trigger) | Hệ thống nhận sự kiện Submit PR / Issue PO hoặc Finance Officer bấm Điều chỉnh ngân sách. |
| Điều kiện tiên quyết (Preconditions) | Budget thuộc BudgetPeriod đang ở trạng thái OPEN. |
| Đầu vào (Inputs) | budget_id, amount, source_type, source_id (hoặc allocation_type, amount_delta, reason). |
| Kiểm tra dữ liệu (Validation Rules) | amount > 0; khi điều chỉnh giảm không được thấp hơn reserved + committed + consumed. |
| Luồng chính (Main Flow) | 1. Transaction mở khóa bi quan SELECT ... FOR UPDATE trên dòng budgets. 2. Tính available = allocated - reserved - committed - consumed. 3. Nếu available >= amount (hoặc cấu hình cho phép), cập nhật reserved_amount / committed_amount và chèn sổ cái BudgetTransaction. |
| Luồng thay thế (Alternative Flow) | A1: Finance Officer thực hiện bổ sung/điều chuyển ngân sách kèm lý do bắt buộc. |
| Luồng ngoại lệ (Exception Flow) | E1: Vượt hạn mức ở chế độ HARD_BLOCK -> rollback & trả HTTP 422 ERR-BUD-001. E2: Kỳ ngân sách đã đóng -> HTTP 422 ERR-BUD-002. |
| Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-007, BR-008 |
| Quyền truy cập (Authorization) | PERM-BUD-MANAGE / Internal Domain Service |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | Update reserved/committed/consumed & ledger append |
| Dữ liệu đầu ra (Output Data) | BudgetBalance & Transaction DTO |
| Điều kiện sau thực hiện (Postconditions) | Số dư ngân sách luôn nhất quán tuyệt đối dù nhiều PR gửi đồng thời. |
| Nhật ký kiểm toán (Audit Log) | Ghi BudgetTransaction bất biến + AuditLog. |
| Thông báo (Notifications) | Cảnh báo tới Finance Officer & Trưởng phòng khi tiêu thụ đạt ngưỡng cảnh báo. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock SELECT FOR UPDATE trên bản ghi budgets. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-14, DIAG-SEQ-06, DIAG-SEQ-01, DIAG-UC-02 |
| Entity liên quan (Related Entities) | ENT-017, ENT-018, ENT-019 |
| API liên quan (Related APIs) | API-BUD-003, API-BUD-004 |
| Test Case liên quan (Related Test Cases) | TC-BUD-003, TC-BUD-004, TC-CONC-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Không thể xảy ra vượt ngân sách khi hai PR gửi cùng một mili-giây. |

---

<!-- pdf-page: 182 -->
#### [Trang 182 / 687]


![Hình 44. Sơ đồ tuần tự [MOD-04]: Kỳ Ngân sách, Phân bổ, Kiểm tra Khả dụng và Điều chỉnh Sổ cái (UC-09, UC-10) [DIAG-SEQ-06]](./assets/DIAG-SEQ-06_fig044.jpeg)

**Hình 44. Sơ đồ tuần tự [MOD-04]: Kỳ Ngân sách, Phân bổ, Kiểm tra Khả dụng và Điều chỉnh Sổ cái (UC-09, UC-10) [DIAG-SEQ-06]**

### 6.3.3. Cụm chức năng 3: Quản lý Nhà cung cấp và Danh mục (Supplier & Catalog – MOD-05, MOD-06)

Bao phủ nhà cung cấp tự đăng ký, mời chống trùng MST và quản lý BuyerSupplier (UC-11..UC-13 – trạng thái DIAG-SM-10 Mục 6.2.5; nhúng DIAG-SEQ-07 dưới UC-13) cùng danh mục sản phẩm/dịch vụ chuẩn, nội bộ và liên kết NCC (UC-14 – trạng thái DIAG-SM-15 Mục 6.2.6; nhúng DIAG-SEQ-15 dưới UC-14).

---

<!-- pdf-page: 183 -->
#### [Trang 183 / 687]


![Hình 45. Sơ đồ Use Case Quản lý Nhà cung cấp và Danh mục (MOD-05, MOD-06) [DIAG-UC-03]](./assets/DIAG-UC-03_fig045.jpeg)

**Hình 45. Sơ đồ Use Case Quản lý Nhà cung cấp và Danh mục (MOD-05, MOD-06) [DIAG-UC-03]**

**Bảng 93. Đặc tả Use Case UC-11 – Nhà cung cấp tự đăng ký và hoàn thiện hồ sơ (Supplier Self-Registration & Profile Setup)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-11 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-11 |
| Tên Use Case (Use Case Name) | Nhà cung cấp tự đăng ký và hoàn thiện hồ sơ (Supplier Self-Registration & Profile Setup) |
| Module (Module) | MOD-05 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Supplier |
| Tác nhân phụ (Secondary Actor) | Document Service, Notification Service |
| Mô tả (Description) | Nhà cung cấp tự tạo tài khoản trên Supplier Portal, khai báo pháp nhân, liên hệ, địa chỉ, ngành hàng và tải hồ sơ pháp lý. |
| Sự kiện kích hoạt (Trigger) | Nhà cung cấp truy cập cổng tự đăng ký trên Procurement Hub. |
| Điều kiện tiên quyết (Preconditions) | Email tài khoản chưa tồn tại; tổ hợp (country_code, tax_code) chưa đăng ký trước đó (nếu trùng phải hướng dẫn dùng luồng xác nhận/liên kết). |
| Đầu vào (Inputs) | legal_name, tax_code, country_code, email, password, contacts[], addresses[], categories[], legal_documents[]. |
| Kiểm tra dữ liệu (Validation Rules) | Mã số thuế và email hợp lệ; tệp giấy phép kinh doanh định dạng PDF/PNG/JPG đúng dung lượng. |

---

<!-- pdf-page: 184 -->
#### [Trang 184 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-11 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Nhà cung cấp đăng ký tài khoản SupplierAccount và xác minh email. 2. Nhập thông tin pháp nhân Supplier (SELF_REGISTERED), liên hệ, địa chỉ và ngành hàng. 3. Tải lên tài liệu pháp lý qua Module 18 và gửi hồ sơ chờ xác minh KYB (UNDER_REVIEW). |
| Luồng thay thế (Alternative Flow) | A1: Supplier lưu nháp hồ sơ và bổ sung chứng chỉ ISO sau. |
| Luồng ngoại lệ (Exception Flow) | E1: Trùng (country_code, tax_code) đã đăng ký -> từ chối tạo hồ sơ trùng và gợi ý quy trình khôi phục quyền quản trị NCC. |
| Quy tắc nghiệp vụ (Business Rules) | BR-009, BR-010, BR-030 |
| Quyền truy cập (Authorization) | Public registration + PERM-SUP-PORTAL after login. |
| Phạm vi dữ liệu (Data Scope) | Supplier Scope |
| Thay đổi trạng thái (State Changes) | Supplier.kyb_status: UNVERIFIED -> UNDER_REVIEW |
| Dữ liệu đầu ra (Output Data) | supplier_id, supplier_global_code |
| Điều kiện sau thực hiện (Postconditions) | Hồ sơ NCC hoàn thiện tồn tại độc lập, sẵn sàng được thẩm định hoặc mời bởi các Buyer. |
| Nhật ký kiểm toán (Audit Log) | Ghi SUPPLIER_SELF_REGISTERED. |
| Thông báo (Notifications) | Thông báo xác nhận đã tiếp nhận hồ sơ. |
| Xử lý đồng thời (Concurrency) | Unique constraint (country_code, tax_code) trên bảng suppliers. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-02, DIAG-UC-03, DIAG-SM-10, DIAG-SEQ-07 |
| Entity liên quan (Related Entities) | ENT-020, ENT-021, ENT-022, ENT-023, ENT-024, ENT-028 |
| API liên quan (Related APIs) | API-SUP-001, API-SUP-004 |
| Test Case liên quan (Related Test Cases) | TC-SUP-001, TC-SUP-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Nhà cung cấp tự đăng ký hoàn chỉnh hồ sơ mà chưa cần gắn trước với một Buyer cụ thể. |

**Bảng 94. Đặc tả Use Case UC-12 – Mời nhà cung cấp và liên kết tài khoản chống trùng (Supplier Invitation & Deduplicated Claim)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-12 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-12 |
| Tên Use Case (Use Case Name) | Mời nhà cung cấp và liên kết tài khoản chống trùng (Supplier Invitation & Deduplicated Claim) |
| Module (Module) | MOD-05 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Procurement Officer / Supplier |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Buyer mời nhà cung cấp bên ngoài qua token định danh có thời hạn và phạm vi; Supplier dùng tài khoản mới hoặc tài khoản sẵn có để chấp nhận và liên kết quan hệ BuyerSupplier. |
| Sự kiện kích hoạt (Trigger) | Procurement Officer gửi lời mời từ màn hình Quản lý NCC hoặc khi tạo RFQ. |
| Điều kiện tiên quyết (Preconditions) | Tenant đang ACTIVE. |
| Đầu vào (Inputs) | invited_email, invited_company_name, access_scope, expiry_hours, linked_rfq_id (optional). |
| Kiểm tra dữ liệu (Validation Rules) | Email hợp lệ; expires_at > NOW(). |

---

<!-- pdf-page: 185 -->
#### [Trang 185 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-12 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Buyer tạo SupplierInvitation sinh invitation_token_hash duy nhất và gửi email mời. 2. Nhà cung cấp mở liên kết mời. 3a. Nếu đã có SupplierAccount, đăng nhập xác nhận chấp nhận lời mời. 3b. Nếu chưa có, đăng ký mới hoặc hệ thống đối khớp (country_code, tax_code) với hồ sơ Supplier sẵn có. 4. Tạo/cập nhật bản ghi BuyerSupplier gắn riêng cho Tenant mời và đánh dấu Invitation = ACCEPTED. |
| Luồng thay thế (Alternative Flow) | A1: Buyer thu hồi (REVOKED) lời mời chưa chấp nhận hoặc gửi lại lời mời mới. |
| Luồng ngoại lệ (Exception Flow) | E1: Token hết hạn hoặc đã dùng -> HTTP 410 ERR-SUP-003. E2: Không khớp phạm vi RFQ nếu token chỉ giới hạn onboarding. |
| Quy tắc nghiệp vụ (Business Rules) | BR-009, BR-010 |
| Quyền truy cập (Authorization) | PERM-SUP-INVITE (Buyer) & Token claim endpoint (Supplier) |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope (Buyer) / Supplier Scope |
| Thay đổi trạng thái (State Changes) | Invitation: PENDING -> ACCEPTED; BuyerSupplier -> PENDING_APPROVAL |
| Dữ liệu đầu ra (Output Data) | invitation_id, buyer_supplier_id |
| Điều kiện sau thực hiện (Postconditions) | Quan hệ độc lập BuyerSupplier được thiết lập sạch sẽ mà không nhân bản hồ sơ Supplier. |
| Nhật ký kiểm toán (Audit Log) | Ghi SUPPLIER_INVITED, INVITATION_ACCEPTED. |
| Thông báo (Notifications) | Email mời có liên kết bảo mật và thông báo cho Buyer khi NCC xác nhận. |
| Xử lý đồng thời (Concurrency) | Optimistic/State check nguyên tử chuyển Invitation PENDING -> ACCEPTED đúng 1 lần. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-03, DIAG-UC-03, DIAG-SM-10, DIAG-SEQ-07 |
| Entity liên quan (Related Entities) | ENT-020, ENT-021, ENT-026, ENT-027 |
| API liên quan (Related APIs) | API-SUP-002, API-SUP-003 |
| Test Case liên quan (Related Test Cases) | TC-SUP-002, TC-SUP-003 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Cùng một Supplier khi được 2 Buyer mời chỉ tạo 1 bản ghi suppliers và 2 bản ghi buyer_suppliers độc lập. |

**Bảng 95. Đặc tả Use Case UC-13 – Xác minh và quản lý quan hệ BuyerSupplier độc lập (Supplier Verification & Relationship Control)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-13 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-13 |
| Tên Use Case (Use Case Name) | Xác minh và quản lý quan hệ BuyerSupplier độc lập (Supplier Verification & Relationship Control) |
| Module (Module) | MOD-05 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Procurement Manager / Platform Admin |
| Tác nhân phụ (Secondary Actor) | Procurement Officer, Notification Service |
| Mô tả (Description) | Thẩm định tài liệu pháp lý của Supplier và phê duyệt, tạm ngừng hoặc chặn quan hệ BuyerSupplier trong phạm vi riêng của từng Buyer. |
| Sự kiện kích hoạt (Trigger) | Procurement Manager xem xét hồ sơ NCC ở trạng thái PENDING_APPROVAL hoặc cần tạm ngừng/khôi phục. |

---

<!-- pdf-page: 186 -->
#### [Trang 186 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-13 |
| --- | --- |
| Điều kiện tiên quyết (Preconditions) | Hồ sơ Supplier đã có tài liệu cơ bản. |
| Đầu vào (Inputs) | buyer_supplier_id, target_status (APPROVED/SUSPENDED/BLACKLISTED), payment_terms, risk_level, reason. |
| Kiểm tra dữ liệu (Validation Rules) | Bắt buộc nhập lý do khi chuyển sang SUSPENDED hoặc BLACKLISTED; không được tác động sang Tenant khác. |
| Luồng chính (Main Flow) | 1. Người thẩm định xem tài liệu KYB (SupplierDocument) và ghi quyết định SupplierVerification. 2. Cập nhật BuyerSupplier.relationship_status thuộc đúng tenant_id hiện tại. 3. Nếu APPROVED, NCC xuất hiện trong danh sách hợp lệ để mời RFQ và lập PO của Buyer này. |
| Luồng thay thế (Alternative Flow) | A1: Tạm ngừng quan hệ SUSPENDED tại Buyer Z trong khi tại Buyer X vẫn APPROVED. |
| Luồng ngoại lệ (Exception Flow) | E1: Cố thao tác trên buyer_supplier_id của Tenant khác -> HTTP 403 ERR-PLAT-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-009, BR-011, BR-012 |
| Quyền truy cập (Authorization) | PERM-SUP-APPROVE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | Theo SM-10 (INVITED/PENDING_APPROVAL <-> APPROVED <-> SUSPENDED -> BLACKLISTED) |
| Dữ liệu đầu ra (Output Data) | BuyerSupplier DTO |
| Điều kiện sau thực hiện (Postconditions) | Trạng thái quan hệ được cô lập hoàn toàn theo từng Buyer. |
| Nhật ký kiểm toán (Audit Log) | Ghi SUPPLIER_VERIFIED, BUYER_SUPPLIER_STATUS_CHANGED. |
| Thông báo (Notifications) | Email/In-app thông báo trạng thái hợp tác tới Supplier. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking trên cả suppliers và buyer_suppliers độc lập. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-10, DIAG-SEQ-07, DIAG-UC-03 |
| Entity liên quan (Related Entities) | ENT-025, ENT-026 |
| API liên quan (Related APIs) | API-SUP-005, API-SUP-006, API-SUP-007 |
| Test Case liên quan (Related Test Cases) | TC-SUP-005, TC-SUP-006, TC-CONC-020 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Trạng thái tạm ngừng tại Buyer Z không ảnh hưởng quyền nhận RFQ/PO của Supplier đó tại Buyer X. |

---

<!-- pdf-page: 187 -->
#### [Trang 187 / 687]


![Hình 46. Sơ đồ tuần tự [MOD-05]: Mời NCC chống trùng MST, Provisioning Tài khoản và Duyệt BuyerSupplier (UC-11, UC-12, UC-13) [DIAG-SEQ-07]](./assets/DIAG-SEQ-07_fig046.jpeg)

**Hình 46. Sơ đồ tuần tự [MOD-05]: Mời NCC chống trùng MST, Provisioning Tài khoản và Duyệt BuyerSupplier (UC-11, UC-12, UC-13) [DIAG-SEQ-07]**

**Bảng 96. Đặc tả Use Case UC-14 – Quản lý danh mục sản phẩm, dịch vụ và liên kết NCC (Product/Service Catalog Management)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-14 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-14 |
| Tên Use Case (Use Case Name) | Quản lý danh mục sản phẩm, dịch vụ và liên kết NCC (Product/Service Catalog Management) |
| Module (Module) | MOD-06 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Company Admin / Procurement Manager |
| Tác nhân phụ (Secondary Actor) | Platform Admin, Procurement Officer |
| Mô tả (Description) | Quản lý danh mục dùng chung/nội bộ, đơn vị tính, thuộc tính kỹ thuật và bảng giá/mã hàng tham khảo của nhà cung cấp. |
| Sự kiện kích hoạt (Trigger) | Quản trị viên hoặc Quản lý mua sắm cập nhật danh mục chuẩn. |
| Điều kiện tiên quyết (Preconditions) | Người dùng có quyền quản trị Catalog. |
| Đầu vào (Inputs) | category_id, unit_id, item_type (PRODUCT/SERVICE), sku_code, name, attributes[], supplier_mappings[]. |
| Kiểm tra dữ liệu (Validation Rules) | SKU duy nhất trong cùng phạm vi (Shared hoặc từng Tenant); không xóa cứng mặt hàng đã nằm trong PR/PO. |
| Luồng chính (Main Flow) | 1. Chọn hoặc tạo CatalogCategory (GOODS/SERVICE) và ProductUnit. 2. Tạo CatalogItem với tenant_id (NULL cho Platform Shared, hoặc Tenant ID cho nội bộ). 3. Khai báo thuộc tính kỹ thuật và liên kết sản phẩm với nhà cung cấp (SupplierCatalogItem). |
| Luồng thay thế (Alternative Flow) | A1: Import hàng loạt danh mục nội bộ từ template chuẩn có kiểm tra lỗi dòng. |
| Luồng ngoại lệ (Exception Flow) | E1: Buyer cố sửa danh mục Shared của Platform -> HTTP 403. |
| Quy tắc nghiệp vụ (Business Rules) | BR-013 |

---

<!-- pdf-page: 188 -->
#### [Trang 188 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-14 |
| --- | --- |
| Quyền truy cập (Authorization) | PERM-CAT-MANAGE, PERM-CAT-READ |
| Phạm vi dữ liệu (Data Scope) | Platform (Shared) / Tenant Scope (Internal) |
| Thay đổi trạng thái (State Changes) | CatalogItem: active <-> inactive |
| Dữ liệu đầu ra (Output Data) | CatalogItem & SupplierCatalogItem DTOs |
| Điều kiện sau thực hiện (Postconditions) | Dữ liệu Catalog chuẩn hóa sẵn sàng cho Requester chọn khi tạo PR. |
| Nhật ký kiểm toán (Audit Log) | Ghi CATALOG_ITEM_SAVED. |
| Thông báo (Notifications) | Không bắt buộc. |
| Xử lý đồng thời (Concurrency) | Unique Index theo (COALESCE(tenant_id, zero_uuid), sku_code). |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-03, DIAG-ERD-06, DIAG-SM-15, DIAG-SEQ-15 |
| Entity liên quan (Related Entities) | ENT-031, ENT-032, ENT-033, ENT-034, ENT-035 |
| API liên quan (Related APIs) | API-CAT-001, API-CAT-002, API-CAT-003, API-CAT-004 |
| Test Case liên quan (Related Test Cases) | TC-CAT-001, TC-CAT-002, TC-CAT-003 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Buyer tạo và tìm được cả danh mục dùng chung lẫn danh mục nội bộ mà không thấy danh mục nội bộ của Tenant khác. |


![Hình 47. Sơ đồ tuần tự [MOD-06]: Quản lý Danh mục Sản phẩm/Dịch vụ chuẩn, Nội bộ và Liên kết NCC (UC-14) [DIAG-SEQ-15]](./assets/DIAG-SEQ-15_fig047.jpeg)

**Hình 47. Sơ đồ tuần tự [MOD-06]: Quản lý Danh mục Sản phẩm/Dịch vụ chuẩn, Nội bộ và Liên kết NCC (UC-14) [DIAG-SEQ-15]**

### 6.3.4. Cụm chức năng 4: Yêu cầu mua hàng, Kế hoạch và Phê duyệt (PR, Planning & Approval – MOD-07 .. MOD-09)

Bao phủ vòng đời PR (UC-15..UC-17 – DIAG-SM-01 Mục 6.2.7; nhúng DIAG-SEQ-01 dưới UC-16), kế hoạch mua sắm (UC-18 – DIAG-SM-16 Mục 6.2.8; nhúng DIAG-SEQ-16 dưới UC-18) và động cơ phê duyệt đa cấp/ủy quyền (UC-19..UC-21 – DIAG-SM-02 Mục 6.2.9; nhúng DIAG-SEQ-08 dưới UC-21).

---

<!-- pdf-page: 189 -->
#### [Trang 189 / 687]


![Hình 48. Sơ đồ Use Case Yêu cầu mua hàng, Kế hoạch và Phê duyệt (MOD-07 .. MOD-09) [DIAG-UC-04]](./assets/DIAG-UC-04_fig048.jpeg)

**Hình 48. Sơ đồ Use Case Yêu cầu mua hàng, Kế hoạch và Phê duyệt (MOD-07 .. MOD-09) [DIAG-UC-04]**

**Bảng 97. Đặc tả Use Case UC-15 – Tạo, chỉnh sửa, sao chép và hủy Yêu cầu mua hàng (Create, Edit, Clone & Cancel PR)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-15 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-15 |
| Tên Use Case (Use Case Name) | Tạo, chỉnh sửa, sao chép và hủy Yêu cầu mua hàng (Create, Edit, Clone & Cancel PR) |
| Module (Module) | MOD-07 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Requester |
| Tác nhân phụ (Secondary Actor) | Document Service |
| Mô tả (Description) | Khởi tạo Yêu cầu mua hàng với nhiều mặt hàng và tài liệu đính kèm; hỗ trợ sao chép từ PR trước đó, chỉnh sửa bản nháp hoặc hủy theo điều kiện. |
| Sự kiện kích hoạt (Trigger) | Requester chọn 'Tạo yêu cầu mua hàng' hoặc 'Sao chép PR'. |
| Điều kiện tiên quyết (Preconditions) | Requester thuộc phòng ban ACTIVE trong Tenant ACTIVE. |
| Đầu vào (Inputs) | title, department_id, delivery_branch_id, procurement_type, urgency_level, required_by_date, items[], attachment_ids[]. |
| Kiểm tra dữ liệu (Validation Rules) | Phải có >= 1 mặt hàng; requested_qty > 0; nếu là DIRECT_PURCHASE hoặc EMERGENCY bắt buộc nhập justification. |
| Luồng chính (Main Flow) | 1. Requester chọn mặt hàng từ Catalog hoặc nhập mô tả tự do, số lượng và đơn giá dự toán. 2. Đính kèm tài liệu kỹ thuật/báo giá tham khảo qua Module 18. 3. Hệ thống tính total_estimated_amount, sinh pr_number và lưu ở trạng thái DRAFT. |

---

<!-- pdf-page: 190 -->
#### [Trang 190 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-15 |
| --- | --- |
| Luồng thay thế (Alternative Flow) | A1: Sao chép PR cũ sang PR mới ở trạng thái DRAFT (reset trạng thái và số lượng phân bổ về 0). A2: Hủy PR khi đang ở DRAFT hoặc RETURNED_FOR_REVISION. |
| Luồng ngoại lệ (Exception Flow) | E1: Chỉnh sửa PR đang PENDING_APPROVAL -> HTTP 409 ERR-PR-003. E2: Lưu PR có 0 mặt hàng khi gửi duyệt -> HTTP 422 ERR-PR-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-014, BR-015, BR-016 |
| Quyền truy cập (Authorization) | PERM-PR-CREATE, PERM-PR-READ |
| Phạm vi dữ liệu (Data Scope) | Own Data Scope (Create) / Department / Tenant |
| Thay đổi trạng thái (State Changes) | DRAFT -> CANCELLED (if cancelled) |
| Dữ liệu đầu ra (Output Data) | PurchaseRequisition DTO |
| Điều kiện sau thực hiện (Postconditions) | PR lưu an toàn và sẵn sàng gửi phê duyệt. |
| Nhật ký kiểm toán (Audit Log) | Ghi PR_CREATED, PR_UPDATED, PR_CANCELLED. |
| Thông báo (Notifications) | Không phát thông báo khi còn DRAFT. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking trên purchase_requisitions. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-01, DIAG-SEQ-01, DIAG-UC-04 |
| Entity liên quan (Related Entities) | ENT-038, ENT-039, ENT-079 |
| API liên quan (Related APIs) | API-PR-001, API-PR-002, API-PR-004, API-PR-006 |
| Test Case liên quan (Related Test Cases) | TC-PR-001, TC-PR-002, TC-PR-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | PR có đầy đủ dòng hàng, tài liệu đính kèm và khóa chỉnh sửa khi không còn ở trạng thái cho phép sửa. |

**Bảng 98. Đặc tả Use Case UC-16 – Gửi phê duyệt PR kèm kiểm tra ngân sách (Submit PR with Budget Validation)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-16 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-16 |
| Tên Use Case (Use Case Name) | Gửi phê duyệt PR kèm kiểm tra ngân sách (Submit PR with Budget Validation) |
| Module (Module) | MOD-07 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Requester |
| Tác nhân phụ (Secondary Actor) | Budget Service, Approval Engine, Notification Service |
| Mô tả (Description) | Gửi PR vào quy trình phê duyệt nhiều cấp sau khi kiểm tra hợp lệ dữ liệu và giữ chỗ ngân sách nguyên tử. |
| Sự kiện kích hoạt (Trigger) | Requester nhấn 'Gửi phê duyệt (Submit)' trên một PR đang ở DRAFT hoặc RETURNED_FOR_REVISION. |
| Điều kiện tiên quyết (Preconditions) | PR có >= 1 dòng hàng; kỳ ngân sách liên quan đang OPEN; có ApprovalWorkflow phù hợp đang PUBLISHED. |
| Đầu vào (Inputs) | pr_id, Idempotency-Key header. |
| Kiểm tra dữ liệu (Validation Rules) | Tất cả mặt hàng phải hợp lệ; required_by_date >= today; số dư ngân sách khả dụng đủ theo chế độ kiểm soát. |
| Luồng chính (Main Flow) | 1. Transaction kiểm tra trạng thái PR và Idempotency-Key. 2. Khóa bi quan bản ghi Budget và thực hiện RESERVE số tiền total_estimated_amount. 3. Giải quyết phiên bản ApprovalWorkflowVersion khớp điều kiện và tạo ApprovalRequest (chặn tự duyệt). 4. Chuyển PR sang PENDING_APPROVAL, phát thông báo tới người duyệt bước 1. |

---

<!-- pdf-page: 191 -->
#### [Trang 191 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-16 |
| --- | --- |
| Luồng thay thế (Alternative Flow) | A1: Ở chế độ OVERRIDE_WITH_APPROVAL, nếu vượt ngân sách nhưng được cấu hình tuyến duyệt ngoại lệ thì đánh dấu cờ vượt ngân sách và định tuyến tới Finance/Ban lãnh đạo. |
| Luồng ngoại lệ (Exception Flow) | E1: Vượt ngân sách ở chế độ HARD_BLOCK -> Rollback toàn bộ, trả HTTP 422 ERR-BUD-001. E2: Double-click gửi 2 lần -> HTTP 409 hoặc trả kết quả Idempotent. |
| Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-007, BR-016, BR-017, BR-018 |
| Quyền truy cập (Authorization) | PERM-PR-CREATE |
| Phạm vi dữ liệu (Data Scope) | Own Data Scope |
| Thay đổi trạng thái (State Changes) | PR: DRAFT -> PENDING_APPROVAL; Budget reserved_amount += total |
| Dữ liệu đầu ra (Output Data) | PR DTO + ApprovalRequest ID |
| Điều kiện sau thực hiện (Postconditions) | PR bị khóa sửa, ngân sách được giữ chỗ, nhiệm vụ duyệt bước 1 đã giao. |
| Nhật ký kiểm toán (Audit Log) | Ghi PR_SUBMITTED, BudgetTransaction(RESERVE). |
| Thông báo (Notifications) | Email & In-app tới người duyệt bước 1. |
| Xử lý đồng thời (Concurrency) | Optimistic Lock trên PR + Pessimistic Lock trên Budget + Idempotency Key. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-04, DIAG-SEQ-01, DIAG-SM-01 |
| Entity liên quan (Related Entities) | ENT-038, ENT-017, ENT-019, ENT-044, ENT-045 |
| API liên quan (Related APIs) | API-PR-003 |
| Test Case liên quan (Related Test Cases) | TC-PR-003, TC-CONC-001, TC-CONC-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Hai PR cạnh tranh ngân sách cuối cùng không bao giờ làm tổng giữ chỗ vượt quá ngân sách được cấp. |


![Hình 49. Sơ đồ tuần tự [MOD-07]: Gửi duyệt PR, Giữ chỗ Ngân sách liên dịch vụ và Outbox tới Kafka (UC-16 / SAGA-01) [DIAG-SEQ-01]](./assets/DIAG-SEQ-01_fig049.jpeg)

**Hình 49. Sơ đồ tuần tự [MOD-07]: Gửi duyệt PR, Giữ chỗ Ngân sách liên dịch vụ và Outbox tới Kafka (UC-16 / SAGA-01) [DIAG-SEQ-01]**

**Bảng 99. Đặc tả Use Case UC-17 – Tách một PR đã duyệt thành nhiều RFQ hoặc PO (Split PR into Multiple RFQs / POs)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-17 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-17 |
| Tên Use Case (Use Case Name) | Tách một PR đã duyệt thành nhiều RFQ hoặc PO (Split PR into Multiple RFQs / POs) |
| Module (Module) | MOD-07 |
| Mức ưu tiên (Priority) | Critical |

---

<!-- pdf-page: 192 -->
#### [Trang 192 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-17 |
| --- | --- |
| Tác nhân chính (Primary Actor) | Procurement Officer |
| Tác nhân phụ (Secondary Actor) | Budget Service |
| Mô tả (Description) | Phân chia các dòng hàng hoặc tách một phần số lượng trên từng dòng của một PR đã APPROVED vào nhiều RFQ hoặc PO mua trực tiếp khác nhau. |
| Sự kiện kích hoạt (Trigger) | Procurement Officer mở PR đã duyệt và chọn phân bổ sang các gói tìm nguồn cung. |
| Điều kiện tiên quyết (Preconditions) | PR ở trạng thái APPROVED hoặc PARTIALLY_SOURCED; còn dòng hàng có requested_qty - sourced_qty > 0. |
| Đầu vào (Inputs) | pr_id, allocations[{pr_item_id, target_type (RFQ\|DIRECT_PO), target_id, allocate_qty}]. |
| Kiểm tra dữ liệu (Validation Rules) | Với mỗi dòng: 0 < allocate_qty <= (requested_qty - sourced_qty). |
| Luồng chính (Main Flow) | 1. Khóa bi quan các dòng purchase_requisition_items liên quan. 2. Xác minh số lượng khả dụng còn lại trên từng dòng. 3. Cộng dồn sourced_qty và tạo các rfq_items (hoặc purchase_order_items) tương ứng. 4. Cập nhật trạng thái PR thành PARTIALLY_SOURCED hoặc FULLY_SOURCED. |
| Luồng thay thế (Alternative Flow) | A1: Một phần PR tạo RFQ cho 2 mặt hàng, phần còn lại tạo PO mua trực tiếp hợp lệ. |
| Luồng ngoại lệ (Exception Flow) | E1: Hai nhân viên mua sắm cùng phân bổ vượt quá requested_qty -> HTTP 409 ERR-PR-004. |
| Quy tắc nghiệp vụ (Business Rules) | BR-014 |
| Quyền truy cập (Authorization) | PERM-PR-SPLIT |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | PR: APPROVED -> PARTIALLY_SOURCED -> FULLY_SOURCED |
| Dữ liệu đầu ra (Output Data) | Updated PR & Created RFQ/PO Item IDs |
| Điều kiện sau thực hiện (Postconditions) | Từng dòng PR truy vết chính xác tới nhiều RFQ/PO mà không bao giờ bị phân bổ trùng quá số lượng duyệt. |
| Nhật ký kiểm toán (Audit Log) | Ghi PR_ALLOCATED_TO_SOURCING. |
| Thông báo (Notifications) | Thông báo cho Requester về tiến độ xử lý PR. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock SELECT FOR UPDATE trên purchase_requisition_items. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-04, DIAG-ERD-07, DIAG-SM-01, DIAG-SEQ-01 |
| Entity liên quan (Related Entities) | ENT-038, ENT-039, ENT-050, ENT-063 |
| API liên quan (Related APIs) | API-PR-005 |
| Test Case liên quan (Related Test Cases) | TC-PR-005, TC-CONC-005 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Tổng số lượng chia qua tất cả các RFQ/PO luôn nhỏ hơn hoặc bằng requested_qty. |

**Bảng 100. Đặc tả Use Case UC-18 – Lập và quản lý kế hoạch mua sắm (Purchase Plan Creation & Consolidation)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-18 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-18 |
| Tên Use Case (Use Case Name) | Lập và quản lý kế hoạch mua sắm (Purchase Plan Creation & Consolidation) |
| Module (Module) | MOD-08 |

---

<!-- pdf-page: 193 -->
#### [Trang 193 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-18 |
| --- | --- |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Procurement Officer / Procurement Manager |
| Tác nhân phụ (Secondary Actor) | Approval Engine |
| Mô tả (Description) | Gom nhóm nhiều nhu cầu từ các PR đã duyệt theo kỳ ngân sách và danh mục để lập Kế hoạch mua sắm tập trung. |
| Sự kiện kích hoạt (Trigger) | Procurement Officer khởi tạo kế hoạch mua sắm định kỳ. |
| Điều kiện tiên quyết (Preconditions) | Có PR đã APPROVED hoặc dự kiến nhu cầu thuộc kỳ ngân sách đang OPEN. |
| Đầu vào (Inputs) | title, budget_period_id, planned_start_date, planned_end_date, items[{pr_item_id, catalog_item_id, planned_qty, estimated_amount}]. |
| Kiểm tra dữ liệu (Validation Rules) | planned_start_date <= planned_end_date; mỗi planned_qty > 0. |
| Luồng chính (Main Flow) | 1. Tạo PurchasePlan và chọn các dòng PR đã duyệt cần gom nhóm. 2. Hệ thống tính tổng dự toán ngân sách kế hoạch. 3. Trình phê duyệt kế hoạch qua Approval Workflow nếu vượt ngưỡng. 4. Sau khi duyệt, chuyển sang tạo RFQ tập trung theo kế hoạch. |
| Luồng thay thế (Alternative Flow) | A1: Theo dõi tiến độ kế hoạch dựa trên số lượng dòng đã mở RFQ/PO. |
| Luồng ngoại lệ (Exception Flow) | E1: Ngày kết thúc nhỏ hơn ngày bắt đầu -> HTTP 400. |
| Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-014, BR-017 |
| Quyền truy cập (Authorization) | PERM-PLAN-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | DRAFT -> PENDING_APPROVAL -> APPROVED -> IN_PROGRESS -> COMPLETED |
| Dữ liệu đầu ra (Output Data) | PurchasePlan DTO |
| Điều kiện sau thực hiện (Postconditions) | Nhu cầu phân tán được gom nhóm hiệu quả để tăng sức thương lượng khi mở RFQ. |
| Nhật ký kiểm toán (Audit Log) | Ghi PURCHASE_PLAN_SAVED. |
| Thông báo (Notifications) | Thông báo trình duyệt kế hoạch. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking trên purchase_plans. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-04, DIAG-ERD-07, DIAG-SM-16, DIAG-SEQ-16 |
| Entity liên quan (Related Entities) | ENT-036, ENT-037, ENT-044 |
| API liên quan (Related APIs) | API-PLAN-001, API-PLAN-002, API-PLAN-003 |
| Test Case liên quan (Related Test Cases) | TC-PLAN-001, TC-PLAN-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Kế hoạch liên kết chuẩn xác với từng dòng PR nguồn và cập nhật tiến độ thực hiện theo RFQ/PO. |

---

<!-- pdf-page: 194 -->
#### [Trang 194 / 687]


![Hình 50. Sơ đồ tuần tự [MOD-08]: Lập Kế hoạch Mua sắm, Gom nhu cầu PR, Trình duyệt và Tiến độ (UC-18) [DIAG-SEQ-16]](./assets/DIAG-SEQ-16_fig050.jpeg)

**Hình 50. Sơ đồ tuần tự [MOD-08]: Lập Kế hoạch Mua sắm, Gom nhu cầu PR, Trình duyệt và Tiến độ (UC-18) [DIAG-SEQ-16]**

**Bảng 101. Đặc tả Use Case UC-19 – Cấu hình và phát hành phiên bản quy trình phê duyệt (Configure & Publish Approval Workflow)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-19 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-19 |
| Tên Use Case (Use Case Name) | Cấu hình và phát hành phiên bản quy trình phê duyệt (Configure & Publish Approval Workflow) |
| Module (Module) | MOD-09 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Company Admin |
| Tác nhân phụ (Secondary Actor) | Procurement Manager |
| Mô tả (Description) | Thiết lập quy trình phê duyệt đa cấp với điều kiện rẽ nhánh, chế độ tuần tự/song song và phát hành phiên bản mới bất biến. |
| Sự kiện kích hoạt (Trigger) | Company Admin mở trình thiết kế Approval Workflow. |
| Điều kiện tiên quyết (Preconditions) | Tenant đang ACTIVE. |
| Đầu vào (Inputs) | workflow_code, target_entity_type, steps[{step_order, completion_mode, assignee_strategy, allow_self_approval=false}], rules[]. |
| Kiểm tra dữ liệu (Validation Rules) | Phải có >= 1 bước; step_order liên tiếp; nếu assignee_strategy=SPECIFIC_USER thì user phải ACTIVE trong Tenant. |
| Luồng chính (Main Flow) | 1. Admin tạo ApprovalWorkflow hoặc mở bản nháp ApprovalWorkflowVersion mới. 2. Cấu hình từng ApprovalStep (tuần tự theo order, song song nhiều người theo ALL_PARALLEL hoặc ANY_ONE) và ApprovalRule điều kiện. 3. Phát hành (PUBLISHED) phiên bản mới; các hồ sơ đang chạy vẫn giữ nguyên phiên bản cũ. |
| Luồng thay thế (Alternative Flow) | A1: Nhân bản phiên bản đã phát hành thành bản nháp mới để chỉnh sửa ngưỡng tiền. |

---

<!-- pdf-page: 195 -->
#### [Trang 195 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-19 |
| --- | --- |
| Luồng ngoại lệ (Exception Flow) | E1: Cấu hình bước không có người duyệt hợp lệ -> HTTP 422. |
| Quy tắc nghiệp vụ (Business Rules) | BR-017, BR-018 |
| Quyền truy cập (Authorization) | PERM-APR-CONFIG |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | WorkflowVersion: DRAFT -> PUBLISHED -> ARCHIVED |
| Dữ liệu đầu ra (Output Data) | ApprovalWorkflowVersion DTO |
| Điều kiện sau thực hiện (Postconditions) | Quy trình mới áp dụng cho các yêu cầu gửi sau thời điểm phát hành mà không làm hỏng hồ sơ đang chờ. |
| Nhật ký kiểm toán (Audit Log) | Ghi WORKFLOW_PUBLISHED. |
| Thông báo (Notifications) | Không bắt buộc. |
| Xử lý đồng thời (Concurrency) | Version increment transaction trên approval_workflow_versions. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-04, DIAG-ERD-08, DIAG-SM-02, DIAG-SEQ-08 |
| Entity liên quan (Related Entities) | ENT-040, ENT-041, ENT-042, ENT-043 |
| API liên quan (Related APIs) | API-APR-001, API-APR-002 |
| Test Case liên quan (Related Test Cases) | TC-APR-001 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Chỉnh sửa và phát hành v2 không làm đổi chuỗi bước của PR đang chờ duyệt trên v1. |

**Bảng 102. Đặc tả Use Case UC-20 – Thực hiện quyết định phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi (Process Approval Decision)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-20 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-20 |
| Tên Use Case (Use Case Name) | Thực hiện quyết định phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi (Process Approval Decision) |
| Module (Module) | MOD-09 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Approver / Submitter |
| Tác nhân phụ (Secondary Actor) | Budget Service, Notification Service |
| Mô tả (Description) | Người phê duyệt thực hiện Approve, Reject hoặc Request Revision; người gửi thực hiện Withdraw trước khi kết thúc. |
| Sự kiện kích hoạt (Trigger) | Approver mở danh sách việc cần duyệt hoặc Submitter bấm Thu hồi. |
| Điều kiện tiên quyết (Preconditions) | ApprovalRequest đang ở trạng thái IN_PROGRESS; người thao tác là assignee_user_id (hoặc người nhận ủy quyền hợp lệ) đang PENDING ở bước hiện tại. |
| Đầu vào (Inputs) | approval_request_id, action_type (APPROVE\|REJECT\|REQUEST_REVISION\|WITHDRAW), comment. |
| Kiểm tra dữ liệu (Validation Rules) | Bắt buộc nhập comment khi REJECT hoặc REQUEST_REVISION; bắt buộc actor_user_id != submitter_id khi allow_self_approval=FALSE. |

---

<!-- pdf-page: 196 -->
#### [Trang 196 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-20 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Khóa bi quan bản ghi ApprovalRequest. 2. Kiểm tra quy tắc chống tự phê duyệt và xác thực người dùng là assignee bước hiện tại (hoặc ủy quyền hợp lệ). 3. Ghi bản ghi ApprovalAction bất biến. 4. Nếu APPROVE: kiểm tra chế độ bước (ANY_ONE hoàn tất bước ngay; ALL_PARALLEL đợi đủ mọi assignee). 5. Nếu hoàn tất bước cuối -> chuyển APPROVED và phát Domain Event kích hoạt chứng từ đích; nếu REJECT/REQUEST_REVISION/WITHDRAW - > giải phóng giữ chỗ ngân sách PR. |
| Luồng thay thế (Alternative Flow) | A1: Bước ALL_PARALLEL có 2 người, người 1 duyệt -> vẫn ở bước hiện tại chờ người 2. |
| Luồng ngoại lệ (Exception Flow) | E1: Submitter cố tự duyệt qua quyền hoặc ủy quyền -> HTTP 403 ERR-APR-001. E2: Hai người cùng duyệt bước ANY_ONE -> người sau nhận HTTP 409 ERR-APR-002. |
| Quy tắc nghiệp vụ (Business Rules) | BR-008, BR-016, BR-018 |
| Quyền truy cập (Authorization) | PERM-APR-DECIDE |
| Phạm vi dữ liệu (Data Scope) | Transaction Scope |
| Thay đổi trạng thái (State Changes) | Theo SM-02 (IN_PROGRESS -> APPROVED/REJECTED/CHANGES_REQUESTED/WITHDRAWN) |
| Dữ liệu đầu ra (Output Data) | ApprovalRequest & Target Status DTO |
| Điều kiện sau thực hiện (Postconditions) | Trạng thái chứng từ gốc và giữ chỗ ngân sách đồng bộ hoàn toàn với quyết định duyệt. |
| Nhật ký kiểm toán (Audit Log) | Ghi ApprovalAction + AuditLog. |
| Thông báo (Notifications) | Thông báo tới người bước tiếp theo hoặc người gửi kết quả cuối cùng. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock SELECT FOR UPDATE trên approval_requests. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-05, DIAG-SM-02, DIAG-SEQ-08, DIAG-UC-04 |
| Entity liên quan (Related Entities) | ENT-044, ENT-045, ENT-046 |
| API liên quan (Related APIs) | API-APR-003, API-APR-004 |
| Test Case liên quan (Related Test Cases) | TC-APR-002, TC-CONC-002, TC-SEC-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Chống tự duyệt tuyệt đối; hoàn thành bước ANY_ONE đúng 1 lần khi 2 người bấm cùng lúc. |

**Bảng 103. Đặc tả Use Case UC-21 – Thiết lập ủy quyền và thay thế người phê duyệt (Approval Delegation & Reassignment)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-21 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-21 |
| Tên Use Case (Use Case Name) | Thiết lập ủy quyền và thay thế người phê duyệt (Approval Delegation & Reassignment) |
| Module (Module) | MOD-09 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Approver / Company Admin |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Cấu hình ủy quyền phê duyệt trong khoảng thời gian cụ thể hoặc thay thế người duyệt cho các yêu cầu đang bị kẹt. |
| Sự kiện kích hoạt (Trigger) | Approver chuẩn bị nghỉ phép thiết lập ủy quyền hoặc Company Admin thay thế người duyệt. |

---

<!-- pdf-page: 197 -->
#### [Trang 197 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-21 |
| --- | --- |
| Điều kiện tiên quyết (Preconditions) | Người ủy quyền và người nhận ủy quyền cùng thuộc Tenant ACTIVE. |
| Đầu vào (Inputs) | delegator_user_id, delegatee_user_id, start_at, end_at, reason (hoặc approval_assignee_id -> new_user_id). |
| Kiểm tra dữ liệu (Validation Rules) | delegator != delegatee; start_at < end_at; phát hiện và chặn chuỗi ủy quyền vòng (A -> B -> A). |
| Luồng chính (Main Flow) | 1. Kiểm tra tính hợp lệ và không vòng lặp của chuỗi ủy quyền. 2. Lưu ApprovalDelegation và tự động áp dụng khi sinh ApprovalAssignee mới (nếu người nhận ủy quyền không phải submitter_id). 3. Trường hợp thay thế khẩn cấp, Admin chuyển assignee đang PENDING sang người mới và ghi ApprovalAction(REASSIGN). |
| Luồng thay thế (Alternative Flow) | A1: Người ủy quyền hủy sớm hiệu lực ủy quyền khi quay lại làm việc. |
| Luồng ngoại lệ (Exception Flow) | E1: Tạo vòng ủy quyền hoặc ủy quyền dẫn đến người tạo tự duyệt chứng từ mình -> HTTP 422 / bị bỏ qua ở bước gán assignee. |
| Quy tắc nghiệp vụ (Business Rules) | BR-018, BR-019 |
| Quyền truy cập (Authorization) | PERM-APR-DECIDE / PERM-APR-CONFIG |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | ApprovalDelegation active/inactive; Assignee updated |
| Dữ liệu đầu ra (Output Data) | Delegation DTO |
| Điều kiện sau thực hiện (Postconditions) | Quy trình phê duyệt không bị tắc nghẽn khi nhân sự vắng mặt nhưng vẫn giữ nguyên kỷ luật kiểm soát. |
| Nhật ký kiểm toán (Audit Log) | Ghi APPROVAL_DELEGATED, APPROVAL_REASSIGNED. |
| Thông báo (Notifications) | Thông báo tới người nhận ủy quyền/thay thế. |
| Xử lý đồng thời (Concurrency) | Kiểm tra đồ thị chu trình ủy quyền trước khi commit. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-04, DIAG-ERD-08, DIAG-SM-02, DIAG-SEQ-08 |
| Entity liên quan (Related Entities) | ENT-045, ENT-047, ENT-046 |
| API liên quan (Related APIs) | API-APR-005, API-APR-006 |
| Test Case liên quan (Related Test Cases) | TC-APR-003, TC-SEC-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Người nhận ủy quyền duyệt được nhiệm vụ trong hạn và vẫn không thể duyệt đơn do chính mình tạo. |

---

<!-- pdf-page: 198 -->
#### [Trang 198 / 687]


![Hình 51. Sơ đồ tuần tự [MOD-09]: Phê duyệt Đa cấp, Ủy quyền, Chống tự phê duyệt và Bù trừ Ngân sách (UC-19, UC-20, UC-21) [DIAG-SEQ-08]](./assets/DIAG-SEQ-08_fig051.jpeg)

**Hình 51. Sơ đồ tuần tự [MOD-09]: Phê duyệt Đa cấp, Ủy quyền, Chống tự phê duyệt và Bù trừ Ngân sách (UC-19, UC-20, UC-21) [DIAG-SEQ-08]**

### 6.3.5. Cụm chức năng 5: Tìm nguồn cung, RFQ, Báo giá và Lựa chọn nhà cung cấp (Sourcing, RFQ, Quotation & Award – MOD-10 .. MOD-12)

Bao phủ tạo/phát hành/gia hạn/hỏi đáp RFQ (UC-22, UC-23 – DIAG-SM-03 Mục 6.2.10; nhúng DIAG-SEQ-17 dưới UC-23), nộp và cập nhật phiên bản báo giá NCC (UC-24 – DIAG-SM-04 Mục 6.2.11; nhúng DIAG-SEQ-02 dưới UC-24), chấm điểm trọng số và Split Award (UC-25, UC-26 – DIAG-SM-17 Mục 6.2.12; nhúng DIAG-SEQ-09 dưới UC-26).


![Hình 52. Sơ đồ Use Case Tìm nguồn cung, RFQ, Báo giá và Lựa chọn NCC (MOD-10 .. MOD-12) [DIAG-UC-05]](./assets/DIAG-UC-05_fig052.jpeg)

**Hình 52. Sơ đồ Use Case Tìm nguồn cung, RFQ, Báo giá và Lựa chọn NCC (MOD-10 .. MOD-12) [DIAG-UC-05]**

**Bảng 104. Đặc tả Use Case UC-22 – Tạo và phát hành RFQ cho nhiều nhà cung cấp (Create & Publish Multi-Supplier RFQ)**

Trường đặc tả (Use Case Field) Nội dung đặc tả – UC-22

---

<!-- pdf-page: 199 -->
#### [Trang 199 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-22 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-22 |
| Tên Use Case (Use Case Name) | Tạo và phát hành RFQ cho nhiều nhà cung cấp (Create & Publish Multi-Supplier RFQ) |
| Module (Module) | MOD-10 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Procurement Officer |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Khởi tạo Yêu cầu báo giá từ một/nhiều PR đã duyệt hoặc Kế hoạch mua sắm, mời nhiều nhà cung cấp đạt chuẩn và phát hành. |
| Sự kiện kích hoạt (Trigger) | Procurement Officer tạo RFQ mới từ nhu cầu đã duyệt. |
| Điều kiện tiên quyết (Preconditions) | Các dòng PR nguồn đã APPROVED và còn lượng chưa phân bổ; các nhà cung cấp mời phải có BuyerSupplier.relationship_status == APPROVED. |
| Đầu vào (Inputs) | title, submission_deadline, allow_partial_quotation, items[{pr_item_id, requested_qty, description}], buyer_supplier_ids[], attachment_ids[]. |
| Kiểm tra dữ liệu (Validation Rules) | submission_deadline > NOW(); có >= 1 dòng hàng và >= 1 nhà cung cấp APPROVED. |
| Luồng chính (Main Flow) | 1. Lưu bản nháp RFQ và phân bổ số lượng từ các purchase_requisition_items (khóa bi quan). 2. Gán danh sách rfq_suppliers và kiểm tra mọi NCC đều có quan hệ APPROVED. 3. Nhấn Phát hành (PUBLISHED): tạo RFQVersion v1, khóa cấu trúc cơ bản và gửi email + thông báo Supplier Portal cho từng NCC được mời. |
| Luồng thay thế (Alternative Flow) | A1: Mời thêm NCC mới thông qua UC-12 nếu chưa có trong danh sách NCC đã duyệt. |
| Luồng ngoại lệ (Exception Flow) | E1: Chọn NCC đang PENDING_APPROVAL hoặc SUSPENDED -> HTTP 422 ERR-SUP-002. E2: Deadline <= hiện tại -> HTTP 422 ERR-RFQ-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-011, BR-014, BR-020 |
| Quyền truy cập (Authorization) | PERM-RFQ-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | RFQ: DRAFT -> PUBLISHED; PR: -> PARTIALLY/FULLY_SOURCED |
| Dữ liệu đầu ra (Output Data) | RFQ & RFQVersion v1 DTO |
| Điều kiện sau thực hiện (Postconditions) | Chỉ các NCC được mời mới nhìn thấy RFQ này trên Supplier Portal. |
| Nhật ký kiểm toán (Audit Log) | Ghi RFQ_CREATED, RFQ_PUBLISHED. |
| Thông báo (Notifications) | Email & In-app mời báo giá kèm hạn nộp tới các NCC được chọn. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock trên purchase_requisition_items khi phân bổ lượng. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-06, DIAG-SM-03, DIAG-SEQ-17, DIAG-UC-05 |
| Entity liên quan (Related Entities) | ENT-048, ENT-049, ENT-050, ENT-051 |
| API liên quan (Related APIs) | API-RFQ-001, API-RFQ-002 |
| Test Case liên quan (Related Test Cases) | TC-RFQ-001, TC-CONC-005 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | RFQ phát hành đúng danh sách NCC hợp lệ; NCC không được mời không thể xem RFQ. |

---

<!-- pdf-page: 200 -->
#### [Trang 200 / 687]

**Bảng 105. Đặc tả Use Case UC-23 – Gia hạn, làm rõ, đóng và hủy RFQ (RFQ Extension, Clarification, Closure & Cancellation)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-23 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-23 |
| Tên Use Case (Use Case Name) | Gia hạn, làm rõ, đóng và hủy RFQ (RFQ Extension, Clarification, Closure & Cancellation) |
| Module (Module) | MOD-10 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Procurement Officer / Supplier |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Quản lý vòng đời RFQ sau khi phát hành: trao đổi làm rõ Q&A, gia hạn thời hạn/sửa phụ lục (tạo phiên bản mới), đóng thầu hoặc hủy RFQ. |
| Sự kiện kích hoạt (Trigger) | Có câu hỏi từ Supplier, cần gia hạn thời gian nộp, hết hạn đóng thầu hoặc hủy nhu cầu. |
| Điều kiện tiên quyết (Preconditions) | RFQ ở trạng thái PUBLISHED hoặc EXTENDED (hoặc CLOSED nếu hủy trước khi trao thầu). |
| Đầu vào (Inputs) | rfq_id, new_deadline + reason (gia hạn), question/answer + visibility (làm rõ), hoặc cancel_reason. |
| Kiểm tra dữ liệu (Validation Rules) | Gia hạn bắt buộc new_deadline > current_deadline và có lý do; hủy bắt buộc nhập cancel_reason. |
| Luồng chính (Main Flow) | 1. Khi có câu hỏi làm rõ (RFQClarification), Buyer trả lời riêng hoặc công bố ALL_INVITED tới mọi NCC được mời. 2. Khi gia hạn/sửa phụ lục: cập nhật submission_deadline, tăng current_version_number, lưu chụp RFQVersion mới và chuyển trạng thái EXTENDED. 3. Khi đóng (CLOSED) tự động theo scheduler hoặc thủ công: khóa nhận báo giá mới. 4. Nếu hủy (CANCELLED): giải phóng sourced_qty về lại các dòng PR nguồn. |
| Luồng thay thế (Alternative Flow) | A1: Job định kỳ tự động chuyển RFQ quá submission_deadline sang CLOSED. |
| Luồng ngoại lệ (Exception Flow) | E1: Hủy RFQ đã phát sinh SupplierAward đã duyệt -> HTTP 409. |
| Quy tắc nghiệp vụ (Business Rules) | BR-012, BR-020 |
| Quyền truy cập (Authorization) | PERM-RFQ-MANAGE / PERM-RFQ-SUP-VIEW |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope / Invited Supplier Scope |
| Thay đổi trạng thái (State Changes) | PUBLISHED <-> EXTENDED -> CLOSED; -> CANCELLED |
| Dữ liệu đầu ra (Output Data) | RFQVersion / Clarification DTO |
| Điều kiện sau thực hiện (Postconditions) | Mọi NCC được mời nhận cập nhật minh bạch và đồng bộ. |
| Nhật ký kiểm toán (Audit Log) | Ghi RFQ_EXTENDED, RFQ_CLARIFICATION_POSTED, RFQ_CLOSED, RFQ_CANCELLED. |
| Thông báo (Notifications) | Thông báo tức thì tới toàn bộ NCC được mời khi có phụ lục/gia hạn/hủy. |
| Xử lý đồng thời (Concurrency) | Optimistic Lock trên rfqs + kiểm tra giờ máy chủ UTC. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-03, DIAG-SEQ-17, DIAG-UC-05 |
| Entity liên quan (Related Entities) | ENT-048, ENT-049, ENT-052 |
| API liên quan (Related APIs) | API-RFQ-003, API-RFQ-004, API-RFQ-005 |
| Test Case liên quan (Related Test Cases) | TC-RFQ-002, TC-RFQ-003, TC-RFQ-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Phụ lục sửa RFQ sinh version mới và gửi thông báo; hủy RFQ trả lại đủ số lượng chưa dùng cho PR. |

---

<!-- pdf-page: 201 -->
#### [Trang 201 / 687]


![Hình 53. Sơ đồ tuần tự [MOD-10]: Tạo, Phát hành, Gia hạn và Hỏi đáp RFQ phân bổ chặt từ PR (UC-22, UC-23) [DIAG-SEQ-17]](./assets/DIAG-SEQ-17_fig053.jpeg)

**Hình 53. Sơ đồ tuần tự [MOD-10]: Tạo, Phát hành, Gia hạn và Hỏi đáp RFQ phân bổ chặt từ PR (UC-22, UC-23) [DIAG-SEQ-17]**

**Bảng 106. Đặc tả Use Case UC-24 – Nhà cung cấp lập, nộp, cập nhật phiên bản và rút báo giá (Submit, Revise & Withdraw Quotation)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-24 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-24 |
| Tên Use Case (Use Case Name) | Nhà cung cấp lập, nộp, cập nhật phiên bản và rút báo giá (Submit, Revise & Withdraw Quotation) |
| Module (Module) | MOD-11 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Supplier |
| Tác nhân phụ (Secondary Actor) | Document Service, Notification Service |
| Mô tả (Description) | Nhà cung cấp được mời xem RFQ, lập báo giá đầy đủ hoặc một phần mặt hàng, nộp nhiều phiên bản trước hạn và rút báo giá hợp lệ. |
| Sự kiện kích hoạt (Trigger) | Supplier mở một RFQ được mời trên Supplier Portal. |
| Điều kiện tiên quyết (Preconditions) | Supplier nằm trong rfq_suppliers; RFQ ở trạng thái PUBLISHED hoặc EXTENDED; server_now <= rfq.submission_deadline. |
| Đầu vào (Inputs) | rfq_id, items[{rfq_item_id, quoted_qty, unit_price, discount_pct, tax_rate_pct, lead_time_days}], payment_terms, validity_until, attachment_ids[]. |
| Kiểm tra dữ liệu (Validation Rules) | Nếu rfq.allow_partial_quotation == FALSE bắt buộc báo đủ tất cả dòng hàng RFQ; unit_price >= 0; quoted_qty > 0. |
| Luồng chính (Main Flow) | 1. Kiểm tra tư cách được mời (rfq_suppliers) và thời hạn nộp thực tế trên server. 2. Tính toán tổng tiền từng dòng và tổng báo giá bằng số thập phân chính xác. 3. Khi nhấn Submit: tạo bản ghi QuotationVersion bất biến tăng tuần tự (v1, v2...) và cập nhật Quotation.current_version_id. 4. Cập nhật rfq_suppliers.response_status = QUOTED. |
| Luồng thay thế (Alternative Flow) | A1: Cập nhật báo giá trước hạn chót -> tạo QuotationVersion mới, trạng thái REVISED. A2: Rút báo giá (WITHDRAWN) trước khi RFQ đóng/chuyển đánh giá. |
| Luồng ngoại lệ (Exception Flow) | E1: Nộp sau submission_deadline -> HTTP 422 ERR-RFQ-002. E2: Supplier không được mời cố gọi API -> HTTP 403 ERR-QUO-001. E3: Supplier cố xem báo giá của đối thủ -> HTTP 403 ERR-SUP-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-012, BR-021 |

---

<!-- pdf-page: 202 -->
#### [Trang 202 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-24 |
| --- | --- |
| Quyền truy cập (Authorization) | PERM-QUO-SUBMIT |
| Phạm vi dữ liệu (Data Scope) | Supplier Scope (Own Quotations Only) |
| Thay đổi trạng thái (State Changes) | DRAFT -> SUBMITTED -> REVISED -> WITHDRAWN |
| Dữ liệu đầu ra (Output Data) | Quotation & QuotationVersion DTO |
| Điều kiện sau thực hiện (Postconditions) | Báo giá và các phiên bản lịch sử được lưu an toàn, cách ly hoàn toàn với đối thủ. |
| Nhật ký kiểm toán (Audit Log) | Ghi QUOTATION_SUBMITTED, QUOTATION_REVISED, QUOTATION_WITHDRAWN. |
| Thông báo (Notifications) | Xác nhận nộp thành công cho Supplier; thông báo cho Buyer (không lộ giá trước khi đóng thầu nếu cấu hình niêm phong). |
| Xử lý đồng thời (Concurrency) | Idempotency-Key + Lock bản ghi quotations + UNIQUE(quotation_id, version_number). |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-06, DIAG-SEQ-02, DIAG-SM-04 |
| Entity liên quan (Related Entities) | ENT-053, ENT-054, ENT-055, ENT-079 |
| API liên quan (Related APIs) | API-QUO-001, API-QUO-002, API-QUO-003, API-QUO-004 |
| Test Case liên quan (Related Test Cases) | TC-QUO-001, TC-QUO-002, TC-CONC-006, TC-SEC-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Không thể nộp sau hạn; các phiên bản cũ còn nguyên để đối chiếu; đối thủ không thể xem bất kỳ dữ liệu nào của nhau. |


![Hình 54. Sơ đồ tuần tự [MOD-11]: Phát hành RFQ liên dịch vụ và Nhà cung cấp nộp Báo giá (UC-22, UC-24) [DIAG-SEQ-02]](./assets/DIAG-SEQ-02_fig054.jpeg)

**Hình 54. Sơ đồ tuần tự [MOD-11]: Phát hành RFQ liên dịch vụ và Nhà cung cấp nộp Báo giá (UC-22, UC-24) [DIAG-SEQ-02]**

**Bảng 107. Đặc tả Use Case UC-25 – So sánh và chấm điểm đánh giá báo giá (Quotation Comparison & Weighted Scoring)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-25 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-25 |
| Tên Use Case (Use Case Name) | So sánh và chấm điểm đánh giá báo giá (Quotation Comparison & Weighted Scoring) |
| Module (Module) | MOD-12 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Procurement Officer / Procurement Manager |
| Tác nhân phụ (Secondary Actor) | AI Service (Optional Assistant) |
| Mô tả (Description) | Mở bảng so sánh báo giá từ nhiều Supplier, thiết lập tiêu chí có trọng số và chấm điểm trên đúng phiên bản báo giá đã khóa. |

---

<!-- pdf-page: 203 -->
#### [Trang 203 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-25 |
| --- | --- |
| Sự kiện kích hoạt (Trigger) | RFQ chuyển sang trạng thái CLOSED / EVALUATING và có ít nhất 1 báo giá hợp lệ. |
| Điều kiện tiên quyết (Preconditions) | RFQ đã khóa nộp báo giá; tổng trọng số EvaluationCriteria của RFQ bằng 100.00%. |
| Đầu vào (Inputs) | rfq_id, criteria[{criteria_type, weight_pct, max_score}], scores[{quotation_version_id, criteria_id, raw_score, rationale}]. |
| Kiểm tra dữ liệu (Validation Rules) | sum(weight_pct) == 100.00; 0 <= raw_score <= max_score; báo giá phải ở trạng thái UNDER_EVALUATION. |
| Luồng chính (Main Flow) | 1. Chuyển RFQ sang EVALUATING và các báo giá hợp lệ sang UNDER_EVALUATION. 2. Hệ thống dựng ma trận so sánh giá, thời gian giao hàng, điều khoản thanh toán và điểm hiệu suất lịch sử NCC. 3. Người chấm nhập điểm theo từng tiêu chí; Backend tính weighted_score và xếp hạng tổng hợp gắn chính xác quotation_version_id. |
| Luồng thay thế (Alternative Flow) | A1: Sử dụng Trợ lý AI tóm tắt điểm khác biệt giữa các báo giá trước khi chấm (người dùng tự chấm). |
| Luồng ngoại lệ (Exception Flow) | E1: Tổng trọng số khác 100% -> HTTP 422. E2: Chấm điểm khi RFQ chưa đóng -> HTTP 409. |
| Quy tắc nghiệp vụ (Business Rules) | BR-022 |
| Quyền truy cập (Authorization) | PERM-EVAL-SCORE, PERM-QUO-READ |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | RFQ: CLOSED -> EVALUATING; Quotation: -> UNDER_EVALUATION /SHORTLISTED |
| Dữ liệu đầu ra (Output Data) | Comparison Matrix & Ranking DTO |
| Điều kiện sau thực hiện (Postconditions) | Bảng xếp hạng minh bạch làm cơ sở cho đề xuất trao thầu. |
| Nhật ký kiểm toán (Audit Log) | Ghi QUOTATION_SCORED. |
| Thông báo (Notifications) | Không bắt buộc. |
| Xử lý đồng thời (Concurrency) | Lưu gắn quotation_version_id bất biến; đánh dấu is_stale=TRUE nếu RFQ mở gia hạn lại. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-05, DIAG-ERD-10, DIAG-SM-17, DIAG-SEQ-09 |
| Entity liên quan (Related Entities) | ENT-056, ENT-057, ENT-054 |
| API liên quan (Related APIs) | API-EVAL-001, API-EVAL-002, API-EVAL-004 |
| Test Case liên quan (Related Test Cases) | TC-EVAL-001, TC-EVAL-002, TC-CONC-007 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Điểm quy đổi trọng số tính chính xác theo công thức và luôn gắn với đúng phiên bản báo giá. |

**Bảng 108. Đặc tả Use Case UC-26 – Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award (Supplier Award & Split Award)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-26 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-26 |
| Tên Use Case (Use Case Name) | Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award (Supplier Award & Split Award) |
| Module (Module) | MOD-12 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Procurement Officer / Procurement Manager |

---

<!-- pdf-page: 204 -->
#### [Trang 204 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-26 |
| --- | --- |
| Tác nhân phụ (Secondary Actor) | Approver, Notification Service |
| Mô tả (Description) | Đề xuất trao thầu toàn bộ hoặc chia khối lượng từng hạng mục cho nhiều nhà cung cấp, ghi nhận lý do lựa chọn và trình phê duyệt. |
| Sự kiện kích hoạt (Trigger) | Quá trình chấm điểm báo giá hoàn tất. |
| Điều kiện tiên quyết (Preconditions) | RFQ đang ở trạng thái EVALUATING; chưa có SupplierAward hiệu lực khác. |
| Đầu vào (Inputs) | rfq_id, selection_rationale, award_items[{rfq_item_id, quotation_item_id, buyer_supplier_id, awarded_qty}]. |
| Kiểm tra dữ liệu (Validation Rules) | selection_rationale không được trống; với mỗi rfq_item_id, sum(awarded_qty) <= rfq_item.requested_qty và <= quotation_item.quoted_qty. |
| Luồng chính (Main Flow) | 1. Khóa bi quan dòng rfqs để chống hai người cùng chốt trao thầu. 2. Tạo SupplierAward và các dòng SupplierAwardItem (cho phép chia nhiều NCC trên cùng 1 dòng RFQ). 3. Khởi tạo ApprovalRequest phê duyệt kết quả trao thầu. 4. Khi được phê duyệt: cập nhật Quotation trúng/trượt, chuyển RFQ -> AWARDED, gửi thông báo kết quả. |
| Luồng thay thế (Alternative Flow) | A1: Chia 60% số lượng cho NCC A và 40% cho NCC B do giới hạn năng lực cung ứng. |
| Luồng ngoại lệ (Exception Flow) | E1: Tổng awarded_qty vượt nhu cầu RFQ -> HTTP 422. E2: Đã có Award đang xử lý -> HTTP 409 ERR-EVAL-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-022 |
| Quyền truy cập (Authorization) | PERM-EVAL-AWARD |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | RFQ: EVALUATING -> AWARDED; Quotation: -> AWARDED/PARTIALLY_AWARDED/REJECTED |
| Dữ liệu đầu ra (Output Data) | SupplierAward DTO |
| Điều kiện sau thực hiện (Postconditions) | Kết quả trao thầu được phê duyệt sẵn sàng chuyển thành các PO tương ứng. |
| Nhật ký kiểm toán (Audit Log) | Ghi SUPPLIER_AWARD_CREATED, SUPPLIER_AWARD_APPROVED. |
| Thông báo (Notifications) | Thông báo tới người phê duyệt và kết quả tới các NCC tham gia sau khi duyệt. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock trên rfqs + kiểm tra tổng phân bổ. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-07, DIAG-UC-05, DIAG-ERD-10, DIAG-SM-17, DIAG-SEQ-09 |
| Entity liên quan (Related Entities) | ENT-058, ENT-059, ENT-044 |
| API liên quan (Related APIs) | API-EVAL-003 |
| Test Case liên quan (Related Test Cases) | TC-EVAL-003, TC-CONC-008 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Hỗ trợ split award chính xác; các NCC không trúng nhận thông báo mà không xem được giá của NCC trúng. |

---

<!-- pdf-page: 205 -->
#### [Trang 205 / 687]


![Hình 55. Sơ đồ tuần tự [MOD-12]: Đánh giá Báo giá Trọng số, Split Award và Sinh PO SAGA-02 (UC-25, UC-26) [DIAG-SEQ-09]](./assets/DIAG-SEQ-09_fig055.jpeg)

**Hình 55. Sơ đồ tuần tự [MOD-12]: Đánh giá Báo giá Trọng số, Split Award và Sinh PO SAGA-02 (UC-25, UC-26) [DIAG-SEQ-09]**

### 6.3.6. Cụm chức năng 6: Đơn đặt hàng, Hợp đồng, Nhận hàng, Hóa đơn và Thanh toán (PO, Contract, GR, Invoice & Payment – MOD-13 .. MOD-17)

Bao phủ đủ 5 module thực hiện & tài chính (DIAG-SM-05..DIAG-SM-09 tại Mục 6.2.13–6.2.17): PO & Revision (UC-27, UC-28 -> DIAG-SEQ-18), Hợp đồng & cảnh báo hết hạn (UC-29 -> DIAG-SEQ-10), Nhận hàng/QC/trả hàng (UC-30, UC-31 -> DIAG-SEQ-11), Hóa đơn OCR/3-Way Match (UC-32, UC-33 -> DIAG-SEQ-19) và Thanh toán Idempotent (UC-34, UC-35 -> DIAG-SEQ-03).

---

<!-- pdf-page: 206 -->
#### [Trang 206 / 687]


![Hình 56. Sơ đồ Use Case Đơn đặt hàng, Hợp đồng, Nhận hàng, Hóa đơn và Thanh toán (MOD-13 .. MOD-17) [DIAG-UC-06]](./assets/DIAG-UC-06_fig056.jpeg)

**Hình 56. Sơ đồ Use Case Đơn đặt hàng, Hợp đồng, Nhận hàng, Hóa đơn và Thanh toán (MOD-13 .. MOD-17) [DIAG-UC-06]**

**Bảng 109. Đặc tả Use Case UC-27 – Tạo, phê duyệt và phát hành Đơn đặt hàng (Create, Approve & Issue PO)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-27 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-27 |
| Tên Use Case (Use Case Name) | Tạo, phê duyệt và phát hành Đơn đặt hàng (Create, Approve & Issue PO) |
| Module (Module) | MOD-13 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Procurement Officer |
| Tác nhân phụ (Secondary Actor) | Budget Service, Approval Engine, Notification Service |
| Mô tả (Description) | Khởi tạo PO từ kết quả lựa chọn NCC, hợp đồng khung hoặc mua sắm trực tiếp/khẩn cấp hợp lệ; cam kết ngân sách và phát hành tới Supplier. |
| Sự kiện kích hoạt (Trigger) | Procurement Officer chọn 'Tạo PO' từ Award đã duyệt hoặc từ PR mua trực tiếp/khẩn cấp. |
| Điều kiện tiên quyết (Preconditions) | Quan hệ BuyerSupplier đang APPROVED; nếu gắn Contract thì hợp đồng phải ACTIVE, còn hạn và đủ giá trị trần. |
| Đầu vào (Inputs) | source_type, award_id / pr_id / contract_id, delivery_branch_id, expected_delivery_date, payment_terms, items[], Idempotency-Key. |

---

<!-- pdf-page: 207 -->
#### [Trang 207 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-27 |
| --- | --- |
| Kiểm tra dữ liệu (Validation Rules) | Lượng tạo PO không vượt phần còn lại của award_item hoặc pr_item; tổng giá trị PO <= trần còn lại của Hợp đồng; đủ ngân sách. |
| Luồng chính (Main Flow) | 1. Khóa bi quan supplier_award_items /purchase_requisition_items / contracts (nếu có) và budgets. 2. Tạo PurchaseOrder và PurchaseOrderItem với po_created_qty được cập nhật. 3. Trình phê duyệt PO (nếu theo quy tắc workflow cần duyệt) và thực hiện bút toán COMMIT ngân sách (giải phóng phần RESERVE tương ứng từ PR). 4. Khi nhấn Phát hành (ISSUED): lưu PurchaseOrderRevision v1 và gửi thông báo + email PO tới Supplier. |
| Luồng thay thế (Alternative Flow) | A1: Mua sắm trực tiếp (DIRECT_PURCHASE) hoặc khẩn cấp (EMERGENCY) đi thẳng từ PR đã duyệt sang PO không cần RFQ. |
| Luồng ngoại lệ (Exception Flow) | E1: Hai người cùng tạo PO từ 1 Award -> người sau nhận HTTP 409 ERR-PO-001. E2: Vượt giá trị trần Hợp đồng -> HTTP 422 ERR-CON-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-011, BR-015, BR-023, BR-024 |
| Quyền truy cập (Authorization) | PERM-PO-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | PO: DRAFT -> PENDING_APPROVAL -> APPROVED -> ISSUED |
| Dữ liệu đầu ra (Output Data) | PurchaseOrder DTO |
| Điều kiện sau thực hiện (Postconditions) | PO phát hành hợp lệ, ngân sách chuyển từ giữ chỗ sang cam kết và Supplier nhận được đơn hàng. |
| Nhật ký kiểm toán (Audit Log) | Ghi PO_CREATED, PO_ISSUED, BudgetTransaction(COMMIT). |
| Thông báo (Notifications) | Email & In-app tới Supplier kèm thông tin PO. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock trên AwardItem/Contract/Budget + Idempotency Key. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-08, DIAG-SM-05, DIAG-SEQ-18, DIAG-ERD-11 |
| Entity liên quan (Related Entities) | ENT-062, ENT-063, ENT-064, ENT-019 |
| API liên quan (Related APIs) | API-PO-001, API-PO-002 |
| Test Case liên quan (Related Test Cases) | TC-PO-001, TC-PO-002, TC-CONC-009 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Không thể tạo PO trùng vượt Award; PO mua trực tiếp/khẩn cấp và PO gắn hợp đồng khung đều kiểm soát chặt chẽ. |

**Bảng 110. Đặc tả Use Case UC-28 – Xác nhận, sửa đổi phiên bản và hủy PO (Acknowledge, Revise & Cancel PO)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-28 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-28 |
| Tên Use Case (Use Case Name) | Xác nhận, sửa đổi phiên bản và hủy PO (Acknowledge, Revise & Cancel PO) |
| Module (Module) | MOD-13 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Supplier / Procurement Officer |
| Tác nhân phụ (Secondary Actor) | Budget Service, Notification Service |
| Mô tả (Description) | Supplier xác nhận thực hiện PO; Buyer tạo phiên bản chỉnh sửa khi thay đổi số lượng/ngày giao hoặc hủy PO trước khi giao hàng. |
| Sự kiện kích hoạt (Trigger) | Supplier bấm xác nhận PO trên Supplier Portal hoặc Buyer bấm Sửa/Hủy PO. |

---

<!-- pdf-page: 208 -->
#### [Trang 208 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-28 |
| --- | --- |
| Điều kiện tiên quyết (Preconditions) | PO đang ở trạng thái ISSUED hoặc ACKNOWLEDGED (chưa phát sinh GR/Invoice hiệu lực khi hủy hoặc sửa giảm dưới mức đã nhận). |
| Đầu vào (Inputs) | po_id, expected_revision_number (khi Supplier xác nhận), change_reason + items (khi sửa), cancel_reason (khi hủy). |
| Kiểm tra dữ liệu (Validation Rules) | Supplier bắt buộc gửi đúng expected_revision_number == current_revision_number; sửa giảm số lượng dòng không nhỏ hơn received_pending_qc_qty + accepted_qty. |
| Luồng chính (Main Flow) | 1. Luồng Supplier xác nhận: kiểm tra đúng revision hiện hành, chuyển ISSUED -> ACKNOWLEDGED và lưu acknowledged_at. 2. Luồng Buyer sửa PO: tăng current_revision_number, sinh PurchaseOrderRevision mới, trình duyệt lại (nếu tăng giá trị) và yêu cầu Supplier xác nhận lại. 3. Luồng Buyer hủy PO: kiểm tra chưa có GR/Invoice, chuyển CANCELLED, giải phóng COMMIT ngân sách và thông báo Supplier. |
| Luồng thay thế (Alternative Flow) | A1: Theo dõi tiến độ giao nhận từng phần và đóng PO khi hoàn tất. |
| Luồng ngoại lệ (Exception Flow) | E1: Supplier xác nhận bản cũ đúng lúc Buyer vừa phát hành Revision v2 -> HTTP 409 ERR-PO-002. E2: Hủy PO đã có Phiếu nhận hàng -> HTTP 409. |
| Quy tắc nghiệp vụ (Business Rules) | BR-008, BR-012, BR-024 |
| Quyền truy cập (Authorization) | PERM-PO-CONFIRM (Supplier) / PERM-PO-MANAGE (Buyer) |
| Phạm vi dữ liệu (Data Scope) | Supplier Scope / Tenant Scope |
| Thay đổi trạng thái (State Changes) | ISSUED <-> ACKNOWLEDGED; -> CANCELLED / CLOSED |
| Dữ liệu đầu ra (Output Data) | PurchaseOrder & Revision DTO |
| Điều kiện sau thực hiện (Postconditions) | Hai bên luôn thống nhất trên cùng một phiên bản PO mới nhất. |
| Nhật ký kiểm toán (Audit Log) | Ghi PO_ACKNOWLEDGED, PO_REVISED, PO_CANCELLED. |
| Thông báo (Notifications) | Thông báo chéo giữa Buyer và Supplier khi có xác nhận, sửa đổi hoặc hủy. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking (version) + kiểm tra expected_revision_number. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-05, DIAG-SEQ-18, DIAG-UC-06 |
| Entity liên quan (Related Entities) | ENT-062, ENT-063, ENT-064, ENT-019 |
| API liên quan (Related APIs) | API-PO-003, API-PO-004, API-PO-005 |
| Test Case liên quan (Related Test Cases) | TC-PO-003, TC-PO-004, TC-CONC-010 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Lịch sử revision lưu đầy đủ; không bao giờ cho phép NCC xác nhận nhầm phiên bản PO cũ. |

---

<!-- pdf-page: 209 -->
#### [Trang 209 / 687]


![Hình 57. Sơ đồ tuần tự [MOD-13]: Khởi tạo, Phát hành PO Cam kết Ngân sách, Revision và NCC Xác nhận (UC-27, UC-28) [DIAG-SEQ-18]](./assets/DIAG-SEQ-18_fig057.jpeg)

**Hình 57. Sơ đồ tuần tự [MOD-13]: Khởi tạo, Phát hành PO Cam kết Ngân sách, Revision và NCC Xác nhận (UC-27, UC-28) [DIAG-SEQ-18]**

**Bảng 111. Đặc tả Use Case UC-29 – Quản lý hợp đồng, gia hạn, chấm dứt và nhắc hạn (Contract Lifecycle Management)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-29 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-29 |
| Tên Use Case (Use Case Name) | Quản lý hợp đồng, gia hạn, chấm dứt và nhắc hạn (Contract Lifecycle Management) |
| Module (Module) | MOD-14 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Procurement Officer / Procurement Manager |
| Tác nhân phụ (Secondary Actor) | Approval Engine, Document Service, Notification Service |
| Mô tả (Description) | Tạo hợp đồng khung trước PO hoặc hợp đồng gắn PO, quản lý phiên bản phụ lục, kiểm soát giá trị/thời hạn, gia hạn, chấm dứt và cảnh báo sắp hết hạn. |
| Sự kiện kích hoạt (Trigger) | Cán bộ mua sắm tạo hợp đồng mới, tạo phụ lục gia hạn hoặc lịch nhắc hạn tự động kích hoạt. |
| Điều kiện tiên quyết (Preconditions) | BuyerSupplier ở trạng thái APPROVED. |
| Đầu vào (Inputs) | contract_type, buyer_supplier_id, title, max_value_amount, start_date, end_date, terms_summary, document_ids[]. |
| Kiểm tra dữ liệu (Validation Rules) | start_date <= end_date; max_value_amount >= consumed_value_amount; bắt buộc lý do khi chấm dứt sớm. |
| Luồng chính (Main Flow) | 1. Tạo Contract và ContractVersion v1, đính kèm tệp hợp đồng PDF qua Module 18. 2. Trình phê duyệt hợp đồng và theo dõi xác nhận/ký kết để kích hoạt (ACTIVE). 3. Khi có phụ lục gia hạn/thay đổi giá trị: tạo ContractVersion mới, trình duyệt và cập nhật hiệu lực. 4. Job hàng ngày quét hợp đồng sắp hết hạn (trước 30/15/7 ngày) để gửi nhắc hạn hoặc tự chuyển EXPIRED khi quá end_date. |
| Luồng thay thế (Alternative Flow) | A1: Tạo PO rút hàng (call-off) trực tiếp tham chiếu contract_id khi hợp đồng khung đang ACTIVE. |

---

<!-- pdf-page: 210 -->
#### [Trang 210 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-29 |
| --- | --- |
| Luồng ngoại lệ (Exception Flow) | E1: Chấm dứt hợp đồng thiếu lý do -> HTTP 400. E2: Liên kết PO vượt max_value_amount -> HTTP 422 ERR-CON-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-011, BR-023, BR-030 |
| Quyền truy cập (Authorization) | PERM-CON-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope / Supplier View Own |
| Thay đổi trạng thái (State Changes) | Theo SM-06 (DRAFT -> PENDING_APPROVAL -> PENDING_SIGNATURE -> ACTIVE -> EXPIRED/TERMINATED/CLOSED) |
| Dữ liệu đầu ra (Output Data) | Contract & ContractVersion DTO |
| Điều kiện sau thực hiện (Postconditions) | Kiểm soát chặt chẽ giá trị cam kết và thời hạn hiệu lực hợp đồng. |
| Nhật ký kiểm toán (Audit Log) | Ghi CONTRACT_CREATED, CONTRACT_AMENDED, CONTRACT_TERMINATED. |
| Thông báo (Notifications) | Thông báo nhắc hạn hợp đồng tới Procurement Officer, Manager và Supplier. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking trên contracts + Pessimistic Lock khi trừ consumed_value_amount. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-06, DIAG-SEQ-10, DIAG-UC-06, DIAG-ERD-11 |
| Entity liên quan (Related Entities) | ENT-060, ENT-061, ENT-079 |
| API liên quan (Related APIs) | API-CON-001, API-CON-002, API-CON-003, API-CON-004, API-CON-005 |
| Test Case liên quan (Related Test Cases) | TC-CON-001, TC-CON-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | PO mới không thể vượt giá trị trần hoặc ngoài ngày hiệu lực hợp đồng; cảnh báo hết hạn gửi đúng lịch. |


![Hình 58. Sơ đồ tuần tự [MOD-14]: Khởi tạo, Kích hoạt, Phụ lục Hợp đồng, Cảnh báo Hết hạn và Kiểm soát Trần (UC-29) [DIAG-SEQ-10]](./assets/DIAG-SEQ-10_fig058.jpeg)

**Hình 58. Sơ đồ tuần tự [MOD-14]: Khởi tạo, Kích hoạt, Phụ lục Hợp đồng, Cảnh báo Hết hạn và Kiểm soát Trần (UC-29) [DIAG-SEQ-10]**

---

<!-- pdf-page: 211 -->
#### [Trang 211 / 687]

**Bảng 112. Đặc tả Use Case UC-30 – Tạo phiếu nhận hàng nhiều đợt và chống nhận vượt lượng đặt (Goods Receipt Creation)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-30 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-30 |
| Tên Use Case (Use Case Name) | Tạo phiếu nhận hàng nhiều đợt và chống nhận vượt lượng đặt (Goods Receipt Creation) |
| Module (Module) | MOD-15 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Warehouse Staff |
| Tác nhân phụ (Secondary Actor) | Document Service, Notification Service |
| Mô tả (Description) | Tiếp nhận hàng hóa/dịch vụ thực tế tại kho theo PO (một phần hoặc nhiều đợt), kiểm tra chống nhận vượt số lượng đặt trên PO. |
| Sự kiện kích hoạt (Trigger) | Nhà cung cấp giao hàng tới kho hoặc hoàn thành nghiệm thu từng giai đoạn dịch vụ. |
| Điều kiện tiên quyết (Preconditions) | PO đang ở trạng thái ISSUED, ACKNOWLEDGED hoặc PARTIALLY_RECEIVED. |
| Đầu vào (Inputs) | po_id, delivery_note_number, received_at, items[{po_item_id, received_qty, notes}]. |
| Kiểm tra dữ liệu (Validation Rules) | received_qty > 0; trên mỗi dòng po_item, received_pending_qc_qty + accepted_qty + received_qty <= ordered_qty. |
| Luồng chính (Main Flow) | 1. Kho chọn PO và nhập số lượng thực nhận của từng dòng giao đợt này. 2. Backend mở transaction khóa bi quan SELECT ... FOR UPDATE các dòng purchase_order_items. 3. Kiểm tra số lượng còn lại được phép nhận; nếu hợp lệ thì tăng received_pending_qc_qty, tạo GoodsReceipt (RECEIVED_PENDING_QC) và GoodsReceiptItem. |
| Luồng thay thế (Alternative Flow) | A1: Một PO giao làm 3 đợt cách nhau nhiều ngày. |
| Luồng ngoại lệ (Exception Flow) | E1: Nhập số lượng vượt lượng đặt còn lại -> Rollback & HTTP 422 ERR-GR-001. E2: Hai nhân viên kho cùng nhập trùng một lô -> khóa bi quan ngăn vượt số lượng. |
| Quy tắc nghiệp vụ (Business Rules) | BR-025 |
| Quyền truy cập (Authorization) | PERM-GR-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant / Branch Scope |
| Thay đổi trạng thái (State Changes) | GR: DRAFT -> RECEIVED_PENDING_QC; PO Item pending_qc += received_qty |
| Dữ liệu đầu ra (Output Data) | GoodsReceipt DTO |
| Điều kiện sau thực hiện (Postconditions) | Phiếu nhận hàng ghi nhận chính xác lượng giao thực tế chờ QC. |
| Nhật ký kiểm toán (Audit Log) | Ghi GR_CREATED. |
| Thông báo (Notifications) | Thông báo tới người phụ trách QC và Procurement Officer. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock trên purchase_order_items. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-09, DIAG-SM-07, DIAG-SEQ-11, DIAG-UC-06 |
| Entity liên quan (Related Entities) | ENT-065, ENT-066, ENT-063 |
| API liên quan (Related APIs) | API-GR-001 |
| Test Case liên quan (Related Test Cases) | TC-GR-001, TC-CONC-011, TC-CONC-012 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Tổng số lượng nhận qua mọi đợt không bao giờ vượt quá ordered_qty của PO. |

---

<!-- pdf-page: 212 -->
#### [Trang 212 / 687]

**Bảng 113. Đặc tả Use Case UC-31 – Kiểm tra chất lượng, xác nhận nhận hàng và lập phiếu trả hàng (Quality Inspection & Purchase Return)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-31 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-31 |
| Tên Use Case (Use Case Name) | Kiểm tra chất lượng, xác nhận nhận hàng và lập phiếu trả hàng (Quality Inspection & Purchase Return) |
| Module (Module) | MOD-15 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Warehouse Staff / Procurement Officer |
| Tác nhân phụ (Secondary Actor) | Supplier Performance Service, Notification Service |
| Mô tả (Description) | Ghi nhận kết quả kiểm tra chất lượng (QC), xác nhận số lượng đạt vào PO và tạo phiếu trả hàng đối với hàng lỗi/từ chối. |
| Sự kiện kích hoạt (Trigger) | Hàng hóa trong GoodsReceipt trạng thái RECEIVED_PENDING_QC được kiểm định chất lượng. |
| Điều kiện tiên quyết (Preconditions) | Phiếu nhận hàng đang chờ kiểm tra chất lượng (RECEIVED_PENDING_QC). |
| Đầu vào (Inputs) | gr_id, items[{gr_item_id, passed_qty, failed_qty, defect_code, defect_notes}], return_action (REPLACEMENT/CREDIT_NOTE/REFUND). |
| Kiểm tra dữ liệu (Validation Rules) | passed_qty >= 0, failed_qty >= 0, và bất biến bắt buộc passed_qty + failed_qty = inspected_qty (CHK_QC_SUM_QTY, kiểu NUMERIC(18,4), chuẩn 4 chữ số thập phân trước khi xác nhận GR); nếu failed_qty > 0 bắt buộc chọn defect_code. |
| Luồng chính (Main Flow) | 1. Tạo QualityInspection và QualityInspectionItem cho phiếu nhận hàng (inspected_qty = gr_item.received_qty). 2. Khi xác nhận GR (CONFIRMED): chuyển received_pending_qc_qtysang accepted_qty (phần đạt) và rejected_qty (phần lỗi) trên dòng PO. 3. Cập nhật trạng thái PO (PARTIALLY_RECEIVED hoặc FULLY_RECEIVED nếu accepted_qty >= ordered_qty). 4. Ghi chỉ số chất lượng vào SupplierPerformanceRecord. 5. Nếu có hàng lỗi (failed_qty > 0), cho phép tạo PurchaseReturn gửi tới Supplier. |
| Luồng thay thế (Alternative Flow) | A1: Hàng không đạt 100% -> GR chuyển REJECTED, không cộng accepted_qty vào điều kiện thanh toán PO. |
| Luồng ngoại lệ (Exception Flow) | E1: Số âm hoặc passed_qty + failed_qty != inspected_qty (lệch thiếu hoặc vượt) -> HTTP 422 ERR-VAL-001. E2: Trả hàng vượt rejected_qty -> HTTP 422. E3: Hai nhân viên kho cập nhật/xác nhận QC cùng lúc -> HTTP 409 ERR-CONC-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-025, BR-026 |
| Quyền truy cập (Authorization) | PERM-GR-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | GR: RECEIVED_PENDING_QC -> QC_PASSED/PARTIALLY_REJECTED/REJECTED -> CONFIRMED; PO updated |
| Dữ liệu đầu ra (Output Data) | QualityInspection, GR, PurchaseReturn DTOs |
| Điều kiện sau thực hiện (Postconditions) | Chỉ hàng đạt QC được ghi nhận đủ điều kiện đối chiếu 3 bên thanh toán; hàng lỗi được truy vết trả NCC. |
| Nhật ký kiểm toán (Audit Log) | Ghi QC_COMPLETED, GR_CONFIRMED, PURCHASE_RETURN_ISSUED. |

---

<!-- pdf-page: 213 -->
#### [Trang 213 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-31 |
| --- | --- |
| Thông báo (Notifications) | Thông báo kết quả QC và phiếu trả hàng tới Procurement Officer và Supplier. |
| Xử lý đồng thời (Concurrency) | Transaction khóa bi quan trên goods_receipts và purchase_order_items. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-09, DIAG-SM-07, DIAG-SEQ-11, DIAG-UC-06 |
| Entity liên quan (Related Entities) | ENT-065, ENT-066, ENT-067, ENT-068, ENT-069, ENT-070, ENT-030 |
| API liên quan (Related APIs) | API-GR-002, API-GR-003, API-GR-004 |
| Test Case liên quan (Related Test Cases) | TC-GR-002, TC-GR-003, TC-GR-004 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Không tồn tại số lượng chưa phân loại; hóa đơn không được đối chiếu cho phần bị từ chối QC; trả hàng khớp chính xác rejected_qty. |


![Hình 59. Sơ đồ tuần tự [MOD-15]: Nhận hàng nhiều đợt chống vượt lượng đặt, Kiểm định QC và Trả hàng NCC (UC-30, UC-31) [DIAG-SEQ-11]](./assets/DIAG-SEQ-11_fig059.jpeg)

**Hình 59. Sơ đồ tuần tự [MOD-15]: Nhận hàng nhiều đợt chống vượt lượng đặt, Kiểm định QC và Trả hàng NCC (UC-30, UC-31) [DIAG-SEQ-11]**

**Bảng 114. Đặc tả Use Case UC-32 – Tiếp nhận hóa đơn và trích xuất OCR (Supplier Invoice Intake & OCR Extraction)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-32 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-32 |
| Tên Use Case (Use Case Name) | Tiếp nhận hóa đơn và trích xuất OCR (Supplier Invoice Intake & OCR Extraction) |
| Module (Module) | MOD-16 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Supplier / Finance Officer |
| Tác nhân phụ (Secondary Actor) | AI Service (OCR), Document Service |
| Mô tả (Description) | Nhà cung cấp gửi hóa đơn hoặc Kế toán nhập hóa đơn gắn với PO; tải tài liệu hóa đơn PDF/ảnh để AI/OCR trích xuất dữ liệu hỗ trợ nhập liệu. |
| Sự kiện kích hoạt (Trigger) | NCC phát hành hóa đơn cho các lô hàng đã giao hoặc Kế toán nhận hóa đơn từ NCC. |
| Điều kiện tiên quyết (Preconditions) | PO tồn tại, ở trạng thái đã phát hành/đã nhận hàng; số hóa đơn chưa trùng với NCC này trong Tenant. |

---

<!-- pdf-page: 214 -->
#### [Trang 214 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-32 |
| --- | --- |
| Đầu vào (Inputs) | po_id, invoice_number, invoice_date, due_date, document_id, items[{po_item_id, invoiced_qty, unit_price, tax_rate_pct}]. |
| Kiểm tra dữ liệu (Validation Rules) | UNIQUE(tenant_id, supplier_id, invoice_number); total_amount > 0; tệp hóa đơn hợp lệ. |
| Luồng chính (Main Flow) | 1. Người dùng tải tệp hóa đơn PDF/ảnh qua Module 18. 2. (Tùy chọn) Hệ thống gửi document_version_id qua AI Service chạy OCR trả JSON trích xuất (DocumentExtraction) với schema Pydantic kiểm tra. 3. Người dùng kiểm tra/chỉnh sửa dữ liệu trích xuất và nhấn Nộp hóa đơn (SUBMITTED). 4. Backend kiểm tra ràng buộc chống trùng hóa đơn và lưu SupplierInvoice + InvoiceItem. |
| Luồng thay thế (Alternative Flow) | A1: AI Service lỗi/sai định dạng -> trả cảnh báo nhẹ và cho phép Kế toán nhập tay 100% không gián đoạn. |
| Luồng ngoại lệ (Exception Flow) | E1: Trùng số hóa đơn của cùng NCC trong Tenant -> HTTP 409 ERR-INV-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-027, BR-030, BR-031 |
| Quyền truy cập (Authorization) | PERM-INV-SUBMIT (Supplier) / PERM-INV-PROCESS (Finance) |
| Phạm vi dữ liệu (Data Scope) | Supplier Scope / Tenant Scope |
| Thay đổi trạng thái (State Changes) | Invoice: DRAFT -> SUBMITTED |
| Dữ liệu đầu ra (Output Data) | SupplierInvoice & Extraction DTO |
| Điều kiện sau thực hiện (Postconditions) | Hóa đơn được lưu sạch, không trùng lặp và sẵn sàng chạy đối chiếu ba bên. |
| Nhật ký kiểm toán (Audit Log) | Ghi INVOICE_SUBMITTED. |
| Thông báo (Notifications) | Thông báo tới Finance Officer có hóa đơn mới chờ đối chiếu. |
| Xử lý đồng thời (Concurrency) | Unique Index (tenant_id, supplier_id, invoice_number). |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-10, DIAG-SM-08, DIAG-SEQ-19 |
| Entity liên quan (Related Entities) | ENT-071, ENT-072, ENT-079, ENT-083 |
| API liên quan (Related APIs) | API-INV-001, API-INV-002 |
| Test Case liên quan (Related Test Cases) | TC-INV-001, TC-AI-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Chặn 100% hóa đơn trùng số; lỗi OCR không chặn luồng nộp hóa đơn thủ công. |

**Bảng 115. Đặc tả Use Case UC-33 – Thực hiện đối chiếu ba bên, xử lý sai lệch và phê duyệt hóa đơn (Three-way Matching & Invoice Approval)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-33 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-33 |
| Tên Use Case (Use Case Name) | Thực hiện đối chiếu ba bên, xử lý sai lệch và phê duyệt hóa đơn (Three-way Matching & Invoice Approval) |
| Module (Module) | MOD-16 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Finance Officer |
| Tác nhân phụ (Secondary Actor) | Approval Engine, Notification Service |
| Mô tả (Description) | Đối chiếu tự động số lượng, đơn giá, thuế giữa PO, tổng lượng đạt QC trên Goods Receipt và Hóa đơn; xử lý sai lệch và phê duyệt chi. |
| Sự kiện kích hoạt (Trigger) | Hóa đơn ở trạng thái SUBMITTED được kích hoạt đối chiếu ba bên. |

---

<!-- pdf-page: 215 -->
#### [Trang 215 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-33 |
| --- | --- |
| Điều kiện tiên quyết (Preconditions) | PO và các GoodsReceipt liên quan tồn tại. |
| Đầu vào (Inputs) | invoice_id, override_decision (MATCH/OVERRIDE/REJECT), resolution_note. |
| Kiểm tra dữ liệu (Validation Rules) | Nếu invoiced_qty + prior_invoiced_qty > po_item.accepted_qty hoặc lệch đơn giá/thuế vượt dung sai cấu hình -> bắt buộc đưa vào DISCREPANCY_HOLD. |
| Luồng chính (Main Flow) | 1. Chuyển SupplierInvoice.status = MATCHING_PENDING và khởi tạo InvoiceMatching(matching_status='PENDING'). 2. Với từng dòng InvoiceItem, đối chiếu với PurchaseOrderItem.unit_price, ordered_qty và tổng accepted_qty của các GoodsReceipt đã CONFIRMED (cộng dồn lũy kế). 3. Lưu kết quả vào InvoiceMatching và đồng bộ trạng thái 1-1 lên SupplierInvoice. 4a. Nếu khớp hoàn toàn (matching_status = MATCHED): chuyển SupplierInvoice.status = MATCHED -> trình ApprovalRequest -> APPROVED. 4b. Nếu lệch ngoài dung sai (matching_status = VARIANCE_DETECTED): chuyển SupplierInvoice.status = DISCREPANCY_HOLD, liệt kê chi tiết sai lệch từng dòng để Finance/Procurement giải trình (OVERRIDDEN -> MATCHED), chạy đối chiếu lại sau khi bổ sung GR, hoặc từ chối (REJECTED -> REJECTED). |
| Luồng thay thế (Alternative Flow) | A1: Một PO có nhiều hóa đơn (theo từng đợt giao hàng) đều được đối chiếu lũy kế chuẩn xác. A2: Khi bổ sung Goods Receipt mới, kế toán chạy lại POST /three-way-match để cập nhật InvoiceMatching mới sang MATCHED. |
| Luồng ngoại lệ (Exception Flow) | E1: Chưa có Goods Receipt CONFIRMED (đối với hàng vật lý cần nhập kho) -> VARIANCE_DETECTED -> giữ DISCREPANCY_HOLD. E2: Hai kế toán cùng chốt sai lệch -> HTTP 409 ERR-INV-002. |
| Quy tắc nghiệp vụ (Business Rules) | BR-027 |
| Quyền truy cập (Authorization) | PERM-INV-PROCESS, PERM-APR-DECIDE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | SupplierInvoice(SM-08): SUBMITTED -> MATCHING_PENDING -> MATCHED/DISCREPANCY_HOLD -> PENDING_APPROVAL -> APPROVED/REJECTED \| Đồng bộ InvoiceMatching(ENT-073): PENDING -> MATCHED \| VARIANCE_DETECTED -> OVERRIDDEN \| REJECTED |
| Dữ liệu đầu ra (Output Data) | InvoiceMatching & Invoice DTO |
| Điều kiện sau thực hiện (Postconditions) | Không hóa đơn sai lệch nào tự động lọt sang thanh toán mà thiếu giải trình/phê duyệt; trạng thái Hóa đơn & Đối chiếu luôn nhất quán 1-1. |
| Nhật ký kiểm toán (Audit Log) | Ghi INVOICE_3WAY_MATCHED, INVOICE_DISCREPANCY_FLAGGED, INVOICE_APPROVED. |
| Thông báo (Notifications) | Thông báo sai lệch tới Procurement Officer & Supplier; thông báo duyệt chi khi APPROVED. |
| Xử lý đồng thời (Concurrency) | Optimistic Locking trên supplier_invoices. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-10, DIAG-SM-08, DIAG-SEQ-19, DIAG-SEQ-03 |
| Entity liên quan (Related Entities) | ENT-071, ENT-072, ENT-073, ENT-063, ENT-066 |
| API liên quan (Related APIs) | API-INV-003, API-INV-004, API-INV-005 |
| Test Case liên quan (Related Test Cases) | TC-INV-002, TC-INV-003, TC-INV-004, TC-INV-005, TC-CONC-013 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Phát hiện chính xác sai lệch và ánh xạ nhất quán matching_status (PENDING, MATCHED, VARIANCE_DETECTED, OVERRIDDEN, REJECTED) sang SupplierInvoice.status. |

---

<!-- pdf-page: 216 -->
#### [Trang 216 / 687]


![Hình 60. Sơ đồ tuần tự [MOD-16]: Tiếp nhận Hóa đơn, AI OCR Trích xuất và Đối chiếu ba bên Xử lý Sai lệch (UC-32, UC-33) [DIAG-SEQ-19]](./assets/DIAG-SEQ-19_fig060.jpeg)

**Hình 60. Sơ đồ tuần tự [MOD-16]: Tiếp nhận Hóa đơn, AI OCR Trích xuất và Đối chiếu ba bên Xử lý Sai lệch (UC-32, UC-33) [DIAG-SEQ-19]**

**Bảng 116. Đặc tả Use Case UC-34 – Lập yêu cầu thanh toán, phê duyệt và thanh toán một phần/nhiều đợt (Payment Execution)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-34 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-34 |
| Tên Use Case (Use Case Name) | Lập yêu cầu thanh toán, phê duyệt và thanh toán một phần/nhiều đợt (Payment Execution) |
| Module (Module) | MOD-17 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Finance Officer |
| Tác nhân phụ (Secondary Actor) | Budget Service, Approval Engine, Payment Gateway |
| Mô tả (Description) | Lập đề nghị thanh toán cho các hóa đơn đã duyệt, thực hiện phân bổ thanh toán một phần hoặc toàn bộ với cơ chế Idempotency chống chi trùng. |
| Sự kiện kích hoạt (Trigger) | Finance Officer tạo thanh toán cho hóa đơn đang ở trạng thái APPROVED hoặc PARTIALLY_PAID. |
| Điều kiện tiên quyết (Preconditions) | Hóa đơn đã APPROVED / PARTIALLY_PAID; số dư chưa thanh toán total - paid - allocated_pending > 0. |
| Đầu vào (Inputs) | supplier_id, payment_method, scheduled_pay_date, allocations[{invoice_id, allocated_amount}], Idempotency-Key. |
| Kiểm tra dữ liệu (Validation Rules) | Bắt buộc có header Idempotency-Key; với mỗi hóa đơn 0 < allocated_amount <= unpaid_available. |
| Luồng chính (Main Flow) | 1. Kiểm tra Idempotency-Key trong bảng payments theo Tenant. 2. Khóa bi quan các dòng supplier_invoices trong danh sách phân bổ. 3. Xác thực số dư chưa phân bổ còn đủ; tăng allocated_pending_amount trên từng hóa đơn. 4. Tạo PaymentRequest/Payment (INITIATED -> PENDING_APPROVAL -> APPROVED) và PaymentAllocation. 5. Khi chuyển sang thực thi (PROCESSING -> SUCCEEDED): chuyển allocated_pending_amount sang paid_amount, cập nhật hóa đơn PARTIALLY_PAID hoặc PAID, ghi bút toán BudgetTransaction(CONSUME). |
| Luồng thay thế (Alternative Flow) | A1: Thanh toán nhiều đợt (ví dụ đợt 1: 40%, đợt 2: 60%) cho cùng 1 hóa đơn. |

---

<!-- pdf-page: 217 -->
#### [Trang 217 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-34 |
| --- | --- |
| Luồng ngoại lệ (Exception Flow) | E1: Gửi trùng yêu cầu tạo Payment -> trả kết quả idempotent cũ hoặc chặn HTTP 409 ERR-PAY-001. E2: Tổng tiền vượt số dư hóa đơn -> Rollback HTTP 409. |
| Quy tắc nghiệp vụ (Business Rules) | BR-007, BR-028 |
| Quyền truy cập (Authorization) | PERM-PAY-MANAGE, PERM-PAY-APPROVE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | Payment: INITIATED -> PENDING_APPROVAL -> APPROVED -> PROCESSING -> SUCCEEDED; Invoice: -> PARTIALLY_PAID / PAID |
| Dữ liệu đầu ra (Output Data) | Payment & Allocation DTO |
| Điều kiện sau thực hiện (Postconditions) | Giải ngân đúng số dư nợ, tuyệt đối không thanh toán trùng hay vượt tổng hóa đơn. |
| Nhật ký kiểm toán (Audit Log) | Ghi PAYMENT_CREATED, PAYMENT_APPROVED, PAYMENT_SUCCEEDED, BudgetTransaction(CONSUME). |
| Thông báo (Notifications) | Thông báo thanh toán tới Supplier kèm chi tiết phân bổ hóa đơn. |
| Xử lý đồng thời (Concurrency) | Pessimistic Lock trên supplier_invoices + UNIQUE(tenant_id, idempotency_key). |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-11, DIAG-SEQ-03, DIAG-SM-09 |
| Entity liên quan (Related Entities) | ENT-074, ENT-075, ENT-076, ENT-071, ENT-019 |
| API liên quan (Related APIs) | API-PAY-001, API-PAY-002, API-PAY-003 |
| Test Case liên quan (Related Test Cases) | TC-PAY-001, TC-PAY-002, TC-CONC-014 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Hỗ trợ thanh toán một phần/nhiều đợt; đồng thời 2 lệnh chi không thể vượt tổng tiền hóa đơn. |

**Bảng 117. Đặc tả Use Case UC-35 – Xử lý Webhook thanh toán và đối soát giao dịch (Payment Webhook & Reconciliation)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-35 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-35 |
| Tên Use Case (Use Case Name) | Xử lý Webhook thanh toán và đối soát giao dịch (Payment Webhook & Reconciliation) |
| Module (Module) | MOD-17 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | External Payment Gateway / Finance Officer |
| Tác nhân phụ (Secondary Actor) | Audit Log, Notification Service |
| Mô tả (Description) | Tiếp nhận và đối soát Webhook kết quả thanh toán từ cổng thanh toán/ngân hàng an toàn trước tấn công giả mạo, lặp tin và sai thứ tự. |
| Sự kiện kích hoạt (Trigger) | Cổng thanh toán gửi POST Webhook tới /api/v1/webhooks/payments/{provider} hoặc Kế toán đối soát sao kê. |
| Điều kiện tiên quyết (Preconditions) | Tenant đã cấu hình Integration với encrypted_secret hợp lệ. |
| Đầu vào (Inputs) | Headers (X-Signature-HMAC, X-Timestamp), Body (external_event_id, event_type, event_timestamp, payment_reference, status). |
| Kiểm tra dữ liệu (Validation Rules) | Chữ ký HMAC-SHA256 hợp lệ; timestamp trong cửa sổ chống replay (<= 5 phút). |

---

<!-- pdf-page: 218 -->
#### [Trang 218 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-35 |
| --- | --- |
| Luồng chính (Main Flow) | 1. Xác thực chữ ký HMAC-SHA256 bằng bí mật giải mã của Integration. 2. Chèn vào bảng webhook_events với UNIQUE(provider_code, external_event_id). 3. Nếu trùng external_event_id -> đánh dấu DEDUPLICATED và trả HTTP 200 OK ngay không xử lý lại. 4. Nếu mới -> kiểm tra State Machine trên Payment: chỉ cho phép chuyển tiến hợp lệ (PROCESSING -> SUCCEEDED/FAILED), bỏ qua nếu sự kiện cũ hơn trạng thái hiện tại (IGNORED_OUT_OF_ORDER). |
| Luồng thay thế (Alternative Flow) | A1: Giao dịch FAILED được Kế toán thực hiện thử lại (FAILED -> PROCESSING) qua giao diện. |
| Luồng ngoại lệ (Exception Flow) | E1: Chữ ký HMAC sai -> HTTP 401 + ghi cảnh báo bảo mật. E2: Webhook FAILED cũ đến sau SUCCEEDED -> đánh dấu IGNORED_OUT_OF_ORDER, giữ nguyên SUCCEEDED. |
| Quy tắc nghiệp vụ (Business Rules) | BR-029 |
| Quyền truy cập (Authorization) | HMAC Signature Verification (External) / PERM-PAY-MANAGE (Reconcile) |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | PROCESSING -> SUCCEEDED / FAILED; Webhook: RECEIVED -> PROCESSED / DEDUPLICATED / IGNORED_OUT_OF_ORDER |
| Dữ liệu đầu ra (Output Data) | 200 OK Ack |
| Điều kiện sau thực hiện (Postconditions) | Trạng thái thanh toán luôn đúng ngay cả khi mạng gửi trùng hoặc trễ Webhook. |
| Nhật ký kiểm toán (Audit Log) | Ghi WEBHOOK_PROCESSED, WEBHOOK_REJECTED_BAD_SIG. |
| Thông báo (Notifications) | Thông báo cho Finance Officer & Supplier khi thanh toán thành công hoặc thất bại. |
| Xử lý đồng thời (Concurrency) | Unique Index (provider_code, external_event_id) + Lock bản ghi payments. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-SM-09, DIAG-SEQ-03, DIAG-UC-06 |
| Entity liên quan (Related Entities) | ENT-075, ENT-089, ENT-090 |
| API liên quan (Related APIs) | API-PAY-004 |
| Test Case liên quan (Related Test Cases) | TC-PAY-003, TC-CONC-015, TC-CONC-016, TC-SEC-007 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Webhook lặp không cộng tiền lần 2; Webhook giả mạo chữ ký bị từ chối tức thì. |

---

<!-- pdf-page: 219 -->
#### [Trang 219 / 687]


![Hình 61. Sơ đồ tuần tự [MOD-17]: Đối chiếu ba bên Eventual Projection + Verify REST và Thanh toán Idempotent (UC-33, UC-34, UC-35) [DIAG-SEQ-03]](./assets/DIAG-SEQ-03_fig061.jpeg)

**Hình 61. Sơ đồ tuần tự [MOD-17]: Đối chiếu ba bên Eventual Projection + Verify REST và Thanh toán Idempotent (UC-33, UC-34, UC-35) [DIAG-SEQ-03]**

### 6.3.7. Cụm chức năng 7: Tài liệu, Thông báo, Hiệu suất nhà cung cấp, Phân tích, AI và Kiểm toán (Document, Notification, Analytics, AI & Audit – MOD-18 .. MOD-23)

Bao phủ đủ 6 module hỗ trợ, phân tích & quản trị (DIAG-SM-18..DIAG-SM-23 tại Mục 6.2.18–6.2.23): Tài liệu MinIO/Scan (UC-36 -> DIAG-SEQ-20), Thông báo Đa kênh/DLQ (UC-37 -> DIAG-SEQ-21), KPI & Rủi ro NCC (UC-38 -> DIAG-SEQ-22), Dashboard/Báo cáo OLAP (UC-39 -> DIAG-SEQ-23), Trợ lý AI có kiểm soát quyền (UC-40, UC-41 -> DIAG-SEQ-04) và Kiểm toán/Webhook tập trung (UC-42 -> DIAG-SEQ-12).


![Hình 62. Sơ đồ Use Case Tài liệu, Thông báo, Hiệu suất NCC, Phân tích, AI và Kiểm toán (MOD-18 .. MOD-23) [DIAG-UC-07]](./assets/DIAG-UC-07_fig062.jpeg)

**Hình 62. Sơ đồ Use Case Tài liệu, Thông báo, Hiệu suất NCC, Phân tích, AI và Kiểm toán (MOD-18 .. MOD-23) [DIAG-UC-07]**

---

<!-- pdf-page: 220 -->
#### [Trang 220 / 687]

**Bảng 118. Đặc tả Use Case UC-36 – Quản lý tải lên, phiên bản và phân quyền tải tài liệu (Document Upload, Versioning & Secure Download)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-36 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-36 |
| Tên Use Case (Use Case Name) | Quản lý tải lên, phiên bản và phân quyền tải tài liệu (Document Upload, Versioning & Secure Download) |
| Module (Module) | MOD-18 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | All Authenticated Actors |
| Tác nhân phụ (Secondary Actor) | MinIO Object Storage |
| Mô tả (Description) | Tải lên tệp tài liệu, kiểm tra định dạng/kích thước/mã độc, quản lý phiên bản và cấp URL tải xuống bảo mật theo quyền. |
| Sự kiện kích hoạt (Trigger) | Người dùng đính kèm tệp vào PR, RFQ, Quotation, Contract, GR, Invoice hoặc hồ sơ Supplier. |
| Điều kiện tiên quyết (Preconditions) | Người dùng đang đăng nhập; Tenant chưa vượt dung lượng MinIO trong gói thuê bao. |
| Đầu vào (Inputs) | multipart file hoặc metadata upload, doc_type, entity_type, entity_id. |
| Kiểm tra dữ liệu (Validation Rules) | Kiểm tra magic bytes thực tế thuộc allowlist (PDF, DOCX, XLSX, PNG, JPG, XML); chặn file thực thi/script; dung lượng <= giới hạn cấu hình. |
| Luồng chính (Main Flow) | 1. Backend kiểm tra quota dung lượng Tenant, phần mở rộng và magic bytes MIME. 2. Tính SHA-256, quét an toàn tệp và đẩy lên MinIO theo đường dẫn phân tách tenants/{tenant_id}/... hoặc suppliers/{supplier_id}/.... 3. Tạo Document, DocumentVersion và DocumentLink. 4. Khi người dùng tải xuống: xác minh quyền xem đối tượng liên kết, ghi DocumentAccessLog và cấp pre-signed URL hiệu lực ngắn (5 phút). |
| Luồng thay thế (Alternative Flow) | A1: Tải lên phiên bản v2 cho cùng một Document giữ nguyên lịch sử v1. |
| Luồng ngoại lệ (Exception Flow) | E1: Tệp giả mạo phần mở rộng (exe đổi thành pdf) -> HTTP 415 ERR-DOC-001. E2: User Tenant B dùng document_id của Tenant A -> HTTP 403 ERR-PLAT-001. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-004, BR-030 |
| Quyền truy cập (Authorization) | PERM-DOC-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant / Supplier / Transaction Scope |
| Thay đổi trạng thái (State Changes) | DocumentVersion scan_status: PENDING -> CLEAN |
| Dữ liệu đầu ra (Output Data) | Document DTO / Pre-signed URL |
| Điều kiện sau thực hiện (Postconditions) | Tài liệu lưu trữ tập trung, an toàn và có nhật ký truy cập đầy đủ. |
| Nhật ký kiểm toán (Audit Log) | Ghi DOCUMENT_UPLOADED, DocumentAccessLog. |
| Thông báo (Notifications) | Không bắt buộc. |
| Xử lý đồng thời (Concurrency) | Version numbering theo DB lock/unique (document_id, version_number). |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-07, DIAG-SM-18, DIAG-SEQ-20, DIAG-ERD-14 |
| Entity liên quan (Related Entities) | ENT-077, ENT-078, ENT-079, ENT-080 |
| API liên quan (Related APIs) | API-DOC-001, API-DOC-002, API-DOC-003 |
| Test Case liên quan (Related Test Cases) | TC-DOC-001, TC-DOC-002, TC-SEC-006 |

---

<!-- pdf-page: 221 -->
#### [Trang 221 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-36 |
| --- | --- |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Chặn triệt để tệp độc hại giả đuôi và chặn truy cập tài liệu chéo Tenant/đối thủ. |


![Hình 63. Sơ đồ tuần tự [MOD-18]: Tải lên Tài liệu MinIO, Quét Mã độc, Liên kết và Pre-signed URL (UC-36) [DIAG-SEQ-20]](./assets/DIAG-SEQ-20_fig063.jpeg)

**Hình 63. Sơ đồ tuần tự [MOD-18]: Tải lên Tài liệu MinIO, Quét Mã độc, Liên kết và Pre-signed URL (UC-36) [DIAG-SEQ-20]**

**Bảng 119. Đặc tả Use Case UC-37 – Quản lý và nhận thông báo đa kênh (In-app & Email Notification Delivery)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-37 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-37 |
| Tên Use Case (Use Case Name) | Quản lý và nhận thông báo đa kênh (In-app & Email Notification Delivery) |
| Module (Module) | MOD-19 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | All Authenticated Actors / Notification Service |
| Tác nhân phụ (Secondary Actor) | RabbitMQ, SMTP Server |
| Mô tả (Description) | Tiếp nhận thông báo nghiệp vụ theo thời gian thực trong hệ thống và qua Email; đánh dấu đã đọc và quản lý mẫu thông báo. |
| Sự kiện kích hoạt (Trigger) | Phát sinh sự kiện nghiệp vụ (duyệt PR, mời RFQ, phát hành PO, nhận hàng, hóa đơn, thanh toán, nhắc hạn). |
| Điều kiện tiên quyết (Preconditions) | Sự kiện đã commit thành công trong DB (Transactional Outbox / After-Commit Listener). |
| Đầu vào (Inputs) | template_code, recipient_id, context_variables{}, hoặc notification_id (đánh dấu đã đọc). |
| Kiểm tra dữ liệu (Validation Rules) | Chỉ người nhận hợp lệ mới được đọc hoặc đánh dấu đã đọc thông báo của chính mình. |
| Luồng chính (Main Flow) | 1. Domain Event sau commit đẩy thông điệp vào RabbitMQ. 2. Consumer kết xuất nội dung từ NotificationTemplate, lưu bản ghi Notification (In-app) và gửi Email qua SMTP. 3. Nếu SMTP lỗi tạm thời, thử lại theo Exponential Backoff (tối đa 3 lần) rồi chuyển DLQ. 4. Người dùng xem danh sách thông báo chưa đọc và đánh dấu đã đọc. |
| Luồng thay thế (Alternative Flow) | A1: Tác vụ định kỳ gửi nhắc hạn hợp đồng sắp hết hạn hoặc phê duyệt quá SLA. |
| Luồng ngoại lệ (Exception Flow) | E1: SMTP lỗi liên tiếp -> ghi email_status=FAILED sau khi đẩy DLQ, thông báo In-app vẫn bảo toàn. |

---

<!-- pdf-page: 222 -->
#### [Trang 222 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-37 |
| --- | --- |
| Quy tắc nghiệp vụ (Business Rules) | BR-001 |
| Quyền truy cập (Authorization) | PERM-NOTI-READ |
| Phạm vi dữ liệu (Data Scope) | Own Data Scope |
| Thay đổi trạng thái (State Changes) | email_status: QUEUED -> SENT / FAILED; is_read: FALSE -> TRUE |
| Dữ liệu đầu ra (Output Data) | Notification List / Unread Count |
| Điều kiện sau thực hiện (Postconditions) | Thông báo phát đúng người, đúng ngữ cảnh mà không làm chậm giao dịch chính. |
| Nhật ký kiểm toán (Audit Log) | Ghi log gửi Email/DLQ. |
| Thông báo (Notifications) | Đây là module phát thông báo. |
| Xử lý đồng thời (Concurrency) | RabbitMQ Manual Ack + Idempotent notification dispatch. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-07, DIAG-SM-19, DIAG-SEQ-21, DIAG-ERD-14 |
| Entity liên quan (Related Entities) | ENT-081, ENT-082 |
| API liên quan (Related APIs) | API-NOTI-001, API-NOTI-002, API-NOTI-003, API-NOTI-004 |
| Test Case liên quan (Related Test Cases) | TC-NOTI-001, TC-NOTI-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Lỗi SMTP không làm rollback nghiệp vụ PR/PO; người dùng không thể đọc thông báo của người khác. |


![Hình 64. Sơ đồ tuần tự [MOD-19]: Thông báo Đa kênh In-app, Hàng đợi Email RabbitMQ Retry/DLQ và Đọc Thông báo (UC-37) [DIAG-SEQ-21]](./assets/DIAG-SEQ-21_fig064.jpeg)

**Hình 64. Sơ đồ tuần tự [MOD-19]: Thông báo Đa kênh In-app, Hàng đợi Email RabbitMQ Retry/DLQ và Đọc Thông báo (UC-37) [DIAG-SEQ-21]**

**Bảng 120. Đặc tả Use Case UC-38 – Theo dõi hiệu suất và cảnh báo rủi ro nhà cung cấp (Supplier Performance & Risk Analytics)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-38 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-38 |
| Tên Use Case (Use Case Name) | Theo dõi hiệu suất và cảnh báo rủi ro nhà cung cấp (Supplier Performance & Risk Analytics) |
| Module (Module) | MOD-20 |
| Mức ưu tiên (Priority) | Medium |
| Tác nhân chính (Primary Actor) | Procurement Manager / Procurement Officer |

---

<!-- pdf-page: 223 -->
#### [Trang 223 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-38 |
| --- | --- |
| Tác nhân phụ (Secondary Actor) | Notification Service |
| Mô tả (Description) | Tính toán tự động chỉ số giao hàng đúng hạn, tỷ lệ hàng lỗi, lập thẻ điểm đánh giá định kỳ và phát cảnh báo rủi ro nhà cung cấp. |
| Sự kiện kích hoạt (Trigger) | Có sự kiện GR/QC/Tranh chấp mới hoặc Procurement Manager lập đánh giá định kỳ. |
| Điều kiện tiên quyết (Preconditions) | Tồn tại quan hệ BuyerSupplier trong Tenant. |
| Đầu vào (Inputs) | buyer_supplier_id, period_label, criteria_scores{}, risk_level. |
| Kiểm tra dữ liệu (Validation Rules) | Điểm đánh giá 0..100; chỉ dữ liệu giao dịch thuộc chính Tenant mới được tính vào KPI của Buyer đó. |
| Luồng chính (Main Flow) | 1. Sự kiện xác nhận GR và QC tự động ghi SupplierPerformanceRecord (OTD, Defect Rate). 2. Cán bộ mua sắm tạo bảng đánh giá định kỳ (SupplierEvaluation) kết hợp số liệu tự động và đánh giá định tính. 3. Khi tỷ lệ lỗi vượt ngưỡng hoặc giấy phép sắp hết hạn, cập nhật risk_level và gửi cảnh báo tới Procurement Manager. |
| Luồng thay thế (Alternative Flow) | A1: Xem bảng xếp hạng các nhà cung cấp theo danh mục hàng hóa trong Tenant. |
| Luồng ngoại lệ (Exception Flow) | E1: Tính nhầm giao dịch của Buyer khác -> bị chặn ở tầng lọc tenant_id. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-009 |
| Quyền truy cập (Authorization) | PERM-PERF-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope |
| Thay đổi trạng thái (State Changes) | BuyerSupplier.risk_level updated; SupplierEvaluation created |
| Dữ liệu đầu ra (Output Data) | Scorecard & Risk Alert DTO |
| Điều kiện sau thực hiện (Postconditions) | Cung cấp dữ liệu khách quan hỗ trợ quyết định trao thầu và quản trị rủi ro chuỗi cung ứng. |
| Nhật ký kiểm toán (Audit Log) | Ghi SUPPLIER_EVALUATION_SAVED. |
| Thông báo (Notifications) | Cảnh báo rủi ro cao tới Procurement Manager. |
| Xử lý đồng thời (Concurrency) | Async aggregation qua RabbitMQ để không làm chậm bước xác nhận kho. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-07, DIAG-SM-20, DIAG-SEQ-22, DIAG-ERD-05 |
| Entity liên quan (Related Entities) | ENT-026, ENT-029, ENT-030 |
| API liên quan (Related APIs) | API-PERF-001, API-PERF-002 |
| Test Case liên quan (Related Test Cases) | TC-PERF-001, TC-PERF-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | KPI phản ánh đúng tỷ lệ giao đúng hạn và tỷ lệ lỗi trong phạm vi dữ liệu riêng của Buyer. |

---

<!-- pdf-page: 224 -->
#### [Trang 224 / 687]


![Hình 65. Sơ đồ tuần tự [MOD-20]: Tự động Tổng hợp KPI OTD/Lỗi, Đánh giá Định kỳ và Cảnh báo Rủi ro NCC (UC-38) [DIAG-SEQ-22]](./assets/DIAG-SEQ-22_fig065.jpeg)

**Hình 65. Sơ đồ tuần tự [MOD-20]: Tự động Tổng hợp KPI OTD/Lỗi, Đánh giá Định kỳ và Cảnh báo Rủi ro NCC (UC-38) [DIAG-SEQ-22]**

**Bảng 121. Đặc tả Use Case UC-39 – Xem bảng điều khiển và xuất báo cáo phân tích (Role-Based Dashboard & Reporting)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-39 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-39 |
| Tên Use Case (Use Case Name) | Xem bảng điều khiển và xuất báo cáo phân tích (Role-Based Dashboard & Reporting) |
| Module (Module) | MOD-21 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Requester / Department Manager / Procurement / Finance |
| Tác nhân phụ (Secondary Actor) | PostgreSQL Read Replicas/Views |
| Mô tả (Description) | Cung cấp Dashboard trực quan theo vai trò và báo cáo tổng hợp chi tiêu theo phòng ban, danh mục, thời gian, ngân sách và hiệu suất NCC. |
| Sự kiện kích hoạt (Trigger) | Người dùng mở trang chủ Dashboard hoặc mục Báo cáo phân tích. |
| Điều kiện tiên quyết (Preconditions) | Người dùng đã đăng nhập với quyền PERM-ANA-READ. |
| Đầu vào (Inputs) | date_from, date_to, department_id, category_id, export_format (JSON/CSV/XLSX/PDF). |
| Kiểm tra dữ liệu (Validation Rules) | Tự động ép bộ lọc phạm vi dữ liệu theo vai trò (Requester chỉ thấy số liệu mình; Trưởng phòng thấy phòng mình; Procurement/Finance thấy toàn Tenant). |
| Luồng chính (Main Flow) | 1. Backend kiểm tra phạm vi quyền của người gọi. 2. Truy vấn tổng hợp số liệu PR, RFQ, Quotation, PO, Hàng chờ nhận, Hóa đơn chờ xử lý, Thanh toán và Ngân sách đã dùng. 3. Trả JSON biểu đồ cho Recharts hoặc kết xuất tệp Excel/CSV/PDF tải về an toàn. |
| Luồng thay thế (Alternative Flow) | A1: Xuất báo cáo chi tiêu theo quý có kèm lọc đa chiều. |
| Luồng ngoại lệ (Exception Flow) | E1: Requester truyền tham số department_id khác để xem chi tiêu phòng khác -> bị ghi đè/từ chối HTTP 403. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-005 |
| Quyền truy cập (Authorization) | PERM-ANA-READ |
| Phạm vi dữ liệu (Data Scope) | Own / Department / Tenant Scope |

---

<!-- pdf-page: 225 -->
#### [Trang 225 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-39 |
| --- | --- |
| Thay đổi trạng thái (State Changes) | Read-only query |
| Dữ liệu đầu ra (Output Data) | Dashboard KPIs / Export Binary Stream |
| Điều kiện sau thực hiện (Postconditions) | Số liệu báo cáo chính xác, nhất quán với chứng từ gốc và không lộ dữ liệu ngoài phạm vi quyền. |
| Nhật ký kiểm toán (Audit Log) | Ghi REPORT_EXPORTED khi xuất file. |
| Thông báo (Notifications) | Không có. |
| Xử lý đồng thời (Concurrency) | Read-only query isolation, timeout bảo vệ truy vấn nặng. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-07, DIAG-SM-21, DIAG-SEQ-23 |
| Entity liên quan (Related Entities) | ENT-017, ENT-038, ENT-048, ENT-062, ENT-071, ENT-075 |
| API liên quan (Related APIs) | API-ANA-001, API-ANA-002 |
| Test Case liên quan (Related Test Cases) | TC-ANA-001, TC-ANA-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Tổng chi tiêu và số lượng chứng từ trên Dashboard khớp 100% với danh sách chứng từ trong phạm vi quyền. |


![Hình 66. Sơ đồ tuần tự [MOD-21]: Đồng bộ Read Model OLAP qua Kafka, Dashboard Phân cấp Quyền và Xuất Báo cáo (UC-39) [DIAG-SEQ-23]](./assets/DIAG-SEQ-23_fig066.jpeg)

**Hình 66. Sơ đồ tuần tự [MOD-21]: Đồng bộ Read Model OLAP qua Kafka, Dashboard Phân cấp Quyền và Xuất Báo cáo (UC-39) [DIAG-SEQ-23]**

**Bảng 122. Đặc tả Use Case UC-40 – Hỏi đáp và tra cứu dữ liệu bằng ngôn ngữ tự nhiên qua Trợ lý AI (Scoped AI Assistant Query)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-40 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-40 |
| Tên Use Case (Use Case Name) | Hỏi đáp và tra cứu dữ liệu bằng ngôn ngữ tự nhiên qua Trợ lý AI (Scoped AI Assistant Query) |
| Module (Module) | MOD-22 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | All Buyer Roles |
| Tác nhân phụ (Secondary Actor) | AI Service (Python/FastAPI), Backend Tool Gateway |

---

<!-- pdf-page: 226 -->
#### [Trang 226 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-40 |
| --- | --- |
| Mô tả (Description) | Người dùng đặt câu hỏi bằng tiếng Việt/Anh cho Trợ lý AI để tra cứu PR/PO/Ngân sách hoặc giải đáp nghiệp vụ; AI chỉ truy xuất dữ liệu qua Backend API theo đúng quyền của user. |
| Sự kiện kích hoạt (Trigger) | Người dùng gửi câu hỏi trong cửa sổ chat Trợ lý mua sắm AI. |
| Điều kiện tiên quyết (Preconditions) | Người dùng có quyền PERM-AI-USE; Tenant còn hạn mức AI Token trong tháng. |
| Đầu vào (Inputs) | conversation_id (optional), message_text, context_entity_type, context_entity_id. |
| Kiểm tra dữ liệu (Validation Rules) | Kiểm tra giới hạn độ dài prompt; bộ lọc phát hiện mẫu Prompt Injection; kiểm tra AI Token Quota của Tenant. |
| Luồng chính (Main Flow) | 1. Backend nhận yêu cầu chat, xác thực JWT và kiểm tra quota Tenant. 2. Chuyển tiếp sang AI Service kèm ngữ cảnh user_id, tenant_id, permissions, department_id (đã ký/ủy quyền ngắn hạn). 3. Khi AI cần dữ liệu, AI Service gọi lại Backend Internal Tool API có áp dụng đúng phân quyền của user đó (từ chối tự động mọi dữ liệu ngoài phạm vi). 4. AI tổng hợp câu trả lời kèm danh sách trích dẫn chứng từ (citations_json), lưu AIMessage và AIModelUsage. |
| Luồng thay thế (Alternative Flow) | A1: Người dùng hỏi cách sử dụng quy trình mua sắm khẩn cấp -> AI trả lời dựa trên tài liệu nghiệp vụ nội bộ. |
| Luồng ngoại lệ (Exception Flow) | E1: Prompt yêu cầu xem PR/Lương/Báo giá của Tenant khác hoặc bỏ qua chỉ thị hệ thống -> bị chặn HTTP 403 ERR-AI-001 hoặc từ chối an toàn. E2: Hết AI Quota tháng -> HTTP 429. |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-004, BR-031 |
| Quyền truy cập (Authorization) | PERM-AI-USE |
| Phạm vi dữ liệu (Data Scope) | Strict User Permission Scope |
| Thay đổi trạng thái (State Changes) | AIConversation & AIMessage appended; AIModelUsage logged |
| Dữ liệu đầu ra (Output Data) | AI Reply + Citations JSON |
| Điều kiện sau thực hiện (Postconditions) | AI hỗ trợ tra cứu nhanh mà không bao giờ vượt rào phân quyền hay tự thực thi giao dịch. |
| Nhật ký kiểm toán (Audit Log) | Ghi AI_QUERY_EXECUTED, AI_POLICY_BLOCKED. |
| Thông báo (Notifications) | Không có. |
| Xử lý đồng thời (Concurrency) | Rate Limit theo User/Tenant + Token Quota check. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-12, DIAG-SM-22, DIAG-SEQ-04, DIAG-ARC-06, DIAG-ERD-15 |
| Entity liên quan (Related Entities) | ENT-084, ENT-085, ENT-087, ENT-088 |
| API liên quan (Related APIs) | API-AI-001 |
| Test Case liên quan (Related Test Cases) | TC-AI-001, TC-SEC-008, TC-SEC-009 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | AI không thể đọc dữ liệu Tenant khác hoặc phòng ban ngoài quyền dù bị tấn công Prompt Injection. |

---

<!-- pdf-page: 227 -->
#### [Trang 227 / 687]


![Hình 67. Sơ đồ tuần tự [MOD-22]: Truy vấn Trợ lý AI qua API Gateway và Scoped Internal Tools (UC-40) [DIAG-SEQ-04]](./assets/DIAG-SEQ-04_fig067.jpeg)

**Hình 67. Sơ đồ tuần tự [MOD-22]: Truy vấn Trợ lý AI qua API Gateway và Scoped Internal Tools (UC-40) [DIAG-SEQ-04]**

**Bảng 123. Đặc tả Use Case UC-41 – AI phân tích báo giá, lịch sử giá, gợi ý NCC và tóm tắt tài liệu (AI Analysis & Drafting Support)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-41 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-41 |
| Tên Use Case (Use Case Name) | AI phân tích báo giá, lịch sử giá, gợi ý NCC và tóm tắt tài liệu (AI Analysis & Drafting Support) |
| Module (Module) | MOD-22 |
| Mức ưu tiên (Priority) | High |
| Tác nhân chính (Primary Actor) | Procurement Officer / Procurement Manager / Finance Officer |
| Tác nhân phụ (Secondary Actor) | AI Service (Python/FastAPI), Backend Tool Gateway |
| Mô tả (Description) | AI thực hiện phân tích so sánh báo giá, phát hiện bất thường giá so với lịch sử mua hàng, gợi ý nhà cung cấp phù hợp, tóm tắt hợp đồng/PR và gợi ý soạn thảo PR/RFQ. |
| Sự kiện kích hoạt (Trigger) | Người dùng bấm nút 'Phân tích bằng AI', 'Tóm tắt hợp đồng' hoặc 'Gợi ý tạo PR/RFQ'. |
| Điều kiện tiên quyết (Preconditions) | Người dùng có quyền xem chứng từ nguồn và quyền PERM-AI-USE. |
| Đầu vào (Inputs) | analysis_type, target_entity_type, target_entity_id (hoặc draft_prompt). |
| Kiểm tra dữ liệu (Validation Rules) | Đầu ra từ LLM bắt buộc qua kiểm tra lược đồ Pydantic trên FastAPI; nếu là phân tích tài liệu gắn document_version_id hiện hành. |
| Luồng chính (Main Flow) | 1. Backend kiểm tra quyền đọc của người dùng đối với chứng từ nguồn (ví dụ: không cho NCC chạy phân tích báo giá đối thủ). 2. AI Service truy xuất dữ liệu hợp lệ (các báo giá trong RFQ của Tenant, lịch sử PO cũ cùng danh mục, hợp đồng). 3. LLM sinh phân tích có cấu trúc JSON (Pydantic validated), kèm cảnh báo giá bất thường hoặc điều khoản rủi ro. 4. Lưu vào AIAnalysis ở trạng thái PENDING_REVIEW và hiển thị rõ nút để con người xác nhận hoặc chỉnh sửa. |
| Luồng thay thế (Alternative Flow) | A1: Gợi ý cấu trúc PR/RFQ nháp điền sẵn vào form để Requester/Procurement kiểm tra lại và tự bấm Lưu/Gửi. |
| Luồng ngoại lệ (Exception Flow) | E1: Mô hình AI trả JSON sai cấu trúc hoặc quá thời gian -> trả lỗi an toàn ERR-AI-002 để người dùng thao tác thủ công. E2: Tài liệu nguồn bị đổi version khi đang phân tích -> đánh dấu kết quả cũ SUPERSEDED. |
| Quy tắc nghiệp vụ (Business Rules) | BR-031 |
| Quyền truy cập (Authorization) | PERM-AI-USE + Read Permission on Target Entity |
| Phạm vi dữ liệu (Data Scope) | Tenant / User Scope |

---

<!-- pdf-page: 228 -->
#### [Trang 228 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-41 |
| --- | --- |
| Thay đổi trạng thái (State Changes) | AIAnalysis created (PENDING_REVIEW -> ACCEPTED/DISMISSED) |
| Dữ liệu đầu ra (Output Data) | AIAnalysis Structured DTO |
| Điều kiện sau thực hiện (Postconditions) | Mọi đề xuất AI đều có căn cứ trích dẫn và luôn đòi hỏi con người xác nhận hành động nghiệp vụ cuối. |
| Nhật ký kiểm toán (Audit Log) | Ghi AI_ANALYSIS_GENERATED, AI_USER_FEEDBACK. |
| Thông báo (Notifications) | Không tự động gửi ra ngoài. |
| Xử lý đồng thời (Concurrency) | Kiểm tra document.current_version_id trước khi áp dụng kết quả phân tích. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-BPMN-12, DIAG-SM-22, DIAG-SEQ-04, DIAG-ARC-06, DIAG-ERD-15 |
| Entity liên quan (Related Entities) | ENT-083, ENT-086, ENT-087 |
| API liên quan (Related APIs) | API-AI-002, API-AI-003, API-AI-004 |
| Test Case liên quan (Related Test Cases) | TC-AI-002, TC-AI-003, TC-AI-004, TC-CONC-018 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | AI tuyệt đối không tự duyệt PR, không tự trao thầu, không tự phát hành PO và luôn báo lỗi an toàn khi output sai schema. |

**Bảng 124. Đặc tả Use Case UC-42 – Tra cứu Nhật ký kiểm toán, AI Usage và cấu hình tích hợp (Audit Log & Integration Administration)**


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-42 |
| --- | --- |
| Mã Use Case (Use Case ID) | UC-42 |
| Tên Use Case (Use Case Name) | Tra cứu Nhật ký kiểm toán, AI Usage và cấu hình tích hợp (Audit Log & Integration Administration) |
| Module (Module) | MOD-23 |
| Mức ưu tiên (Priority) | Critical |
| Tác nhân chính (Primary Actor) | Company Admin / Platform Admin |
| Tác nhân phụ (Secondary Actor) | Audit Service |
| Mô tả (Description) | Tra cứu lịch sử kiểm toán bất biến, giám sát tiêu thụ AI theo Tenant và cấu hình kết nối tích hợp ERP/Payment Webhook. |
| Sự kiện kích hoạt (Trigger) | Quản trị viên mở phân hệ Kiểm toán, Giám sát hệ thống hoặc Cấu hình tích hợp. |
| Điều kiện tiên quyết (Preconditions) | Người dùng giữ vai trò Company Admin (Tenant Scope) hoặc Platform Admin (System Scope). |
| Đầu vào (Inputs) | Bộ lọc ngày giờ, actor_id, action, entity_type, correlation_id; hoặc cấu hình Integration (provider, endpoint, secret). |
| Kiểm tra dữ liệu (Validation Rules) | Không tồn tại API sửa hoặc xóa bản ghi audit_logs; secret tích hợp phải được mã hóa AES-256-GCM trước khi lưu DB và che ẩn khi hiển thị. |
| Luồng chính (Main Flow) | 1. Quản trị viên lọc nhật ký theo chứng từ, người thao tác hoặc correlation_id để xem chi tiết old_value_json /new_value_json. 2. Xem bảng thống kê AIModelUsage theo người dùng/thời gian và tỷ lệ lỗi. 3. Thiết lập/xoay vòng khóa bí mật Webhook trên bảng integrations. |
| Luồng thay thế (Alternative Flow) | A1: Export nhật ký kiểm toán dạng CSV/JSON phục vụ kiểm toán nội bộ. |
| Luồng ngoại lệ (Exception Flow) | E1: Company Admin cố xem Audit Log của Tenant khác -> bị khóa chặt theo tenant_id từ JWT. |

---

<!-- pdf-page: 229 -->
#### [Trang 229 / 687]


| Trường đặc tả (Use Case Field) | Nội dung đặc tả – UC-42 |
| --- | --- |
| Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-029, BR-032 |
| Quyền truy cập (Authorization) | PERM-AUD-READ / PERM-PLAT-MANAGE |
| Phạm vi dữ liệu (Data Scope) | Tenant Scope (Company Admin) / System Scope (Platform Admin) |
| Thay đổi trạng thái (State Changes) | Integration active/inactive; AuditLog append-only |
| Dữ liệu đầu ra (Output Data) | AuditLog Page / AI Usage Metrics / Masked Integration DTO |
| Điều kiện sau thực hiện (Postconditions) | Toàn bộ lịch sử vận hành và tích hợp được minh bạch, truy vết đầu cuối. |
| Nhật ký kiểm toán (Audit Log) | Ghi INTEGRATION_CONFIG_CHANGED, AUDIT_LOG_EXPORTED. |
| Thông báo (Notifications) | Cảnh báo khi AI Quota sắp đạt ngưỡng. |
| Xử lý đồng thời (Concurrency) | Append-only DB privilege trên audit_logs. |
| Sơ đồ liên quan (Related Diagrams) | DIAG-UC-07, DIAG-SM-23, DIAG-SEQ-12, DIAG-ERD-15 |
| Entity liên quan (Related Entities) | ENT-087, ENT-088, ENT-089, ENT-090 |
| API liên quan (Related APIs) | API-AUD-001, API-AUD-002, API-AUD-003 |
| Test Case liên quan (Related Test Cases) | TC-AUD-001, TC-AUD-002 |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Không thể xóa/sửa bản ghi audit_logs; khóa bí mật tích hợp không bao giờ trả plain-text qua API. |


![Hình 68. Sơ đồ tuần tự [MOD-23]: Nhật ký Kiểm toán Tập trung qua Kafka, Giám sát AI Usage và Tích hợp Webhook (UC-42) [DIAG-SEQ-12]](./assets/DIAG-SEQ-12_fig068.jpeg)

**Hình 68. Sơ đồ tuần tự [MOD-23]: Nhật ký Kiểm toán Tập trung qua Kafka, Giám sát AI Usage và Tích hợp Webhook (UC-42) [DIAG-SEQ-12]**

## 6.4. Quy tắc truy vết chức năng (Functional Traceability)

Mọi yêu cầu chức năng trong hệ thống tuân thủ nguyên tắc truy vết khép kín theo chuỗi: Module -> FR -> Use Case -> Business Rule -> Actor/Permission -> Diagram -> Entity -> API -> Test Case. Không tồn tại yêu cầu chức năng không có ca kiểm thử, không tồn tại API không gắn với Use Case nghiệp vụ và không tồn tại thực thể cơ sở dữ liệu tách rời khỏi đặc tả chức năng. Bảng truy vết đầy đủ của toàn bộ 74 FR được tổng hợp tại Phụ lục M.

---
