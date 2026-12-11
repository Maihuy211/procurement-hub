# Phụ lục N. Bảng Thuật ngữ & Danh mục 102 Sơ đồ (Glossary & Technical Diagram Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `675` – `687`

---

<!-- pdf-page: 675 -->
#### [Trang 675 / 687]

# PHỤ LỤC N. BẢNG THUẬT NGỮ (GLOSSARY)

**Bảng 671. Bảng thuật ngữ chuẩn hóa Việt – Anh (Vietnamese–English Standardized Glossary)**


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa chuẩn (Standard Definition) | Phạm vi sử dụng | Module |
| --- | --- | --- | --- | --- |
| Tenant | Multi-tenant Organization | Đơn vị thuê bao độc lập trên nền tảng SaaS (tương ứng một Tổ chức mua hàng), đóng vai trò ranh giới cách ly dữ liệu tuyệt đối. | Toàn hệ thống | MOD-01, MOD-02 |
| Buyer Organization | Buyer Organization (Tổ chức mua hàng) | Doanh nghiệp sử dụng Procurement Hub để thực hiện hoạt động quản lý nhu cầu, tìm nguồn cung, đặt hàng và thanh toán. | Nghiệp vụ mua sắm | MOD-02, MOD-03 |
| Supplier | Supplier (Nhà cung cấp) | Tổ chức hoặc cá nhân cung ứng hàng hóa, dịch vụ; sở hữu hồ sơ định danh dùng chung và giao dịch với từng Buyer qua quan hệ độc lập. | Cổng nhà cung cấp | MOD-05, MOD-11 |
| BuyerSupplier | Buyer-Supplier Relationship | Thực thể quan hệ độc lập giữa một Buyer Tenant cụ thể và một Supplier cụ thể, quản lý trạng thái phê duyệt, mã nội bộ, hạn mức và đánh giá riêng. | Cách ly quan hệ | MOD-05, MOD-20 |
| Purchase Requisition (PR) | Yêu cầu mua hàng | Chứng từ đề xuất nhu cầu mua sắm hàng hóa hoặc dịch vụ phát sinh từ phòng ban trước khi được kiểm tra ngân sách và phê duyệt. | Khởi tạo nhu cầu | MOD-07 |
| Purchase Plan | Kế hoạch mua sắm | Kế hoạch tổng hợp các nhu cầu mua sắm theo kỳ, nhóm danh mục và dự toán ngân sách để tối ưu tìm nguồn cung. | Hoạch định mua sắm | MOD-08 |
| Request for Quotation (RFQ) | Yêu cầu báo giá | Thư mời chào giá chính thức từ Buyer gửi cho một hoặc nhiều nhà cung cấp kèm quy cách, số lượng và hạn nộp. | Tìm nguồn cung | MOD-10 |
| Quotation | Báo giá | Đề xuất thương mại và kỹ thuật của Supplier phản hồi cho một RFQ, hỗ trợ quản lý nhiều phiên bản trước hạn đóng thầu. | Phản hồi chào giá | MOD-11 |
| Supplier Award | Lựa chọn nhà cung cấp /Trao thầu | Quyết định phê duyệt lựa chọn một hoặc nhiều nhà cung cấp trúng thầu dựa trên điểm đánh giá tổng hợp và phân bổ khối lượng. | Đánh giá & lựa chọn | MOD-12 |

---

