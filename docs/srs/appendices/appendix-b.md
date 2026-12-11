# Phụ lục B. Danh mục Module (Module Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `537` – `539`

---

<!-- pdf-page: 537 -->
#### [Trang 537 / 687]

# PHỤ LỤC B. DANH MỤC MODULE (MODULE CATALOGUE)

**Bảng 633. Tổng hợp danh mục 23 Module và Phân bổ vào 11 Microservices (Module Catalogue)**


| Module ID | Service Sở hữu (DB) | Tên Module (Tiếng Việt /English) | Mô tả chức năng | Phụ thuộc |
| --- | --- | --- | --- | --- |
| MOD-01 | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | Quản lý xác thực và phân quyền (Authentication and Authorization) | Quản lý đăng ký, đăng nhập, xác thực email, bắt buộc MFA (MUST) cho Platform Admin, quản lý phiên JWT/Refresh Token, vai trò RBAC, phân quyền theo phạm vi dữ liệu và cách ly truy cập theo Tenant. | MOD-02, MOD-03, MOD-23 |
| MOD-02 | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | Quản lý nền tảng và tổ chức thuê bao (Platform and Tenant Management) | Quản lý vòng đời Tenant (đăng ký, kích hoạt, tạm ngừng, hủy), gói dịch vụ (Subscription Plan), hạn mức sử dụng (Quota) và cấu hình nền tảng toàn cục. | MOD-01, MOD-23 |
| MOD-03 | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | Quản lý tổ chức doanh nghiệp (Organization Management) | Quản lý hồ sơ doanh nghiệp mua hàng (Company), chi nhánh, phòng ban, chức danh, nhân viên, sơ đồ cơ cấu tổ chức và gán nhân sự vào phòng ban phục vụ mua sắm. | MOD-01, MOD-02 |
| MOD-04 | SVC-07 (db_finance (PostgreSQL 16 riêng biệt)) | Quản lý ngân sách (Budget Management) | Quản lý kỳ ngân sách, phân bổ ngân sách theo phòng ban và danh mục, kiểm tra hạn mức tự động trước cam kết chi, giữ chỗ (Reserve), cam kết (Commit), giải phóng và chống vượt ngân sách đồng thời. | MOD-03, MOD-06 |
| MOD-05 | SVC-02 (db_supplier (PostgreSQL 16 riêng biệt)) | Quản lý nhà cung cấp (Supplier Management) | Quản lý nhà cung cấp tự đăng ký và được mời qua token, hồ sơ pháp lý, xác minh KYB, quan hệ độc lập BuyerSupplier theo từng Buyer, phê duyệt/tạm ngừng và lịch sử giao dịch. | MOD-01, MOD-06, MOD-18 |
| MOD-06 | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | Quản lý danh mục sản phẩm và dịch vụ (Product and Service Catalog) | Quản lý danh mục sản phẩm/dịch vụ chuẩn dùng chung và nội bộ Tenant, đơn vị tính, thuộc tính kỹ thuật, mã SKU và liên kết sản phẩm với nhà cung cấp. | MOD-03, MOD-05 |
| MOD-07 | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | Quản lý yêu cầu mua hàng (Purchase Requisition Management) | Khởi tạo, chỉnh sửa, sao chép, đính kèm tài liệu, kiểm tra ngân sách, gửi phê duyệt, theo dõi trạng thái và tách một PR thành nhiều nhu cầu mua sắm / RFQ /PO. | MOD-03, MOD-04, MOD-06, MOD-09, MOD-18 |
| MOD-08 | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | Quản lý kế hoạch mua sắm (Purchase Planning) | Lập kế hoạch mua sắm định kỳ, gom nhóm nhu cầu từ nhiều PR đã duyệt, dự kiến ngân sách, lập lịch tìm nguồn cung và theo dõi tiến độ thực hiện kế hoạch. | MOD-04, MOD-07, MOD-09 |

---

<!-- pdf-page: 538 -->
#### [Trang 538 / 687]


