# Chương 2. Mô tả tổng quan hệ thống (Overall System Description)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `62` – `70`

---

<!-- pdf-page: 62 -->
#### [Trang 62 / 687]

# CHƯƠNG 2. MÔ TẢ TỔNG QUAN HỆ THỐNG (OVERALL SYSTEM DESCRIPTION)

## 2.1. Bối cảnh sản phẩm (Product Background)

Khác với Chương 1 vốn phân tích nguồn gốc hình thành và lý do doanh nghiệp cần đầu tư dự án, Chương 2 tập trung vào góc nhìn vận hành sản phẩm: Procurement Hub là một nền tảng phần mềm SaaS độc lập được thiết kế để trở thành trung tâm điều phối toàn bộ giao dịch mua sắm giữa các doanh nghiệp thuê bao (Buyer Organization) và mạng lưới nhà cung cấp (Supplier), dưới sự quản trị vận hành tổng thể của Platform Admin.

Sản phẩm hoạt động thông qua ba cổng tương tác tách biệt về ngữ cảnh bảo mật trên cùng một nền tảng: (1) Buyer Portal & Employee Workspace phục vụ nhân viên và quản lý nội bộ doanh nghiệp mua hàng; (2) Supplier Portal phục vụ nhà cung cấp tự đăng ký hoặc được mời tương tác với từng Buyer; và (3) Platform Admin Console phục vụ đội ngũ vận hành nền tảng quản trị Tenant, gói dịch vụ và tài nguyên.

## 2.2. Vị trí của sản phẩm (Product Perspective)

Trong kiến trúc công nghệ thông tin của một doanh nghiệp thuê bao, Procurement Hub đóng vai trò là hệ thống chuyên sâu quản trị vòng đời mua sắm (Source-to-Pay / Procure-to-Pay), nằm ở vị trí trung tâm kết nối nhu cầu nội bộ với thị trường cung ứng bên ngoài và các hệ thống tài chính/hạ tầng liên quan.


![Hình 1. Sơ đồ ngữ cảnh hệ thống Procurement Hub (System Context Diagram) [DIAG-ARC-01]](./assets/DIAG-ARC-01_fig001.jpeg)

**Hình 1. Sơ đồ ngữ cảnh hệ thống Procurement Hub (System Context Diagram) [DIAG-ARC-01]**

- Trách nhiệm của Procurement Hub: Kiểm soát toàn bộ luồng PR, ngân sách mua sắm, phê duyệt, tìm nguồn RFQ, báo giá, đánh giá trao thầu, hợp đồng mua sắm, PO, nhận hàng/QC, đối chiếu 3 bên hóa đơn và ghi nhận thanh toán.

- Giao tiếp hệ thống bên ngoài: Kết nối máy chủ Email (SMTP/API) để gửi thông báo và lời mời; kết nối Cổng thanh toán/Ngân hàng doanh nghiệp để thực thi và đối soát Webhook thanh toán; cung cấp Webhook/Integration API để đồng bộ chứng từ PO/Hóa đơn sang hệ thống ERP/Kế toán tổng hợp của Buyer (nếu doanh nghiệp cấu hình); và kết nối dịch vụ LLM/OCR phục vụ Trợ lý AI.

## 2.3. Kiến trúc tổng quan (Architecture Overview)

Ở mức độ tổng quan, hệ thống áp dụng kiến trúc Microservices ngay từ giai đoạn thiết kế ban đầu, phân tách rành mạch giữa biên mạng (Nginx + API Gateway), 11 dịch vụ nghiệp vụ độc lập (10 dịch vụ Java 21 Spring Boot và 1 dịch vụ AI Python FastAPI), hệ lưu trữ Database per Service (PostgreSQL) và hạ tầng thông điệp kép RabbitMQ + Apache Kafka (chi tiết kỹ thuật tại Chương 11):

---

<!-- pdf-page: 63 -->
#### [Trang 63 / 687]


![Hình 2. Sơ đồ kiến trúc tổng thể hệ thống Microservices (Microservices System Container Architecture Diagram) [DIAG-ARC-02]](./assets/DIAG-ARC-02_fig002.jpeg)

**Hình 2. Sơ đồ kiến trúc tổng thể hệ thống Microservices (Microservices System Container Architecture Diagram) [DIAG-ARC-02]**

