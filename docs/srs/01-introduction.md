# Chương 1. Giới thiệu (Introduction)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `47` – `61`

---

<!-- pdf-page: 47 -->
#### [Trang 47 / 687]

# CHƯƠNG 1. GIỚI THIỆU (INTRODUCTION)

## 1.1. Mục đích tài liệu (Document Purpose)

Tài liệu Đặc tả Yêu cầu Phần mềm (Software Requirements Specification – SRS) này được biên soạn nhằm mô tả đầy đủ, chính xác và có tính ràng buộc kỹ thuật đối với toàn bộ hệ thống Procurement Hub – Hệ thống quản lý mua sắm doanh nghiệp thông minh (Intelligent Procurement Management System). Tài liệu đóng vai trò là nguồn tham chiếu thống nhất (Single Source of Truth) xuyên suốt toàn bộ vòng đời phát triển phần mềm (SDLC) của dự án.

Cụ thể, tài liệu SRS phục vụ các mục đích cốt lõi sau:

- Thống nhất yêu cầu nghiệp vụ (Business Alignment): Chuẩn hóa toàn bộ quy trình vòng đời mua sắm, quy tắc kiểm soát ngân sách, mô hình quan hệ Buyer – Supplier, cơ chế phê duyệt và chính sách cách ly dữ liệu đa tổ chức (Multi-tenant Data Isolation).

- Cơ sở thiết kế kiến trúc và cơ sở dữ liệu (Architecture & Database Foundation): Cung cấp đặc tả kiến trúc Microservices ngay từ đầu (API Gateway + 11 dịch vụ nghiệp vụ theo Bounded Context), mô hình Database per Service với 96 thực thể cơ sở dữ liệu và 15 sơ đồ ERD làm đầu vào trực tiếp cho Software Architect và Database Architect.

- Hướng dẫn triển khai Backend, Frontend, API, AI và Message Brokers (Implementation Blueprint): Đặc tả chi tiết 74 yêu cầu chức năng (FR), 42 Use Case 28 trường, 110 Public API (ánh xạ 1:1 theo operation) + 13 Internal API, phân tách rõ trách nhiệm RabbitMQ và Apache Kafka, giao diện người dùng (UI) và nguyên tắc tích hợp dịch vụ Trợ lý mua sắm AI (AI Procurement Assistant).

- Chuẩn hóa kiểm thử, bảo mật và nghiệm thu (QA, Security & Acceptance Basis): Xác lập 24 kịch bản xử lý đồng thời và nhất quán phân tán (CONC-001..CONC-024), các yêu cầu bảo mật theo OWASP ASVS/Top 10 (kèm bảo mật Service-to-Service và Broker), 115 ca kiểm thử chức năng/tích hợp (TC-*) + 22 ca kiểm thử bảo mật (SEC-*) và ma trận truy vết đầu cuối phục vụ đội ngũ QA/QC và hội đồng nghiệm thu.

## 1.2. Bối cảnh dự án (Project Background)

### 1.2.1. Bối cảnh nghiệp vụ (Business Context)

Trong hoạt động vận hành thường nhật của doanh nghiệp, nhu cầu mua sắm hàng hóa và dịch vụ phát sinh liên tục từ nhiều phòng ban chuyên môn như Công nghệ thông tin, Hành chính nhân sự, Vận hành, Sản xuất hoặc Marketing. Một chu trình mua sắm chuẩn mực đòi hỏi sự phối hợp chặt chẽ qua nhiều mắt xích: khởi tạo yêu cầu mua hàng (Purchase Requisition), kiểm tra hạn mức ngân sách, phê duyệt đa cấp, tìm nguồn cung, gửi yêu cầu báo giá (Request for Quotation – RFQ) tới nhiều nhà cung cấp (Supplier), tiếp nhận và so sánh báo giá (Quotation), lựa chọn nhà cung cấp (Supplier Award), phát hành đơn đặt hàng (Purchase Order – PO), quản lý hợp đồng (Contract), tiếp nhận hàng hóa (Goods Receipt), kiểm tra chất lượng (Quality Inspection), xử lý hóa đơn (Supplier Invoice), đối chiếu ba bên (Three-way Matching) và thực hiện thanh toán (Payment).

### 1.2.2. Bối cảnh tổ chức (Organizational Context)

Hoạt động mua sắm không thuộc về một cá nhân hay bộ phận đơn lẻ mà liên kết nhiều vai trò với thẩm quyền và phạm vi dữ liệu khác nhau: Nhân viên yêu cầu (Requester), Trưởng phòng ban (Department Manager), Nhân viên mua sắm (Procurement Officer), Quản lý mua sắm (Procurement Manager), Người phê duyệt (Approver), Nhân viên tài chính (Finance Officer), Nhân viên kho (Warehouse Staff) cùng các đối tác bên ngoài là Nhà cung cấp (Supplier). Sự phức tạp còn gia tăng khi doanh nghiệp cần hợp tác linh hoạt với cả nhà cung cấp tự đăng ký năng lực lẫn nhà cung cấp được mời tham gia từng gói thầu, trong khi vẫn phải kiểm soát độc lập trạng thái hợp tác và bảo mật thông tin cạnh tranh giữa các nhà cung cấp.

---

<!-- pdf-page: 48 -->
#### [Trang 48 / 687]

### 1.2.3. Bối cảnh công nghệ (Technology Context)

Sự phát triển của nền tảng điện toán đám mây, kiến trúc web hiện đại (React, TypeScript), hệ sinh thái backend doanh nghiệp ổn định (Java 21, Spring Boot), hệ quản trị cơ sở dữ liệu quan hệ kết hợp lưu trữ vector (PostgreSQL + pgvector), hàng đợi thông điệp bất đồng bộ (RabbitMQ), lưu trữ đối tượng (MinIO) và các dịch vụ AI xử lý ngôn ngữ tự nhiên/OCR (Python FastAPI) tạo điều kiện xây dựng một hệ thống mua sắm tập trung vừa bảo đảm tính toàn vẹn giao dịch tài chính nghiêm ngặt, vừa khai thác trí tuệ nhân tạo hỗ trợ phân tích và tổng hợp thông tin trong phạm vi phân quyền chặt chẽ.

### 1.2.4. Nhu cầu hình thành hệ thống (System Need)

Khi doanh nghiệp vận hành mua sắm bằng bảng tính rời rạc, email trao đổi thủ công hoặc các công cụ thiếu liên kết dữ liệu, chuỗi chứng từ từ nhu cầu ban đầu tới thanh toán dễ bị đứt gãy, khó kiểm soát ngân sách theo thời gian thực, thiếu khả năng truy xuất lịch sử phê duyệt và tiềm ẩn sai lệch khi đối chiếu hóa đơn. Doanh nghiệp cần một nền tảng chuyên sâu về nghiệp vụ Procurement (không dàn trải thành ERP tổng thể) để chuẩn hóa, tập trung hóa và minh bạch hóa toàn bộ vòng đời mua sắm.