| Module ID | Service Sở hữu (DB) | Tên Module (Tiếng Việt /English) | Mô tả chức năng | Phụ thuộc |
| --- | --- | --- | --- | --- |
| MOD-09 | SVC-04 (db_approval (PostgreSQL 16 riêng biệt)) | Quản lý quy trình phê duyệt (Approval Workflow Management) | Động cơ phê duyệt đa cấp có phiên bản (workflow versioning), điều kiện rẽ nhánh, phê duyệt tuần tự/song song (ALL/ANY), ủy quyền, thay thế, thu hồi, yêu cầu chỉnh sửa và chống tự phê duyệt. | MOD-03, MOD-19, MOD-23 |
| MOD-10 | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | Quản lý yêu cầu báo giá (RFQ Management) | Tạo và phát hành RFQ cho nhiều nhà cung cấp hợp lệ từ PR/Plan, quản lý phiên bản phụ lục, gia hạn/đóng/hủy RFQ và trao đổi làm rõ yêu cầu kỹ thuật (Clarification). | MOD-05, MOD-07, MOD-08, MOD-19 |
| MOD-11 | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | Quản lý báo giá (Quotation Management) | Cổng nhà cung cấp tiếp nhận RFQ, lập báo giá đầy đủ hoặc một phần theo quy định, quản lý đơn giá/thuế/chiết khấu/giao hàng/thanh toán, đa phiên bản trước hạn và rút báo giá có điều kiện. | MOD-05, MOD-10, MOD-18 |
| MOD-12 | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | Đánh giá báo giá và lựa chọn nhà cung cấp (Quotation Evaluation and Supplier Selection) | So sánh ma trận báo giá theo tiêu chí có trọng số (giá, chất lượng, tiến độ, điều khoản thanh toán, lịch sử), chấm điểm, chia khối lượng cho nhiều nhà cung cấp (Split Award) và phê duyệt trao thầu. | MOD-09, MOD-11, MOD-20 |
| MOD-13 | SVC-05 (db_order (PostgreSQL 16 riêng biệt)) | Quản lý đơn đặt hàng (Purchase Order Management) | Tạo PO từ kết quả trao thầu hoặc mua sắm trực tiếp/khẩn cấp hợp lệ, quản lý dòng PO, phát hành cho Supplier xác nhận, quản lý phiên bản chỉnh sửa (Revision) và theo dõi tiến độ giao nhận. | MOD-04, MOD-09, MOD-12, MOD-14, MOD-19 |
| MOD-14 | SVC-05 (db_order (PostgreSQL 16 riêng biệt)) | Quản lý hợp đồng (Contract Management) | Khởi tạo và quản lý hợp đồng khung/hợp đồng mua sắm trước hoặc sau PO, kiểm soát giá trị trần, thời hạn hiệu lực, điều khoản, phiên bản, gia hạn, chấm dứt và cảnh báo hết hạn. | MOD-05, MOD-09, MOD-13, MOD-18, MOD-19 |
| MOD-15 | SVC-06 (db_warehouse (PostgreSQL 16 riêng biệt)) | Quản lý nhận hàng và kiểm tra chất lượng (Goods Receiving and Quality Inspection) | Ghi nhận phiếu nhập/nhận hàng từng phần hoặc nhiều đợt theo PO, kiểm tra chất lượng (QC), ghi nhận hàng lỗi/từ chối, chống nhận vượt số lượng đặt và lập phiếu trả hàng (Purchase Return). | MOD-13, MOD-18, MOD-20 |
| MOD-16 | SVC-07 (db_finance (PostgreSQL 16 riêng biệt)) | Quản lý hóa đơn (Invoice Management) | Tiếp nhận hóa đơn từ Supplier hoặc Buyer, hỗ trợ OCR trích xuất dữ liệu, kiểm tra trùng hóa đơn, thực hiện đối chiếu ba bên (PO – Goods Receipt – Invoice), xử lý sai lệch và phê duyệt hóa đơn. | MOD-09, MOD-13, MOD-15, MOD-18, MOD-22 |