- Frontend (React + TypeScript + Vite + Tailwind CSS + shadcn/ui): Ứng dụng SPA tổ chức theo Feature-based Architecture, dùng TanStack Query quản lý state/cache API, React Hook Form + Zod kiểm tra đầu vào và Recharts trực quan hóa dữ liệu.

- API Gateway – GW-01 (Spring Cloud Gateway trên Nginx Edge): Điểm truy cập thống nhất thực hiện xác minh JWT, kiểm tra auth_version trên Redis, Rate Limiting, chuẩn hóa Version API và ký chuyển tiếp Internal Context Token xuống các dịch vụ.

- 10 Domain & Supporting Microservices (Java 21 + Spring Boot + Clean Architecture): Bao gồm SVC-01 (Identity-Org-Audit), SVC-02 (Supplier & Performance), SVC-03 (Procurement & Sourcing), SVC-04 (Approval Engine), SVC-05 (Order & Contract), SVC-06 (Warehouse & QC), SVC-07 (Finance), SVC-08 (Document), SVC-09 (Notification) và SVC-10 (Analytics).

- AI Service – SVC-11 (Python + FastAPI + Pydantic): Dịch vụ độc lập xử lý OCR, nhúng vector (pgvector), tóm tắt tài liệu và gọi công cụ phân tích; mọi truy xuất dữ liệu nghiệp vụ đi qua đúng 5 Internal Scoped Read-Only Tools (API-INT-006/008/011/012/013).

- Database per Service (PostgreSQL 16 + pgvector): Mỗi Microservice sở hữu một Logical Database riêng (db_identity_org, db_supplier, ..., db_ai_vector) với user DB tối thiểu riêng, tuyệt đối không tạo Foreign Key hay truy vấn trực tiếp xuyên service.

- Cache (Redis 7): Lưu trạng thái Tenant active, auth_version vô hiệu hóa phiên tức thì, Dashboard Cache, Distributed Lock giới hạn và Rate Limiting; có chiến lược Fallback về PostgreSQL khi Redis gián đoạn.

- Apache Kafka (KRaft Mode): Trục truyền phát sự kiện miền (ph.*.events), hỗ trợ nhiều Consumer Group, Event Replay, CQRS Read Projections, đường ống Analytics và Centralized Audit (ph.audit.events) thông qua Transactional Outbox.

- RabbitMQ Broker: Hàng đợi xử lý tác vụ nền (Background Jobs), gửi Email/SMS/Push/Webhook, yêu cầu xử lý OCR tài liệu (q.ocr.extract), với cơ chế Ack/Retry Backoff và Dead Letter Queue (DLQ).

- File Storage (MinIO S3): Kho lưu trữ đối tượng chuẩn S3 phục vụ SVC-08 Document Service, phân tách tiền tố Tenant/Supplier và cấp phát truy cập qua Pre-signed URL ngắn hạn.

---

<!-- pdf-page: 64 -->
#### [Trang 64 / 687]

## 2.4. Môi trường hoạt động (Operating Environment)

**Bảng 7. Môi trường vận hành hệ thống Procurement Hub (Operating Environment)**


| Thành phần môi trường | Đặc tả môi trường hoạt động chuẩn (Target Environment) |
| --- | --- |
| Trình duyệt Web (Web Browser) | Google Chrome, Microsoft Edge, Mozilla Firefox, Apple Safari (2 phiên bản chính gần nhất) hỗ trợ ES2022, TLS 1.2/1.3 và Cookies HttpOnly. |
| Thiết bị người dùng (Client Devices) | Máy tính để bàn/laptop (tối thiểu 1280×720 trở lên) cho thao tác nghiệp vụ đầy đủ; máy tính bảng và điện thoại thông minh (>= 375px) cho thao tác xem và phê duyệt nhanh. |
| API Gateway & Microservices Java | Linux Container chạy Java 21 LTS (JVM), Spring Boot 3.x, Spring Cloud Gateway, Spring Security, JPA/Hibernate và Flyway migration riêng cho từng service DB. |
| Môi trường AI Service Runtime | Linux Container chạy Python 3.11+, FastAPI, Uvicorn/Gunicorn workers, Pydantic v2 và thư viện OCR/LLM SDK. |
| Cơ sở dữ liệu & Truyền thông điệp | PostgreSQL 16+ Cluster phân tách 11 Logical Databases + pgvector; Redis 7+; Apache Kafka (KRaft Mode - không ZooKeeper); RabbitMQ 3.13+ (Quorum Queues & DLQ); MinIO S3-compatible server. |
| Môi trường triển khai (Cloud/VPS) | Triển khai đóng gói bằng Docker và Docker Compose đặt sau Nginx Reverse Proxy. Trạng thái thông số phần cứng VPS Production ban đầu (CPU/RAM/tách node) được ghi nhận là [OPEN] (Nghiên cứu và benchmark bổ sung ở pha hạ tầng). |
| Yêu cầu mạng & Bảo mật truyền tải | Bắt buộc HTTPS/TLS 1.3 ở biên Nginx; API Gateway định tuyến trên app_internal_net; PostgreSQL, Redis, RabbitMQ, Kafka và MinIO nằm trong data_net (internal: true), cô lập hoàn toàn khỏi Internet. |