### 1.2.5. Lý do lựa chọn mô hình SaaS đa tổ chức (Rationale for Multi-tenant SaaS Model)

Procurement Hub được thiết kế theo mô hình Web-based Enterprise SaaS Platform đa tổ chức (Multi-tenant SaaS) nhằm mang lại ba giá trị kiến trúc và vận hành trọng yếu: (1) Cho phép nhiều doanh nghiệp mua hàng (Buyer Organization) cùng vận hành trên một nền tảng thống nhất, chuẩn hóa năng lực nâng cấp và bảo trì tập trung; (2) Bảo đảm cách ly dữ liệu tuyệt đối (Data Isolation) giữa các tổ chức thuê bao (Tenant) đối với người dùng, ngân sách, chứng từ mua sắm và nhật ký kiểm toán; (3) Tạo lập hệ sinh thái kết nối thông suốt với Nhà cung cấp, nơi mỗi Supplier chỉ cần một hồ sơ định danh chung nhưng duy trì quan hệ thương mại và trạng thái độc lập với từng Buyer.

## 1.3. Vấn đề cần giải quyết (Problems to Be Solved)

### 1.3.1. Quản lý nhu cầu mua sắm phân tán (Fragmented Procurement Requests)

- Hiện trạng nghiệp vụ: Nhiều phòng ban tự phát sinh nhu cầu mua hàng qua email, tin nhắn hoặc biểu mẫu rời rạc.

- Khó khăn phát sinh: Thiếu đầu mối tổng hợp khiến bộ phận mua sắm khó nắm bắt toàn cảnh nhu cầu, dễ mua trùng lặp hoặc bỏ sót tiến độ xử lý.

- Hậu quả / Rủi ro: Dẫn đến chi phí mua lẻ tăng cao, chậm trễ cung ứng cho hoạt động chuyên môn và không đo lường được trạng thái từng yêu cầu.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần cung cấp Module PR và Kế hoạch mua sắm cho phép tạo PR chuẩn hóa, theo dõi xuyên suốt và hỗ trợ tách hoặc gom nhóm PR linh hoạt sang RFQ/PO.

### 1.3.2. Thiếu kiểm soát ngân sách (Budget Control Challenges)

- Hiện trạng nghiệp vụ: Ngân sách được cấp theo kỳ cho từng phòng ban hoặc danh mục nhưng chỉ được đối chiếu thủ công sau khi đã chi tiêu.

- Khó khăn phát sinh: Không có cơ chế kiểm tra tự động trước khi cam kết chi hoặc ngăn chặn hai yêu cầu đồng thời sử dụng cùng phần ngân sách còn lại.

- Hậu quả / Rủi ro: Gây rủi ro vượt ngân sách nghiêm trọng (budget overrun) và phát sinh tranh chấp nội bộ giữa phòng ban và bộ phận tài chính.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần quản lý kỳ ngân sách, phân bổ theo phòng ban/danh mục, giữ chỗ (Reserve) khi duyệt PR, cam kết (Commit) khi phát hành PO và dùng khóa bi quan chống vượt hạn mức đồng thời.

---

<!-- pdf-page: 49 -->
#### [Trang 49 / 687]

### 1.3.3. Quản lý nhà cung cấp phức tạp (Supplier Management Complexity)

- Hiện trạng nghiệp vụ: Doanh nghiệp tiếp nhận nhà cung cấp từ nhiều nguồn: tự đăng ký giới thiệu năng lực hoặc được cán bộ mua sắm chủ động mời tham gia chào giá.

- Khó khăn phát sinh: Dễ phát sinh hồ sơ nhà cung cấp trùng lặp, thiếu theo dõi hạn giấy phép pháp lý và không tách biệt được trạng thái hợp tác riêng giữa các Buyer trên cùng nền tảng.

- Hậu quả / Rủi ro: Tăng rủi ro hợp tác với nhà cung cấp chưa đạt thẩm định hoặc gây nhầm lẫn trạng thái khóa/phê duyệt giữa các doanh nghiệp mua hàng khác nhau.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần phân tách hồ sơ định danh chung (Supplier) với quan hệ độc lập từng doanh nghiệp (BuyerSupplier), hỗ trợ tự đăng ký, mời qua token chống trùng và quản lý trạng thái độc lập.

### 1.3.4. Khó khăn trong thu thập và so sánh báo giá (Quotation Management Challenges)

- Hiện trạng nghiệp vụ: Gửi RFQ qua email rời rạc dẫn đến thất lạc tệp báo giá, khó kiểm soát hạn chót nộp và khó theo dõi khi nhà cung cấp gửi nhiều bản cập nhật.

- Khó khăn phát sinh: Bộ phận mua sắm mất nhiều thời gian tổng hợp thủ công bảng giá từ nhiều nhà cung cấp có đơn vị, thuế, chiết khấu và thời gian giao hàng khác nhau.

- Hậu quả / Rủi ro: Thiếu minh bạch trong chấm điểm lựa chọn nhà cung cấp và tiềm ẩn nguy cơ rò rỉ thông tin báo giá giữa các đối thủ cạnh tranh.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần quản lý RFQ đa phiên bản, khóa nộp sau hạn, lưu đa phiên bản Quotation, cách ly tuyệt đối báo giá giữa các nhà cung cấp và cung cấp ma trận chấm điểm theo trọng số kèm hỗ trợ chia khối lượng (Split Award).

### 1.3.5. Quy trình phê duyệt thiếu minh bạch (Approval Process Challenges)

- Hiện trạng nghiệp vụ: Thẩm quyền phê duyệt thay đổi theo giá trị đơn hàng, phòng ban và tính chất mua sắm (chuẩn, trực tiếp hay khẩn cấp).

- Khó khăn phát sinh: Phê duyệt qua giấy tờ hoặc email khó xử lý trường hợp duyệt song song, ủy quyền khi quản lý vắng mặt hoặc kiểm soát việc người tạo tự duyệt yêu cầu của mình.

- Hậu quả / Rủi ro: Gây ách tắc tiến độ mua sắm hoặc tạo lỗ hổng kiểm soát nội bộ khi chứng từ bị sửa đổi âm thầm trong lúc đang chờ duyệt.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần động cơ Approval Workflow có phiên bản hóa, hỗ trợ tuần tự/song song (ALL/ANY_ONE), ủy quyền có thời hạn, khóa sửa chứng từ khi chờ duyệt và chống tự phê duyệt tuyệt đối.

### 1.3.6. Khó theo dõi vòng đời đơn đặt hàng (Purchase Order Lifecycle Challenges)

- Hiện trạng nghiệp vụ: Dữ liệu giữa PR, RFQ, Báo giá, Quyết định lựa chọn, Hợp đồng và PO thường bị tách rời ở các tệp độc lập.

- Khó khăn phát sinh: Khó truy vết một PO xuất phát từ PR hay Hợp đồng khung nào, hoặc theo dõi tình trạng xác nhận phiên bản mới nhất của nhà cung cấp.

