# Chương 12. Đặc tả API và hợp đồng thông điệp (API and Messaging Requirements)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `402` – `459`

---

<!-- pdf-page: 402 -->
#### [Trang 402 / 687]

# CHƯƠNG 12. ĐẶC TẢ API VÀ HỢP ĐỒNG THÔNG ĐIỆP (API AND MESSAGING REQUIREMENTS)

## 12.1. Tổng quan API (API Overview)

Procurement Hub áp dụng thiết kế API-first theo chuẩn RESTful JSON + OpenAPI 3.1, phân tách rành mạch hai lớp giao tiếp: (1) 110 Public APIs (/api/v1/*, ánh xạ 1:1 mỗi ID ứng với đúng một cặp Method + Path) phục vụ Client qua GW-01 API Gateway; và (2) 13 Internal APIs (/internal/v1/*) chỉ dành riêng cho giao tiếp đồng bộ giữa các Microservices trong app_internal_net. Các đặc tả máy đọc được (Machine-readable Contracts) gồm OpenAPI 3.1 (contracts/openapi/), AsyncAPI (contracts/asyncapi/), JSON Schema cho Error Envelope & Event Envelope (contracts/schemas/) là sản phẩm quản lý phiên bản chính thức trong kho mã nguồn, tách biệt khỏi route nội bộ /v3/api-docs (chỉ bật ở môi trường Dev/Staging).

## 12.2. Quy ước thiết kế API (API Design Conventions)

- Định danh tài nguyên danh từ số nhiều: /api/v1/purchase-requisitions, /api/v1/rfqs, /api/v1/purchase-orders, /api/v1/invoices.

- Phân tách không gian cổng Portal theo tiền tố: /api/v1/platform/* (Platform Admin), /api/v1/supplier-portal/* (Supplier Portal), /api/v1/webhooks/* (External Webhooks), /api/v1/* (Buyer Portal).

- Chuẩn định dạng dữ liệu: Tiền tệ truyền dạng chuỗi hoặc số thập phân chính xác ("22000000.0000") kèm currency ISO-4217; ngày giờ chuẩn ISO-8601 UTC (2026-12-30T10:00:00Z); khóa chính UUIDv4.

## 12.3. Xác thực API (API Authentication)

Mọi API (trừ /auth/login, /auth/register, /auth/verify-email, /auth/password/forgot|reset và Webhook dùng HMAC) bắt buộc gửi Header Authorization: Bearer <Access_JWT>. Token có TTL 15 phút;

làm mới qua /api/v1/auth/refresh (Refresh Token Rotation).

## 12.4. Phân quyền API (API Authorization)

Controller đánh dấu quyền yêu cầu (PERM-*) và tầng Application Service kiểm tra phạm vi sở hữu (System, Tenant, Department, Own, Supplier, Transaction). Vi phạm quyền trả chuẩn HTTP 403 (ERR-AUTH-003, ERR-PLAT-001, hoặc ERR-SUP-001).

## 12.5. Quản lý Tenant Context qua API Gateway (Gateway & Signed Tenant Context)

Mọi Microservice hạ nguồn tuyệt đối KHÔNG tin tưởng X-Tenant-Id thô từ trình duyệt gửi lên ([CONFIRMED]).

Nguồn chuẩn duy nhất (Authoritative Source of Truth) luôn là claim đã ký bên trong JWT Access Token. GW-01 API Gateway chuẩn hóa kiểm tra, xóa bỏ header client thô và cấp phát Signed Internal Context Token (X-Internal-Context) thống nhất theo đúng cổng Portal dưới đây:

**Bảng 382. Quy chuẩn hợp đồng Header X-Tenant-Id và Signed Internal Context trên 3 Portal (Canonical X-Tenant-Id Contract Matrix)**


| Không gian Portal / Tiền tố API | Nguồn chuẩn định danh (JWT Claims) | Quy tắc Header X-Tenant-Id từ Client | Hành vi GW-01 & Dữ liệu truyền xuống Service (X-Internal-Context) |
| --- | --- | --- | --- |

---

<!-- pdf-page: 403 -->
#### [Trang 403 / 687]


| Không gian Portal / Tiền tố API | Nguồn chuẩn định danh (JWT Claims) | Quy tắc Header X-Tenant-Id từ Client | Hành vi GW-01 & Dữ liệu truyền xuống Service (X-Internal-Context) |
| --- | --- | --- | --- |
| Buyer Portal (/api/v1/* trừ /auth, /platform, /supplier-portal, /webhooks) | JWT.tenant_id (UUID bắt buộc, NOT NULL) + JWT.portal_scope = BUYER | Tùy chọn (Optional Consistency Selector). Nếu Client không gửi -> lấy JWT.tenant_id. Nếu Client gửi -> bắt buộc khớp tuyệt đối với JWT.tenant_id (lệch -> chặn tức thì HTTP 403 ERR-PLAT-001 & ghi Audit). | GW-01 XÓA BỎ header X-Tenant-Id và mọi header nội bộ của Client; ký X-Internal-Context mang tenant_id = JWT.tenant_id, user_id, dept_id, roles. Microservice chỉ đọc X-Internal-Context. |
| Platform Admin Portal (/api/v1/platform/*) | JWT.tenant_id IS NULL + JWT.portal_scope = PLATFORM_ADMIN + JWT.mfa_verified = true | Bị bỏ qua / Cấm dùng để mạo danh Tenant. Target Tenant khi vận hành SaaS truyền qua Path/Body (/platform/tenants/{tenantId} ). | Từ chối HTTP 401/403 nếu thiếu mfa_verified=true; ký X-Internal-Context (tenant_id = NULL, portal_scope = SYSTEM). Platform Admin dùng System Scope. |
| Supplier Portal (/api/v1/supplier-portal/*) | JWT.supplier_id (UUID bắt buộc) + JWT.tenant_id IS NULL + JWT.portal_scope = SUPPLIER | Không dùng làm Tenant khóa cố định (1 NCC làm việc với nhiều Buyer). Nếu gửi kèm X-Tenant-Id cho thao tác theo Buyer cụ thể -> đối chiếu quan hệ BuyerSupplier hợp lệ (APPROVED), không bao giờ thay thế JWT.supplier_id. | GW-01 strip header giả từ Client; ký X-Internal-Context mang supplier_id = JWT.supplier_id. SVC-02/03/05/07 lọc cứng WHERE supplier_id = :ctxSupplierId. |

## 12.6. Cấu trúc Request và Response (Request and Response Format)

**Bảng 383. Quy chuẩn cấu trúc JSON Request và Response (Standard API Envelope)**


| Loại Payload | Cấu trúc JSON chuẩn (Standard Envelope) |
| --- | --- |
| Response Thành công (Single / Action) | {"data": { ... }, "meta": {"timestamp": "2026-12-09T16:00:00Z", "correlationId": "trc_9a81f2"}} |
| Response Danh sách phân trang | {"data": {"items": [ ... ], "page": 0, "size": 20, "totalElements": 145, "totalPages": 8}, "meta": {"correlationId": "..."}} |
| Response Lỗi chuẩn (Error Envelope) | {"error": {"code": "ERR-BUD-001", "message": "Số dư ngân sách khả dụng không đủ.", "fieldErrors": [], "correlationId": "trc_9a81f2", "timestamp": "..."}} |

## 12.7. Phân trang và Cursor Pagination (Pagination Strategy)

Tất cả endpoint truy vấn danh sách đều áp dụng phân trang bắt buộc (size mặc định 20, tối đa 100): hỗ trợ Page/Size truyền thống cho danh mục nhỏ và Keyset Cursor Pagination (cursor, limit dựa trên chỉ mục (tenant_id, status, created_at DESC, id DESC)) cho bảng giao dịch lớn quy mô hàng triệu bản ghi để tránh suy giảm hiệu năng OFFSET.

## 12.8. Lọc và tìm kiếm (Filtering and Searching)

Hỗ trợ lọc theo tham số chuẩn status, departmentId, categoryId, supplierId, from, to (ISO-8601) và tìm kiếm từ khóa keyword. Mọi tham số sort đều phải kiểm tra qua allowlist cột hợp lệ của thực thể để chống SQL/JPQL Injection.

## 12.9. Quy ước mã lỗi (Error Code Convention)

Mã lỗi nghiệp vụ và hệ thống tuân theo định dạng ERR-<MODULE>-<NNN> ánh xạ nhất quán với HTTP Status Code (chi tiết toàn bộ 35 mã lỗi tại Phụ lục J):

---

<!-- pdf-page: 404 -->
#### [Trang 404 / 687]

**Bảng 384. Trích yếu nhóm mã lỗi API tiêu chuẩn (Representative API Error Codes – Xem đầy đủ tại Phụ lục J)**


| Mã lỗi (Error Code) | HTTP | Nhóm | Thông điệp chuẩn tiếng Việt (Standard Message) |
| --- | --- | --- | --- |
| ERR-AUTH-001 | 401 | AUTH | Thông tin đăng nhập không chính xác hoặc tài khoản chưa được xác minh. |
| ERR-AUTH-002 | 401 | AUTH | Access Token hoặc Refresh Token đã hết hạn hoặc không hợp lệ. |
| ERR-AUTH-003 | 403 | AUTH | Người dùng không có quyền thực hiện thao tác này. |
| ERR-AUTH-004 | 401 | AUTH | Phiên làm việc đã bị thu hồi do thay đổi quyền hoặc mật khẩu. |
| ERR-AUTH-005 | 423 | AUTH | Tài khoản tạm bị khóa do đăng nhập sai vượt số lần quy định. |
| ERR-PLAT-001 | 403 | PLAT | Truy cập chéo Tenant bị từ chối tuyệt đối (Cross-tenant access denied). |
| ERR-PLAT-002 | 403 | PLAT | Tổ chức (Tenant) đang ở trạng thái tạm ngừng hoặc hết hạn thuê bao. |
| ERR-PLAT-003 | 429 | PLAT | Tenant đã vượt hạn mức sử dụng của gói dịch vụ (Quota exceeded). |
| ERR-BUD-001 | 422 | BUD | Số dư ngân sách khả dụng không đủ để thực hiện giữ chỗ/cam kết. |
| ERR-BUD-002 | 422 | BUD | Kỳ ngân sách đã đóng hoặc chưa được kích hoạt. |
| ERR-SUP-001 | 403 | SUP | Nhà cung cấp không có quyền xem dữ liệu của Buyer khác hoặc báo giá đối thủ. |
| ERR-SUP-002 | 422 | SUP | Quan hệ BuyerSupplier chưa ở trạng thái APPROVED nên không thể mời RFQ hoặc tạo PO. |
| ERR-SUP-003 | 410 | SUP | Mã lời mời nhà cung cấp (Invitation Token) không hợp lệ, đã sử dụng hoặc hết hạn. |
| ERR-PR-001 | 422 | PR | Yêu cầu mua hàng phải có ít nhất một mặt hàng hợp lệ. |
| ERR-PR-003 | 409 | PR | Không thể chỉnh sửa PR khi đang ở trạng thái chờ phê duyệt hoặc đã xử lý. |
| ERR-PR-004 | 409 | PR | Số lượng mặt hàng PR còn lại không đủ để phân bổ sang RFQ/PO. |

## 12.10. Danh mục API theo module (API Catalogue)

Dưới đây là đặc tả đầy đủ 22 trường cho toàn bộ 110 API RESTful (tỷ lệ 1:1 mỗi mã ứng với một cặp Method + Path) phân theo 23 module nghiệp vụ:

### 12.10.1. API MOD-01 – Quản lý xác thực và phân quyền (Authentication and Authorization)

**Bảng 385. Đặc tả giao diện lập trình API-AUTH-001 – POST /api/v1/auth/register (API Specification)**

Thuộc tính API (API Specification Field) Đặc tả chi tiết – API-AUTH-001

---

<!-- pdf-page: 405 -->
#### [Trang 405 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-001 |
| --- | --- |
| API ID / Module | API-AUTH-001 \| MOD-01 |
| Tên chức năng (Function Name) | Đăng ký tài khoản (Register Account) |
| HTTP Method & Endpoint | POST /api/v1/auth/register|
| Mô tả (Description) | Đăng ký tài khoản Nhà cung cấp tự đăng ký hoặc khởi tạo tài khoản doanh nghiệp. |
| Actor & Permission | Actor: Supplier / Public \| Permission: Public (Rate-limited) |
| Tenant Scope | Global / Supplier |
| Headers | Content-Type: application/json, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"accountType":"SUPPLIER","email":"sales@abc.vn","password":"***","full Name":"Nguyen Van A","company":{"legalName":"Cong ty ABC","taxCode":"0101234567","countryCode":"VN"}} |
| Response Body | {"data":{"accountId":"uuid","status":"PENDING_VERIFICATION"}} |
| Validation & Business Rules | Val: Email hợp lệ; mật khẩu >=10 ký tự đủ độ phức tạp. \| BR: BR-003 |
| HTTP Status & Error Codes | Status: 201, 400, 409, 429 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique email/taxCode constraint |
| Related Use Cases & Entities | UC: UC-01, UC-11 \| Entity: ENT-006, ENT-020, ENT-021 |

**Bảng 386. Đặc tả giao diện lập trình API-AUTH-002 – POST /api/v1/auth/verify-email (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-002 |
| --- | --- |
| API ID / Module | API-AUTH-002 \| MOD-01 |
| Tên chức năng (Function Name) | Xác minh email tài khoản (Verify Email) |
| HTTP Method & Endpoint | POST /api/v1/auth/verify-email|
| Mô tả (Description) | Xác thực mã token kích hoạt tài khoản. |
| Actor & Permission | Actor: User / Supplier \| Permission: Public |
| Tenant Scope | Account Scope |
| Headers | Content-Type: application/json |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"token":"verif_token_xyz"} |
| Response Body | {"data":{"status":"ACTIVE"}} |
| Validation & Business Rules | Val: Token tồn tại và chưa hết hạn. \| BR: BR-003 |
| HTTP Status & Error Codes | Status: 200, 400, 410 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: Idempotent safe \| Concurrency: Atomic status update |
| Related Use Cases & Entities | UC: UC-01 \| Entity: ENT-006, ENT-021 |

**Bảng 387. Đặc tả giao diện lập trình API-AUTH-003 – POST /api/v1/auth/login (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-003 |
| --- | --- |
| API ID / Module | API-AUTH-003 \| MOD-01 |
| Tên chức năng (Function Name) | Đăng nhập hệ thống & Xác thực MFA Platform Admin (Login & MFA) |
| HTTP Method & Endpoint | POST /api/v1/auth/login|
| Mô tả (Description) | Xác thực thông tin, bắt buộc thử thách MFA (TOTP/Backup Code) đối với Platform Admin trước khi cấp Access Token đầy đủ (mfaVerified=true) + Refresh Token. |

---

<!-- pdf-page: 406 -->
#### [Trang 406 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-003 |
| --- | --- |
| Actor & Permission | Actor: All Actors \| Permission: Public (Rate-limited) |
| Tenant Scope | System / Tenant / Supplier |
| Headers | Content-Type: application/json, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"portalType":"BUYER\|PLATFORM\|SUPPLIER","tenantCode":"acme-vn","email":"buyer@acme.vn","password":"***","otpCode":"Optional/MU ST for PLATFORM"} |
| Response Body | {"data":{"accessToken":"jwt","expiresIn":900,"actorType":"BUYER_USER\|P LATFORM_ADMIN","mfaVerified":true,"tenantId":"uuid","permissions":["P R_CREATE"]}} |
| Validation & Business Rules | Val: Email/mật khẩu không trống; khóa tạm sau 5 lần sai; Platform Admin BẮT BUỘC otpCode hợp lệ mới cấp full JWT. \| BR: BR-001, BR-002, BR-003 |
| HTTP Status & Error Codes | Status: 200, 202 (MFA Challenge), 401, 403, 423, 429 \| Errors: ERR-AUTH-001, ERR-AUTH-005, ERR-PLAT-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Atomic failed_login_attempts counter + TOTP replay prevention |
| Related Use Cases & Entities | UC: UC-02 \| Entity: ENT-001, ENT-006, ENT-007, ENT-021 |

**Bảng 388. Đặc tả giao diện lập trình API-AUTH-004 – POST /api/v1/auth/refresh (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-004 |
| --- | --- |
| API ID / Module | API-AUTH-004 \| MOD-01 |
| Tên chức năng (Function Name) | Làm mới phiên đăng nhập (Refresh Token) |
| HTTP Method & Endpoint | POST /api/v1/auth/refresh|
| Mô tả (Description) | Đổi Refresh Token mới theo cơ chế Rotation. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: Authenticated |
| Tenant Scope | Session Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"refreshToken":"opaque_rt"} |
| Response Body | {"data":{"accessToken":"new_jwt","expiresIn":900}} |
| Validation & Business Rules | Val: Refresh token chưa hết hạn và chưa bị thu hồi. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 401 \| Errors: ERR-AUTH-002, ERR-AUTH-004 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on user_sessions during rotation |
| Related Use Cases & Entities | UC: UC-02 \| Entity: ENT-007 |

**Bảng 389. Đặc tả giao diện lập trình API-AUTH-010 – POST /api/v1/auth/logout (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-010 |
| --- | --- |
| API ID / Module | API-AUTH-010 \| MOD-01 |
| Tên chức năng (Function Name) | Đăng xuất phiên hiện tại (Logout) |
| HTTP Method & Endpoint | POST /api/v1/auth/logout|
| Mô tả (Description) | Thu hồi Refresh Token và đánh dấu phiên đăng xuất trên user_sessions. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: Authenticated |
| Tenant Scope | Session Scope |

---

<!-- pdf-page: 407 -->
#### [Trang 407 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-010 |
| --- | --- |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"refreshToken":"opaque_rt"} |
| Response Body | {"data":{"loggedOut":true}} |
| Validation & Business Rules | Val: Phiên thuộc về người dùng hiện tại. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 401 \| Errors: ERR-AUTH-002 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Row update |
| Related Use Cases & Entities | UC: UC-02 \| Entity: ENT-007 |

**Bảng 390. Đặc tả giao diện lập trình API-AUTH-005 – GET /api/v1/auth/sessions (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-005 |
| --- | --- |
| API ID / Module | API-AUTH-005 \| MOD-01 |
| Tên chức năng (Function Name) | Xem danh sách phiên đăng nhập (List Sessions) |
| HTTP Method & Endpoint | GET /api/v1/auth/sessions|
| Mô tả (Description) | Xem danh sách phiên thiết bị đang mở của chính người dùng hiện tại. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: Authenticated |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: page, size |
| Request Body | - |
| Response Body | {"data":[{"id":"uuid","ipAddress":"1.2.3.4","createdAt":"..."}]} |
| Validation & Business Rules | Val: Chỉ trả phiên thuộc chính người dùng hiện tại. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 401 \| Errors: ERR-AUTH-002 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-02 \| Entity: ENT-007 |

**Bảng 391. Đặc tả giao diện lập trình API-AUTH-011 – DELETE /api/v1/auth/sessions/{id} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-011 |
| --- | --- |
| API ID / Module | API-AUTH-011 \| MOD-01 |
| Tên chức năng (Function Name) | Thu hồi phiên đăng nhập từ xa (Revoke Session) |
| HTTP Method & Endpoint | DELETE /api/v1/auth/sessions/{id}|
| Mô tả (Description) | Thu hồi một phiên đăng nhập cụ thể thuộc chính người dùng hiện tại. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: Authenticated |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: id \| Query: - |
| Request Body | - |
| Response Body | {"data":{"revoked":true}} |
| Validation & Business Rules | Val: Chỉ thao tác phiên thuộc chính người dùng hiện tại. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 401, 403 \| Errors: ERR-AUTH-002, ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Row update |

---

<!-- pdf-page: 408 -->
#### [Trang 408 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-011 |
| --- | --- |
| Related Use Cases & Entities | UC: UC-02 \| Entity: ENT-007 |

**Bảng 392. Đặc tả giao diện lập trình API-AUTH-006 – POST /api/v1/auth/password/forgot (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-006 |
| --- | --- |
| API ID / Module | API-AUTH-006 \| MOD-01 |
| Tên chức năng (Function Name) | Yêu cầu quên mật khẩu (Forgot Password) |
| HTTP Method & Endpoint | POST /api/v1/auth/password/forgot|
| Mô tả (Description) | Gửi email chứa mã token đặt lại mật khẩu một lần tới địa chỉ đã đăng ký. |
| Actor & Permission | Actor: All Actors \| Permission: Public (Rate-limited) |
| Tenant Scope | Account Scope |
| Headers | Content-Type: application/json |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"email":"user@acme.vn","portalType":"BUYER","tenantCode":"acme-vn"} |
| Response Body | {"data":{"message":"Nếu email tồn tại, hướng dẫn đặt lại mật khẩu đã được gửi."}} |
| Validation & Business Rules | Val: Email đúng định dạng; chống dò tìm tài khoản. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 400, 429 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Rate-limited via Redis |
| Related Use Cases & Entities | UC: UC-03 \| Entity: ENT-006 |

**Bảng 393. Đặc tả giao diện lập trình API-AUTH-012 – POST /api/v1/auth/password/reset (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-012 |
| --- | --- |
| API ID / Module | API-AUTH-012 \| MOD-01 |
| Tên chức năng (Function Name) | Đặt lại mật khẩu bằng token (Reset Password) |
| HTTP Method & Endpoint | POST /api/v1/auth/password/reset|
| Mô tả (Description) | Hoàn tất đặt lại mật khẩu bằng token một lần và thu hồi toàn bộ phiên cũ. |
| Actor & Permission | Actor: All Actors \| Permission: Public (Rate-limited) |
| Tenant Scope | Account Scope |
| Headers | Content-Type: application/json |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"token":"reset_token_xyz","newPassword":"***"} |
| Response Body | {"data":{"reset":true}} |
| Validation & Business Rules | Val: Token reset hợp lệ, chưa hết hạn và dùng đúng 1 lần. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 400, 410, 429 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Invalidate all user_sessions & auth_version+1 |
| Related Use Cases & Entities | UC: UC-03 \| Entity: ENT-006, ENT-007 |

**Bảng 394. Đặc tả giao diện lập trình API-AUTH-007 – PUT /api/v1/auth/password (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-007 |
| --- | --- |
| API ID / Module | API-AUTH-007 \| MOD-01 |

---

<!-- pdf-page: 409 -->
#### [Trang 409 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-007 |
| --- | --- |
| Tên chức năng (Function Name) | Đổi mật khẩu (Change Password) |
| HTTP Method & Endpoint | PUT /api/v1/auth/password|
| Mô tả (Description) | Đổi mật khẩu tài khoản đang đăng nhập và thu hồi các phiên cũ. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: Authenticated |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"currentPassword":"***","newPassword":"***"} |
| Response Body | {"data":{"changed":true}} |
| Validation & Business Rules | Val: Mật khẩu cũ khớp; mật khẩu mới đạt chính sách. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 400, 401 \| Errors: ERR-AUTH-001, ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Atomic auth_version+1 |
| Related Use Cases & Entities | UC: UC-03 \| Entity: ENT-006, ENT-021 |

**Bảng 395. Đặc tả giao diện lập trình API-AUTH-008 – POST /api/v1/roles (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-008 |
| --- | --- |
| API ID / Module | API-AUTH-008 \| MOD-01 |
| Tên chức năng (Function Name) | Tạo vai trò RBAC mới (Create Role) |
| HTTP Method & Endpoint | POST /api/v1/roles|
| Mô tả (Description) | Tạo vai trò tùy chỉnh và gán danh sách quyền cho vai trò trong Tenant. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-AUTH-ROLE-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"code":"PROC_LEAD","name":"Trưởng nhóm mua sắm","dataScope":"TENANT","permissionIds":["uuid"]} |
| Response Body | {"data":{"id":"uuid","code":"PROC_LEAD","permissions":[...]}} |
| Validation & Business Rules | Val: Không gán quyền cấp SYSTEM cho Role Tenant. \| BR: BR-001, BR-002 |
| HTTP Status & Error Codes | Status: 201, 403, 409 \| Errors: ERR-AUTH-003, ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique (tenant_id, code) |
| Related Use Cases & Entities | UC: UC-04 \| Entity: ENT-008, ENT-009, ENT-011 |

**Bảng 396. Đặc tả giao diện lập trình API-AUTH-013 – GET /api/v1/roles (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-013 |
| --- | --- |
| API ID / Module | API-AUTH-013 \| MOD-01 |
| Tên chức năng (Function Name) | Danh sách vai trò RBAC trong Tenant (List Roles) |
| HTTP Method & Endpoint | GET /api/v1/roles|
| Mô tả (Description) | Tra cứu danh sách vai trò và ma trận quyền tương ứng trong Tenant. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-AUTH-ROLE-MANAGE |
| Tenant Scope | Tenant Scope |

---

<!-- pdf-page: 410 -->
#### [Trang 410 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-013 |
| --- | --- |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: page, size, search |
| Request Body | - |
| Response Body | {"data":{"items":[{"id":"uuid","code":"PROC_LEAD"}]}} |
| Validation & Business Rules | Val: Lọc theo tenant_id. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-04 \| Entity: ENT-008, ENT-009, ENT-011 |

**Bảng 397. Đặc tả giao diện lập trình API-AUTH-014 – PUT /api/v1/roles/{id} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-014 |
| --- | --- |
| API ID / Module | API-AUTH-014 \| MOD-01 |
| Tên chức năng (Function Name) | Cập nhật vai trò và quyền RBAC (Update Role) |
| HTTP Method & Endpoint | PUT /api/v1/roles/{id}|
| Mô tả (Description) | Cập nhật tên, phạm vi dữ liệu mặc định và danh sách quyền của vai trò trong Tenant. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-AUTH-ROLE-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: id \| Query: - |
| Request Body | {"name":"Trưởng nhóm mua sắm","dataScope":"TENANT","permissionIds":["uuid"]} |
| Response Body | {"data":{"id":"uuid","code":"PROC_LEAD","permissions":[...]}} |
| Validation & Business Rules | Val: Không gán quyền cấp SYSTEM cho Role Tenant. \| BR: BR-001, BR-002 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-AUTH-003, ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Optimistic Lock + Redis perm cache eviction |
| Related Use Cases & Entities | UC: UC-04 \| Entity: ENT-008, ENT-009, ENT-011 |

**Bảng 398. Đặc tả giao diện lập trình API-AUTH-009 – PUT /api/v1/users/{userId}/roles (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-009 |
| --- | --- |
| API ID / Module | API-AUTH-009 \| MOD-01 |
| Tên chức năng (Function Name) | Gán và thu hồi vai trò cho người dùng (Assign/Revoke User Roles) |
| HTTP Method & Endpoint | PUT /api/v1/users/{userId}/roles|
| Mô tả (Description) | Cập nhật tập vai trò và phạm vi phòng ban của nhân viên; vô hiệu hóa cache quyền tức thì. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-AUTH-USER-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: userId \| Query: - |
| Request Body | {"assignments":[{"roleId":"uuid","departmentScopeId":"uuid"}]} |

---

<!-- pdf-page: 411 -->
#### [Trang 411 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUTH-009 |
| --- | --- |
| Response Body | {"data":{"userId":"uuid","authVersion":2,"roles":[...]}} |
| Validation & Business Rules | Val: User và Role phải thuộc cùng Tenant. \| BR: BR-001, BR-002, BR-005 |
| HTTP Status & Error Codes | Status: 200, 403, 422 \| Errors: ERR-AUTH-003, ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Increment auth_version + evict Redis |
| Related Use Cases & Entities | UC: UC-04 \| Entity: ENT-006, ENT-010 |

### 12.10.2. API MOD-02 – Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management)

**Bảng 399. Đặc tả giao diện lập trình API-PLAT-001 – GET /api/v1/platform/tenants (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-001 |
| --- | --- |
| API ID / Module | API-PLAT-001 \| MOD-02 |
| Tên chức năng (Function Name) | Danh sách và tìm kiếm Tenant (List Tenants) |
| HTTP Method & Endpoint | GET /api/v1/platform/tenants|
| Mô tả (Description) | Platform Admin tra cứu danh sách các Tenant và trạng thái thuê bao. |
| Actor & Permission | Actor: Platform Admin \| Permission: PERM-PLAT-READ |
| Tenant Scope | System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: status, keyword, page, size |
| Request Body | - |
| Response Body | {"data":{"items":[...],"total":42}} |
| Validation & Business Rules | Val: Chỉ tài khoản PLATFORM_USER mới được gọi. \| BR: BR-003 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-05, UC-06 \| Entity: ENT-003, ENT-004 |

**Bảng 400. Đặc tả giao diện lập trình API-PLAT-002 – POST /api/v1/platform/tenants (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-002 |
| --- | --- |
| API ID / Module | API-PLAT-002 \| MOD-02 |
| Tên chức năng (Function Name) | Khởi tạo Tenant doanh nghiệp mới (Create Tenant) |
| HTTP Method & Endpoint | POST /api/v1/platform/tenants|
| Mô tả (Description) | Tạo Tenant, Company, gói thuê bao khởi đầu, Role mẫu và tài khoản Company Admin. |
| Actor & Permission | Actor: Platform Admin \| Permission: PERM-PLAT-MANAGE |
| Tenant Scope | System Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"tenantCode":"vina-tech","name":"Công ty VinaTech","taxCode":"0309998888","planId":"uuid","adminEmail":"admin @vinatech.vn","adminName":"Tran B"} |
| Response Body | {"data":{"tenantId":"uuid","status":"ACTIVE","companyId":"uuid"}} |
| Validation & Business Rules | Val: tenantCode duy nhất; planId active. \| BR: BR-001, BR-003, BR-004 |
| HTTP Status & Error Codes | Status: 201, 400, 409 \| Errors: ERR-VAL-001 |

---

<!-- pdf-page: 412 -->
#### [Trang 412 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-002 |
| --- | --- |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Unique tenant_code |
| Related Use Cases & Entities | UC: UC-05 \| Entity: ENT-003, ENT-004, ENT-012, ENT-006 |

**Bảng 401. Đặc tả giao diện lập trình API-PLAT-003 – PATCH /api/v1/platform/tenants/{tenantId}/status (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-003 |
| --- | --- |
| API ID / Module | API-PLAT-003 \| MOD-02 |
| Tên chức năng (Function Name) | Kích hoạt hoặc tạm ngừng Tenant (Update Tenant Status) |
| HTTP Method & Endpoint | PATCH /api/v1/platform/tenants/{tenantId}/status|
| Mô tả (Description) | Chuyển trạng thái Tenant (ACTIVE, SUSPENDED, TERMINATED) và xóa cache Tenant trên Redis ngay lập tức. |
| Actor & Permission | Actor: Platform Admin \| Permission: PERM-PLAT-MANAGE |
| Tenant Scope | System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: tenantId \| Query: - |
| Request Body | {"status":"SUSPENDED","reason":"Quá hạn thanh toán thuê bao"} |
| Response Body | {"data":{"tenantId":"uuid","status":"SUSPENDED"}} |
| Validation & Business Rules | Val: Bắt buộc nhập reason khi tạm ngừng/chấm dứt. \| BR: BR-002 |
| HTTP Status & Error Codes | Status: 200, 400, 404, 409 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock + Redis pub/sub eviction |
| Related Use Cases & Entities | UC: UC-06 \| Entity: ENT-003 |

**Bảng 402. Đặc tả giao diện lập trình API-PLAT-004 – POST /api/v1/platform/subscriptions (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-004 |
| --- | --- |
| API ID / Module | API-PLAT-004 \| MOD-02 |
| Tên chức năng (Function Name) | Quản lý gói dịch vụ và gia hạn thuê bao (Plans & Subscriptions) |
| HTTP Method & Endpoint | POST /api/v1/platform/subscriptions|
| Mô tả (Description) | Quản lý SubscriptionPlan và cấp/gia hạn chu kỳ thuê bao cho Tenant. |
| Actor & Permission | Actor: Platform Admin \| Permission: PERM-PLAT-MANAGE |
| Tenant Scope | System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"tenantId":"uuid","planId":"uuid","startDate":"2026-01-01","endDate":"2026-12-31"} |
| Response Body | {"data":{"subscriptionId":"uuid","status":"ACTIVE"}} |
| Validation & Business Rules | Val: startDate <= endDate; gói dịch vụ đang active. \| BR: BR-004 |
| HTTP Status & Error Codes | Status: 201, 400, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-05 \| Entity: ENT-002, ENT-004 |

**Bảng 403. Đặc tả giao diện lập trình API-PLAT-005 – PUT /api/v1/platform/settings/{key} (API Specification)**

Thuộc tính API (API Specification Field) Đặc tả chi tiết – API-PLAT-005

---

<!-- pdf-page: 413 -->
#### [Trang 413 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-005 |
| --- | --- |
| API ID / Module | API-PLAT-005 \| MOD-02 |
| Tên chức năng (Function Name) | Quản lý cấu hình nền tảng toàn cục (Platform Settings) |
| HTTP Method & Endpoint | PUT /api/v1/platform/settings/{key}|
| Mô tả (Description) | Đọc và cập nhật các tham số cấu hình toàn hệ thống. |
| Actor & Permission | Actor: Platform Admin \| Permission: PERM-PLAT-MANAGE |
| Tenant Scope | System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: key \| Query: - |
| Request Body | {"value":"52428800","description":"Max upload size 50MB"} |
| Response Body | {"data":{"key":"doc.max_size_bytes","value":"52428800"}} |
| Validation & Business Rules | Val: Kiểu giá trị khớp value_type. \| BR: BR-030 |
| HTTP Status & Error Codes | Status: 200, 400, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-06 \| Entity: ENT-005 |

**Bảng 404. Đặc tả giao diện lập trình API-PLAT-006 – GET /api/v1/platform/metrics (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAT-006 |
| --- | --- |
| API ID / Module | API-PLAT-006 \| MOD-02 |
| Tên chức năng (Function Name) | Giám sát chỉ số sử dụng & sức khỏe nền tảng (Platform Metrics) |
| HTTP Method & Endpoint | GET /api/v1/platform/metrics|
| Mô tả (Description) | Xem tổng hợp số lượng Tenant hoạt động, mức tiêu thụ lưu trữ/AI token và lỗi hệ thống. |
| Actor & Permission | Actor: Platform Admin \| Permission: PERM-PLAT-READ |
| Tenant Scope | System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: from, to |
| Request Body | - |
| Response Body | {"data":{"activeTenants":18,"totalAiTokens":4500000,"errorCount24h":2}} |
| Validation & Business Rules | Val: Không trả dữ liệu chi tiết PR/Báo giá mật của Tenant. \| BR: BR-001, BR-004 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-06 \| Entity: ENT-003, ENT-087, ENT-088 |

### 12.10.3. API MOD-03 – Quản lý tổ chức doanh nghiệp (Organization Management)

**Bảng 405. Đặc tả giao diện lập trình API-ORG-001 – PUT /api/v1/org/company (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-001 |
| --- | --- |
| API ID / Module | API-ORG-001 \| MOD-03 |
| Tên chức năng (Function Name) | Xem và cập nhật hồ sơ doanh nghiệp (Company Profile) |
| HTTP Method & Endpoint | PUT /api/v1/org/company|
| Mô tả (Description) | Cập nhật thông tin pháp nhân, mã số thuế, tiền tệ mặc định và tháng tài chính. |

---

<!-- pdf-page: 414 -->
#### [Trang 414 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-001 |
| --- | --- |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-ORG-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"legalName":"Cong ty ABC","taxCode":"0101234567","defaultCurrency":"VND","fiscalYearStartM onth":1} |
| Response Body | {"data":{"id":"uuid","legalName":"Cong ty ABC"}} |
| Validation & Business Rules | Val: Thuế và tiền tệ hợp lệ theo ISO-4217. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 400, 409 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-07 \| Entity: ENT-012 |

**Bảng 406. Đặc tả giao diện lập trình API-ORG-002 – POST /api/v1/org/branches (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-002 |
| --- | --- |
| API ID / Module | API-ORG-002 \| MOD-03 |
| Tên chức năng (Function Name) | Quản lý chi nhánh và điểm giao nhận (Company Branches) |
| HTTP Method & Endpoint | POST /api/v1/org/branches|
| Mô tả (Description) | Tạo, xem, cập nhật chi nhánh/kho giao hàng của Tenant. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-ORG-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"branchCode":"HCM-WH1","name":"Kho Thủ Đức","shippingAddress":"KCN Linh Trung, TP.HCM"} |
| Response Body | {"data":{"id":"uuid","branchCode":"HCM-WH1","isActive":true}} |
| Validation & Business Rules | Val: branchCode duy nhất trong Tenant. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 201, 409 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique (tenant_id, branch_code) |
| Related Use Cases & Entities | UC: UC-07 \| Entity: ENT-013 |

**Bảng 407. Đặc tả giao diện lập trình API-ORG-003 – POST /api/v1/org/departments (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-003 |
| --- | --- |
| API ID / Module | API-ORG-003 \| MOD-03 |
| Tên chức năng (Function Name) | Tạo và cập nhật phòng ban (Create / Update Department) |
| HTTP Method & Endpoint | POST /api/v1/org/departments|
| Mô tả (Description) | Tạo mới phòng ban và gán trưởng phòng ban trong Tenant. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-ORG-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |

---

<!-- pdf-page: 415 -->
#### [Trang 415 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-003 |
| --- | --- |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"departmentCode":"IT-OPS","name":"Phòng Hạ tầng CNTT","parentDepartmentId":"uuid","managerEmployeeId":"uuid"} |
| Response Body | {"data":{"id":"uuid","departmentCode":"IT-OPS"}} |
| Validation & Business Rules | Val: Kiểm tra chống chu trình vòng trong cây phòng ban. \| BR: BR-005 |
| HTTP Status & Error Codes | Status: 201, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-07 \| Entity: ENT-014 |

**Bảng 408. Đặc tả giao diện lập trình API-ORG-006 – GET /api/v1/org/departments/tree (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-006 |
| --- | --- |
| API ID / Module | API-ORG-006 \| MOD-03 |
| Tên chức năng (Function Name) | Truy xuất cây phòng ban tổ chức (Get Department Tree) |
| HTTP Method & Endpoint | GET /api/v1/org/departments/tree|
| Mô tả (Description) | Lấy cấu trúc cây phòng ban phân cấp trong Tenant. |
| Actor & Permission | Actor: All Buyer Roles \| Permission: PERM-ORG-READ |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: includeInactive=false |
| Request Body | - |
| Response Body | {"data":[{"id":"uuid","departmentCode":"IT-OPS","children":[]}]} |
| Validation & Business Rules | Val: Lọc theo tenant_id. \| BR: BR-005 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-07 \| Entity: ENT-014 |

**Bảng 409. Đặc tả giao diện lập trình API-ORG-004 – POST /api/v1/org/employees (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-004 |
| --- | --- |
| API ID / Module | API-ORG-004 \| MOD-03 |
| Tên chức năng (Function Name) | Quản lý hồ sơ nhân viên (Manage Employees) |
| HTTP Method & Endpoint | POST /api/v1/org/employees|
| Mô tả (Description) | Tạo hoặc cập nhật nhân viên trong phạm vi mua sắm, gán phòng ban và liên kết User. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-ORG-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"employeeCode":"NV0012","fullName":"Le Thi C","departmentId":"uuid","jobTitle":"Chuyen vien IT","createUserAccount":true,"email":"c.le@acme.vn"} |
| Response Body | {"data":{"employeeId":"uuid","userId":"uuid","status":"ACTIVE"}} |

---

<!-- pdf-page: 416 -->
#### [Trang 416 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-004 |
| --- | --- |
| Validation & Business Rules | Val: Kiểm tra hạn mức max_users khi tạo User kèm theo. \| BR: BR-004, BR-005 |
| HTTP Status & Error Codes | Status: 201, 409, 429 \| Errors: ERR-PLAT-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Quota check + Unique employeeCode |
| Related Use Cases & Entities | UC: UC-08 \| Entity: ENT-015, ENT-006 |

**Bảng 410. Đặc tả giao diện lập trình API-ORG-005 – PATCH /api/v1/org/employees/{employeeId} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ORG-005 |
| --- | --- |
| API ID / Module | API-ORG-005 \| MOD-03 |
| Tên chức năng (Function Name) | Cập nhật trạng thái và điều chuyển nhân viên (Update Employee Status/Dept) |
| HTTP Method & Endpoint | PATCH /api/v1/org/employees/{employeeId}|
| Mô tả (Description) | Cập nhật phòng ban, chức danh hoặc trạng thái ACTIVE/ON_LEAVE/INACTIVE của nhân viên. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-ORG-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: employeeId \| Query: - |
| Request Body | {"departmentId":"uuid","status":"ON_LEAVE"} |
| Response Body | {"data":{"id":"uuid","status":"ON_LEAVE"}} |
| Validation & Business Rules | Val: Phòng ban đích phải thuộc cùng Tenant. \| BR: BR-005 |
| HTTP Status & Error Codes | Status: 200, 404, 409 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-08 \| Entity: ENT-015 |

### 12.10.4. API MOD-04 – Quản lý ngân sách (Budget Management)

**Bảng 411. Đặc tả giao diện lập trình API-BUD-001 – POST /api/v1/budgets/periods (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-BUD-001 |
| --- | --- |
| API ID / Module | API-BUD-001 \| MOD-04 |
| Tên chức năng (Function Name) | Quản lý kỳ ngân sách (Budget Periods) |
| HTTP Method & Endpoint | POST /api/v1/budgets/periods|
| Mô tả (Description) | Tạo, mở (OPEN) hoặc đóng (CLOSED) kỳ ngân sách. |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-BUD-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"periodCode":"FY2026-Q4","name":"Quý 4 năm 2026","startDate":"2026-10-01","endDate":"2026-12-31"} |
| Response Body | {"data":{"id":"uuid","status":"OPEN"}} |
| Validation & Business Rules | Val: startDate <= endDate; periodCode duy nhất. \| BR: BR-006 |
| HTTP Status & Error Codes | Status: 201, 400, 409 \| Errors: ERR-VAL-001 |

---

<!-- pdf-page: 417 -->
#### [Trang 417 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-BUD-001 |
| --- | --- |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-09 \| Entity: ENT-016 |

**Bảng 412. Đặc tả giao diện lập trình API-BUD-002 – POST /api/v1/budgets (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-BUD-002 |
| --- | --- |
| API ID / Module | API-BUD-002 \| MOD-04 |
| Tên chức năng (Function Name) | Tạo và phân bổ hạng mục ngân sách (Create Budget Allocation) |
| HTTP Method & Endpoint | POST /api/v1/budgets|
| Mô tả (Description) | Phân bổ ngân sách cho phòng ban và/hoặc danh mục trong một kỳ ngân sách. |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-BUD-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"budgetPeriodId":"uuid","departmentId":"uuid","categoryId":null,"curren cy":"VND","allocatedAmount":"500000000.0000","controlMode":"HARD_B LOCK"} |
| Response Body | {"data":{"id":"uuid","allocatedAmount":"500000000.0000","availableAmou nt":"500000000.0000"}} |
| Validation & Business Rules | Val: Không trùng tổ hợp (period, dept, category). \| BR: BR-006 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique dimension index |
| Related Use Cases & Entities | UC: UC-09 \| Entity: ENT-017, ENT-018 |

**Bảng 413. Đặc tả giao diện lập trình API-BUD-003 – GET /api/v1/budgets/{budgetId}/availability (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-BUD-003 |
| --- | --- |
| API ID / Module | API-BUD-003 \| MOD-04 |
| Tên chức năng (Function Name) | Kiểm tra số dư và tra cứu sổ cái ngân sách (Check Balance & Ledger) |
| HTTP Method & Endpoint | GET /api/v1/budgets/{budgetId}/availability|
| Mô tả (Description) | Kiểm tra ngân sách khả dụng theo phòng ban/kỳ và xem sổ cái BudgetTransaction. |
| Actor & Permission | Actor: Buyer Roles \| Permission: PERM-BUD-READ |
| Tenant Scope | Department / Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: budgetId \| Query: amount |
| Request Body | - |
| Response Body | {"data":{"allocated":"500000000.0000","reserved":"100000000.0000","co mmitted":"50000000.0000","consumed":"0.0000","available":"350000000. 0000","sufficient":true}} |
| Validation & Business Rules | Val: Department Manager chỉ xem ngân sách phòng ban mình. \| BR: BR-005, BR-006 |
| HTTP Status & Error Codes | Status: 200, 403, 404 \| Errors: ERR-AUTH-003 |

---

<!-- pdf-page: 418 -->
#### [Trang 418 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-BUD-003 |
| --- | --- |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only check; write paths lock FOR UPDATE |
| Related Use Cases & Entities | UC: UC-10 \| Entity: ENT-017, ENT-019 |

**Bảng 414. Đặc tả giao diện lập trình API-BUD-004 – POST /api/v1/budgets/{budgetId}/adjustments (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-BUD-004 |
| --- | --- |
| API ID / Module | API-BUD-004 \| MOD-04 |
| Tên chức năng (Function Name) | Điều chỉnh ngân sách (Adjust Budget Allocation) |
| HTTP Method & Endpoint | POST /api/v1/budgets/{budgetId}/adjustments|
| Mô tả (Description) | Bổ sung hoặc giảm trừ hạn mức ngân sách kèm lý do bắt buộc. |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-BUD-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: budgetId \| Query: - |
| Request Body | {"allocationType":"SUPPLEMENT","amountDelta":"100000000.0000","reas on":"Bổ sung ngân sách nâng cấp máy chủ"} |
| Response Body | {"data":{"budgetId":"uuid","newAllocatedAmount":"600000000.0000"}} |
| Validation & Business Rules | Val: Không giảm allocatedAmount xuống dưới tổng đã sử dụng/cam kết. \| BR: BR-006, BR-007 |
| HTTP Status & Error Codes | Status: 200, 422 \| Errors: ERR-BUD-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock SELECT FOR UPDATE on budgets |
| Related Use Cases & Entities | UC: UC-10 \| Entity: ENT-017, ENT-018 |

### 12.10.5. API MOD-05 – Quản lý nhà cung cấp (Supplier Management)

**Bảng 415. Đặc tả giao diện lập trình API-SUP-001 – PUT /api/v1/supplier-portal/profile (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-001 |
| --- | --- |
| API ID / Module | API-SUP-001 \| MOD-05 |
| Tên chức năng (Function Name) | Hoàn thiện hồ sơ Nhà cung cấp tự đăng ký (Complete Supplier Self-Profile) |
| HTTP Method & Endpoint | PUT /api/v1/supplier-portal/profile|
| Mô tả (Description) | Supplier cập nhật hồ sơ doanh nghiệp, người liên hệ, địa chỉ, ngành hàng và nộp xác minh. |
| Actor & Permission | Actor: Supplier \| Permission: PERM-SUP-PORTAL |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"legalName":"Cong ty ABC","website":"https://abc.vn","contacts":[...],"addresses":[...],"categoryI ds":["uuid"]} |
| Response Body | {"data":{"supplierId":"uuid","kybStatus":"UNDER_REVIEW"}} |
| Validation & Business Rules | Val: Website/Email/TaxCode hợp lệ. \| BR: BR-009, BR-030 |
| HTTP Status & Error Codes | Status: 200, 400, 409 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock on suppliers |

---

<!-- pdf-page: 419 -->
#### [Trang 419 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-001 |
| --- | --- |
| Related Use Cases & Entities | UC: UC-11 \| Entity: ENT-020, ENT-022, ENT-023, ENT-028 |

**Bảng 416. Đặc tả giao diện lập trình API-SUP-002 – POST /api/v1/suppliers/invitations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-002 |
| --- | --- |
| API ID / Module | API-SUP-002 \| MOD-05 |
| Tên chức năng (Function Name) | Gửi lời mời Nhà cung cấp (Send Supplier Invitation) |
| HTTP Method & Endpoint | POST /api/v1/suppliers/invitations|
| Mô tả (Description) | Buyer tạo lời mời có token duy nhất, thời hạn và phạm vi truy cập gửi qua email tới NCC. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-SUP-INVITE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"invitedEmail":"vendor@xyz.vn","invitedCompanyName":"Cong ty XYZ","accessScope":"ONBOARDING_AND_RFQ","expiryHours":72} |
| Response Body | {"data":{"invitationId":"uuid","status":"PENDING","expiresAt":"..."}} |
| Validation & Business Rules | Val: Email hợp lệ; expiryHours trong khoảng 1..720. \| BR: BR-009, BR-010 |
| HTTP Status & Error Codes | Status: 201, 400, 403 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique token hash |
| Related Use Cases & Entities | UC: UC-12 \| Entity: ENT-027 |

**Bảng 417. Đặc tả giao diện lập trình API-SUP-003 – POST /api/v1/supplier-portal/invitations/accept (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-003 |
| --- | --- |
| API ID / Module | API-SUP-003 \| MOD-05 |
| Tên chức năng (Function Name) | Chấp nhận lời mời Nhà cung cấp (Accept Supplier Invitation) |
| HTTP Method & Endpoint | POST /api/v1/supplier-portal/invitations/accept|
| Mô tả (Description) | Supplier dùng tài khoản mới hoặc tài khoản sẵn có xác nhận token lời mời để liên kết quan hệ BuyerSupplier chống trùng hồ sơ. |
| Actor & Permission | Actor: Supplier \| Permission: Public/Authenticated Supplier |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"invitationToken":"inv_tok_123","useExistingAccount":true} |
| Response Body | {"data":{"supplierId":"uuid","buyerSupplierId":"uuid","relationshipStatus": "PENDING_APPROVAL"}} |
| Validation & Business Rules | Val: Token chưa hết hạn và đang ở trạng thái PENDING. \| BR: BR-009, BR-010 |
| HTTP Status & Error Codes | Status: 200, 409, 410 \| Errors: ERR-SUP-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Atomic state transition PENDING -> ACCEPTED |
| Related Use Cases & Entities | UC: UC-12 \| Entity: ENT-020, ENT-026, ENT-027 |

---

<!-- pdf-page: 420 -->
#### [Trang 420 / 687]

**Bảng 418. Đặc tả giao diện lập trình API-SUP-004 – POST /api/v1/supplier-portal/documents (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-004 |
| --- | --- |
| API ID / Module | API-SUP-004 \| MOD-05 |
| Tên chức năng (Function Name) | Quản lý tài liệu pháp lý Nhà cung cấp (Supplier Legal Documents) |
| HTTP Method & Endpoint | POST /api/v1/supplier-portal/documents|
| Mô tả (Description) | Supplier tải lên giấy phép kinh doanh, chứng chỉ ISO gắn hạn hiệu lực. |
| Actor & Permission | Actor: Supplier \| Permission: PERM-SUP-PORTAL |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"documentId":"uuid","docCategory":"ISO_CERT","issueDate":"2025-01-01","expiryDate":"2028-01-01"} |
| Response Body | {"data":{"supplierDocumentId":"uuid","verificationStatus":"PENDING"}} |
| Validation & Business Rules | Val: expiryDate >= issueDate; file đã quét CLEAN. \| BR: BR-030 |
| HTTP Status & Error Codes | Status: 201, 400, 415 \| Errors: ERR-DOC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-11 \| Entity: ENT-024, ENT-077 |

**Bảng 419. Đặc tả giao diện lập trình API-SUP-005 – POST /api/v1/suppliers/{supplierId}/verifications (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-005 |
| --- | --- |
| API ID / Module | API-SUP-005 \| MOD-05 |
| Tên chức năng (Function Name) | Xác minh hồ sơ KYB Nhà cung cấp (Verify Supplier KYB) |
| HTTP Method & Endpoint | POST /api/v1/suppliers/{supplierId}/verifications|
| Mô tả (Description) | Ghi nhận kết quả kiểm tra pháp lý và tài liệu xác minh của Supplier. |
| Actor & Permission | Actor: Platform Admin / Procurement Manager \| Permission: PERM-SUP-APPROVE |
| Tenant Scope | System / Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: supplierId \| Query: - |
| Request Body | {"decision":"APPROVED","notes":"Đã đối chiếu MST và GPKD hợp lệ"} |
| Response Body | {"data":{"verificationId":"uuid","decision":"APPROVED"}} |
| Validation & Business Rules | Val: Bắt buộc ghi notes nếu REJECTED. \| BR: BR-009 |
| HTTP Status & Error Codes | Status: 201, 400, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock on supplier |
| Related Use Cases & Entities | UC: UC-13 \| Entity: ENT-025, ENT-020 |

**Bảng 420. Đặc tả giao diện lập trình API-SUP-006 – PATCH /api/v1/buyer-suppliers/{buyerSupplierId}/status (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-006 |
| --- | --- |
| API ID / Module | API-SUP-006 \| MOD-05 |
| Tên chức năng (Function Name) | Quản lý trạng thái quan hệ BuyerSupplier (Manage BuyerSupplier Relationship) |
| HTTP Method & Endpoint | PATCH /api/v1/buyer-suppliers/{buyerSupplierId}/status|

---

<!-- pdf-page: 421 -->
#### [Trang 421 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-006 |
| --- | --- |
| Mô tả (Description) | Phê duyệt, tạm ngừng hoặc đưa vào danh sách đen một NCC trong phạm vi độc lập của Buyer hiện tại. |
| Actor & Permission | Actor: Procurement Manager \| Permission: PERM-SUP-APPROVE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: buyerSupplierId \| Query: - |
| Request Body | {"status":"APPROVED","paymentTerms":"NET_30","riskLevel":"LOW","reas on":"Đạt thẩm định năng lực"} |
| Response Body | {"data":{"id":"uuid","relationshipStatus":"APPROVED"}} |
| Validation & Business Rules | Val: Không ảnh hưởng trạng thái của cùng NCC tại Buyer khác. \| BR: BR-009, BR-011, BR-012 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-PLAT-001, ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock on buyer_suppliers |
| Related Use Cases & Entities | UC: UC-13 \| Entity: ENT-026 |

**Bảng 421. Đặc tả giao diện lập trình API-SUP-007 – GET /api/v1/buyer-suppliers (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-SUP-007 |
| --- | --- |
| API ID / Module | API-SUP-007 \| MOD-05 |
| Tên chức năng (Function Name) | Xem danh sách NCC và lịch sử giao dịch tại Buyer (List Buyer Suppliers) |
| HTTP Method & Endpoint | GET /api/v1/buyer-suppliers|
| Mô tả (Description) | Tra cứu các NCC đã liên kết với Tenant, trạng thái quan hệ và tổng hợp giao dịch PO/Hóa đơn/Đánh giá. |
| Actor & Permission | Actor: Buyer Roles \| Permission: PERM-SUP-READ |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: buyerSupplierId (detail) \| Query: status, categoryId, keyword, page, size |
| Request Body | - |
| Response Body | {"data":{"items":[...],"total":15}} |
| Validation & Business Rules | Val: Chỉ trả giao dịch thuộc đúng tenant_id. \| BR: BR-001, BR-012 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-13 \| Entity: ENT-026, ENT-029, ENT-062 |

### 12.10.6. API MOD-06 – Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog)

**Bảng 422. Đặc tả giao diện lập trình API-CAT-001 – POST /api/v1/catalog/categories (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CAT-001 |
| --- | --- |
| API ID / Module | API-CAT-001 \| MOD-06 |
| Tên chức năng (Function Name) | Quản lý danh mục sản phẩm/dịch vụ (Manage Catalog Categories) |
| HTTP Method & Endpoint | POST /api/v1/catalog/categories|
| Mô tả (Description) | Tạo, xem cây danh mục GOOD/SERVICE (Platform Shared hoặc Tenant Internal). |

---

<!-- pdf-page: 422 -->
#### [Trang 422 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CAT-001 |
| --- | --- |
| Actor & Permission | Actor: Platform Admin / Procurement Manager \| Permission: PERM-CAT-MANAGE |
| Tenant Scope | System / Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"categoryType":"GOODS","code":"IT-HW","name":"Thiết bị phần cứng CNTT","parentCategoryId":null} |
| Response Body | {"data":{"id":"uuid","code":"IT-HW","scope":"TENANT_INTERNAL"}} |
| Validation & Business Rules | Val: Không cho Buyer sửa danh mục tenant_id IS NULL. \| BR: BR-013 |
| HTTP Status & Error Codes | Status: 201, 403, 409 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique code per scope |
| Related Use Cases & Entities | UC: UC-14 \| Entity: ENT-031 |

**Bảng 423. Đặc tả giao diện lập trình API-CAT-002 – POST /api/v1/catalog/items (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CAT-002 |
| --- | --- |
| API ID / Module | API-CAT-002 \| MOD-06 |
| Tên chức năng (Function Name) | Quản lý mặt hàng CatalogItem (Manage Catalog Items) |
| HTTP Method & Endpoint | POST /api/v1/catalog/items|
| Mô tả (Description) | Tạo, tìm kiếm, cập nhật sản phẩm hoặc dịch vụ trong danh mục dùng chung/nội bộ. |
| Actor & Permission | Actor: Procurement Manager / Company Admin \| Permission: PERM-CAT-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: type, categoryId, keyword, page, size |
| Request Body | {"itemType":"PRODUCT","categoryId":"uuid","unitId":"uuid","skuCode":"L AP-DEL-5440","name":"Laptop Dell Latitude 5440","referencePrice":"22000000.0000","attributes":[{"name":"RAM","va lue":"16GB"}]} |
| Response Body | {"data":{"id":"uuid","skuCode":"LAP-DEL-5440"}} |
| Validation & Business Rules | Val: SKU duy nhất trong phạm vi; referencePrice >= 0. \| BR: BR-013 |
| HTTP Status & Error Codes | Status: 200, 201, 403, 409 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-14 \| Entity: ENT-033, ENT-034 |

**Bảng 424. Đặc tả giao diện lập trình API-CAT-003 – POST /api/v1/catalog/units (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CAT-003 |
| --- | --- |
| API ID / Module | API-CAT-003 \| MOD-06 |
| Tên chức năng (Function Name) | Quản lý đơn vị tính (Manage Product Units) |
| HTTP Method & Endpoint | POST /api/v1/catalog/units|
| Mô tả (Description) | Tạo và liệt kê các đơn vị tính (PCS, KG, BOX, MONTH...). |
| Actor & Permission | Actor: Company Admin / Procurement Manager \| Permission: PERM-CAT-MANAGE |

---

<!-- pdf-page: 423 -->
#### [Trang 423 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CAT-003 |
| --- | --- |
| Tenant Scope | Tenant / Shared Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"code":"SET","name":"Bộ"} |
| Response Body | {"data":{"id":"uuid","code":"SET"}} |
| Validation & Business Rules | Val: Mã đơn vị không trùng trong scope. \| BR: BR-013 |
| HTTP Status & Error Codes | Status: 200, 201, 409 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique code |
| Related Use Cases & Entities | UC: UC-14 \| Entity: ENT-032 |

**Bảng 425. Đặc tả giao diện lập trình API-CAT-004 – POST /api/v1/catalog/supplier-items (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CAT-004 |
| --- | --- |
| API ID / Module | API-CAT-004 \| MOD-06 |
| Tên chức năng (Function Name) | Liên kết sản phẩm với Nhà cung cấp (Supplier Catalog Mapping) |
| HTTP Method & Endpoint | POST /api/v1/catalog/supplier-items|
| Mô tả (Description) | Gắn nhà cung cấp với CatalogItem kèm mã SKU NCC, giá tham chiếu và lead time. |
| Actor & Permission | Actor: Procurement Officer / Supplier \| Permission: PERM-CAT-MANAGE |
| Tenant Scope | Tenant / Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: catalogItemId, supplierId |
| Request Body | {"supplierId":"uuid","catalogItemId":"uuid","supplierSku":"DL-5440","unitPrice":"21500000.0000","leadTimeDays":7} |
| Response Body | {"data":{"id":"uuid","unitPrice":"21500000.0000"}} |
| Validation & Business Rules | Val: unitPrice >= 0; leadTimeDays >= 0. \| BR: BR-011, BR-013 |
| HTTP Status & Error Codes | Status: 201, 400, 403 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-14 \| Entity: ENT-035 |

### 12.10.7. API MOD-07 – Quản lý yêu cầu mua hàng (Purchase Requisition Management)

**Bảng 426. Đặc tả giao diện lập trình API-PR-001 – POST /api/v1/purchase-requisitions (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-001 |
| --- | --- |
| API ID / Module | API-PR-001 \| MOD-07 |
| Tên chức năng (Function Name) | Tạo Yêu cầu mua hàng mới (Create PR) |
| HTTP Method & Endpoint | POST /api/v1/purchase-requisitions|
| Mô tả (Description) | Khởi tạo PR mới ở trạng thái DRAFT. |
| Actor & Permission | Actor: Requester \| Permission: PERM-PR-CREATE |
| Tenant Scope | Own / Assigned-Category Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |

---

<!-- pdf-page: 424 -->
#### [Trang 424 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-001 |
| --- | --- |
| Request Body | {"title":"Mua 10 laptop cho đội kỹ thuật","departmentId":"uuid","deliveryBranchId":"uuid","procurementTyp e":"STANDARD_RFQ","requiredByDate":"2026-12-30","items":[{"catalogItemId":"uuid","itemDescription":"Laptop Dell 5440","unitId":"uuid","requestedQty":"10.0000","estimatedUnitPrice":"22 000000.0000"}]} |
| Response Body | {"data":{"id":"uuid","prNumber":"PR-2026-0042","status":"DRAFT","totalEstimatedAmount":"220000000.0000"}} |
| Validation & Business Rules | Val: Tối thiểu 1 mặt hàng; mua trực tiếp/khẩn cấp bắt buộc justification. \| BR: BR-014, BR-015 |
| HTTP Status & Error Codes | Status: 201, 400, 422 \| Errors: ERR-PR-001, ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Auto-sequence PR number |
| Related Use Cases & Entities | UC: UC-15 \| Entity: ENT-038, ENT-039 |

**Bảng 427. Đặc tả giao diện lập trình API-PR-006 – POST /api/v1/purchase-requisitions/{id}/clone (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-006 |
| --- | --- |
| API ID / Module | API-PR-006 \| MOD-07 |
| Tên chức năng (Function Name) | Sao chép Yêu cầu mua hàng (Clone PR) |
| HTTP Method & Endpoint | POST /api/v1/purchase-requisitions/{id}/clone|
| Mô tả (Description) | Sao chép PR hiện có sang một bản nháp DRAFT mới cho người gọi. |
| Actor & Permission | Actor: Requester \| Permission: PERM-PR-CREATE |
| Tenant Scope | Own / Department Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: id \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"id":"uuid","prNumber":"PR-2026-0043","status":"DRAFT"}} |
| Validation & Business Rules | Val: PR nguồn phải thuộc quyền xem của người gọi. \| BR: BR-014 |
| HTTP Status & Error Codes | Status: 201, 403, 404 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Auto-sequence PR number |
| Related Use Cases & Entities | UC: UC-15 \| Entity: ENT-038, ENT-039 |

**Bảng 428. Đặc tả giao diện lập trình API-PR-002 – PUT /api/v1/purchase-requisitions/{prId} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-002 |
| --- | --- |
| API ID / Module | API-PR-002 \| MOD-07 |
| Tên chức năng (Function Name) | Cập nhật hoặc hủy PR (Update or Cancel PR) |
| HTTP Method & Endpoint | PUT /api/v1/purchase-requisitions/{prId}|
| Mô tả (Description) | Chỉnh sửa thông tin/mặt hàng PR khi ở DRAFT/RETURNED_FOR_REVISION hoặc hủy PR (POST .../cancel). |
| Actor & Permission | Actor: Requester \| Permission: PERM-PR-CREATE |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: prId \| Query: - |
| Request Body | {"version":1,"title":"Mua 12 laptop","items":[...]} |

---

<!-- pdf-page: 425 -->
#### [Trang 425 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-002 |
| --- | --- |
| Response Body | {"data":{"id":"uuid","version":2,"status":"DRAFT"}} |
| Validation & Business Rules | Val: Bắt buộc PR đang DRAFT hoặc RETURNED_FOR_REVISION. \| BR: BR-016 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-PR-003, ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock (version) |
| Related Use Cases & Entities | UC: UC-15 \| Entity: ENT-038, ENT-039 |

**Bảng 429. Đặc tả giao diện lập trình API-PR-003 – POST /api/v1/purchase-requisitions/{prId}/submit (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-003 |
| --- | --- |
| API ID / Module | API-PR-003 \| MOD-07 |
| Tên chức năng (Function Name) | Gửi phê duyệt PR kèm giữ chỗ ngân sách (Submit PR) |
| HTTP Method & Endpoint | POST /api/v1/purchase-requisitions/{prId}/submit|
| Mô tả (Description) | Kiểm tra dữ liệu PR, giữ chỗ ngân sách nguyên tử và tạo ApprovalRequest. |
| Actor & Permission | Actor: Requester \| Permission: PERM-PR-CREATE |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: prId \| Query: - |
| Request Body | {"version":2} |
| Response Body | {"data":{"prId":"uuid","status":"PENDING_APPROVAL","approvalRequestId ":"uuid","budgetReserved":"220000000.0000"}} |
| Validation & Business Rules | Val: Ngân sách khả dụng đủ; kỳ ngân sách OPEN; có >=1 dòng hàng. \| BR: BR-006, BR-007, BR-016, BR-017 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-BUD-001, ERR-PR-001, ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Optimistic Lock on PR + Pessimistic Lock on Budget |
| Related Use Cases & Entities | UC: UC-16 \| Entity: ENT-038, ENT-017, ENT-019, ENT-044 |

**Bảng 430. Đặc tả giao diện lập trình API-PR-004 – GET /api/v1/purchase-requisitions (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-004 |
| --- | --- |
| API ID / Module | API-PR-004 \| MOD-07 |
| Tên chức năng (Function Name) | Tra cứu danh sách, chi tiết và lịch sử PR (Get PRs & History) |
| HTTP Method & Endpoint | GET /api/v1/purchase-requisitions|
| Mô tả (Description) | Tìm kiếm, lọc danh sách PR theo đúng phạm vi quyền (Own/Department/Tenant) hoặc xem chi tiết & lịch sử thay đổi. |
| Actor & Permission | Actor: Buyer Roles \| Permission: PERM-PR-READ |
| Tenant Scope | Own / Department / Tenant |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: prId (detail) \| Query: status, departmentId, procurementType, from, to, page, size |
| Request Body | - |
| Response Body | {"data":{"items":[...],"total":25}} |
| Validation & Business Rules | Val: Tự động áp lọc phạm vi dữ liệu theo vai trò. \| BR: BR-001, BR-005 |

---

<!-- pdf-page: 426 -->
#### [Trang 426 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-004 |
| --- | --- |
| HTTP Status & Error Codes | Status: 200, 403, 404 \| Errors: ERR-AUTH-003, ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-15 \| Entity: ENT-038, ENT-039, ENT-088 |

**Bảng 431. Đặc tả giao diện lập trình API-PR-005 – POST /api/v1/purchase-requisitions/{prId}/allocations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PR-005 |
| --- | --- |
| API ID / Module | API-PR-005 \| MOD-07 |
| Tên chức năng (Function Name) | Phân tách PR sang nhiều RFQ hoặc PO (Allocate/Split PR) |
| HTTP Method & Endpoint | POST /api/v1/purchase-requisitions/{prId}/allocations|
| Mô tả (Description) | Phân bổ các dòng hàng hoặc một phần số lượng từ PR đã APPROVED sang một hoặc nhiều RFQ / PO trực tiếp. |
| Actor & Permission | Actor: Procurement Officer \| Permission: PERM-PR-SPLIT |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: prId \| Query: - |
| Request Body | {"targetType":"RFQ","targetId":"uuid","allocations":[{"prItemId":"uuid","all ocateQty":"6.0000"}]} |
| Response Body | {"data":{"prStatus":"PARTIALLY_SOURCED","allocatedItems":[...]}} |
| Validation & Business Rules | Val: 0 < allocateQty <= requested_qty - sourced_qty. \| BR: BR-014 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-PR-004 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on purchase_requisition_items |
| Related Use Cases & Entities | UC: UC-17 \| Entity: ENT-038, ENT-039, ENT-050 |

### 12.10.8. API MOD-08 – Quản lý kế hoạch mua sắm (Purchase Planning)

**Bảng 432. Đặc tả giao diện lập trình API-PLAN-001 – POST /api/v1/purchase-plans (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAN-001 |
| --- | --- |
| API ID / Module | API-PLAN-001 \| MOD-08 |
| Tên chức năng (Function Name) | Tạo và gom nhóm Kế hoạch mua sắm (Create Purchase Plan) |
| HTTP Method & Endpoint | POST /api/v1/purchase-plans|
| Mô tả (Description) | Lập kế hoạch mua sắm mới và gom nhóm nhiều dòng PR đã duyệt. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-PLAN-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"title":"Kế hoạch mua sắm CNTT Quý 4","budgetPeriodId":"uuid","plannedStartDate":"2026-10-05","plannedEndDate":"2026-12-20","items":[{"prItemId":"uuid","plannedQty":"10.0000","estimatedAmoun t":"220000000.0000"}]} |

---

<!-- pdf-page: 427 -->
#### [Trang 427 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAN-001 |
| --- | --- |
| Response Body | {"data":{"id":"uuid","planNumber":"PLN-2026-0005","status":"DRAFT"}} |
| Validation & Business Rules | Val: Ngày bắt đầu <= ngày kết thúc; PR nguồn phải đã APPROVED. \| BR: BR-006, BR-014 |
| HTTP Status & Error Codes | Status: 201, 400, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-18 \| Entity: ENT-036, ENT-037 |

**Bảng 433. Đặc tả giao diện lập trình API-PLAN-002 – POST /api/v1/purchase-plans/{planId}/submit (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAN-002 |
| --- | --- |
| API ID / Module | API-PLAN-002 \| MOD-08 |
| Tên chức năng (Function Name) | Cập nhật và gửi duyệt Kế hoạch mua sắm (Update & Submit Plan) |
| HTTP Method & Endpoint | POST /api/v1/purchase-plans/{planId}/submit|
| Mô tả (Description) | Chỉnh sửa kế hoạch hoặc gửi trình phê duyệt kế hoạch mua sắm. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-PLAN-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: planId \| Query: - |
| Request Body | {"version":1} |
| Response Body | {"data":{"planId":"uuid","status":"PENDING_APPROVAL","approvalRequest Id":"uuid"}} |
| Validation & Business Rules | Val: Kế hoạch có >= 1 dòng nhu cầu. \| BR: BR-017 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-18 \| Entity: ENT-036, ENT-044 |

**Bảng 434. Đặc tả giao diện lập trình API-PLAN-003 – GET /api/v1/purchase-plans/{planId} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAN-003 |
| --- | --- |
| API ID / Module | API-PLAN-003 \| MOD-08 |
| Tên chức năng (Function Name) | Theo dõi tiến độ Kế hoạch mua sắm (Get Purchase Plan Progress) |
| HTTP Method & Endpoint | GET /api/v1/purchase-plans/{planId}|
| Mô tả (Description) | Xem tổng dự toán và tiến độ chuyển đổi sang RFQ/PO của kế hoạch. |
| Actor & Permission | Actor: Procurement / Finance \| Permission: PERM-PLAN-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: planId \| Query: - |
| Request Body | - |
| Response Body | {"data":{"planNumber":"PLN-2026-0005","sourcedRatioPct":60.0,"items":[...]}} |
| Validation & Business Rules | Val: Thuộc đúng Tenant. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 403, 404 \| Errors: ERR-PLAT-001 |

---

<!-- pdf-page: 428 -->
#### [Trang 428 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PLAN-003 |
| --- | --- |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-18 \| Entity: ENT-036, ENT-037 |

### 12.10.9. API MOD-09 – Quản lý quy trình phê duyệt (Approval Workflow Management)

**Bảng 435. Đặc tả giao diện lập trình API-APR-001 – POST /api/v1/approval-workflows (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-001 |
| --- | --- |
| API ID / Module | API-APR-001 \| MOD-09 |
| Tên chức năng (Function Name) | Tạo và quản lý cấu hình Approval Workflow (Manage Workflows) |
| HTTP Method & Endpoint | POST /api/v1/approval-workflows|
| Mô tả (Description) | Tạo quy trình phê duyệt và thiết lập phiên bản bước/điều kiện rẽ nhánh. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-APR-CONFIG |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"workflowCode":"PR_STANDARD","name":"Duyệt PR chuẩn","targetEntityType":"PR","steps":[{"stepOrder":1,"stepName":"Trưở ng phòng","completionMode":"ANY_ONE","assigneeStrategy":"DEPT_MANAG ER","allowSelfApproval":false}]} |
| Response Body | {"data":{"workflowId":"uuid","draftVersionId":"uuid","versionNumber":1}} |
| Validation & Business Rules | Val: Tối thiểu 1 bước; allowSelfApproval mặc định FALSE. \| BR: BR-017, BR-018 |
| HTTP Status & Error Codes | Status: 201, 400, 409 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-19 \| Entity: ENT-040, ENT-041, ENT-042, ENT-043 |

**Bảng 436. Đặc tả giao diện lập trình API-APR-002 – POST /api/v1/approval-workflows/{workflowId}/versions/{versionId}/publish (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-002 |
| --- | --- |
| API ID / Module | API-APR-002 \| MOD-09 |
| Tên chức năng (Function Name) | Phát hành phiên bản Workflow mới (Publish Workflow Version) |
| HTTP Method & Endpoint | POST /api/v1/approval-workflows/{workflowId}/versions/{versionId}/publish|
| Mô tả (Description) | Kích hoạt phiên bản quy trình mới cho các giao dịch tương lai mà không ảnh hưởng hồ sơ đang chạy. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-APR-CONFIG |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: workflowId, versionId \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"workflowId":"uuid","activeVersionId":"uuid","status":"PUBLISHE D"}} |
| Validation & Business Rules | Val: Phiên bản chưa bị lưu trữ và có bước hợp lệ. \| BR: BR-017 |

---

<!-- pdf-page: 429 -->
#### [Trang 429 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-002 |
| --- | --- |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Atomic pointer switch |
| Related Use Cases & Entities | UC: UC-19 \| Entity: ENT-040, ENT-041 |

**Bảng 437. Đặc tả giao diện lập trình API-APR-003 – POST /api/v1/approvals/{requestId}/actions (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-003 |
| --- | --- |
| API ID / Module | API-APR-003 \| MOD-09 |
| Tên chức năng (Function Name) | Thực hiện quyết định phê duyệt/từ chối/chỉnh sửa (Decide Approval Step) |
| HTTP Method & Endpoint | POST /api/v1/approvals/{requestId}/actions|
| Mô tả (Description) | Approver gửi quyết định APPROVE, REJECT hoặc REQUEST_REVISION cho bước hiện tại. |
| Actor & Permission | Actor: Approver \| Permission: PERM-APR-DECIDE |
| Tenant Scope | Transaction Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: requestId \| Query: - |
| Request Body | {"actionType":"APPROVE","comment":"Đồng ý mua sắm theo dự toán"} |
| Response Body | {"data":{"requestId":"uuid","status":"APPROVED","currentStepOrder":2}} |
| Validation & Business Rules | Val: Không phải người tự gửi đơn (ERR-APR-001); bắt buộc comment nếu REJECT/REQUEST_REVISION. \| BR: BR-018 |
| HTTP Status & Error Codes | Status: 200, 403, 409, 422 \| Errors: ERR-APR-001, ERR-APR-002 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Pessimistic Lock SELECT FOR UPDATE on approval_requests |
| Related Use Cases & Entities | UC: UC-20 \| Entity: ENT-044, ENT-045, ENT-046 |

**Bảng 438. Đặc tả giao diện lập trình API-APR-004 – POST /api/v1/approvals/{requestId}/withdraw (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-004 |
| --- | --- |
| API ID / Module | API-APR-004 \| MOD-09 |
| Tên chức năng (Function Name) | Thu hồi yêu cầu đang chờ duyệt (Withdraw Approval Request) |
| HTTP Method & Endpoint | POST /api/v1/approvals/{requestId}/withdraw|
| Mô tả (Description) | Người gửi (submitter_id) thu hồi yêu cầu trước khi bước cuối hoàn tất và giải phóng ngân sách giữ chỗ. |
| Actor & Permission | Actor: Requester / Submitter \| Permission: Authenticated Submitter |
| Tenant Scope | Own / Transaction Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: requestId \| Query: - |
| Request Body | {"reason":"Cần điều chỉnh số lượng mặt hàng"} |
| Response Body | {"data":{"requestId":"uuid","status":"WITHDRAWN"}} |
| Validation & Business Rules | Val: Chỉ submitter_id mới được thu hồi khi còn IN_PROGRESS. \| BR: BR-008, BR-016 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-APR-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on approval_requests |
| Related Use Cases & Entities | UC: UC-20 \| Entity: ENT-044, ENT-046 |

---

<!-- pdf-page: 430 -->
#### [Trang 430 / 687]

**Bảng 439. Đặc tả giao diện lập trình API-APR-005 – POST /api/v1/approval-delegations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-005 |
| --- | --- |
| API ID / Module | API-APR-005 \| MOD-09 |
| Tên chức năng (Function Name) | Thiết lập ủy quyền phê duyệt (Create Delegation) |
| HTTP Method & Endpoint | POST /api/v1/approval-delegations|
| Mô tả (Description) | Thiết lập ủy quyền phê duyệt có thời hạn cho người nhận ủy quyền hợp lệ. |
| Actor & Permission | Actor: Approver \| Permission: PERM-APR-DECIDE |
| Tenant Scope | Own / Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"delegateeUserId":"uuid","startAt":"2026-12-10T00:00:00Z","endAt":"2026-12-20T23:59:59Z","reason":"Đi công tác"} |
| Response Body | {"data":{"delegationId":"uuid","isActive":true}} |
| Validation & Business Rules | Val: startAt < endAt; không tự ủy quyền hoặc tạo vòng lặp. \| BR: BR-018, BR-019 |
| HTTP Status & Error Codes | Status: 201, 400, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Cycle check before save |
| Related Use Cases & Entities | UC: UC-21 \| Entity: ENT-047 |

**Bảng 440. Đặc tả giao diện lập trình API-APR-006 – POST /api/v1/approvals/{requestId}/reassign (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-APR-006 |
| --- | --- |
| API ID / Module | API-APR-006 \| MOD-09 |
| Tên chức năng (Function Name) | Thay thế người phê duyệt (Reassign Approval) |
| HTTP Method & Endpoint | POST /api/v1/approvals/{requestId}/reassign|
| Mô tả (Description) | Company Admin thay thế người xử lý bước phê duyệt đang mở khi người duyệt vắng mặt. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-APR-CONFIG |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: requestId \| Query: - |
| Request Body | {"fromUserId":"uuid","toUserId":"uuid","reason":"Nhân sự nghỉ phép đột xuất"} |
| Response Body | {"data":{"requestId":"uuid","reassignedTo":"uuid"}} |
| Validation & Business Rules | Val: Người thay thế không phải người tạo chứng từ gốc (chống tự duyệt). \| BR: BR-018, BR-019 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-APR-001, ERR-APR-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock + Audit |
| Related Use Cases & Entities | UC: UC-21 \| Entity: ENT-045, ENT-046 |

### 12.10.10. API MOD-10 – Quản lý yêu cầu báo giá (RFQ Management)

**Bảng 441. Đặc tả giao diện lập trình API-RFQ-001 – POST /api/v1/rfqs (API Specification)**

Thuộc tính API (API Specification Field) Đặc tả chi tiết – API-RFQ-001

---

<!-- pdf-page: 431 -->
#### [Trang 431 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-001 |
| --- | --- |
| API ID / Module | API-RFQ-001 \| MOD-10 |
| Tên chức năng (Function Name) | Tạo mới Yêu cầu báo giá (Create Draft RFQ) |
| HTTP Method & Endpoint | POST /api/v1/rfqs|
| Mô tả (Description) | Khởi tạo bản nháp RFQ chọn mặt hàng từ PR/Plan và chọn danh sách nhà cung cấp hợp lệ. |
| Actor & Permission | Actor: Procurement Officer \| Permission: PERM-RFQ-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"title":"Mời chào giá Laptop Q4","submissionDeadline":"2026-12-25T10:00:00Z","allowPartialQuotation":true,"items":[...],"buyerSupplierIds ":["uuid1","uuid2"]} |
| Response Body | {"data":{"id":"uuid","rfqNumber":"RFQ-2026-0018","status":"DRAFT"}} |
| Validation & Business Rules | Val: Mọi NCC mời phải có BuyerSupplier.relationship_status == APPROVED. \| BR: BR-011, BR-014, BR-020 |
| HTTP Status & Error Codes | Status: 201, 400, 422 \| Errors: ERR-SUP-002, ERR-RFQ-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on PR items |
| Related Use Cases & Entities | UC: UC-22 \| Entity: ENT-048, ENT-050, ENT-051 |

**Bảng 442. Đặc tả giao diện lập trình API-RFQ-002 – POST /api/v1/rfqs/{rfqId}/publish (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-002 |
| --- | --- |
| API ID / Module | API-RFQ-002 \| MOD-10 |
| Tên chức năng (Function Name) | Phát hành RFQ tới Nhà cung cấp (Publish RFQ) |
| HTTP Method & Endpoint | POST /api/v1/rfqs/{rfqId}/publish|
| Mô tả (Description) | Chốt phiên bản RFQ v1, mở cổng nộp báo giá và gửi email thông báo tới các NCC được mời. |
| Actor & Permission | Actor: Procurement Officer \| Permission: PERM-RFQ-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"version":0} |
| Response Body | {"data":{"rfqId":"uuid","status":"PUBLISHED","currentVersionNumber":1}} |
| Validation & Business Rules | Val: Có >=1 item, >=1 approved supplier, submissionDeadline > now(). \| BR: BR-011, BR-020 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-RFQ-001, ERR-SUP-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock on rfqs |
| Related Use Cases & Entities | UC: UC-22 \| Entity: ENT-048, ENT-049, ENT-051 |

**Bảng 443. Đặc tả giao diện lập trình API-RFQ-003 – POST /api/v1/rfqs/{rfqId}/extend (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-003 |
| --- | --- |
| API ID / Module | API-RFQ-003 \| MOD-10 |
| Tên chức năng (Function Name) | Gia hạn hoặc sửa đổi phụ lục RFQ (Extend / Revise RFQ) |

---

<!-- pdf-page: 432 -->
#### [Trang 432 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-003 |
| --- | --- |
| HTTP Method & Endpoint | POST /api/v1/rfqs/{rfqId}/extend|
| Mô tả (Description) | Gia hạn thời hạn nộp hoặc phát hành phụ lục tăng RFQVersion và thông báo tất cả NCC được mời. |
| Actor & Permission | Actor: Procurement Officer \| Permission: PERM-RFQ-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"newDeadline":"2026-12-30T10:00:00Z","changeSummary":"Gia hạn 5 ngày theo đề nghị kỹ thuật"} |
| Response Body | {"data":{"rfqId":"uuid","status":"EXTENDED","currentVersionNumber":2}} |
| Validation & Business Rules | Val: newDeadline > currentDeadline. \| BR: BR-020 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-RFQ-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-23 \| Entity: ENT-048, ENT-049 |

**Bảng 444. Đặc tả giao diện lập trình API-RFQ-004 – POST /api/v1/rfqs/{rfqId}/close (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-004 |
| --- | --- |
| API ID / Module | API-RFQ-004 \| MOD-10 |
| Tên chức năng (Function Name) | Đóng hoặc hủy RFQ (Close or Cancel RFQ) |
| HTTP Method & Endpoint | POST /api/v1/rfqs/{rfqId}/close|
| Mô tả (Description) | Đóng nhận báo giá (CLOSED) hoặc hủy RFQ (POST .../cancel) kèm lý do và giải phóng lượng PR. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-RFQ-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"reason":"Hoàn tất thu thập báo giá"} |
| Response Body | {"data":{"rfqId":"uuid","status":"CLOSED"}} |
| Validation & Business Rules | Val: Hủy RFQ bắt buộc có reason và chưa có Award duyệt. \| BR: BR-020 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on rfqs |
| Related Use Cases & Entities | UC: UC-23 \| Entity: ENT-048, ENT-039 |

**Bảng 445. Đặc tả giao diện lập trình API-RFQ-005 – POST /api/v1/rfqs/{rfqId}/clarifications (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-005 |
| --- | --- |
| API ID / Module | API-RFQ-005 \| MOD-10 |
| Tên chức năng (Function Name) | Quản lý hỏi đáp làm rõ RFQ (RFQ Clarifications) |
| HTTP Method & Endpoint | POST /api/v1/rfqs/{rfqId}/clarifications|
| Mô tả (Description) | Supplier được mời gửi câu hỏi; Buyer trả lời riêng hoặc công bố ALL_INVITED. |
| Actor & Permission | Actor: Supplier / Procurement Officer \| Permission: PERM-RFQ-SUP-VIEW / PERM-RFQ-MANAGE |

---

<!-- pdf-page: 433 -->
#### [Trang 433 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-RFQ-005 |
| --- | --- |
| Tenant Scope | Invited Supplier / Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"questionText":"Yêu cầu thời hạn bảo hành tối thiểu?"} |
| Response Body | {"data":{"clarificationId":"uuid","visibility":"PRIVATE"}} |
| Validation & Business Rules | Val: Chỉ NCC thuộc rfq_suppliers được hỏi và xem câu trả lời ALL_INVITED. \| BR: BR-012, BR-020 |
| HTTP Status & Error Codes | Status: 200, 201, 403 \| Errors: ERR-QUO-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Append row |
| Related Use Cases & Entities | UC: UC-23 \| Entity: ENT-052 |

### 12.10.11. API MOD-11 – Quản lý báo giá (Quotation Management)

**Bảng 446. Đặc tả giao diện lập trình API-QUO-001 – POST /api/v1/supplier-portal/rfqs/{rfqId}/quotations/draft (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-QUO-001 |
| --- | --- |
| API ID / Module | API-QUO-001 \| MOD-11 |
| Tên chức năng (Function Name) | Tạo hoặc sửa nháp Báo giá trên Supplier Portal (Save Draft Quotation) |
| HTTP Method & Endpoint | POST /api/v1/supplier-portal/rfqs/{rfqId}/quotations/draft|
| Mô tả (Description) | Supplier tạo hoặc cập nhật bản nháp báo giá nhiều mặt hàng/một phần với đơn giá, thuế, chiết khấu và lead time. |
| Actor & Permission | Actor: Supplier \| Permission: PERM-QUO-SUBMIT |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"paymentTerms":"NET_30","validityUntil":"2027-01-31","items":[{"rfqItemId":"uuid","quotedQty":"10.0000","unitPrice":"21000000.0000","discountPct":"2.00","taxRatePct":"10.00","leadTimeDays":5}]} |
| Response Body | {"data":{"quotationId":"uuid","status":"DRAFT","totalAmount":"226380000.0000"}} |
| Validation & Business Rules | Val: Supplier phải nằm trong rfq_suppliers; RFQ đang mở. \| BR: BR-012, BR-021 |
| HTTP Status & Error Codes | Status: 200, 201, 403, 422 \| Errors: ERR-QUO-001, ERR-RFQ-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-24 \| Entity: ENT-053, ENT-054, ENT-055 |

**Bảng 447. Đặc tả giao diện lập trình API-QUO-002 – POST /api/v1/supplier-portal/quotations/{quotationId}/submit (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-QUO-002 |
| --- | --- |
| API ID / Module | API-QUO-002 \| MOD-11 |
| Tên chức năng (Function Name) | Gửi báo giá hoặc nộp phiên bản mới (Submit/Revise Quotation) |
| HTTP Method & Endpoint | POST /api/v1/supplier-portal/quotations/{quotationId}/submit|
| Mô tả (Description) | Khóa chụp QuotationVersion mới hợp lệ trước hạn đóng thầu. |
| Actor & Permission | Actor: Supplier \| Permission: PERM-QUO-SUBMIT |

---

<!-- pdf-page: 434 -->
#### [Trang 434 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-QUO-002 |
| --- | --- |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: quotationId \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"quotationId":"uuid","versionNumber":1,"status":"SUBMITTED","s ubmittedAt":"..."}} |
| Validation & Business Rules | Val: server_now <= rfq.submission_deadline; đủ dòng nếu không cho phép chào một phần. \| BR: BR-021 |
| HTTP Status & Error Codes | Status: 200, 403, 422 \| Errors: ERR-RFQ-002, ERR-QUO-001 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Lock quotations + UNIQUE(quotation_id, version_number) |
| Related Use Cases & Entities | UC: UC-24 \| Entity: ENT-053, ENT-054, ENT-055 |

**Bảng 448. Đặc tả giao diện lập trình API-QUO-003 – POST /api/v1/supplier-portal/quotations/{quotationId}/withdraw (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-QUO-003 |
| --- | --- |
| API ID / Module | API-QUO-003 \| MOD-11 |
| Tên chức năng (Function Name) | Rút báo giá trước khi đánh giá (Withdraw Quotation) |
| HTTP Method & Endpoint | POST /api/v1/supplier-portal/quotations/{quotationId}/withdraw|
| Mô tả (Description) | Supplier rút báo giá khi RFQ chưa chuyển sang đóng/đánh giá. |
| Actor & Permission | Actor: Supplier \| Permission: PERM-QUO-SUBMIT |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: quotationId \| Query: - |
| Request Body | {"reason":"Hết tồn kho lô hàng"} |
| Response Body | {"data":{"quotationId":"uuid","status":"WITHDRAWN"}} |
| Validation & Business Rules | Val: RFQ chưa CLOSED/EVALUATING. \| BR: BR-021 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-RFQ-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Lock quotation + rfq status check |
| Related Use Cases & Entities | UC: UC-24 \| Entity: ENT-053 |

**Bảng 449. Đặc tả giao diện lập trình API-QUO-004 – GET /api/v1/rfqs/{rfqId}/quotations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-QUO-004 |
| --- | --- |
| API ID / Module | API-QUO-004 \| MOD-11 |
| Tên chức năng (Function Name) | Xem báo giá với ranh giới bảo mật (Get Quotations) |
| HTTP Method & Endpoint | GET /api/v1/rfqs/{rfqId}/quotations|
| Mô tả (Description) | Buyer xem toàn bộ báo giá của RFQ thuộc Tenant mình; Supplier dùng /api/v1/supplier-portal/quotations chỉ thấy báo giá của chính mình. |
| Actor & Permission | Actor: Procurement / Supplier \| Permission: PERM-QUO-READ / PERM-QUO-SUBMIT |
| Tenant Scope | Tenant Scope / Own Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: version |

---

<!-- pdf-page: 435 -->
#### [Trang 435 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-QUO-004 |
| --- | --- |
| Request Body | - |
| Response Body | {"data":[{"quotationId":"uuid","supplierName":"Cong ty ABC","totalAmount":"226380000.0000"}]} |
| Validation & Business Rules | Val: Chặn tuyệt đối Supplier xem báo giá đối thủ. \| BR: BR-001, BR-012 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-SUP-001, ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-24, UC-25 \| Entity: ENT-053, ENT-054 |

### 12.10.12. API MOD-12 – Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection)

**Bảng 450. Đặc tả giao diện lập trình API-EVAL-001 – GET /api/v1/rfqs/{rfqId}/evaluation-matrix (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-EVAL-001 |
| --- | --- |
| API ID / Module | API-EVAL-001 \| MOD-12 |
| Tên chức năng (Function Name) | Lấy ma trận so sánh báo giá (Get Evaluation Matrix) |
| HTTP Method & Endpoint | GET /api/v1/rfqs/{rfqId}/evaluation-matrix|
| Mô tả (Description) | Lấy bảng ma trận so sánh báo giá đa NCC kèm tiêu chí trọng số và giá tham chiếu lịch sử. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-EVAL-SCORE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | - |
| Response Body | {"data":{"criteria":[...],"quotations":[...],"historicalMinPrice":"..."}} |
| Validation & Business Rules | Val: RFQ đã đóng nhận báo giá. \| BR: BR-022 |
| HTTP Status & Error Codes | Status: 200, 409 \| Errors: ERR-EVAL-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-25 \| Entity: ENT-056, ENT-054, ENT-055 |

**Bảng 451. Đặc tả giao diện lập trình API-EVAL-004 – PUT /api/v1/rfqs/{rfqId}/criteria (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-EVAL-004 |
| --- | --- |
| API ID / Module | API-EVAL-004 \| MOD-12 |
| Tên chức năng (Function Name) | Cấu hình tiêu chí đánh giá RFQ (Configure Evaluation Criteria) |
| HTTP Method & Endpoint | PUT /api/v1/rfqs/{rfqId}/criteria|
| Mô tả (Description) | Thiết lập hoặc cập nhật danh sách tiêu chí và trọng số đánh giá cho RFQ. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-EVAL-SCORE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"criteria":[{"code":"PRICE","weightPct":"50.00"},{"code":"LEAD_TIME","w eightPct":"30.00"},{"code":"QUALITY","weightPct":"20.00"}]} |
| Response Body | {"data":{"rfqId":"uuid","totalWeightPct":"100.00"}} |

---

<!-- pdf-page: 436 -->
#### [Trang 436 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-EVAL-004 |
| --- | --- |
| Validation & Business Rules | Val: Tổng trọng số tiêu chí phải bằng 100.00%. \| BR: BR-022 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-EVAL-001, ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Lock on criteria update |
| Related Use Cases & Entities | UC: UC-25 \| Entity: ENT-054 |

**Bảng 452. Đặc tả giao diện lập trình API-EVAL-002 – POST /api/v1/rfqs/{rfqId}/evaluations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-EVAL-002 |
| --- | --- |
| API ID / Module | API-EVAL-002 \| MOD-12 |
| Tên chức năng (Function Name) | Chấm điểm phiên bản báo giá (Score Quotation Version) |
| HTTP Method & Endpoint | POST /api/v1/rfqs/{rfqId}/evaluations|
| Mô tả (Description) | Ghi nhận điểm thành phần theo tiêu chí cho quotation_version_id cụ thể. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-EVAL-SCORE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"quotationVersionId":"uuid","scores":[{"criteriaId":"uuid","rawScore":"90. 00","rationale":"Giá cạnh tranh, giao 5 ngày"}]} |
| Response Body | {"data":{"totalWeightedScore":"88.50","rank":1}} |
| Validation & Business Rules | Val: RFQ đang EVALUATING; 0 <= rawScore <= maxScore. \| BR: BR-022 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-EVAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Upsert on (quotation_version_id, criteria_id, evaluator_user_id) |
| Related Use Cases & Entities | UC: UC-25 \| Entity: ENT-057 |

**Bảng 453. Đặc tả giao diện lập trình API-EVAL-003 – POST /api/v1/rfqs/{rfqId}/awards (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-EVAL-003 |
| --- | --- |
| API ID / Module | API-EVAL-003 \| MOD-12 |
| Tên chức năng (Function Name) | Đề xuất và phê duyệt lựa chọn NCC (Create & Submit Supplier Award) |
| HTTP Method & Endpoint | POST /api/v1/rfqs/{rfqId}/awards|
| Mô tả (Description) | Tạo quyết định lựa chọn một hoặc nhiều NCC (Split Award) kèm lý do và gửi duyệt. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-EVAL-AWARD |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: rfqId \| Query: - |
| Request Body | {"selectionRationale":"Tối ưu tổng chi phí và thời gian giao hàng","submitForApproval":true,"items":[{"rfqItemId":"uuid","quotationIte mId":"uuid","buyerSupplierId":"uuid","awardedQty":"6.0000"}]} |
| Response Body | {"data":{"awardId":"uuid","awardNumber":"AWD-2026-0011","status":"PENDING_APPROVAL"}} |
| Validation & Business Rules | Val: Bắt buộc selectionRationale; tổng lượng trao <= lượng yêu cầu. \| BR: BR-022 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-EVAL-001 |

---

<!-- pdf-page: 437 -->
#### [Trang 437 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-EVAL-003 |
| --- | --- |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Pessimistic Lock on rfqs |
| Related Use Cases & Entities | UC: UC-26 \| Entity: ENT-058, ENT-059, ENT-044 |

### 12.10.13. API MOD-13 – Quản lý đơn đặt hàng (Purchase Order Management)

**Bảng 454. Đặc tả giao diện lập trình API-PO-001 – POST /api/v1/purchase-orders (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PO-001 |
| --- | --- |
| API ID / Module | API-PO-001 \| MOD-13 |
| Tên chức năng (Function Name) | Tạo PO từ Award / Hợp đồng / Mua trực tiếp (Create Purchase Order) |
| HTTP Method & Endpoint | POST /api/v1/purchase-orders|
| Mô tả (Description) | Tạo Đơn đặt hàng từ SupplierAward đã duyệt, từ Hợp đồng khung hoặc PR mua trực tiếp/khẩn cấp hợp lệ. |
| Actor & Permission | Actor: Procurement Officer \| Permission: PERM-PO-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"sourceType":"FROM_AWARD","awardId":"uuid","contractId":null,"delive ryBranchId":"uuid","expectedDeliveryDate":"2026-12-28","items":[{"awardItemId":"uuid","orderedQty":"6.0000"}]} |
| Response Body | {"data":{"poId":"uuid","poNumber":"PO-2026-0031","status":"DRAFT"}} |
| Validation & Business Rules | Val: BuyerSupplier APPROVED; không vượt lượng Award hoặc trần Hợp đồng. \| BR: BR-011, BR-015, BR-023 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-PO-001, ERR-CON-001, ERR-SUP-002 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Pessimistic Lock on award_items / contract |
| Related Use Cases & Entities | UC: UC-27 \| Entity: ENT-062, ENT-063, ENT-059 |

**Bảng 455. Đặc tả giao diện lập trình API-PO-002 – POST /api/v1/purchase-orders/{poId}/issue (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PO-002 |
| --- | --- |
| API ID / Module | API-PO-002 \| MOD-13 |
| Tên chức năng (Function Name) | Phê duyệt và phát hành PO (Approve & Issue PO) |
| HTTP Method & Endpoint | POST /api/v1/purchase-orders/{poId}/issue|
| Mô tả (Description) | Thực hiện cam kết ngân sách (COMMIT) và phát hành PO tới Nhà cung cấp. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-PO-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: poId \| Query: - |
| Request Body | {"version":1} |
| Response Body | {"data":{"poId":"uuid","status":"ISSUED","revisionNumber":1}} |
| Validation & Business Rules | Val: PO đã APPROVED; ngân sách khả dụng đủ. \| BR: BR-006, BR-024 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-BUD-001, ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on Budget + Optimistic Lock on PO |

---

<!-- pdf-page: 438 -->
#### [Trang 438 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PO-002 |
| --- | --- |
| Related Use Cases & Entities | UC: UC-27 \| Entity: ENT-062, ENT-064, ENT-019 |

**Bảng 456. Đặc tả giao diện lập trình API-PO-003 – POST /api/v1/supplier-portal/purchase-orders/{poId}/acknowledge (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PO-003 |
| --- | --- |
| API ID / Module | API-PO-003 \| MOD-13 |
| Tên chức năng (Function Name) | Nhà cung cấp xác nhận PO (Supplier Acknowledge PO) |
| HTTP Method & Endpoint | POST /api/v1/supplier-portal/purchase-orders/{poId}/acknowledge|
| Mô tả (Description) | Supplier xác nhận thực hiện đúng phiên bản expectedRevisionNumber của PO. |
| Actor & Permission | Actor: Supplier \| Permission: PERM-PO-CONFIRM |
| Tenant Scope | Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: poId \| Query: - |
| Request Body | {"expectedRevisionNumber":1,"note":"Xác nhận giao đúng hẹn"} |
| Response Body | {"data":{"poId":"uuid","status":"ACKNOWLEDGED","acknowledgedAt":"..."} } |
| Validation & Business Rules | Val: Khớp current_revision_number của PO. \| BR: BR-012, BR-024 |
| HTTP Status & Error Codes | Status: 200, 403, 409 \| Errors: ERR-PO-002, ERR-SUP-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock + revision check |
| Related Use Cases & Entities | UC: UC-28 \| Entity: ENT-062, ENT-064 |

**Bảng 457. Đặc tả giao diện lập trình API-PO-004 – PUT /api/v1/purchase-orders/{poId}/revisions (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PO-004 |
| --- | --- |
| API ID / Module | API-PO-004 \| MOD-13 |
| Tên chức năng (Function Name) | Sửa đổi tạo phiên bản mới hoặc hủy PO (Revise or Cancel PO) |
| HTTP Method & Endpoint | PUT /api/v1/purchase-orders/{poId}/revisions|
| Mô tả (Description) | Cập nhật PO phát sinh PurchaseOrderRevision mới hoặc hủy PO (POST .../cancel) khi chưa phát sinh GR/Invoice. |
| Actor & Permission | Actor: Procurement Officer \| Permission: PERM-PO-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: poId \| Query: - |
| Request Body | {"version":2,"changeReason":"Điều chỉnh ngày giao thêm 3 ngày","expectedDeliveryDate":"2026-12-31","items":[...]} |
| Response Body | {"data":{"poId":"uuid","revisionNumber":2,"status":"ISSUED"}} |
| Validation & Business Rules | Val: Không sửa giảm nhỏ hơn số lượng đã nhận; hủy chỉ được khi chưa có GR. \| BR: BR-008, BR-024 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock on purchase_orders |
| Related Use Cases & Entities | UC: UC-28 \| Entity: ENT-062, ENT-063, ENT-064 |

---

<!-- pdf-page: 439 -->
#### [Trang 439 / 687]

**Bảng 458. Đặc tả giao diện lập trình API-PO-005 – GET /api/v1/purchase-orders/{poId} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PO-005 |
| --- | --- |
| API ID / Module | API-PO-005 \| MOD-13 |
| Tên chức năng (Function Name) | Tra cứu PO và tiến độ giao hàng (Get PO & Fulfillment Progress) |
| HTTP Method & Endpoint | GET /api/v1/purchase-orders/{poId}|
| Mô tả (Description) | Xem chi tiết PO, lịch sử revision và tiến độ nhận hàng/hóa đơn theo từng dòng. |
| Actor & Permission | Actor: Buyer / Invited Supplier \| Permission: PERM-PO-MANAGE / PERM-PO-CONFIRM |
| Tenant Scope | Tenant / Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: poId \| Query: page, size, status |
| Request Body | - |
| Response Body | {"data":{"poNumber":"PO-2026-0031","orderedQty":"6","acceptedQty":"4","invoicedQty":"4"}} |
| Validation & Business Rules | Val: Supplier chỉ xem PO phát hành cho mình. \| BR: BR-001, BR-012 |
| HTTP Status & Error Codes | Status: 200, 403, 404 \| Errors: ERR-SUP-001, ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-28 \| Entity: ENT-062, ENT-063, ENT-064 |

### 12.10.14. API MOD-14 – Quản lý hợp đồng (Contract Management)

**Bảng 459. Đặc tả giao diện lập trình API-CON-001 – POST /api/v1/contracts (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CON-001 |
| --- | --- |
| API ID / Module | API-CON-001 \| MOD-14 |
| Tên chức năng (Function Name) | Tạo và trình duyệt Hợp đồng (Create & Submit Contract) |
| HTTP Method & Endpoint | POST /api/v1/contracts|
| Mô tả (Description) | Tạo hợp đồng khung hoặc hợp đồng mua sắm gắn NCC, giá trị trần, thời hạn và tài liệu đính kèm. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-CON-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"contractType":"MASTER_FRAMEWORK","title":"Hợp đồng khung cung ứng IT 2026","buyerSupplierId":"uuid","maxValueAmount":"2000000000.0000","s tartDate":"2026-01-01","endDate":"2026-12-31","termsSummary":"..."} |
| Response Body | {"data":{"contractId":"uuid","contractNumber":"CON-2026-0007","status":"DRAFT"}} |
| Validation & Business Rules | Val: startDate <= endDate; maxValueAmount >= 0; BuyerSupplier APPROVED. \| BR: BR-011, BR-023 |
| HTTP Status & Error Codes | Status: 201, 400, 422 \| Errors: ERR-SUP-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-29 \| Entity: ENT-060, ENT-061 |

---

<!-- pdf-page: 440 -->
#### [Trang 440 / 687]

**Bảng 460. Đặc tả giao diện lập trình API-CON-002 – POST /api/v1/contracts/{contractId}/activate (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CON-002 |
| --- | --- |
| API ID / Module | API-CON-002 \| MOD-14 |
| Tên chức năng (Function Name) | Kích hoạt Hợp đồng sau ký (Activate Signed Contract) |
| HTTP Method & Endpoint | POST /api/v1/contracts/{contractId}/activate|
| Mô tả (Description) | Xác nhận tài liệu hợp đồng đã ký và chuyển sang trạng thái ACTIVE cho phép gắn PO. |
| Actor & Permission | Actor: Procurement Manager \| Permission: PERM-CON-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: contractId \| Query: - |
| Request Body | {"signedDocumentId":"uuid"} |
| Response Body | {"data":{"contractId":"uuid","status":"ACTIVE"}} |
| Validation & Business Rules | Val: Đã qua phê duyệt nội bộ và có tệp hợp đồng đính kèm. \| BR: BR-023, BR-030 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-CON-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-29 \| Entity: ENT-060, ENT-079 |

**Bảng 461. Đặc tả giao diện lập trình API-CON-003 – POST /api/v1/contracts/{contractId}/amendments (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CON-003 |
| --- | --- |
| API ID / Module | API-CON-003 \| MOD-14 |
| Tên chức năng (Function Name) | Tạo phụ lục gia hạn/sửa đổi Hợp đồng (Amend or Renew Contract) |
| HTTP Method & Endpoint | POST /api/v1/contracts/{contractId}/amendments|
| Mô tả (Description) | Tạo ContractVersion mới để gia hạn endDate hoặc điều chỉnh maxValueAmount. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-CON-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: contractId \| Query: - |
| Request Body | {"effectiveFrom":"2027-01-01","effectiveTo":"2027-12-31","maxValueAmount":"3000000000.0000","termsSummary":"Gia hạn 12 tháng"} |
| Response Body | {"data":{"contractId":"uuid","newVersionNumber":2,"status":"AMENDMEN T_PENDING"}} |
| Validation & Business Rules | Val: Giá trị mới >= consumed_value_amount. \| BR: BR-023 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-CON-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-29 \| Entity: ENT-060, ENT-061 |

**Bảng 462. Đặc tả giao diện lập trình API-CON-004 – POST /api/v1/contracts/{contractId}/terminate (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CON-004 |
| --- | --- |
| API ID / Module | API-CON-004 \| MOD-14 |

---

<!-- pdf-page: 441 -->
#### [Trang 441 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CON-004 |
| --- | --- |
| Tên chức năng (Function Name) | Chấm dứt hợp đồng sớm (Terminate Contract) |
| HTTP Method & Endpoint | POST /api/v1/contracts/{contractId}/terminate|
| Mô tả (Description) | Chấm dứt hợp đồng sớm có lý do bắt buộc. |
| Actor & Permission | Actor: Procurement Manager \| Permission: PERM-CON-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: contractId \| Query: - |
| Request Body | {"reason":"Hai bên thỏa thuận chấm dứt"} |
| Response Body | {"data":{"contractId":"uuid","status":"TERMINATED"}} |
| Validation & Business Rules | Val: Bắt buộc nhập reason. \| BR: BR-023 |
| HTTP Status & Error Codes | Status: 200, 400, 409 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-29 \| Entity: ENT-060 |

**Bảng 463. Đặc tả giao diện lập trình API-CON-005 – GET /api/v1/contracts/expiring (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-CON-005 |
| --- | --- |
| API ID / Module | API-CON-005 \| MOD-14 |
| Tên chức năng (Function Name) | Danh sách hợp đồng sắp hết hạn (List Expiring Contracts) |
| HTTP Method & Endpoint | GET /api/v1/contracts/expiring|
| Mô tả (Description) | Lọc danh sách hợp đồng hiệu lực sắp hết hạn trong số ngày chỉ định. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-CON-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: withinDays=30 |
| Request Body | - |
| Response Body | {"data":{"items":[{"contractId":"uuid","endDate":"2026-12-31"}]}} |
| Validation & Business Rules | Val: withinDays từ 1 đến 365. \| BR: BR-023 |
| HTTP Status & Error Codes | Status: 200, 400 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-29 \| Entity: ENT-060 |

### 12.10.15. API MOD-15 – Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection)

**Bảng 464. Đặc tả giao diện lập trình API-GR-001 – POST /api/v1/goods-receipts (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-GR-001 |
| --- | --- |
| API ID / Module | API-GR-001 \| MOD-15 |
| Tên chức năng (Function Name) | Lập phiếu nhận hàng nhiều đợt (Create Goods Receipt) |
| HTTP Method & Endpoint | POST /api/v1/goods-receipts|
| Mô tả (Description) | Tạo phiếu nhận hàng cho một PO (một phần hoặc nhiều lần), khóa bi quan dòng PO chống nhận vượt lượng đặt. |

---

<!-- pdf-page: 442 -->
#### [Trang 442 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-GR-001 |
| --- | --- |
| Actor & Permission | Actor: Warehouse Staff \| Permission: PERM-GR-MANAGE |
| Tenant Scope | Tenant / Branch Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"poId":"uuid","deliveryNoteNumber":"DN-8891","items":[{"poItemId":"uuid","receivedQty":"4.0000","notes":"Đủ kiện nguyên seal"}]} |
| Response Body | {"data":{"grId":"uuid","grNumber":"GR-2026-0051","status":"RECEIVED_PENDING_QC"}} |
| Validation & Business Rules | Val: receivedQty > 0 và tổng nhận <= orderedQty. \| BR: BR-025 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-GR-001 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Pessimistic Lock on purchase_order_items |
| Related Use Cases & Entities | UC: UC-30 \| Entity: ENT-065, ENT-066, ENT-063 |

**Bảng 465. Đặc tả giao diện lập trình API-GR-002 – POST /api/v1/goods-receipts/{grId}/quality-inspection (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-GR-002 |
| --- | --- |
| API ID / Module | API-GR-002 \| MOD-15 |
| Tên chức năng (Function Name) | Ghi nhận Kiểm tra chất lượng (Submit Quality Inspection) |
| HTTP Method & Endpoint | POST /api/v1/goods-receipts/{grId}/quality-inspection|
| Mô tả (Description) | Ghi nhận biên bản QC phân loại passedQty và failedQty cho từng mặt hàng trong phiếu nhận, bắt buộc passedQty + failedQty == inspectedQty (CHK_QC_SUM_QTY). |
| Actor & Permission | Actor: Warehouse Staff \| Permission: PERM-GR-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: grId \| Query: - |
| Request Body | {"items":[{"grItemId":"uuid","passedQty":"3.0000","failedQty":"1.0000","d efectCode":"DAMAGED","defectNotes":"Trầy xước vỏ nặng"}],"summary":"1 máy lỗi hình thức"} |
| Response Body | {"data":{"qcId":"uuid","qcNumber":"QC-2026-0049","overallResult":"PARTIAL_FAIL"}} |
| Validation & Business Rules | Val: passedQty >= 0, failedQty >= 0, và bắt buộc passedQty + failedQty = inspectedQty (NUMERIC(18,4)); bắt buộc defectCode khi failedQty > 0. \| BR: BR-026 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on goods_receipts |
| Related Use Cases & Entities | UC: UC-31 \| Entity: ENT-067, ENT-068, ENT-066 |

**Bảng 466. Đặc tả giao diện lập trình API-GR-003 – POST /api/v1/goods-receipts/{grId}/confirm (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-GR-003 |
| --- | --- |
| API ID / Module | API-GR-003 \| MOD-15 |
| Tên chức năng (Function Name) | Xác nhận Phiếu nhận hàng (Confirm Goods Receipt) |
| HTTP Method & Endpoint | POST /api/v1/goods-receipts/{grId}/confirm|

---

<!-- pdf-page: 443 -->
#### [Trang 443 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-GR-003 |
| --- | --- |
| Mô tả (Description) | Xác nhận hoàn tất nhận hàng sau QC, cộng accepted_qty vào PO và mở điều kiện đối chiếu hóa đơn. |
| Actor & Permission | Actor: Warehouse Staff / Procurement Officer \| Permission: PERM-GR-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: grId \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"grId":"uuid","status":"CONFIRMED","poStatus":"PARTIALLY_RECE IVED"}} |
| Validation & Business Rules | Val: Đã hoàn tất QC (trừ cấu hình miễn kiểm). \| BR: BR-025, BR-026 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-CONC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on purchase_order_items |
| Related Use Cases & Entities | UC: UC-31 \| Entity: ENT-065, ENT-063 |

**Bảng 467. Đặc tả giao diện lập trình API-GR-004 – POST /api/v1/purchase-returns (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-GR-004 |
| --- | --- |
| API ID / Module | API-GR-004 \| MOD-15 |
| Tên chức năng (Function Name) | Lập phiếu trả hàng cho NCC (Create Purchase Return) |
| HTTP Method & Endpoint | POST /api/v1/purchase-returns|
| Mô tả (Description) | Tạo phiếu trả hàng tối đa bằng rejected_qty đối với hàng không đạt QC. |
| Actor & Permission | Actor: Warehouse Staff / Procurement Officer \| Permission: PERM-GR-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"grId":"uuid","reason":"Hoàn trả 1 máy lỗi QC","items":[{"grItemId":"uuid","returnQty":"1.0000","resolutionAction":" REPLACEMENT"}]} |
| Response Body | {"data":{"returnId":"uuid","returnNumber":"PRN-2026-0009","status":"ISSUED"}} |
| Validation & Business Rules | Val: 0 < returnQty <= rejectedQty. \| BR: BR-026 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Lock goods_receipt_items |
| Related Use Cases & Entities | UC: UC-31 \| Entity: ENT-069, ENT-070 |

### 12.10.16. API MOD-16 – Quản lý hóa đơn (Invoice Management)

**Bảng 468. Đặc tả giao diện lập trình API-INV-001 – POST /api/v1/invoices (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-001 |
| --- | --- |
| API ID / Module | API-INV-001 \| MOD-16 |
| Tên chức năng (Function Name) | Tiếp nhận và tạo Hóa đơn nhà cung cấp (Submit Supplier Invoice) |
| HTTP Method & Endpoint | POST /api/v1/invoices|

---

<!-- pdf-page: 444 -->
#### [Trang 444 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-001 |
| --- | --- |
| Mô tả (Description) | Supplier hoặc Kế toán nộp hóa đơn gắn PO và tệp chứng từ; thực thi chống trùng hóa đơn. |
| Actor & Permission | Actor: Finance Officer / Supplier \| Permission: PERM-INV-PROCESS /PERM-INV-SUBMIT |
| Tenant Scope | Tenant / Supplier Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"poId":"uuid","invoiceNumber":"HD0001234","invoiceDate":"2026-12-28","dueDate":"2027-01-27","documentId":"uuid","items":[{"poItemId":"uuid","invoicedQty":"3.00 00","unitPrice":"21000000.0000","taxRatePct":"10.00"}]} |
| Response Body | {"data":{"invoiceId":"uuid","status":"SUBMITTED","totalAmount":"69300000.0000"}} |
| Validation & Business Rules | Val: Unique (tenant_id, supplier_id, invoice_number); dueDate >= invoiceDate. \| BR: BR-027, BR-030 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-INV-001 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Unique Index chống trùng hóa đơn |
| Related Use Cases & Entities | UC: UC-32 \| Entity: ENT-071, ENT-072 |

**Bảng 469. Đặc tả giao diện lập trình API-INV-002 – POST /api/v1/invoices/extract-ocr (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-002 |
| --- | --- |
| API ID / Module | API-INV-002 \| MOD-16 |
| Tên chức năng (Function Name) | Kích hoạt OCR trích xuất dữ liệu Hóa đơn (Trigger Invoice OCR Extraction) |
| HTTP Method & Endpoint | POST /api/v1/invoices/extract-ocr|
| Mô tả (Description) | Gửi documentVersionId sang AI Service trích xuất cấu trúc các trường hóa đơn trả về cho người dùng kiểm tra. |
| Actor & Permission | Actor: Finance Officer / Supplier \| Permission: PERM-INV-PROCESS /PERM-INV-SUBMIT |
| Tenant Scope | Tenant / Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"documentVersionId":"uuid"} |
| Response Body | {"data":{"extractionId":"uuid","confidenceScore":0.94,"suggestedInvoice":{ "invoiceNumber":"HD0001234","items":[...]}}} |
| Validation & Business Rules | Val: Tệp là PDF/PNG/JPG đã quét an toàn. \| BR: BR-030, BR-031 |
| HTTP Status & Error Codes | Status: 200, 422, 502 \| Errors: ERR-AI-002, ERR-DOC-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Versioned document_version_id |
| Related Use Cases & Entities | UC: UC-32 \| Entity: ENT-083, ENT-078 |

**Bảng 470. Đặc tả giao diện lập trình API-INV-003 – POST /api/v1/invoices/{invoiceId}/three-way-match (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-003 |
| --- | --- |
| API ID / Module | API-INV-003 \| MOD-16 |
| Tên chức năng (Function Name) | Thực hiện Đối chiếu ba bên (Run Three-way Matching) |

---

<!-- pdf-page: 445 -->
#### [Trang 445 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-003 |
| --- | --- |
| HTTP Method & Endpoint | POST /api/v1/invoices/{invoiceId}/three-way-match|
| Mô tả (Description) | So khớp tự động PO Item, GR Accepted Qty và Invoice Item; cập nhật matchingStatus (MATCHED/VARIANCE_DETECTED) đồng bộ 1-1 với SupplierInvoice.status (MATCHED/DISCREPANCY_HOLD). |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-INV-PROCESS |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: invoiceId \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"matchingId":"uuid","invoiceId":"uuid","status":"DISCREPANCY_H OLD","matchingStatus":"VARIANCE_DETECTED","qtyVariance":"1.0000","a mountVariance":"0.0000"}} |
| Validation & Business Rules | Val: Hóa đơn đang ở SUBMITTED hoặc DISCREPANCY_HOLD (khi đối chiếu lại sau bổ sung GR). \| BR: BR-027 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-INV-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock on supplier_invoices |
| Related Use Cases & Entities | UC: UC-33 \| Entity: ENT-071, ENT-073 |

**Bảng 471. Đặc tả giao diện lập trình API-INV-004 – POST /api/v1/invoices/{invoiceId}/resolve-discrepancy (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-004 |
| --- | --- |
| API ID / Module | API-INV-004 \| MOD-16 |
| Tên chức năng (Function Name) | Xử lý sai lệch đối chiếu ba bên (Resolve Invoice Discrepancy) |
| HTTP Method & Endpoint | POST /api/v1/invoices/{invoiceId}/resolve-discrepancy|
| Mô tả (Description) | Ghi nhận giải trình ngoại lệ (OVERRIDE_MATCH: matchingStatus=OVERRIDDEN, status=MATCHED) hoặc từ chối (REJECT: matchingStatus=REJECTED, status=REJECTED). |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-INV-PROCESS |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: invoiceId \| Query: - |
| Request Body | {"decision":"OVERRIDE_MATCH","resolutionNote":"NCC đã xuất hóa đơn điều chỉnh giảm"} |
| Response Body | {"data":{"invoiceId":"uuid","status":"MATCHED","matchingStatus":"OVERRI DDEN"}} |
| Validation & Business Rules | Val: Bắt buộc nhập resolutionNote; hóa đơn phải đang ở DISCREPANCY_HOLD. \| BR: BR-027 |
| HTTP Status & Error Codes | Status: 200, 400, 409 \| Errors: ERR-INV-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-33 \| Entity: ENT-071, ENT-073 |

**Bảng 472. Đặc tả giao diện lập trình API-INV-005 – POST /api/v1/invoices/{invoiceId}/submit-approval (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-005 |
| --- | --- |
| API ID / Module | API-INV-005 \| MOD-16 |

---

<!-- pdf-page: 446 -->
#### [Trang 446 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-INV-005 |
| --- | --- |
| Tên chức năng (Function Name) | Phê duyệt hóa đơn chờ thanh toán (Approve Invoice for Payment) |
| HTTP Method & Endpoint | POST /api/v1/invoices/{invoiceId}/submit-approval|
| Mô tả (Description) | Gửi hóa đơn đã MATCHED qua quy trình phê duyệt tài chính để sẵn sàng lập thanh toán. |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-INV-PROCESS |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: invoiceId \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"invoiceId":"uuid","status":"PENDING_APPROVAL","approvalRequ estId":"uuid"}} |
| Validation & Business Rules | Val: Hóa đơn đã đạt MATCHED. \| BR: BR-027 |
| HTTP Status & Error Codes | Status: 200, 409, 422 \| Errors: ERR-INV-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-33 \| Entity: ENT-071, ENT-044 |

### 12.10.17. API MOD-17 – Quản lý thanh toán (Payment Management)

**Bảng 473. Đặc tả giao diện lập trình API-PAY-001 – POST /api/v1/payment-requests (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PAY-001 |
| --- | --- |
| API ID / Module | API-PAY-001 \| MOD-17 |
| Tên chức năng (Function Name) | Tạo Đề nghị thanh toán (Create Payment Request) |
| HTTP Method & Endpoint | POST /api/v1/payment-requests|
| Mô tả (Description) | Gom các hóa đơn đã APPROVED của cùng NCC để lập đề nghị chi gửi phê duyệt. |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-PAY-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"supplierId":"uuid","scheduledPayDate":"2026-12-31","allocations":[{"invoiceId":"uuid","amount":"30000000.0000"}]} |
| Response Body | {"data":{"paymentRequestId":"uuid","requestNumber":"PRQ-2026-0020","status":"PENDING_APPROVAL"}} |
| Validation & Business Rules | Val: Mỗi hóa đơn phải APPROVED/PARTIALLY_PAID và đủ số dư chưa thanh toán. \| BR: BR-028 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-PAY-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pessimistic Lock on supplier_invoices |
| Related Use Cases & Entities | UC: UC-34 \| Entity: ENT-074, ENT-071 |

**Bảng 474. Đặc tả giao diện lập trình API-PAY-002 – POST /api/v1/payments (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PAY-002 |
| --- | --- |
| API ID / Module | API-PAY-002 \| MOD-17 |
| Tên chức năng (Function Name) | Khởi tạo giao dịch thanh toán nhiều đợt/một phần (Execute Payment) |

---

<!-- pdf-page: 447 -->
#### [Trang 447 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PAY-002 |
| --- | --- |
| HTTP Method & Endpoint | POST /api/v1/payments|
| Mô tả (Description) | Tạo giao dịch thanh toán thực tế với Idempotency-Key bắt buộc, khóa bi quan trên hóa đơn và phân bổ chi tiết. |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-PAY-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, Idempotency-Key: <UUID>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"paymentRequestId":"uuid","paymentMethod":"BANK_TRANSFER","alloca tions":[{"invoiceId":"uuid","allocatedAmount":"30000000.0000"}]} |
| Response Body | {"data":{"paymentId":"uuid","paymentNumber":"PAY-2026-0019","status":"PROCESSING"}} |
| Validation & Business Rules | Val: Bắt buộc header Idempotency-Key; allocatedAmount <= unpaid_available. \| BR: BR-007, BR-028 |
| HTTP Status & Error Codes | Status: 201, 409, 422 \| Errors: ERR-PAY-001 |
| Idempotency & Concurrency | Idempotency: Yes (Idempotency-Key) \| Concurrency: Pessimistic Lock on supplier_invoices + UNIQUE idempotency_key |
| Related Use Cases & Entities | UC: UC-34 \| Entity: ENT-075, ENT-076, ENT-071 |

**Bảng 475. Đặc tả giao diện lập trình API-PAY-003 – POST /api/v1/payments/{paymentId}/confirm-settlement (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PAY-003 |
| --- | --- |
| API ID / Module | API-PAY-003 \| MOD-17 |
| Tên chức năng (Function Name) | Xác nhận hoàn tất đối soát thanh toán thủ công (Confirm Payment Settlement) |
| HTTP Method & Endpoint | POST /api/v1/payments/{paymentId}/confirm-settlement|
| Mô tả (Description) | Ghi nhận chứng từ chuyển khoản thành công (khi dùng chuyển khoản ngân hàng thủ công), trừ dư nợ hóa đơn và hạch toán BudgetTransaction(CONSUME). |
| Actor & Permission | Actor: Finance Officer \| Permission: PERM-PAY-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: paymentId \| Query: - |
| Request Body | {"externalReference":"FT2636500123","paidAt":"2026-12-30T09:00:00Z"} |
| Response Body | {"data":{"paymentId":"uuid","status":"SUCCEEDED","updatedInvoices":[{"i nvoiceId":"uuid","status":"PARTIALLY_PAID"}]}} |
| Validation & Business Rules | Val: Giao dịch đang APPROVED hoặc PROCESSING. \| BR: BR-007, BR-028 |
| HTTP Status & Error Codes | Status: 200, 409 \| Errors: ERR-PAY-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Pessimistic Lock on payment & invoices |
| Related Use Cases & Entities | UC: UC-34 \| Entity: ENT-075, ENT-071, ENT-019 |

**Bảng 476. Đặc tả giao diện lập trình API-PAY-004 – POST /api/v1/webhooks/payments/{providerCode} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PAY-004 |
| --- | --- |
| API ID / Module | API-PAY-004 \| MOD-17 |
| Tên chức năng (Function Name) | Tiếp nhận Webhook kết quả thanh toán (Payment Webhook Endpoint) |

---

<!-- pdf-page: 448 -->
#### [Trang 448 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PAY-004 |
| --- | --- |
| HTTP Method & Endpoint | POST /api/v1/webhooks/payments/{providerCode}|
| Mô tả (Description) | Nhận sự kiện bất đồng bộ từ cổng thanh toán với kiểm tra chữ ký HMAC, chống lặp external_event_id và chống đảo thứ tự. |
| Actor & Permission | Actor: Payment Gateway (External) \| Permission: HMAC Signature Verification |
| Tenant Scope | Tenant Resolved via Integration |
| Headers | X-Signature-HMAC, X-Timestamp, Content-Type: application/json |
| Path & Query Parameters | Path: providerCode \| Query: - |
| Request Body | {"externalEventId":"evt_99182","eventType":"payment.succeeded","event Timestamp":"2026-12-30T09:01:00Z","paymentReference":"PAY-2026-0019","externalReference":"GW-7788"} |
| Response Body | {"acknowledged":true,"status":"PROCESSED"} |
| Validation & Business Rules | Val: Chữ ký HMAC-SHA256 hợp lệ; UNIQUE(providerCode, externalEventId). \| BR: BR-029 |
| HTTP Status & Error Codes | Status: 200, 401 \| Errors: ERR-AUTH-001 |
| Idempotency & Concurrency | Idempotency: Yes (externalEventId) \| Concurrency: UNIQUE constraint + State guard against out-of-order events |
| Related Use Cases & Entities | UC: UC-35 \| Entity: ENT-090, ENT-075, ENT-089 |

### 12.10.18. API MOD-18 – Quản lý tài liệu mua sắm (Procurement Document Management)

**Bảng 477. Đặc tả giao diện lập trình API-DOC-001 – POST /api/v1/documents (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-DOC-001 |
| --- | --- |
| API ID / Module | API-DOC-001 \| MOD-18 |
| Tên chức năng (Function Name) | Tải lên tài liệu mua sắm (Upload Document) |
| HTTP Method & Endpoint | POST /api/v1/documents|
| Mô tả (Description) | Tải lên tệp hoặc thêm phiên bản mới; kiểm tra magic bytes, dung lượng, quota Tenant và lưu MinIO. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: PERM-DOC-MANAGE |
| Tenant Scope | Tenant / Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | multipart/form-data (file, docType, title, existingDocumentId?) |
| Response Body | {"data":{"documentId":"uuid","versionId":"uuid","versionNumber":1,"scan Status":"CLEAN"}} |
| Validation & Business Rules | Val: File hợp lệ theo allowlist; không vượt max_storage_gb. \| BR: BR-004, BR-030 |
| HTTP Status & Error Codes | Status: 201, 413, 415, 429 \| Errors: ERR-DOC-001, ERR-PLAT-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Unique (document_id, version_number) |
| Related Use Cases & Entities | UC: UC-36 \| Entity: ENT-077, ENT-078 |

**Bảng 478. Đặc tả giao diện lập trình API-DOC-002 – POST /api/v1/documents/{documentId}/links (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-DOC-002 |
| --- | --- |
| API ID / Module | API-DOC-002 \| MOD-18 |

---

<!-- pdf-page: 449 -->
#### [Trang 449 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-DOC-002 |
| --- | --- |
| Tên chức năng (Function Name) | Liên kết tài liệu với chứng từ nghiệp vụ (Link Document to Entity) |
| HTTP Method & Endpoint | POST /api/v1/documents/{documentId}/links|
| Mô tả (Description) | Gắn tài liệu vào PR, RFQ, QuotationVersion, ContractVersion, GR hoặc Invoice. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: PERM-DOC-MANAGE |
| Tenant Scope | Transaction Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: documentId \| Query: - |
| Request Body | {"entityType":"PR","entityId":"uuid"} |
| Response Body | {"data":{"linkId":"uuid"}} |
| Validation & Business Rules | Val: Người dùng phải có quyền ghi trên cả Document và đối tượng đích. \| BR: BR-001, BR-030 |
| HTTP Status & Error Codes | Status: 201, 403, 404 \| Errors: ERR-PLAT-001, ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Unique (document_id, entity_type, entity_id) |
| Related Use Cases & Entities | UC: UC-36 \| Entity: ENT-079 |

**Bảng 479. Đặc tả giao diện lập trình API-DOC-003 – GET /api/v1/documents/{documentId}/download-url (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-DOC-003 |
| --- | --- |
| API ID / Module | API-DOC-003 \| MOD-18 |
| Tên chức năng (Function Name) | Lấy liên kết tải xuống bảo mật và lịch sử truy cập (Get Pre-signed Download URL) |
| HTTP Method & Endpoint | GET /api/v1/documents/{documentId}/download-url|
| Mô tả (Description) | Xác thực quyền sở hữu/truy cập chứng từ liên kết, ghi DocumentAccessLog và cấp pre-signed URL ngắn hạn. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: PERM-DOC-MANAGE |
| Tenant Scope | Transaction / Tenant / Supplier Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: documentId \| Query: versionNumber |
| Request Body | - |
| Response Body | {"data":{"downloadUrl":"https://minio.../presigned","expiresInSeconds":30 0}} |
| Validation & Business Rules | Val: Chỉ cấp URL khi scanStatus == CLEAN và đủ quyền xem chứng từ. \| BR: BR-001, BR-012, BR-030 |
| HTTP Status & Error Codes | Status: 200, 403, 404 \| Errors: ERR-PLAT-001, ERR-SUP-001 |
| Idempotency & Concurrency | Idempotency: No (logs each access) \| Concurrency: Append DocumentAccessLog |
| Related Use Cases & Entities | UC: UC-36 \| Entity: ENT-077, ENT-080 |

### 12.10.19. API MOD-19 – Quản lý thông báo (Notification Management)

**Bảng 480. Đặc tả giao diện lập trình API-NOTI-001 – GET /api/v1/notifications (API Specification)**

Thuộc tính API (API Specification Field) Đặc tả chi tiết – API-NOTI-001

---

<!-- pdf-page: 450 -->
#### [Trang 450 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-NOTI-001 |
| --- | --- |
| API ID / Module | API-NOTI-001 \| MOD-19 |
| Tên chức năng (Function Name) | Lấy danh sách thông báo và số lượng chưa đọc (List Notifications) |
| HTTP Method & Endpoint | GET /api/v1/notifications|
| Mô tả (Description) | Lấy hộp thư thông báo trong hệ thống của chính người dùng hiện tại. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: PERM-NOTI-READ |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: - \| Query: unreadOnly, eventType, page, size |
| Request Body | - |
| Response Body | {"data":{"unreadCount":4,"items":[...]}} |
| Validation & Business Rules | Val: Chỉ lọc theo recipient_id hiện tại. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 401 \| Errors: ERR-AUTH-002 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-37 \| Entity: ENT-082 |

**Bảng 481. Đặc tả giao diện lập trình API-NOTI-002 – PATCH /api/v1/notifications/{notificationId}/read (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-NOTI-002 |
| --- | --- |
| API ID / Module | API-NOTI-002 \| MOD-19 |
| Tên chức năng (Function Name) | Đánh dấu đã đọc một thông báo (Mark Notification Read) |
| HTTP Method & Endpoint | PATCH /api/v1/notifications/{notificationId}/read|
| Mô tả (Description) | Đánh dấu một thông báo cụ thể của người gọi là đã đọc. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: PERM-NOTI-READ |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |
| Path & Query Parameters | Path: notificationId \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"isRead":true,"readAt":"..."}} |
| Validation & Business Rules | Val: Thông báo thuộc về chính người gọi. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Row update |
| Related Use Cases & Entities | UC: UC-37 \| Entity: ENT-082 |

**Bảng 482. Đặc tả giao diện lập trình API-NOTI-004 – POST /api/v1/notifications/read-all (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-NOTI-004 |
| --- | --- |
| API ID / Module | API-NOTI-004 \| MOD-19 |
| Tên chức năng (Function Name) | Đánh dấu đã đọc tất cả thông báo (Mark All Notifications Read) |
| HTTP Method & Endpoint | POST /api/v1/notifications/read-all|
| Mô tả (Description) | Đánh dấu toàn bộ thông báo chưa đọc của người gọi là đã đọc. |
| Actor & Permission | Actor: All Authenticated Actors \| Permission: PERM-NOTI-READ |
| Tenant Scope | Own Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID |

---

<!-- pdf-page: 451 -->
#### [Trang 451 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-NOTI-004 |
| --- | --- |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {} |
| Response Body | {"data":{"updatedCount":12}} |
| Validation & Business Rules | Val: Chỉ cập nhật thông báo thuộc người gọi. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 401 \| Errors: ERR-AUTH-002 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Batch update by user_id |
| Related Use Cases & Entities | UC: UC-37 \| Entity: ENT-082 |

**Bảng 483. Đặc tả giao diện lập trình API-NOTI-003 – PUT /api/v1/notification-templates/{templateCode} (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-NOTI-003 |
| --- | --- |
| API ID / Module | API-NOTI-003 \| MOD-19 |
| Tên chức năng (Function Name) | Quản lý mẫu thông báo (Manage Notification Templates) |
| HTTP Method & Endpoint | PUT /api/v1/notification-templates/{templateCode}|
| Mô tả (Description) | Tùy chỉnh tiêu đề và nội dung mẫu email/in-app theo Tenant. |
| Actor & Permission | Actor: Company Admin / Platform Admin \| Permission: PERM-ORG-MANAGE |
| Tenant Scope | Tenant / System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: templateCode \| Query: - |
| Request Body | {"channel":"BOTH","subjectTemplate":"[PH] Cần duyệt {{prNumber}}","bodyTemplate":"..."} |
| Response Body | {"data":{"templateCode":"PR_APPROVAL_REQUIRED","isActive":true}} |
| Validation & Business Rules | Val: Kiểm tra cú pháp placeholder biến hợp lệ. \| BR: BR-001 |
| HTTP Status & Error Codes | Status: 200, 400, 403 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-37 \| Entity: ENT-081 |

### 12.10.20. API MOD-20 – Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management)

**Bảng 484. Đặc tả giao diện lập trình API-PERF-001 – GET /api/v1/buyer-suppliers/{buyerSupplierId}/performance (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PERF-001 |
| --- | --- |
| API ID / Module | API-PERF-001 \| MOD-20 |
| Tên chức năng (Function Name) | Xem chỉ số KPI hiệu suất và cảnh báo rủi ro NCC (Get Supplier KPI & Risk) |
| HTTP Method & Endpoint | GET /api/v1/buyer-suppliers/{buyerSupplierId}/performance|
| Mô tả (Description) | Tổng hợp tỷ lệ giao đúng hạn (OTD), tỷ lệ hàng lỗi (Defect Rate), thời gian phản hồi RFQ và mức rủi ro tại Tenant. |
| Actor & Permission | Actor: Procurement Officer / Manager \| Permission: PERM-PERF-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |

---

<!-- pdf-page: 452 -->
#### [Trang 452 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PERF-001 |
| --- | --- |
| Path & Query Parameters | Path: buyerSupplierId \| Query: from, to |
| Request Body | - |
| Response Body | {"data":{"onTimeDeliveryRatePct":94.5,"defectRatePct":1.2,"avgResponse Hours":14.0,"riskLevel":"LOW","alerts":[]}} |
| Validation & Business Rules | Val: Chỉ tổng hợp giao dịch trong phạm vi Tenant hiện tại. \| BR: BR-001, BR-009 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-PLAT-001 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-38 \| Entity: ENT-026, ENT-030 |

**Bảng 485. Đặc tả giao diện lập trình API-PERF-002 – POST /api/v1/buyer-suppliers/{buyerSupplierId}/evaluations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-PERF-002 |
| --- | --- |
| API ID / Module | API-PERF-002 \| MOD-20 |
| Tên chức năng (Function Name) | Chấm điểm đánh giá định kỳ Nhà cung cấp (Create Supplier Evaluation) |
| HTTP Method & Endpoint | POST /api/v1/buyer-suppliers/{buyerSupplierId}/evaluations|
| Mô tả (Description) | Lưu bảng đánh giá định kỳ hiệu suất NCC và cập nhật mức độ rủi ro. |
| Actor & Permission | Actor: Procurement Manager \| Permission: PERM-PERF-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: buyerSupplierId \| Query: - |
| Request Body | {"periodLabel":"2026-Q4","criteriaScores":{"otd":95,"quality":92,"responsiveness":90},"riskLevel ":"LOW","comments":"Đáp ứng tốt tiến độ"} |
| Response Body | {"data":{"evaluationId":"uuid","overallScore":"92.50","grade":"A"}} |
| Validation & Business Rules | Val: Điểm thành phần 0..100. \| BR: BR-009 |
| HTTP Status & Error Codes | Status: 201, 400, 403 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-38 \| Entity: ENT-029, ENT-026 |

### 12.10.21. API MOD-21 – Quản lý bảng điều khiển và phân tích (Dashboard and Analytics)

**Bảng 486. Đặc tả giao diện lập trình API-ANA-001 – GET /api/v1/analytics/dashboard (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ANA-001 |
| --- | --- |
| API ID / Module | API-ANA-001 \| MOD-21 |
| Tên chức năng (Function Name) | Lấy dữ liệu Dashboard tổng quan theo vai trò (Get Role Dashboard) |
| HTTP Method & Endpoint | GET /api/v1/analytics/dashboard|
| Mô tả (Description) | Trả số liệu KPI mua sắm, ngân sách đã dùng và trạng thái chứng từ đúng phạm vi quyền người dùng. |
| Actor & Permission | Actor: All Buyer Roles \| Permission: PERM-ANA-READ |
| Tenant Scope | Own / Department / Tenant |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: periodId, departmentId |

---

<!-- pdf-page: 453 -->
#### [Trang 453 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ANA-001 |
| --- | --- |
| Request Body | - |
| Response Body | {"data":{"totalSpend":"1250000000.0000","pendingPrApprovals":3,"openR fqs":4,"activePos":11,"pendingInvoices":2}} |
| Validation & Business Rules | Val: Tự động ép bộ lọc theo quyền (chặn xem số liệu phòng khác nếu chỉ có Dept/Own scope). \| BR: BR-001, BR-005 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-39 \| Entity: ENT-017, ENT-038, ENT-062, ENT-071 |

**Bảng 487. Đặc tả giao diện lập trình API-ANA-002 – GET /api/v1/analytics/reports (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-ANA-002 |
| --- | --- |
| API ID / Module | API-ANA-002 \| MOD-21 |
| Tên chức năng (Function Name) | Xuất báo cáo phân tích chi tiêu (Generate & Export Analytics Report) |
| HTTP Method & Endpoint | GET /api/v1/analytics/reports|
| Mô tả (Description) | Tổng hợp báo cáo theo phòng ban, danh mục, thời gian, hiệu suất NCC hoặc xuất tệp CSV/XLSX/PDF. |
| Actor & Permission | Actor: Buyer Roles \| Permission: PERM-ANA-READ |
| Tenant Scope | Department / Tenant |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: dimension, from, to, format=JSON\|XLSX\|CSV\|PDF |
| Request Body | - |
| Response Body | {"data":{"rows":[...]}} (hoặc binary stream) |
| Validation & Business Rules | Val: from <= to; giới hạn phạm vi dữ liệu theo quyền. \| BR: BR-001, BR-005 |
| HTTP Status & Error Codes | Status: 200, 400, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-39 \| Entity: ENT-017, ENT-062, ENT-029 |

### 12.10.22. API MOD-22 – Trợ lý mua sắm AI (AI Procurement Assistant)

**Bảng 488. Đặc tả giao diện lập trình API-AI-001 – POST /api/v1/ai/chat (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AI-001 |
| --- | --- |
| API ID / Module | API-AI-001 \| MOD-22 |
| Tên chức năng (Function Name) | Chat Trợ lý mua sắm AI (AI Assistant Natural Language Query) |
| HTTP Method & Endpoint | POST /api/v1/ai/chat|
| Mô tả (Description) | Gửi câu hỏi ngôn ngữ tự nhiên; AI thực thi Tool Call qua Backend Gateway dưới đúng quyền User và trả phản hồi có trích dẫn. |
| Actor & Permission | Actor: Buyer Roles \| Permission: PERM-AI-USE |
| Tenant Scope | Strict User Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"conversationId":null,"message":"Tổng hợp các PR của phòng IT đang chờ duyệt trong tháng này","contextEntityType":"GENERAL"} |

---

<!-- pdf-page: 454 -->
#### [Trang 454 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AI-001 |
| --- | --- |
| Response Body | {"data":{"conversationId":"uuid","reply":"Hiện có 2 PR thuộc phòng IT đang chờ duyệt...","citations":[{"entityType":"PR","entityId":"uuid","code":"PR-2026-0042"}]}} |
| Validation & Business Rules | Val: Lọc Prompt Injection; kiểm tra AI Token Quota Tenant. \| BR: BR-001, BR-004, BR-031 |
| HTTP Status & Error Codes | Status: 200, 403, 429, 502 \| Errors: ERR-AI-001, ERR-AI-002, ERR-PLAT-003 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Quota check + Tool permission guard |
| Related Use Cases & Entities | UC: UC-40 \| Entity: ENT-084, ENT-085, ENT-087 |

**Bảng 489. Đặc tả giao diện lập trình API-AI-002 – POST /api/v1/ai/draft-assistant (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AI-002 |
| --- | --- |
| API ID / Module | API-AI-002 \| MOD-22 |
| Tên chức năng (Function Name) | AI hỗ trợ soạn PR / RFQ nháp (AI Draft PR/RFQ Assistant) |
| HTTP Method & Endpoint | POST /api/v1/ai/draft-assistant|
| Mô tả (Description) | Sinh gợi ý cấu trúc mặt hàng/quy cách PR hoặc RFQ từ mô tả văn bản tự nhiên (không tự lưu/gửi duyệt). |
| Actor & Permission | Actor: Requester / Procurement Officer \| Permission: PERM-AI-USE |
| Tenant Scope | User / Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"targetType":"PR","promptText":"Cần mua 10 laptop lập trình 16GB RAM và 5 màn hình 27 inch giao trong tháng 12"} |
| Response Body | {"data":{"draftSuggestions":{"title":"Mua thiết bị CNTT tháng 12","items":[...]},"requiresUserConfirmation":true}} |
| Validation & Business Rules | Val: Đầu ra bắt buộc hợp lệ theo Pydantic Schema. \| BR: BR-031 |
| HTTP Status & Error Codes | Status: 200, 403, 502 \| Errors: ERR-AI-001, ERR-AI-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Stateless AI draft preview |
| Related Use Cases & Entities | UC: UC-41 \| Entity: ENT-086, ENT-087 |

**Bảng 490. Đặc tả giao diện lập trình API-AI-003 – POST /api/v1/ai/summarize (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AI-003 |
| --- | --- |
| API ID / Module | API-AI-003 \| MOD-22 |
| Tên chức năng (Function Name) | AI tóm tắt PR hoặc Hợp đồng (AI Summarize PR / Contract) |
| HTTP Method & Endpoint | POST /api/v1/ai/summarize|
| Mô tả (Description) | Tóm tắt nội dung PR hoặc điều khoản chính/rủi ro của Hợp đồng dựa trên tài liệu được quyền xem. |
| Actor & Permission | Actor: Buyer Roles \| Permission: PERM-AI-USE |
| Tenant Scope | User Permission Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"entityType":"CONTRACT","entityId":"uuid"} |
| Response Body | {"data":{"analysisId":"uuid","summary":"Hợp đồng khung thời hạn 12 tháng...","keyRisks":["Điều khoản phạt chậm giao 0.5%/ngày"]}} |

---

<!-- pdf-page: 455 -->
#### [Trang 455 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AI-003 |
| --- | --- |
| Validation & Business Rules | Val: Kiểm tra quyền đọc trên chứng từ gốc trước khi gọi AI. \| BR: BR-001, BR-031 |
| HTTP Status & Error Codes | Status: 200, 403, 502 \| Errors: ERR-AUTH-003, ERR-AI-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Gắn đúng document_version_id hiện hành |
| Related Use Cases & Entities | UC: UC-41 \| Entity: ENT-086, ENT-087 |

**Bảng 491. Đặc tả giao diện lập trình API-AI-004 – POST /api/v1/ai/analyze (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AI-004 |
| --- | --- |
| API ID / Module | API-AI-004 \| MOD-22 |
| Tên chức năng (Function Name) | AI phân tích báo giá, lịch sử giá, gợi ý NCC và bất thường (AI Procurement Insights) |
| HTTP Method & Endpoint | POST /api/v1/ai/analyze|
| Mô tả (Description) | Phân tích so sánh báo giá trong RFQ, phát hiện giá bất thường so với lịch sử PO và gợi ý NCC (chỉ tham khảo, con người chốt). |
| Actor & Permission | Actor: Procurement / Finance \| Permission: PERM-AI-USE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"analysisType":"QUOTATION_COMPARE","targetEntityType":"RFQ","targe tEntityId":"uuid"} |
| Response Body | {"data":{"analysisId":"uuid","insights":{...},"anomalies":[...],"userFeedbackS tatus":"PENDING_REVIEW"}} |
| Validation & Business Rules | Val: Xác thực quyền xem báo giá/lịch sử của Tenant. \| BR: BR-001, BR-031 |
| HTTP Status & Error Codes | Status: 200, 403, 502 \| Errors: ERR-AI-001, ERR-AI-002 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Pydantic validated structured JSON |
| Related Use Cases & Entities | UC: UC-41 \| Entity: ENT-086, ENT-087 |

### 12.10.23. API MOD-23 – Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management)

**Bảng 492. Đặc tả giao diện lập trình API-AUD-001 – GET /api/v1/audit-logs (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUD-001 |
| --- | --- |
| API ID / Module | API-AUD-001 \| MOD-23 |
| Tên chức năng (Function Name) | Tra cứu Nhật ký kiểm toán (Query Audit Logs) |
| HTTP Method & Endpoint | GET /api/v1/audit-logs|
| Mô tả (Description) | Tìm kiếm và lọc nhật ký kiểm toán bất biến theo thời gian, tác nhân, hành động, đối tượng và correlationId. |
| Actor & Permission | Actor: Company Admin / Platform Admin \| Permission: PERM-AUD-READ |
| Tenant Scope | Tenant Scope / System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: actorId, action, entityType, entityId, correlationId, from, to, page, size |
| Request Body | - |

---

<!-- pdf-page: 456 -->
#### [Trang 456 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUD-001 |
| --- | --- |
| Response Body | {"data":{"items":[...],"total":120}} |
| Validation & Business Rules | Val: Company Admin chỉ xem log thuộc tenant_id mình; không có API sửa/xóa. \| BR: BR-001, BR-032 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-PLAT-001, ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Append-only immutable table |
| Related Use Cases & Entities | UC: UC-42 \| Entity: ENT-088 |

**Bảng 493. Đặc tả giao diện lập trình API-AUD-002 – GET /api/v1/admin/ai-usage (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUD-002 |
| --- | --- |
| API ID / Module | API-AUD-002 \| MOD-23 |
| Tên chức năng (Function Name) | Thống kê sử dụng AI và giám sát lỗi hệ thống (AI Usage & System Events) |
| HTTP Method & Endpoint | GET /api/v1/admin/ai-usage|
| Mô tả (Description) | Xem thống kê số lượt gọi AI, token tiêu thụ, độ trễ và các sự kiện lỗi tích hợp/DLQ. |
| Actor & Permission | Actor: Company Admin / Platform Admin \| Permission: PERM-AUD-READ |
| Tenant Scope | Tenant / System Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: from, to, operationType |
| Request Body | - |
| Response Body | {"data":{"totalTokens":350000,"quotaRemaining":650000,"byOperation":[.. .]}} |
| Validation & Business Rules | Val: Phân tách đúng scope Tenant vs Platform. \| BR: BR-004, BR-032 |
| HTTP Status & Error Codes | Status: 200, 403 \| Errors: ERR-AUTH-003 |
| Idempotency & Concurrency | Idempotency: Idempotent \| Concurrency: Read-only |
| Related Use Cases & Entities | UC: UC-42 \| Entity: ENT-087, ENT-090 |

**Bảng 494. Đặc tả giao diện lập trình API-AUD-003 – POST /api/v1/admin/integrations (API Specification)**


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUD-003 |
| --- | --- |
| API ID / Module | API-AUD-003 \| MOD-23 |
| Tên chức năng (Function Name) | Quản lý cấu hình tích hợp và Webhook (Manage Integrations) |
| HTTP Method & Endpoint | POST /api/v1/admin/integrations|
| Mô tả (Description) | Tạo, cập nhật và xoay vòng secret cho tích hợp cổng thanh toán hoặc ERP Webhook. |
| Actor & Permission | Actor: Company Admin \| Permission: PERM-AUD-READ / PERM-ORG-MANAGE |
| Tenant Scope | Tenant Scope |
| Headers | Authorization: Bearer <JWT>, X-Correlation-ID [, X-Tenant-Id (optional; if sent, GW-01 verifies == JWT.tenant_id then strips raw client header)] |
| Path & Query Parameters | Path: - \| Query: - |
| Request Body | {"providerCode":"ERP_WEBHOOK","name":"SAP Webhook","endpointUrl":"https://erp.acme.vn/hooks","secret":"***"} |
| Response Body | {"data":{"integrationId":"uuid","maskedSecret":"****8a9f","isActive":true} } |

---

<!-- pdf-page: 457 -->
#### [Trang 457 / 687]


| Thuộc tính API (API Specification Field) | Đặc tả chi tiết – API-AUD-003 |
| --- | --- |
| Validation & Business Rules | Val: Endpoint phải là HTTPS; secret mã hóa AES-256-GCM và không bao giờ trả plain-text. \| BR: BR-029 |
| HTTP Status & Error Codes | Status: 200, 201, 400, 403 \| Errors: ERR-VAL-001 |
| Idempotency & Concurrency | Idempotency: No \| Concurrency: Optimistic Lock |
| Related Use Cases & Entities | UC: UC-42 \| Entity: ENT-089, ENT-090 |

## 12.11. API nội bộ liên dịch vụ và tích hợp ngoài (Internal Service & External APIs)

Ngoài 110 Public APIs qua Gateway và điểm cuối tích hợp ngoài (API-PAY-004 Webhook thanh toán, API-AUD-003 cấu hình ERP Webhook), bảng dưới đây đặc tả 13 Internal Microservice APIs (/internal/v1/*) chỉ mở trong app_internal_net, yêu cầu Signed Internal Context và chính sách Timeout/Circuit Breaker:

**Bảng 495. Danh mục 13 Hợp đồng Internal REST API giữa các Microservices (Internal API Catalogue)**


| Internal API ID | Provider Service | Consumer Service(s) | Method & Internal Path | Mục đích Giao tiếp | Cơ chế Bảo mật | Idempotency /Fallback |
| --- | --- | --- | --- | --- | --- | --- |
| API-INT-001 | SVC-01 (Identity-Org) | SVC-02 (Supplier) | POST /internal/v1/identities/supplier-users| Tạo hoặc liên kết tài khoản đăng nhập phạm vi SUPPLIER_USER khi NCC tự đăng ký hoặc nhận lời mời; trả identity_user_id logic. | Signed Internal Token (SCOPE: INT_SUP_PROVISION ) + Idempotency-Key | Hỗ trợ rollback bù trừ nếu bước lưu hồ sơ tại Supplier thất bại. |
| API-INT-002 | SVC-01 (Identity-Org) | SVC-03, SVC-04, SVC-07, SVC-08 | GET /internal/v1/tenants/{tenantId}/org-context| Xác thực nhanh trạng thái Tenant, hạn mức gói Quota (users, storage, AI token), tồn tại Chi nhánh/Phòng ban/Danh sách trưởng phòng. | Signed Internal Token + Redis Cache fallback | Timeout <= 1000ms [PROPOSED]; Read-only idempotent. |
| API-INT-003 | SVC-01 (Identity-Org) | GW-01 (API Gateway) | GET /internal/v1/auth/state/{userId}| Fallback tra cứu auth_version và trạng thái Tenant ACTIVE khi Redis bị cache miss. | Gateway Service Token | Fail-Closed nếu Identity & Redis cùng gián đoạn. |
| API-INT-004 | SVC-02 (Supplier) | SVC-03 (Procurement), SVC-05 (Order) | POST /internal/v1/buyer-suppliers/verify-eligibility| Kiểm tra chắc chắn tại thời điểm hiện hành quan hệ BuyerSupplier đang APPROVED (ngay cả khi Kafka event trễ vài giây). | Signed Internal Token | Circuit Breaker + Timeout 1000ms [PROPOSED]. |
| API-INT-005 | SVC-03 (Procurement) | SVC-05 (Order) | POST /internal/v1/awards/allocate-for-po| Phân bổ/khóa bi quan số lượng po_created_qty trên supplier_award_items hoặc purchase_requis ition_items (direct purchase) cho PO. | Signed Internal Token + Idempotency-Key | Nếu bước tạo PO trong db_order thất bại -> SVC-05 gọi /release-allocation hoặc qua Saga compensation. |
| API-INT-006 | SVC-03 (Procurement) | SVC-11 (AI Service) | GET /internal/v1/ai-tools/sourcing/search| Công cụ AI Scoped Read-Only đọc PR/RFQ/Catalog/Báo giá được phép theo đúng tenant_id, user_id, department_id & data_scope. | Forwarded Signed User Context (NO privilege escalation) | Cấm truy cập báo giá niêm phong hoặc ngoài phạm vi phòng ban của user. |

---

<!-- pdf-page: 458 -->
#### [Trang 458 / 687]


| Internal API ID | Provider Service | Consumer Service(s) | Method & Internal Path | Mục đích Giao tiếp | Cơ chế Bảo mật | Idempotency /Fallback |
| --- | --- | --- | --- | --- | --- | --- |
| API-INT-007 | SVC-04 (Approval) | SVC-03, SVC-05, SVC-07 | POST /internal/v1/approval-requests| Khởi tạo chu trình phê duyệt cho PR, Plan, Award, PO, Contract, Invoice hoặc Payment Request theo phiên bản workflow hiệu lực. | Signed Internal Token + Idempotency-Key | Trả approvalRequest Id & workflowVersion Id; kết quả phê duyệt trả về bất đồng bộ qua Kafka ph.approval.eve nts. |
| API-INT-008 | SVC-05 (Order) | SVC-06 (Warehouse), SVC-07 (Finance), SVC-11 (AI) | GET /internal/v1/purchase-orders/{poId}/authoritative-snapshot| Cung cấp thông số PO Revision mới nhất (ordered_qty, unit_price, trạng thái) để Verify tức thời trước khi chốt GR lớn hoặc giải quyết sai lệch 3-Way Match. | Signed Internal Token + User Context | Dùng phối hợp với Read Projection trong db_warehouse /db_finance. |
| API-INT-009 | SVC-06 (Warehouse) | SVC-07 (Finance) | GET /internal/v1/goods-receipts/by-po/{poId}/accepted-summary| Verify trực tiếp số lượng đã QC accepted_qty theo từng po_item_id trước khi Finance phê duyệt giải ngân thanh toán. | Signed Internal Token | Bảo vệ lớp thứ 2 chống độ trễ Eventually Consistent giữa Warehouse và Finance. |
| API-INT-010 | SVC-07 (Finance) | SVC-03 (Procurement), SVC-05 (Order) | POST /internal/v1/budgets/transactions| Thực thi đồng bộ idempotent các lệnh RESERVE (khi nộp PR), COMMIT (khi phát hành PO), hoặc RELEASE (bù trừ/hủy). | Signed Internal Token + Idempotency-Key | Khóa bi quan SELECT ... FORUPDATE trong db_finance (CONC-004). |
| API-INT-011 | SVC-08 (Document) | SVC-11 (AI Service), SVC-02, SVC-03, SVC-05, SVC-07 | POST /internal/v1/documents/{docId}/internal-access| Kiểm tra DocumentLink + phạm vi người dùng và cấp Pre-signed Read URL ngắn hạn cho AI OCR hoặc xem chứng từ liên service. | Forwarded Signed User Context | Mọi lượt cấp đều ghi vào document_access_logs. |
| API-INT-012 | SVC-10 (Analytics) | SVC-11 (AI Service) | GET /internal/v1/ai-tools/analytics/spend-summary| Cung cấp số liệu chi tiêu & hiệu suất đã lọc sạch theo tenant_id + department_scope cho câu hỏi phân tích của Trợ lý AI. | Forwarded Signed User Context | Đọc từ Read Model tối ưu không chạm DB giao dịch. |
| API-INT-013 | SVC-02 (Supplier) | SVC-11 (AI Service) | GET /internal/v1/ai-tools/suppliers/profile| Công cụ AI Scoped Read-Only đọc hồ sơ, năng lực và điểm hiệu suất BuyerSupplier trong phạm vi Tenant của người dùng (cấm lộ dữ liệu Buyer khác). | Forwarded Signed User Context (NO privilege escalation) | Chỉ trả dữ liệu BuyerSupplier thuộc ctx.tenant_id; ẩn thông tin nhạy cảm ngoài quyền. |

## 12.12. Hợp đồng Sự kiện Kafka, Thông điệp RabbitMQ và Webhook (Broker & Webhook Contracts)

Mọi sự kiện miền phát lên Apache Kafka tuân thủ chung phong bì chuẩn hóa (Versioned JSON Event Envelope) bảo đảm khả năng nâng cấp schema không phá vỡ consumer: các trường bắt buộc gồm eventId (UUIDv4 dùng cho processed_events), eventType, schemaVersion ("1.0"), occurredAt (UTC ISO-8601),

---

<!-- pdf-page: 459 -->
#### [Trang 459 / 687]

tenantId, correlationId, producerService, aggregateType, aggregateId, và payload (chỉ chứa dữ liệu nghiệp vụ cần thiết, không chứa secret/token). Đối với RabbitMQ Commands (email.dispatch.requested, ocr.document.requested, webhook.outbound.requested) và Outbound ERP Webhooks (po.issued, invoice.approved, payment.succeeded), thông điệp bắt buộc kèm correlationId, cơ chế ký HMAC-SHA256 cho Webhook và quy định retry Exponential Backoff về DLQ sau tối đa [PROPOSED] 3 lần thất bại.

## 12.13. Chống thao tác lặp (Idempotency)

Các API tạo hoặc chuyển trạng thái nhạy cảm (API-PLAT-002, API-PR-003, API-APR-003, API-QUO-002, API-EVAL-003, API-PO-001, API-GR-001, API-INV-001, API-PAY-002, API-PAY-004) áp dụng Idempotency-Key (hoặc externalEventId với Webhook). Nếu cùng một key được gửi lặp lại với cùng payload trong cửa sổ 24h, server trả lại đúng HTTP Status và Response Body của lần xử lý đầu tiên.

## 12.14. Phiên bản API (API Versioning)

Phiên bản hóa API thực hiện tường minh qua tiền tố URL /api/v1/.... Các thay đổi bổ sung trường mới không phá vỡ tương thích ngược (non-breaking) giữ nguyên trên v1; mọi thay đổi phá vỡ cấu trúc hợp đồng (breaking changes) bắt buộc mở nhánh /api/v2/... kèm lộ trình thông báo ngưng hỗ trợ (deprecation header).

---
