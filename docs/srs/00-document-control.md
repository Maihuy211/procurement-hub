# Tài liệu Kiểm soát, Mục lục, Danh mục Hình & Bảng (Document Control & Front Matter)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `1` – `46`

---

<!-- pdf-page: 1 -->
#### [Trang 1 / 687]

ENTERPRISE SAAS PLATFORM • SYSTEM SPECIFICATION

## PROCUREMENT HUB

Intelligent Procurement Management System

Hệ thống quản lý mua sắm doanh nghiệp thông minh

Smarter Procurement. Better Decisions.

## TÀI LIỆU ĐẶC TẢ YÊU CẦU PHẦN MỀM

## (SOFTWARE REQUIREMENTS SPECIFICATION – SRS)


| Thuộc tính (Attribute) | Thông tin chi tiết (Details) |
| --- | --- |
| Tên dự án (Project Name) | Procurement Hub – Intelligent Procurement Management System (PH) |
| Loại hệ thống (System Type) | Web-based Multi-tenant Enterprise SaaS Platform |
| Định hướng kiến trúc (Architecture) | Microservices Architecture (API Gateway + 11 Domain Services + DB per Service + RabbitMQ + Kafka + Python AI) |
| Mã tài liệu (Document ID) | PH-SRS-2026-004 |
| Phiên bản (Version) | 2.2 (Reconciled Microservices + Dual-Broker + DB per Service Design Baseline) |
| Ngày phát hành / Cập nhật (Release & Updated) | 11/12/2026 04:19 (GMT+7) |
| Trạng thái tài liệu (Status) | Baseline Thiết kế Kỹ thuật Chính thức v2.2 (15 Chương, 14 Phụ lục, 19 Khía cạnh NFR, 115 Test Cases + 22 SEC Test Cases); các ngưỡng SLA/RPO/RTO vận hành gắn nhãn [PROPOSED]/[OPEN] chờ chốt sau Benchmark Staging |
| Tiêu chuẩn áp dụng (Standards) | ISO/IEC/IEEE 29148, IEEE 830 (Ref), UML 2.5, BPMN 2.0, OWASP ASVS / Top 10, WCAG 2.1 AA |

---

<!-- pdf-page: 2 -->
#### [Trang 2 / 687]

## LỊCH SỬ PHIÊN BẢN TÀI LIỆU (DOCUMENT VERSION HISTORY)

Bảng 1. Lịch sử phiên bản tài liệu SRS (Document Version History)


| Phiên bản (Version) | Ngày (Date) | Tác giả / Nhóm chuyên gia (Author) | Mô tả thay đổi (Change Description) | Trạng thái (Status) |
| --- | --- | --- | --- | --- |
| 0.1 | 01/12/2026 | BA / SA / Architect Team | Khởi tạo cấu trúc 14 chương, phạm vi 23 module và mô hình Multi-tenant SaaS. | Draft |
| 0.5 | 05/12/2026 | BA / DB / Security / API Team | Hoàn thiện đặc tả Use Case, 90 thực thể, 15 ERD, BPMN 2.0, bảo mật và 20 kịch bản đồng thời. | Internal Review |
| 1.0 | 09/12/2026 | Enterprise Architecture Board | Hoàn chỉnh 14 chương, 14 phụ lục, ma trận truy vết đầu cuối và kiểm định sơ đồ kỹ thuật. | Baseline Approved |
| 1.1 | 09/12/2026 | Security & DevOps Architecture Team | Bổ sung Chương 15 (Hướng dẫn bảo mật kỹ thuật và triển khai hệ thống), 7 sơ đồ bảo mật, bộ kiểm thử SEC-* và cập nhật Phụ lục. | Superseded by v2.0 |
| 2.0 | 10/12/2026 | Enterprise & Microservices Architecture Board | Chuyển đổi toàn diện sang Microservices Architecture (API Gateway + 11 Services, DB per Service, RabbitMQ + Kafka KRaft, Saga/Outbox), hoàn thiện kiểm định CSDL (96 thực thể, 70 sơ đồ) và loại bỏ hoàn toàn mã nguồn mẫu khỏi SRS. | Superseded by v2.1 |
| 2.1 | 10/12/2026 | Enterprise Architecture & QA Audit Board | Chuẩn hóa 110 Public APIs 1:1, 13 Internal APIs, SAGA-02, Ma trận 5 AI Read Tools, Actor-Scope Resolution và khôi phục kiểm định sơ đồ v2.1 (1 High H-001 & 6 Medium M-001..M-006 chuyển xử lý tại v2.2). | Superseded by v2.2 |

---

<!-- pdf-page: 3 -->
#### [Trang 3 / 687]


| Phiên bản (Version) | Ngày (Date) | Tác giả / Nhóm chuyên gia (Author) | Mô tả thay đổi (Change Description) | Trạng thái (Status) |
| --- | --- | --- | --- | --- |
| 2.2 | 11/12/2026 (04:19 ICT) | Enterprise Architecture, Security & QA Board | Đóng toàn bộ 1 High (H-001 CHK_QC_SUM_QTY =), 6 Medium (M-001 cập nhật TOC/LOF/LOT Word, M-002 đăng ký NFR-DR-001 & NFR-AI-002 đủ 19 khía cạnh Ch.9, M-003 chuẩn hóa lịch sử phiên bản v2.2, M-004 hợp đồng X-Tenant-Id & Signed Internal Context qua 3 Portal, M-005 bắt buộc MUST MFA Platform Admin + TC-AUTH-010, M-006 ánh xạ 1-1 SM-08 <-> ENT-073 + TC-INV-005), 1 Low (L-001 chuẩn hóa mã NFR-OBS-001 Chương 15 + ID Lint), Việt hóa đồng bộ toàn bộ sơ đồ, và mở rộng lên 102 sơ đồ với 23 State Machine (DIAG-SM-01..DIAG-SM-23 tại Mục 6.2) cùng 23 Sequence Diagram (DIAG-SEQ-01..DIAG-SEQ-23 tại Mục 6.3) bảo đảm 23/23 module đủ cả 2 loại sơ đồ. | Approved (Design Baseline v2.2) |

---

<!-- pdf-page: 4 -->
#### [Trang 4 / 687]

## MỤC LỤC (TABLE OF CONTENTS)

CHƯƠNG 1. GIỚI THIỆU (INTRODUCTION)..............................................................................................................47

1.1. Mục đích tài liệu (Document Purpose).....................................................................................................47

1.2. Bối cảnh dự án (Project Background)....................................................................................................... 47

1.2.1. Bối cảnh nghiệp vụ (Business Context)..........................................................................................47

1.2.2. Bối cảnh tổ chức (Organizational Context)....................................................................................47

1.2.3. Bối cảnh công nghệ (Technology Context)....................................................................................48

1.2.4. Nhu cầu hình thành hệ thống (System Need)............................................................................... 48

1.2.5. Lý do lựa chọn mô hình SaaS đa tổ chức (Rationale for Multi-tenant SaaS Model).................... 48

1.3. Vấn đề cần giải quyết (Problems to Be Solved)........................................................................................48

1.3.1. Quản lý nhu cầu mua sắm phân tán (Fragmented Procurement Requests)................................ 48

1.3.2. Thiếu kiểm soát ngân sách (Budget Control Challenges)..............................................................48

1.3.3. Quản lý nhà cung cấp phức tạp (Supplier Management Complexity)..........................................49

1.3.4. Khó khăn trong thu thập và so sánh báo giá (Quotation Management Challenges)................... 49

1.3.5. Quy trình phê duyệt thiếu minh bạch (Approval Process Challenges)......................................... 49

1.3.6. Khó theo dõi vòng đời đơn đặt hàng (Purchase Order Lifecycle Challenges).............................. 49

1.3.7. Khó kiểm soát giao nhận và chất lượng (Receiving and Quality Control Challenges)..................49

1.3.8. Rủi ro trong hóa đơn và thanh toán (Invoice and Payment Risks)............................................... 50

1.3.9. Thiếu khả năng truy xuất và kiểm toán (Traceability and Audit Challenges)............................... 50

1.3.10. Thiếu công cụ phân tích thông minh (Procurement Intelligence Challenges)............................50

1.3.11. Rủi ro khi sử dụng nền tảng đa tổ chức (Multi-tenant Security Challenges)..............................50

1.4. Phạm vi hệ thống (System Scope).............................................................................................................51

1.4.1. Phạm vi tổng thể (Overall Scope).................................................................................................. 51

1.4.2. Phạm vi chức năng (Functional Scope)..........................................................................................51

1.4.3. Phạm vi tác nhân (Actor Scope).....................................................................................................52

1.4.4. Phạm vi nghiệp vụ (Business Scope)..............................................................................................52

1.4.5. Phạm vi ngoài hệ thống (Out of Scope).........................................................................................52

1.5. Mục tiêu tổng thể (Overall Objectives).....................................................................................................53

1.5.1. Mục tiêu nghiệp vụ (Business Objectives).....................................................................................53

1.5.2. Mục tiêu hệ thống (System Objectives)........................................................................................ 53

1.5.3. Mục tiêu kỹ thuật (Technical Objectives)...................................................................................... 53

1.5.4. Mục tiêu chất lượng và nghiệm thu (Quality and Acceptance Objectives)..................................53

1.6. Định nghĩa và thuật ngữ (Definitions and Terminology)..........................................................................54

1.7. Tài liệu tham khảo (References)............................................................................................................... 59

1.8. Đối tượng đọc tài liệu (Intended Audience).............................................................................................59

---

<!-- pdf-page: 5 -->
#### [Trang 5 / 687]

1.9. Cấu trúc tài liệu (Document Organization)...............................................................................................60

CHƯƠNG 2. MÔ TẢ TỔNG QUAN HỆ THỐNG (OVERALL SYSTEM DESCRIPTION)...................................................62

2.1. Bối cảnh sản phẩm (Product Background)................................................................................................62

2.2. Vị trí của sản phẩm (Product Perspective)................................................................................................62

2.3. Kiến trúc tổng quan (Architecture Overview)...........................................................................................62

2.4. Môi trường hoạt động (Operating Environment).................................................................................... 64

2.5. Các nhóm chức năng (Product Functions)................................................................................................64

2.6. Đặc điểm tác nhân (User Characteristics).................................................................................................67

2.7. Ràng buộc hệ thống (System Constraints)................................................................................................69

2.8. Giả định và phụ thuộc (Assumptions and Dependencies)....................................................................... 69

2.9. Phạm vi ngoài hệ thống (Out of Scope)....................................................................................................70

CHƯƠNG 3. MÔ HÌNH HÓA QUY TRÌNH NGHIỆP VỤ (BUSINESS PROCESS MODELING)........................................ 71

3.1. Tổng quan quy trình mua sắm (Procurement Overview).........................................................................71

3.2. Quy trình đăng ký nhà cung cấp (Supplier Registration Process)............................................................ 72

3.3. Quy trình mời nhà cung cấp (Supplier Invitation Process).......................................................................73

3.4. Quy trình xác minh và phê duyệt nhà cung cấp (Supplier Verification Process).....................................74

3.5. Quy trình quản lý tổ chức (Organization Management Process).............................................................75

3.6. Quy trình quản lý ngân sách (Budget Management Process)..................................................................76

3.7. Quy trình tạo yêu cầu mua hàng (Purchase Requisition Process)........................................................... 77

3.8. Quy trình kiểm tra ngân sách (Budget Validation Process)......................................................................77

3.9. Quy trình phê duyệt (Approval Process)...................................................................................................78

3.10. Quy trình lập kế hoạch mua sắm (Purchase Planning Process)............................................................. 79

3.11. Quy trình tìm nguồn cung (Sourcing Process)........................................................................................80

3.12. Quy trình tạo và phát hành RFQ (RFQ Process)......................................................................................81

3.13. Quy trình nhà cung cấp gửi báo giá (Quotation Submission Process)...................................................82

3.14. Quy trình đánh giá báo giá (Quotation Evaluation Process)..................................................................82

3.15. Quy trình lựa chọn nhà cung cấp (Supplier Award Process)..................................................................83

3.16. Quy trình mua sắm trực tiếp (Direct Procurement Process)................................................................. 84

3.17. Quy trình mua sắm khẩn cấp (Emergency Procurement Process).........................................................85

3.18. Quy trình tạo và phát hành PO (Purchase Order Process).....................................................................85

3.19. Quy trình quản lý hợp đồng (Contract Management Process)..............................................................86

3.20. Quy trình nhận hàng (Goods Receiving Process)....................................................................................87

3.21. Quy trình kiểm tra chất lượng (Quality Inspection Process)..................................................................88

3.22. Quy trình trả hàng (Purchase Return Process).......................................................................................89

3.23. Quy trình tiếp nhận hóa đơn (Invoice Processing Process)................................................................... 90

3.24. Quy trình đối chiếu ba bên (Three-way Matching Process)...................................................................90

---

<!-- pdf-page: 6 -->
#### [Trang 6 / 687]

3.25. Quy trình thanh toán (Payment Process)............................................................................................... 91

3.26. Quy trình đánh giá hiệu suất nhà cung cấp (Supplier Performance Process)........................................92

3.27. Quy trình quản lý tài liệu (Document Management Process)................................................................93

3.28. Quy trình trợ lý AI (AI Procurement Assistant Process)......................................................................... 94

CHƯƠNG 4. TÁC NHÂN VÀ PHÂN QUYỀN (ACTORS AND ACCESS CONTROL).........................................................95

4.1. Danh sách tác nhân (Actor Catalogue)..................................................................................................... 95

4.2. Quản trị viên nền tảng (Platform Admin).................................................................................................97

4.3. Tổ chức mua hàng (Buyer Organization).................................................................................................. 97

4.4. Quản trị viên doanh nghiệp (Company Admin)........................................................................................97

4.5. Nhân viên yêu cầu mua hàng (Requester)................................................................................................97

4.6. Trưởng phòng ban (Department Manager)..............................................................................................97

4.7. Nhân viên mua sắm (Procurement Officer)..............................................................................................97

4.8. Quản lý mua sắm (Procurement Manager)..............................................................................................98

4.9. Người phê duyệt (Approver).....................................................................................................................98

4.10. Nhân viên tài chính (Finance Officer)..................................................................................................... 98

4.11. Nhân viên kho (Warehouse Staff)...........................................................................................................98

4.12. Nhà cung cấp (Supplier)..........................................................................................................................98

4.13. Các hệ thống bên ngoài (External Actors).............................................................................................. 98

4.14. Mô hình kế thừa vai trò (Actor Generalization)..................................................................................... 98

4.15. Mô hình RBAC (Role-Based Access Control)...........................................................................................99

4.16. Kiểm soát theo phạm vi dữ liệu (Scope-based Authorization).............................................................. 99

4.17. Ma trận quyền hạn (Permission Matrix)...............................................................................................100

4.18. Kiểm soát quyền Backend (Backend Authorization)............................................................................ 103

4.19. Quyền truy cập AI (AI Access Control)..................................................................................................103

CHƯƠNG 5. YÊU CẦU GIAO DIỆN NGƯỜI DÙNG (USER INTERFACE REQUIREMENTS)........................................ 104

5.1. Nguyên tắc thiết kế giao diện (UI Design Principles)..............................................................................104

5.2. Bố cục tổng thể (Application Layout)......................................................................................................104

5.3. Giao diện xác thực (Authentication Interface).......................................................................................104

5.4. Giao diện quản trị nền tảng (Platform Admin Interface)....................................................................... 105

5.5. Giao diện doanh nghiệp (Buyer Portal).................................................................................................. 105

5.6. Giao diện nhân viên doanh nghiệp (Employee Workspace).................................................................. 106

5.7. Giao diện nhà cung cấp (Supplier Portal)............................................................................................... 107

5.8. Giao diện quản lý nhà cung cấp (Supplier Management Interface).......................................................107

5.9. Giao diện yêu cầu mua hàng (Purchase Requisition Interface)............................................................. 108

5.10. Giao diện phê duyệt (Approval Interface)............................................................................................108

5.11. Giao diện RFQ và báo giá (RFQ and Quotation Interface)....................................................................109

---

<!-- pdf-page: 7 -->
#### [Trang 7 / 687]

5.12. Giao diện đánh giá nhà cung cấp (Supplier Evaluation Interface)....................................................... 110

5.13. Giao diện PO và hợp đồng (Purchase Order and Contract Interface)..................................................110

5.14. Giao diện nhận hàng (Goods Receiving Interface)...............................................................................111

5.15. Giao diện hóa đơn và thanh toán (Invoice and Payment Interface)....................................................112

5.16. Giao diện báo cáo (Reporting Interface).............................................................................................. 112

5.17. Giao diện trợ lý AI (AI Assistant Interface)........................................................................................... 113

5.18. Trạng thái giao diện (UI States).............................................................................................................113

5.19. Khả năng sử dụng và tiếp cận (Usability and Accessibility)..................................................................114

CHƯƠNG 6. YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENTS)................................................................... 115

6.1. Quy ước mã yêu cầu (Requirement Identification)................................................................................115

6.2. Đặc tả chức năng theo module (Module Functional Specification).......................................................116

6.2.1. Module 1. Quản lý xác thực và phân quyền (Authentication and Authorization)......................117

6.2.2. Module 2. Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management)...........120

6.2.3. Module 3. Quản lý tổ chức doanh nghiệp (Organization Management)....................................122

6.2.4. Module 4. Quản lý ngân sách (Budget Management)................................................................ 124

6.2.5. Module 5. Quản lý nhà cung cấp (Supplier Management)......................................................... 126

6.2.6. Module 6. Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog)...................129

6.2.7. Module 7. Quản lý yêu cầu mua hàng (Purchase Requisition Management)............................ 131

6.2.8. Module 8. Quản lý kế hoạch mua sắm (Purchase Planning).......................................................133

6.2.9. Module 9. Quản lý quy trình phê duyệt (Approval Workflow Management)............................ 135

6.2.10. Module 10. Quản lý yêu cầu báo giá (RFQ Management)........................................................ 137

6.2.11. Module 11. Quản lý báo giá (Quotation Management)............................................................139

6.2.12. Module 12. Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier

Selection)................................................................................................................................................141

6.2.13. Module 13. Quản lý đơn đặt hàng (Purchase Order Management).........................................143

6.2.14. Module 14. Quản lý hợp đồng (Contract Management).......................................................... 146

6.2.15. Module 15. Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality

Inspection)..............................................................................................................................................148

6.2.16. Module 16. Quản lý hóa đơn (Invoice Management)...............................................................150

6.2.17. Module 17. Quản lý thanh toán (Payment Management)........................................................154

6.2.18. Module 18. Quản lý tài liệu mua sắm (Procurement Document Management)......................156

6.2.19. Module 19. Quản lý thông báo (Notification Management).................................................... 158

6.2.20. Module 20. Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk

Management).........................................................................................................................................160

6.2.21. Module 21. Quản lý bảng điều khiển và phân tích (Dashboard and Analytics)........................162

6.2.22. Module 22. Trợ lý mua sắm AI (AI Procurement Assistant)......................................................164

---

<!-- pdf-page: 8 -->
#### [Trang 8 / 687]

6.2.23. Module 23. Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit

Management).........................................................................................................................................166

6.3. Đặc tả chi tiết Use Case (Use Case Specification)...................................................................................168

6.3.1. Cụm chức năng 1: Quản trị nền tảng, Tenant và Xác thực (Platform, Tenant & Authentication –

MOD-01, MOD-02).................................................................................................................................168

6.3.2. Cụm chức năng 2: Quản lý tổ chức và Ngân sách (Organization & Budget – MOD-03, MOD-04)176

6.3.3. Cụm chức năng 3: Quản lý Nhà cung cấp và Danh mục (Supplier & Catalog – MOD-05, MOD-06)182

6.3.4. Cụm chức năng 4: Yêu cầu mua hàng, Kế hoạch và Phê duyệt (PR, Planning & Approval – MOD-

07 .. MOD-09).........................................................................................................................................188

6.3.5. Cụm chức năng 5: Tìm nguồn cung, RFQ, Báo giá và Lựa chọn nhà cung cấp (Sourcing, RFQ,

Quotation & Award – MOD-10 .. MOD-12)........................................................................................... 198

6.3.6. Cụm chức năng 6: Đơn đặt hàng, Hợp đồng, Nhận hàng, Hóa đơn và Thanh toán (PO, Contract,

GR, Invoice & Payment – MOD-13 .. MOD-17)......................................................................................205

6.3.7. Cụm chức năng 7: Tài liệu, Thông báo, Hiệu suất nhà cung cấp, Phân tích, AI và Kiểm toán

(Document, Notification, Analytics, AI & Audit – MOD-18 .. MOD-23)................................................ 219

6.4. Quy tắc truy vết chức năng (Functional Traceability)............................................................................ 229

CHƯƠNG 7. YÊU CẦU BẢO MẬT (SECURITY REQUIREMENTS)..............................................................................230

7.1. Tổng quan bảo mật (Security Overview)................................................................................................ 230

7.2. Xác thực tập trung (Authentication).......................................................................................................230

7.3. Phân quyền hai lớp Gateway và Microservice (Authorization)..............................................................230

7.4. Cách ly dữ liệu Tenant đa tầng và DB per Service (Tenant Data Isolation)............................................230

7.5. Bảo mật quan hệ Buyer-Supplier (Buyer-Supplier Data Isolation).........................................................231

7.6. Bảo mật tài khoản và phiên (Account and Session Security)................................................................. 231

7.7. Bảo mật API (API Security)......................................................................................................................231

7.8. Bảo vệ dữ liệu nhạy cảm (Sensitive Data Protection)............................................................................ 231

7.9. Chống SQL Injection (SQL Injection Prevention).................................................................................... 231

7.10. Chống XSS (Cross-Site Scripting Prevention)........................................................................................ 231

7.11. Chống CSRF (Cross-Site Request Forgery Prevention)......................................................................... 231

7.12. Chống IDOR (Insecure Direct Object Reference Prevention)...............................................................231

7.13. Giới hạn tần suất (Rate Limiting)..........................................................................................................232

7.14. Mã hóa dữ liệu (Data Encryption).........................................................................................................232

7.15. Bảo mật tài liệu (Document Security)...................................................................................................232

7.16. Bảo mật tài chính (Financial Data Security)..........................................................................................232

7.17. Nhật ký bảo mật (Security Logging)......................................................................................................232

7.18. Bảo mật AI (AI Security)........................................................................................................................ 232

7.19. Chống Prompt Injection (Prompt Injection Prevention)...................................................................... 232

7.20. Kiểm soát công cụ AI (AI Tool Authorization).......................................................................................233

7.21. Bảo vệ Webhook (Webhook Security)..................................................................................................233