- Hậu quả / Rủi ro: Dễ dẫn đến đặt hàng vượt trần hợp đồng, nhầm lẫn phiên bản PO khi điều chỉnh và mất khả năng kiểm soát tiến độ thực hiện.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần liên kết chặt chẽ chuỗi chứng từ từ PR/Plan → RFQ/Award/Contract → PO, quản lý phiên bản PO Revision và quy trình Supplier xác nhận đúng phiên bản.

### 1.3.7. Khó kiểm soát giao nhận và chất lượng (Receiving and Quality Control Challenges)

- Hiện trạng nghiệp vụ: Một đơn đặt hàng thường được giao làm nhiều đợt và có thể phát sinh hàng lỗi cần kiểm định chất lượng và hoàn trả.

- Khó khăn phát sinh: Không theo dõi chặt số lượng lũy kế qua từng đợt giao dễ dẫn đến nhận vượt số lượng đặt hoặc thanh toán nhầm cho hàng đã bị loại do không đạt chất lượng.

---

<!-- pdf-page: 50 -->
#### [Trang 50 / 687]

- Hậu quả / Rủi ro: Gây thất thoát hàng hóa, sai lệch tồn kho nhận và thiếu bằng chứng khiếu nại hiệu suất giao hàng của nhà cung cấp.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần hỗ trợ tạo nhiều Goods Receipt cho một PO với khóa chống nhận vượt lượng đặt, tích hợp Quality Inspection phân tách đạt/lỗi và quản lý Purchase Return.

### 1.3.8. Rủi ro trong hóa đơn và thanh toán (Invoice and Payment Risks)

- Hiện trạng nghiệp vụ: Kế toán tiếp nhận lượng lớn hóa đơn giấy/PDF từ nhiều nhà cung cấp cho các đơn hàng giao nhiều lần và thanh toán nhiều đợt.

- Khó khăn phát sinh: Nhập trùng số hóa đơn, bỏ sót sai lệch giữa số lượng đặt (PO), số lượng thực nhận đạt chuẩn (GR) và số lượng xuất hóa đơn (Invoice), hoặc gửi lệnh thanh toán lặp khi retry mạng/webhook.

- Hậu quả / Rủi ro: Gây rủi ro thanh toán trùng, chi trả cho hàng chưa nhận hoặc vượt giá trị thỏa thuận, ảnh hưởng trực tiếp dòng tiền doanh nghiệp.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần kiểm tra chống trùng hóa đơn, thực hiện đối chiếu ba bên (Three-way Matching), giữ hóa đơn sai lệch để giải trình, hỗ trợ thanh toán nhiều đợt kèm Idempotency Key và khử trùng Webhook.

### 1.3.9. Thiếu khả năng truy xuất và kiểm toán (Traceability and Audit Challenges)

- Hiện trạng nghiệp vụ: Khi kiểm toán nội bộ hoặc rà soát tranh chấp, tổ chức cần biết chính xác ai đã thực hiện thay đổi gì, vào lúc nào và dựa trên căn cứ nào.

- Khó khăn phát sinh: Hệ thống rời rạc không lưu vết thay đổi trước/sau (old/new values) hoặc cho phép sửa xóa nhật ký hoạt động.

- Hậu quả / Rủi ro: Không đáp ứng yêu cầu kiểm soát nội bộ, tuân thủ và giải trình trách nhiệm giải trình (accountability) trong doanh nghiệp.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần duy trì bảng Audit Log bất biến (append-only) gắn Correlation ID đầu cuối, lưu vết mọi thay đổi nghiệp vụ, truy cập tài liệu và tác vụ AI.

### 1.3.10. Thiếu công cụ phân tích thông minh (Procurement Intelligence Challenges)

- Hiện trạng nghiệp vụ: Dữ liệu lịch sử giá, hiệu suất giao hàng, điều khoản hợp đồng và chứng từ hóa đơn nằm rải rác dưới dạng văn bản và bảng biểu lớn.

- Khó khăn phát sinh: Nhân sự mua sắm tốn nhiều thời gian đọc hợp đồng dài, đối chiếu lịch sử giá cũ hay nhập liệu thủ công từ hóa đơn PDF mà vẫn đối mặt rủi ro nếu trao toàn quyền quyết định cho AI.

- Hậu quả / Rủi ro: Giảm hiệu suất ra quyết định dựa trên dữ liệu và tăng sai sót nhập liệu thủ công.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần tích hợp Dashboard phân tích, quản trị KPI nhà cung cấp và Trợ lý mua sắm AI (OCR, tóm tắt, so sánh giá, hỏi đáp) tuân thủ chặt chẽ quyền hạn người dùng và nguyên tắc con người phê duyệt cuối.

### 1.3.11. Rủi ro khi sử dụng nền tảng đa tổ chức (Multi-tenant Security Challenges)

- Hiện trạng nghiệp vụ: Nhiều doanh nghiệp mua hàng cạnh tranh và nhiều nhà cung cấp cùng vận hành trên chung một hạ tầng phần mềm SaaS.

- Khó khăn phát sinh: Nếu thiếu lớp kiểm soát Tenant Context nghiêm ngặt ở mọi tầng API, Cache, CSDL, Lưu trữ tệp và Công cụ AI, lỗi IDOR hoặc rò rỉ dữ liệu chéo tổ chức có thể xảy ra.

- Hậu quả / Rủi ro: Mất hoàn toàn uy tín nền tảng, vi phạm bảo mật dữ liệu thương mại và hợp đồng dịch vụ với doanh nghiệp thuê bao.

- Nhu cầu hệ thống cần đáp ứng: Hệ thống cần áp đặt cách ly dữ liệu Tenant và cách ly báo giá Supplier như bất biến kiến trúc cốt lõi ở tất cả lớp xử lý.

---

<!-- pdf-page: 51 -->
#### [Trang 51 / 687]

## 1.4. Phạm vi hệ thống (System Scope)

### 1.4.1. Phạm vi tổng thể (Overall Scope)

Procurement Hub là nền tảng SaaS trên nền web quản lý toàn diện vòng đời mua sắm doanh nghiệp theo mô hình Multi-tenant, kết nối ba khối tác nhân chính: Nền tảng quản trị (Platform), Tổ chức mua hàng (Buyer Organization) và Nhà cung cấp (Supplier), với sự hỗ trợ của Trợ lý mua sắm AI độc lập có kiểm soát phân quyền.

### 1.4.2. Phạm vi chức năng (Functional Scope)

Hệ thống bao gồm đầy đủ 23 module nghiệp vụ và kỹ thuật sau:

**Bảng 2. Danh sách 23 Module trong phạm vi chức năng Procurement Hub (23 In-Scope Modules)**