## 2.5. Các nhóm chức năng (Product Functions)

Procurement Hub phân rã năng lực nghiệp vụ thành 23 module chuyên biệt như tổng hợp dưới đây:

**Bảng 8. Tổng hợp 23 nhóm chức năng của sản phẩm (Product Functions across 23 Modules)**


| Mã | Tiền tố | Tên Module (Tiếng Việt / English) | Mô tả chức năng nghiệp vụ cốt lõi |
| --- | --- | --- | --- |
| MOD-01 | FR-AUTH | Quản lý xác thực và phân quyền (Authentication and Authorization) | Quản lý đăng ký, đăng nhập, xác thực email, bắt buộc MFA (MUST) cho Platform Admin, quản lý phiên JWT/Refresh Token, vai trò RBAC, phân quyền theo phạm vi dữ liệu và cách ly truy cập theo Tenant. |
| MOD-02 | FR-PLAT | Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management) | Quản lý vòng đời Tenant (đăng ký, kích hoạt, tạm ngừng, hủy), gói dịch vụ (Subscription Plan), hạn mức sử dụng (Quota) và cấu hình nền tảng toàn cục. |
| MOD-03 | FR-ORG | Quản lý tổ chức doanh nghiệp (Organization Management) | Quản lý hồ sơ doanh nghiệp mua hàng (Company), chi nhánh, phòng ban, chức danh, nhân viên, sơ đồ cơ cấu tổ chức và gán nhân sự vào phòng ban phục vụ mua sắm. |

---

<!-- pdf-page: 65 -->
#### [Trang 65 / 687]


| Mã | Tiền tố | Tên Module (Tiếng Việt / English) | Mô tả chức năng nghiệp vụ cốt lõi |
| --- | --- | --- | --- |
| MOD-04 | FR-BUD | Quản lý ngân sách (Budget Management) | Quản lý kỳ ngân sách, phân bổ ngân sách theo phòng ban và danh mục, kiểm tra hạn mức tự động trước cam kết chi, giữ chỗ (Reserve), cam kết (Commit), giải phóng và chống vượt ngân sách đồng thời. |
| MOD-05 | FR-SUP | Quản lý nhà cung cấp (Supplier Management) | Quản lý nhà cung cấp tự đăng ký và được mời qua token, hồ sơ pháp lý, xác minh KYB, quan hệ độc lập BuyerSupplier theo từng Buyer, phê duyệt/tạm ngừng và lịch sử giao dịch. |
| MOD-06 | FR-CAT | Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog) | Quản lý danh mục sản phẩm/dịch vụ chuẩn dùng chung và nội bộ Tenant, đơn vị tính, thuộc tính kỹ thuật, mã SKU và liên kết sản phẩm với nhà cung cấp. |
| MOD-07 | FR-PR | Quản lý yêu cầu mua hàng (Purchase Requisition Management) | Khởi tạo, chỉnh sửa, sao chép, đính kèm tài liệu, kiểm tra ngân sách, gửi phê duyệt, theo dõi trạng thái và tách một PR thành nhiều nhu cầu mua sắm / RFQ /PO. |
| MOD-08 | FR-PLAN | Quản lý kế hoạch mua sắm (Purchase Planning) | Lập kế hoạch mua sắm định kỳ, gom nhóm nhu cầu từ nhiều PR đã duyệt, dự kiến ngân sách, lập lịch tìm nguồn cung và theo dõi tiến độ thực hiện kế hoạch. |
| MOD-09 | FR-APR | Quản lý quy trình phê duyệt (Approval Workflow Management) | Động cơ phê duyệt đa cấp có phiên bản (workflow versioning), điều kiện rẽ nhánh, phê duyệt tuần tự/song song (ALL/ANY), ủy quyền, thay thế, thu hồi, yêu cầu chỉnh sửa và chống tự phê duyệt. |
| MOD-10 | FR-RFQ | Quản lý yêu cầu báo giá (RFQ Management) | Tạo và phát hành RFQ cho nhiều nhà cung cấp hợp lệ từ PR/Plan, quản lý phiên bản phụ lục, gia hạn/đóng/hủy RFQ và trao đổi làm rõ yêu cầu kỹ thuật (Clarification). |
| MOD-11 | FR-QUO | Quản lý báo giá (Quotation Management) | Cổng nhà cung cấp tiếp nhận RFQ, lập báo giá đầy đủ hoặc một phần theo quy định, quản lý đơn giá/thuế/chiết khấu/giao hàng/thanh toán, đa phiên bản trước hạn và rút báo giá có điều kiện. |
| MOD-12 | FR-EVAL | Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection) | So sánh ma trận báo giá theo tiêu chí có trọng số (giá, chất lượng, tiến độ, điều khoản thanh toán, lịch sử), chấm điểm, chia khối lượng cho nhiều nhà cung cấp (Split Award) và phê duyệt trao thầu. |