---

<!-- pdf-page: 9 -->
#### [Trang 9 / 687]

7.22. Sao lưu và phục hồi (Backup and Recovery).........................................................................................233

7.23. Lưu trữ và xóa dữ liệu (Data Retention and Deletion).........................................................................233

7.24. Bảo mật giao tiếp liên dịch vụ và API nội bộ (Service-to-Service & Internal API Security)..................233

7.25. Bảo mật RabbitMQ và Apache Kafka (Message Broker Security)........................................................234

7.26. Cô lập dữ liệu AI liên dịch vụ (Cross-Service AI Data Protection)........................................................ 234

CHƯƠNG 8. XỬ LÝ ĐỒNG THỜI VÀ NHẤT QUÁN DỮ LIỆU (CONCURRENCY AND DATA CONSISTENCY)............. 235

8.1. Tổng quan (Overview).............................................................................................................................235

8.2. Giao dịch cục bộ và ranh giới ACID (Local ACID Transactions)...............................................................235

8.3. Kiểm soát cập nhật đồng thời (Concurrent Updates)............................................................................ 235

8.4. Khóa lạc quan (Optimistic Locking).........................................................................................................235

8.5. Khóa bi quan (Pessimistic Locking).........................................................................................................235

8.6. Chống thao tác trùng (Idempotency)..................................................................................................... 235

8.7. Ràng buộc duy nhất (Unique Constraints)..............................................................................................235

8.8. Kiểm soát chuyển trạng thái (State Transition Control).........................................................................236

8.9. Xử lý thông điệp Kafka & RabbitMQ và Khử trùng Consumer (Broker Messaging & Deduplication)...236

8.10. Xử lý Webhook trùng (Webhook Deduplication).................................................................................236

8.11. Thử lại và phục hồi lỗi phân tán (Retry and Distributed Recovery).....................................................236

8.12. Nhất quán cuối cùng và Transactional Outbox (Eventual Consistency & Outbox Pattern).................236

8.13. Điều phối Saga và Bù trừ giao dịch (Distributed Saga Pattern & Compensation)............................... 236

8.14. Phân tích chi tiết 24 tình huống đồng thời và nhất quán phân tán (Detailed Concurrency &

Distributed Scenarios)....................................................................................................................................236

CHƯƠNG 9. YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)....................................................248

9.1. Hiệu năng (Performance)........................................................................................................................248

9.2. Khả năng mở rộng (Scalability)............................................................................................................... 249

9.3. Tính sẵn sàng (Availability)......................................................................................................................249

9.4. Độ tin cậy (Reliability)............................................................................................................................. 250

9.5. Khả năng bảo trì (Maintainability)..........................................................................................................251

9.6. Khả năng kiểm thử (Testability)..............................................................................................................251

9.7. Khả năng sử dụng (Usability).................................................................................................................. 252

9.8. Khả năng tiếp cận (Accessibility).............................................................................................................252

9.9. Khả năng tương thích (Compatibility).................................................................................................... 252

9.10. Khả năng tích hợp (Interoperability).................................................................................................... 253

9.11. Tính toàn vẹn dữ liệu (Data Integrity).................................................................................................. 254

9.12. Khả năng phục hồi (Recoverability)...................................................................................................... 254

9.13. Khả năng giám sát (Observability)........................................................................................................ 255

9.14. Khả năng kiểm toán (Auditability)........................................................................................................ 255

9.15. Độ tin cậy AI (AI Reliability)...................................................................................................................256

---

<!-- pdf-page: 10 -->
#### [Trang 10 / 687]

9.16. Cách ly dữ liệu đa tổ chức (Multi-tenant Isolation)............................................................................. 256

9.17. Khả năng mở rộng bảo mật (Security Maintainability)........................................................................ 257

9.18. Quản trị tính sẵn sàng, thứ tự khôi phục và ma trận gián đoạn (Availability SLO and Restore

Governance)...................................................................................................................................................257

9.19. Quản trị vòng đời mô hình AI và kiểm soát chất lượng (AI Model Lifecycle Governance)................. 258

CHƯƠNG 10. MÔ HÌNH DỮ LIỆU VÀ THIẾT KẾ CƠ SỞ DỮ LIỆU (DATA MODEL AND DATABASE DESIGN)...........260

10.1. Tổng quan mô hình dữ liệu (Data Model Overview)............................................................................260

10.2. Nguyên tắc thiết kế và kỷ luật CSDL 8 bước (Database Design Principles & 8-Step Discipline)..........260

10.3. ERD tổng thể (Overall Entity Relationship Diagram)............................................................................261

10.4. Mô hình dữ liệu nền tảng (Platform Data Model)................................................................................262

ENT-001. Thực thể PlatformUser (Entity: platform_users)...................................................................262

ENT-002. Thực thể SubscriptionPlan (Entity: subscription_plans)........................................................263

ENT-003. Thực thể Tenant (Entity: tenants)..........................................................................................264

ENT-004. Thực thể TenantSubscription (Entity: tenant_subscriptions)............................................... 265

ENT-005. Thực thể PlatformSetting (Entity: platform_settings)...........................................................266

10.5. Mô hình dữ liệu Tenant (Tenant Data Model)..................................................................................... 267

10.6. Mô hình tổ chức (Organization Data Model)....................................................................................... 267

ENT-012. Thực thể Company (Entity: companies)................................................................................ 268

ENT-013. Thực thể CompanyBranch (Entity: company_branches).......................................................269

ENT-014. Thực thể Department (Entity: departments)........................................................................ 270

ENT-015. Thực thể Employee (Entity: employees)................................................................................271

10.7. Mô hình người dùng và phân quyền (Identity and Access Data Model)............................................. 273

ENT-006. Thực thể User (Entity: users)................................................................................................. 273

ENT-007. Thực thể UserSession (Entity: user_sessions)....................................................................... 275

ENT-008. Thực thể Role (Entity: roles).................................................................................................. 276

ENT-009. Thực thể Permission (Entity: permissions)............................................................................277

ENT-010. Thực thể UserRole (Entity: user_roles)..................................................................................277

ENT-011. Thực thể RolePermission (Entity: role_permissions)............................................................ 278

10.8. Mô hình ngân sách và tổng hợp chi tiêu (Budget & Analytics Projection Data Model)......................279

ENT-016. Thực thể BudgetPeriod (Entity: budget_periods)................................................................. 279

ENT-017. Thực thể Budget (Entity: budgets).........................................................................................280

ENT-018. Thực thể BudgetAllocation (Entity: budget_allocations)...................................................... 281

ENT-019. Thực thể BudgetTransaction (Entity: budget_transactions).................................................282

ENT-095. Thực thể AnalyticsSpendProjection (Entity: analytics_spend_projections)......................... 283

10.9. Mô hình nhà cung cấp (Supplier Data Model)......................................................................................284

ENT-020. Thực thể Supplier (Entity: suppliers)..................................................................................... 284

ENT-021. Thực thể SupplierMember (Entity: supplier_members)....................................................... 286

---

<!-- pdf-page: 11 -->
#### [Trang 11 / 687]

ENT-022. Thực thể SupplierContact (Entity: supplier_contacts).......................................................... 287

ENT-023. Thực thể SupplierAddress (Entity: supplier_addresses)........................................................287

ENT-024. Thực thể SupplierDocument (Entity: supplier_documents)..................................................288

ENT-025. Thực thể SupplierVerification (Entity: supplier_verifications)..............................................289

ENT-026. Thực thể BuyerSupplier (Entity: buyer_suppliers)................................................................ 290

ENT-027. Thực thể SupplierInvitation (Entity: supplier_invitations)....................................................291

ENT-028. Thực thể SupplierCategory (Entity: supplier_categories)..................................................... 293

ENT-029. Thực thể SupplierEvaluation (Entity: supplier_evaluations).................................................293

ENT-030. Thực thể SupplierPerformanceRecord (Entity: supplier_performance_records).................294

10.10. Mô hình danh mục (Catalog Data Model).......................................................................................... 296

ENT-031. Thực thể CatalogCategory (Entity: catalog_categories)........................................................296

ENT-032. Thực thể ProductUnit (Entity: product_units).......................................................................297

ENT-033. Thực thể CatalogItem (Entity: catalog_items).......................................................................298

ENT-034. Thực thể ItemAttributeValue (Entity: item_attribute_values)............................................. 299

ENT-035. Thực thể SupplierCatalogItem (Entity: supplier_catalog_items)..........................................300

10.11. Mô hình PR (Purchase Requisition Data Model)................................................................................ 302

ENT-038. Thực thể PurchaseRequisition (Entity: purchase_requisitions)............................................ 302

ENT-039. Thực thể PurchaseRequisitionItem (Entity: purchase_requisition_items)...........................304

10.12. Mô hình kế hoạch mua sắm (Purchase Planning Data Model)..........................................................305

ENT-036. Thực thể PurchasePlan (Entity: purchase_plans)..................................................................305

ENT-037. Thực thể PurchasePlanItem (Entity: purchase_plan_items).................................................306

10.13. Mô hình phê duyệt (Approval Data Model)....................................................................................... 308

ENT-040. Thực thể ApprovalWorkflow (Entity: approval_workflows)................................................. 308

ENT-041. Thực thể ApprovalWorkflowVersion (Entity: approval_workflow_versions).......................309

ENT-042. Thực thể ApprovalStep (Entity: approval_steps)...................................................................310

ENT-043. Thực thể ApprovalRule (Entity: approval_rules)................................................................... 311

ENT-044. Thực thể ApprovalRequest (Entity: approval_requests).......................................................312

ENT-045. Thực thể ApprovalAssignee (Entity: approval_assignees).................................................... 313

ENT-046. Thực thể ApprovalAction (Entity: approval_actions)............................................................ 314

ENT-047. Thực thể ApprovalDelegation (Entity: approval_delegations)..............................................315

10.14. Mô hình RFQ (RFQ Data Model)......................................................................................................... 317

ENT-048. Thực thể RFQ (Entity: rfqs).....................................................................................................317

ENT-049. Thực thể RFQVersion (Entity: rfq_versions).......................................................................... 319

ENT-050. Thực thể RFQItem (Entity: rfq_items)....................................................................................319

ENT-051. Thực thể RFQSupplier (Entity: rfq_suppliers)........................................................................320

ENT-052. Thực thể RFQClarification (Entity: rfq_clarifications)............................................................321

---

<!-- pdf-page: 12 -->
#### [Trang 12 / 687]

10.15. Mô hình báo giá (Quotation Data Model)..........................................................................................322

ENT-053. Thực thể Quotation (Entity: quotations)............................................................................... 322

ENT-054. Thực thể QuotationVersion (Entity: quotation_versions).....................................................323

ENT-055. Thực thể QuotationItem (Entity: quotation_items)..............................................................324

10.16. Mô hình đánh giá và lựa chọn (Evaluation and Award Data Model).................................................326

ENT-056. Thực thể EvaluationCriteria (Entity: evaluation_criteria)..................................................... 326

ENT-057. Thực thể QuotationEvaluation (Entity: quotation_evaluations)...........................................327

ENT-058. Thực thể SupplierAward (Entity: supplier_awards).............................................................. 329

ENT-059. Thực thể SupplierAwardItem (Entity: supplier_award_items)............................................. 330

10.17. Mô hình PO (Purchase Order Data Model)........................................................................................ 332

ENT-062. Thực thể PurchaseOrder (Entity: purchase_orders)............................................................. 332

ENT-063. Thực thể PurchaseOrderItem (Entity: purchase_order_items)............................................ 334

ENT-064. Thực thể PurchaseOrderRevision (Entity: purchase_order_revisions).................................336

10.18. Mô hình hợp đồng (Contract Data Model).........................................................................................336

ENT-060. Thực thể Contract (Entity: contracts).................................................................................... 336

ENT-061. Thực thể ContractVersion (Entity: contract_versions)..........................................................338

10.19. Mô hình nhận hàng và Snapshot PO (Goods Receiving & Snapshot Data Model)............................ 339

ENT-065. Thực thể GoodsReceipt (Entity: goods_receipts)..................................................................339

ENT-066. Thực thể GoodsReceiptItem (Entity: goods_receipt_items).................................................340

ENT-096. Thực thể POReceivingSnapshot (Entity: po_receiving_snapshots).......................................341

10.20. Mô hình kiểm tra chất lượng (Quality Inspection Data Model).........................................................342

ENT-067. Thực thể QualityInspection (Entity: quality_inspections).....................................................342

ENT-068. Thực thể QualityInspectionItem (Entity: quality_inspection_items)....................................344

10.21. Mô hình trả hàng (Purchase Return Data Model)..............................................................................344

ENT-069. Thực thể PurchaseReturn (Entity: purchase_returns)...........................................................345

ENT-070. Thực thể PurchaseReturnItem (Entity: purchase_return_items)......................................... 346

10.22. Mô hình hóa đơn, đối chiếu và Read Snapshots (Invoice, Matching & Projection Data Model)......347

ENT-071. Thực thể SupplierInvoice (Entity: supplier_invoices)............................................................347

ENT-072. Thực thể InvoiceItem (Entity: invoice_items)........................................................................349

ENT-073. Thực thể InvoiceMatching (Entity: invoice_matchings)........................................................350

ENT-093. Thực thể POMatchSnapshot (Entity: po_match_snapshots)................................................351

ENT-094. Thực thể GRAcceptedSnapshot (Entity: gr_accepted_snapshots)........................................352

10.23. Mô hình thanh toán (Payment Data Model)......................................................................................353

ENT-074. Thực thể PaymentRequest (Entity: payment_requests).......................................................353

ENT-075. Thực thể Payment (Entity: payments)...................................................................................354

ENT-076. Thực thể PaymentAllocation (Entity: payment_allocations)................................................ 356

---

<!-- pdf-page: 13 -->
#### [Trang 13 / 687]

10.24. Mô hình tài liệu (Document Data Model).......................................................................................... 357

ENT-077. Thực thể Document (Entity: documents).............................................................................. 357

ENT-078. Thực thể DocumentVersion (Entity: document_versions)....................................................358

ENT-079. Thực thể DocumentLink (Entity: document_links)................................................................359

ENT-080. Thực thể DocumentAccessLog (Entity: document_access_logs)..........................................360

10.25. Mô hình thông báo (Notification Data Model)...................................................................................361

ENT-081. Thực thể NotificationTemplate (Entity: notification_templates)......................................... 361

ENT-082. Thực thể Notification (Entity: notifications)..........................................................................362

10.26. Mô hình AI (AI Data Model)................................................................................................................364

ENT-083. Thực thể DocumentExtraction (Entity: document_extractions)...........................................364

ENT-084. Thực thể AIConversation (Entity: ai_conversations).............................................................366

ENT-085. Thực thể AIMessage (Entity: ai_messages)........................................................................... 366

ENT-086. Thực thể AIAnalysis (Entity: ai_analyses).............................................................................. 367

ENT-087. Thực thể AIModelUsage (Entity: ai_model_usages)............................................................. 368

10.27. Mô hình kiểm toán, Tích hợp và Outbox/Inbox (Audit, Integration & Outbox Data Model)............369

ENT-088. Thực thể AuditLog (Entity: audit_logs).................................................................................. 369

ENT-089. Thực thể Integration (Entity: integrations)............................................................................370

ENT-090. Thực thể WebhookEvent (Entity: webhook_events)............................................................ 371

ENT-091. Thực thể OutboxEvent (Entity: outbox_events)....................................................................372

ENT-092. Thực thể ProcessedEvent (Entity: processed_events).......................................................... 373

10.28. Từ điển dữ liệu (Data Dictionary)....................................................................................................... 374

10.29. Ràng buộc và chỉ mục (Constraints and Indexes)...............................................................................374

10.30. Chiến lược lưu trữ dữ liệu (Data Retention Strategy)........................................................................375

CHƯƠNG 11. KIẾN TRÚC HỆ THỐNG VÀ TÍCH HỢP (SYSTEM ARCHITECTURE AND INTEGRATION).....................376

11.1. Tổng quan kiến trúc (Architecture Overview)......................................................................................376

11.2. Kiến trúc hệ thống tổng thể (System Architecture)............................................................................. 376

11.3. Kiến trúc Microservices và Ranh giới Dịch vụ (Microservices Architecture & Service Boundaries)....378

11.4. Kiến trúc Clean Architecture nội bộ (Clean Architecture Inside Services)...........................................389

11.5. Nguyên tắc SOLID (SOLID Principles)....................................................................................................389

11.6. Thiết kế Bounded Context, Outbox và Saga (Bounded Contexts, Outbox & Sagas)............................389

11.7. Kiến trúc Frontend (Frontend Architecture)........................................................................................ 393

11.8. Kiến trúc API Gateway và Backend Microservices (API Gateway & Backend Architecture)............... 393

11.9. Kiến trúc AI Service (AI Service Architecture).......................................................................................393

11.10. Kiến trúc Database per Service (Database per Service Architecture)................................................394

11.11. Kiến trúc Cache và Xử lý sự cố Redis (Cache & Failure Fallback Architecture)..................................394

11.12. Kiến trúc Thông điệp Kép: RabbitMQ và Apache Kafka KRaft (Dual-Broker Messaging Architecture)394

---

<!-- pdf-page: 14 -->
#### [Trang 14 / 687]

11.13. Kiến trúc File Storage (File Storage Architecture).............................................................................. 400

11.14. Tích hợp hệ thống ngoài (External System Integration).................................................................... 400

11.15. Tích hợp dịch vụ thông báo (Notification Integration).......................................................................400

11.16. Tích hợp AI Provider (AI Provider Integration)...................................................................................400

11.17. Quản lý lỗi (Error Handling)................................................................................................................ 400

11.18. Logging và Monitoring (Logging and Monitoring)..............................................................................400

11.19. Triển khai hệ thống (Deployment Architecture)................................................................................ 400

11.20. Mở rộng và phục hồi (Scalability and Resilience)...............................................................................401

CHƯƠNG 12. ĐẶC TẢ API VÀ HỢP ĐỒNG THÔNG ĐIỆP (API AND MESSAGING REQUIREMENTS).......................402

12.1. Tổng quan API (API Overview)..............................................................................................................402

12.2. Quy ước thiết kế API (API Design Conventions)...................................................................................402

12.3. Xác thực API (API Authentication)........................................................................................................ 402

12.4. Phân quyền API (API Authorization)..................................................................................................... 402

12.5. Quản lý Tenant Context qua API Gateway (Gateway & Signed Tenant Context)................................402

12.6. Cấu trúc Request và Response (Request and Response Format)........................................................ 403

12.7. Phân trang và Cursor Pagination (Pagination Strategy).......................................................................403

12.8. Lọc và tìm kiếm (Filtering and Searching).............................................................................................403

12.9. Quy ước mã lỗi (Error Code Convention)............................................................................................. 403

12.10. Danh mục API theo module (API Catalogue)......................................................................................404

12.10.1. API MOD-01 – Quản lý xác thực và phân quyền (Authentication and Authorization)...........404

12.10.2. API MOD-02 – Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management) 411

12.10.3. API MOD-03 – Quản lý tổ chức doanh nghiệp (Organization Management).........................413

12.10.4. API MOD-04 – Quản lý ngân sách (Budget Management)......................................................416

12.10.5. API MOD-05 – Quản lý nhà cung cấp (Supplier Management)...............................................418

12.10.6. API MOD-06 – Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog).........421

12.10.7. API MOD-07 – Quản lý yêu cầu mua hàng (Purchase Requisition Management)..................423

12.10.8. API MOD-08 – Quản lý kế hoạch mua sắm (Purchase Planning)............................................ 426

12.10.9. API MOD-09 – Quản lý quy trình phê duyệt (Approval Workflow Management)..................428

12.10.10. API MOD-10 – Quản lý yêu cầu báo giá (RFQ Management)................................................430

12.10.11. API MOD-11 – Quản lý báo giá (Quotation Management)................................................... 433

12.10.12. API MOD-12 – Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and

Supplier Selection)................................................................................................................................. 435

12.10.13. API MOD-13 – Quản lý đơn đặt hàng (Purchase Order Management)................................ 437

12.10.14. API MOD-14 – Quản lý hợp đồng (Contract Management)..................................................439

12.10.15. API MOD-15 – Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality

Inspection)..............................................................................................................................................441

12.10.16. API MOD-16 – Quản lý hóa đơn (Invoice Management)...................................................... 443

---

<!-- pdf-page: 15 -->
#### [Trang 15 / 687]

12.10.17. API MOD-17 – Quản lý thanh toán (Payment Management)............................................... 446

12.10.18. API MOD-18 – Quản lý tài liệu mua sắm (Procurement Document Management)............. 448

12.10.19. API MOD-19 – Quản lý thông báo (Notification Management)............................................449

12.10.20. API MOD-20 – Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk

Management).........................................................................................................................................451

12.10.21. API MOD-21 – Quản lý bảng điều khiển và phân tích (Dashboard and Analytics)............... 452

12.10.22. API MOD-22 – Trợ lý mua sắm AI (AI Procurement Assistant)............................................. 453

12.10.23. API MOD-23 – Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit

Management).........................................................................................................................................455

12.11. API nội bộ liên dịch vụ và tích hợp ngoài (Internal Service & External APIs).....................................457

12.12. Hợp đồng Sự kiện Kafka, Thông điệp RabbitMQ và Webhook (Broker & Webhook Contracts).......458

12.13. Chống thao tác lặp (Idempotency)..................................................................................................... 459

12.14. Phiên bản API (API Versioning)........................................................................................................... 459

CHƯƠNG 13. KIỂM THỬ VÀ NGHIỆM THU (TESTING AND ACCEPTANCE)............................................................460

13.1. Chiến lược kiểm thử (Testing Strategy)................................................................................................460

13.2. Kiểm thử đơn vị (Unit Testing)..............................................................................................................460

13.3. Kiểm thử tích hợp, Hợp đồng liên dịch vụ và Broker (Integration, Contract & Broker Testing).........460

13.4. Kiểm thử API (API Testing)....................................................................................................................460

13.5. Kiểm thử giao diện (UI Testing)............................................................................................................ 460

13.6. Kiểm thử đầu cuối (End-to-End Testing).............................................................................................. 460

13.7. Kiểm thử cơ sở dữ liệu per Service (Database per Service Testing)....................................................461

13.8. Kiểm thử bảo mật (Security Testing)....................................................................................................461

13.9. Kiểm thử Tenant Isolation (Tenant Isolation Testing)..........................................................................461

13.10. Kiểm thử đồng thời và nhất quán phân tán (Concurrency & Distributed Consistency Testing).......461

13.11. Kiểm thử AI (AI Testing)...................................................................................................................... 461