| Mã Module | Tiền tố FR | Tên Module (Tiếng Việt / English) |
| --- | --- | --- |
| MOD-01 | FR-AUTH | Quản lý xác thực và phân quyền (Authentication and Authorization) |
| MOD-02 | FR-PLAT | Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management) |
| MOD-03 | FR-ORG | Quản lý tổ chức doanh nghiệp (Organization Management) |
| MOD-04 | FR-BUD | Quản lý ngân sách (Budget Management) |
| MOD-05 | FR-SUP | Quản lý nhà cung cấp (Supplier Management) |
| MOD-06 | FR-CAT | Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog) |
| MOD-07 | FR-PR | Quản lý yêu cầu mua hàng (Purchase Requisition Management) |
| MOD-08 | FR-PLAN | Quản lý kế hoạch mua sắm (Purchase Planning) |
| MOD-09 | FR-APR | Quản lý quy trình phê duyệt (Approval Workflow Management) |
| MOD-10 | FR-RFQ | Quản lý yêu cầu báo giá (RFQ Management) |
| MOD-11 | FR-QUO | Quản lý báo giá (Quotation Management) |
| MOD-12 | FR-EVAL | Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection) |
| MOD-13 | FR-PO | Quản lý đơn đặt hàng (Purchase Order Management) |
| MOD-14 | FR-CON | Quản lý hợp đồng (Contract Management) |
| MOD-15 | FR-GR | Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection) |
| MOD-16 | FR-INV | Quản lý hóa đơn (Invoice Management) |
| MOD-17 | FR-PAY | Quản lý thanh toán (Payment Management) |

---

<!-- pdf-page: 52 -->
#### [Trang 52 / 687]


| Mã Module | Tiền tố FR | Tên Module (Tiếng Việt / English) |
| --- | --- | --- |
| MOD-18 | FR-DOC | Quản lý tài liệu mua sắm (Procurement Document Management) |
| MOD-19 | FR-NOTI | Quản lý thông báo (Notification Management) |
| MOD-20 | FR-PERF | Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management) |
| MOD-21 | FR-ANA | Quản lý bảng điều khiển và phân tích (Dashboard and Analytics) |
| MOD-22 | FR-AI | Trợ lý mua sắm AI (AI Procurement Assistant) |
| MOD-23 | FR-AUD | Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management) |

### 1.4.3. Phạm vi tác nhân (Actor Scope)

Hệ thống phục vụ các tác nhân người dùng chính gồm: Platform Admin, Buyer Organization (thực thể tổ chức), Company Admin, Requester, Department Manager, Procurement Officer, Procurement Manager, Approver, Finance Officer, Warehouse Staff và Supplier; cùng các tác nhân hệ thống ngoài gồm Dịch vụ AI (AI Service), Máy chủ Email (SMTP/Email Provider), Cổng thanh toán/Ngân hàng (Payment Gateway) và Hệ thống ERP/Kế toán đối tác qua Webhook.

### 1.4.4. Phạm vi nghiệp vụ (Business Scope)

- Hoạch định và kiểm soát nhu cầu: Quản lý tổ chức phục vụ mua sắm, quản lý ngân sách, lập yêu cầu mua hàng (PR), lập kế hoạch mua sắm (Purchase Plan) và tách/gom PR.

- Nhà cung cấp và tìm nguồn cung: Tự đăng ký/mời nhà cung cấp, xác minh KYB, quản lý quan hệ BuyerSupplier độc lập, danh mục sản phẩm/dịch vụ, phát hành RFQ, thu thập và đánh giá báo giá, trao thầu một hoặc nhiều nhà cung cấp.

- Thực hiện đơn hàng, giao nhận và tài chính mua sắm: Quản lý hợp đồng (trước hoặc gắn PO), phát hành và xác nhận phiên bản PO, nhận hàng nhiều đợt, kiểm tra chất lượng (QC), trả hàng, tiếp nhận/OCR hóa đơn, đối chiếu ba bên, thanh toán nhiều đợt và đối soát.

- Quản trị, phân tích và AI: Lưu trữ tài liệu, thông báo đa kênh, đánh giá hiệu suất và rủi ro nhà cung cấp, bảng điều khiển/báo cáo phân tích, Trợ lý mua sắm AI và Nhật ký kiểm toán bất biến.

### 1.4.5. Phạm vi ngoài hệ thống (Out of Scope)

Procurement Hub tập trung chuyên sâu vào nghiệp vụ Mua sắm (Procurement), không mở rộng thành hệ thống ERP tổng thể. Các nghiệp vụ sau nằm ngoài phạm vi xây dựng của hệ thống:

- Quản trị nhân sự tổng thể (HRM), chấm công, tuyển dụng và tính lương.

- Quản trị quan hệ khách hàng (CRM) và quản lý bán hàng (Sales Management).

- Quản lý sản xuất (Manufacturing Management) và điều độ dây chuyền sản xuất.

- Hệ thống kế toán tổng hợp đầy đủ (Full Accounting System: sổ cái tổng hợp, báo cáo tài chính thuế toàn doanh nghiệp).

- Hệ thống quản lý kho tổng thể (Full WMS: điều phối vị trí kệ bin, xuất kho bán hàng, kiểm kê toàn kho).

- Các nghiệp vụ ERP khác không trực tiếp phục vụ quy trình mua sắm.

---

<!-- pdf-page: 53 -->
#### [Trang 53 / 687]

## 1.5. Mục tiêu tổng thể (Overall Objectives)

### 1.5.1. Mục tiêu nghiệp vụ (Business Objectives)

- Tập trung hóa và chuẩn hóa toàn bộ quy trình mua sắm từ khâu phát sinh nhu cầu đến hoàn tất thanh toán.

- Kiểm soát chặt chẽ chi phí và hạn mức ngân sách trước khi cam kết chi tiêu.

- Nâng cao năng lực thẩm định, quản trị quan hệ và đánh giá hiệu suất nhà cung cấp theo từng doanh nghiệp.

- Minh bạch hóa quy trình yêu cầu báo giá, chấm điểm đánh giá đa tiêu chí và lựa chọn nhà cung cấp.

- Chuẩn hóa quy trình phê duyệt linh hoạt có điều kiện và truy vết đầy đủ trách nhiệm giải trình.

- Theo dõi xuyên suốt vòng đời chứng từ mua sắm, giảm thiểu rủi ro trùng lặp hóa đơn, thanh toán trùng hoặc sai lệch nhận hàng.

- Nâng cao khả năng kiểm toán và hỗ trợ ra quyết định mua sắm dựa trên dữ liệu thực tế.

### 1.5.2. Mục tiêu hệ thống (System Objectives)

- Vận hành đồng thời nhiều doanh nghiệp mua hàng trên một nền tảng SaaS với cơ chế cách ly dữ liệu Tenant tuyệt đối.

- Triển khai đầy đủ 23 module nghiệp vụ với liên kết dữ liệu xuyên suốt PR – Plan – RFQ – Quotation – Award – Contract – PO – GR – QC – Invoice – Payment.

- Hỗ trợ đầy đủ quy trình mua sắm chuẩn qua RFQ, mua sắm trực tiếp, mua sắm khẩn cấp, hợp đồng có trước PO, tách PR, chia khối lượng trao thầu, giao hàng nhiều đợt và thanh toán nhiều đợt.

- Hỗ trợ song song hai mô hình nhà cung cấp tự đăng ký và nhà cung cấp được mời qua token chống trùng lặp.