<!-- pdf-page: 676 -->
#### [Trang 676 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa chuẩn (Standard Definition) | Phạm vi sử dụng | Module |
| --- | --- | --- | --- | --- |
| Purchase Order (PO) | Đơn đặt hàng | Cam kết mua hàng chính thức có giá trị pháp lý/thương mại giữa Buyer và Supplier, sinh từ kết quả lựa chọn hoặc mua sắm trực tiếp/khẩn cấp hợp lệ. | Thực hiện đơn hàng | MOD-13 |
| Contract | Hợp đồng | Thỏa thuận pháp lý ràng buộc điều khoản, giá trị trần và thời hạn hiệu lực với Supplier; có thể lập trước PO (hợp đồng khung) hoặc gắn với PO. | Quản lý hợp đồng | MOD-14 |
| Goods Receipt (GR) | Phiếu nhận hàng | Chứng từ kho xác nhận số lượng hàng hóa/dịch vụ thực tế đã giao theo từng đợt của một PO. | Giao nhận hàng | MOD-15 |
| Quality Inspection (QC) | Kiểm tra chất lượng | Quy trình kiểm định chất lượng hàng hóa tại thời điểm nhận để phân loại số lượng đạt chuẩn và hàng lỗi/từ chối. | Kiểm soát chất lượng | MOD-15 |
| Supplier Invoice | Hóa đơn nhà cung cấp | Chứng từ tài chính yêu cầu thanh toán do Supplier phát hành hoặc Buyer tiếp nhận gắn với PO và phiếu nhận hàng. | Xử lý hóa đơn | MOD-16 |
| Three-way Matching | Đối chiếu ba bên | Cơ chế kiểm soát tự động đối khớp số lượng, đơn giá và thuế giữa ba chứng từ: Purchase Order, Goods Receipt (đạt QC) và Supplier Invoice. | Kiểm soát tài chính | MOD-16 |
| Payment | Thanh toán | Giao dịch giải ngân thực tế (một lần hoặc nhiều đợt) phân bổ cho một hoặc nhiều hóa đơn đã được đối chiếu và phê duyệt. | Thanh toán | MOD-17 |
| Approval Workflow | Quy trình phê duyệt | Cấu hình chuỗi bước phê duyệt có phiên bản hỗ trợ rẽ nhánh điều kiện, duyệt tuần tự/song song, ủy quyền và chống tự duyệt. | Kiểm soát nội bộ | MOD-09 |
| Audit Log | Nhật ký kiểm toán | Bản ghi bất biến lưu vết toàn bộ thao tác tạo, sửa, đổi trạng thái, truy cập nhạy cảm và tương tác AI phục vụ kiểm toán. | An toàn & kiểm toán | MOD-23 |
| AI Procurement Assistant | Trợ lý mua sắm AI | Dịch vụ AI hỗ trợ tra cứu, tóm tắt, trích xuất OCR và phân tích dữ liệu mua sắm trong đúng quyền hạn người dùng, không tự quyết định thay con người. | Trí tuệ nhân tạo | MOD-22 |

---

<!-- pdf-page: 677 -->
#### [Trang 677 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa chuẩn (Standard Definition) | Phạm vi sử dụng | Module |
| --- | --- | --- | --- | --- |
| Data Isolation | Cách ly dữ liệu | Cơ chế kỹ thuật bảo đảm dữ liệu của các Tenant và dữ liệu mật giữa các Supplier cạnh tranh không thể bị truy cập chéo. | Bảo mật đa tổ chức | MOD-01, MOD-02 |
| Idempotency Key | Khóa chống lặp giao dịch | Mã định danh duy nhất do Client/Webhook gửi trong Header để bảo đảm các yêu cầu ghi quan trọng (thanh toán, gửi duyệt, webhook) không tạo bản ghi trùng khi retry. | Xử lý đồng thời | MOD-17, MOD-23 |
| Optimistic Locking | Khóa lạc quan | Cơ chế kiểm soát cập nhật đồng thời bằng cột version; từ chối ghi đè nếu bản ghi đã bị sửa bởi giao dịch khác trước đó (HTTP 409 Conflict). | Toàn vẹn dữ liệu | Tất cả Entity chính |
| Pessimistic Locking | Khóa bi quan | Cơ chế khóa hàng cơ sở dữ liệu (SELECT ... FORUPDATE) trong giao dịch ngắn để tuần tự hóa truy cập vào số dư ngân sách, số lượng nhận hoặc hạn mức thanh toán. | Xử lý đồng thời | MOD-04, MOD-15, MOD-17 |
| Microservices Architecture | Kiến trúc Microservices | Kiến trúc Backend phân rã ngay từ đầu thành các dịch vụ độc lập theo Bounded Context, sở hữu DB riêng và giao tiếp qua API Gateway / REST /RabbitMQ / Apache Kafka. | Kiến trúc hệ thống | Chương 11 |
| Clean Architecture | Kiến trúc sạch | Mô hình phân lớp Presentation → Application → Domain ← Infrastructure bên trong từng Java Microservice bảo đảm lõi nghiệp vụ không phụ thuộc framework. | Kiến trúc phần mềm | Chương 11 |
| CIA Triad | Bộ ba Bảo mật C-I-A & Trách nhiệm giải trình | Ba trụ cột an toàn thông tin gồm Bảo mật (Confidentiality), Toàn vẹn (Integrity), Sẵn sàng (Availability) kết hợp Truy vết trách nhiệm (Accountability). | Bảo mật tổng thể | Chương 7, Chương 15 |
| Defense in Depth | Phòng thủ nhiều lớp | Nguyên tắc bố trí nhiều tầng kiểm soát bảo mật độc lập (Nginx Edge, API Gateway, Signed Internal Context, RBAC/Scope, DB per Service + Tenant Predicate, MinIO) bảo đảm an toàn hệ thống. | Kiến trúc bảo mật | Chương 7, Chương 15 |

---