13.12. Kiểm thử hiệu năng (Performance Testing)....................................................................................... 461

13.13. Kiểm thử hồi quy (Regression Testing)...............................................................................................461

13.14. Kiểm thử nghiệm thu (User Acceptance Testing)...............................................................................461

13.15. Tiêu chí nghiệm thu hệ thống (System Acceptance Criteria).............................................................461

13.16. Danh sách ca kiểm thử chi tiết (Detailed Test Case Specifications)...................................................462

CHƯƠNG 14. PHÂN TÍCH RỦI RO VÀ QUẢN LÝ TÀI LIỆU (RISK ANALYSIS AND DOCUMENT CONTROL).............. 504

14.1. Rủi ro nghiệp vụ (Business Risks)..........................................................................................................504

14.2. Rủi ro kỹ thuật Microservices (Technical Risks)....................................................................................504

14.3. Rủi ro bảo mật (Security Risks)............................................................................................................. 504

14.4. Rủi ro dữ liệu phân tán (Data Consistency Risks).................................................................................505

14.5. Rủi ro tích hợp và Dual Broker (Integration & Broker Risks)................................................................505

14.6. Rủi ro vận hành hạ tầng và AI (Operational & AI Risks)....................................................................... 505

---

<!-- pdf-page: 16 -->
#### [Trang 16 / 687]

14.7. Biện pháp giảm thiểu tổng hợp (Risk Mitigation Plan)........................................................................ 506

14.8. Quản lý phiên bản tài liệu (Document Version Control)......................................................................506

14.9. Lịch sử thay đổi (Revision History)........................................................................................................506

14.10. Phê duyệt tài liệu (Document Approval)............................................................................................ 507

CHƯƠNG 15. HƯỚNG DẪN BẢO MẬT KỸ THUẬT VÀ TRIỂN KHAI HỆ THỐNG (TECHNICAL SECURITY AND

DEPLOYMENT GUIDE).............................................................................................................................................509

15.1. Tổng quan bảo mật và CIA Triad (Security Overview and CIA Triad)...................................................509

15.2. Bảo mật truyền tải, Session và JWT (Transport, Session and JWT Security)....................................... 512

15.3. Phòng chống các lỗ hổng bảo mật phổ biến (Common Security Vulnerabilities)............................... 514

15.4. Thiết kế Authentication và Authorization với API Gateway & Spring Security (Authentication &

Authorization Design).....................................................................................................................................515

15.5. Bảo mật API, Frontend và Backend (API, Frontend and Backend Security).........................................518

15.6. Bảo mật PostgreSQL Database per Service, Dữ liệu và Tệp tin (Database, Data & File Security).......519

15.7. Bảo mật Server, Docker, Brokers và Môi trường triển khai (Server, Docker & Broker Security)........521

15.8. Logging, Monitoring và xử lý sự cố (Logging, Monitoring and Incident Response).............................523

15.9. Kiểm thử bảo mật (Security Testing)....................................................................................................525

15.10. Checklist bảo mật trước Production (Production Security Checklist)................................................530

PHỤ LỤC A. DANH MỤC TÁC NHÂN (ACTOR CATALOGUE)................................................................................... 534

PHỤ LỤC B. DANH MỤC MODULE (MODULE CATALOGUE).................................................................................. 537

PHỤ LỤC C. DANH MỤC YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENT CATALOGUE).............................540

PHỤ LỤC D. DANH MỤC QUY TẮC NGHIỆP VỤ (BUSINESS RULE CATALOGUE).................................................... 549

PHỤ LỤC E. DANH MỤC USE CASE (USE CASE CATALOGUE).................................................................................555

PHỤ LỤC F. DANH MỤC THỰC THỂ (ENTITY CATALOGUE)....................................................................................559

PHỤ LỤC G. DANH MỤC API (API CATALOGUE).....................................................................................................569

G.1. Danh mục 13 API Nội bộ liên dịch vụ (Internal Microservice API Catalogue)....................................... 574

PHỤ LỤC H. DANH MỤC SƠ ĐỒ TRẠNG THÁI (STATE MACHINE CATALOGUE).....................................................577

PHỤ LỤC I. DANH MỤC SƠ ĐỒ LỚP (CLASS DIAGRAM CATALOGUE)....................................................................590

PHỤ LỤC J. DANH MỤC MÃ LỖI (ERROR CODE CATALOGUE)............................................................................... 591

PHỤ LỤC K. TỪ ĐIỂN DỮ LIỆU (DATA DICTIONARY).............................................................................................. 594

PHỤ LỤC L. DANH MỤC KIỂM THỬ (TEST CASE CATALOGUE)...............................................................................657

L.1. Danh mục 22 ca kiểm thử bảo mật chuyên sâu Chương 15 (Security Test Cases SEC-001 to SEC-022)665

PHỤ LỤC M. MA TRẬN TRUY VẾT (TRACEABILITY MATRIX)...................................................................................668

M.1. Ma trận truy vết bảo mật kỹ thuật và kiểm thử Chương 15 (Chapter 15 Security Traceability Matrix)673

PHỤ LỤC N. BẢNG THUẬT NGỮ (GLOSSARY).........................................................................................................675

N.1. Danh mục 102 sơ đồ kỹ thuật trong tài liệu (Technical Diagram Inventory)........................................ 679

---

<!-- pdf-page: 17 -->
#### [Trang 17 / 687]

## DANH MỤC HÌNH (LIST OF FIGURES)

Hình 1 . Sơ đồ ngữ cảnh hệ thống Procurement Hub (System Context Diagram) [DIAG-ARC-01]................. 62

Hình 2 . Sơ đồ kiến trúc tổng thể hệ thống Microservices (Microservices System Container Architecture

Diagram) [DIAG-ARC-02]..........................................................................................................................63

Hình 3 . Sơ đồ BPMN vòng đời mua sắm tổng thể (End-to-End Procurement Lifecycle BPMN) [DIAG-BPMN-

01].............................................................................................................................................................71

Hình 4 . Sơ đồ BPMN quy trình tự đăng ký và xác minh nhà cung cấp (Supplier Self-Registration &

Verification BPMN) [DIAG-BPMN-02]......................................................................................................72

Hình 5 . Sơ đồ BPMN quy trình mời nhà cung cấp và liên kết chống trùng (Supplier Invitation & Claim BPMN)

[DIAG-BPMN-03]...................................................................................................................................... 73

Hình 6 . Sơ đồ BPMN quy trình lập yêu cầu mua hàng và kiểm tra ngân sách (PR Creation & Budget

Validation BPMN) [DIAG-BPMN-04]........................................................................................................ 76

Hình 7 . Sơ đồ BPMN quy trình phê duyệt đa cấp, song song và ủy quyền (Multi-level Approval Workflow

BPMN) [DIAG-BPMN-05]..........................................................................................................................78

Hình 8 . Sơ đồ BPMN quy trình phát hành RFQ và nhà cung cấp gửi báo giá (RFQ & Quotation Submission

BPMN) [DIAG-BPMN-06]..........................................................................................................................81

Hình 9 . Sơ đồ BPMN quy trình đánh giá báo giá và lựa chọn nhà cung cấp (Evaluation & Split Award BPMN)

[DIAG-BPMN-07]...................................................................................................................................... 82

Hình 10 . Sơ đồ BPMN quy trình mua sắm trực tiếp, khẩn cấp, hợp đồng và PO (Direct/Emergency, Contract

& PO BPMN) [DIAG-BPMN-08].................................................................................................................84

Hình 11 . Sơ đồ BPMN quy trình nhận hàng, kiểm tra chất lượng và trả hàng (Receiving, QC & Purchase

Return BPMN) [DIAG-BPMN-09]..............................................................................................................87

Hình 12 . Sơ đồ BPMN quy trình tiếp nhận hóa đơn và đối chiếu ba bên (Invoice Processing & 3-Way

Matching BPMN) [DIAG-BPMN-10]......................................................................................................... 90

Hình 13 . Sơ đồ BPMN quy trình phê duyệt và thực hiện thanh toán nhiều đợt (Payment & Reconciliation

BPMN) [DIAG-BPMN-11]..........................................................................................................................91

Hình 14 . Sơ đồ BPMN quy trình Trợ lý mua sắm AI tuân thủ phân quyền (AI Procurement Assistant BPMN)

[DIAG-BPMN-12]...................................................................................................................................... 94

Hình 15 . Sơ đồ phân cấp và kế thừa vai trò tác nhân (Actor Generalization & RBAC Hierarchy Diagram)

[DIAG-ACT-01].......................................................................................................................................... 99

Hình 16 . Sơ đồ trạng thái Tài khoản Người dùng và Phiên JWT [MOD-01] (User Account & Session State

Machine) [DIAG-SM-11].........................................................................................................................120

Hình 17 . Sơ đồ trạng thái Tổ chức Thuê bao Tenant [MOD-02] (Tenant Lifecycle State Machine) [DIAG-SM-

12]...........................................................................................................................................................122

Hình 18 . Sơ đồ trạng thái Nhân sự và Đơn vị Tổ chức [MOD-03] (Employee & Organization Unit State

Machine) [DIAG-SM-13].........................................................................................................................124

Hình 19 . Sơ đồ trạng thái Kỳ và Vòng đời Thực thi Ngân sách [MOD-04] (Budget Period & Execution State

Machine) [DIAG-SM-14].........................................................................................................................126

Hình 20 . Sơ đồ trạng thái Quan hệ Buyer – Supplier [MOD-05] (BuyerSupplier State Machine) [DIAG-SM-10]

................................................................................................................................................................129

---

<!-- pdf-page: 18 -->
#### [Trang 18 / 687]

Hình 21 . Sơ đồ trạng thái Danh mục Sản phẩm và Dịch vụ [MOD-06] (Product & Service Catalog State

Machine) [DIAG-SM-15].........................................................................................................................131

Hình 22 . Sơ đồ trạng thái Yêu cầu mua hàng [MOD-07] (Purchase Requisition State Machine) [DIAG-SM-01]

................................................................................................................................................................133

Hình 23 . Sơ đồ trạng thái Kế hoạch Mua sắm [MOD-08] (Purchase Plan State Machine) [DIAG-SM-16].. 135

Hình 24 . Sơ đồ trạng thái Yêu cầu phê duyệt [MOD-09] (Approval Request State Machine) [DIAG-SM-02]137

Hình 25 . Sơ đồ trạng thái Yêu cầu báo giá [MOD-10] (RFQ State Machine) [DIAG-SM-03]........................139

Hình 26 . Sơ đồ trạng thái Báo giá [MOD-11] (Quotation State Machine) [DIAG-SM-04]........................... 141

Hình 27 . Sơ đồ trạng thái Đánh giá và Lựa chọn Nhà cung cấp [MOD-12] (Supplier Award State Machine)

[DIAG-SM-17]......................................................................................................................................... 143

Hình 28 . Sơ đồ trạng thái Đơn đặt hàng [MOD-13] (Purchase Order State Machine) [DIAG-SM-05]........ 146

Hình 29 . Sơ đồ trạng thái Hợp đồng [MOD-14] (Contract State Machine) [DIAG-SM-06]..........................148

Hình 30 . Sơ đồ trạng thái Phiếu nhận hàng [MOD-15] (Goods Receipt State Machine) [DIAG-SM-07]..... 150

Hình 31 . Sơ đồ trạng thái Hóa đơn nhà cung cấp [MOD-16] (Supplier Invoice State Machine) [DIAG-SM-08]153

Hình 32 . Sơ đồ trạng thái Thanh toán [MOD-17] (Payment State Machine) [DIAG-SM-09].......................156

Hình 33 . Sơ đồ trạng thái Tài liệu và Quét An toàn Tệp [MOD-18] (Document & Malware Scan State

Machine) [DIAG-SM-18].........................................................................................................................158

Hình 34 . Sơ đồ trạng thái Thông báo Đa kênh và Gửi Email [MOD-19] (Notification & Email Delivery State

Machine) [DIAG-SM-19].........................................................................................................................160

Hình 35 . Sơ đồ trạng thái Hiệu suất và Mức Rủi ro Nhà cung cấp [MOD-20] (Supplier Performance & Risk

State Machine) [DIAG-SM-20]................................................................................................................162

Hình 36 . Sơ đồ trạng thái Phân tích Read Model và Xuất Báo cáo [MOD-21] (Analytics Projection & Report

Export State Machine) [DIAG-SM-21]....................................................................................................164

Hình 37 . Sơ đồ trạng thái Đầu ra Trợ lý AI và Kiểm soát Con người [MOD-22] (AI Output & Human Review

State Machine) [DIAG-SM-22]................................................................................................................166

Hình 38 . Sơ đồ trạng thái Sự kiện Webhook và Tích hợp Hệ thống [MOD-23] (Webhook Event & Integration

State Machine) [DIAG-SM-23]................................................................................................................168

Hình 39 . Sơ đồ Use Case Quản trị nền tảng, Tenant và Xác thực (MOD-01, MOD-02) [DIAG-UC-01]........ 169

Hình 40 . Sơ đồ tuần tự [MOD-01]: Đăng ký, Xác minh Email, MFA Platform Admin, RBAC và Thu hồi Phiên

tức thì (UC-01..UC-04) [DIAG-SEQ-13]...................................................................................................174

Hình 41 . Sơ đồ tuần tự [MOD-02]: Khởi tạo Tenant, Quản lý Gói thuê bao, Quota và Đồng bộ Gateway

(UC-05, UC-06) [DIAG-SEQ-05]...............................................................................................................176

Hình 42 . Sơ đồ Use Case Quản lý tổ chức và Ngân sách (MOD-03, MOD-04) [DIAG-UC-02]......................177

Hình 43 . Sơ đồ tuần tự [MOD-03]: Quản lý Hồ sơ Công ty, Chi nhánh, Cây Phòng ban và Điều chuyển Nhân

sự (UC-07, UC-08) [DIAG-SEQ-14]..........................................................................................................179

Hình 44 . Sơ đồ tuần tự [MOD-04]: Kỳ Ngân sách, Phân bổ, Kiểm tra Khả dụng và Điều chỉnh Sổ cái (UC-09,

UC-10) [DIAG-SEQ-06]............................................................................................................................182

Hình 45 . Sơ đồ Use Case Quản lý Nhà cung cấp và Danh mục (MOD-05, MOD-06) [DIAG-UC-03].............183

Hình 46 . Sơ đồ tuần tự [MOD-05]: Mời NCC chống trùng MST, Provisioning Tài khoản và Duyệt

BuyerSupplier (UC-11, UC-12, UC-13) [DIAG-SEQ-07]........................................................................... 187

---

<!-- pdf-page: 19 -->
#### [Trang 19 / 687]

Hình 47 . Sơ đồ tuần tự [MOD-06]: Quản lý Danh mục Sản phẩm/Dịch vụ chuẩn, Nội bộ và Liên kết NCC

(UC-14) [DIAG-SEQ-15]...........................................................................................................................188

Hình 48 . Sơ đồ Use Case Yêu cầu mua hàng, Kế hoạch và Phê duyệt (MOD-07 .. MOD-09) [DIAG-UC-04] 189

Hình 49 . Sơ đồ tuần tự [MOD-07]: Gửi duyệt PR, Giữ chỗ Ngân sách liên dịch vụ và Outbox tới Kafka (UC-

16 / SAGA-01) [DIAG-SEQ-01]................................................................................................................191

Hình 50 . Sơ đồ tuần tự [MOD-08]: Lập Kế hoạch Mua sắm, Gom nhu cầu PR, Trình duyệt và Tiến độ (UC-18)

[DIAG-SEQ-16]........................................................................................................................................194

Hình 51 . Sơ đồ tuần tự [MOD-09]: Phê duyệt Đa cấp, Ủy quyền, Chống tự phê duyệt và Bù trừ Ngân sách

(UC-19, UC-20, UC-21) [DIAG-SEQ-08]...................................................................................................198

Hình 52 . Sơ đồ Use Case Tìm nguồn cung, RFQ, Báo giá và Lựa chọn NCC (MOD-10 .. MOD-12) [DIAG-UC-

05]...........................................................................................................................................................198

Hình 53 . Sơ đồ tuần tự [MOD-10]: Tạo, Phát hành, Gia hạn và Hỏi đáp RFQ phân bổ chặt từ PR (UC-22, UC-

23) [DIAG-SEQ-17]..................................................................................................................................201

Hình 54 . Sơ đồ tuần tự [MOD-11]: Phát hành RFQ liên dịch vụ và Nhà cung cấp nộp Báo giá (UC-22, UC-24)

[DIAG-SEQ-02]........................................................................................................................................202

Hình 55 . Sơ đồ tuần tự [MOD-12]: Đánh giá Báo giá Trọng số, Split Award và Sinh PO SAGA-02 (UC-25, UC-

26) [DIAG-SEQ-09]..................................................................................................................................205

Hình 56 . Sơ đồ Use Case Đơn đặt hàng, Hợp đồng, Nhận hàng, Hóa đơn và Thanh toán (MOD-13 .. MOD-

17) [DIAG-UC-06]....................................................................................................................................206

Hình 57 . Sơ đồ tuần tự [MOD-13]: Khởi tạo, Phát hành PO Cam kết Ngân sách, Revision và NCC Xác nhận

(UC-27, UC-28) [DIAG-SEQ-18]...............................................................................................................209

Hình 58 . Sơ đồ tuần tự [MOD-14]: Khởi tạo, Kích hoạt, Phụ lục Hợp đồng, Cảnh báo Hết hạn và Kiểm soát

Trần (UC-29) [DIAG-SEQ-10].................................................................................................................. 210

Hình 59 . Sơ đồ tuần tự [MOD-15]: Nhận hàng nhiều đợt chống vượt lượng đặt, Kiểm định QC và Trả hàng

NCC (UC-30, UC-31) [DIAG-SEQ-11].......................................................................................................213

Hình 60 . Sơ đồ tuần tự [MOD-16]: Tiếp nhận Hóa đơn, AI OCR Trích xuất và Đối chiếu ba bên Xử lý Sai lệch

(UC-32, UC-33) [DIAG-SEQ-19]...............................................................................................................216

Hình 61 . Sơ đồ tuần tự [MOD-17]: Đối chiếu ba bên Eventual Projection + Verify REST và Thanh toán

Idempotent (UC-33, UC-34, UC-35) [DIAG-SEQ-03]...............................................................................219

Hình 62 . Sơ đồ Use Case Tài liệu, Thông báo, Hiệu suất NCC, Phân tích, AI và Kiểm toán (MOD-18 .. MOD-

23) [DIAG-UC-07]....................................................................................................................................219

Hình 63 . Sơ đồ tuần tự [MOD-18]: Tải lên Tài liệu MinIO, Quét Mã độc, Liên kết và Pre-signed URL (UC-36)

[DIAG-SEQ-20]........................................................................................................................................221

Hình 64 . Sơ đồ tuần tự [MOD-19]: Thông báo Đa kênh In-app, Hàng đợi Email RabbitMQ Retry/DLQ và

Đọc Thông báo (UC-37) [DIAG-SEQ-21]................................................................................................. 222

Hình 65 . Sơ đồ tuần tự [MOD-20]: Tự động Tổng hợp KPI OTD/Lỗi, Đánh giá Định kỳ và Cảnh báo Rủi ro

NCC (UC-38) [DIAG-SEQ-22]...................................................................................................................224

Hình 66 . Sơ đồ tuần tự [MOD-21]: Đồng bộ Read Model OLAP qua Kafka, Dashboard Phân cấp Quyền và

Xuất Báo cáo (UC-39) [DIAG-SEQ-23].................................................................................................... 225

Hình 67 . Sơ đồ tuần tự [MOD-22]: Truy vấn Trợ lý AI qua API Gateway và Scoped Internal Tools (UC-40)

[DIAG-SEQ-04]........................................................................................................................................227

---

<!-- pdf-page: 20 -->
#### [Trang 20 / 687]

Hình 68 . Sơ đồ tuần tự [MOD-23]: Nhật ký Kiểm toán Tập trung qua Kafka, Giám sát AI Usage và Tích hợp

Webhook (UC-42) [DIAG-SEQ-12].......................................................................................................... 229

Hình 69 . Sơ đồ kiến trúc cách ly dữ liệu đa tổ chức và bảo mật (Multi-tenant Data Isolation & Security

Diagram) [DIAG-ARC-05]........................................................................................................................230

Hình 70 . Sơ đồ luồng xử lý Trợ lý AI có kiểm soát quyền (Authorized AI Processing Flow Diagram) [DIAG-

ARC-06]...................................................................................................................................................233

Hình 71 . Sơ đồ thực thể liên kết tổng thể toàn hệ thống (Overall System ERD) [DIAG-ERD-01].................261

Hình 72 . Sơ đồ ERD nhóm Nền tảng và Tenant (Platform and Tenant ERD) [DIAG-ERD-02]...................... 262

Hình 73 . Sơ đồ ERD nhóm Tổ chức và Ngân sách (Organization and Budget ERD) [DIAG-ERD-04]............268

Hình 74 . Sơ đồ ERD nhóm Người dùng và Phân quyền (Identity and Authorization ERD) [DIAG-ERD-03]. 273

Hình 75 . Sơ đồ ERD nhóm Nhà cung cấp và Quan hệ BuyerSupplier (Supplier ERD) [DIAG-ERD-05]..........284

Hình 76 . Sơ đồ ERD nhóm Danh mục sản phẩm và dịch vụ (Catalog ERD) [DIAG-ERD-06].........................296

Hình 77 . Sơ đồ ERD nhóm Yêu cầu mua hàng và Kế hoạch mua sắm (PR and Planning ERD) [DIAG-ERD-07]302

Hình 78 . Sơ đồ ERD nhóm Quy trình phê duyệt (Approval Workflow ERD) [DIAG-ERD-08]........................ 308

Hình 79 . Sơ đồ ERD nhóm Yêu cầu báo giá và Báo giá (RFQ and Quotation ERD) [DIAG-ERD-09]............. 317

Hình 80 . Sơ đồ ERD nhóm Đánh giá và Lựa chọn nhà cung cấp (Evaluation and Award ERD) [DIAG-ERD-10]326

Hình 81 . Sơ đồ ERD nhóm Đơn đặt hàng và Hợp đồng (Purchase Order and Contract ERD) [DIAG-ERD-11]332

Hình 82 . Sơ đồ ERD nhóm Nhận hàng, Kiểm tra chất lượng và Trả hàng (Receiving, QC and Return ERD)

[DIAG-ERD-12]........................................................................................................................................339

Hình 83 . Sơ đồ ERD nhóm Hóa đơn, Đối chiếu và Thanh toán (Invoice, Matching and Payment ERD) [DIAG-

ERD-13]...................................................................................................................................................347

