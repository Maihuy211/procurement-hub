# Chương 11. Kiến trúc hệ thống và tích hợp (System Architecture and Integration)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `376` – `401`

---

<!-- pdf-page: 376 -->
#### [Trang 376 / 687]

# CHƯƠNG 11. KIẾN TRÚC HỆ THỐNG VÀ TÍCH HỢP (SYSTEM ARCHITECTURE AND INTEGRATION)

## 11.1. Tổng quan kiến trúc (Architecture Overview)

Procurement Hub áp dụng Kiến trúc Microservices ngay từ giai đoạn thiết kế và phát triển ban đầu ([CONFIRMED]): hệ thống gồm Biên mạng Nginx Edge, Cổng điều phối thống nhất GW-01 API Gateway (Spring Cloud Gateway), 10 Microservices nghiệp vụ Java 21 + Spring Boot sở hữu Bounded Context & Cơ sở dữ liệu PostgreSQL độc lập (Database per Service), 1 Dịch vụ AI Python + FastAPI độc lập (SVC-11), bộ đệm Redis 7, lưu trữ đối tượng MinIO S3, và hạ tầng truyền thông điệp kép gồm RabbitMQ (Work Queues & Background Jobs) cùng Apache Kafka (KRaft) (Domain Event Streaming & CQRS Pipeline).

## 11.2. Kiến trúc hệ thống tổng thể (System Architecture)

Bản đồ phân rã 11 Microservices, kênh giao tiếp đồng bộ/bất đồng bộ và luồng dữ liệu mức tổng quan được minh họa dưới đây (các sơ đồ tuần tự liên dịch vụ DIAG-SEQ-01..DIAG-SEQ-23 được nhúng trực tiếp theo đầy đủ 23 module tại Chương 6, Mục 6.3.1–6.3.7 để thuận tiện đối chiếu cùng đặc tả Use Case):

---

<!-- pdf-page: 377 -->
#### [Trang 377 / 687]


![Hình 86. Bản đồ ranh giới 11 Microservices, Bounded Context và Database per Service (Microservices Service Map) [DIAG-MS-01]](./assets/DIAG-MS-01_fig086.jpeg)

**Hình 86. Bản đồ ranh giới 11 Microservices, Bounded Context và Database per Service (Microservices Service Map) [DIAG-MS-01]**


![Hình 87. Kiến trúc giao tiếp liên dịch vụ: REST đồng bộ, Apache Kafka và RabbitMQ (Hybrid Service Integration) [DIAG-MS-02]](./assets/DIAG-MS-02_fig087.jpeg)

**Hình 87. Kiến trúc giao tiếp liên dịch vụ: REST đồng bộ, Apache Kafka và RabbitMQ (Hybrid Service Integration) [DIAG-MS-02]**

---

<!-- pdf-page: 378 -->
#### [Trang 378 / 687]


![Hình 88. Sơ đồ luồng dữ liệu mức tổng quan theo Kho dữ liệu Service (Procurement Hub Data Flow Diagram - Level 1) [DIAG-DFD-01]](./assets/DIAG-DFD-01_fig088.jpeg)

**Hình 88. Sơ đồ luồng dữ liệu mức tổng quan theo Kho dữ liệu Service (Procurement Hub Data Flow Diagram - Level 1) [DIAG-DFD-01]**

Tham chiếu 23 Sơ đồ tuần tự liên dịch vụ theo 23 Module (Cross-Service Sequence Diagrams tại Chương 6):

Mục 6.3.1 (DIAG-SEQ-13, DIAG-SEQ-05 cho MOD-01, MOD-02); Mục 6.3.2 (DIAG-SEQ-14, DIAG-SEQ-06 cho MOD-03, MOD-04); Mục 6.3.3 (DIAG-SEQ-07, DIAG-SEQ-15 cho MOD-05, MOD-06); Mục 6.3.4 (DIAG-SEQ-01, DIAG-SEQ-16, DIAG-SEQ-08 cho MOD-07..09); Mục 6.3.5 (DIAG-SEQ-17, DIAG-SEQ-02, DIAG-SEQ-09 cho MOD-10..12); Mục 6.3.6 (DIAG-SEQ-18, DIAG-SEQ-10, DIAG-SEQ-11, DIAG-SEQ-19, DIAG-SEQ-03 cho MOD-13..17); Mục 6.3.7 (DIAG-SEQ-20..DIAG-SEQ-23, DIAG-SEQ-04, DIAG-SEQ-12 cho MOD-18..23).

## 11.3. Kiến trúc Microservices và Ranh giới Dịch vụ (Microservices Architecture & Service Boundaries)

Các Microservices không chia vụn theo từng bảng hay từng entity đơn lẻ mà nhóm theo Business Capability, Bounded Context, tần suất biến đổi cùng nhau và ranh giới giao dịch cục bộ ([CONFIRMED]): (1) SVC-03 Procurement & Sourcing gộp Catalog, Plan, PR, RFQ, Quotation, Evaluation & Award nhằm tránh gọi chéo RPC liên tục trong pha tìm nguồn cung; (2) SVC-07 Finance Service gộp Budget (MOD-04), Invoice (MOD-16) và Payment (MOD-17) để bảo toàn giao dịch ACID đối chiếu ba bên + thanh toán + thực chi ngân sách; (3) SVC-01 Identity-Org-Audit làm cổng xác thực JWT thống nhất (bao gồm cả Buyer User và Supplier User) và thu nhận tập trung ph.audit.events; (4) SVC-02 Supplier quản lý hồ sơ pháp nhân, thành viên supplier_members, quan hệ buyer_suppliers và KPI/rủi ro NCC (MOD-20); (5) SVC-04 Approval vận hành độc lập Workflow Engine cho mọi loại chứng từ qua Kafka/Internal API.


![Hình 89. Kiến trúc Clean Architecture và Bounded Context bên trong mỗi Microservice (Internal Service Architecture) [DIAG-ARC-03]](./assets/DIAG-ARC-03_fig089.jpeg)

**Hình 89. Kiến trúc Clean Architecture và Bounded Context bên trong mỗi Microservice (Internal Service Architecture) [DIAG-ARC-03]**

**Bảng 364. Hồ sơ kiến trúc dịch vụ GW-01 – Cổng truy cập API thống nhất (API Gateway) (API Gateway (Spring Cloud Gateway))**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – GW-01 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | GW-01 (api-gateway) — Cổng truy cập API thống nhất (API Gateway) (API Gateway (Spring Cloud Gateway)) [Java 21 + Spring Cloud Gateway (Reactive)] |

---