<!-- pdf-page: 678 -->
#### [Trang 678 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa chuẩn (Standard Definition) | Phạm vi sử dụng | Module |
| --- | --- | --- | --- | --- |
| Database per Service | Cơ sở dữ liệu tách biệt theo Service | Mỗi Microservice sở hữu hoàn toàn database/schema và user DB riêng; tuyệt đối không dùng SQL JOIN hoặc Foreign Key xuyên service. | Dữ liệu & Kiến trúc | Chương 10, Chương 11 |
| Apache Kafka | Nền tảng truyền luồng sự kiện Kafka | Event Streaming Broker (chế độ KRaft) chuyên trách Domain Event Streaming, đồng bộ đa consumer, CQRS Read Model, Audit stream và Event Replay. | Tích hợp bất đồng bộ | Chương 11, Chương 12 |
| RabbitMQ | Hàng đợi thông điệp RabbitMQ | Task/Command Message Broker chuyên trách Background Jobs (Email, Notification, OCR, Malware Scan, ERP Webhook) có Manual Ack, Retry và DLQ. | Tích hợp bất đồng bộ | Chương 11, Chương 12 |
| Transactional Outbox | Mẫu Hộp thư đi Giao dịch | Ghi sự kiện cần phát vào bảng outbox_events trong cùng ACID Transaction của dữ liệu nghiệp vụ trước khi đẩy ra Kafka/RabbitMQ để chống mất sự kiện. | Nhất quán dữ liệu | Chương 8, Chương 10 |
| Saga Pattern | Mẫu điều phối Giao dịch phân tán Saga | Cơ chế phối hợp quy trình đa Microservices bằng chuỗi giao dịch cục bộ kèm sự kiện và hành động bù trừ (Compensation) khi xảy ra lỗi bước sau. | Giao dịch phân tán | Chương 8, Chương 11 |
| API Gateway | Cổng truy cập API thống nhất | Thành phần Spring Cloud Gateway đứng sau Nginx Edge chịu trách nhiệm Routing, xác thực JWT, Rate Limit, gắn Correlation ID và Signed Internal Context. | Biên hệ thống | Chương 11, Chương 12 |
| Eventual Consistency | Tính nhất quán cuối cùng | Trạng thái dữ liệu đồng bộ giữa các DB dịch vụ (như Finance Snapshot hoặc Analytics Read Model) hoàn tất sau một độ trễ ngắn qua Kafka event kèm Idempotent Verify. | Nhất quán phân tán | Chương 8, Chương 9 |
| Refresh Token Rotation | Xoay vòng Refresh Token | Kỹ thuật cấp lại cặp token mới và vô hiệu hóa tức thì Refresh Token cũ sau mỗi lần dùng nhằm phát hiện đánh cắp phiên. | Quản lý phiên | MOD-01, Chương 15 |
| Pre-signed URL | URL truy cập có chữ ký thời hạn ngắn | Liên kết tải xuống/tải lên tạm thời do Backend ký số cho đối tượng lưu trên MinIO, có thời hạn ngắn (TTL đề xuất 300 giây) thay vì mở public bucket. | Bảo mật tài liệu | MOD-18, Chương 15 |

---

<!-- pdf-page: 679 -->
#### [Trang 679 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa chuẩn (Standard Definition) | Phạm vi sử dụng | Module |
| --- | --- | --- | --- | --- |
| Content Security Policy (CSP) | Chính sách bảo mật nội dung trình duyệt | Header HTTP quy định nguồn script, style và kết nối hợp lệ trên trình duyệt nhằm giảm thiểu tác động của tấn công XSS và tiêm mã. | Bảo mật Frontend | Chương 7, Chương 15 |
| SSRF | Server-Side Request Forgery | Lỗ hổng cho phép kẻ tấn công lợi dụng máy chủ Backend/AI thực hiện truy vấn mạng tới tài nguyên nội bộ trái phép (metadata cloud, Redis, DB nội bộ). | Bảo mật tích hợp | Chương 15 |
| Non-root Container | Container không chạy quyền root | Thiết lập USER không đặc quyền bên trong Dockerfile để hạn chế leo thang đặc quyền nếu ứng dụng trong container bị khai thác. | Bảo mật Docker | Chương 15 |
| RPO / RTO | Recovery Point Objective /Recovery Time Objective | Mục tiêu điểm phục hồi dữ liệu tối đa chấp nhận mất (RPO) và thời gian phục hồi vận hành tối đa (RTO) trong kế hoạch dự phòng thảm họa (giá trị mục tiêu triển khai). | Sao lưu & Phục hồi | Chương 9, Chương 15 |
| Security Incident Response | Quy trình ứng phó sự cố bảo mật | Quy trình chuẩn 6 bước xử lý sự cố an toàn thông tin: Phát hiện → Đánh giá → Cô lập → Khắc phục → Khôi phục → Báo cáo & Rút kinh nghiệm. | Vận hành bảo mật | Chương 15 |