Hình 84 . Sơ đồ ERD nhóm Tài liệu và Thông báo (Document and Notification ERD) [DIAG-ERD-14]......... 357

Hình 85 . Sơ đồ ERD nhóm Trợ lý AI, Kiểm toán và Tích hợp (AI, Audit and Integration ERD) [DIAG-ERD-15]364

Hình 86 . Bản đồ ranh giới 11 Microservices, Bounded Context và Database per Service (Microservices

Service Map) [DIAG-MS-01]................................................................................................................... 377

Hình 87 . Kiến trúc giao tiếp liên dịch vụ: REST đồng bộ, Apache Kafka và RabbitMQ (Hybrid Service

Integration) [DIAG-MS-02].....................................................................................................................377

Hình 88 . Sơ đồ luồng dữ liệu mức tổng quan theo Kho dữ liệu Service (Procurement Hub Data Flow

Diagram - Level 1) [DIAG-DFD-01]......................................................................................................... 378

Hình 89 . Kiến trúc Clean Architecture và Bounded Context bên trong mỗi Microservice (Internal Service

Architecture) [DIAG-ARC-03]..................................................................................................................378

Hình 90 . Sơ đồ lớp miền Mua sắm theo Bounded Context (Sourcing Bounded Context Class Diagram)

[DIAG-CLS-01].........................................................................................................................................390

Hình 91 . Sơ đồ lớp miền Thực hiện đơn hàng và Tài chính theo Bounded Context (Fulfillment Bounded

Contexts) [DIAG-CLS-02].........................................................................................................................390

Hình 92 . Mẫu thiết kế Transactional Outbox và Chống xử lý lặp Consumer (Outbox & Idempotent

Consumer Flow) [DIAG-MS-03].............................................................................................................. 391

Hình 93 . Luồng Giao dịch Phân tán Saga và Bù trừ SAGA-02: Award -> Budget -> PO (Saga Compensation)

[DIAG-MS-04]......................................................................................................................................... 391

---

<!-- pdf-page: 21 -->
#### [Trang 21 / 687]

Hình 94 . Phân tách Kiến trúc Dual Broker: Apache Kafka KRaft vs RabbitMQ (Dual Message Broker

Topology) [DIAG-MS-05]........................................................................................................................ 395

Hình 95 . Sơ đồ triển khai hạ tầng Microservices (Microservices Deployment Architecture Diagram) [DIAG-

ARC-04]...................................................................................................................................................401

Hình 96 . Tổng quan kiến trúc bảo mật nhiều lớp Defense in Depth của Procurement Hub (Security

Architecture Overview) [DIAG-SEC-01].................................................................................................. 510

Hình 97 . Luồng xác thực JWT, Refresh Token Rotation và kiểm tra phiên qua Redis (Authentication and

Authorization Flow) [DIAG-SEC-02]........................................................................................................512

Hình 98 . Luồng xử lý bảo mật API từ React Frontend qua Nginx tới Application Service (API Security

Processing Flow) [DIAG-SEC-04].............................................................................................................518

Hình 99 . Kiến trúc cách ly dữ liệu đa tổ chức qua API Gateway và DB per Service (Multi-tenant Data

Isolation) [DIAG-SEC-03]........................................................................................................................ 519

Hình 100 . Luồng tải lên kiểm tra an toàn Magic Bytes và tải xuống qua Pre-signed URL MinIO (Secure File

Upload and Download Flow) [DIAG-SEC-05]......................................................................................... 520

Hình 101 . Kiến trúc Triển khai Bảo mật Production Microservices và Cô lập Broker (Production Security

Deployment) [DIAG-SEC-06]...................................................................................................................522

Hình 102 . Quy trình ứng phó sự cố bảo mật 6 giai đoạn (Security Incident Response Process Flow) [DIAG-

SEC-07]....................................................................................................................................................524

---

<!-- pdf-page: 22 -->
#### [Trang 22 / 687]

## DANH MỤC BẢNG (LIST OF TABLES)

Bảng 1 . Lịch sử phiên bản tài liệu SRS (Document Version History)................................................................ 2

Bảng 2 . Danh sách 23 Module trong phạm vi chức năng Procurement Hub (23 In-Scope Modules)...........51

Bảng 3 . Bảng thuật ngữ chuẩn hóa hệ thống Procurement Hub (Standardized Terminology Table)...........54

Bảng 4 . Danh mục tiêu chuẩn và tài liệu tham khảo (References Catalogue)............................................... 59

Bảng 5 . Đối tượng đọc và mục đích sử dụng tài liệu (Intended Audience)................................................... 59

Bảng 6 . Cấu trúc tổng thể tài liệu SRS (Document Structure Overview)........................................................60

Bảng 7 . Môi trường vận hành hệ thống Procurement Hub (Operating Environment)..................................64

Bảng 8 . Tổng hợp 23 nhóm chức năng của sản phẩm (Product Functions across 23 Modules)...................64

Bảng 9 . Đặc điểm các nhóm người dùng và tác nhân hệ thống (User & Actor Characteristics)................... 67

Bảng 10 . Đặc tả quy trình PROC-01 – Tổng quan quy trình mua sắm (Procurement Overview).................. 71

Bảng 11 . Đặc tả quy trình PROC-02 – Quy trình đăng ký nhà cung cấp (Supplier Registration Process)......72

Bảng 12 . Đặc tả quy trình PROC-03 – Quy trình mời nhà cung cấp (Supplier Invitation Process)................ 73

Bảng 13 . Đặc tả quy trình PROC-04 – Quy trình xác minh và phê duyệt nhà cung cấp (Supplier Verification

Process).................................................................................................................................................... 74

Bảng 14 . Đặc tả quy trình PROC-05 – Quy trình quản lý tổ chức (Organization Management Process)...... 75

Bảng 15 . Đặc tả quy trình PROC-06 – Quy trình quản lý ngân sách (Budget Management Process)............76

Bảng 16 . Đặc tả quy trình PROC-07 – Quy trình tạo yêu cầu mua hàng (Purchase Requisition Process)..... 77

Bảng 17 . Đặc tả quy trình PROC-08 – Quy trình kiểm tra ngân sách (Budget Validation Process)............... 77

Bảng 18 . Đặc tả quy trình PROC-09 – Quy trình phê duyệt (Approval Process)............................................ 78

Bảng 19 . Đặc tả quy trình PROC-10 – Quy trình lập kế hoạch mua sắm (Purchase Planning Process).........79

Bảng 20 . Đặc tả quy trình PROC-11 – Quy trình tìm nguồn cung (Sourcing Process)....................................80

Bảng 21 . Đặc tả quy trình PROC-12 – Quy trình tạo và phát hành RFQ (RFQ Process)................................. 81

Bảng 22 . Đặc tả quy trình PROC-13 – Quy trình nhà cung cấp gửi báo giá (Quotation Submission Process)82

Bảng 23 . Đặc tả quy trình PROC-14 – Quy trình đánh giá báo giá (Quotation Evaluation Process)..............83

Bảng 24 . Đặc tả quy trình PROC-15 – Quy trình lựa chọn nhà cung cấp (Supplier Award Process)..............83

Bảng 25 . Đặc tả quy trình PROC-16 – Quy trình mua sắm trực tiếp (Direct Procurement Process)............. 84

Bảng 26 . Đặc tả quy trình PROC-17 – Quy trình mua sắm khẩn cấp (Emergency Procurement Process).... 85

Bảng 27 . Đặc tả quy trình PROC-18 – Quy trình tạo và phát hành PO (Purchase Order Process).................85

Bảng 28 . Đặc tả quy trình PROC-19 – Quy trình quản lý hợp đồng (Contract Management Process)..........86

Bảng 29 . Đặc tả quy trình PROC-20 – Quy trình nhận hàng (Goods Receiving Process)............................... 87

Bảng 30 . Đặc tả quy trình PROC-21 – Quy trình kiểm tra chất lượng (Quality Inspection Process)..............88

Bảng 31 . Đặc tả quy trình PROC-22 – Quy trình trả hàng (Purchase Return Process)...................................89

Bảng 32 . Đặc tả quy trình PROC-23 – Quy trình tiếp nhận hóa đơn (Invoice Processing Process)............... 90

Bảng 33 . Đặc tả quy trình PROC-24 – Quy trình đối chiếu ba bên (Three-way Matching Process)...............90

Bảng 34 . Đặc tả quy trình PROC-25 – Quy trình thanh toán (Payment Process)...........................................91

---

<!-- pdf-page: 23 -->
#### [Trang 23 / 687]

Bảng 35 . Đặc tả quy trình PROC-26 – Quy trình đánh giá hiệu suất nhà cung cấp (Supplier Performance

Process).................................................................................................................................................... 92

Bảng 36 . Đặc tả quy trình PROC-27 – Quy trình quản lý tài liệu (Document Management Process)........... 93

Bảng 37 . Đặc tả quy trình PROC-28 – Quy trình trợ lý AI (AI Procurement Assistant Process).....................94

Bảng 38 . Danh mục tác nhân hệ thống Procurement Hub (Actor Catalogue)...............................................95

Bảng 39 . Phân loại 6 phạm vi kiểm soát dữ liệu (Six-Tier Data Scope Model)...............................................99

Bảng 40 . Ma trận quyền hạn chi tiết trên 23 module (Comprehensive Permission Matrix).......................100

Bảng 41 . Đặc tả giao diện Đăng nhập, Đăng ký, Xác minh & Khôi phục mật khẩu (Authentication Screens)104

Bảng 42 . Đặc tả giao diện Cổng quản trị nền tảng (Platform Admin Console)............................................ 105

Bảng 43 . Đặc tả giao diện Cổng điều hành doanh nghiệp mua hàng (Buyer Admin & Org Portal).............105

Bảng 44 . Đặc tả giao diện Không gian làm việc nhân viên & tổng quan cá nhân (Employee Workspace)..106

Bảng 45 . Đặc tả giao diện Cổng giao dịch Nhà cung cấp (Supplier Portal).................................................. 107

Bảng 46 . Đặc tả giao diện Màn hình Quản lý Nhà cung cấp & Quan hệ BuyerSupplier (Supplier

Management).........................................................................................................................................107

Bảng 47 . Đặc tả giao diện Màn hình Yêu cầu mua hàng (PR Form & Detail)...............................................108

Bảng 48 . Đặc tả giao diện Trung tâm phê duyệt & Ủy quyền (Approval Center)........................................ 108

Bảng 49 . Đặc tả giao diện Màn hình Quản lý RFQ & Thu thập Báo giá (RFQ Workspace)...........................109

Bảng 50 . Đặc tả giao diện Màn hình So sánh Báo giá, Trao thầu & Hiệu suất NCC (Evaluation & Award). 110

Bảng 51 . Đặc tả giao diện Màn hình Đơn đặt hàng và Hợp đồng (PO & Contract Management).............. 110

Bảng 52 . Đặc tả giao diện Màn hình Nhận hàng, Kiểm tra chất lượng và Trả hàng (Receiving & QC)........111

Bảng 53 . Đặc tả giao diện Màn hình Hóa đơn, Đối chiếu ba bên và Thanh toán (Invoice & Payment)...... 112

Bảng 54 . Đặc tả giao diện Bảng điều khiển và Báo cáo phân tích mua sắm (Dashboard & Analytics)........112

Bảng 55 . Đặc tả giao diện Giao diện Trợ lý mua sắm AI (AI Procurement Assistant Drawer & Insights)....113

Bảng 56 . Quy chuẩn 4 trạng thái giao diện người dùng (Standard UI States Specification)....................... 114

Bảng 57 . Quy ước tiền tố mã yêu cầu chức năng trên 23 Module (FR ID Prefix Convention).................... 115

Bảng 58 . Ma trận bảo đảm đủ 2 sơ đồ Trạng thái và Tuần tự trên toàn bộ 23 Module (23-Module Dual

State & Sequence Diagram Coverage Matrix).......................................................................................116

Bảng 59 . Đặc tả yêu cầu chức năng MOD-01 – Quản lý xác thực và phân quyền (Authentication and

Authorization)........................................................................................................................................ 117

Bảng 60 . Đặc tả yêu cầu chức năng MOD-02 – Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant

Management).........................................................................................................................................120

Bảng 61 . Đặc tả yêu cầu chức năng MOD-03 – Quản lý tổ chức doanh nghiệp (Organization Management)123

Bảng 62 . Đặc tả yêu cầu chức năng MOD-04 – Quản lý ngân sách (Budget Management)........................124

Bảng 63 . Đặc tả yêu cầu chức năng MOD-05 – Quản lý nhà cung cấp (Supplier Management).................126

Bảng 64 . Đặc tả yêu cầu chức năng MOD-06 – Quản lý danh mục sản phẩm và dịch vụ (Product and Service

Catalog).................................................................................................................................................. 129

Bảng 65 . Đặc tả yêu cầu chức năng MOD-07 – Quản lý yêu cầu mua hàng (Purchase Requisition

Management).........................................................................................................................................131

---

<!-- pdf-page: 24 -->
#### [Trang 24 / 687]

Bảng 66 . Đặc tả yêu cầu chức năng MOD-08 – Quản lý kế hoạch mua sắm (Purchase Planning).............. 133

Bảng 67 . Đặc tả yêu cầu chức năng MOD-09 – Quản lý quy trình phê duyệt (Approval Workflow

Management).........................................................................................................................................135

Bảng 68 . Đặc tả yêu cầu chức năng MOD-10 – Quản lý yêu cầu báo giá (RFQ Management)....................137

Bảng 69 . Đặc tả yêu cầu chức năng MOD-11 – Quản lý báo giá (Quotation Management)....................... 139

Bảng 70 . Đặc tả yêu cầu chức năng MOD-12 – Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation

Evaluation and Supplier Selection)........................................................................................................ 141

Bảng 71 . Đặc tả yêu cầu chức năng MOD-13 – Quản lý đơn đặt hàng (Purchase Order Management).... 143

Bảng 72 . Đặc tả yêu cầu chức năng MOD-14 – Quản lý hợp đồng (Contract Management)......................146

Bảng 73 . Đặc tả yêu cầu chức năng MOD-15 – Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving

and Quality Inspection)..........................................................................................................................148

Bảng 74 . Đặc tả yêu cầu chức năng MOD-16 – Quản lý hóa đơn (Invoice Management).......................... 150

Bảng 75 . Bảng ánh xạ đồng bộ trạng thái Hóa đơn (SM-08) và Kết quả Đối chiếu ba bên (ENT-073

Matching Status Mapping).....................................................................................................................153

Bảng 76 . Đặc tả yêu cầu chức năng MOD-17 – Quản lý thanh toán (Payment Management)................... 154

Bảng 77 . Đặc tả yêu cầu chức năng MOD-18 – Quản lý tài liệu mua sắm (Procurement Document

Management).........................................................................................................................................156

Bảng 78 . Đặc tả yêu cầu chức năng MOD-19 – Quản lý thông báo (Notification Management)................158

Bảng 79 . Đặc tả yêu cầu chức năng MOD-20 – Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier

Performance and Risk Management)....................................................................................................160

Bảng 80 . Đặc tả yêu cầu chức năng MOD-21 – Quản lý bảng điều khiển và phân tích (Dashboard and

Analytics)................................................................................................................................................162

Bảng 81 . Đặc tả yêu cầu chức năng MOD-22 – Trợ lý mua sắm AI (AI Procurement Assistant)................. 164

Bảng 82 . Đặc tả yêu cầu chức năng MOD-23 – Quản trị hệ thống và nhật ký kiểm toán (System

Administration and Audit Management)...............................................................................................166

Bảng 83 . Đặc tả Use Case UC-01 – Đăng ký và xác minh tài khoản (Account Registration & Verification).169

Bảng 84 . Đặc tả Use Case UC-02 – Đăng nhập, MFA Platform Admin, làm mới token và quản lý phiên

(Login, Mandatory Platform MFA & Session Management).................................................................170

Bảng 85 . Đặc tả Use Case UC-03 – Quên mật khẩu và đổi mật khẩu (Forgot, Reset & Change Password) 171

Bảng 86 . Đặc tả Use Case UC-04 – Quản lý vai trò, phân quyền RBAC và gán quyền (RBAC Role &

Assignment Management).....................................................................................................................172

Bảng 87 . Đặc tả Use Case UC-05 – Đăng ký doanh nghiệp Tenant và thiết lập gói thuê bao (Tenant

Onboarding & Subscription).................................................................................................................. 174

Bảng 88 . Đặc tả Use Case UC-06 – Kích hoạt, tạm ngừng Tenant và kiểm soát Quota (Tenant Lifecycle &

Quota Control)....................................................................................................................................... 175

Bảng 89 . Đặc tả Use Case UC-07 – Quản lý cơ cấu doanh nghiệp, chi nhánh và phòng ban (Organization

Structure Management).........................................................................................................................177

Bảng 90 . Đặc tả Use Case UC-08 – Quản lý nhân viên và gán phòng ban (Employee & Department

Assignment)............................................................................................................................................178

Bảng 91 . Đặc tả Use Case UC-09 – Thiết lập kỳ và phân bổ ngân sách (Budget Period & Allocation Setup)179

---

<!-- pdf-page: 25 -->
#### [Trang 25 / 687]

Bảng 92 . Đặc tả Use Case UC-10 – Kiểm tra, giữ chỗ, điều chỉnh và theo dõi ngân sách (Budget Validation,

Reservation & Adjustment)....................................................................................................................180

Bảng 93 . Đặc tả Use Case UC-11 – Nhà cung cấp tự đăng ký và hoàn thiện hồ sơ (Supplier Self-Registration

& Profile Setup)......................................................................................................................................183

Bảng 94 . Đặc tả Use Case UC-12 – Mời nhà cung cấp và liên kết tài khoản chống trùng (Supplier Invitation

& Deduplicated Claim)........................................................................................................................... 184

Bảng 95 . Đặc tả Use Case UC-13 – Xác minh và quản lý quan hệ BuyerSupplier độc lập (Supplier

Verification & Relationship Control)......................................................................................................185

Bảng 96 . Đặc tả Use Case UC-14 – Quản lý danh mục sản phẩm, dịch vụ và liên kết NCC (Product/Service

Catalog Management)............................................................................................................................187

Bảng 97 . Đặc tả Use Case UC-15 – Tạo, chỉnh sửa, sao chép và hủy Yêu cầu mua hàng (Create, Edit, Clone

& Cancel PR)...........................................................................................................................................189

Bảng 98 . Đặc tả Use Case UC-16 – Gửi phê duyệt PR kèm kiểm tra ngân sách (Submit PR with Budget

Validation).............................................................................................................................................. 190

Bảng 99 . Đặc tả Use Case UC-17 – Tách một PR đã duyệt thành nhiều RFQ hoặc PO (Split PR into Multiple

RFQs / POs).............................................................................................................................................191

Bảng 100 . Đặc tả Use Case UC-18 – Lập và quản lý kế hoạch mua sắm (Purchase Plan Creation &

Consolidation)........................................................................................................................................ 192

Bảng 101 . Đặc tả Use Case UC-19 – Cấu hình và phát hành phiên bản quy trình phê duyệt (Configure &

Publish Approval Workflow).................................................................................................................. 194

Bảng 102 . Đặc tả Use Case UC-20 – Thực hiện quyết định phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi

(Process Approval Decision)...................................................................................................................195

Bảng 103 . Đặc tả Use Case UC-21 – Thiết lập ủy quyền và thay thế người phê duyệt (Approval Delegation

& Reassignment).................................................................................................................................... 196

Bảng 104 . Đặc tả Use Case UC-22 – Tạo và phát hành RFQ cho nhiều nhà cung cấp (Create & Publish Multi-

Supplier RFQ)..........................................................................................................................................198

Bảng 105 . Đặc tả Use Case UC-23 – Gia hạn, làm rõ, đóng và hủy RFQ (RFQ Extension, Clarification, Closure

& Cancellation).......................................................................................................................................200

Bảng 106 . Đặc tả Use Case UC-24 – Nhà cung cấp lập, nộp, cập nhật phiên bản và rút báo giá (Submit,

Revise & Withdraw Quotation)..............................................................................................................201

Bảng 107 . Đặc tả Use Case UC-25 – So sánh và chấm điểm đánh giá báo giá (Quotation Comparison &

Weighted Scoring)..................................................................................................................................202

Bảng 108 . Đặc tả Use Case UC-26 – Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award (Supplier

Award & Split Award).............................................................................................................................203

Bảng 109 . Đặc tả Use Case UC-27 – Tạo, phê duyệt và phát hành Đơn đặt hàng (Create, Approve & Issue

PO)..........................................................................................................................................................206

Bảng 110 . Đặc tả Use Case UC-28 – Xác nhận, sửa đổi phiên bản và hủy PO (Acknowledge, Revise & Cancel

PO)..........................................................................................................................................................207

Bảng 111 . Đặc tả Use Case UC-29 – Quản lý hợp đồng, gia hạn, chấm dứt và nhắc hạn (Contract Lifecycle

Management).........................................................................................................................................209

Bảng 112 . Đặc tả Use Case UC-30 – Tạo phiếu nhận hàng nhiều đợt và chống nhận vượt lượng đặt (Goods

Receipt Creation)....................................................................................................................................211

---

<!-- pdf-page: 26 -->
#### [Trang 26 / 687]

Bảng 113 . Đặc tả Use Case UC-31 – Kiểm tra chất lượng, xác nhận nhận hàng và lập phiếu trả hàng

(Quality Inspection & Purchase Return)................................................................................................212

Bảng 114 . Đặc tả Use Case UC-32 – Tiếp nhận hóa đơn và trích xuất OCR (Supplier Invoice Intake & OCR

Extraction).............................................................................................................................................. 213

Bảng 115 . Đặc tả Use Case UC-33 – Thực hiện đối chiếu ba bên, xử lý sai lệch và phê duyệt hóa đơn

(Three-way Matching & Invoice Approval)............................................................................................214

Bảng 116 . Đặc tả Use Case UC-34 – Lập yêu cầu thanh toán, phê duyệt và thanh toán một phần/nhiều đợt

(Payment Execution)..............................................................................................................................216

Bảng 117 . Đặc tả Use Case UC-35 – Xử lý Webhook thanh toán và đối soát giao dịch (Payment Webhook &

Reconciliation)........................................................................................................................................217

Bảng 118 . Đặc tả Use Case UC-36 – Quản lý tải lên, phiên bản và phân quyền tải tài liệu (Document Upload,

Versioning & Secure Download)............................................................................................................220

Bảng 119 . Đặc tả Use Case UC-37 – Quản lý và nhận thông báo đa kênh (In-app & Email Notification

Delivery)................................................................................................................................................. 221