---

<!-- pdf-page: 66 -->
#### [Trang 66 / 687]


| Mã | Tiền tố | Tên Module (Tiếng Việt / English) | Mô tả chức năng nghiệp vụ cốt lõi |
| --- | --- | --- | --- |
| MOD-13 | FR-PO | Quản lý đơn đặt hàng (Purchase Order Management) | Tạo PO từ kết quả trao thầu hoặc mua sắm trực tiếp/khẩn cấp hợp lệ, quản lý dòng PO, phát hành cho Supplier xác nhận, quản lý phiên bản chỉnh sửa (Revision) và theo dõi tiến độ giao nhận. |
| MOD-14 | FR-CON | Quản lý hợp đồng (Contract Management) | Khởi tạo và quản lý hợp đồng khung/hợp đồng mua sắm trước hoặc sau PO, kiểm soát giá trị trần, thời hạn hiệu lực, điều khoản, phiên bản, gia hạn, chấm dứt và cảnh báo hết hạn. |
| MOD-15 | FR-GR | Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection) | Ghi nhận phiếu nhập/nhận hàng từng phần hoặc nhiều đợt theo PO, kiểm tra chất lượng (QC), ghi nhận hàng lỗi/từ chối, chống nhận vượt số lượng đặt và lập phiếu trả hàng (Purchase Return). |
| MOD-16 | FR-INV | Quản lý hóa đơn (Invoice Management) | Tiếp nhận hóa đơn từ Supplier hoặc Buyer, hỗ trợ OCR trích xuất dữ liệu, kiểm tra trùng hóa đơn, thực hiện đối chiếu ba bên (PO – Goods Receipt – Invoice), xử lý sai lệch và phê duyệt hóa đơn. |
| MOD-17 | FR-PAY | Quản lý thanh toán (Payment Management) | Tạo yêu cầu thanh toán từ hóa đơn đã duyệt, kiểm tra chứng từ, phê duyệt chi, thanh toán một phần hoặc nhiều đợt, phân bổ thanh toán, chống thanh toán trùng qua Idempotency và đối soát giao dịch. |
| MOD-18 | FR-DOC | Quản lý tài liệu mua sắm (Procurement Document Management) | Lưu trữ tập trung tài liệu mua sắm trên MinIO, kiểm tra định dạng/dung lượng/mã độc, quản lý phiên bản, liên kết đa nghiệp vụ, phân quyền tải xuống theo Tenant/Supplier và ghi nhật ký truy cập. |
| MOD-19 | FR-NOTI | Quản lý thông báo (Notification Management) | Gửi thông báo trong ứng dụng (In-app) và Email qua hàng đợi bất đồng bộ RabbitMQ cho toàn bộ sự kiện phê duyệt, RFQ, báo giá, PO, nhận hàng, hóa đơn, thanh toán và nhắc hạn. |
| MOD-20 | FR-PERF | Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management) | Tổng hợp tự động tỷ lệ giao đúng hạn (OTD), tỷ lệ lỗi chất lượng, thời gian phản hồi, lịch sử tranh chấp, chấm điểm định kỳ, phân tích và cảnh báo rủi ro nhà cung cấp. |
| MOD-21 | FR-ANA | Quản lý bảng điều khiển và phân tích (Dashboard and Analytics) | Cung cấp bảng điều khiển theo vai trò, thống kê tổng giá trị mua sắm, tiến độ PR/RFQ/PO/Hóa đơn/Thanh toán, mức tiêu thụ ngân sách, hiệu suất nhà cung cấp và xuất báo cáo Excel/PDF/CSV. |