- Tích hợp Trợ lý AI phục vụ phân tích và trích xuất dữ liệu trong đúng phạm vi quyền hạn người dùng, không thay thế quyết định con người.

- Bảo đảm tính nhất quán dữ liệu tuyệt đối dưới tác động đồng thời trên các giao dịch ngân sách, phân bổ, nhận hàng và thanh toán.

### 1.5.3. Mục tiêu kỹ thuật (Technical Objectives)

- Áp dụng kiến trúc Microservices Architecture ngay từ giai đoạn đầu (API Gateway + 11 Domain Services có Bounded Context & Data Ownership độc lập) kết hợp Clean Architecture và các nguyên lý SOLID bên trong từng service.

- Triển khai đồng bộ hạ tầng truyền thông điệp kép: RabbitMQ cho các tác vụ nền, Email, OCR và Dead Letter Queue; Apache Kafka (KRaft) cho Domain Event Streaming, CQRS Read Projections, đồng bộ dữ liệu liên dịch vụ và Centralized Audit Pipeline.

- Tách riêng dịch vụ AI bằng Python/FastAPI giao tiếp qua Signed Internal Context và các Internal Read Tools do Backend kiểm soát quyền.

- Thiết kế API nhất quán theo chuẩn OpenAPI (Public API /api/v1 qua Gateway và Internal API /internal/v1), hỗ trợ Idempotency Key, Contract Testing và triển khai qua Docker.

### 1.5.4. Mục tiêu chất lượng và nghiệm thu (Quality and Acceptance Objectives)

- Mọi yêu cầu chức năng đều mang mã định danh duy nhất (FR-*) và liên kết rõ ràng tới Use Case (UC-*), Quy tắc nghiệp vụ (BR-*), Quyền (PERM-*), Thực thể (ENT-*), API (API-*), Sơ đồ (DIAG-*) và Ca kiểm thử (TC-*).

- Mọi nghiệp vụ trọng yếu đều có đặc tả Use Case đầy đủ luồng chính, luồng thay thế, luồng ngoại lệ và tiêu chí nghiệm thu rõ ràng.

- Toàn bộ quy trình, cấu trúc dữ liệu và kiến trúc được trực quan hóa bằng sơ đồ kỹ thuật chuẩn mực, đồng bộ hoàn toàn với đặc tả văn bản và từ điển dữ liệu.

---

<!-- pdf-page: 54 -->
#### [Trang 54 / 687]

## 1.6. Định nghĩa và thuật ngữ (Definitions and Terminology)

Bảng dưới đây chuẩn hóa các thuật ngữ nghiệp vụ và kỹ thuật cốt lõi được sử dụng nhất quán trong toàn bộ tài liệu (chi tiết mở rộng tại Phụ lục N):

**Bảng 3. Bảng thuật ngữ chuẩn hóa hệ thống Procurement Hub (Standardized Terminology Table)**


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa (Definition) | Phạm vi (Scope) | Module liên quan |
| --- | --- | --- | --- | --- |
| Tenant | Multi-tenant Organization | Đơn vị thuê bao độc lập trên nền tảng SaaS (tương ứng một Tổ chức mua hàng), đóng vai trò ranh giới cách ly dữ liệu tuyệt đối. | Toàn hệ thống | MOD-01, MOD-02 |
| Buyer Organization | Buyer Organization (Tổ chức mua hàng) | Doanh nghiệp sử dụng Procurement Hub để thực hiện hoạt động quản lý nhu cầu, tìm nguồn cung, đặt hàng và thanh toán. | Nghiệp vụ mua sắm | MOD-02, MOD-03 |
| Supplier | Supplier (Nhà cung cấp) | Tổ chức hoặc cá nhân cung ứng hàng hóa, dịch vụ; sở hữu hồ sơ định danh dùng chung và giao dịch với từng Buyer qua quan hệ độc lập. | Cổng nhà cung cấp | MOD-05, MOD-11 |
| BuyerSupplier | Buyer-Supplier Relationship | Thực thể quan hệ độc lập giữa một Buyer Tenant cụ thể và một Supplier cụ thể, quản lý trạng thái phê duyệt, mã nội bộ, hạn mức và đánh giá riêng. | Cách ly quan hệ | MOD-05, MOD-20 |
| Purchase Requisition (PR) | Yêu cầu mua hàng | Chứng từ đề xuất nhu cầu mua sắm hàng hóa hoặc dịch vụ phát sinh từ phòng ban trước khi được kiểm tra ngân sách và phê duyệt. | Khởi tạo nhu cầu | MOD-07 |
| Purchase Plan | Kế hoạch mua sắm | Kế hoạch tổng hợp các nhu cầu mua sắm theo kỳ, nhóm danh mục và dự toán ngân sách để tối ưu tìm nguồn cung. | Hoạch định mua sắm | MOD-08 |
| Request for Quotation (RFQ) | Yêu cầu báo giá | Thư mời chào giá chính thức từ Buyer gửi cho một hoặc nhiều nhà cung cấp kèm quy cách, số lượng và hạn nộp. | Tìm nguồn cung | MOD-10 |
| Quotation | Báo giá | Đề xuất thương mại và kỹ thuật của Supplier phản hồi cho một RFQ, hỗ trợ quản lý nhiều phiên bản trước hạn đóng thầu. | Phản hồi chào giá | MOD-11 |

---

<!-- pdf-page: 55 -->
#### [Trang 55 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa (Definition) | Phạm vi (Scope) | Module liên quan |
| --- | --- | --- | --- | --- |
| Supplier Award | Lựa chọn nhà cung cấp /Trao thầu | Quyết định phê duyệt lựa chọn một hoặc nhiều nhà cung cấp trúng thầu dựa trên điểm đánh giá tổng hợp và phân bổ khối lượng. | Đánh giá & lựa chọn | MOD-12 |
| Purchase Order (PO) | Đơn đặt hàng | Cam kết mua hàng chính thức có giá trị pháp lý/thương mại giữa Buyer và Supplier, sinh từ kết quả lựa chọn hoặc mua sắm trực tiếp/khẩn cấp hợp lệ. | Thực hiện đơn hàng | MOD-13 |
| Contract | Hợp đồng | Thỏa thuận pháp lý ràng buộc điều khoản, giá trị trần và thời hạn hiệu lực với Supplier; có thể lập trước PO (hợp đồng khung) hoặc gắn với PO. | Quản lý hợp đồng | MOD-14 |
| Goods Receipt (GR) | Phiếu nhận hàng | Chứng từ kho xác nhận số lượng hàng hóa/dịch vụ thực tế đã giao theo từng đợt của một PO. | Giao nhận hàng | MOD-15 |
| Quality Inspection (QC) | Kiểm tra chất lượng | Quy trình kiểm định chất lượng hàng hóa tại thời điểm nhận để phân loại số lượng đạt chuẩn và hàng lỗi/từ chối. | Kiểm soát chất lượng | MOD-15 |
| Supplier Invoice | Hóa đơn nhà cung cấp | Chứng từ tài chính yêu cầu thanh toán do Supplier phát hành hoặc Buyer tiếp nhận gắn với PO và phiếu nhận hàng. | Xử lý hóa đơn | MOD-16 |
| Three-way Matching | Đối chiếu ba bên | Cơ chế kiểm soát tự động đối khớp số lượng, đơn giá và thuế giữa ba chứng từ: Purchase Order, Goods Receipt (đạt QC) và Supplier Invoice. | Kiểm soát tài chính | MOD-16 |
| Payment | Thanh toán | Giao dịch giải ngân thực tế (một lần hoặc nhiều đợt) phân bổ cho một hoặc nhiều hóa đơn đã được đối chiếu và phê duyệt. | Thanh toán | MOD-17 |
| Approval Workflow | Quy trình phê duyệt | Cấu hình chuỗi bước phê duyệt có phiên bản hỗ trợ rẽ nhánh điều kiện, duyệt tuần tự/song song, ủy quyền và chống tự duyệt. | Kiểm soát nội bộ | MOD-09 |