Bảng 120 . Đặc tả Use Case UC-38 – Theo dõi hiệu suất và cảnh báo rủi ro nhà cung cấp (Supplier

Performance & Risk Analytics)...............................................................................................................222

Bảng 121 . Đặc tả Use Case UC-39 – Xem bảng điều khiển và xuất báo cáo phân tích (Role-Based

Dashboard & Reporting)........................................................................................................................ 224

Bảng 122 . Đặc tả Use Case UC-40 – Hỏi đáp và tra cứu dữ liệu bằng ngôn ngữ tự nhiên qua Trợ lý AI

(Scoped AI Assistant Query)...................................................................................................................225

Bảng 123 . Đặc tả Use Case UC-41 – AI phân tích báo giá, lịch sử giá, gợi ý NCC và tóm tắt tài liệu (AI

Analysis & Drafting Support)..................................................................................................................227

Bảng 124 . Đặc tả Use Case UC-42 – Tra cứu Nhật ký kiểm toán, AI Usage và cấu hình tích hợp (Audit Log &

Integration Administration)................................................................................................................... 228

Bảng 125 . Đặc tả xử lý đồng thời CONC-001 – Hai nhân viên cùng gửi PR (hoặc double-click nút Submit PR)

(Concurrency Scenario)..........................................................................................................................237

Bảng 126 . Đặc tả xử lý đồng thời CONC-002 – Hai người cùng phê duyệt một bước của PR (Concurrency

Scenario).................................................................................................................................................237

Bảng 127 . Đặc tả xử lý đồng thời CONC-003 – PR bị chỉnh sửa trong lúc đang chờ phê duyệt (Concurrency

Scenario).................................................................................................................................................237

Bảng 128 . Đặc tả xử lý đồng thời CONC-004 – Hai yêu cầu mua hàng cùng sử dụng phần ngân sách còn lại

(Cross-Service Sync Reserve) (Concurrency Scenario).......................................................................... 238

Bảng 129 . Đặc tả xử lý đồng thời CONC-005 – Hai nhân viên mua sắm cùng tạo RFQ từ một PR

(Concurrency Scenario)..........................................................................................................................238

Bảng 130 . Đặc tả xử lý đồng thời CONC-006 – Nhà cung cấp gửi báo giá nhiều lần (retry hoặc cập nhật sát

giờ đóng) (Concurrency Scenario)......................................................................................................... 239

Bảng 131 . Đặc tả xử lý đồng thời CONC-007 – Báo giá thay đổi trong khi Buyer đang đánh giá (Concurrency

Scenario).................................................................................................................................................239

Bảng 132 . Đặc tả xử lý đồng thời CONC-008 – Hai người cùng lựa chọn nhà cung cấp (Supplier Award) cho

một RFQ (Concurrency Scenario)...........................................................................................................240

Bảng 133 . Đặc tả xử lý đồng thời CONC-009 – Hai người cùng tạo PO từ cùng một kết quả Award (Cross-

Service Order-Procurement Allocation) (Concurrency Scenario)......................................................... 240

---

<!-- pdf-page: 27 -->
#### [Trang 27 / 687]

Bảng 134 . Đặc tả xử lý đồng thời CONC-010 – PO bị sửa đồng thời bởi hai người hoặc Supplier vừa xác

nhận khi Buyer đang sửa (Concurrency Scenario)................................................................................ 241

Bảng 135 . Đặc tả xử lý đồng thời CONC-011 – Hai nhân viên kho cùng lập Phiếu nhận hàng cho cùng một

PO (Concurrency Scenario).................................................................................................................... 241

Bảng 136 . Đặc tả xử lý đồng thời CONC-012 – Số lượng nhận vượt số lượng đặt trên PO (Concurrency

Scenario).................................................................................................................................................241

Bảng 137 . Đặc tả xử lý đồng thời CONC-013 – Hai nhân viên tài chính cùng xử lý/đối chiếu một Supplier

Invoice (Concurrency Scenario)............................................................................................................. 242

Bảng 138 . Đặc tả xử lý đồng thời CONC-014 – Tạo thanh toán trùng cho một hóa đơn (hoặc thanh toán

vượt số dư nợ) (Concurrency Scenario)................................................................................................ 242

Bảng 139 . Đặc tả xử lý đồng thời CONC-015 – Webhook kết quả thanh toán từ cổng ngoài gửi lặp nhiều

lần (Concurrency Scenario)....................................................................................................................243

Bảng 140 . Đặc tả xử lý đồng thời CONC-016 – Webhook thanh toán đến sai thứ tự (ví dụ: SUCCEEDED đến

trước hoặc FAILED đến sau SUCCEEDED) (Concurrency Scenario).......................................................243

Bảng 141 . Đặc tả xử lý đồng thời CONC-017 – Người dùng bị thu hồi quyền hoặc vô hiệu hóa trong khi

đang giữ phiên JWT (Concurrency Scenario).........................................................................................243

Bảng 142 . Đặc tả xử lý đồng thời CONC-018 – AI xử lý/trích xuất tài liệu trong khi tài liệu nguồn bị xóa

hoặc thay đổi phiên bản (Concurrency Scenario)................................................................................. 244

Bảng 143 . Đặc tả xử lý đồng thời CONC-019 – Tenant bị tạm ngừng (Suspended) trong lúc người dùng của

Tenant đang thao tác (Concurrency Scenario)......................................................................................244

Bảng 144 . Đặc tả xử lý đồng thời CONC-020 – Hai thao tác cập nhật cùng một bản ghi Supplier /

BuyerSupplier đồng thời (Concurrency Scenario).................................................................................245

Bảng 145 . Đặc tả xử lý đồng thời CONC-021 – Sự kiện Apache Kafka gửi lặp nhiều lần tới nhiều Consumer

Group (Duplicate Kafka Events) (Concurrency Scenario)......................................................................245

Bảng 146 . Đặc tả xử lý đồng thời CONC-022 – Sự kiện Kafka đến lệch thứ tự hoặc trễ giữa các Service

(Out-of-Order & Eventual Consistency) (Concurrency Scenario)..........................................................246

Bảng 147 . Đặc tả xử lý đồng thời CONC-023 – Lỗi Worker tiêu thụ hàng đợi RabbitMQ giữa chừng hoặc gửi

trùng Command (RabbitMQ Consumer Failure) (Concurrency Scenario)............................................ 246

Bảng 148 . Đặc tả xử lý đồng thời CONC-024 – Đứt gãy giữa Transaction DB cục bộ và việc phát sự kiện

sang Kafka/RabbitMQ (Outbox & Partial Failure) (Concurrency Scenario).......................................... 247

Bảng 149 . Đặc tả phi chức năng NFR-PERF-001 – Hiệu năng phản hồi giao dịch API chuẩn qua API Gateway

[PROPOSED Thresholds].........................................................................................................................248

Bảng 150 . Đặc tả phi chức năng NFR-PERF-002 – Thời gian xử lý tác vụ bất đồng bộ (RabbitMQ) và luồng

sự kiện (Kafka) [PROPOSED].................................................................................................................. 248

Bảng 151 . Đặc tả phi chức năng NFR-SCAL-001 – Khả năng mở rộng độc lập theo từng Microservice

[CONFIRMED Architecture / PROPOSED Scaling]..................................................................................249

Bảng 152 . Đặc tả phi chức năng NFR-AVAIL-001 – Tính sẵn sàng, Circuit Breaker và Degraded Mode an

toàn [CONFIRMED / PROPOSED]........................................................................................................... 249

Bảng 153 . Đặc tả phi chức năng NFR-REL-001 – Độ tin cậy Dual-Broker (RabbitMQ DLQ & Kafka

Outbox/DLT) [CONFIRMED]................................................................................................................... 250

Bảng 154 . Đặc tả phi chức năng NFR-MAINT-001 – Khả năng bảo trì theo Microservices Bounded Context

& Clean Architecture [CONFIRMED]......................................................................................................251

---

<!-- pdf-page: 28 -->
#### [Trang 28 / 687]

Bảng 155 . Đặc tả phi chức năng NFR-TEST-001 – Khả năng kiểm thử độc lập và tự động hóa (Automated

Testability)..............................................................................................................................................251

Bảng 156 . Đặc tả phi chức năng NFR-USAB-001 – Khả năng sử dụng và nhất quán ngôn ngữ giao diện

(Usability & UX Consistency)..................................................................................................................252

Bảng 157 . Đặc tả phi chức năng NFR-ACC-001 – Khả năng tiếp cận giao diện theo chuẩn WCAG 2.1 AA

(Accessibility)..........................................................................................................................................252

Bảng 158 . Đặc tả phi chức năng NFR-COMP-001 – Khả năng tương thích trình duyệt và thiết bị (Browser

Compatibility).........................................................................................................................................252

Bảng 159 . Đặc tả phi chức năng NFR-INT-001 – Khả năng tích hợp chuẩn REST/OpenAPI và Webhook bảo

mật (Interoperability).............................................................................................................................253

Bảng 160 . Đặc tả phi chức năng NFR-DATA-001 – Tính toàn vẹn dữ liệu tài chính cục bộ và nhất quán phân

tán [CONFIRMED]...................................................................................................................................254

Bảng 161 . Đặc tả phi chức năng NFR-REC-001 – Khả năng sao lưu, phục hồi và Kafka Event Replay

[CONFIRMED / PROPOSED]....................................................................................................................254

Bảng 162 . Đặc tả phi chức năng NFR-OBS-001 – Khả năng giám sát phân tán (Observability, Tracing &

Broker Lag) [CONFIRMED]......................................................................................................................255

Bảng 163 . Đặc tả phi chức năng NFR-AUD-001 – Khả năng kiểm toán bất biến đa dịch vụ (Distributed

Immutable Auditability) [CONFIRMED]................................................................................................. 255

Bảng 164 . Đặc tả phi chức năng NFR-AI-001 – Độ tin cậy và kiểm soát an toàn AI (AI Reliability & Human-

in-the-Loop) [CONFIRMED]....................................................................................................................256

Bảng 165 . Đặc tả phi chức năng NFR-ISO-001 – Cách ly dữ liệu đa tổ chức xuyên Microservices (Multi-

tenant Isolation) [CONFIRMED].............................................................................................................256

Bảng 166 . Đặc tả phi chức năng NFR-SEC-001 – Bảo mật vòng đời phụ thuộc, Broker & Container (Security

Maintainability) [CONFIRMED].............................................................................................................. 257

Bảng 167 . Đặc tả phi chức năng NFR-DR-001 – Quản trị tính sẵn sàng SLO và phục hồi thảm họa đa dịch vụ

(Availability SLO & Restore Governance) [PROPOSED Thresholds / CONFIRMED Governance]..........257

Bảng 168 . Đặc tả phi chức năng NFR-AI-002 – Quản trị vòng đời mô hình AI, kiểm soát hồi quy và quay lui

(AI Model Lifecycle Governance) [CONFIRMED]................................................................................... 258

Bảng 169 . Phân quyền sở hữu Cơ sở dữ liệu theo từng Microservice (Database per Service Ownership) 260

Bảng 170 . Hồ sơ thực thể ENT-001 – PlatformUser (Entity Profile: platform_users)..................................262

Bảng 171 . Cấu trúc cột bảng `platform_users` (PlatformUser Columns).....................................................263

Bảng 172 . Hồ sơ thực thể ENT-002 – SubscriptionPlan (Entity Profile: subscription_plans)...................... 263

Bảng 173 . Cấu trúc cột bảng `subscription_plans` (SubscriptionPlan Columns)......................................... 264

Bảng 174 . Hồ sơ thực thể ENT-003 – Tenant (Entity Profile: tenants)........................................................ 264

Bảng 175 . Cấu trúc cột bảng `tenants` (Tenant Columns)........................................................................... 265

Bảng 176 . Hồ sơ thực thể ENT-004 – TenantSubscription (Entity Profile: tenant_subscriptions)..............265

Bảng 177 . Cấu trúc cột bảng `tenant_subscriptions` (TenantSubscription Columns).................................266

Bảng 178 . Hồ sơ thực thể ENT-005 – PlatformSetting (Entity Profile: platform_settings)......................... 266

Bảng 179 . Cấu trúc cột bảng `platform_settings` (PlatformSetting Columns)............................................ 267

Bảng 180 . Hồ sơ thực thể ENT-012 – Company (Entity Profile: companies)............................................... 268

---

<!-- pdf-page: 29 -->
#### [Trang 29 / 687]

Bảng 181 . Cấu trúc cột bảng `companies` (Company Columns).................................................................. 268

Bảng 182 . Hồ sơ thực thể ENT-013 – CompanyBranch (Entity Profile: company_branches)..................... 269

Bảng 183 . Cấu trúc cột bảng `company_branches` (CompanyBranch Columns)........................................ 269

Bảng 184 . Hồ sơ thực thể ENT-014 – Department (Entity Profile: departments)....................................... 270

Bảng 185 . Cấu trúc cột bảng `departments` (Department Columns).......................................................... 270

Bảng 186 . Hồ sơ thực thể ENT-015 – Employee (Entity Profile: employees).............................................. 271

Bảng 187 . Cấu trúc cột bảng `employees` (Employee Columns)................................................................. 272

Bảng 188 . Hồ sơ thực thể ENT-006 – User (Entity Profile: users)................................................................ 273

Bảng 189 . Cấu trúc cột bảng `users` (User Columns)................................................................................... 273

Bảng 190 . Hồ sơ thực thể ENT-007 – UserSession (Entity Profile: user_sessions)......................................275

Bảng 191 . Cấu trúc cột bảng `user_sessions` (UserSession Columns).........................................................275

Bảng 192 . Hồ sơ thực thể ENT-008 – Role (Entity Profile: roles)................................................................. 276

Bảng 193 . Cấu trúc cột bảng `roles` (Role Columns).................................................................................... 276

Bảng 194 . Hồ sơ thực thể ENT-009 – Permission (Entity Profile: permissions)...........................................277

Bảng 195 . Cấu trúc cột bảng `permissions` (Permission Columns)..............................................................277

Bảng 196 . Hồ sơ thực thể ENT-010 – UserRole (Entity Profile: user_roles)................................................ 277

Bảng 197 . Cấu trúc cột bảng `user_roles` (UserRole Columns)................................................................... 278

Bảng 198 . Hồ sơ thực thể ENT-011 – RolePermission (Entity Profile: role_permissions)...........................278

Bảng 199 . Cấu trúc cột bảng `role_permissions` (RolePermission Columns)..............................................278

Bảng 200 . Hồ sơ thực thể ENT-016 – BudgetPeriod (Entity Profile: budget_periods)................................ 279

Bảng 201 . Cấu trúc cột bảng `budget_periods` (BudgetPeriod Columns)................................................... 279

Bảng 202 . Hồ sơ thực thể ENT-017 – Budget (Entity Profile: budgets)........................................................280

Bảng 203 . Cấu trúc cột bảng `budgets` (Budget Columns)...........................................................................280

Bảng 204 . Hồ sơ thực thể ENT-018 – BudgetAllocation (Entity Profile: budget_allocations).....................281

Bảng 205 . Cấu trúc cột bảng `budget_allocations` (BudgetAllocation Columns)........................................282

Bảng 206 . Hồ sơ thực thể ENT-019 – BudgetTransaction (Entity Profile: budget_transactions)................282

Bảng 207 . Cấu trúc cột bảng `budget_transactions` (BudgetTransaction Columns)...................................282

Bảng 208 . Hồ sơ thực thể ENT-095 – AnalyticsSpendProjection (Entity Profile: analytics_spend_projections)

................................................................................................................................................................283

Bảng 209 . Cấu trúc cột bảng `analytics_spend_projections` (AnalyticsSpendProjection Columns)...........283

Bảng 210 . Hồ sơ thực thể ENT-020 – Supplier (Entity Profile: suppliers).................................................... 284

Bảng 211 . Cấu trúc cột bảng `suppliers` (Supplier Columns)....................................................................... 285

Bảng 212 . Hồ sơ thực thể ENT-021 – SupplierMember (Entity Profile: supplier_members)......................286

Bảng 213 . Cấu trúc cột bảng `supplier_members` (SupplierMember Columns).........................................286

Bảng 214 . Hồ sơ thực thể ENT-022 – SupplierContact (Entity Profile: supplier_contacts).........................287

Bảng 215 . Cấu trúc cột bảng `supplier_contacts` (SupplierContact Columns)............................................ 287

Bảng 216 . Hồ sơ thực thể ENT-023 – SupplierAddress (Entity Profile: supplier_addresses)...................... 287

---

<!-- pdf-page: 30 -->
#### [Trang 30 / 687]

Bảng 217 . Cấu trúc cột bảng `supplier_addresses` (SupplierAddress Columns)......................................... 288

Bảng 218 . Hồ sơ thực thể ENT-024 – SupplierDocument (Entity Profile: supplier_documents)................ 288

Bảng 219 . Cấu trúc cột bảng `supplier_documents` (SupplierDocument Columns)................................... 289

Bảng 220 . Hồ sơ thực thể ENT-025 – SupplierVerification (Entity Profile: supplier_verifications).............289

Bảng 221 . Cấu trúc cột bảng `supplier_verifications` (SupplierVerification Columns)................................290

Bảng 222 . Hồ sơ thực thể ENT-026 – BuyerSupplier (Entity Profile: buyer_suppliers)...............................290

Bảng 223 . Cấu trúc cột bảng `buyer_suppliers` (BuyerSupplier Columns).................................................. 291

Bảng 224 . Hồ sơ thực thể ENT-027 – SupplierInvitation (Entity Profile: supplier_invitations)...................291

Bảng 225 . Cấu trúc cột bảng `supplier_invitations` (SupplierInvitation Columns)......................................292

Bảng 226 . Hồ sơ thực thể ENT-028 – SupplierCategory (Entity Profile: supplier_categories)....................293

Bảng 227 . Cấu trúc cột bảng `supplier_categories` (SupplierCategory Columns).......................................293

Bảng 228 . Hồ sơ thực thể ENT-029 – SupplierEvaluation (Entity Profile: supplier_evaluations)................293

Bảng 229 . Cấu trúc cột bảng `supplier_evaluations` (SupplierEvaluation Columns)...................................294

Bảng 230 . Hồ sơ thực thể ENT-030 – SupplierPerformanceRecord (Entity Profile:

supplier_performance_records)............................................................................................................294

Bảng 231 . Cấu trúc cột bảng `supplier_performance_records` (SupplierPerformanceRecord Columns).. 295

Bảng 232 . Hồ sơ thực thể ENT-031 – CatalogCategory (Entity Profile: catalog_categories).......................296

Bảng 233 . Cấu trúc cột bảng `catalog_categories` (CatalogCategory Columns)..........................................296

Bảng 234 . Hồ sơ thực thể ENT-032 – ProductUnit (Entity Profile: product_units)..................................... 297

Bảng 235 . Cấu trúc cột bảng `product_units` (ProductUnit Columns)........................................................ 297

Bảng 236 . Hồ sơ thực thể ENT-033 – CatalogItem (Entity Profile: catalog_items)......................................298

Bảng 237 . Cấu trúc cột bảng `catalog_items` (CatalogItem Columns).........................................................298

Bảng 238 . Hồ sơ thực thể ENT-034 – ItemAttributeValue (Entity Profile: item_attribute_values)............299

Bảng 239 . Cấu trúc cột bảng `item_attribute_values` (ItemAttributeValue Columns)...............................300

Bảng 240 . Hồ sơ thực thể ENT-035 – SupplierCatalogItem (Entity Profile: supplier_catalog_items).........300

Bảng 241 . Cấu trúc cột bảng `supplier_catalog_items` (SupplierCatalogItem Columns)............................300

Bảng 242 . Hồ sơ thực thể ENT-038 – PurchaseRequisition (Entity Profile: purchase_requisitions)...........302

Bảng 243 . Cấu trúc cột bảng `purchase_requisitions` (PurchaseRequisition Columns)..............................302

Bảng 244 . Hồ sơ thực thể ENT-039 – PurchaseRequisitionItem (Entity Profile: purchase_requisition_items)304

Bảng 245 . Cấu trúc cột bảng `purchase_requisition_items` (PurchaseRequisitionItem Columns).............304

Bảng 246 . Hồ sơ thực thể ENT-036 – PurchasePlan (Entity Profile: purchase_plans).................................305

Bảng 247 . Cấu trúc cột bảng `purchase_plans` (PurchasePlan Columns)....................................................305

Bảng 248 . Hồ sơ thực thể ENT-037 – PurchasePlanItem (Entity Profile: purchase_plan_items)................306

Bảng 249 . Cấu trúc cột bảng `purchase_plan_items` (PurchasePlanItem Columns)...................................307

Bảng 250 . Hồ sơ thực thể ENT-040 – ApprovalWorkflow (Entity Profile: approval_workflows)................308

Bảng 251 . Cấu trúc cột bảng `approval_workflows` (ApprovalWorkflow Columns)...................................309

---

<!-- pdf-page: 31 -->
#### [Trang 31 / 687]

Bảng 252 . Hồ sơ thực thể ENT-041 – ApprovalWorkflowVersion (Entity Profile:

approval_workflow_versions)............................................................................................................... 309

Bảng 253 . Cấu trúc cột bảng `approval_workflow_versions` (ApprovalWorkflowVersion Columns).........310

Bảng 254 . Hồ sơ thực thể ENT-042 – ApprovalStep (Entity Profile: approval_steps)................................. 310

Bảng 255 . Cấu trúc cột bảng `approval_steps` (ApprovalStep Columns).................................................... 310

Bảng 256 . Hồ sơ thực thể ENT-043 – ApprovalRule (Entity Profile: approval_rules)..................................311

Bảng 257 . Cấu trúc cột bảng `approval_rules` (ApprovalRule Columns).....................................................311

Bảng 258 . Hồ sơ thực thể ENT-044 – ApprovalRequest (Entity Profile: approval_requests)......................312

Bảng 259 . Cấu trúc cột bảng `approval_requests` (ApprovalRequest Columns).........................................312

Bảng 260 . Hồ sơ thực thể ENT-045 – ApprovalAssignee (Entity Profile: approval_assignees)...................313

Bảng 261 . Cấu trúc cột bảng `approval_assignees` (ApprovalAssignee Columns)...................................... 313

Bảng 262 . Hồ sơ thực thể ENT-046 – ApprovalAction (Entity Profile: approval_actions)...........................314

Bảng 263 . Cấu trúc cột bảng `approval_actions` (ApprovalAction Columns)..............................................315

Bảng 264 . Hồ sơ thực thể ENT-047 – ApprovalDelegation (Entity Profile: approval_delegations)............ 315