---

<!-- pdf-page: 539 -->
#### [Trang 539 / 687]


| Module ID | Service Sở hữu (DB) | Tên Module (Tiếng Việt /English) | Mô tả chức năng | Phụ thuộc |
| --- | --- | --- | --- | --- |
| MOD-17 | SVC-07 (db_finance (PostgreSQL 16 riêng biệt)) | Quản lý thanh toán (Payment Management) | Tạo yêu cầu thanh toán từ hóa đơn đã duyệt, kiểm tra chứng từ, phê duyệt chi, thanh toán một phần hoặc nhiều đợt, phân bổ thanh toán, chống thanh toán trùng qua Idempotency và đối soát giao dịch. | MOD-04, MOD-09, MOD-16, MOD-19 |
| MOD-18 | SVC-08 (db_document (PostgreSQL 16) + MinIO Object Storage) | Quản lý tài liệu mua sắm (Procurement Document Management) | Lưu trữ tập trung tài liệu mua sắm trên MinIO, kiểm tra định dạng/dung lượng/mã độc, quản lý phiên bản, liên kết đa nghiệp vụ, phân quyền tải xuống theo Tenant/Supplier và ghi nhật ký truy cập. | MOD-01, MOD-23 |
| MOD-19 | SVC-09 (db_notification (PostgreSQL 16 riêng biệt)) | Quản lý thông báo (Notification Management) | Gửi thông báo trong ứng dụng (In-app) và Email qua hàng đợi bất đồng bộ RabbitMQ cho toàn bộ sự kiện phê duyệt, RFQ, báo giá, PO, nhận hàng, hóa đơn, thanh toán và nhắc hạn. | MOD-01, MOD-02 |
| MOD-20 | SVC-02 (db_supplier (PostgreSQL 16 riêng biệt)) | Quản lý hiệu suất và rủi ro nhà cung cấp (Supplier Performance and Risk Management) | Tổng hợp tự động tỷ lệ giao đúng hạn (OTD), tỷ lệ lỗi chất lượng, thời gian phản hồi, lịch sử tranh chấp, chấm điểm định kỳ, phân tích và cảnh báo rủi ro nhà cung cấp. | MOD-05, MOD-15, MOD-16 |
| MOD-21 | SVC-10 (db_analytics (PostgreSQL 16 CQRS Read Model) + Redis 7 Cache) | Quản lý bảng điều khiển và phân tích (Dashboard and Analytics) | Cung cấp bảng điều khiển theo vai trò, thống kê tổng giá trị mua sắm, tiến độ PR/RFQ/PO/Hóa đơn/Thanh toán, mức tiêu thụ ngân sách, hiệu suất nhà cung cấp và xuất báo cáo Excel/PDF/CSV. | MOD-04, MOD-07, MOD-13, MOD-16, MOD-17, MOD-20 |
| MOD-22 | SVC-11 (db_ai_vector (PostgreSQL 16 + pgvector riêng biệt)) | Trợ lý mua sắm AI (AI Procurement Assistant) | Trợ lý AI qua Python/FastAPI hỗ trợ hỏi đáp ngôn ngữ tự nhiên có kiểm soát quyền, tóm tắt PR/Hợp đồng, hỗ trợ soạn PR/RFQ, so sánh báo giá, phân tích lịch sử giá/rủi ro, OCR tài liệu và phát hiện bất thường; tuyệt đối không tự phê duyệt hay giải ngân. | MOD-01, MOD-11, MOD-14, MOD-16, MOD-18, MOD-23 |
| MOD-23 | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | Quản trị hệ thống và nhật ký kiểm toán (System Administration and Audit Management) | Quản trị cấu hình hệ thống, danh mục chuẩn, giám sát lỗi và tác vụ nền, lưu trữ bất biến Audit Log, theo dõi AI Usage/Quota và cấu hình tích hợp/Webhook. | MOD-01, MOD-02 |

---