---

<!-- pdf-page: 56 -->
#### [Trang 56 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa (Definition) | Phạm vi (Scope) | Module liên quan |
| --- | --- | --- | --- | --- |
| Audit Log | Nhật ký kiểm toán | Bản ghi bất biến lưu vết toàn bộ thao tác tạo, sửa, đổi trạng thái, truy cập nhạy cảm và tương tác AI phục vụ kiểm toán. | An toàn & kiểm toán | MOD-23 |
| AI Procurement Assistant | Trợ lý mua sắm AI | Dịch vụ AI hỗ trợ tra cứu, tóm tắt, trích xuất OCR và phân tích dữ liệu mua sắm trong đúng quyền hạn người dùng, không tự quyết định thay con người. | Trí tuệ nhân tạo | MOD-22 |
| Data Isolation | Cách ly dữ liệu | Cơ chế kỹ thuật bảo đảm dữ liệu của các Tenant và dữ liệu mật giữa các Supplier cạnh tranh không thể bị truy cập chéo. | Bảo mật đa tổ chức | MOD-01, MOD-02 |
| Idempotency Key | Khóa chống lặp giao dịch | Mã định danh duy nhất do Client/Webhook gửi trong Header để bảo đảm các yêu cầu ghi quan trọng (thanh toán, gửi duyệt, webhook) không tạo bản ghi trùng khi retry. | Xử lý đồng thời | MOD-17, MOD-23 |
| Optimistic Locking | Khóa lạc quan | Cơ chế kiểm soát cập nhật đồng thời bằng cột version; từ chối ghi đè nếu bản ghi đã bị sửa bởi giao dịch khác trước đó (HTTP 409 Conflict). | Toàn vẹn dữ liệu | Tất cả Entity chính |
| Pessimistic Locking | Khóa bi quan | Cơ chế khóa hàng cơ sở dữ liệu (SELECT ... FORUPDATE) trong giao dịch ngắn để tuần tự hóa truy cập vào số dư ngân sách, số lượng nhận hoặc hạn mức thanh toán. | Xử lý đồng thời | MOD-04, MOD-15, MOD-17 |
| Microservices Architecture | Kiến trúc Microservices | Kiến trúc Backend phân rã ngay từ đầu thành các dịch vụ độc lập theo Bounded Context, sở hữu DB riêng và giao tiếp qua API Gateway / REST / RabbitMQ / Apache Kafka. | Kiến trúc hệ thống | Chương 11 |
| Clean Architecture | Kiến trúc sạch | Mô hình phân lớp Presentation → Application → Domain ← Infrastructure bên trong từng Java Microservice bảo đảm lõi nghiệp vụ không phụ thuộc framework. | Kiến trúc phần mềm | Chương 11 |

---

<!-- pdf-page: 57 -->
#### [Trang 57 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa (Definition) | Phạm vi (Scope) | Module liên quan |
| --- | --- | --- | --- | --- |
| CIA Triad | Bộ ba Bảo mật C-I-A & Trách nhiệm giải trình | Ba trụ cột an toàn thông tin gồm Bảo mật (Confidentiality), Toàn vẹn (Integrity), Sẵn sàng (Availability) kết hợp Truy vết trách nhiệm (Accountability). | Bảo mật tổng thể | Chương 7, Chương 15 |
| Defense in Depth | Phòng thủ nhiều lớp | Nguyên tắc bố trí nhiều tầng kiểm soát bảo mật độc lập (Nginx Edge, API Gateway, Signed Internal Context, RBAC/Scope, DB per Service + Tenant Predicate, MinIO) bảo đảm an toàn hệ thống. | Kiến trúc bảo mật | Chương 7, Chương 15 |
| Database per Service | Cơ sở dữ liệu tách biệt theo Service | Mỗi Microservice sở hữu hoàn toàn database/schema và user DB riêng; tuyệt đối không dùng SQL JOIN hoặc Foreign Key xuyên service. | Dữ liệu & Kiến trúc | Chương 10, Chương 11 |
| Apache Kafka | Nền tảng truyền luồng sự kiện Kafka | Event Streaming Broker (chế độ KRaft) chuyên trách Domain Event Streaming, đồng bộ đa consumer, CQRS Read Model, Audit stream và Event Replay. | Tích hợp bất đồng bộ | Chương 11, Chương 12 |
| RabbitMQ | Hàng đợi thông điệp RabbitMQ | Task/Command Message Broker chuyên trách Background Jobs (Email, Notification, OCR, Malware Scan, ERP Webhook) có Manual Ack, Retry và DLQ. | Tích hợp bất đồng bộ | Chương 11, Chương 12 |
| Transactional Outbox | Mẫu Hộp thư đi Giao dịch | Ghi sự kiện cần phát vào bảng outbox_events trong cùng ACID Transaction của dữ liệu nghiệp vụ trước khi đẩy ra Kafka/RabbitMQ để chống mất sự kiện. | Nhất quán dữ liệu | Chương 8, Chương 10 |
| Saga Pattern | Mẫu điều phối Giao dịch phân tán Saga | Cơ chế phối hợp quy trình đa Microservices bằng chuỗi giao dịch cục bộ kèm sự kiện và hành động bù trừ (Compensation) khi xảy ra lỗi bước sau. | Giao dịch phân tán | Chương 8, Chương 11 |
| API Gateway | Cổng truy cập API thống nhất | Thành phần Spring Cloud Gateway đứng sau Nginx Edge chịu trách nhiệm Routing, xác thực JWT, Rate Limit, gắn Correlation ID và Signed Internal Context. | Biên hệ thống | Chương 11, Chương 12 |

---

<!-- pdf-page: 58 -->
#### [Trang 58 / 687]