---

<!-- pdf-page: 67 -->
#### [Trang 67 / 687]


| Mã | Tiền tố | Tên Module (Tiếng Việt / English) | Mô tả chức năng nghiệp vụ cốt lõi |
| --- | --- | --- | --- |
| MOD-22 | FR-AI | Trợ lý mua sắm AI (AI Procurement Assistant) | Trợ lý AI qua Python/FastAPI hỗ trợ hỏi đáp ngôn ngữ tự nhiên có kiểm soát quyền, tóm tắt PR/Hợp đồng, hỗ trợ soạn PR/RFQ, so sánh báo giá, phân tích lịch sử giá/rủi ro, OCR tài liệu và phát hiện bất thường; tuyệt đối không tự phê duyệt hay giải ngân. |
| MOD-23 | FR-AUD | Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management) | Quản trị cấu hình hệ thống, danh mục chuẩn, giám sát lỗi và tác vụ nền, lưu trữ bất biến Audit Log, theo dõi AI Usage/Quota và cấu hình tích hợp/Webhook. |

## 2.6. Đặc điểm tác nhân (User Characteristics)

**Bảng 9. Đặc điểm các nhóm người dùng và tác nhân hệ thống (User & Actor Characteristics)**


| Mã | Tên tác nhân | Phạm vi dữ liệu | Đặc điểm, mục tiêu và nhu cầu sử dụng |
| --- | --- | --- | --- |
| ACT-01 | Quản trị viên nền tảng (Platform Admin) | System Scope | Người vận hành cấp nền tảng SaaS (BẮT BUỘC xác thực đa yếu tố MFA/TOTP khi đăng nhập), quản lý Tenant, gói cước, cấu hình hệ thống toàn cục, giám sát an toàn và mức sử dụng tài nguyên/AI (không truy cập trái phép dữ liệu giao dịch kinh doanh nội bộ của từng Tenant trừ tác vụ hỗ trợ có kiểm toán). |
| ACT-02 | Tổ chức mua hàng (Buyer Organization) | Tenant Scope | Tổ chức doanh nghiệp thuê bao sử dụng Procurement Hub để quản lý toàn bộ vòng đời mua sắm, nhân sự, ngân sách, nhà cung cấp, đơn hàng và thanh toán trong vùng dữ liệu cách ly riêng. |
| ACT-03 | Quản trị viên doanh nghiệp (Company Admin) | Tenant Scope | Quản trị viên cao nhất trong một Buyer Organization, chịu trách nhiệm cấu hình hồ sơ doanh nghiệp, phòng ban, người dùng, vai trò RBAC, danh mục nội bộ, quy trình phê duyệt và tích hợp. |
| ACT-04 | Nhân viên yêu cầu mua hàng (Requester) | Own Data / Department Scope | Nhân viên thuộc các phòng ban khởi tạo Yêu cầu mua hàng (PR), đính kèm tài liệu nhu cầu, theo dõi tiến trình phê duyệt và xác nhận tiếp nhận nhu cầu. |
| ACT-05 | Trưởng phòng ban (Department Manager) | Department Scope | Người phụ trách phòng ban chuyên môn, xem xét tính hợp lý của PR phát sinh trong phòng ban, theo dõi ngân sách phòng ban và phê duyệt cấp 1 theo phân cấp. |

---

<!-- pdf-page: 68 -->
#### [Trang 68 / 687]