Bảng 265 . Cấu trúc cột bảng `approval_delegations` (ApprovalDelegation Columns)............................... 315

Bảng 266 . Hồ sơ thực thể ENT-048 – RFQ (Entity Profile: rfqs)................................................................... 317

Bảng 267 . Cấu trúc cột bảng `rfqs` (RFQ Columns)...................................................................................... 317

Bảng 268 . Hồ sơ thực thể ENT-049 – RFQVersion (Entity Profile: rfq_versions).........................................319

Bảng 269 . Cấu trúc cột bảng `rfq_versions` (RFQVersion Columns)............................................................319

Bảng 270 . Hồ sơ thực thể ENT-050 – RFQItem (Entity Profile: rfq_items).................................................. 319

Bảng 271 . Cấu trúc cột bảng `rfq_items` (RFQItem Columns)..................................................................... 320

Bảng 272 . Hồ sơ thực thể ENT-051 – RFQSupplier (Entity Profile: rfq_suppliers).......................................320

Bảng 273 . Cấu trúc cột bảng `rfq_suppliers` (RFQSupplier Columns)..........................................................320

Bảng 274 . Hồ sơ thực thể ENT-052 – RFQClarification (Entity Profile: rfq_clarifications).......................... 321

Bảng 275 . Cấu trúc cột bảng `rfq_clarifications` (RFQClarification Columns)............................................. 321

Bảng 276 . Hồ sơ thực thể ENT-053 – Quotation (Entity Profile: quotations)..............................................322

Bảng 277 . Cấu trúc cột bảng `quotations` (Quotation Columns).................................................................323

Bảng 278 . Hồ sơ thực thể ENT-054 – QuotationVersion (Entity Profile: quotation_versions)................... 323

Bảng 279 . Cấu trúc cột bảng `quotation_versions` (QuotationVersion Columns)...................................... 324

Bảng 280 . Hồ sơ thực thể ENT-055 – QuotationItem (Entity Profile: quotation_items).............................324

Bảng 281 . Cấu trúc cột bảng `quotation_items` (QuotationItem Columns)................................................325

Bảng 282 . Hồ sơ thực thể ENT-056 – EvaluationCriteria (Entity Profile: evaluation_criteria).................... 326

Bảng 283 . Cấu trúc cột bảng `evaluation_criteria` (EvaluationCriteria Columns)....................................... 327

Bảng 284 . Hồ sơ thực thể ENT-057 – QuotationEvaluation (Entity Profile: quotation_evaluations)......... 327

Bảng 285 . Cấu trúc cột bảng `quotation_evaluations` (QuotationEvaluation Columns)............................ 328

Bảng 286 . Hồ sơ thực thể ENT-058 – SupplierAward (Entity Profile: supplier_awards)............................. 329

Bảng 287 . Cấu trúc cột bảng `supplier_awards` (SupplierAward Columns)................................................ 329

---

<!-- pdf-page: 32 -->
#### [Trang 32 / 687]

Bảng 288 . Hồ sơ thực thể ENT-059 – SupplierAwardItem (Entity Profile: supplier_award_items)............330

Bảng 289 . Cấu trúc cột bảng `supplier_award_items` (SupplierAwardItem Columns)...............................330

Bảng 290 . Hồ sơ thực thể ENT-062 – PurchaseOrder (Entity Profile: purchase_orders)............................ 332

Bảng 291 . Cấu trúc cột bảng `purchase_orders` (PurchaseOrder Columns)............................................... 333

Bảng 292 . Hồ sơ thực thể ENT-063 – PurchaseOrderItem (Entity Profile: purchase_order_items)...........334

Bảng 293 . Cấu trúc cột bảng `purchase_order_items` (PurchaseOrderItem Columns)..............................334

Bảng 294 . Hồ sơ thực thể ENT-064 – PurchaseOrderRevision (Entity Profile: purchase_order_revisions)336

Bảng 295 . Cấu trúc cột bảng `purchase_order_revisions` (PurchaseOrderRevision Columns)...................336

Bảng 296 . Hồ sơ thực thể ENT-060 – Contract (Entity Profile: contracts)...................................................336

Bảng 297 . Cấu trúc cột bảng `contracts` (Contract Columns)......................................................................337

Bảng 298 . Hồ sơ thực thể ENT-061 – ContractVersion (Entity Profile: contract_versions).........................338

Bảng 299 . Cấu trúc cột bảng `contract_versions` (ContractVersion Columns)............................................338

Bảng 300 . Hồ sơ thực thể ENT-065 – GoodsReceipt (Entity Profile: goods_receipts).................................339

Bảng 301 . Cấu trúc cột bảng `goods_receipts` (GoodsReceipt Columns)....................................................340

Bảng 302 . Hồ sơ thực thể ENT-066 – GoodsReceiptItem (Entity Profile: goods_receipt_items)................340

Bảng 303 . Cấu trúc cột bảng `goods_receipt_items` (GoodsReceiptItem Columns)...................................341

Bảng 304 . Hồ sơ thực thể ENT-096 – POReceivingSnapshot (Entity Profile: po_receiving_snapshots)..... 341

Bảng 305 . Cấu trúc cột bảng `po_receiving_snapshots` (POReceivingSnapshot Columns)........................ 342

Bảng 306 . Hồ sơ thực thể ENT-067 – QualityInspection (Entity Profile: quality_inspections)....................342

Bảng 307 . Cấu trúc cột bảng `quality_inspections` (QualityInspection Columns).......................................343

Bảng 308 . Hồ sơ thực thể ENT-068 – QualityInspectionItem (Entity Profile: quality_inspection_items)...344

Bảng 309 . Cấu trúc cột bảng `quality_inspection_items` (QualityInspectionItem Columns)......................344

Bảng 310 . Hồ sơ thực thể ENT-069 – PurchaseReturn (Entity Profile: purchase_returns)......................... 345

Bảng 311 . Cấu trúc cột bảng `purchase_returns` (PurchaseReturn Columns)............................................ 345

Bảng 312 . Hồ sơ thực thể ENT-070 – PurchaseReturnItem (Entity Profile: purchase_return_items)........ 346

Bảng 313 . Cấu trúc cột bảng `purchase_return_items` (PurchaseReturnItem Columns)........................... 346

Bảng 314 . Hồ sơ thực thể ENT-071 – SupplierInvoice (Entity Profile: supplier_invoices)...........................347

Bảng 315 . Cấu trúc cột bảng `supplier_invoices` (SupplierInvoice Columns)..............................................348

Bảng 316 . Hồ sơ thực thể ENT-072 – InvoiceItem (Entity Profile: invoice_items)...................................... 349

Bảng 317 . Cấu trúc cột bảng `invoice_items` (InvoiceItem Columns)......................................................... 349

Bảng 318 . Hồ sơ thực thể ENT-073 – InvoiceMatching (Entity Profile: invoice_matchings).......................350

Bảng 319 . Cấu trúc cột bảng `invoice_matchings` (InvoiceMatching Columns)..........................................350

Bảng 320 . Hồ sơ thực thể ENT-093 – POMatchSnapshot (Entity Profile: po_match_snapshots)...............351

Bảng 321 . Cấu trúc cột bảng `po_match_snapshots` (POMatchSnapshot Columns)..................................352

Bảng 322 . Hồ sơ thực thể ENT-094 – GRAcceptedSnapshot (Entity Profile: gr_accepted_snapshots)...... 352

Bảng 323 . Cấu trúc cột bảng `gr_accepted_snapshots` (GRAcceptedSnapshot Columns)......................... 353

---

<!-- pdf-page: 33 -->
#### [Trang 33 / 687]

Bảng 324 . Hồ sơ thực thể ENT-074 – PaymentRequest (Entity Profile: payment_requests)......................353

Bảng 325 . Cấu trúc cột bảng `payment_requests` (PaymentRequest Columns).........................................353

Bảng 326 . Hồ sơ thực thể ENT-075 – Payment (Entity Profile: payments)..................................................354

Bảng 327 . Cấu trúc cột bảng `payments` (Payment Columns).....................................................................355

Bảng 328 . Hồ sơ thực thể ENT-076 – PaymentAllocation (Entity Profile: payment_allocations)............... 356

Bảng 329 . Cấu trúc cột bảng `payment_allocations` (PaymentAllocation Columns)..................................356

Bảng 330 . Hồ sơ thực thể ENT-077 – Document (Entity Profile: documents).............................................357

Bảng 331 . Cấu trúc cột bảng `documents` (Document Columns)................................................................357

Bảng 332 . Hồ sơ thực thể ENT-078 – DocumentVersion (Entity Profile: document_versions).................. 358

Bảng 333 . Cấu trúc cột bảng `document_versions` (DocumentVersion Columns)..................................... 359

Bảng 334 . Hồ sơ thực thể ENT-079 – DocumentLink (Entity Profile: document_links)...............................359

Bảng 335 . Cấu trúc cột bảng `document_links` (DocumentLink Columns)..................................................359

Bảng 336 . Hồ sơ thực thể ENT-080 – DocumentAccessLog (Entity Profile: document_access_logs).........360

Bảng 337 . Cấu trúc cột bảng `document_access_logs` (DocumentAccessLog Columns)............................360

Bảng 338 . Hồ sơ thực thể ENT-081 – NotificationTemplate (Entity Profile: notification_templates)........ 361

Bảng 339 . Cấu trúc cột bảng `notification_templates` (NotificationTemplate Columns)........................... 361

Bảng 340 . Hồ sơ thực thể ENT-082 – Notification (Entity Profile: notifications).........................................362

Bảng 341 . Cấu trúc cột bảng `notifications` (Notification Columns)............................................................362

Bảng 342 . Hồ sơ thực thể ENT-083 – DocumentExtraction (Entity Profile: document_extractions)..........364

Bảng 343 . Cấu trúc cột bảng `document_extractions` (DocumentExtraction Columns).............................365

Bảng 344 . Hồ sơ thực thể ENT-084 – AIConversation (Entity Profile: ai_conversations)............................366

Bảng 345 . Cấu trúc cột bảng `ai_conversations` (AIConversation Columns)...............................................366

Bảng 346 . Hồ sơ thực thể ENT-085 – AIMessage (Entity Profile: ai_messages)..........................................366

Bảng 347 . Cấu trúc cột bảng `ai_messages` (AIMessage Columns).............................................................367

Bảng 348 . Hồ sơ thực thể ENT-086 – AIAnalysis (Entity Profile: ai_analyses).............................................367

Bảng 349 . Cấu trúc cột bảng `ai_analyses` (AIAnalysis Columns)................................................................368

Bảng 350 . Hồ sơ thực thể ENT-087 – AIModelUsage (Entity Profile: ai_model_usages)............................368

Bảng 351 . Cấu trúc cột bảng `ai_model_usages` (AIModelUsage Columns)...............................................368

Bảng 352 . Hồ sơ thực thể ENT-088 – AuditLog (Entity Profile: audit_logs).................................................369

Bảng 353 . Cấu trúc cột bảng `audit_logs` (AuditLog Columns)....................................................................370

Bảng 354 . Hồ sơ thực thể ENT-089 – Integration (Entity Profile: integrations).......................................... 370

Bảng 355 . Cấu trúc cột bảng `integrations` (Integration Columns)............................................................. 371

Bảng 356 . Hồ sơ thực thể ENT-090 – WebhookEvent (Entity Profile: webhook_events)...........................371

Bảng 357 . Cấu trúc cột bảng `webhook_events` (WebhookEvent Columns)..............................................372

Bảng 358 . Hồ sơ thực thể ENT-091 – OutboxEvent (Entity Profile: outbox_events)...................................372

Bảng 359 . Cấu trúc cột bảng `outbox_events` (OutboxEvent Columns)......................................................373

---

<!-- pdf-page: 34 -->
#### [Trang 34 / 687]

Bảng 360 . Hồ sơ thực thể ENT-092 – ProcessedEvent (Entity Profile: processed_events).........................373

Bảng 361 . Cấu trúc cột bảng `processed_events` (ProcessedEvent Columns)............................................374

Bảng 362 . Danh mục ràng buộc toàn vẹn và chỉ mục trọng yếu (Critical Constraints & Indexes).............. 374

Bảng 363 . Chiến lược lưu trữ và vòng đời dữ liệu (Data Retention Strategy).............................................375

Bảng 364 . Hồ sơ kiến trúc dịch vụ GW-01 – Cổng truy cập API thống nhất (API Gateway) (API Gateway

(Spring Cloud Gateway))........................................................................................................................ 378

Bảng 365 . Hồ sơ kiến trúc dịch vụ SVC-01 – Dịch vụ Danh tính, Tổ chức & Quản trị nền tảng (Identity,

Organization & Governance Service).....................................................................................................379

Bảng 366 . Hồ sơ kiến trúc dịch vụ SVC-02 – Dịch vụ Quản lý và Hiệu suất Nhà cung cấp (Supplier &

Performance Service).............................................................................................................................380

Bảng 367 . Hồ sơ kiến trúc dịch vụ SVC-03 – Dịch vụ Mua sắm & Tìm nguồn cung (Procurement & Sourcing

Service)...................................................................................................................................................381

Bảng 368 . Hồ sơ kiến trúc dịch vụ SVC-04 – Dịch vụ Quy trình Phê duyệt Dùng chung (Approval Workflow

Engine Service).......................................................................................................................................382

Bảng 369 . Hồ sơ kiến trúc dịch vụ SVC-05 – Dịch vụ Đơn đặt hàng & Hợp đồng (Order & Contract Service)383

Bảng 370 . Hồ sơ kiến trúc dịch vụ SVC-06 – Dịch vụ Nhận hàng, Kiểm tra chất lượng & Trả hàng

(Warehouse Receiving & Quality Service).............................................................................................383

Bảng 371 . Hồ sơ kiến trúc dịch vụ SVC-07 – Dịch vụ Tài chính Mua sắm (Ngân sách, Hóa đơn & Thanh toán)

(Finance Service (Budget, Invoice & Payment)).................................................................................... 384

Bảng 372 . Hồ sơ kiến trúc dịch vụ SVC-08 – Dịch vụ Quản lý Tài liệu Mua sắm (Document Management

Service)...................................................................................................................................................385

Bảng 373 . Hồ sơ kiến trúc dịch vụ SVC-09 – Dịch vụ Thông báo Đa kênh (Notification Service)................ 386

Bảng 374 . Hồ sơ kiến trúc dịch vụ SVC-10 – Dịch vụ Bảng điều khiển & Phân tích Mua sắm (Dashboard &

Analytics Service)................................................................................................................................... 387

Bảng 375 . Hồ sơ kiến trúc dịch vụ SVC-11 – Dịch vụ Trợ lý Mua sắm AI (AI Procurement Service (Python +

FastAPI))................................................................................................................................................. 388

Bảng 376 . Phân lớp Clean Architecture trong mỗi Microservice (Clean Architecture Layers)....................389

Bảng 377 . Danh mục điều phối Saga và Bù trừ giao dịch phân tán (Distributed Saga Catalog)..................391

Bảng 378 . Ma trận Công cụ Đọc có Kiểm soát Quyền của Trợ lý AI (Authoritative AI Scoped Tool Matrix)393

Bảng 379 . Ma trận quyết định lựa chọn Sync REST vs RabbitMQ vs Apache Kafka (Broker Decision Matrix)395

Bảng 380 . Danh mục Hợp đồng Hàng đợi RabbitMQ (RabbitMQ Exchanges, Queues & DLQ Contracts)..395

Bảng 381 . Thiết kế Kafka Topics, Partition Key, Lưu giữ và Consumer Groups (Kafka KRaft Topology).....397

Bảng 382 . Quy chuẩn hợp đồng Header X-Tenant-Id và Signed Internal Context trên 3 Portal (Canonical X-

Tenant-Id Contract Matrix).................................................................................................................... 402

Bảng 383 . Quy chuẩn cấu trúc JSON Request và Response (Standard API Envelope).................................403

Bảng 384 . Trích yếu nhóm mã lỗi API tiêu chuẩn (Representative API Error Codes – Xem đầy đủ tại Phụ lục

J)..............................................................................................................................................................404

Bảng 385 . Đặc tả giao diện lập trình API-AUTH-001 – POST /api/v1/auth/register (API Specification)..... 404

Bảng 386 . Đặc tả giao diện lập trình API-AUTH-002 – POST /api/v1/auth/verify-email (API Specification)405

---

<!-- pdf-page: 35 -->
#### [Trang 35 / 687]

Bảng 387 . Đặc tả giao diện lập trình API-AUTH-003 – POST /api/v1/auth/login (API Specification)..........405

Bảng 388 . Đặc tả giao diện lập trình API-AUTH-004 – POST /api/v1/auth/refresh (API Specification)...... 406

Bảng 389 . Đặc tả giao diện lập trình API-AUTH-010 – POST /api/v1/auth/logout (API Specification)........406

Bảng 390 . Đặc tả giao diện lập trình API-AUTH-005 – GET /api/v1/auth/sessions (API Specification).......407

Bảng 391 . Đặc tả giao diện lập trình API-AUTH-011 – DELETE /api/v1/auth/sessions/{id} (API Specification)407

Bảng 392 . Đặc tả giao diện lập trình API-AUTH-006 – POST /api/v1/auth/password/forgot (API

Specification)..........................................................................................................................................408

Bảng 393 . Đặc tả giao diện lập trình API-AUTH-012 – POST /api/v1/auth/password/reset (API Specification)

................................................................................................................................................................408

Bảng 394 . Đặc tả giao diện lập trình API-AUTH-007 – PUT /api/v1/auth/password (API Specification).... 408

Bảng 395 . Đặc tả giao diện lập trình API-AUTH-008 – POST /api/v1/roles (API Specification)...................409

Bảng 396 . Đặc tả giao diện lập trình API-AUTH-013 – GET /api/v1/roles (API Specification)..................... 409

Bảng 397 . Đặc tả giao diện lập trình API-AUTH-014 – PUT /api/v1/roles/{id} (API Specification)..............410

Bảng 398 . Đặc tả giao diện lập trình API-AUTH-009 – PUT /api/v1/users/{userId}/roles (API Specification)410

Bảng 399 . Đặc tả giao diện lập trình API-PLAT-001 – GET /api/v1/platform/tenants (API Specification).. 411

Bảng 400 . Đặc tả giao diện lập trình API-PLAT-002 – POST /api/v1/platform/tenants (API Specification) 411

Bảng 401 . Đặc tả giao diện lập trình API-PLAT-003 – PATCH /api/v1/platform/tenants/{tenantId}/status

(API Specification).................................................................................................................................. 412

Bảng 402 . Đặc tả giao diện lập trình API-PLAT-004 – POST /api/v1/platform/subscriptions (API

Specification)..........................................................................................................................................412

Bảng 403 . Đặc tả giao diện lập trình API-PLAT-005 – PUT /api/v1/platform/settings/{key} (API Specification)

................................................................................................................................................................412

Bảng 404 . Đặc tả giao diện lập trình API-PLAT-006 – GET /api/v1/platform/metrics (API Specification).. 413

Bảng 405 . Đặc tả giao diện lập trình API-ORG-001 – PUT /api/v1/org/company (API Specification).........413

Bảng 406 . Đặc tả giao diện lập trình API-ORG-002 – POST /api/v1/org/branches (API Specification)....... 414

Bảng 407 . Đặc tả giao diện lập trình API-ORG-003 – POST /api/v1/org/departments (API Specification).414

Bảng 408 . Đặc tả giao diện lập trình API-ORG-006 – GET /api/v1/org/departments/tree (API Specification)415

Bảng 409 . Đặc tả giao diện lập trình API-ORG-004 – POST /api/v1/org/employees (API Specification).... 415

Bảng 410 . Đặc tả giao diện lập trình API-ORG-005 – PATCH /api/v1/org/employees/{employeeId} (API

Specification)..........................................................................................................................................416

Bảng 411 . Đặc tả giao diện lập trình API-BUD-001 – POST /api/v1/budgets/periods (API Specification).. 416

Bảng 412 . Đặc tả giao diện lập trình API-BUD-002 – POST /api/v1/budgets (API Specification)................417

Bảng 413 . Đặc tả giao diện lập trình API-BUD-003 – GET /api/v1/budgets/{budgetId}/availability (API

Specification)..........................................................................................................................................417

Bảng 414 . Đặc tả giao diện lập trình API-BUD-004 – POST /api/v1/budgets/{budgetId}/adjustments (API

Specification)..........................................................................................................................................418

Bảng 415 . Đặc tả giao diện lập trình API-SUP-001 – PUT /api/v1/supplier-portal/profile (API Specification)418

Bảng 416 . Đặc tả giao diện lập trình API-SUP-002 – POST /api/v1/suppliers/invitations (API Specification)419

---

<!-- pdf-page: 36 -->
#### [Trang 36 / 687]

Bảng 417 . Đặc tả giao diện lập trình API-SUP-003 – POST /api/v1/supplier-portal/invitations/accept (API

Specification)..........................................................................................................................................419

Bảng 418 . Đặc tả giao diện lập trình API-SUP-004 – POST /api/v1/supplier-portal/documents (API

Specification)..........................................................................................................................................420

Bảng 419 . Đặc tả giao diện lập trình API-SUP-005 – POST /api/v1/suppliers/{supplierId}/verifications (API

Specification)..........................................................................................................................................420

Bảng 420 . Đặc tả giao diện lập trình API-SUP-006 – PATCH /api/v1/buyer-

suppliers/{buyerSupplierId}/status (API Specification).........................................................................420

Bảng 421 . Đặc tả giao diện lập trình API-SUP-007 – GET /api/v1/buyer-suppliers (API Specification).......421

Bảng 422 . Đặc tả giao diện lập trình API-CAT-001 – POST /api/v1/catalog/categories (API Specification) 421

Bảng 423 . Đặc tả giao diện lập trình API-CAT-002 – POST /api/v1/catalog/items (API Specification)........422

Bảng 424 . Đặc tả giao diện lập trình API-CAT-003 – POST /api/v1/catalog/units (API Specification).........422

Bảng 425 . Đặc tả giao diện lập trình API-CAT-004 – POST /api/v1/catalog/supplier-items (API Specification)423

Bảng 426 . Đặc tả giao diện lập trình API-PR-001 – POST /api/v1/purchase-requisitions (API Specification)423

Bảng 427 . Đặc tả giao diện lập trình API-PR-006 – POST /api/v1/purchase-requisitions/{id}/clone (API

Specification)..........................................................................................................................................424

Bảng 428 . Đặc tả giao diện lập trình API-PR-002 – PUT /api/v1/purchase-requisitions/{prId} (API

Specification)..........................................................................................................................................424