| Thuật ngữ (Term) | Tên đầy đủ (Full Name) | Định nghĩa (Definition) | Phạm vi (Scope) | Module liên quan |
| --- | --- | --- | --- | --- |
| Eventual Consistency | Tính nhất quán cuối cùng | Trạng thái dữ liệu đồng bộ giữa các DB dịch vụ (như Finance Snapshot hoặc Analytics Read Model) hoàn tất sau một độ trễ ngắn qua Kafka event kèm Idempotent Verify. | Nhất quán phân tán | Chương 8, Chương 9 |
| Refresh Token Rotation | Xoay vòng Refresh Token | Kỹ thuật cấp lại cặp token mới và vô hiệu hóa tức thì Refresh Token cũ sau mỗi lần dùng nhằm phát hiện đánh cắp phiên. | Quản lý phiên | MOD-01, Chương 15 |
| Pre-signed URL | URL truy cập có chữ ký thời hạn ngắn | Liên kết tải xuống/tải lên tạm thời do Backend ký số cho đối tượng lưu trên MinIO, có thời hạn ngắn (TTL đề xuất 300 giây) thay vì mở public bucket. | Bảo mật tài liệu | MOD-18, Chương 15 |
| Content Security Policy (CSP) | Chính sách bảo mật nội dung trình duyệt | Header HTTP quy định nguồn script, style và kết nối hợp lệ trên trình duyệt nhằm giảm thiểu tác động của tấn công XSS và tiêm mã. | Bảo mật Frontend | Chương 7, Chương 15 |
| SSRF | Server-Side Request Forgery | Lỗ hổng cho phép kẻ tấn công lợi dụng máy chủ Backend/AI thực hiện truy vấn mạng tới tài nguyên nội bộ trái phép (metadata cloud, Redis, DB nội bộ). | Bảo mật tích hợp | Chương 15 |
| Non-root Container | Container không chạy quyền root | Thiết lập USER không đặc quyền bên trong Dockerfile để hạn chế leo thang đặc quyền nếu ứng dụng trong container bị khai thác. | Bảo mật Docker | Chương 15 |
| RPO / RTO | Recovery Point Objective / Recovery Time Objective | Mục tiêu điểm phục hồi dữ liệu tối đa chấp nhận mất (RPO) và thời gian phục hồi vận hành tối đa (RTO) trong kế hoạch dự phòng thảm họa (giá trị mục tiêu triển khai). | Sao lưu & Phục hồi | Chương 9, Chương 15 |
| Security Incident Response | Quy trình ứng phó sự cố bảo mật | Quy trình chuẩn 6 bước xử lý sự cố an toàn thông tin: Phát hiện → Đánh giá → Cô lập → Khắc phục → Khôi phục → Báo cáo & Rút kinh nghiệm. | Vận hành bảo mật | Chương 15 |

---

<!-- pdf-page: 59 -->
#### [Trang 59 / 687]

## 1.7. Tài liệu tham khảo (References)

**Bảng 4. Danh mục tiêu chuẩn và tài liệu tham khảo (References Catalogue)**


| Mã tham chiếu | Tên tiêu chuẩn / Tài liệu (Standard /Reference) | Mục đích áp dụng trong SRS |
| --- | --- | --- |
| REF-01 | ISO/IEC/IEEE 29148:2018 – Systems and software engineering — Life cycle processes — Requirements engineering | Chuẩn cấu trúc đặc tả yêu cầu chức năng, phi chức năng, thuộc tính kiểm chứng và ma trận truy vết. |
| REF-02 | IEEE Std 830-1998 – Recommended Practice for Software Requirements Specifications (Tài liệu tham khảo lịch sử) | Tham khảo cấu trúc mô tả tổng quan hệ thống, giao diện và đặc tả yêu cầu. |
| REF-03 | OMG Unified Modeling Language (UML) Specification v2.5.1 | Chuẩn ký pháp cho Sơ đồ Use Case, Sơ đồ Tuần tự, Sơ đồ Lớp và Sơ đồ Trạng thái. |
| REF-04 | OMG Business Process Model and Notation (BPMN) Specification v2.0 | Chuẩn ký pháp cho các sơ đồ quy trình nghiệp vụ đa tác nhân (Pool, Lane, Event, Gateway, Message Flow). |
| REF-05 | OWASP Application Security Verification Standard (ASVS) & OWASP Top 10 | Chuẩn kiểm soát bảo mật xác thực, phân quyền RBAC/IDOR, chống SQLi/XSS/CSRF và an toàn tải tệp. |
| REF-06 | W3C Web Content Accessibility Guidelines (WCAG) 2.1 Level AA | Tiêu chuẩn thiết kế khả năng tiếp cận và độ tương phản giao diện web. |
| REF-07 | Tài liệu kỹ thuật chính thức của công nghệ lựa chọn (Java 21, Spring Boot 3, Spring Cloud Gateway, PostgreSQL 16, Apache Kafka KRaft, RabbitMQ, Redis 7, React 18, FastAPI) | Tham chiếu kỹ thuật cho kiến trúc Microservices, Database per Service, Transactional Outbox, khóa giao dịch và xác thực. |

## 1.8. Đối tượng đọc tài liệu (Intended Audience)

**Bảng 5. Đối tượng đọc và mục đích sử dụng tài liệu (Intended Audience)**


| Vai trò (Role) | Mục đích sử dụng tài liệu SRS (Usage Purpose) |
| --- | --- |
| Product Owner / Project Manager | Xác nhận phạm vi 23 module, quản lý ưu tiên phát hành, theo dõi tiến độ và làm căn cứ nghiệm thu sản phẩm. |
| Business Analyst / System Analyst | Làm nguồn chuẩn hóa quy trình nghiệp vụ (Chương 3), Use Case (Chương 6), quy tắc nghiệp vụ và quản lý thay đổi yêu cầu. |
| Software Architect / Technical Lead | Thiết kế chi tiết ranh giới 11 Microservices + API Gateway, Clean Architecture nội bộ, Saga/Outbox, hợp đồng Kafka/RabbitMQ và tích hợp AI (Chương 8, 11). |
| Database Architect | Triển khai mô hình Database per Service (11 Logical PostgreSQL DB cô lập), 15 ERD, 96 thực thể, chỉ mục 1M user và kiểm soát không dùng FK chéo service (Chương 10, Phụ lục K). |
| Backend Developer | Phát triển từng Microservice độc lập, Internal/Public API (Chương 12), kiểm soát Signed Context / Tenant Isolation (Chương 7), Outbox và Idempotent Consumer (Chương 8). |
| Frontend Developer | Xây dựng các Portal và màn hình giao diện theo đặc tả UI, bộ lọc, trạng thái và tiêu chuẩn WCAG 2.1 AA (Chương 5). |

---

<!-- pdf-page: 60 -->
#### [Trang 60 / 687]


| Vai trò (Role) | Mục đích sử dụng tài liệu SRS (Usage Purpose) |
| --- | --- |
| Security Engineer | Rà soát bảo mật đa tầng: API Gateway, Signed Internal Token, DB-per-Service isolation, Kafka ACL, RabbitMQ Vhost, Webhook HMAC và AI Security (Chương 7, 15). |
| QA/QC Engineer | Xây dựng bộ kiểm thử toàn diện: Unit, Integration, Contract, Broker DLQ/Replay và Security bao phủ 115 Test Cases + 22 Security Test Cases (Chương 13, 15, Phụ lục L, M). |
| DevOps Engineer | Thiết lập hạ tầng Docker Compose, Nginx, API Gateway, 11 Services, PostgreSQL cluster, Redis, RabbitMQ, Kafka KRaft, MinIO và Prometheus/Grafana/Loki/OTel (Chương 11, 15). |

