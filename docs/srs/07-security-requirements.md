# Chương 7. Yêu cầu bảo mật (Security Requirements)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `230` – `234`

---

<!-- pdf-page: 230 -->
#### [Trang 230 / 687]

# CHƯƠNG 7. YÊU CẦU BẢO MẬT (SECURITY REQUIREMENTS)

## 7.1. Tổng quan bảo mật (Security Overview)

Procurement Hub xử lý dữ liệu tài chính nhạy cảm, báo giá cạnh tranh và vận hành trên kiến trúc Multi-tenant SaaS kết hợp Trợ lý AI. Thiết kế bảo mật áp dụng nguyên tắc Phòng thủ nhiều lớp (Defense-in-Depth), Quyền tối thiểu (Least Privilege) và Mặc định từ chối (Deny-by-Default) tuân thủ chuẩn OWASP ASVS và OWASP Top 10.


![Hình 69. Sơ đồ kiến trúc cách ly dữ liệu đa tổ chức và bảo mật (Multi-tenant Data Isolation & Security Diagram) [DIAG-ARC-05]](./assets/DIAG-ARC-05_fig069.jpeg)

**Hình 69. Sơ đồ kiến trúc cách ly dữ liệu đa tổ chức và bảo mật (Multi-tenant Data Isolation & Security Diagram) [DIAG-ARC-05]**

## 7.2. Xác thực tập trung (Authentication)

Tất cả tài khoản đăng nhập (Platform Admin tại platform_users; Buyer User và Supplier User hợp nhất tại SVC-01 Identity Service bảng users với account_type) phải xác minh email trước khi kích hoạt, băm mật khẩu bằng Argon2id/BCrypt với salt ngẫu nhiên. Áp dụng mật khẩu mạnh (>=10 ký tự), khóa tạm sau 5 lần sai liên tiếp (HTTP 423). Đối với tài khoản Platform Admin: BẮT BUỘC (MUST) kích hoạt xác thực đa yếu tố (MFA – TOTP RFC 6238 / WebAuthn, mfa_enabled = TRUE), không cho phép tắt và từ chối cấp Access JWT đầy đủ nếu thiếu claim mfa_verified = true; phải thiết lập quy trình enrollment lần đầu, cấp mã dự phòng phục hồi (hashed backup recovery codes dùng 1 lần), đặt lại MFA có kiểm duyệt hai người và cơ chế Break-glass khẩn cấp ghi Audit Log mức CRITICAL.

## 7.3. Phân quyền hai lớp Gateway và Microservice (Authorization)

Mọi request từ Internet đi qua GW-01 API Gateway để kiểm tra JWT/AuthVersion và đóng dấu Signed Internal Context Token; từng Microservice hạ nguồn không tin tưởng header thô từ Client mà tự xác minh chữ ký Internal Token rồi thực thi hai tầng: (1) RBAC kiểm tra Permission qua @PreAuthorize; (2) ScopeGuard kiểm tra phạm vi dữ liệu thực tế (System, Tenant, Department, Own, Supplier, Transaction).

## 7.4. Cách ly dữ liệu Tenant đa tầng và DB per Service (Tenant Data Isolation)