| Mã | Tên tác nhân | Phạm vi dữ liệu | Đặc điểm, mục tiêu và nhu cầu sử dụng |
| --- | --- | --- | --- |
| ACT-06 | Nhân viên mua sắm (Procurement Officer) | Tenant Scope (Assigned Categories/PRs) | Chuyên viên mua sắm trực tiếp xử lý PR đã duyệt, tìm nguồn cung, lập kế hoạch mua sắm, phát hành RFQ, điều phối làm rõ với nhà cung cấp, đánh giá báo giá và lập PO/Hợp đồng. |
| ACT-07 | Quản lý mua sắm (Procurement Manager) | Tenant Scope | Người điều hành bộ phận mua sắm, phê duyệt kế hoạch mua sắm, rà soát và phê duyệt kết quả lựa chọn nhà cung cấp, phê duyệt PO/Hợp đồng theo hạn mức, phê duyệt/tạm ngừng BuyerSupplier và theo dõi KPI nhà cung cấp. |
| ACT-08 | Người phê duyệt (Approver) | Transaction / Department /Tenant Scope | Vai trò tổng quát đại diện cho bất kỳ cá nhân nào được giao nhiệm vụ duyệt tại một bước của Approval Workflow (Trưởng phòng, Quản lý mua sắm, Giám đốc tài chính, Ban lãnh đạo hoặc người được ủy quyền hợp lệ). |
| ACT-09 | Nhân viên tài chính (Finance Officer) | Tenant Scope | Nhân sự phụ trách ngân sách, kiểm tra tính hợp lệ của hóa đơn, xử lý sai lệch đối chiếu ba bên (Three-way Matching), phê duyệt hóa đơn, lập và thực hiện yêu cầu thanh toán, đối soát chi. |
| ACT-10 | Nhân viên kho (Warehouse Staff) | Tenant / Branch Scope | Nhân sự tiếp nhận hàng hóa/dịch vụ thực tế theo PO, lập Phiếu nhận hàng (Goods Receipt), thực hiện hoặc ghi nhận Kiểm tra chất lượng (Quality Inspection) và tạo Phiếu trả hàng (Purchase Return). |
| ACT-11 | Nhà cung cấp (Supplier) | Supplier & BuyerSupplier Scope | Doanh nghiệp hoặc cá nhân cung ứng hàng hóa/dịch vụ tham gia hệ thống qua tự đăng ký hoặc lời mời, quản lý hồ sơ năng lực, tiếp nhận RFQ, nộp báo giá, xác nhận PO, ký hợp đồng, gửi hóa đơn và theo dõi thanh toán trong phạm vi Buyer liên kết. |
| ACT-12 | Dịch vụ trí tuệ nhân tạo (AI Service (Python/FastAPI & LLM Provider)) | Authorized User Context Only | Dịch vụ AI độc lập thực hiện OCR, trích xuất hóa đơn/báo giá, embedding tìm kiếm ngữ nghĩa và gọi công cụ phân tích theo đúng ngữ cảnh Tenant và quyền hạn của người dùng gửi yêu cầu. |

---

<!-- pdf-page: 69 -->
#### [Trang 69 / 687]


| Mã | Tên tác nhân | Phạm vi dữ liệu | Đặc điểm, mục tiêu và nhu cầu sử dụng |
| --- | --- | --- | --- |
| ACT-13 | Hệ thống bên ngoài (External Systems (SMTP/Email, Payment Gateway, ERP Webhook)) | External Integration Boundary | Các dịch vụ bên ngoài tích hợp qua API/Webhook bảo mật gồm: máy chủ Email (SMTP/API), cổng thanh toán/ngân hàng doanh nghiệp (gửi Webhook kết quả chi), và hệ thống ERP/Kế toán đối tác của Buyer (nếu cấu hình đồng bộ). |

## 2.7. Ràng buộc hệ thống (System Constraints)

- Cách ly đa tổ chức (Multi-tenant Isolation): Mọi bản ghi thuộc Buyer Organization phải gắn tenant_id (lấy từ phiên JWT đã xác thực phía server); cấm tuyệt đối truy vấn không lọc Tenant.

- Bảo mật thông tin Nhà cung cấp (Supplier Confidentiality): Nhà cung cấp không bao giờ được truy cập báo giá đối thủ, RFQ không được mời, PO/Hợp đồng/Hóa đơn/Thanh toán của Buyer khác hoặc dữ liệu nội bộ doanh nghiệp.

- Quy tắc phê duyệt (Approval Rules): Bắt buộc tuân thủ thứ tự bước/song song theo phiên bản workflow đã chốt; cấm tự phê duyệt trái phép; khóa chỉnh sửa chứng từ khi đang chờ duyệt.