## N.1. Danh mục 102 sơ đồ kỹ thuật trong tài liệu (Technical Diagram Inventory)

**Bảng 672. Danh mục tổng hợp 102 sơ đồ kỹ thuật được sinh từ mã nguồn (Technical Diagram Inventory)**


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-ARC-01 | Sơ đồ ngữ cảnh hệ thống Procurement Hub (System Context Diagram) | Ch.2 / 11 | Graphviz |
| DIAG-ARC-02 | Sơ đồ kiến trúc tổng thể Microservices (System Container & Microservices Architecture Diagram) | Ch.2 / 11 | Graphviz |
| DIAG-ARC-03 | Sơ đồ thành phần Clean Architecture nội bộ từng Microservice (Service Clean Architecture Component Diagram) | Ch.11 | PlantUML |
| DIAG-ARC-04 | Sơ đồ triển khai hạ tầng Microservices, RabbitMQ và Kafka (System Deployment Diagram) | Ch.11 | PlantUML |

---

<!-- pdf-page: 680 -->
#### [Trang 680 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-ARC-05 | Sơ đồ kiến trúc cách ly dữ liệu đa tổ chức và bảo mật (Multi-tenant Data Isolation & Security Architecture Diagram) | Ch.7 / 11 | PlantUML |
| DIAG-ARC-06 | Sơ đồ luồng xử lý Trợ lý AI có kiểm soát quyền (Authorized AI Processing Flow Diagram) | Ch.7 / 11 | PlantUML |
| DIAG-DFD-01 | Sơ đồ luồng dữ liệu mức tổng quan (Procurement Hub Data Flow Diagram - Level 0 & 1) | Ch.11 | Graphviz |
| DIAG-BPMN-01 | Sơ đồ BPMN vòng đời mua sắm tổng thể (End-to-End Procurement Lifecycle BPMN) | Ch.3 (3.1) | BPMN 2.0 |
| DIAG-BPMN-02 | Sơ đồ BPMN quy trình tự đăng ký và xác minh nhà cung cấp (Supplier Self-Registration & Verification BPMN) | Ch.3 (3.2, 3.4) | BPMN 2.0 |
| DIAG-BPMN-03 | Sơ đồ BPMN quy trình mời nhà cung cấp và liên kết chống trùng (Supplier Invitation & Claim BPMN) | Ch.3 (3.3) | BPMN 2.0 |
| DIAG-BPMN-04 | Sơ đồ BPMN quy trình lập yêu cầu mua hàng và kiểm tra ngân sách (PR Creation & Budget Validation BPMN) | Ch.3 (3.6-3.8) | BPMN 2.0 |
| DIAG-BPMN-05 | Sơ đồ BPMN quy trình phê duyệt đa cấp, song song và ủy quyền (Multi-level Approval Workflow BPMN) | Ch.3 (3.9) | BPMN 2.0 |
| DIAG-BPMN-06 | Sơ đồ BPMN quy trình phát hành RFQ và nhà cung cấp gửi báo giá (RFQ & Quotation Submission BPMN) | Ch.3 (3.11-3.13) | BPMN 2.0 |
| DIAG-BPMN-07 | Sơ đồ BPMN quy trình đánh giá báo giá và lựa chọn nhà cung cấp (Evaluation & Split Award BPMN) | Ch.3 (3.14-3.15) | BPMN 2.0 |
| DIAG-BPMN-08 | Sơ đồ BPMN quy trình mua sắm trực tiếp, khẩn cấp, hợp đồng và PO (Direct/Emergency, Contract & PO BPMN) | Ch.3 (3.16-3.19) | BPMN 2.0 |
| DIAG-BPMN-09 | Sơ đồ BPMN quy trình nhận hàng, kiểm tra chất lượng và trả hàng (Receiving, QC & Purchase Return BPMN) | Ch.3 (3.20-3.22) | BPMN 2.0 |
| DIAG-BPMN-10 | Sơ đồ BPMN quy trình tiếp nhận hóa đơn và đối chiếu ba bên (Invoice Processing & 3-Way Matching BPMN) | Ch.3 (3.23-3.24) | BPMN 2.0 |
| DIAG-BPMN-11 | Sơ đồ BPMN quy trình phê duyệt và thực hiện thanh toán nhiều đợt (Payment & Reconciliation BPMN) | Ch.3 (3.25) | BPMN 2.0 |
| DIAG-BPMN-12 | Sơ đồ BPMN quy trình Trợ lý mua sắm AI tuân thủ phân quyền (AI Procurement Assistant BPMN) | Ch.3 (3.28) | BPMN 2.0 |

---