## 1.9. Cấu trúc tài liệu (Document Organization)

Tài liệu SRS được tổ chức chặt chẽ thành 15 chương chính và 14 phụ lục truy vết (Phụ lục A đến Phụ lục N), bảo đảm luồng chuyển tiếp logic từ bài toán nghiệp vụ đến thiết kế kiến trúc, dữ liệu, API, kiểm thử, bảo mật kỹ thuật và triển khai:

**Bảng 6. Cấu trúc tổng thể tài liệu SRS (Document Structure Overview)**


| Phần / Chương | Nội dung trọng tâm & Mối liên kết (Content & Cross-Chapter Linkage) |
| --- | --- |
| Chương 1. Giới thiệu (Introduction) | Trình bày mục đích, bối cảnh nghiệp vụ/tổ chức/công nghệ, 11 nhóm vấn đề cần giải quyết, phạm vi 23 module, mục tiêu, thuật ngữ và tham chiếu. |
| Chương 2. Mô tả tổng quan hệ thống (Overall System Description) | Làm rõ vị trí sản phẩm trong hệ sinh thái doanh nghiệp, tổng quan kiến trúc, môi trường vận hành, tóm tắt 23 module, đặc điểm tác nhân và ràng buộc hệ thống. |
| Chương 3. Mô hình hóa quy trình nghiệp vụ (Business Process Modeling) | Đặc tả chi tiết 28 quy trình nghiệp vụ chuẩn 12 trường kèm 12 sơ đồ BPMN 2.0 phân tách Swimlane Buyer – Supplier – AI. |
| Chương 4. Tác nhân và phân quyền (Actors and Access Control) | Danh mục 13 tác nhân, mô hình kế thừa, RBAC kết hợp 6 phạm vi dữ liệu (Scope), ma trận quyền 23 module và kiểm soát truy cập AI. |
| Chương 5. Yêu cầu giao diện người dùng (User Interface Requirements) | Nguyên tắc UX/UI, bố cục đa Portal và đặc tả chi tiết 15 nhóm màn hình trọng yếu (thành phần, bộ lọc, hành động, trạng thái UI, WCAG 2.1 AA). |
| Chương 6. Yêu cầu chức năng (Functional Requirements) | Đặc tả toàn bộ 74 yêu cầu chức năng trên 23 module (đủ cả 23 sơ đồ trạng thái DIAG-SM-01..DIAG-SM-23), 7 cụm chức năng Use Case nhúng trực tiếp 7 sơ đồ Use Case và 23 sơ đồ tuần tự (DIAG-SEQ-01..DIAG-SEQ-23), 42 bảng đặc tả Use Case 28 trường và quy tắc truy vết. |
| Chương 7. Yêu cầu bảo mật (Security Requirements) | Phân tích mối đe dọa và yêu cầu bảo mật Microservices: API Gateway, Signed Internal Context, cách ly DB per Service, Kafka/RabbitMQ Security, bảo mật báo giá, IDOR, Webhook HMAC và AI Security. |
| Chương 8. Xử lý đồng thời và nhất quán dữ liệu (Concurrency and Data Consistency) | Nhất quán giao dịch phân tán: Transactional Outbox, Eventual Consistency, Saga (SAGA-01..SAGA-04), Idempotency, khóa lạc quan/bi quan và 24 kịch bản (CONC-001..CONC-024). |
| Chương 9. Yêu cầu phi chức năng (Non-Functional Requirements) | Đặc tả 20 yêu cầu chất lượng trên 19 khía cạnh (9.1–9.19, gồm SLO/DR & AI Lifecycle Governance) phân loại rõ [CONFIRMED] /[PROPOSED] / [OPEN]. |

---

<!-- pdf-page: 61 -->
#### [Trang 61 / 687]


| Phần / Chương | Nội dung trọng tâm & Mối liên kết (Content & Cross-Chapter Linkage) |
| --- | --- |
| Chương 10. Mô hình dữ liệu và thiết kế cơ sở dữ liệu (Data Model and Database Design) | Kiến trúc Database per Service (11 Logical PostgreSQL DB), kỷ luật thiết kế 8 bước (1-1/1-N/N-N, CHECK, Soft Delete, Index 1M), 15 sơ đồ ERD (phân biệt FK nội bộ vs Logical UUID Ref) và đặc tả 96 thực thể. |
| Chương 11. Kiến trúc hệ thống và tích hợp (System Architecture and Integration) | Microservices Architecture (Gateway + 11 Services), Clean Architecture/SOLID/DDD nội bộ, thiết kế chi tiết RabbitMQ & Apache Kafka KRaft, Ma trận chọn Broker, Saga/Outbox, Redis/MinIO/AI và 5 sơ đồ DIAG-MS-01..05. |
| Chương 12. Đặc tả API và Hợp đồng thông điệp (API and Messaging Requirements) | Quy ước RESTful, API Gateway, 110 Public API (1:1 Method/Path) + 13 Internal API (/internal/v1/*), hợp đồng RabbitMQ Message và hợp đồng Apache Kafka Versioned Event Envelope. |
| Chương 13. Kiểm thử và nghiệm thu (Testing and Acceptance) | Chiến lược kiểm thử Microservices (Unit, Integration, Consumer-Driven Contract, Inter-Service, RabbitMQ DLQ, Kafka Replay/Dedup, Saga Recovery, AI, UAT), 115 Test Cases và tiêu chí nghiệm thu. |
| Chương 14. Phân tích rủi ro và quản lý tài liệu (Risk Analysis and Document Control) | Phân tích rủi ro Microservices, vận hành song song RabbitMQ + Kafka, nhất quán phân tán, bảo mật, AI và bảng kiểm soát phiên bản v2.2. |
| Chương 15. Hướng dẫn bảo mật kỹ thuật và triển khai hệ thống (Technical Security and Deployment Guide) | Hướng dẫn bảo mật kỹ thuật phi mã nguồn: CIA Triad, JWT Rotation qua Identity/Gateway, Platform MFA bắt buộc, 12 lỗ hổng phổ biến, Spring Security + Signed Internal Context, DB-per-Service Roles + MinIO Pre-signed URL, Docker/Broker Hardening, Centralized Audit qua Kafka, 22 ca SEC-001..SEC-022 và Checklist 21 miền. |
| Phụ lục A – N (Appendices A to N) | 14 danh mục tổng hợp & tra cứu nhanh: Tác nhân, Module, FR, BR, Use Case, Entity, API, 23 Sơ đồ trạng thái, Sơ đồ lớp, Mã lỗi, Từ điển dữ liệu, Test Case, Ma trận truy vết và Thuật ngữ. |

---