Bảng 429 . Đặc tả giao diện lập trình API-PR-003 – POST /api/v1/purchase-requisitions/{prId}/submit (API

Specification)..........................................................................................................................................425

Bảng 430 . Đặc tả giao diện lập trình API-PR-004 – GET /api/v1/purchase-requisitions (API Specification)425

Bảng 431 . Đặc tả giao diện lập trình API-PR-005 – POST /api/v1/purchase-requisitions/{prId}/allocations

(API Specification).................................................................................................................................. 426

Bảng 432 . Đặc tả giao diện lập trình API-PLAN-001 – POST /api/v1/purchase-plans (API Specification)...426

Bảng 433 . Đặc tả giao diện lập trình API-PLAN-002 – POST /api/v1/purchase-plans/{planId}/submit (API

Specification)..........................................................................................................................................427

Bảng 434 . Đặc tả giao diện lập trình API-PLAN-003 – GET /api/v1/purchase-plans/{planId} (API

Specification)..........................................................................................................................................427

Bảng 435 . Đặc tả giao diện lập trình API-APR-001 – POST /api/v1/approval-workflows (API Specification)428

Bảng 436 . Đặc tả giao diện lập trình API-APR-002 – POST /api/v1/approval-

workflows/{workflowId}/versions/{versionId}/publish (API Specification)..........................................428

Bảng 437 . Đặc tả giao diện lập trình API-APR-003 – POST /api/v1/approvals/{requestId}/actions (API

Specification)..........................................................................................................................................429

Bảng 438 . Đặc tả giao diện lập trình API-APR-004 – POST /api/v1/approvals/{requestId}/withdraw (API

Specification)..........................................................................................................................................429

Bảng 439 . Đặc tả giao diện lập trình API-APR-005 – POST /api/v1/approval-delegations (API Specification)430

Bảng 440 . Đặc tả giao diện lập trình API-APR-006 – POST /api/v1/approvals/{requestId}/reassign (API

Specification)..........................................................................................................................................430

Bảng 441 . Đặc tả giao diện lập trình API-RFQ-001 – POST /api/v1/rfqs (API Specification)....................... 430

Bảng 442 . Đặc tả giao diện lập trình API-RFQ-002 – POST /api/v1/rfqs/{rfqId}/publish (API Specification)431

---

<!-- pdf-page: 37 -->
#### [Trang 37 / 687]

Bảng 443 . Đặc tả giao diện lập trình API-RFQ-003 – POST /api/v1/rfqs/{rfqId}/extend (API Specification)431

Bảng 444 . Đặc tả giao diện lập trình API-RFQ-004 – POST /api/v1/rfqs/{rfqId}/close (API Specification)..432

Bảng 445 . Đặc tả giao diện lập trình API-RFQ-005 – POST /api/v1/rfqs/{rfqId}/clarifications (API

Specification)..........................................................................................................................................432

Bảng 446 . Đặc tả giao diện lập trình API-QUO-001 – POST /api/v1/supplier-

portal/rfqs/{rfqId}/quotations/draft (API Specification).......................................................................433

Bảng 447 . Đặc tả giao diện lập trình API-QUO-002 – POST /api/v1/supplier-

portal/quotations/{quotationId}/submit (API Specification)................................................................433

Bảng 448 . Đặc tả giao diện lập trình API-QUO-003 – POST /api/v1/supplier-

portal/quotations/{quotationId}/withdraw (API Specification)............................................................434

Bảng 449 . Đặc tả giao diện lập trình API-QUO-004 – GET /api/v1/rfqs/{rfqId}/quotations (API Specification)434

Bảng 450 . Đặc tả giao diện lập trình API-EVAL-001 – GET /api/v1/rfqs/{rfqId}/evaluation-matrix (API

Specification)..........................................................................................................................................435

Bảng 451 . Đặc tả giao diện lập trình API-EVAL-004 – PUT /api/v1/rfqs/{rfqId}/criteria (API Specification)435

Bảng 452 . Đặc tả giao diện lập trình API-EVAL-002 – POST /api/v1/rfqs/{rfqId}/evaluations (API

Specification)..........................................................................................................................................436

Bảng 453 . Đặc tả giao diện lập trình API-EVAL-003 – POST /api/v1/rfqs/{rfqId}/awards (API Specification)436

Bảng 454 . Đặc tả giao diện lập trình API-PO-001 – POST /api/v1/purchase-orders (API Specification).....437

Bảng 455 . Đặc tả giao diện lập trình API-PO-002 – POST /api/v1/purchase-orders/{poId}/issue (API

Specification)..........................................................................................................................................437

Bảng 456 . Đặc tả giao diện lập trình API-PO-003 – POST /api/v1/supplier-portal/purchase-

orders/{poId}/acknowledge (API Specification)....................................................................................438

Bảng 457 . Đặc tả giao diện lập trình API-PO-004 – PUT /api/v1/purchase-orders/{poId}/revisions (API

Specification)..........................................................................................................................................438

Bảng 458 . Đặc tả giao diện lập trình API-PO-005 – GET /api/v1/purchase-orders/{poId} (API Specification)439

Bảng 459 . Đặc tả giao diện lập trình API-CON-001 – POST /api/v1/contracts (API Specification)..............439

Bảng 460 . Đặc tả giao diện lập trình API-CON-002 – POST /api/v1/contracts/{contractId}/activate (API

Specification)..........................................................................................................................................440

Bảng 461 . Đặc tả giao diện lập trình API-CON-003 – POST /api/v1/contracts/{contractId}/amendments

(API Specification).................................................................................................................................. 440

Bảng 462 . Đặc tả giao diện lập trình API-CON-004 – POST /api/v1/contracts/{contractId}/terminate (API

Specification)..........................................................................................................................................440

Bảng 463 . Đặc tả giao diện lập trình API-CON-005 – GET /api/v1/contracts/expiring (API Specification). 441

Bảng 464 . Đặc tả giao diện lập trình API-GR-001 – POST /api/v1/goods-receipts (API Specification)........441

Bảng 465 . Đặc tả giao diện lập trình API-GR-002 – POST /api/v1/goods-receipts/{grId}/quality-inspection

(API Specification).................................................................................................................................. 442

Bảng 466 . Đặc tả giao diện lập trình API-GR-003 – POST /api/v1/goods-receipts/{grId}/confirm (API

Specification)..........................................................................................................................................442

Bảng 467 . Đặc tả giao diện lập trình API-GR-004 – POST /api/v1/purchase-returns (API Specification)....443

Bảng 468 . Đặc tả giao diện lập trình API-INV-001 – POST /api/v1/invoices (API Specification)................. 443

---

<!-- pdf-page: 38 -->
#### [Trang 38 / 687]

Bảng 469 . Đặc tả giao diện lập trình API-INV-002 – POST /api/v1/invoices/extract-ocr (API Specification)444

Bảng 470 . Đặc tả giao diện lập trình API-INV-003 – POST /api/v1/invoices/{invoiceId}/three-way-match

(API Specification).................................................................................................................................. 444

Bảng 471 . Đặc tả giao diện lập trình API-INV-004 – POST /api/v1/invoices/{invoiceId}/resolve-discrepancy

(API Specification).................................................................................................................................. 445

Bảng 472 . Đặc tả giao diện lập trình API-INV-005 – POST /api/v1/invoices/{invoiceId}/submit-approval (API

Specification)..........................................................................................................................................445

Bảng 473 . Đặc tả giao diện lập trình API-PAY-001 – POST /api/v1/payment-requests (API Specification) 446

Bảng 474 . Đặc tả giao diện lập trình API-PAY-002 – POST /api/v1/payments (API Specification)..............446

Bảng 475 . Đặc tả giao diện lập trình API-PAY-003 – POST /api/v1/payments/{paymentId}/confirm-

settlement (API Specification)............................................................................................................... 447

Bảng 476 . Đặc tả giao diện lập trình API-PAY-004 – POST /api/v1/webhooks/payments/{providerCode}

(API Specification).................................................................................................................................. 447

Bảng 477 . Đặc tả giao diện lập trình API-DOC-001 – POST /api/v1/documents (API Specification)...........448

Bảng 478 . Đặc tả giao diện lập trình API-DOC-002 – POST /api/v1/documents/{documentId}/links (API

Specification)..........................................................................................................................................448

Bảng 479 . Đặc tả giao diện lập trình API-DOC-003 – GET /api/v1/documents/{documentId}/download-url

(API Specification).................................................................................................................................. 449

Bảng 480 . Đặc tả giao diện lập trình API-NOTI-001 – GET /api/v1/notifications (API Specification)..........449

Bảng 481 . Đặc tả giao diện lập trình API-NOTI-002 – PATCH /api/v1/notifications/{notificationId}/read (API

Specification)..........................................................................................................................................450

Bảng 482 . Đặc tả giao diện lập trình API-NOTI-004 – POST /api/v1/notifications/read-all (API Specification)450

Bảng 483 . Đặc tả giao diện lập trình API-NOTI-003 – PUT /api/v1/notification-templates/{templateCode}

(API Specification).................................................................................................................................. 451

Bảng 484 . Đặc tả giao diện lập trình API-PERF-001 – GET /api/v1/buyer-

suppliers/{buyerSupplierId}/performance (API Specification)............................................................. 451

Bảng 485 . Đặc tả giao diện lập trình API-PERF-002 – POST /api/v1/buyer-

suppliers/{buyerSupplierId}/evaluations (API Specification)................................................................452

Bảng 486 . Đặc tả giao diện lập trình API-ANA-001 – GET /api/v1/analytics/dashboard (API Specification)452

Bảng 487 . Đặc tả giao diện lập trình API-ANA-002 – GET /api/v1/analytics/reports (API Specification)....453

Bảng 488 . Đặc tả giao diện lập trình API-AI-001 – POST /api/v1/ai/chat (API Specification)......................453

Bảng 489 . Đặc tả giao diện lập trình API-AI-002 – POST /api/v1/ai/draft-assistant (API Specification)..... 454

Bảng 490 . Đặc tả giao diện lập trình API-AI-003 – POST /api/v1/ai/summarize (API Specification)...........454

Bảng 491 . Đặc tả giao diện lập trình API-AI-004 – POST /api/v1/ai/analyze (API Specification)................ 455

Bảng 492 . Đặc tả giao diện lập trình API-AUD-001 – GET /api/v1/audit-logs (API Specification)...............455

Bảng 493 . Đặc tả giao diện lập trình API-AUD-002 – GET /api/v1/admin/ai-usage (API Specification)......456

Bảng 494 . Đặc tả giao diện lập trình API-AUD-003 – POST /api/v1/admin/integrations (API Specification)456

Bảng 495 . Danh mục 13 Hợp đồng Internal REST API giữa các Microservices (Internal API Catalogue).... 457

---

<!-- pdf-page: 39 -->
#### [Trang 39 / 687]

Bảng 496 . Đặc tả ca kiểm thử TC-AUTH-001 – Đăng ký tài khoản Supplier mới thành công (Happy Path)

(Test Case Specification)........................................................................................................................ 462

Bảng 497 . Đặc tả ca kiểm thử TC-AUTH-002 – Đăng ký thất bại khi mật khẩu yếu hoặc email sai định dạng

(Test Case Specification)........................................................................................................................ 462

Bảng 498 . Đặc tả ca kiểm thử TC-AUTH-003 – Xác minh email thành công và chặn token hết hạn (Test Case

Specification)..........................................................................................................................................462

Bảng 499 . Đặc tả ca kiểm thử TC-AUTH-004 – Đăng nhập thành công cấp JWT gắn ngữ cảnh Tenant chính

xác (Test Case Specification)..................................................................................................................463

Bảng 500 . Đặc tả ca kiểm thử TC-AUTH-005 – Khóa tài khoản tạm thời sau 5 lần đăng nhập sai mật khẩu

(Test Case Specification)........................................................................................................................ 463

Bảng 501 . Đặc tả ca kiểm thử TC-AUTH-006 – Refresh Token Rotation và phát hiện tái sử dụng token cũ

(Test Case Specification)........................................................................................................................ 464

Bảng 502 . Đặc tả ca kiểm thử TC-AUTH-007 – Đặt lại mật khẩu thành công vô hiệu hóa mọi phiên cũ (Test

Case Specification)................................................................................................................................. 464

Bảng 503 . Đặc tả ca kiểm thử TC-AUTH-008 – Đổi mật khẩu thất bại khi sai mật khẩu hiện tại (Test Case

Specification)..........................................................................................................................................464

Bảng 504 . Đặc tả ca kiểm thử TC-AUTH-009 – Gán quyền RBAC và kiểm tra chặn thao tác không đủ quyền

(403) (Test Case Specification)...............................................................................................................465

Bảng 505 . Đặc tả ca kiểm thử TC-AUTH-010 – Bắt buộc xác thực đa yếu tố (MFA) cho tài khoản Platform

Admin và kiểm toán Break-glass (Test Case Specification)...................................................................465

Bảng 506 . Đặc tả ca kiểm thử TC-PLAT-001 – Platform Admin tạo Tenant mới thành công (Test Case

Specification)..........................................................................................................................................465

Bảng 507 . Đặc tả ca kiểm thử TC-PLAT-002 – Tạm ngừng Tenant chặn ngay lập tức người dùng đang thao

tác (Test Case Specification).................................................................................................................. 466

Bảng 508 . Đặc tả ca kiểm thử TC-PLAT-003 – Gia hạn gói thuê bao Tenant thành công (Test Case

Specification)..........................................................................................................................................466

Bảng 509 . Đặc tả ca kiểm thử TC-PLAT-004 – Chặn tạo thêm User khi Tenant chạm giới hạn `max_users`

(Test Case Specification)........................................................................................................................ 466

Bảng 510 . Đặc tả ca kiểm thử TC-PLAT-005 – Platform Metrics không làm lộ dữ liệu giao dịch nhạy cảm

của Tenant (Test Case Specification)..................................................................................................... 467

Bảng 511 . Đặc tả ca kiểm thử TC-ORG-001 – Cập nhật thông tin công ty và thêm chi nhánh nhận hàng

(Test Case Specification)........................................................................................................................ 467

Bảng 512 . Đặc tả ca kiểm thử TC-ORG-002 – Chặn tạo cây phòng ban có quan hệ vòng lặp cha-con (Test

Case Specification)................................................................................................................................. 467

Bảng 513 . Đặc tả ca kiểm thử TC-ORG-003 – Tạo nhân viên và điều chuyển phòng ban cập nhật phạm vi

dữ liệu (Test Case Specification)............................................................................................................468

Bảng 514 . Đặc tả ca kiểm thử TC-BUD-001 – Tạo và mở kỳ ngân sách thành công (Test Case Specification)468

Bảng 515 . Đặc tả ca kiểm thử TC-BUD-002 – Chặn phân bổ trùng tổ hợp kỳ + phòng ban + danh mục (Test

Case Specification)................................................................................................................................. 468

Bảng 516 . Đặc tả ca kiểm thử TC-BUD-003 – Chặn gửi PR khi vượt ngân sách khả dụng (HARD_BLOCK)

(Test Case Specification)........................................................................................................................ 469

---

<!-- pdf-page: 40 -->
#### [Trang 40 / 687]

Bảng 517 . Đặc tả ca kiểm thử TC-BUD-004 – Chặn điều chỉnh giảm ngân sách thấp hơn tổng đã cam kết/sử

dụng (Test Case Specification)...............................................................................................................469

Bảng 518 . Đặc tả ca kiểm thử TC-SUP-001 – Nhà cung cấp tự đăng ký và hoàn thiện hồ sơ trước khi gắn

Buyer (Test Case Specification)..............................................................................................................470

Bảng 519 . Đặc tả ca kiểm thử TC-SUP-002 – Mời nhà cung cấp và liên kết tài khoản đã tồn tại chống trùng

hồ sơ (Test Case Specification).............................................................................................................. 470

Bảng 520 . Đặc tả ca kiểm thử TC-SUP-003 – Từ chối chấp nhận lời mời đã hết hạn hoặc bị thu hồi (Test

Case Specification)................................................................................................................................. 470

Bảng 521 . Đặc tả ca kiểm thử TC-SUP-004 – Chặn đăng ký trùng mã số thuế trong cùng quốc gia (Test Case

Specification)..........................................................................................................................................471

Bảng 522 . Đặc tả ca kiểm thử TC-SUP-005 – Tạm ngừng BuyerSupplier tại Buyer Z không ảnh hưởng Buyer

X (Test Case Specification)..................................................................................................................... 471

Bảng 523 . Đặc tả ca kiểm thử TC-SUP-006 – Buyer xem lịch sử giao dịch NCC chỉ thấy dữ liệu của chính

mình (Test Case Specification)...............................................................................................................471

Bảng 524 . Đặc tả ca kiểm thử TC-CAT-001 – Buyer tạo danh mục nội bộ và bị chặn sửa danh mục Shared

Platform (Test Case Specification).........................................................................................................472

Bảng 525 . Đặc tả ca kiểm thử TC-CAT-002 – Quản lý đơn vị tính và thuộc tính kỹ thuật CatalogItem (Test

Case Specification)................................................................................................................................. 472

Bảng 526 . Đặc tả ca kiểm thử TC-CAT-003 – Liên kết Supplier với sản phẩm và tra cứu giá tham khảo (Test

Case Specification)................................................................................................................................. 472

Bảng 527 . Đặc tả ca kiểm thử TC-PR-001 – Tạo PR nhiều mặt hàng, sao chép PR và hủy bản nháp (Test

Case Specification)................................................................................................................................. 473

Bảng 528 . Đặc tả ca kiểm thử TC-PR-002 – Chặn gửi PR rỗng (0 mặt hàng) hoặc thiếu lý do mua khẩn cấp

(Test Case Specification)........................................................................................................................ 473

Bảng 529 . Đặc tả ca kiểm thử TC-PR-003 – Gửi PR thành công giữ chỗ ngân sách và khởi tạo bước duyệt 1

(Test Case Specification)........................................................................................................................ 473

Bảng 530 . Đặc tả ca kiểm thử TC-PR-004 – Requester không xem được PR của phòng ban khác khi chỉ có

Own/Dept Scope (Test Case Specification)........................................................................................... 474

Bảng 531 . Đặc tả ca kiểm thử TC-PR-005 – Tách một PR đã duyệt thành 2 RFQ và 1 PO trực tiếp đúng số

lượng (Test Case Specification)..............................................................................................................474

Bảng 532 . Đặc tả ca kiểm thử TC-PLAN-001 – Gom nhóm nhiều PR đã duyệt vào một Kế hoạch mua sắm

(Test Case Specification)........................................................................................................................ 474

Bảng 533 . Đặc tả ca kiểm thử TC-PLAN-002 – Chặn kế hoạch mua sắm có ngày kết thúc nhỏ hơn ngày bắt

đầu (Test Case Specification).................................................................................................................475

Bảng 534 . Đặc tả ca kiểm thử TC-APR-001 – Phát hành Workflow v2 không làm hỏng PR đang duyệt trên

v1 (Test Case Specification)................................................................................................................... 475

Bảng 535 . Đặc tả ca kiểm thử TC-APR-002 – Từ chối hoặc yêu cầu chỉnh sửa PR tự động giải phóng giữ chỗ

ngân sách (Test Case Specification).......................................................................................................476

Bảng 536 . Đặc tả ca kiểm thử TC-APR-003 – Ủy quyền phê duyệt hoạt động đúng trong thời hạn hiệu lực

(Test Case Specification)........................................................................................................................ 476

Bảng 537 . Đặc tả ca kiểm thử TC-RFQ-001 – Chặn mời NCC có trạng thái PENDING_APPROVAL hoặc

SUSPENDED vào RFQ (Test Case Specification).....................................................................................476

---

<!-- pdf-page: 41 -->
#### [Trang 41 / 687]

Bảng 538 . Đặc tả ca kiểm thử TC-RFQ-002 – Gia hạn RFQ tăng phiên bản và thông báo toàn bộ NCC được

mời (Test Case Specification).................................................................................................................477

Bảng 539 . Đặc tả ca kiểm thử TC-RFQ-003 – Hủy RFQ giải phóng số lượng đã phân bổ về lại PR gốc (Test

Case Specification)................................................................................................................................. 477

Bảng 540 . Đặc tả ca kiểm thử TC-RFQ-004 – Làm rõ RFQ công khai gửi đúng tới nhóm NCC được mời (Test

Case Specification)................................................................................................................................. 477

Bảng 541 . Đặc tả ca kiểm thử TC-QUO-001 – Chặn nộp báo giá khi RFQ không cho phép chào một phần mà

thiếu dòng (Test Case Specification)......................................................................................................478

Bảng 542 . Đặc tả ca kiểm thử TC-QUO-002 – Chặn nộp hoặc sửa báo giá sau thời hạn submission_deadline

(Test Case Specification)........................................................................................................................ 478

Bảng 543 . Đặc tả ca kiểm thử TC-EVAL-001 – Chặn lưu bộ tiêu chí đánh giá có tổng trọng số khác 100%

(Test Case Specification)........................................................................................................................ 478

Bảng 544 . Đặc tả ca kiểm thử TC-EVAL-002 – Chấm điểm tự động quy đổi trọng số gắn đúng

quotation_version_id (Test Case Specification)....................................................................................479

Bảng 545 . Đặc tả ca kiểm thử TC-EVAL-003 – Trao thầu phân chia khối lượng cho nhiều NCC (Split Award)

thành công (Test Case Specification).....................................................................................................479

Bảng 546 . Đặc tả ca kiểm thử TC-PO-001 – Chặn tạo PO gắn Hợp đồng khung vượt giá trị trần hoặc hết

hạn (Test Case Specification)................................................................................................................. 479

Bảng 547 . Đặc tả ca kiểm thử TC-PO-002 – Phát hành PO thực hiện cam kết ngân sách (COMMIT) và thông

báo NCC (Test Case Specification)......................................................................................................... 480

Bảng 548 . Đặc tả ca kiểm thử TC-PO-003 – Supplier xác nhận PO đúng revision thành công (Test Case

Specification)..........................................................................................................................................480

Bảng 549 . Đặc tả ca kiểm thử TC-PO-004 – Chặn hủy PO đã có Phiếu nhận hàng (Goods Receipt) (Test Case

Specification)..........................................................................................................................................480

Bảng 550 . Đặc tả ca kiểm thử TC-CON-001 – Khởi tạo Hợp đồng khung trước PO và kích hoạt thành công

(Test Case Specification)........................................................................................................................ 481

Bảng 551 . Đặc tả ca kiểm thử TC-CON-002 – Gia hạn Hợp đồng tạo ContractVersion mới và cảnh báo sắp