<!-- pdf-page: 681 -->
#### [Trang 681 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-ACT-01 | Sơ đồ phân cấp và kế thừa vai trò tác nhân (Actor Generalization & RBAC Hierarchy Diagram) | Ch.4 | PlantUML |
| DIAG-UC-01 | Sơ đồ Use Case Quản trị nền tảng, Tenant và Xác thực (Platform, Tenant & Auth Use Case Diagram) | Ch.6 (6.3.1) | PlantUML |
| DIAG-UC-02 | Sơ đồ Use Case Quản lý tổ chức và Ngân sách (Organization & Budget Use Case Diagram) | Ch.6 (6.3.2) | PlantUML |
| DIAG-UC-03 | Sơ đồ Use Case Quản lý Nhà cung cấp và Danh mục (Supplier & Catalog Use Case Diagram) | Ch.6 (6.3.3) | PlantUML |
| DIAG-UC-04 | Sơ đồ Use Case Yêu cầu mua hàng, Kế hoạch và Phê duyệt (PR, Planning & Approval Use Case Diagram) | Ch.6 (6.3.4) | PlantUML |
| DIAG-UC-05 | Sơ đồ Use Case Tìm nguồn cung, RFQ, Báo giá và Lựa chọn NCC (Sourcing, RFQ, Quotation & Award Use Case Diagram) | Ch.6 (6.3.5) | PlantUML |
| DIAG-UC-06 | Sơ đồ Use Case Đơn đặt hàng, Hợp đồng, Nhận hàng, Hóa đơn và Thanh toán (PO, Contract, GR, Invoice & Payment Use Case Diagram) | Ch.6 (6.3.6) | PlantUML |
| DIAG-UC-07 | Sơ đồ Use Case Tài liệu, Thông báo, Hiệu suất NCC, Phân tích, AI và Kiểm toán (Document, Notification, Analytics, AI & Audit Use Case Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-ERD-01 | Sơ đồ thực thể liên kết tổng thể toàn hệ thống (Overall System ERD) | Ch.10 (10.3) | Graphviz Crow's Foot |
| DIAG-ERD-02 | Sơ đồ ERD nhóm Nền tảng và Tenant (Platform and Tenant ERD) | Ch.10 (10.4-10.5) | Graphviz Crow's Foot |
| DIAG-ERD-03 | Sơ đồ ERD nhóm Người dùng và Phân quyền (Identity and Authorization ERD) | Ch.10 (10.7) | Graphviz Crow's Foot |
| DIAG-ERD-04 | Sơ đồ ERD nhóm Tổ chức và Ngân sách (Organization and Budget ERD) | Ch.10 (10.6, 10.8) | Graphviz Crow's Foot |
| DIAG-ERD-05 | Sơ đồ ERD nhóm Nhà cung cấp và Quan hệ BuyerSupplier (Supplier ERD) | Ch.10 (10.9) | Graphviz Crow's Foot |
| DIAG-ERD-06 | Sơ đồ ERD nhóm Danh mục sản phẩm và dịch vụ (Catalog ERD) | Ch.10 (10.10) | Graphviz Crow's Foot |
| DIAG-ERD-07 | Sơ đồ ERD nhóm Yêu cầu mua hàng và Kế hoạch mua sắm (Purchase Requisition and Planning ERD) | Ch.10 (10.11-10.12) | Graphviz Crow's Foot |
| DIAG-ERD-08 | Sơ đồ ERD nhóm Quy trình phê duyệt (Approval Workflow ERD) | Ch.10 (10.13) | Graphviz Crow's Foot |

---

<!-- pdf-page: 682 -->
#### [Trang 682 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-ERD-09 | Sơ đồ ERD nhóm Yêu cầu báo giá và Báo giá (RFQ and Quotation ERD) | Ch.10 (10.14-10.15) | Graphviz Crow's Foot |
| DIAG-ERD-10 | Sơ đồ ERD nhóm Đánh giá và Lựa chọn nhà cung cấp (Evaluation and Award ERD) | Ch.10 (10.16) | Graphviz Crow's Foot |
| DIAG-ERD-11 | Sơ đồ ERD nhóm Đơn đặt hàng và Hợp đồng (Purchase Order and Contract ERD) | Ch.10 (10.17-10.18) | Graphviz Crow's Foot |
| DIAG-ERD-12 | Sơ đồ ERD nhóm Nhận hàng, Kiểm tra chất lượng và Trả hàng (Receiving, QC and Return ERD) | Ch.10 (10.19-10.21) | Graphviz Crow's Foot |
| DIAG-ERD-13 | Sơ đồ ERD nhóm Hóa đơn, Đối chiếu và Thanh toán (Invoice, Matching and Payment ERD) | Ch.10 (10.22-10.23) | Graphviz Crow's Foot |
| DIAG-ERD-14 | Sơ đồ ERD nhóm Tài liệu và Thông báo (Document and Notification ERD) | Ch.10 (10.24-10.25) | Graphviz Crow's Foot |
| DIAG-ERD-15 | Sơ đồ ERD nhóm Trợ lý AI, Kiểm toán và Tích hợp (AI, Audit and Integration ERD) | Ch.10 (10.26-10.27) | Graphviz Crow's Foot |
| DIAG-SEQ-01 | Sơ đồ tuần tự Xác thực JWT, Gửi PR và Khóa giữ chỗ ngân sách [MOD-07] (Auth, PR Submit & Budget Lock Sequence Diagram) | Ch.6 (6.3.4) | PlantUML |
| DIAG-SEQ-02 | Sơ đồ tuần tự Phát hành RFQ và Nhà cung cấp nộp phiên bản Báo giá [MOD-11] (RFQ Publish & Quotation Versioning Sequence Diagram) | Ch.6 (6.3.5) | PlantUML |
| DIAG-SEQ-03 | Sơ đồ tuần tự Đối chiếu ba bên Hóa đơn và Thanh toán chống lặp Idempotent [MOD-17] (3-Way Matching & Idempotent Payment Sequence Diagram) | Ch.6 (6.3.6) | PlantUML |
| DIAG-SEQ-04 | Sơ đồ tuần tự Trợ lý AI truy vấn dữ liệu có kiểm soát quyền qua Backend Gateway [MOD-22] (Authorized AI Assistant Query Sequence Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-SEQ-05 | Sơ đồ tuần tự Khởi tạo Tenant, Gói thuê bao, Quota và Đồng bộ Gateway [MOD-02] (Tenant Provisioning, Quota & Gateway Sync Sequence Diagram) | Ch.6 (6.3.1) | PlantUML |
| DIAG-SEQ-06 | Sơ đồ tuần tự Kỳ Ngân sách, Phân bổ, Kiểm tra Khả dụng và Điều chỉnh Sổ cái [MOD-04] (Budget Period, Allocation & Ledger Adjustment Sequence Diagram) | Ch.6 (6.3.2) | PlantUML |
| DIAG-SEQ-07 | Sơ đồ tuần tự Mời Nhà cung cấp chống trùng MST, Provisioning Tài khoản và Duyệt BuyerSupplier [MOD-05] (Supplier Onboarding, Tax ID Check & Provisioning Sequence Diagram) | Ch.6 (6.3.3) | PlantUML |

---

<!-- pdf-page: 683 -->
#### [Trang 683 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-SEQ-08 | Sơ đồ tuần tự Phê duyệt Đa cấp, Ủy quyền, Chống tự phê duyệt và Bù trừ Ngân sách [MOD-09] (Multi-Level Approval, Delegation & Budget Offset Sequence Diagram) | Ch.6 (6.3.4) | PlantUML |
| DIAG-SEQ-09 | Sơ đồ tuần tự Đánh giá Báo giá Trọng số, Split Award và Điều phối Sinh PO SAGA-02 [MOD-12] (Weighted Quotation Evaluation, Split Award & PO Saga Sequence Diagram) | Ch.6 (6.3.5) | PlantUML |
| DIAG-SEQ-10 | Sơ đồ tuần tự Khởi tạo, Kích hoạt, Phụ lục Hợp đồng và Cảnh báo Hết hạn [MOD-14] (Contract Creation, Activation, Amendment & Expiry Sequence Diagram) | Ch.6 (6.3.6) | PlantUML |
| DIAG-SEQ-11 | Sơ đồ tuần tự Nhận hàng nhiều đợt chống vượt lượng đặt, Kiểm định QC và Trả hàng NCC [MOD-15] (Multi-Delivery Goods Receipt, QC Inspection & Return Sequence Diagram) | Ch.6 (6.3.6) | PlantUML |
| DIAG-SEQ-12 | Sơ đồ tuần tự Nhật ký Kiểm toán Tập trung qua Kafka, AI Usage và Tích hợp Webhook [MOD-23] (Centralized Audit Log, AI Usage & Webhook Integration Sequence Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-SEQ-13 | Sơ đồ tuần tự Đăng ký, Xác minh Email, MFA Platform Admin, RBAC và Thu hồi Phiên tức thì [MOD-01] (Auth Registration, MFA, RBAC & Session Revocation Sequence Diagram) | Ch.6 (6.3.1) | PlantUML |
| DIAG-SEQ-14 | Sơ đồ tuần tự Quản lý Hồ sơ Công ty, Chi nhánh, Cây Phòng ban và Nhân sự [MOD-03] (Company, Branch, Department Tree & Employee Lifecycle Sequence Diagram) | Ch.6 (6.3.2) | PlantUML |
| DIAG-SEQ-15 | Sơ đồ tuần tự Quản lý Danh mục Sản phẩm/Dịch vụ chuẩn, Nội bộ và Liên kết NCC [MOD-06] (Shared & Tenant Product Catalog & Supplier Mapping Sequence Diagram) | Ch.6 (6.3.3) | PlantUML |
| DIAG-SEQ-16 | Sơ đồ tuần tự Lập Kế hoạch Mua sắm, Gom nhu cầu PR, Trình duyệt và Tiến độ [MOD-08] (Purchase Plan Consolidation, Approval & Progress Tracking Sequence Diagram) | Ch.6 (6.3.4) | PlantUML |
| DIAG-SEQ-17 | Sơ đồ tuần tự Tạo, Phát hành, Gia hạn và Hỏi đáp RFQ phân bổ chặt từ PR [MOD-10] (RFQ Creation, Publish, Extend & Clarification Sequence Diagram) | Ch.6 (6.3.5) | PlantUML |

---

<!-- pdf-page: 684 -->
#### [Trang 684 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-SEQ-18 | Sơ đồ tuần tự Khởi tạo, Phát hành PO Cam kết Ngân sách, Revision và NCC Xác nhận [MOD-13] (Purchase Order Issue, Budget Commit, Revision & Ack Sequence Diagram) | Ch.6 (6.3.6) | PlantUML |
| DIAG-SEQ-19 | Sơ đồ tuần tự Tiếp nhận Hóa đơn, AI OCR Trích xuất và Đối chiếu ba bên Xử lý Sai lệch [MOD-16] (Invoice Intake, OCR & Three-Way Matching Discrepancy Sequence Diagram) | Ch.6 (6.3.6) | PlantUML |
| DIAG-SEQ-20 | Sơ đồ tuần tự Tải lên Tài liệu MinIO, Quét Mã độc, Liên kết và Pre-signed URL [MOD-18] (Document Upload, Malware Scan, Linking & Pre-signed URL Sequence Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-SEQ-21 | Sơ đồ tuần tự Thông báo Đa kênh In-app, Hàng đợi Email RabbitMQ Retry/DLQ và Đọc Thông báo [MOD-19] (Multi-Channel In-app Notification & RabbitMQ Email Retry Sequence Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-SEQ-22 | Sơ đồ tuần tự Tự động Tổng hợp KPI OTD/Lỗi, Đánh giá Định kỳ và Cảnh báo Rủi ro NCC [MOD-20] (Automated Supplier KPI, Scorecard & Risk Alert Sequence Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-SEQ-23 | Sơ đồ tuần tự Đồng bộ Read Model OLAP qua Kafka, Dashboard Phân cấp Quyền và Xuất Báo cáo [MOD-21] (Analytics Kafka Projection, Scoped Dashboard & Report Export Sequence Diagram) | Ch.6 (6.3.7) | PlantUML |
| DIAG-CLS-01 | Sơ đồ lớp miền Mua sắm lõi: PR, Approval, Budget và Catalog (Core Sourcing Domain Class Diagram) | Ch.11 / App.I | PlantUML |
| DIAG-CLS-02 | Sơ đồ lớp miền Thực hiện hợp đồng, PO, GR, Hóa đơn và Thanh toán (Fulfillment & Financial Domain Class Diagram) | Ch.11 / App.I | PlantUML |
| DIAG-SM-01 | Sơ đồ trạng thái Yêu cầu mua hàng [MOD-07] (Purchase Requisition State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-02 | Sơ đồ trạng thái Yêu cầu phê duyệt [MOD-09] (Approval Request State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-03 | Sơ đồ trạng thái Yêu cầu báo giá [MOD-10] (RFQ State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-04 | Sơ đồ trạng thái Báo giá [MOD-11] (Quotation State Machine Diagram) | Ch.6 / App.H | PlantUML |

---

<!-- pdf-page: 685 -->
#### [Trang 685 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-SM-05 | Sơ đồ trạng thái Đơn đặt hàng [MOD-13] (Purchase Order State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-06 | Sơ đồ trạng thái Hợp đồng [MOD-14] (Contract State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-07 | Sơ đồ trạng thái Phiếu nhận hàng [MOD-15] (Goods Receipt State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-08 | Sơ đồ trạng thái Hóa đơn nhà cung cấp [MOD-16] (Supplier Invoice State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-09 | Sơ đồ trạng thái Thanh toán [MOD-17] (Payment State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-10 | Sơ đồ trạng thái Quan hệ Buyer – Supplier [MOD-05] (BuyerSupplier Relationship State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-11 | Sơ đồ trạng thái Tài khoản Người dùng và Phiên JWT [MOD-01] (User Account & Session State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-12 | Sơ đồ trạng thái Tổ chức Thuê bao Tenant [MOD-02] (Tenant Lifecycle State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-13 | Sơ đồ trạng thái Nhân sự và Đơn vị Tổ chức [MOD-03] (Employee & Organization Unit State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-14 | Sơ đồ trạng thái Kỳ và Vòng đời Thực thi Ngân sách [MOD-04] (Budget Period & Execution State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-15 | Sơ đồ trạng thái Danh mục Sản phẩm và Dịch vụ [MOD-06] (Product & Service Catalog State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-16 | Sơ đồ trạng thái Kế hoạch Mua sắm [MOD-08] (Purchase Plan State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-17 | Sơ đồ trạng thái Lựa chọn Nhà cung cấp [MOD-12] (Supplier Award State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-18 | Sơ đồ trạng thái Tài liệu và Quét An toàn Tệp [MOD-18] (Document & Malware Scan State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-19 | Sơ đồ trạng thái Thông báo Đa kênh và Gửi Email [MOD-19] (Notification & Email Delivery State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-20 | Sơ đồ trạng thái Hiệu suất và Mức Rủi ro Nhà cung cấp [MOD-20] (Supplier Performance & Risk State Machine Diagram) | Ch.6 / App.H | PlantUML |

---

<!-- pdf-page: 686 -->
#### [Trang 686 / 687]


| Diagram ID | Tên sơ đồ (Tiếng Việt / English) | Vị trí | Công cụ tạo vector |
| --- | --- | --- | --- |
| DIAG-SM-21 | Sơ đồ trạng thái Phân tích Read Model và Xuất Báo cáo [MOD-21] (Analytics Projection & Report Export State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-22 | Sơ đồ trạng thái Đầu ra Trợ lý AI và Kiểm soát Con người [MOD-22] (AI Output & Human Review State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SM-23 | Sơ đồ trạng thái Sự kiện Webhook và Tích hợp Hệ thống [MOD-23] (Webhook Event & Integration State Machine Diagram) | Ch.6 / App.H | PlantUML |
| DIAG-SEC-01 | Sơ đồ tổng quan kiến trúc bảo mật nhiều lớp (Security Architecture Overview Diagram) | Ch.15 (15.1) | PlantUML |
| DIAG-SEC-02 | Sơ đồ luồng xác thực JWT, Refresh Token Rotation và phân quyền (Authentication and Authorization Flow Diagram) | Ch.15 (15.2) | PlantUML |
| DIAG-SEC-03 | Sơ đồ cách ly dữ liệu đa tổ chức theo Database per Service và API Gateway (Multi-tenant DB-per-Service Isolation Diagram) | Ch.15 (15.6) | PlantUML |
| DIAG-SEC-04 | Sơ đồ luồng bảo mật API, Validation, Rate Limit và Idempotency (API Security Flow Diagram) | Ch.15 (15.5) | PlantUML |
| DIAG-SEC-05 | Sơ đồ luồng tải lên kiểm tra an toàn và tải xuống Pre-signed URL tài liệu (Secure File Upload and Download Flow Diagram) | Ch.15 (15.6) | PlantUML |
| DIAG-SEC-06 | Sơ đồ kiến trúc triển khai bảo mật Production và phân tách vùng mạng (Production Deployment Security Architecture Diagram) | Ch.15 (15.7) | PlantUML |
| DIAG-SEC-07 | Sơ đồ quy trình ứng phó sự cố bảo mật (Security Incident Response Flow Diagram) | Ch.15 (15.8) | PlantUML |
| DIAG-MS-01 | Bản đồ ranh giới 11 Microservices, Bounded Context và Database per Service (Microservices Service Map) | Ch.11 (11.2) | Graphviz |
| DIAG-MS-02 | Kiến trúc giao tiếp liên dịch vụ: REST đồng bộ, Apache Kafka và RabbitMQ (Hybrid Service Integration) | Ch.11 (11.2) | PlantUML |
| DIAG-MS-03 | Mẫu thiết kế Transactional Outbox và Chống xử lý lặp Consumer (Outbox & Idempotent Consumer Flow) | Ch.8 / 11 (11.6) | PlantUML |
| DIAG-MS-04 | Luồng Giao dịch Phân tán Saga và Bù trừ SAGA-02: Award -> Budget -> PO (Saga Compensation) | Ch.8 / 11 (11.6) | PlantUML |
| DIAG-MS-05 | Phân tách Kiến trúc Dual Broker: Apache Kafka KRaft vs RabbitMQ (Dual Message Broker Topology) | Ch.11 (11.12) | Graphviz |

---

<!-- pdf-page: 687 -->
#### [Trang 687 / 687]

---