<!-- pdf-page: 379 -->
#### [Trang 379 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – GW-01 |
| --- | --- |
| Mục đích nghiệp vụ (Business Purpose) | Điểm truy cập hợp nhất duy nhất đứng sau Nginx Edge TLS Proxy cho toàn bộ Public REST API từ React Frontend và External Webhook. |
| Trách nhiệm cốt lõi (Responsibilities) | Định tuyến (Request Routing) theo tiền tố URL (/api/v1/*, /api/v1/platform/*, /api/v1/supplier-portal/*) tới đúng 11 Domain Services.; Xác thực chữ ký JWT bên ngoài (RS256/EdDSA), tra cứu Redis auth_version, mfa_verified (Platform Admin) & tenant:status trước khi định tuyến.; Chuẩn hóa X-Tenant-Id: coi X-Tenant-Id từ Client là header tùy chọn; với Buyer luôn lấy JWT.tenant_id làm chuẩn và chặn HTTP 403 (ERR-PLAT-001) nếu X-Tenant-Id lệch JWT; strip toàn bộ header X-Tenant-Id/nội bộ từ Client và chỉ ký phát Signed Internal Context Token (tenant_id, user_id, supplier_id, roles, scope, mfa_verified, correlation_id) cho downstream.; Áp dụng Rate Limiting (Token Bucket Redis), Timeout Policy, Retry cho GET idempotent và API Versioning (/api/v1).; Tuyệt đối KHÔNG chứa Business Logic hay truy cập trực tiếp Database của bất kỳ service nào. |
| Module & Thực thể sở hữu | Modules: Cross-cutting Edge \| Entities: |
| Bounded Context | Edge Gateway & Cross-Cutting Request Governance |
| Sở hữu dữ liệu (Data Ownership) | Không sở hữu dữ liệu nghiệp vụ; chỉ ghi log truy cập Gateway và dùng Redis state ephemeral. |
| Ranh giới CSDL (Database Boundary) | DB: Không sở hữu DB nghiệp vụ (Dùng Redis 7 cho Rate Limit & Token Check) — Không kết nối PostgreSQL. |
| Public APIs & Internal APIs | Public: Tất cả Public Endpoints /api/v1/** (Pass-through có kiểm soát tới SVC-01..SVC-11) \| Internal: Gọi nội bộ (nếu cache miss) tới SVC-01 API-INT-003 (GET /internal/v1/auth/state/{userId}) |
| Kafka Topics & Events (Pub / Sub) | Pub: Không phát Kafka Domain Event (chỉ đẩy metric/log OTel tới Observability Stack) \|\| Sub: Không tiêu thụ trực tiếp Kafka nghiệp vụ; đọc trạng thái invalidate từ Redis |
| Sử dụng Kafka & RabbitMQ | Kafka: Không sử dụng Kafka. \| RabbitMQ: Không sử dụng RabbitMQ. |
| Phụ thuộc (Dependencies) | Redis 7, SVC-01 (Fallback Auth Cache) |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: TLS termination tại Nginx Edge; JWT validation; Anti-header spoofing; Rate Limit; CORS & Security Headers. \| Failure: Circuit Breaker per route; trả HTTP 503 RFC 7807 kèm Correlation ID khi service đích sập; Fail-Closed nếu Redis bảo mật không truy cập được. \| Scale: Stateless horizontal scaling (xN instances sau Nginx) [PROPOSED]. |

**Bảng 365. Hồ sơ kiến trúc dịch vụ SVC-01 – Dịch vụ Danh tính, Tổ chức & Quản trị nền tảng (Identity, Organization & Governance Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-01 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-01 (identity-org-service) — Dịch vụ Danh tính, Tổ chức & Quản trị nền tảng (Identity, Organization & Governance Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý thống nhất xác thực (Platform Admin, Buyer User, Supplier Auth User), phân quyền RBAC, vòng đời Tenant & gói cước SaaS, cơ cấu tổ chức (Company, Branch, Department, Employee) và kho nhật ký kiểm toán tập trung + cấu hình tích hợp hệ thống. |
| Trách nhiệm cốt lõi (Responsibilities) | Cấp phát JWT Access Token (RS256/EdDSA), xoay vòng Refresh Token (user_sessions) và cập nhật auth_version lên Redis.; Quản lý Tenant (ACTIVE/SUSPENDED), gói cước SubscriptionPlan, Quota và cấu hình toàn cục Platform.; Quản lý Company, Chi nhánh, Cây Phòng ban và Nhân viên (trong phạm vi phục vụ mua sắm).; Thu nhận toàn bộ Audit Event từ Kafka ph.audit.events vào bảng phân vùng audit_logs tập trung (Append-only). |
| Module & Thực thể sở hữu | Modules: MOD-01, MOD-02, MOD-03, MOD-23 \| Entities: ENT-001, ENT-002, ENT-003, ENT-004, ENT-005, ENT-006, ENT-007, ENT-008, ENT-009, ENT-010, ENT-011, ENT-012, ENT-013, ENT-014, ENT-015, ENT-088, ENT-089, ENT-091, ENT-092 |
| Bounded Context | Identity, Access Control, Multi-Tenant SaaS Lifecycle, Organizational Hierarchy & Centralized Governance Audit |

---

<!-- pdf-page: 380 -->
#### [Trang 380 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-01 |
| --- | --- |
| Sở hữu dữ liệu (Data Ownership) | Sở hữu độc quyền bảng tài khoản đăng nhập (platform_users, users gồm cả BUYER_USER và SUPPLIER_USER, user_sessions), RBAC (roles, permissions, user_roles), tenants, companies, departments, employees, integrations và audit_logs tập trung. |
| Ranh giới CSDL (Database Boundary) | DB: db_identity_org (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_identity_org bằng role ph_identity_app; các bảng của SVC-02..SVC-11 chỉ tham chiếu tenant_id / user_id / department_id dạng UUID logic. |
| Public APIs & Internal APIs | Public: API-AUTH-001..014, API-PLAT-001..006, API-ORG-001..006, API-AUD-001..003 \| Internal: API-INT-001 (Xác minh & tạo auth account cho Supplier từ SVC-02), API-INT-002 (Tra cứu chi nhánh/phòng ban/quota Tenant), API-INT-003 (Kiểm tra trạng thái auth_version/tenant khi Redis miss) |
| Kafka Topics & Events (Pub / Sub) | Pub: TenantStatusChanged, UserRoleRevoked, DepartmentHierarchyUpdated, Outbox: ph.identity.events \|\| Sub: SupplierCredentialRequested (từ SVC-02 qua API hoặc Outbox), Tất cả AuditEventRecorded trên ph.audit.events từ mọi service, AIModelUsageRecorded trên ph.ai.events |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.identity.events; Consumer Group cg-central-audit đọc ph.audit.events (mọi thao tác kiểm toán của 11 services). \| RabbitMQ: Gửi lệnh q.notifications.email cho email xác minh tài khoản, đặt lại mật khẩu và đẩy Outbound Integration Config Sync. |
| Phụ thuộc (Dependencies) | PostgreSQL (db_identity_org), Redis 7 (auth_version, tenant:status), RabbitMQ (email verify command), Kafka |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Chủ sở hữu duy nhất JWT Private Key; Argon2id/BCrypt; chặn UPDATE/DELETE trên audit_logs qua quyền DB ph_identity_app. \| Failure: Outbox đảm bảo không mất TenantSuspended event; nếu Kafka Audit Collector chậm, local audit ở từng service giữ nguyên bản gốc không mất dấu vết. \| Scale: Tách đọc cache Redis cho auth_version/tenant status; audit_logs phân vùng theo tháng/năm (Partitioning). |

**Bảng 366. Hồ sơ kiến trúc dịch vụ SVC-02 – Dịch vụ Quản lý và Hiệu suất Nhà cung cấp (Supplier & Performance Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-02 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-02 (supplier-service) — Dịch vụ Quản lý và Hiệu suất Nhà cung cấp (Supplier & Performance Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý hồ sơ định danh pháp nhân chung Nhà cung cấp, thành viên Supplier (liên kết logic tới Identity), thẩm định KYB, lời mời token, quan hệ độc lập BuyerSupplier theo từng Tenant và tổng hợp điểm hiệu suất/rủi ro NCC (MOD-20). |
| Trách nhiệm cốt lõi (Responsibilities) | Xử lý tự đăng ký hồ sơ NCC và chống trùng cặp (country_code, tax_code).; Quản lý lời mời SupplierInvitation có token bảo mật, thời hạn và gắn quan hệ BuyerSupplier (APPROVED/SUSPENDED/BLACKLISTED độc lập theo từng Buyer).; Gộp MOD-20 (Performance & Risk): Lắng nghe sự kiện giao hàng/QC/trả hàng/tranh chấp từ Kafka để tính KPI OTD, tỷ lệ lỗi và cảnh báo rủi ro NCC. |
| Module & Thực thể sở hữu | Modules: MOD-05, MOD-20 \| Entities: ENT-020, ENT-021, ENT-022, ENT-023, ENT-024, ENT-025, ENT-026, ENT-027, ENT-028, ENT-029, ENT-030, ENT-091, ENT-092 |
| Bounded Context | Supplier Onboarding, KYB Compliance, Independent Buyer-Supplier Relationship & Supplier Scorecard |
| Sở hữu dữ liệu (Data Ownership) | suppliers, supplier_members (liên kết Identity qua identity_user_id logic; credential đăng nhập quản lý tập trung tại SVC-01 users), supplier_contacts, supplier_addresses, supplier_documents, supplier_verifications, buyer_suppliers, supplier_invitations, supplier_categories, supplier_evaluations, supplier_performance_records. |

---

<!-- pdf-page: 381 -->
#### [Trang 381 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-02 |
| --- | --- |
| Ranh giới CSDL (Database Boundary) | DB: db_supplier (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_supplier; không giữ password_hash; tham chiếu document_id (SVC-08) và linked_rfq_id (SVC-03) dạng Logical UUID. |
| Public APIs & Internal APIs | Public: API-SUP-001..007, API-PERF-001..002 \| Internal: API-INT-004 (Xác thực điều kiện BuyerSupplier APPROVED trước khi mời RFQ / tạo PO / ký Contract) |
| Kafka Topics & Events (Pub / Sub) | Pub: SupplierRegistered, BuyerSupplierStatusChanged (APPROVED/SUSPENDED/BLACKLISTED), SupplierRiskAlertRaised (ph.supplier.events), AuditEventRecorded (ph.audit.events) \|\| Sub: POCompleted/Issued (ph.order.events), GRConfirmed & QCCompleted (ph.warehouse.events), InvoiceDisputed (ph.finance.events) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.supplier.events; Consumer Group cg-supplier-kpi đọc ph.order.events, ph.warehouse.events, ph.finance.events. \| RabbitMQ: Đẩy tác vụ q.notifications.email gửi email lời mời NCC, nhắc hạn chứng chỉ KYB sắp hết hạn. |
| Phụ thuộc (Dependencies) | SVC-01 (Identity tạo auth user cho Supplier khi đăng ký/claim), SVC-08 (Document metadata/KYB), Kafka, RabbitMQ |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Kiểm soát tuyệt đối scope supplier_id trên Portal NCC; tách rạch dữ liệu định danh chung khỏi trạng thái đánh giá riêng từng Buyer. \| Failure: Idempotent consumer Deduplication (processed_events) khi tính lại chỉ số OTD/Defect; Outbox cho sự kiện đình chỉ NCC. \| Scale: Scale độc lập theo lưu lượng Supplier Portal; đọc danh sách dùng composite index trên tax_code, email, phone. |

**Bảng 367. Hồ sơ kiến trúc dịch vụ SVC-03 – Dịch vụ Mua sắm & Tìm nguồn cung (Procurement & Sourcing Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-03 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-03 (procurement-service) — Dịch vụ Mua sắm & Tìm nguồn cung (Procurement & Sourcing Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý toàn bộ quy trình tiền hợp đồng (Pre-Contract Sourcing): Danh mục sản phẩm/dịch vụ chuẩn & nội bộ (MOD-06), Yêu cầu mua hàng PR & tách PR (MOD-07), Kế hoạch mua sắm (MOD-08), RFQ (MOD-10), Báo giá đa phiên bản (MOD-11) và Đánh giá trao thầu nhiều NCC (MOD-12). |
| Trách nhiệm cốt lõi (Responsibilities) | Quản lý Catalog dùng chung/nội bộ, thuộc tính chuẩn hóa (unit_id FK tới product_units).; Khởi tạo PR, kiểm tra/yêu cầu giữ chỗ ngân sách, kích hoạt Approval, khóa sửa PR khi PENDING_APPROVAL và tách PR sang nhiều RFQ/PO.; Phát hành RFQ tới BuyerSupplier APPROVED, làm rõ Q&A, thu nhận Quotation đa phiên bản trước deadline UTC, chấm điểm trọng số 100% và chốt Split Award. |
| Module & Thực thể sở hữu | Modules: MOD-06, MOD-07, MOD-08, MOD-10, MOD-11, MOD-12 \| Entities: ENT-031, ENT-032, ENT-033, ENT-034, ENT-035, ENT-036, ENT-037, ENT-038, ENT-039, ENT-048, ENT-049, ENT-050, ENT-051, ENT-052, ENT-053, ENT-054, ENT-055, ENT-056, ENT-057, ENT-058, ENT-059, ENT-091, ENT-092 |
| Bounded Context | Catalog Master Data, Demand Aggregation, Pre-Contract Sourcing & Competitive Bidding |
| Sở hữu dữ liệu (Data Ownership) | Toàn bộ bảng Catalog (ENT-031..035), Plan (ENT-036..037), PR (ENT-038..039), RFQ (ENT-048..052), Quotation (ENT-053..055) và Award (ENT-056..059). |
| Ranh giới CSDL (Database Boundary) | DB: db_procurement (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_procurement; giữ chặt SQL FK giữa PR→PRItem→RFQItem→QuotationItem→AwardItem; tham chiếu tenant_id, department_id, budget_id, supplier_id dạng Logical UUID. |
| Public APIs & Internal APIs | Public: API-CAT-001..004, API-PR-001..006, API-PLAN-001..003, API-RFQ-001..005, API-QUO-001..004, API-EVAL-001..004 \| Internal: API-INT-005 (Phân bổ/khóa bi quan số lượng Award/PR khi tạo PO từ SVC-05 Order Service), API-INT-006 (AI Scoped Read-Only Tool cho SVC-11 AI Service) |

---

<!-- pdf-page: 382 -->
#### [Trang 382 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-03 |
| --- | --- |
| Kafka Topics & Events (Pub / Sub) | Pub: PRSubmitted, PRApproved, RFQPublished, QuotationSubmitted, SupplierAwarded (ph.sourcing.events), AuditEventRecorded \|\| Sub: ApprovalCompleted (ph.approval.events cho PR/Plan/Award), POAwardAllocated (ph.order.events cập nhật po_created_qty), BuyerSupplierStatusChanged (ph.supplier.events chặn mời NCC vừa bị suspended) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer chính của topic ph.sourcing.events; Consumer Group cg-procurement-saga đọc ph.approval.events và ph.order.events. \| RabbitMQ: Gửi lệnh q.notifications.email phát thư mời RFQ, nhắc hạn đóng thầu, thông báo kết quả trao thầu. |
| Phụ thuộc (Dependencies) | SVC-02 (Verify BuyerSupplier APPROVED), SVC-04 (Approval Workflow), SVC-07 (Finance Budget Pre-check/Reserve) |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Cách ly tuyệt đối báo giá đối thủ (supplier_id == jwt.supplier_id), khóa chỉnh sửa báo giá qua mốc deadline UTC máy chủ; Own/Department/Tenant scope trên PR. \| Failure: Pessimistic Lock cục bộ trên rfqs/quotations/pr_items; nếu nộp PR cần giữ chỗ ngân sách mà Finance timeout -> fail-safe không cho nộp hoặc xử lý theo Saga có bù trừ. \| Scale: Tải cao tập trung vào Catalog Search và Submission sát deadline -> Scale ngang container, dùng Redis lock ngắn & chỉ mục deadline/tenant_id. |

**Bảng 368. Hồ sơ kiến trúc dịch vụ SVC-04 – Dịch vụ Quy trình Phê duyệt Dùng chung (Approval Workflow Engine Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-04 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-04 (approval-service) — Dịch vụ Quy trình Phê duyệt Dùng chung (Approval Workflow Engine Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Động cơ phê duyệt đa cấp dùng chung toàn nền tảng (Shared Workflow Engine theo Mục 8.8) phục vụ PR, Purchase Plan, Supplier Award, PO, Contract, Supplier Invoice và Payment Request. |
| Trách nhiệm cốt lõi (Responsibilities) | Quản lý định nghĩa Workflow phân phiên bản (WorkflowVersion bất biến khi chứng từ gửi duyệt).; Hỗ trợ bước tuần tự, song song (ANY_ONE /ALL_PARALLEL), điều kiện giá trị/phòng ban, ủy quyền có thời hạn (Delegation chống vòng) và thay thế người duyệt.; Cưỡng bức quy tắc chống tự phê duyệt (submitter_id != actor_user_id), không tự động phê duyệt khi hết SLA và phát sự kiện kết quả phê duyệt. |
| Module & Thực thể sở hữu | Modules: MOD-09 \| Entities: ENT-040, ENT-041, ENT-042, ENT-043, ENT-044, ENT-045, ENT-046, ENT-047, ENT-091, ENT-092 |
| Bounded Context | Workflow Rules, Versioning, Task Assignment & Immutable Decision History |
| Sở hữu dữ liệu (Data Ownership) | approval_workflows, approval_workflow_versions, approval_steps, approval_rules, approval_requests, approval_assignees, approval_actions, approval_delegations. |
| Ranh giới CSDL (Database Boundary) | DB: db_approval (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_approval; liên kết đa hình tới chứng từ đích qua (source_service, entity_type, entity_id) dạng Logical UUID. |
| Public APIs & Internal APIs | Public: API-APR-001..006 \| Internal: API-INT-007 (Khởi tạo ApprovalRequest đồng bộ từ PR/Order/Finance và thu hồi yêu cầu) |
| Kafka Topics & Events (Pub / Sub) | Pub: ApprovalStarted, ApprovalStepProgressed, ApprovalCompleted (APPROVED\|REJECTED\|CHANGES_REQUESTED\|WITHDRAWN trên ph.approval.events), AuditEventRecorded \|\| Sub: UserRoleRevoked /DepartmentUpdated (ph.identity.events cập nhật/cảnh báo assignee bị mất quyền) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.approval.events; Consumer Group cg-approval-identity đọc ph.identity.events. \| RabbitMQ: Gửi lệnh q.notifications.email nhắc việc cần duyệt, thông báo kết quả duyệt/từ chối và nhắc quá hạn SLA (không auto-approve). |
| Phụ thuộc (Dependencies) | SVC-01 (Identity để phân giải danh sách trưởng phòng/người giữ vai trò khi khởi tạo bước) |

---

<!-- pdf-page: 383 -->
#### [Trang 383 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-04 |
| --- | --- |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Transaction Scope nghiêm ngặt (chỉ Assignee hiện hành hoặc Delegatee hợp lệ mới có quyền ra quyết định); chống Self-Approval tại Application/Domain Layer. \| Failure: Pessimistic lock trên approval_requests xử lý đồng thời ANY_ONE (CONC-002); Transactional Outbox bảo đảm không rơi sự kiện ApprovalCompleted. \| Scale: Tách rời hoàn toàn logic duyệt khỏi các domain nghiệp vụ, scale theo tần suất phê duyệt của Buyer. |

**Bảng 369. Hồ sơ kiến trúc dịch vụ SVC-05 – Dịch vụ Đơn đặt hàng & Hợp đồng (Order & Contract Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-05 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-05 (order-service) — Dịch vụ Đơn đặt hàng & Hợp đồng (Order & Contract Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý Hợp đồng mua sắm (trước PO hoặc gắn PO, giá trị trần & thời hạn) và vòng đời Đơn đặt hàng (tạo từ Award, Call-off Contract, mua trực tiếp/khẩn cấp, phát hành cho NCC xác nhận và quản lý PO Revision). |
| Trách nhiệm cốt lõi (Responsibilities) | Quản lý Hợp đồng, phụ lục ContractVersion, gia hạn, chấm dứt và theo dõi lũy kế consumed_value_amount <= max_value_amount.; Khởi tạo PO (tự tính lại đơn giá/thuế từ Award/Contract gốc, bỏ qua số liệu client gửi), phát hành PO Revision, xác nhận PO phía Supplier theo đúng revision hiện hành.; Điều phối Saga tạo PO từ Award và cam kết ngân sách (PO → Finance Budget Commit). |
| Module & Thực thể sở hữu | Modules: MOD-13, MOD-14 \| Entities: ENT-060, ENT-061, ENT-062, ENT-063, ENT-064, ENT-091, ENT-092 |
| Bounded Context | Contract Commitments, Purchase Order Lifecycle & Revision Governance |
| Sở hữu dữ liệu (Data Ownership) | contracts, contract_versions, purchase_orders, purchase_order_items, purchase_order_revisions (giữ chặt FK cục bộ PO ↔ Contract). |
| Ranh giới CSDL (Database Boundary) | DB: db_order (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_order; award_id, pr_item_id, budget_id, supplier_id, buyer_supplier_id là Logical UUID. |
| Public APIs & Internal APIs | Public: API-PO-001..005, API-CON-001..005 \| Internal: API-INT-008 (Cung cấp chi tiết PO/Contract hiện hành cho Warehouse Service, Finance Service 3-Way Match Verify và AI Read Tools) |
| Kafka Topics & Events (Pub / Sub) | Pub: ContractActivated/Terminated, POIssued, PORevised, POAcknowledged, POCancelled (ph.order.events), AuditEventRecorded \|\| Sub: SupplierAwarded (ph.sourcing.events), ApprovalCompleted (ph.approval.events cho PO/Contract), GRConfirmed/QCCompleted (ph.warehouse.events cập nhật lũy kế nhận trên PO Item), BuyerSupplierStatusChanged (ph.supplier.events chặn phát hành PO mới nếu NCC vừa SUSPENDED) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.order.events; Consumer Group cg-order-fulfillment đọc ph.approval.events, ph.warehouse.events, ph.supplier.events. \| RabbitMQ: Gửi lệnh q.notifications.email (phát hành PO cho NCC, nhắc hợp đồng sắp hết hạn) và q.webhooks.erp.outbound (đồng bộ PO sang ERP Buyer nếu bật). |
| Phụ thuộc (Dependencies) | SVC-02 (Verify BuyerSupplier APPROVED), SVC-03 (Procurement Award/PR allocation), SVC-04 (Approval), SVC-07 (Finance Budget Commit/Release) |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Bỏ qua mọi giá tiền/tổng tiền giả mạo từ Frontend; Supplier Portal chỉ xem PO có supplier_id == jwt.supplier_id. \| Failure: Optimistic Lock (version & expected_revision_number) chống Supplier xác nhận bản cũ (CONC-010); Saga Compensation giải phóng ngân sách và hoàn trả lượng phân bổ nếu phát hành PO lỗi. \| Scale: Tách dữ liệu nhận/hóa đơn khỏi db_order thông qua Kafka events tránh lock chéo. |

**Bảng 370. Hồ sơ kiến trúc dịch vụ SVC-06 – Dịch vụ Nhận hàng, Kiểm tra chất lượng & Trả hàng (Warehouse Receiving & Quality Service)**

Tiêu chí kiến trúc Microservice (17 Dimensions) Đặc tả chi tiết – SVC-06

---

<!-- pdf-page: 384 -->
#### [Trang 384 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-06 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-06 (warehouse-service) — Dịch vụ Nhận hàng, Kiểm tra chất lượng & Trả hàng (Warehouse Receiving & Quality Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý tiếp nhận hàng hóa thực tế theo nhiều đợt cho từng PO (Goods Receipt), biên bản kiểm tra chất lượng (Quality Inspection tách hàng đạt/lỗi) và lập phiếu hoàn trả hàng không đạt (Purchase Return). |
| Trách nhiệm cốt lõi (Responsibilities) | Duy trì bản sao đồng bộ po_receiving_projection (từ sự kiện Kafka POIssued/PORevised) để hiển thị nhanh danh sách PO chờ nhập.; Chặn nhận vượt số lượng đặt hàng (kể cả khi nhiều cổng kho nhận song song) bằng khóa cục bộ + xác minh đồng bộ với Order Service khi chốt GR.; Ghi nhận QC (passed_qty, failed_qty, defect_code) và phiếu trả hàng (return_qty <= rejected_qty). |
| Module & Thực thể sở hữu | Modules: MOD-15 \| Entities: ENT-065, ENT-066, ENT-067, ENT-068, ENT-069, ENT-070, ENT-091, ENT-092, ENT-096 |
| Bounded Context | Physical Receiving, Quality Assurance & Return Logistics (Bounded to Procurement Scope, Non-WMS) |
| Sở hữu dữ liệu (Data Ownership) | goods_receipts, goods_receipt_items, quality_inspections, quality_inspection_items, purchase_returns, purchase_return_items, và projection po_receiving_snapshots. |
| Ranh giới CSDL (Database Boundary) | DB: db_warehouse (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_warehouse; tham chiếu po_id, po_item_id, supplier_id dạng Logical UUID. |
| Public APIs & Internal APIs | Public: API-GR-001..004 \| Internal: API-INT-009 (Tra cứu GR & QC accepted_qty phục vụ đối chiếu ba bên của Finance Service khi cần verify tức thời) |
| Kafka Topics & Events (Pub / Sub) | Pub: GRConfirmed, QualityInspectionCompleted, PurchaseReturnConfirmed (ph.warehouse.events), AuditEventRecorded \|\| Sub: POIssued / PORevised / POCancelled (ph.order.events cập nhật projection các dòng PO còn chờ nhận) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.warehouse.events; Consumer Group cg-warehouse-po đọc ph.order.events. \| RabbitMQ: Gửi lệnh q.notifications.email cảnh báo hàng lỗi/trả hàng tới Procurement & Supplier. |
| Phụ thuộc (Dependencies) | SVC-05 (Order Service kiểm tra/đối soát số dư PO cuối trước khi xác nhận GR tránh over-delivery) |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Phân quyền Warehouse Staff theo Tenant/Branch Scope; chỉ nhận cho PO ở trạng thái hợp lệ (không nhận cho PO CANCELLED/CLOSED). \| Failure: Idempotency-Key chống tạo GR trùng (CONC-011); Pessimistic Lock + DB CHECK ngăn accepted + pending > ordered (CONC-012). \| Scale: Scale độc lập theo lưu lượng kho chi nhánh trong khung giờ giao hàng cao điểm. |

**Bảng 371. Hồ sơ kiến trúc dịch vụ SVC-07 – Dịch vụ Tài chính Mua sắm (Ngân sách, Hóa đơn & Thanh toán) (Finance Service (Budget, Invoice & Payment))**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-07 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-07 (finance-service) — Dịch vụ Tài chính Mua sắm (Ngân sách, Hóa đơn & Thanh toán) (Finance Service (Budget, Invoice & Payment)) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý toàn bộ sổ cái tài chính mua sắm: Kỳ & phân bổ Ngân sách (giữ chỗ Reserve, cam kết Commit, thực chi Consume, giải phóng Release), Tiếp nhận Hóa đơn NCC & Đối chiếu ba bên (PO – GR – Invoice), Đề nghị chi và Thanh toán nhiều đợt kèm Webhook đối soát. |

---

<!-- pdf-page: 385 -->
#### [Trang 385 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-07 |
| --- | --- |
| Trách nhiệm cốt lõi (Responsibilities) | Thực hiện Reserve/Commit/Consume/Release ngân sách an toàn tuyệt đối bằng khóa bi quan (SELECT ... FOR UPDATE) và bút toán sổ cái bất biến budget_transactions.; Chống trùng số hóa đơn (tenant_id, supplier_id, invoice_number); thực hiện 3-Way Matching dựa trên po_match_snapshots + gr_accepted_snapshots kết hợp verify đồng bộ khi phát sinh sai lệch/duyệt chi.; Quản lý Thanh toán nhiều đợt (paid + pending <= total), Idempotency-Key chống chi trùng, Separation of Duties (SoD) và khử trùng Webhook (webhook_events). |
| Module & Thực thể sở hữu | Modules: MOD-04, MOD-16, MOD-17 \| Entities: ENT-016, ENT-017, ENT-018, ENT-019, ENT-071, ENT-072, ENT-073, ENT-074, ENT-075, ENT-076, ENT-090, ENT-091, ENT-092, ENT-093, ENT-094 |
| Bounded Context | Budget Ledger, Three-Way Invoice Matching, Accounts Payable & Payment Settlement |
| Sở hữu dữ liệu (Data Ownership) | budgets, budget_periods, budget_allocations, budget_transactions, supplier_invoices, invoice_items, invoice_matchings, payment_requests, payments, payment_allocations, webhook_events, cùng read projections po_match_snapshots, gr_accepted_snapshots. |
| Ranh giới CSDL (Database Boundary) | DB: db_finance (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_finance; 100% số tiền dùng NUMERIC(19,4); tham chiếu department_id, po_id, gr_item_id, supplier_id, extraction_id dạng Logical UUID. |
| Public APIs & Internal APIs | Public: API-BUD-001..004, API-INV-001..005, API-PAY-001..004 \| Internal: API-INT-010 (Kiểm tra/giữ chỗ/cam kết/giải phóng ngân sách idempotent cho PR/PO Saga từ Procurement/Order) |
| Kafka Topics & Events (Pub / Sub) | Pub: BudgetReserved/Committed/Released, InvoiceApproved/DiscrepancyHold, PaymentSucceeded/Failed (ph.finance.events), AuditEventRecorded \|\| Sub: ApprovalCompleted (ph.approval.events cho Invoice/Payment & bù trừ RELEASE_RESERVE khi PR/PO Reject/Cancel), POIssued/PORevised (ph.order.events), GRConfirmed/QCCompleted/ReturnConfirmed (ph.warehouse.events), OCRExtractionCompleted (ph.ai.events điền gợi ý dòng hóa đơn chờ review) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.finance.events; Consumer Group cg-finance-matching đọc ph.order.events, ph.warehouse.events, ph.approval.events. \| RabbitMQ: Đẩy lệnh q.ai.invoice.ocr kích hoạt OCR PDF hóa đơn; đẩy q.notifications.email báo sai lệch/thanh toán; nhận/đẩy q.webhooks.erp.outbound. |
| Phụ thuộc (Dependencies) | SVC-04 (Approval cho Invoice/Payment), SVC-05 (Order Verify), SVC-06 (Warehouse QC Verify), SVC-11 (AI OCR via RabbitMQ), External Payment Gateway |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Kiểm tra HMAC-SHA256 + Anti-Replay trên Inbound Webhook; Separation of Duties (lập vs duyệt chi); không thanh toán nếu thiếu đối chiếu 3 bên hợp lệ. \| Failure: ACID Transaction cục bộ + Lock budgets & supplier_invoices; Bù trừ Saga nếu Order/Approval hủy; Khử trùng Webhook bằng UNIQUE(provider_code, external_event_id). \| Scale: Cô lập hoàn toàn tải tài chính khỏi tải tìm kiếm/catalog; khóa dòng hẹp chỉ trong DB Transaction không giữ khóa khi gọi HTTP Gateway ngoài. |

**Bảng 372. Hồ sơ kiến trúc dịch vụ SVC-08 – Dịch vụ Quản lý Tài liệu Mua sắm (Document Management Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-08 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-08 (document-service) — Dịch vụ Quản lý Tài liệu Mua sắm (Document Management Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Lưu trữ tập trung, quản lý phiên bản, xác thực an toàn định dạng tệp, liên kết đa nghiệp vụ (document_links), kiểm soát tải xuống qua Pre-signed URL và lưu nhật ký truy cập tài liệu nhạy cảm. |

---

<!-- pdf-page: 386 -->
#### [Trang 386 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-08 |
| --- | --- |
| Trách nhiệm cốt lõi (Responsibilities) | Kiểm tra Quota lưu trữ Tenant, allowlist định dạng, kiểm tra Magic Bytes nội dung nhị phân thực tế và thay tên tệp thành UUID object key an toàn.; Quản lý liên kết đa hình (owner_service, entity_type, entity_id) và nhật ký truy cập bất biến document_access_logs.; Cấp Pre-signed URL thời hạn ngắn (TTL đề xuất <= 300s) sau khi xác minh quyền người dùng với Service chủ quản chứng từ tương ứng. |
| Module & Thực thể sở hữu | Modules: MOD-18 \| Entities: ENT-077, ENT-078, ENT-079, ENT-080, ENT-091, ENT-092 |
| Bounded Context | Binary Object Storage Governance, Malware/Magic-Byte Validation & Access Audit |
| Sở hữu dữ liệu (Data Ownership) | documents, document_versions, document_links, document_access_logs và mọi object vật lý trên MinIO Private Buckets. |
| Ranh giới CSDL (Database Boundary) | DB: db_document (PostgreSQL 16) + MinIO Object Storage — Kết nối duy nhất db_document và MinIO S3 API. |
| Public APIs & Internal APIs | Public: API-DOC-001..003 \| Internal: API-INT-011 (Cung cấp Pre-signed Read URL nội bộ ngắn hạn cho AI OCR Worker và xác minh liên kết tài liệu) |
| Kafka Topics & Events (Pub / Sub) | Pub: DocumentUploaded, DocumentScanCompleted, DocumentVersionSuperseded (ph.document.events), AuditEventRecorded \|\| Sub: SupplierApproved / ContractTerminated (nếu cần đồng bộ chính sách lưu trữ retention) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.document.events (thông báo version mới để AI Service đánh dấu SUPERSEDED tránh ghi đè theo CONC-018). \| RabbitMQ: Đẩy tác vụ nền q.doc.malware.scan / q.ai.document.index (tách chỉ mục tìm kiếm/OCR sang worker bất đồng bộ, có DLQ). |
| Phụ thuộc (Dependencies) | MinIO S3 Storage, SVC-01 (Tenant Storage Quota), RabbitMQ, Kafka |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Cấm hoàn toàn MinIO Public Bucket; chặn Path Traversal (../), giả mạo phần mở rộng (.exe -> .pdf), ghi Audit mọi lượt tải tài liệu. \| Failure: Nếu upload MinIO thành công nhưng ghi DB thất bại -> dọn dẹp orphan object bất đồng bộ; hỗ trợ retry scan. \| Scale: Tách riêng I/O tải tệp lớn khỏi các service nghiệp vụ để không làm nghẽn thread pool tạo PO/PR/Thanh toán. |

**Bảng 373. Hồ sơ kiến trúc dịch vụ SVC-09 – Dịch vụ Thông báo Đa kênh (Notification Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-09 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-09 (notification-service) — Dịch vụ Thông báo Đa kênh (Notification Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Quản lý mẫu thông báo đa kênh tùy biến theo Tenant, lưu hộp thư thông báo trong ứng dụng (In-app) và điều phối gửi Email/SMTP đáng tin cậy qua RabbitMQ. |
| Trách nhiệm cốt lõi (Responsibilities) | Tiếp nhận toàn bộ lệnh gửi thông báo từ RabbitMQ (q.notifications.email, q.notifications.inapp) và lắng nghe một số sự kiện Kafka cần nhắc việc.; Kết xuất nội dung từ notification_templates, lưu hộp thư cá nhân người dùng (In-app), quản lý trạng thái đã đọc (API-NOTI-001..003).; Gửi email qua SMTP/Email API với cơ chế Idempotent Consumer, Exponential Backoff Retry và Dead Letter Queue (q.notifications.dlq). |
| Module & Thực thể sở hữu | Modules: MOD-19 \| Entities: ENT-081, ENT-082, ENT-092 |
| Bounded Context | Template Rendering, In-App Inbox & Asynchronous Outbound Messaging Delivery |
| Sở hữu dữ liệu (Data Ownership) | notification_templates, notifications. |
| Ranh giới CSDL (Database Boundary) | DB: db_notification (PostgreSQL 16 riêng biệt) — Kết nối duy nhất db_notification; tham chiếu recipient_user_id, tenant_id dạng Logical UUID. |
| Public APIs & Internal APIs | Public: API-NOTI-001..004 \| Internal: Không bắt buộc REST đồng bộ (giao tiếp chính bất đồng bộ qua RabbitMQ / Kafka) |

---

<!-- pdf-page: 387 -->
#### [Trang 387 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-09 |
| --- | --- |
| Kafka Topics & Events (Pub / Sub) | Pub: NotificationDeliveryFailed (nếu cần cảnh báo vận hành) \|\| Sub: Lệnh RabbitMQ từ SVC-01..SVC-08, Kafka ph.approval.events /ph.sourcing.events / ph.order.events / ph.finance.events (tùy rule thông báo theo Tenant) |
| Sử dụng Kafka & RabbitMQ | Kafka: Consumer Group cg-notification-events đọc các sự kiện nghiệp vụ cần phát thông báo nhắc hạn/cảnh báo. \| RabbitMQ: Consumer CHÍNH vận hành hệ thống hàng đợi ex.procurement.commands → q.notifications.email / q.notifications.inapp + Manual Ack + Retry + DLQ. |
| Phụ thuộc (Dependencies) | SMTP / External Email API, RabbitMQ, Kafka |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Làm sạch biến template chống HTML/Script injection trong email; không gửi nội dung bí mật (mật khẩu, token dài hạn) qua email thường; User chỉ xem thông báo của chính mình (Own Data Scope). \| Failure: Manual Ack; khi SMTP sập -> retry 3 lần theo Exponential Backoff rồi chuyển DLQ; tuyệt đối không làm sập hay rollback luồng PR/PO của service gọi. \| Scale: Worker consumer scale độc lập theo độ sâu hàng đợi RabbitMQ khi phát hành RFQ diện rộng hoặc thông báo hàng loạt. |

**Bảng 374. Hồ sơ kiến trúc dịch vụ SVC-10 – Dịch vụ Bảng điều khiển & Phân tích Mua sắm (Dashboard & Analytics Service)**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-10 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-10 (analytics-service) — Dịch vụ Bảng điều khiển & Phân tích Mua sắm (Dashboard & Analytics Service) [Java 21 + Spring Boot 3 (Clean Architecture)] |
| Mục đích nghiệp vụ (Business Purpose) | Xây dựng các mô hình đọc tổng hợp (CQRS Read Projections) phục vụ Dashboard điều hành, thống kê chi tiêu theo phòng ban/danh mục/nhà cung cấp/thời gian và xuất báo cáo Excel/PDF/CSV mà KHÔNG truy vấn chéo DB hay JOIN nặng trên các bảng giao dịch. |
| Trách nhiệm cốt lõi (Responsibilities) | Lắng nghe liên tục dòng sự kiện Kafka từ Identity/Org, Finance (Budget, Invoice, Payment), Procurement (PR, RFQ, Award), Order (PO, Contract), Warehouse (GR) và Supplier.; Cập nhật các bảng tổng hợp analytics_spend_projections, analytics_lifecycle_counters với Idempotent Consumer (processed_events).; Phục vụ Dashboard tốc độ cao kết hợp Redis Cache (có TTL + invalidation theo Tenant) và xử lý tác vụ xuất báo cáo lớn bất đồng bộ qua RabbitMQ. |
| Module & Thực thể sở hữu | Modules: MOD-21 \| Entities: ENT-092, ENT-095 |
| Bounded Context | CQRS Read Models, Cross-Domain Aggregated KPIs & Business Intelligence Exports |
| Sở hữu dữ liệu (Data Ownership) | analytics_spend_projections, analytics_document_counters, analytics_report_jobs (sở hữu hoàn toàn Read DB riêng, không chạm DB transactional của service khác). |
| Ranh giới CSDL (Database Boundary) | DB: db_analytics (PostgreSQL 16 CQRS Read Model) + Redis 7 Cache — Kết nối duy nhất db_analytics. |
| Public APIs & Internal APIs | Public: API-ANA-001..002 \| Internal: API-INT-012 (Cung cấp số liệu tổng hợp nhanh đã lọc theo phạm vi cho AI Procurement Service khi phân tích dữ liệu) |
| Kafka Topics & Events (Pub / Sub) | Pub: ReportExportCompleted (ph.analytics.events nếu xuất bất đồng bộ) \|\| Sub: Consumer Group cg-analytics-projections đọc TẤT CẢ topic nghiệp vụ: ph.sourcing.events, ph.order.events, ph.warehouse.events, ph.finance.events, ph.supplier.events, ph.approval.events, ph.identity.events |
| Sử dụng Kafka & RabbitMQ | Kafka: Consumer thuần túy (hỗ trợ Replay offset từ đầu nếu cần dựng lại hoặc mở rộng chỉ số báo cáo mới!). \| RabbitMQ: Nhận lệnh q.reports.export cho xuất file Excel/PDF/CSV dung lượng lớn bất đồng bộ kèm lưu file vào Document Service/MinIO. |
| Phụ thuộc (Dependencies) | Apache Kafka, Redis 7 (Dashboard Cache), RabbitMQ, SVC-08 (Lưu file export) |

---

<!-- pdf-page: 388 -->
#### [Trang 388 / 687]


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-10 |
| --- | --- |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Ép cứng lọc dữ liệu trả về theo Tenant Scope / Department Scope / Own Scope từ Signed User Context trước khi đọc từ DB hoặc Redis Key dash:{tenantId}:{scopeKey}. \| Failure: Eventual Consistency; nếu Redis sập -> fallback đọc thẳng db_analytics; hỗ trợ Kafka Offset Replay để tái dựng số liệu khi sửa công thức báo cáo. \| Scale: Triệt tiêu hoàn toàn JOIN 10 bảng ở quy mô 1M+ user; hỗ trợ tăng partition & consumer song song theo tenant_id. |

**Bảng 375. Hồ sơ kiến trúc dịch vụ SVC-11 – Dịch vụ Trợ lý Mua sắm AI (AI Procurement Service (Python + FastAPI))**


| Tiêu chí kiến trúc Microservice (17 Dimensions) | Đặc tả chi tiết – SVC-11 |
| --- | --- |
| Mã & Tên dịch vụ (Service Name) | SVC-11 (ai-service) — Dịch vụ Trợ lý Mua sắm AI (AI Procurement Service (Python + FastAPI)) [Python 3.11+ + FastAPI + Pydantic v2] |
| Mục đích nghiệp vụ (Business Purpose) | Dịch vụ AI độc lập thực hiện OCR hóa đơn/tài liệu, tìm kiếm ngữ nghĩa Vector (pgvector), tóm tắt PR/Hợp đồng, hỗ trợ soạn PR/RFQ, phân tích so sánh báo giá, gợi ý nhà cung cấp, phát hiện bất thường và hỏi đáp dữ liệu trong ranh giới phân quyền nghiêm ngặt. |
| Trách nhiệm cốt lõi (Responsibilities) | Xác thực Signed User Context (tenant_id, user_id, scope, permissions) và kiểm tra AI Quota trước khi xử lý.; Chạy Worker tiêu thụ RabbitMQ (q.ai.invoice.ocr, q.ai.document.index) nhận nguồn từ Document Service và phát sự kiện kết quả.; Mọi truy xuất dữ liệu nghiệp vụ phục vụ LLM Agent đi qua Internal Scoped Read-Only API của các Domain Services (tuyệt đối không nối trực tiếp DB của db_finance, db_procurement, db_order, db_supplier). |
| Module & Thực thể sở hữu | Modules: MOD-22 \| Entities: ENT-083, ENT-084, ENT-085, ENT-086, ENT-087, ENT-091, ENT-092 |
| Bounded Context | LLM Orchestration, Document OCR Extraction, Tenant-Scoped Vector RAG & Usage Governance |
| Sở hữu dữ liệu (Data Ownership) | document_extractions, ai_conversations, ai_messages, ai_analyses, ai_model_usages và bảng embeddings pgvector lọc cứng theo tenant_id. |
| Ranh giới CSDL (Database Boundary) | DB: db_ai_vector (PostgreSQL 16 + pgvector riêng biệt) — Kết nối duy nhất db_ai_vector (pgvector); không có thông tin đăng nhập tới các DB giao dịch khác. |
| Public APIs & Internal APIs | Public: API-AI-001..004 (Định tuyến qua API Gateway có kiểm tra Quota & Prompt Injection Guard) \| Internal: Gọi Internal Read-Only Tool API sang SVC-03 (PR/RFQ/Catalog), SVC-05 (Contract/PO), SVC-02 (Supplier), SVC-10 (Analytics), SVC-08 (Document Pre-signed URL) |
| Kafka Topics & Events (Pub / Sub) | Pub: OCRExtractionCompleted, AIAnomalyDetected, AIModelUsageRecorded (ph.ai.events), AuditEventRecorded (ph.audit.events) \|\| Sub: DocumentUploaded /DocumentVersionSuperseded (ph.document.events nhằm khóa/cập nhật bản OCR lỗi thời CONC-018) |
| Sử dụng Kafka & RabbitMQ | Kafka: Producer topic ph.ai.events; Consumer Group cg-ai-doc-sync đọc ph.document.events. \| RabbitMQ: Consumer CHÍNH của hàng đợi q.ai.ocr.commands và q.ai.embedding.jobs với Manual Ack, Timeout, Retry & DLQ. |
| Phụ thuộc (Dependencies) | API Gateway / Downstream Read APIs, External LLM/OCR API, RabbitMQ, Kafka, PostgreSQL pgvector |
| Yêu cầu Bảo mật, Lỗi & Mở rộng | Security: Không bao giờ kết nối thẳng DB dịch vụ khác; pgvector bắt buộc predicate tenant_id = :ctxTenantId; Pydantic schema validation; Prompt Injection Filter; CẤM mọi Tool thực thi Approve, Issue PO, Sign Contract hay Pay. \| Failure: Circuit Breaker + Timeout LLM; nếu LLM trả sai định dạng JSON hoặc ngưng kết nối -> đánh dấu lỗi schema, kích hoạt fallback nhập liệu thủ công không làm tắc quy trình nghiệp vụ cốt lõi. \| Scale: Scale độc lập container Python GPU/CPU workers theo độ dài hàng đợi OCR RabbitMQ và lượng truy vấn chat AI. |

---

<!-- pdf-page: 389 -->
#### [Trang 389 / 687]

## 11.4. Kiến trúc Clean Architecture nội bộ (Clean Architecture Inside Services)

Mỗi Microservice tổ chức mã nguồn nội bộ nghiêm ngặt theo 4 lớp với quy tắc phụ thuộc hướng tâm (Dependency Rule):

**Bảng 376. Phân lớp Clean Architecture trong mỗi Microservice (Clean Architecture Layers)**


| Lớp kiến trúc (Layer) | Trách nhiệm (Responsibilities) | Quy tắc phụ thuộc (Dependency Constraint) |
| --- | --- | --- |
| 1. Presentation & Messaging | Public/Internal REST Controllers, DTOs, SignedContextFilter, ScopeGuard, Kafka Consumers, RabbitMQ Workers. | Chỉ phụ thuộc Application Layer. Không chứa logic nghiệp vụ hay query trực tiếp DB của service khác. |
| 2. Application Layer | Use Case Handlers, ranh giới @Transactional cục bộ, Local Saga Orchestrator, Outbox Publisher, Anti-Corruption Ports. | Phụ thuộc Domain Layer và Port interfaces. Không gọi trực tiếp bảng DB của service khác. |
| 3. Domain Layer | Bounded Context Aggregate Roots, Entities, Value Objects, State Machines (SM-01..SM-10), Domain Invariants & Events. | LÕI SẠCH (Pure Java 21): Không phụ thuộc Spring, JPA, Kafka hay RabbitMQ SDK. |
| 4. Infrastructure Layer | JPA Repositories (chỉ tới DB của Service), Flyway Migrations riêng, Outbox Relay, Signed Internal REST Client, Redis/S3/Broker Adapters. | Triển khai Ports thông qua Dependency Inversion (DI). |

## 11.5. Nguyên tắc SOLID (SOLID Principles)

- Single Responsibility (SRP): Mỗi Microservice giữ một Bounded Context rõ ràng; nội bộ service tách Controller, Use Case Handler, Domain Aggregate và Adapter.

- Open/Closed (OCP): Áp dụng Strategy Pattern cho AssigneeResolutionStrategy, BudgetControlStrategy (HARD_BLOCK/WARN_ONLY), ThreeWayMatchingPolicy.

- Liskov Substitution (LSP): Các Adapter lưu trữ (MinIO), gửi thông báo (SMTP/Webhook) và nhà cung cấp AI thay thế qua Port mà không phá bất biến.

- Interface Segregation (ISP): Tách nhỏ Port và Internal APIs đúng theo nhu cầu Service gọi (API-INT-010 giữ/cam kết ngân sách tách khỏi API-INT-012 báo cáo AI).

- Dependency Inversion (DIP): Domain/Application định nghĩa Port & Internal Client Contract; Infrastructure triển khai Adapter kết nối REST/Kafka/RabbitMQ.

## 11.6. Thiết kế Bounded Context, Outbox và Saga (Bounded Contexts, Outbox & Sagas)

Quy tắc giao tiếp giữa các Bounded Context: (1) Đồng bộ qua Internal REST (/internal/v1/*) kèm Timeout, Retry có Jitter, Circuit Breaker và Signed Internal Context khi cần khóa/xác thực tức thời (Budget Reserve, Supplier Eligibility, GR Verify); (2) Bất đồng bộ qua Transactional Outbox -> Kafka khi cần phân phối sự kiện đa consumer/replay; (3) Bất đồng bộ qua RabbitMQ cho tác vụ nền (Email, OCR, Webhook Dispatch). Mô hình lớp miền, Outbox và Saga thể hiện trong các sơ đồ sau:

---

<!-- pdf-page: 390 -->
#### [Trang 390 / 687]


![Hình 90. Sơ đồ lớp miền Mua sắm theo Bounded Context (Sourcing Bounded Context Class Diagram) [DIAG-CLS-01]](./assets/DIAG-CLS-01_fig090.jpeg)

**Hình 90. Sơ đồ lớp miền Mua sắm theo Bounded Context (Sourcing Bounded Context Class Diagram) [DIAG-CLS-01]**


![Hình 91. Sơ đồ lớp miền Thực hiện đơn hàng và Tài chính theo Bounded Context (Fulfillment Bounded Contexts) [DIAG-CLS-02]](./assets/DIAG-CLS-02_fig091.jpeg)

**Hình 91. Sơ đồ lớp miền Thực hiện đơn hàng và Tài chính theo Bounded Context (Fulfillment Bounded Contexts) [DIAG-CLS-02]**

---

<!-- pdf-page: 391 -->
#### [Trang 391 / 687]


![Hình 92. Mẫu thiết kế Transactional Outbox và Chống xử lý lặp Consumer (Outbox & Idempotent Consumer Flow) [DIAG-MS-03]](./assets/DIAG-MS-03_fig092.jpeg)

**Hình 92. Mẫu thiết kế Transactional Outbox và Chống xử lý lặp Consumer (Outbox & Idempotent Consumer Flow) [DIAG-MS-03]**


![Hình 93. Luồng Giao dịch Phân tán Saga và Bù trừ SAGA-02: Award -> Budget -> PO (Saga Compensation) [DIAG-MS-04]](./assets/DIAG-MS-04_fig093.jpeg)

**Hình 93. Luồng Giao dịch Phân tán Saga và Bù trừ SAGA-02: Award -> Budget -> PO (Saga Compensation) [DIAG-MS-04]**

**Bảng 377. Danh mục điều phối Saga và Bù trừ giao dịch phân tán (Distributed Saga Catalog)**


| Mã Saga | Quy trình Phân tán | Mẫu Điều phối | Dịch vụ Tham gia | Luồng Thuận & Cơ chế Bù trừ (Forward Flow & Compensation) |
| --- | --- | --- | --- | --- |

---

<!-- pdf-page: 392 -->
#### [Trang 392 / 687]


| Mã Saga | Quy trình Phân tán | Mẫu Điều phối | Dịch vụ Tham gia | Luồng Thuận & Cơ chế Bù trừ (Forward Flow & Compensation) |
| --- | --- | --- | --- | --- |
| SAGA-01 | Đệ trình PR, Phê duyệt & Giữ chỗ/Giải phóng Ngân sách | Hybrid (Sync Reserve + Choreography Compensation) | SVC-03 (Procurement), SVC-07 (Finance), SVC-04 (Approval) | 1. SVC-03 gọi REST nội bộ idempotent tới SVC-07 (API-INT-010 Reserve) khóa dòng budgets giữ chỗ. 2. SVC-03 khởi tạo ApprovalRequest ở SVC-04. 3. Khi SVC-04 phát sự kiện Kafka ApprovalCompleted(APPROVED) -> SVC-03 mở PR sang APPROVED. 4. Bù trừ (Compensation): Nếu Approval trả REJECTED/CHANGES_REQUESTED/WITHDRAWN -> SVC-07 lắng nghe Kafka tự động thực thi RELEASE_RESERVE (idempotent theo pr_id); nếu bước 2 sập sau bước 1 -> Outbox/Job của SVC-03 gọi hoàn trả giữ chỗ. |
| SAGA-02 | Trao thầu Award → Tạo PO → Kiểm soát Trần Hợp đồng & Cam kết Ngân sách | Orchestration Saga (Order Service điều phối qua Outbox & Kafka) | SVC-03 (Procurement), SVC-05 (Order & Contract), SVC-07 (Finance) | 1. SVC-03 chốt Award (SupplierAward) trên DB cục bộ với khóa bi quan và phát SupplierAwarded. 2. SVC-05 nhận yêu cầu tạo PO (hoặc tự tạo theo lệnh người dùng): kiểm tra Hợp đồng khung (BR-023) cục bộ trong db_order, gọi SVC-03 phân bổ award_item_qty qua API-INT-005 (POST /internal/v1/awards/allocate-for-po). 3. Khi Phát hành PO (POIssued), SVC-05 gửi lệnh/sự kiện cam kết ngân sách (COMMIT) sang SVC-07. 4. Bù trừ: Nếu COMMIT ngân sách thất bại (ERR-BUD-001), PO chuyển trạng thái PENDING_BUDGET_EXCEPTION (hoặc hủy nháp) và phát sự kiện hoàn lại po_created_qty trên supplier_award_items. |
| SAGA-03 | Nhận hàng & Kiểm tra chất lượng → Cập nhật tiến độ PO & Đối chiếu 3 bên | Eventual Consistency + Sync Pre-Verify Guard | SVC-06 (Warehouse), SVC-05 (Order), SVC-07 (Finance) | 1. SVC-06 khi tạo/confirm GR kiểm tra projection PO và gọi REST Verify nhanh sang SVC-05 (API-INT-008) đảm bảo không vượt lượng đặt nếu vừa có Revision. 2. SVC-06 phát Kafka GRConfirmed /QualityInspectionCompleted /PurchaseReturnConfirmed. 3. SVC-05 cập nhật lũy kế nhận trên PO; SVC-07 cập nhật gr_accepted_snapshots phục vụ Three-way Matching. |

---

<!-- pdf-page: 393 -->
#### [Trang 393 / 687]


| Mã Saga | Quy trình Phân tán | Mẫu Điều phối | Dịch vụ Tham gia | Luồng Thuận & Cơ chế Bù trừ (Forward Flow & Compensation) |
| --- | --- | --- | --- | --- |
| SAGA-04 | Phê duyệt Hóa đơn → Thanh toán Nhiều đợt & Đối soát Webhook | Local Financial ACID + Eventual Sync | SVC-07 (Finance: Invoice & Payment), SVC-04 (Approval), SVC-02 (Supplier KPI) | 1. Toàn bộ quá trình đối chiếu 3 bên, duyệt hóa đơn, phân bổ thanh toán (PaymentAllocation) và ghi nhận Webhook nằm trọn trong db_finance nên dùng 100% PostgreSQL ACID + Pessimistic Lock (SELECT FOR UPDATE) + Idempotency-Key (không cần Saga ngang khi thanh toán nội bộ!). 2. Riêng bước xin phê duyệt giải ngân qua SVC-04 dùng Approval Request/Completed event; sau khi PaymentSucceeded mới phát Kafka ph.finance.events sang Analytics & Notification. |

## 11.7. Kiến trúc Frontend (Frontend Architecture)

Frontend xây dựng theo Feature-based Architecture trên React 18 + TypeScript + Vite: Tailwind CSS + shadcn/ui, React Router, TanStack Query, React Hook Form + Zod, Recharts. Mọi API gọi thống nhất qua GW-01 API Gateway mang Bearer JWT, X-Correlation-ID và tùy chọn header X-Tenant-Id trên cổng Buyer (bị kiểm tra khớp JWT.tenant_id tại Gateway), kết hợp Refresh Token Rotation.

## 11.8. Kiến trúc API Gateway và Backend Microservices (API Gateway & Backend Architecture)

GW-01 API Gateway (Spring Cloud Gateway) đóng vai trò điểm vào duy nhất ([CONFIRMED]): định tuyến URL /api/v1/* tới 11 Services, xác minh JWT + kiểm tra auth_version trên Redis, áp đặt Rate Limiting, gắn X-Correlation-ID, bóc bỏ header giả từ client và ký Signed Internal Context Token. API Gateway tuyệt đối KHÔNG chứa logic nghiệp vụ mua sắm. Bên dưới Gateway, 10 Backend Services chạy Java 21 + Spring Boot (Spring Web, JPA/Hibernate, Spring Security, Bean Validation, SpringDoc OpenAPI và Flyway migration riêng cho từng DB).

## 11.9. Kiến trúc AI Service (AI Service Architecture)

SVC-11 AI Service (Python 3.11+ / FastAPI / Pydantic v2) chạy độc lập: nhận yêu cầu Chat/Phân tích qua GW-01 hoặc tác vụ OCR nặng qua RabbitMQ q.ai.ocr.commands. AI Service chỉ kết nối trực tiếp CSDL vector riêng db_ai_vector (pgvector lọc cứng theo tenant_id), KHÔNG bao giờ mở kết nối DB sang db_procurement/db_finance/db_order; mọi truy vấn dữ liệu nghiệp vụ bắt buộc gọi đúng 5 Internal Scoped Read-Only Tools dưới đây mang ngữ cảnh đã ký của chính người dùng. AI không bao giờ tự phê duyệt hay giải ngân.

**Bảng 378. Ma trận Công cụ Đọc có Kiểm soát Quyền của Trợ lý AI (Authoritative AI Scoped Tool Matrix)**


| Internal API | Provider | Method & Path | Phạm vi cho phép & Trường bị cấm | Audit Event |
| --- | --- | --- | --- | --- |
| API-INT-006 | SVC-03 (Procurement) | GET /internal/v1/ai-tools/sourcing/search| Đọc PR/RFQ/Catalog theo tenant_id, department_id, data_scope. Cấm đọc báo giá niêm phong của NCC. | AI_TOOL_SOURCING_READ |

---

<!-- pdf-page: 394 -->
#### [Trang 394 / 687]


| Internal API | Provider | Method & Path | Phạm vi cho phép & Trường bị cấm | Audit Event |
| --- | --- | --- | --- | --- |
| API-INT-008 | SVC-05 (Order) | GET /internal/v1/purchase-orders/{poId}/authoritative-snapshot| Đọc thông số PO trong phạm vi Tenant/BuyerSupplier. Cấm ghi/sửa PO. | AI_TOOL_PO_READ |
| API-INT-011 | SVC-08 (Document) | POST /internal/v1/documents/{docId}/internal-access| Kiểm tra DocumentLink + quyền user cấp URL đọc ngắn hạn (<=300s). Cấm truy cập file ngoài Tenant. | AI_TOOL_DOC_ACCESS |
| API-INT-012 | SVC-10 (Analytics) | GET /internal/v1/ai-tools/analytics/spend-summary| Đọc số liệu chi tiêu tổng hợp từ Read Model theo tenant_id & department_scope. Cấm chạm DB giao dịch. | AI_TOOL_ANALYTICS_READ |
| API-INT-013 | SVC-02 (Supplier) | GET /internal/v1/ai-tools/suppliers/profile| Đọc hồ sơ & điểm hiệu suất BuyerSupplier thuộc ctx.tenant_id. Cấm lộ dữ liệu Buyer khác. | AI_TOOL_SUPPLIER_READ |

## 11.10. Kiến trúc Database per Service (Database per Service Architecture)

Hệ thống sử dụng cụm PostgreSQL 16 với mô hình Database per Service ([CONFIRMED]): 11 Logical Databases cô lập hoàn toàn (db_identity_org .. db_ai_vector) cùng tài khoản DB tối thiểu riêng cho từng service (ph_svc01_app..ph_svc11_app) và lược sử Flyway riêng. Tuyệt đối KHÔNG tạo SQL Foreign Key xuyên ranh giới service; liên kết chéo dùng Logical UUID + Read Snapshots (ENT-093..096) cập nhật qua Kafka hoặc Internal REST Verify. Chọn Application-level Transactional Outbox (FOR UPDATE SKIP LOCKED) thay cho Debezium CDC ([CONFIRMED]) để giảm độ phức tạp vận hành ban đầu.

## 11.11. Kiến trúc Cache và Xử lý sự cố Redis (Cache & Failure Fallback Architecture)

Redis 7 không phải nguồn dữ liệu gốc (System of Record), chỉ đảm nhiệm: Cache tenant:status & user:auth_ver, Dashboard Cache, Rate Limiting, tạm khóa Idempotency-Key và Distributed Lock ngắn hạn (không dùng lock Redis thay thế DB transaction/constraints). Quy định hết hạn & phòng lỗi: Cache danh mục/Dashboard dùng TTL đề xuất [PROPOSED] 5–15 phút kết hợp invalidation qua Kafka Event; khi Redis gián đoạn (Failure Handling), Gateway fallback truy vấn thẳng API-INT-003 (db_identity_org) cho dữ liệu auth_version (Fail-safe/Circuit Breaker) và bỏ qua Dashboard cache về DB.

## 11.12. Kiến trúc Thông điệp Kép: RabbitMQ và Apache Kafka KRaft (Dual-Broker Messaging Architecture)

Hệ thống vận hành đồng thời RabbitMQ và Apache Kafka (KRaft Mode - không ZooKeeper) ngay từ giai đoạn đầu ([CONFIRMED]) với ranh giới trách nhiệm nghiêm ngặt: không để lập trình viên tự chọn broker tùy ý và không gửi trùng một sự kiện qua cả hai kênh nếu không có mục đích tách biệt rõ ràng.

---

<!-- pdf-page: 395 -->
#### [Trang 395 / 687]


![Hình 94. Phân tách Kiến trúc Dual Broker: Apache Kafka KRaft vs RabbitMQ (Dual Message Broker Topology) [DIAG-MS-05]](./assets/DIAG-MS-05_fig094.jpeg)

**Hình 94. Phân tách Kiến trúc Dual Broker: Apache Kafka KRaft vs RabbitMQ (Dual Message Broker Topology) [DIAG-MS-05]**

**Bảng 379. Ma trận quyết định lựa chọn Sync REST vs RabbitMQ vs Apache Kafka (Broker Decision Matrix)**


| Loại Luồng / Tác vụ Nghiệp vụ | Kênh Lựa chọn | Lý do Kiến trúc Bắt buộc | Nguyên tắc Không trùng lặp |
| --- | --- | --- | --- |
| Gửi email xác minh tài khoản, quên mật khẩu, lời mời NCC, nhắc hạn | RabbitMQ (q.notifications.email) | Tác vụ nền điểm-tới-điểm (Command Job), cần Worker nhận việc, Manual Ack, Retry/Backoff tới SMTP và DLQ nếu hỏng. | Không dùng Kafka |
| Tạo thông báo In-app cho người dùng cuối | RabbitMQ (q.notifications.inapp) | Command bất đồng bộ gọn nhẹ cần Worker xử lý nhanh theo hàng đợi. | Không cần phát lại (Replay) |
| Yêu cầu chạy OCR hóa đơn PDF /Tạo Vector Embedding AI | RabbitMQ (q.ai.ocr.commands, q.ai.embedding.jobs) | Tác vụ tính toán nặng cần điều phối Worker pool, Backoff & DLQ; kết quả xong mới phát sự kiện lên Kafka. | Kết quả OCR sau khi xong có thể phát Event lên Kafka ph.ai.events |
| Kiểm tra an toàn & quét mã độc file tải lên MinIO | RabbitMQ (q.doc.malware.scan) | Job xử lý từng tệp tin độc lập, cần cô lập lỗi sang DLQ/Quarantine. | Sự kiện version mới dùng Kafka ph.document.events |
| Đẩy Outbound Webhook sang hệ thống ERP/Ngân hàng đối tác | RabbitMQ (q.webhooks.erp.outbound) | Cần hàng đợi retry độc lập cho từng đích HTTP chậm hoặc timeout. | Không dùng Kafka gọi HTTP ngoại vi trực tiếp |
| Xuất báo cáo Excel/PDF/CSV dung lượng lớn | RabbitMQ (q.reports.export) | Job xử lý dài bất đồng bộ theo từng yêu cầu export của người dùng. | Không dùng Kafka |
| Phân phối sự kiện vòng đời (PR/Approval/Award/PO/GR/Invoi ce/Payment) | Apache Kafka (ph.sourcing/approval/order/w arehouse/finance.events) | Cùng một sự kiện phải phân phối song song cho NHIỀU Consumer Groups (Finance, Order, Warehouse, Supplier KPI, Analytics) và cần lưu giữ theo thứ tự. | Không dùng RabbitMQ (tránh trùng lặp hoặc fan-out phức tạp khó Replay) |
| Đồng bộ Read Projection (3-Way Match Snapshots, Dashboard Analytics CQRS) | Apache Kafka (cg-finance-matching, cg-analytics-projections) | Cần khả năng Replay lịch sử Offset để tái tạo hoặc xây dựng bảng tổng hợp phân tích mới bất kỳ lúc nào. | Không dùng RabbitMQ (message mất sau khi Ack) |
| Thu thập Audit Log tập trung xuyên suốt 11 Microservices | Apache Kafka (ph.audit.events) | Luồng sự kiện khối lượng lớn từ nhiều Producer về kho Audit tập trung kèm lưu giữ và đẩy Archive. | Mỗi service giữ local outbox trước khi publish |
| Kiểm tra tức thì trước khi Submit PR / Phát hành PO / Verify Quyền | REST API nội bộ đồng bộ (+ Redis Cache) | Nghiệp vụ cần kết quả Đạt/Không đạt tức thời ngay trên giao diện người dùng (Không lạm dụng Broker cho mọi thao tác). | Tuân thủ Quy tắc 8 (Mục 5.7) |

**Bảng 380. Danh mục Hợp đồng Hàng đợi RabbitMQ (RabbitMQ Exchanges, Queues & DLQ Contracts)**


| Exchange (RabbitMQ) | Queue | Routing Key | Producer -> Consumer | Mục đích & Payload Contract | Retry, DLQ & Idempotency |
| --- | --- | --- | --- | --- | --- |

---

<!-- pdf-page: 396 -->
#### [Trang 396 / 687]


| Exchange (RabbitMQ) | Queue | Routing Key | Producer -> Consumer | Mục đích & Payload Contract | Retry, DLQ & Idempotency |
| --- | --- | --- | --- | --- | --- |
| ex.ph.commands (Direct / Topic Exchange) | q.notifications.email | cmd.notification.email | SVC-01..SVC-08 -> SVC-09 (Notification) | Lệnh gửi email xác minh tài khoản, quên mật khẩu, lời mời NCC, phát hành RFQ/PO, cảnh báo ngân sách/thanh toán. Contract: {messageId, tenantId, templateCode, recipientEmail, variables, correlationId, createdAt} | Manual Ack \| 3 lần Retry (Exponential Backoff 30s/2m/10m) -> q.notifications.dlq \| Idempotent Consumer theo messageId trong processed_events. |
| ex.ph.commands (Direct / Topic Exchange) | q.notifications.inapp | cmd.notification.inapp | SVC-01..SVC-08 -> SVC-09 (Notification) | Lệnh tạo thông báo in-app (chuông thông báo) gắn hành động điều hướng chứng từ. Contract: {messageId, tenantId, recipientUserId, title, body, targetLink, correlationId} | Manual Ack \| 3 lần Retry -> q.notifications.dlq \| Idempotent insert theo messageId. |
| ex.ph.commands (Direct Exchange) | q.ai.ocr.commands | cmd.ai.ocr.extract | SVC-07 (Finance), SVC-08 (Document) -> SVC-11 (AI Service) | Tác vụ nặng chạy OCR trích xuất dữ liệu Hóa đơn PDF / Tài liệu hợp đồng không khóa luồng Web API. Contract: {messageId, tenantId, documentId, documentVersionId, docType, requestedByUserId, correlationId} | Manual Ack \| Timeout worker \| 2 lần Retry -> q.ai.ocr.dlq (Fallback nhập tay) \| Kiểm tra document_version_id hiện hành (CONC-018) + deduplicate messageId. |
| ex.ph.commands (Direct Exchange) | q.ai.embedding.jobs | cmd.ai.embedding.index | SVC-08 (Document), SVC-03 (Procurement) -> SVC-11 (AI Service) | Phân đoạn văn bản & tạo vector pgvector (kèm metadata tenant_id & access_scope) phục vụ tìm kiếm ngữ nghĩa. Contract: {messageId, tenantId, sourceType, sourceId, versionId, signedContextScope, correlationId} | Manual Ack \| 3 lần Retry -> q.ai.embedding.dlq \| Idempotent upsert vector theo (tenant_id, source_id, version_id). |
| ex.ph.commands (Direct Exchange) | q.doc.malware.scan | cmd.doc.security.scan | SVC-08 (Document) -> SVC-08 Worker /Scanner | Kiểm tra an toàn bổ sung & trích xuất checksum tệp mới tải lên MinIO. Contract: {messageId, tenantId, documentId, versionId, objectKey, sha256, correlationId} | Manual Ack \| 3 lần Retry -> q.doc.scan.dlq (Giữ trạng thái QUARANTINE) \| Chuyển trạng thái sang CLEAN/INFECTED idempotent theo version. |
| ex.ph.commands (Direct Exchange) | q.webhooks.erp.outbou nd | cmd.webhook.erp.dispat ch | SVC-05 (Order), SVC-07 (Finance), SVC-06 (Warehouse) -> Integration Outbound Worker (SVC-01/SVC-07) | Đẩy sự kiện Outbound HTTP (PO issued, GR confirmed, Payment succeeded) ký HMAC-SHA256 tới hệ thống ERP đối tác. Contract: {messageId, tenantId, integrationId, eventType, hmacSignature, timestamp, payloadJson, correlationId} | Manual Ack \| Circuit Breaker + 5 lần Exponential Backoff -> q.webhooks.dlq \| Đính kèm externalEventId để ERP đối tác khử trùng. |
| ex.ph.commands (Direct Exchange) | q.reports.export | cmd.analytics.report.exp ort | SVC-10 (Analytics) -> SVC-10 Export Worker | Xuất báo cáo tổng hợp chi tiêu / hiệu suất NCC định dạng Excel/PDF/CSV quy mô lớn bất đồng bộ. Contract: {messageId, tenantId, reportJobId, format, filterCriteria, requestedByUserId, dataScope, correlationId} | Manual Ack \| Timeout 120s [PROPOSED] \| 2 lần Retry -> q.reports.dlq \| Khóa idempotent theo reportJobId. |

---

<!-- pdf-page: 397 -->
#### [Trang 397 / 687]

**Bảng 381. Thiết kế Kafka Topics, Partition Key, Lưu giữ và Consumer Groups (Kafka KRaft Topology)**


| Kafka Topic | Producer Owner | Message Key & Partitions [PROPOSED] | Retention [PROPOSED] | Published Events (v1) | Consumer Groups, Replay & DLT Policy |
| --- | --- | --- | --- | --- | --- |
| ph.identity.events | SVC-01 (Identity-Org) | tenant_id (hoặc user_id) \| 3 [PROPOSED] | 14 ngày [PROPOSED] | TenantStatusChanged, UserRoleRevoked, UserDisabled, DepartmentUpdated (v1) | cg-approval-identity, cg-analytics-projections Replay: Cập nhật/kiểm tra thu hồi quyền assignee, làm mới projection tổ chức; SVC-01 đồng bộ trực tiếp auth_version/tenan t:status vào Redis 7 để GW-01 kiểm tra tức thì (GW-01 không tiêu thụ Kafka). \| Bảo đảm thứ tự theo tenant_id; consumer kiểm tra processed_events -> sai schema/lỗi sau Retry đẩy ph.identity.events .dlt. |
| ph.supplier.events | SVC-02 (Supplier) | supplier_id \| 3 [PROPOSED] | 30 ngày [PROPOSED] | SupplierRegistered, BuyerSupplierStatusChanged (APPROVED/SUSPENDED /BLACKLISTED), SupplierRiskAlertRaised (v1) | cg-procurement-supplier, cg-order-supplier, cg-analytics-projections Replay: Đồng bộ trạng thái khóa/mở NCC sang Procurement & Order, cập nhật bảng xếp hạng rủi ro Analytics. \| Giữ thứ tự chuyển trạng thái theo từng NCC (supplier_id key); consumer kiểm tra event_timestamp/ver sion chống lùi trạng thái + DLT. |
| ph.sourcing.events | SVC-03 (Procurement) | tenant_id \| 6 [PROPOSED] | 30 ngày [PROPOSED] | PRSubmitted, PRApproved, PRRejectedOrWithdrawn , RFQPublished, QuotationSubmitted, SupplierAwarded (v1) | cg-order-sourcing, cg-finance-budget-saga, cg-analytics-projections, cg-notification-events Replay: Kích hoạt Saga giữ chỗ/giải phóng ngân sách (PR/Finance), tạo PO từ Award (Order), cập nhật Analytics & Thông báo. \| Thứ tự bảo toàn theo tenant_id; hỗ trợ Event Replay về earliest để dựng lại Read Model; lỗi xử lý sang ph.sourcing.events .dlt. |

---

<!-- pdf-page: 398 -->
#### [Trang 398 / 687]


| Kafka Topic | Producer Owner | Message Key & Partitions [PROPOSED] | Retention [PROPOSED] | Published Events (v1) | Consumer Groups, Replay & DLT Policy |
| --- | --- | --- | --- | --- | --- |
| ph.approval.events | SVC-04 (Approval) | tenant_id \| 6 [PROPOSED] | 30 ngày [PROPOSED] | ApprovalRequestCreated , ApprovalStepCompleted, ApprovalCompleted (APPROVED/REJECTED/C HANGES_REQUESTED/W ITHDRAWN) (v1) | cg-procurement-saga, cg-order-approval, cg-finance-approval, cg-analytics-projections, cg-notification-events Replay: Phân phối quyết định phê duyệt tới đúng service sở hữu chứng từ (PR, Plan, Award, PO, Contract, Invoice, Payment) và bù trừ ngân sách nếu Reject. \| Outbox Publisher bảo đảm phát event sau commit; Consumer kiểm tra correlationId + processed_events chống duyệt lại; DLT khi quá retry. |
| ph.order.events | SVC-05 (Order & Contract) | tenant_id \| 6 [PROPOSED] | 90 ngày [PROPOSED] | ContractActivated, ContractTerminated, POIssued, PORevised, POAcknowledged, POCancelled (v1) | cg-warehouse-po, cg-finance-matching, cg-procurement-alloc, cg-supplier-kpi, cg-analytics-projections Replay: Cập nhật po_receiving_snapshots tại Warehouse, po_match_snapshots tại Finance 3-Way Match, cập nhật po_created_qty ở PR/Award và KPI NCC. \| Bắt buộc giữ thứ tự revision_number theo từng PO; Consumer check event.revision >= current_snapshot.r evision; DLT nếu lỗi định dạng. |
| ph.warehouse.events | SVC-06 (Warehouse) | tenant_id \| 6 [PROPOSED] | 90 ngày [PROPOSED] | GRConfirmed, QualityInspectionCompleted, PurchaseReturnConfirm ed (v1) | cg-finance-matching, cg-order-fulfillment, cg-supplier-kpi, cg-analytics-projections Replay: Đồng bộ gr_accepted_snapshots sang Finance cho 3-Way Match, cập nhật tiến độ đã nhận trên PO và điểm OTD/Defect tại Supplier Service. \| Key thống nhất theo tenant_id (đồng bộ phân vùng với ph.order.events & ph.finance.events); Idempotent accumulation theo (gr_id, version); DLT sau retry. |

---

<!-- pdf-page: 399 -->
#### [Trang 399 / 687]


| Kafka Topic | Producer Owner | Message Key & Partitions [PROPOSED] | Retention [PROPOSED] | Published Events (v1) | Consumer Groups, Replay & DLT Policy |
| --- | --- | --- | --- | --- | --- |
| ph.finance.events | SVC-07 (Finance) | tenant_id \| 6 [PROPOSED] | 365 ngày [PROPOSED] + Cold Archive | BudgetReserved, BudgetCommitted, BudgetReleased, InvoiceMatched, InvoiceApproved, PaymentSucceeded, PaymentFailed (v1) | cg-analytics-projections, cg-supplier-kpi, cg-notification-events Replay: Cập nhật báo cáo dòng tiền/ngân sách Analytics, lịch sử thanh toán trên Dashboard và thông báo tranh chấp/chi trả. \| Không dùng Kafka làm sổ cái chính (nguồn thật là db_finance); Replay hỗ trợ tái dựng báo cáo tài chính. |
| ph.document.events | SVC-08 (Document) | tenant_id \| 3 [PROPOSED] | 30 ngày [PROPOSED] | DocumentUploaded, DocumentScanComplete d, DocumentVersionSuperseded (v1) | cg-ai-doc-sync, cg-analytics-projections Replay: Thông báo tới AI Service đánh dấu SUPERSEDED các bản trích xuất OCR/Embedding cũ khi người dùng tải phiên bản tài liệu mới (CONC-018). \| Idempotent check document_version_id; DLT nếu worker đồng bộ AI lỗi. |
| ph.ai.events | SVC-11 (AI Service) | tenant_id \| 3 [PROPOSED] | 30 ngày [PROPOSED] | OCRExtractionComplete d, AIAnomalyDetected, AIModelUsageRecorded (v1) | cg-finance-ocr-draft, cg-central-audit, cg-analytics-projections Replay: Đưa dữ liệu bóc tách OCR vào bản nháp hóa đơn chờ Kế toán xác nhận, ghi nhận lượng token sử dụng theo gói Tenant. \| Chỉ cập nhật vào Draft nếu chưa được user khóa/xác nhận tay; DLT + Fallback thủ công nếu payload lỗi. |
| ph.audit.events | SVC-01..SVC-11 (Tất cả) | tenant_id \| 6 [PROPOSED] | 180 ngày [PROPOSED] + MinIO Cold Archive | AuditEventRecorded (Security, RBAC, Business Mutation, Document Access, AI Boundary Violation) (v1) | cg-central-audit (SVC-01) Replay: Tập hợp nhật ký kiểm toán bất biến từ toàn bộ 11 Microservices về bảng phân vùng audit_logs tập trung để Platform/Company Admin tra cứu. \| Mỗi service lưu bản Outbox cục bộ trước khi đẩy Kafka -> bảo đảm zero loss khi mạng chậm; Consumer chèn idempotent theo eventId. |

Quy tắc quản trị Kafka, DLQ/DLT & Replay Vận hành: mọi thông điệp Kafka đi qua JSON Event Envelope có trường schemaVersion tương thích ngược (Forward/Backward compatible). Offset được quản lý thủ công (enable-auto-commit=false) chỉ commit sau khi processed_events + nghiệp vụ đã ghi vào DB Consumer; hỗ trợ Reset Offset để Event Replay tái tạo Read Projections khi cần, kèm giám sát Consumer Lag theo thời gian thực và đẩy Dead Letter Topic (*.dlt) khi event lỗi cấu trúc. Quy trình vận hành DLQ/DLT (Operational Replay Governance): (1) Mọi thông điệp vào *.dlq/*.dlt bị cách ly (quarantine) thuộc quyền sở hữu của đội vận hành Service đích; (2) Việc phát lại (Replay) bắt buộc có phê duyệt của Tech Lead/Admin, chạy dry-run kiểm tra tác động Tenant và xác minh processed_events đảm bảo idempotency, đồng thời ghi Audit Log thao tác Replay.

---

<!-- pdf-page: 400 -->
#### [Trang 400 / 687]

## 11.13. Kiến trúc File Storage (File Storage Architecture)

Toàn bộ tệp vật lý lưu trên cụm MinIO (S3-compatible Object Storage) tại các bucket riêng tư (Private Access Only). Cấu trúc khóa đối tượng phân tách theo ranh giới sở hữu:

tenants/{tenant_id}/{doc_type}/{yyyy}/{mm}/{doc_id}_v{ver}_{sanitized_name} hoặc suppliers/{supplier_id}/kyb/{doc_id}_v{ver}. Trình duyệt người dùng không bao giờ kết nối trực tiếp bằng khóa S3 cố định mà tải trực tiếp từ MinIO thông qua Pre-signed URL do Backend phát hành có thời hạn ngắn (<= 300 giây) sau khi đã kiểm tra quyền.

## 11.14. Tích hợp hệ thống ngoài (External System Integration)

Hệ thống cung cấp khung tích hợp chuẩn cho hai chiều: (1) Outbound Webhooks thông báo cho hệ thống ERP/Kế toán của Buyer khi PO phát hành (po.issued), Hóa đơn duyệt (invoice.approved) hoặc Thanh toán thành công (payment.succeeded), ký HMAC-SHA256; (2) Inbound Webhooks tiếp nhận kết quả giao dịch từ Cổng thanh toán / Ngân hàng (/api/v1/webhooks/payments/{providerCode}) có xác thực HMAC, chống replay và bảng webhook_events chống trùng.

## 11.15. Tích hợp dịch vụ thông báo (Notification Integration)

Tách biệt hoàn toàn giao diện gửi thư (NotificationPort) với hạ tầng gửi thực tế qua Spring Mail (SMTP/TLS) hoặc nhà cung cấp Email API (Adapter). Mọi nội dung thông báo kết xuất từ NotificationTemplate (hỗ trợ tùy biến theo Tenant) và đồng bộ hai kênh: In-app (lưu notifications) và Email qua RabbitMQ.

## 11.16. Tích hợp AI Provider (AI Provider Integration)

AI Service thiết kế lớp trừu tượng LLMProviderAdapter và OCRProviderAdapter cho phép cấu hình chuyển đổi nhà cung cấp mô hình AI qua biến môi trường/cấu hình nền tảng mà không sửa logic nghiệp vụ. Mọi cuộc gọi nhà cung cấp LLM áp dụng timeout nghiêm ngặt, circuit breaker và ghi nhận số token/độ trễ/trạng thái vào ai_model_usages.

## 11.17. Quản lý lỗi (Error Handling)

Áp dụng @RestControllerAdvice tập trung trên Backend và Exception Handler thống nhất trên FastAPI để chuyển đổi mọi lỗi thành chuẩn RFC 7807 / Envelope chuẩn gồm timestamp, status, errorCode (ERR-*), message (tiếng Việt rõ ràng), fieldErrors (nếu lỗi validation) và correlationId. Tuyệt đối không lộ stacktrace ra ngoài.

## 11.18. Logging và Monitoring (Logging and Monitoring)

Hệ thống quan sát (Observability) hợp nhất 3 trụ cột xuyên suốt API Gateway và 11 Microservices: (1) Structured JSON Logs qua Loki mang service_name, correlation_id, tenant_id, user_id (đã che ẩn dữ liệu nhạy cảm); (2) Time-series Metrics qua Prometheus và bảng điều khiển Grafana (Gateway/Service p95 latency, JVM heap, DB pool per service, Apache Kafka Consumer Lag, Outbox pending count, RabbitMQ queue/DLQ depth, AI token consumption); (3) Distributed Tracing đầu cuối React -> Nginx -> Gateway -> Java Microservices -> Kafka/RabbitMQ -> Python FastAPI bằng OpenTelemetry (X-Correlation-ID).

## 11.19. Triển khai hệ thống (Deployment Architecture)

Mọi thành phần đóng gói thành Docker images riêng, điều phối qua Docker Compose (chủ dự án thống nhất chưa bắt buộc Kubernetes ở giai đoạn đầu [CONFIRMED]). Kiến trúc Docker phân tách 3 mạng (dmz_public_net, app_internal_net, data_net internal: true) nhằm cô lập tuyệt đối PostgreSQL Cluster, Kafka KRaft, RabbitMQ, Redis và MinIO. Ghi chú [OPEN]: thông số cấu hình phần cứng Ubuntu VPS

---

<!-- pdf-page: 401 -->
#### [Trang 401 / 687]

(vCPU/RAM/Swap) và tinh chỉnh JVM Virtual Threads cho giai đoạn Production ban đầu được đánh dấu mở để nghiên cứu và benchmark riêng theo tải thực tế.


![Hình 95. Sơ đồ triển khai hạ tầng Microservices (Microservices Deployment Architecture Diagram) [DIAG-ARC-04]](./assets/DIAG-ARC-04_fig095.jpeg)

**Hình 95. Sơ đồ triển khai hạ tầng Microservices (Microservices Deployment Architecture Diagram) [DIAG-ARC-04]**

## 11.20. Mở rộng và phục hồi (Scalability and Resilience)

- Horizontal Scaling Độc lập từng Service: Nhờ Stateless Design và Database per Service, có thể mở rộng riêng SVC-03 vào kỳ cao điểm đấu thầu RFQ hoặc riêng SVC-11 AI khi lượng OCR tăng mà không cần nhân bản toàn hệ thống.

- Resilience Patterns & Graceful Shutdown: Áp dụng Timeout, Retry Exponental Backoff + Jitter, Circuit Breaker cho Internal REST & AI/Payment Gateway; Graceful Shutdown (30s) bảo toàn Consumer Kafka và transaction trước khi tắt container.

- Degraded Mode An toàn: Khi dịch vụ AI/OCR (SVC-11) hoặc thông báo ngoài gián đoạn, quy trình lõi mua sắm trên SVC-03/04/05/06/07 vẫn vận hành 100% nhờ phân tách dịch vụ và Outbox/DLQ.

---