Chống truy cập dữ liệu Tenant khác là bất biến số một ([CONFIRMED]): (1) GW-01 dùng JWT.tenant_id làm nguồn chuẩn cho Buyer Portal; header X-Tenant-Id từ Client là tùy chọn (nếu Client gửi lên mà khác JWT.tenant_id -> chặn HTTP 403 ERR-PLAT-001; bị cấm dùng để mạo danh trên /api/v1/platform/* vốn có tenant_id IS NULL; không ghi đè supplier_id trên /api/v1/supplier-portal/*). Ngay sau xác thực, GW-01 xóa sạch header X-Tenant-Id thô từ Client và chỉ truyền Signed Internal Context Token; (2) Mỗi Microservice chỉ kết nối tới Logical PostgreSQL Database thuộc quyền sở hữu của mình bằng DB Role tối thiểu

---

<!-- pdf-page: 231 -->
#### [Trang 231 / 687]

riêng (không thể đọc bảng của Service khác); (3) Tầng Repository/Domain luôn cưỡng bức lọc tenant_id = :ctxTenantId lấy từ Signed Internal Context trong mọi truy vấn.

## 7.5. Bảo mật quan hệ Buyer-Supplier (Buyer-Supplier Data Isolation)

Chống Supplier xem báo giá đối thủ hoặc chứng từ Buyer khác: (1) SVC-01 giữ credential đăng nhập (users), SVC-02 Supplier Service tách hồ sơ pháp nhân chung (suppliers), thành viên (supplier_members qua identity_user_id logic) khỏi quan hệ thương mại độc lập theo từng Tenant (buyer_suppliers); (2) API Supplier Portal luôn lọc bắt buộc supplier_id từ Signed Context; (3) Tuyệt đối không trả dữ liệu nhà cung cấp khác trong payload RFQ/Quotation/Clarification (trừ câu trả lời ALL_INVITED ẩn danh người hỏi).

## 7.6. Bảo mật tài khoản và phiên (Account and Session Security)

Access Token JWT có thời hạn ngắn (TTL 15 phút), ký bất đối xứng RS256/EdDSA hoặc HS256 bảo mật. Refresh Token lưu dạng băm SHA-256 trong user_sessions, áp dụng Refresh Token Rotation (mỗi token dùng đúng 1 lần; phát hiện dùng lại token cũ sẽ thu hồi toàn bộ chuỗi phiên). Mỗi lần đổi mật khẩu, khóa tài khoản hoặc thu hồi vai trò sẽ tăng auth_version và xóa cache Redis tức thì để vô hiệu hóa JWT cũ ngay lập tức.

## 7.7. Bảo mật API (API Security)

Bắt buộc HTTPS/TLS 1.2+ qua Nginx; vô hiệu hóa hoàn toàn HTTP thuần trên Internet; kiểm tra Content-Type chặt chẽ; sử dụng DTO đầu vào/đầu ra riêng biệt (không phơi bày Entity JPA trực tiếp, tránh Mass Assignment);

tắt stacktrace chi tiết trong response lỗi production (chỉ trả mã lỗi chuẩn và correlationId).

## 7.8. Bảo vệ dữ liệu nhạy cảm (Sensitive Data Protection)

Che ẩn (masking) tự động các trường mật khẩu, token, khóa bí mật Integration.encrypted_secret trong mọi API response (****xxxx), log Loki và bảng audit_logs (old_value_json/new_value_json). Không bao giờ lưu token vào localStorage nếu có thể dùng HttpOnly Secure Cookie cho Refresh Token.

## 7.9. Chống SQL Injection (SQL Injection Prevention)

100% truy vấn dữ liệu sử dụng Prepared Statements / Parameterized Queries qua Spring Data JPA / Criteria API hoặc parameterized SQL ở AI Service. Cấm tuyệt đối nối chuỗi string trực tiếp vào câu lệnh SQL/JPQL kể cả trong bộ lọc tìm kiếm hoặc sắp xếp động (tham số sortBy bắt buộc ánh xạ qua allowlist cột hợp lệ).

## 7.10. Chống XSS (Cross-Site Scripting Prevention)

Frontend React tự động escape toàn bộ dữ liệu hiển thị; cấm sử dụng dangerouslySetInnerHTML đối với nội dung do người dùng hoặc NCC nhập (mô tả PR, Q&A RFQ, ghi chú báo giá). Backend áp dụng Content Security Policy (CSP) nghiêm ngặt trên Nginx và làm sạch ký tự điều khiển đầu vào.

## 7.11. Chống CSRF (Cross-Site Request Forgery Prevention)

Với các phiên xác thực dùng Cookie HttpOnly (Refresh Token/Session), áp dụng thuộc tính SameSite=Lax/Strict, Secure, HttpOnly kết hợp kiểm tra Origin/Referer hoặc CSRF Double-Submit Token cho endpoint nhạy cảm; với API dùng Header Authorization: Bearer, bảo vệ chặt CORS theo allowlist domain hợp lệ.

## 7.12. Chống IDOR (Insecure Direct Object Reference Prevention)

Chống truy cập trực tiếp qua ID giả mạo (IDOR) và nhân viên vượt quyền phòng ban: sử dụng UUIDv4 không tuần tự cho toàn bộ khóa chính và thực thi kiểm tra sở hữu kép ở Service Layer (entity.tenantId ==

---

<!-- pdf-page: 232 -->
#### [Trang 232 / 687]

ctx.tenantId AND điều kiện Department/Owner/BuyerSupplier/RFQSupplier tương ứng trước khi đọc hoặc cập nhật).

## 7.13. Giới hạn tần suất (Rate Limiting)

Áp dụng thuật toán Token Bucket / Sliding Window trên Redis tại Nginx và Spring Security cho các nhóm endpoint nhạy cảm: Đăng nhập/Quên mật khẩu (chống brute-force), Gửi lời mời NCC, Tải lên tài liệu, Gửi câu hỏi/Chat AI (chống spam/lạm dụng chi phí LLM) và Webhook.

## 7.14. Mã hóa dữ liệu (Data Encryption)

Dữ liệu truyền tải (In-Transit) mã hóa bắt buộc TLS 1.3/1.2 cho mọi kết nối Client -> Nginx -> Dịch vụ nội bộ -> DB/MinIO. Dữ liệu lưu trữ (At-Rest) mã hóa cấp đĩa/volume PostgreSQL và MinIO Server-Side Encryption; các trường bí mật tích hợp (integrations.encrypted_secret) được mã hóa lớp ứng dụng bằng AES-256-GCM với khóa quản lý qua biến môi trường/Secret Manager.

## 7.15. Bảo mật tài liệu (Document Security)

Chống tải tệp độc hại: kiểm tra allowlist phần mở rộng (PDF, DOCX, XLSX, PNG, JPG, XML), xác thực magic bytes MIME thực tế (không tin tên file hoặc Content-Type header), làm sạch tên file chống Path Traversal (../), giới hạn dung lượng tệp và kiểm tra quét an toàn trước khi đánh dấu CLEAN. Tệp lưu trên MinIO không mở quyền public bucket mà chỉ cấp Pre-signed URL thời hạn ngắn (<= 300s) sau khi đã xác minh quyền đọc chứng từ liên kết.

## 7.16. Bảo mật tài chính (Financial Data Security)

Chống truy cập trái phép và gian lận dữ liệu tài chính (ngân sách, hóa đơn, thanh toán): phân tách nhiệm vụ (Separation of Duties – người lập Đề nghị thanh toán và người phê duyệt giải ngân tách biệt theo Workflow;

chống tự duyệt); mọi biến động số tiền dùng NUMERIC(19,4), khóa bi quan, Idempotency Key và đối chiếu ba bên bắt buộc trước khi thanh toán.

## 7.17. Nhật ký bảo mật (Security Logging)

Ghi nhận mọi sự kiện bảo mật trọng yếu vào audit_logs và hệ thống log tập trung Loki: đăng nhập thất bại nhiều lần, khóa tài khoản, đổi mật khẩu, thay đổi phân quyền, truy cập chéo Tenant bị chặn (ERR-PLAT-001), lỗi xác minh chữ ký Webhook, tải xuống tài liệu nhạy cảm (DocumentAccessLog) và vi phạm chính sách AI.

## 7.18. Bảo mật AI (AI Security)

Tách biệt hoàn toàn Python AI Service khỏi kết nối trực tiếp tới các bảng tài chính giao dịch; không truyền dữ liệu Tenant này vào prompt hoặc vector index của Tenant khác (mọi bản ghi pgvector bắt buộc gắn metadata tenant_id và lọc cứng trước khi tìm kiếm ngữ nghĩa); không gửi thông tin xác thực mật (mật khẩu, token, secret) vào ngữ cảnh LLM.

## 7.19. Chống Prompt Injection (Prompt Injection Prevention)

Áp dụng phòng vệ nhiều lớp đối với tấn công Prompt Injection gián tiếp (nhúng trong tên mặt hàng, mô tả PR, nội dung PDF báo giá/hóa đơn) và trực tiếp (trong ô chat): (1) Tách biệt rõ System Instructions và User/Document Data bằng delimiter cấu trúc rõ ràng; (2) Bộ lọc tiền xử lý phát hiện mẫu tấn công ghi đè chỉ thị;

(3) Xác thực chặt đầu ra bằng Pydantic Schema; (4) Không phụ thuộc sự 'ngoan ngoãn' của LLM để bảo mật vì tầng công cụ Backend luôn cưỡng bức quyền thực sự.

---

<!-- pdf-page: 233 -->
#### [Trang 233 / 687]

## 7.20. Kiểm soát công cụ AI (AI Tool Authorization)

Mọi Tool mà AI Agent được phép gọi đều đi qua Backend Scoped Tool Gateway mang ngữ cảnh đã ký của chính người dùng gọi (user_id, tenant_id, scope, permissions). Cấm tuyệt đối cấp công cụ thực hiện hành động ghi quan trọng (Approve, Reject, Issue PO, Sign Contract, Pay) cho AI. Luồng thực thi tuân thủ đúng Sơ đồ DIAG-ARC-06:


![Hình 70. Sơ đồ luồng xử lý Trợ lý AI có kiểm soát quyền (Authorized AI Processing Flow Diagram) [DIAG-ARC-06]](./assets/DIAG-ARC-06_fig070.jpeg)

**Hình 70. Sơ đồ luồng xử lý Trợ lý AI có kiểm soát quyền (Authorized AI Processing Flow Diagram) [DIAG-ARC-06]**

## 7.21. Bảo vệ Webhook (Webhook Security)

Chống giả mạo Webhook và tấn công phát lại (Replay Attack): mọi Webhook đến từ cổng thanh toán hoặc ERP đối tác bắt buộc có Header chữ ký X-Signature-HMAC (HMAC-SHA256 tính trên timestamp + '.' + raw_body bằng encrypted_secret của Tenant) và X-Timestamp (sai lệch tối đa <= 5 phút so với giờ UTC server). Webhook đi ra (Outbound) cũng được ký HMAC-SHA256 tương ứng và chỉ gửi qua HTTPS.

## 7.22. Sao lưu và phục hồi (Backup and Recovery)

Thiết lập lịch sao lưu tự động mã hóa hằng ngày cho PostgreSQL (full snapshot + WAL point-in-time recovery) và MinIO Object Storage, lưu trữ bản sao tách biệt khỏi node chạy ứng dụng chính và định kỳ kiểm thử diễn tập phục hồi (Restore Drill) bảo đảm toàn vẹn tham chiếu giữa DB và tệp.

## 7.23. Lưu trữ và xóa dữ liệu (Data Retention and Deletion)

Phân tách rõ 3 chính sách vòng đời dữ liệu: (1) Soft Delete (deleted_at) cho dữ liệu chủ/danh mục/tài khoản có ràng buộc tham chiếu (tenants, companies, departments, users, suppliers, buyer_suppliers, catalog_items, contracts, documents); (2) Status-Locked không xóa cho giao dịch tài chính (purchase_orders, supplier_invoices, payments); (3) Append-Only bất biến cho audit_logs, budget_transactions, stock/gr, outbox_events và processed_events.

## 7.24. Bảo mật giao tiếp liên dịch vụ và API nội bộ (Service-to-Service & Internal API Security)

Các dịch vụ nghiệp vụ nằm trong mạng nội bộ app_internal_net, không mở port trực tiếp ra Internet ([CONFIRMED]). Mọi giao tiếp gọi Internal API (/internal/v1/*) phải đi kèm Signed Internal Context Token (chứa service_id, tenant_id, user_id, roles, exp ngắn, jti ký bởi API Gateway / Identity) kết hợp danh sách cho phép đường dẫn nội bộ (Internal Service Allowlist). Mọi request thiếu hoặc sai chữ ký Internal Token bị từ chối tức thì HTTP 401/403.

---

<!-- pdf-page: 234 -->
#### [Trang 234 / 687]

## 7.25. Bảo mật RabbitMQ và Apache Kafka (Message Broker Security)

Cả RabbitMQ và Apache Kafka đặt trong data_net (internal: true). Kafka bắt buộc xác thực SASL/SCRAM-SHA-512 và thiết lập ACL theo từng Microservice (ví dụ chỉ SVC-07 Finance được publish ph.finance.events, mọi service khác chỉ đọc Topic được cấp quyền). RabbitMQ cấu hình xác thực per-service, phân quyền chặt Exchange/Queue và mã hóa TLS nội bộ. Không chứa mật khẩu, JWT hoặc khóa bí mật thô trong Event/Message Payload.

## 7.26. Cô lập dữ liệu AI liên dịch vụ (Cross-Service AI Data Protection)

SVC-11 AI Service (FastAPI) chỉ kết nối tới CSDL riêng db_ai_vector (tài khoản ph_svc_11_app), bị chặn hoàn toàn kết nối mạng/CSDL tới db_identity_org, db_finance, db_procurement hay db_order. Khi trả lời RAG/phân tích, AI Service bắt buộc truyền Signed User Context qua đúng 5 Internal Scoped Read-Only Tools đã phê duyệt (API-INT-006 Sourcing, API-INT-008 PO/Order, API-INT-011 Document, API-INT-012 Analytics, API-INT-013 BuyerSupplier) để service chủ sở hữu lọc quyền trước khi trả dữ liệu (xem Ma trận AI Tools tại Mục 11.9).

---