- Quy tắc vòng đời mua sắm (Procurement Lifecycle Rules): Hỗ trợ đa dạng luồng (chuẩn RFQ, trực tiếp, khẩn cấp, hợp đồng trước PO, tách PR, chia khối lượng trao thầu, giao/nhận/hóa đơn/thanh toán nhiều đợt) nhưng không bỏ qua kiểm soát ngân sách và đối chiếu 3 bên.

- Toàn vẹn dữ liệu (Data Integrity): Mọi phép tính tiền tệ dùng số thập phân chính xác (NUMERIC(19,4));

cập nhật trạng thái/số dư đồng thời phải dùng khóa lạc quan/bi quan và Idempotency Key.

- Giới hạn quyền AI (AI Permission Restrictions): AI Service không kết nối trực tiếp vào bảng giao dịch để vượt quyền và tuyệt đối không được phép tự thực thi phê duyệt, phát hành PO, ký hợp đồng hoặc thanh toán.

- Ràng buộc công nghệ (Technology Constraints): Tuân thủ định hướng công nghệ đã xác nhận ([CONFIRMED]): React/TS Feature-based Frontend, API Gateway (Spring Cloud Gateway), 10 Microservices Java 21/Spring Boot áp dụng Clean Architecture & SOLID nội bộ, AI Service Python/FastAPI, Database per Service PostgreSQL 16 + pgvector, Redis 7, RabbitMQ, Apache Kafka (KRaft) và MinIO.

- Ràng buộc pháp lý & bảo mật (Regulatory & Security Constraints): Tuân thủ thực hành bảo mật OWASP ASVS/Top 10, mã hóa dữ liệu nhạy cảm khi lưu trữ và truyền tải, lưu Audit Log bất biến phục vụ kiểm toán.

## 2.8. Giả định và phụ thuộc (Assumptions and Dependencies)

Phù hợp quy định phân tách rõ ràng giữa quyết định nghiệp vụ đã thống nhất và giả định kỹ thuật, các nội dung dưới đây là những giả định kỹ thuật và phụ thuộc hạ tầng cần thiết trong giai đoạn triển khai (không phải đề xuất thay đổi nghiệp vụ):

- Phụ thuộc dịch vụ Email ngoài (SMTP/Email API): Việc gửi email xác minh tài khoản, lời mời nhà cung cấp và thông báo sự kiện phụ thuộc vào cấu hình máy chủ SMTP hoặc dịch vụ Email hợp lệ của hạ tầng triển khai.

- Phụ thuộc nhà cung cấp LLM / OCR API: Các tính năng trợ lý ngôn ngữ tự nhiên và trích xuất hóa đơn OCR phụ thuộc kết nối API tới mô hình ngôn ngữ/OCR được cấu hình; hệ thống luôn bảo đảm phương án nhập liệu và xử lý thủ công dự phòng khi dịch vụ ngoài gián đoạn.

- Phụ thuộc cổng thanh toán / hệ thống ngân hàng (khi bật thanh toán tự động): Nếu Buyer kích hoạt thanh toán trực tuyến qua cổng trung gian, cổng đối tác cần hỗ trợ Webhook kèm chữ ký xác thực; nếu chưa tích hợp cổng, Kế toán thực hiện ghi nhận đối soát chuyển khoản thủ công trong Module 17.

---

<!-- pdf-page: 70 -->
#### [Trang 70 / 687]

- Giả định đồng bộ đồng hồ máy chủ (NTP Clock Synchronization): Các máy chủ ứng dụng Backend và AI Service được đồng bộ thời gian chuẩn UTC qua NTP để bảo đảm tính chính xác của hạn đóng thầu RFQ, JWT TTL và cửa sổ chống replay Webhook.

## 2.9. Phạm vi ngoài hệ thống (Out of Scope)

Như đã xác định ở Mục 1.4.5, Procurement Hub không bao gồm và không thay thế các hệ thống quản trị nhân sự (HRM), chấm công – tiền lương, chăm sóc khách hàng (CRM), bán hàng (Sales), điều hành sản xuất (Manufacturing), kế toán tổng hợp đầy đủ (Full Accounting) hay quản lý kho tổng thể (Full WMS). Thông tin nhân viên, phòng ban, ngân sách và tiếp nhận hàng chỉ được quản lý trong ranh giới phục vụ trực tiếp cho hoạt động mua sắm.

---