hết hạn (Test Case Specification)...........................................................................................................481

Bảng 552 . Đặc tả ca kiểm thử TC-GR-001 – Nhận hàng nhiều đợt thành công cho một PO (Test Case

Specification)..........................................................................................................................................481

Bảng 553 . Đặc tả ca kiểm thử TC-GR-002 – Kiểm tra chất lượng phân tách số lượng đạt và hàng lỗi (Test

Case Specification)................................................................................................................................. 482

Bảng 554 . Đặc tả ca kiểm thử TC-GR-003 – Lập phiếu trả hàng đúng phần bị từ chối QC và chặn trả vượt

(Test Case Specification)........................................................................................................................ 482

Bảng 555 . Đặc tả ca kiểm thử TC-GR-004 – Chặn biên và số âm ràng buộc tổng số lượng QC

(`CHK_QC_SUM_QTY`: passed + failed = inspected) (Test Case Specification).................................... 482

Bảng 556 . Đặc tả ca kiểm thử TC-INV-001 – Chặn nhập trùng số hóa đơn của cùng Nhà cung cấp trong

Tenant (Test Case Specification)............................................................................................................483

Bảng 557 . Đặc tả ca kiểm thử TC-INV-002 – Đối chiếu ba bên khớp thành công khi một PO có nhiều Hóa

đơn theo các đợt GR (Test Case Specification)..................................................................................... 483

Bảng 558 . Đặc tả ca kiểm thử TC-INV-003 – Đối chiếu ba bên phát hiện sai lệch số lượng hoặc đơn giá và

giữ DISCREPANCY_HOLD (Test Case Specification)...............................................................................484

---

<!-- pdf-page: 42 -->
#### [Trang 42 / 687]

Bảng 559 . Đặc tả ca kiểm thử TC-INV-004 – Xử lý giải trình sai lệch và trình phê duyệt hóa đơn (Test Case

Specification)..........................................................................................................................................484

Bảng 560 . Đặc tả ca kiểm thử TC-INV-005 – Xác minh đồng bộ ánh xạ trạng thái giữa `SupplierInvoice`

(SM-08) và `InvoiceMatching` (ENT-073) (Test Case Specification)......................................................484

Bảng 561 . Đặc tả ca kiểm thử TC-PAY-001 – Lập yêu cầu thanh toán cho hóa đơn đã duyệt (Test Case

Specification)..........................................................................................................................................485

Bảng 562 . Đặc tả ca kiểm thử TC-PAY-002 – Thanh toán nhiều đợt một phần cho cùng một hóa đơn và cập

nhật Budget CONSUME (Test Case Specification).................................................................................485

Bảng 563 . Đặc tả ca kiểm thử TC-PAY-003 – Đối soát Webhook thanh toán thành công khi chữ ký HMAC

hợp lệ (Test Case Specification).............................................................................................................486

Bảng 564 . Đặc tả ca kiểm thử TC-DOC-001 – Tải lên tài liệu hợp lệ và quản lý phiên bản v1/v2 (Test Case

Specification)..........................................................................................................................................486

Bảng 565 . Đặc tả ca kiểm thử TC-DOC-002 – Cấp pre-signed URL tải tài liệu hợp lệ và ghi

DocumentAccessLog (Test Case Specification)......................................................................................486

Bảng 566 . Đặc tả ca kiểm thử TC-NOTI-001 – Phát thông báo In-app và Email bất đồng bộ qua RabbitMQ

và xử lý lỗi kết nối SMTP (Test Case Specification)............................................................................... 487

Bảng 567 . Đặc tả ca kiểm thử TC-NOTI-002 – Tùy biến mẫu thông báo và đánh dấu đã đọc (Test Case

Specification)..........................................................................................................................................487

Bảng 568 . Đặc tả ca kiểm thử TC-PERF-001 – Tổng hợp KPI giao hàng đúng hạn (OTD) và tỷ lệ lỗi sau khi

xác nhận GR/QC (Test Case Specification).............................................................................................487

Bảng 569 . Đặc tả ca kiểm thử TC-PERF-002 – Lưu đánh giá định kỳ và phát cảnh báo rủi ro NCC (Test Case

Specification)..........................................................................................................................................488

Bảng 570 . Đặc tả ca kiểm thử TC-ANA-001 – Dashboard trả số liệu khớp phạm vi quyền (Department

Manager chỉ thấy phòng mình) (Test Case Specification).....................................................................488

Bảng 571 . Đặc tả ca kiểm thử TC-ANA-002 – Xuất báo cáo chi tiêu định dạng XLSX/CSV hợp lệ (Test Case

Specification)..........................................................................................................................................488

Bảng 572 . Đặc tả ca kiểm thử TC-AI-001 – Trợ lý AI tra cứu dữ liệu mua sắm đúng phạm vi quyền và trả

kèm trích dẫn (Test Case Specification).................................................................................................489

Bảng 573 . Đặc tả ca kiểm thử TC-AI-002 – AI OCR lỗi hoặc trả JSON sai định dạng không làm gián đoạn

nghiệp vụ (Test Case Specification)....................................................................................................... 489

Bảng 574 . Đặc tả ca kiểm thử TC-AI-003 – AI tóm tắt hợp đồng và gợi ý soạn PR luôn yêu cầu con người

xác nhận (Test Case Specification).........................................................................................................489

Bảng 575 . Đặc tả ca kiểm thử TC-AI-004 – AI phân tích so sánh báo giá và phát hiện giá bất thường (Test

Case Specification)................................................................................................................................. 490

Bảng 576 . Đặc tả ca kiểm thử TC-AUD-001 – Xác minh Audit Log bất biến (cấm sửa/xóa) và truy vết theo

Correlation ID (Test Case Specification)................................................................................................ 490

Bảng 577 . Đặc tả ca kiểm thử TC-AUD-002 – Theo dõi AI Usage và che ẩn bí mật tích hợp Webhook (Test

Case Specification)................................................................................................................................. 490

Bảng 578 . Đặc tả ca kiểm thử TC-SEC-001 – Chống truy cập dữ liệu chéo Tenant (Cross-Tenant IDOR) (Test

Case Specification)................................................................................................................................. 491

Bảng 579 . Đặc tả ca kiểm thử TC-SEC-002 – Chống Supplier xem báo giá đối thủ hoặc RFQ không được mời

(Test Case Specification)........................................................................................................................ 491

---

<!-- pdf-page: 43 -->
#### [Trang 43 / 687]

Bảng 580 . Đặc tả ca kiểm thử TC-SEC-004 – Chống tự phê duyệt trái phép (kể cả qua ủy quyền hoặc thao

tác trực tiếp) (Test Case Specification)..................................................................................................492

Bảng 581 . Đặc tả ca kiểm thử TC-SEC-006 – Chống tải tệp độc hại giả mạo phần mở rộng (Malicious File

Upload) (Test Case Specification).......................................................................................................... 492

Bảng 582 . Đặc tả ca kiểm thử TC-SEC-007 – Chống giả mạo chữ ký Webhook thanh toán (Test Case

Specification)..........................................................................................................................................492

Bảng 583 . Đặc tả ca kiểm thử TC-SEC-008 – Chống tấn công Prompt Injection yêu cầu AI tiết lộ dữ liệu trái

phép (Test Case Specification)...............................................................................................................493

Bảng 584 . Đặc tả ca kiểm thử TC-SEC-009 – Chống AI Tool Calling vượt quyền thực hiện phê duyệt/thanh

toán (Test Case Specification)................................................................................................................493

Bảng 585 . Đặc tả ca kiểm thử TC-CONC-001 – Đồng thời gửi cùng một PR (Double-click Submit PR) (Test

Case Specification)................................................................................................................................. 493

Bảng 586 . Đặc tả ca kiểm thử TC-CONC-002 – Hai người cùng phê duyệt bước ANY_ONE đồng thời (Test

Case Specification)................................................................................................................................. 494

Bảng 587 . Đặc tả ca kiểm thử TC-CONC-003 – Chỉnh sửa PR đúng lúc đang ở trạng thái chờ phê duyệt (Test

Case Specification)................................................................................................................................. 494

Bảng 588 . Đặc tả ca kiểm thử TC-CONC-004 – Hai PR cạnh tranh số dư ngân sách khả dụng cuối cùng (Test

Case Specification)................................................................................................................................. 494

Bảng 589 . Đặc tả ca kiểm thử TC-CONC-005 – Hai nhân viên mua sắm cùng tách toàn bộ số lượng của 1 PR

sang 2 RFQ (Test Case Specification)..................................................................................................... 495

Bảng 590 . Đặc tả ca kiểm thử TC-CONC-006 – Nhà cung cấp gửi báo giá lặp và nộp bản mới sát hạn đóng

thầu (Test Case Specification)................................................................................................................495

Bảng 591 . Đặc tả ca kiểm thử TC-CONC-007 – Chặn thay đổi báo giá khi RFQ đang đánh giá và giữ đúng

version khi chấm (Test Case Specification)............................................................................................495

Bảng 592 . Đặc tả ca kiểm thử TC-CONC-008 – Hai cán bộ mua sắm cùng trao thầu cho cùng một RFQ (Test

Case Specification)................................................................................................................................. 496

Bảng 593 . Đặc tả ca kiểm thử TC-CONC-009 – Hai nhân viên cùng tạo PO từ cùng một kết quả Award (Test

Case Specification)................................................................................................................................. 496

Bảng 594 . Đặc tả ca kiểm thử TC-CONC-010 – Supplier xác nhận phiên bản PO cũ ngay khi Buyer vừa sửa

lên revision mới (Test Case Specification).............................................................................................497

Bảng 595 . Đặc tả ca kiểm thử TC-CONC-011 – Hai nhân viên kho cùng tạo Phiếu nhận hàng cho lượng hàng

cuối của PO (Test Case Specification)....................................................................................................497

Bảng 596 . Đặc tả ca kiểm thử TC-CONC-012 – Chặn nhận hàng vượt số lượng đặt trên PO (Test Case

Specification)..........................................................................................................................................497

Bảng 597 . Đặc tả ca kiểm thử TC-CONC-013 – Hai kế toán cùng xử lý đồng thời một Hóa đơn sai lệch (Test

Case Specification)................................................................................................................................. 498

Bảng 598 . Đặc tả ca kiểm thử TC-CONC-014 – Hai lệnh thanh toán đồng thời cho cùng số dư cuối của Hóa

đơn (Test Case Specification).................................................................................................................498

Bảng 599 . Đặc tả ca kiểm thử TC-CONC-015 – Xử lý Webhook thanh toán gửi trùng lặp 3 lần

(Deduplication) (Test Case Specification)..............................................................................................498

Bảng 600 . Đặc tả ca kiểm thử TC-CONC-016 – Xử lý Webhook đến sai thứ tự (FAILED cũ đến sau

SUCCEEDED) (Test Case Specification).................................................................................................. 499

---

<!-- pdf-page: 44 -->
#### [Trang 44 / 687]

Bảng 601 . Đặc tả ca kiểm thử TC-CONC-017 – Thu hồi quyền người dùng lập tức chặn thao tác khi đang

giữ JWT cũ (Test Case Specification)......................................................................................................499

Bảng 602 . Đặc tả ca kiểm thử TC-CONC-018 – Tài liệu nguồn đổi phiên bản khi AI đang chạy trích

xuất/phân tích (Test Case Specification)............................................................................................... 499

Bảng 603 . Đặc tả ca kiểm thử TC-CONC-019 – Tenant bị tạm ngừng trong khi người dùng đang thao tác dở

(Test Case Specification)........................................................................................................................ 500

Bảng 604 . Đặc tả ca kiểm thử TC-CONC-020 – Cập nhật đồng thời hồ sơ chung Supplier và trạng thái

BuyerSupplier độc lập (Test Case Specification)................................................................................... 500

Bảng 605 . Đặc tả ca kiểm thử TC-DIST-001 – Chống xử lý lặp Kafka Event bằng Consumer Deduplication

(Idempotent Consumer) (Test Case Specification)................................................................................501

Bảng 606 . Đặc tả ca kiểm thử TC-DIST-002 – Xử lý Eventual Consistency & Kafka Event tới trễ trong Đối

chiếu 3 bên (Out-of-Order Tolerance) (Test Case Specification).......................................................... 501

Bảng 607 . Đặc tả ca kiểm thử TC-DIST-003 – Cơ chế Retry và đẩy Dead Letter Queue (DLQ) trên RabbitMQ

khi lỗi tích hợp ngoài (Test Case Specification).....................................................................................501

Bảng 608 . Đặc tả ca kiểm thử TC-DIST-004 – Đảm bảo không mất đồng bộ DB Commit và Kafka Publish

nhờ Transactional Outbox (Test Case Specification).............................................................................502

Bảng 609 . Đặc tả ca kiểm thử TC-DIST-005 – Bù trừ giao dịch Saga khi tạo Đơn hàng từ Supplier Award

thất bại ở bước giữ ngân sách (Test Case Specification)...................................................................... 502

Bảng 610 . Đặc tả ca kiểm thử TC-DIST-006 – Kiểm thử Hợp đồng API liên dịch vụ (Inter-Service Contract

Testing) (Test Case Specification).......................................................................................................... 503

Bảng 611 . Phân tích 14.1. Rủi ro nghiệp vụ (Business Risks)........................................................................504

Bảng 612 . Phân tích 14.2. Rủi ro kỹ thuật Microservices (Technical Risks)................................................. 504

Bảng 613 . Phân tích 14.3. Rủi ro bảo mật (Security Risks)...........................................................................504

Bảng 614 . Phân tích 14.4. Rủi ro dữ liệu phân tán (Data Consistency Risks)...............................................505

Bảng 615 . Phân tích 14.5. Rủi ro tích hợp và Dual Broker (Integration & Broker Risks)............................. 505

Bảng 616 . Phân tích 14.6. Rủi ro vận hành hạ tầng và AI (Operational & AI Risks).....................................505

Bảng 617 . Lịch sử sửa đổi tài liệu SRS (Document Revision History)...........................................................506

Bảng 618 . Bảng phê duyệt ban hành tài liệu SRS (Document Sign-Off Approval).......................................507

Bảng 619 . Phân tích CIA Triad và Accountability cho tài sản dữ liệu Procurement Hub (CIA Triad Asset

Matrix)....................................................................................................................................................510

Bảng 620 . Bảy nguyên tắc thiết kế bảo mật cốt lõi và áp dụng tại Procurement Hub (Core Security

Principles)...............................................................................................................................................511

Bảng 621 . Thông số kỹ thuật xác thực, phiên và JWT của Procurement Hub (Authentication, Session and

JWT Specifications).................................................................................................................................513

Bảng 622 . Ma trận phân tích và phòng chống 12 lỗ hổng bảo mật phổ biến trên Procurement Hub

(Common Vulnerabilities Mitigation Matrix)........................................................................................ 514

Bảng 623 . Ma trận thiết kế phân quyền RBAC và kiểm soát phạm vi dữ liệu cho 10 nhóm vai trò (Spring

Security Role & Scope Matrix)............................................................................................................... 516

Bảng 624 . Đặc tả Kiến trúc Bảo mật API Gateway và Downstream Spring Security (Gateway & Service

Security Design)......................................................................................................................................517

---

<!-- pdf-page: 45 -->
#### [Trang 45 / 687]

Bảng 625 . Quy chuẩn Bảo mật Tầng Giao tiếp API, Frontend SPA và Backend Microservices (API & UI

Security Specification Matrix)................................................................................................................519

Bảng 626 . Kiểm soát Cô lập DB per Service, Vai trò Tối thiểu và An toàn Tệp tin (Database & Storage

Controls).................................................................................................................................................521

Bảng 627 . Quy chuẩn Bảo mật Mạng Docker Compose, Container và Message Brokers (Infrastructure

Hardening Matrix)..................................................................................................................................522

Bảng 628 . Danh mục 14 nhóm sự kiện bắt buộc ghi nhận Audit Log và cảnh báo giám sát (Mandatory Audit

Events & Alerting).................................................................................................................................. 523

Bảng 629 . Quy trình 6 giai đoạn xử lý sự cố bảo mật Procurement Hub (Security Incident Response

Procedure)..............................................................................................................................................524

Bảng 630 . Bộ đặc tả 22 Ca kiểm thử bảo mật chuyên sâu của Procurement Hub (Security Test Cases SEC-

001 to SEC-022)......................................................................................................................................525

Bảng 631 . Checklist xác nhận bảo mật toàn diện 21 miền Microservices trước khi phát hành Production

(Production Security Readiness Checklist)............................................................................................ 530

Bảng 632 . Tổng hợp danh mục Tác nhân (Actor Catalogue)........................................................................534

Bảng 633 . Tổng hợp danh mục 23 Module và Phân bổ vào 11 Microservices (Module Catalogue)...........537

Bảng 634 . Tổng hợp 74 Yêu cầu chức năng (Functional Requirement Catalogue)......................................540

Bảng 635 . Tổng hợp 32 Quy tắc nghiệp vụ (Business Rule Catalogue)........................................................549

Bảng 636 . Tổng hợp 42 Use Case (Use Case Catalogue).............................................................................. 555

Bảng 637 . Tổng hợp 96 Thực thể dữ liệu theo Microservice (Entity Catalogue).........................................559

Bảng 638 . Tổng hợp 110 Public API RESTful (Public API Catalogue)............................................................569

Bảng 639 . Tổng hợp 13 Internal APIs (`/internal/v1/*`) giữa các Microservices (Internal API Catalogue).574

Bảng 640 . Tổng hợp 23 Máy trạng thái đối tượng nghiệp vụ (State Machine Summary)...........................577

Bảng 641 . Bảng chuyển trạng thái SM-01 – Yêu cầu mua hàng (Purchase Requisition State Transitions).579

Bảng 642 . Bảng chuyển trạng thái SM-02 – Yêu cầu phê duyệt (Approval Request State Transitions)......580

Bảng 643 . Bảng chuyển trạng thái SM-03 – Yêu cầu báo giá (Request for Quotation State Transitions)...580

Bảng 644 . Bảng chuyển trạng thái SM-04 – Báo giá (Quotation State Transitions).................................... 581

Bảng 645 . Bảng chuyển trạng thái SM-05 – Đơn đặt hàng (Purchase Order State Transitions)................. 581

Bảng 646 . Bảng chuyển trạng thái SM-06 – Hợp đồng (Contract State Transitions)...................................582

Bảng 647 . Bảng chuyển trạng thái SM-07 – Phiếu nhận hàng (Goods Receipt State Transitions)..............582

Bảng 648 . Bảng chuyển trạng thái SM-08 – Hóa đơn nhà cung cấp (Supplier Invoice State Transitions).. 583

Bảng 649 . Bảng chuyển trạng thái SM-09 – Thanh toán (Payment State Transitions)................................584

Bảng 650 . Bảng chuyển trạng thái SM-10 – Quan hệ Buyer – Supplier (Buyer-Supplier Relationship State

Transitions).............................................................................................................................................584

Bảng 651 . Bảng chuyển trạng thái SM-11 – Tài khoản Người dùng và Phiên JWT (User Account & Session

State Transitions)................................................................................................................................... 584

Bảng 652 . Bảng chuyển trạng thái SM-12 – Tổ chức Thuê bao (Tenant) (Tenant Lifecycle State Transitions)585

Bảng 653 . Bảng chuyển trạng thái SM-13 – Nhân sự và Đơn vị Tổ chức (Employee & Organization Unit

State Transitions)................................................................................................................................... 585

---

<!-- pdf-page: 46 -->
#### [Trang 46 / 687]

Bảng 654 . Bảng chuyển trạng thái SM-14 – Kỳ và Vòng đời Thực thi Ngân sách (Budget Period & Execution

State Transitions)................................................................................................................................... 586

Bảng 655 . Bảng chuyển trạng thái SM-15 – Danh mục Sản phẩm và Dịch vụ (Product & Service Catalog

State Transitions)................................................................................................................................... 586

Bảng 656 . Bảng chuyển trạng thái SM-16 – Kế hoạch Mua sắm (Purchase Plan State Transitions)...........586

Bảng 657 . Bảng chuyển trạng thái SM-17 – Đánh giá và Lựa chọn Nhà cung cấp (Evaluation & Supplier

Award State Transitions)........................................................................................................................587

Bảng 658 . Bảng chuyển trạng thái SM-18 – Tài liệu và Quét An toàn Tệp (Document & Malware Scan State

Transitions).............................................................................................................................................587

Bảng 659 . Bảng chuyển trạng thái SM-19 – Thông báo Đa kênh và Gửi Email (Notification & Email Delivery

State Transitions)................................................................................................................................... 587

Bảng 660 . Bảng chuyển trạng thái SM-20 – Hiệu suất và Mức Rủi ro Nhà cung cấp (Supplier Performance &

Risk State Transitions)............................................................................................................................588

Bảng 661 . Bảng chuyển trạng thái SM-21 – Phân tích Read Model và Xuất Báo cáo (Analytics Projection &

Report Export State Transitions)............................................................................................................588

Bảng 662 . Bảng chuyển trạng thái SM-22 – Đầu ra Trợ lý AI và Kiểm soát Con người (AI Analysis &

Extraction Lifecycle State Transitions)...................................................................................................589

Bảng 663 . Bảng chuyển trạng thái SM-23 – Sự kiện Webhook và Tích hợp Hệ thống (Webhook Event &

Integration State Transitions)................................................................................................................ 589

Bảng 664 . Danh mục Sơ đồ lớp miền nghiệp vụ (Class Diagram Catalogue)...............................................590

Bảng 665 . Danh mục 35 Mã lỗi chuẩn hóa (Error Code Catalogue).............................................................591

Bảng 666 . Từ điển dữ liệu đầy đủ toàn hệ thống theo DB per Service (Complete System Data Dictionary)594

Bảng 667 . Tổng hợp 115 Ca kiểm thử chức năng, đồng thời và phân tán (Core & Distributed Test Case

Catalogue).............................................................................................................................................. 657

Bảng 668 . Tổng hợp 22 Ca kiểm thử bảo mật Chương 15 (Chapter 15 Security Test Case Catalogue)......665

Bảng 669 . Ma trận truy vết đầu cuối toàn hệ thống (End-to-End Traceability Matrix)...............................668

Bảng 670 . Ma trận truy vết bảo mật Chương 15 (Chapter 15 Security Traceability Matrix)...................... 673

Bảng 671 . Bảng thuật ngữ chuẩn hóa Việt – Anh (Vietnamese–English Standardized Glossary)............... 675

Bảng 672 . Danh mục tổng hợp 102 sơ đồ kỹ thuật được sinh từ mã nguồn (Technical Diagram Inventory)679

---
