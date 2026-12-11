# Phụ lục E. Danh mục Use Case (Use Case Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `555` – `558`

---

<!-- pdf-page: 555 -->
#### [Trang 555 / 687]

# PHỤ LỤC E. DANH MỤC USE CASE (USE CASE CATALOGUE)

**Bảng 636. Tổng hợp 42 Use Case (Use Case Catalogue)**


| UC ID | Module | Tên Use Case (Use Case Name) | Tác nhân chính (Primary Actor) | Ưu tiên |
| --- | --- | --- | --- | --- |
| UC-01 | MOD-01 | Đăng ký và xác minh tài khoản (Account Registration & Verification) | Company Admin / Supplier | Critical |
| UC-02 | MOD-01 | Đăng nhập, MFA Platform Admin, làm mới token và quản lý phiên (Login, Mandatory Platform MFA & Session Management) | All Authenticated Actors | Critical |
| UC-03 | MOD-01 | Quên mật khẩu và đổi mật khẩu (Forgot, Reset & Change Password) | All Authenticated Actors | High |
| UC-04 | MOD-01 | Quản lý vai trò, phân quyền RBAC và gán quyền (RBAC Role & Assignment Management) | Company Admin | Critical |
| UC-05 | MOD-02 | Đăng ký doanh nghiệp Tenant và thiết lập gói thuê bao (Tenant Onboarding & Subscription) | Platform Admin | Critical |
| UC-06 | MOD-02 | Kích hoạt, tạm ngừng Tenant và kiểm soát Quota (Tenant Lifecycle & Quota Control) | Platform Admin | Critical |
| UC-07 | MOD-03 | Quản lý cơ cấu doanh nghiệp, chi nhánh và phòng ban (Organization Structure Management) | Company Admin | High |
| UC-08 | MOD-03 | Quản lý nhân viên và gán phòng ban (Employee & Department Assignment) | Company Admin | High |
| UC-09 | MOD-04 | Thiết lập kỳ và phân bổ ngân sách (Budget Period & Allocation Setup) | Finance Officer | Critical |
| UC-10 | MOD-04 | Kiểm tra, giữ chỗ, điều chỉnh và theo dõi ngân sách (Budget Validation, Reservation & Adjustment) | Finance Officer / System (via PR & PO) | Critical |
| UC-11 | MOD-05 | Nhà cung cấp tự đăng ký và hoàn thiện hồ sơ (Supplier Self-Registration & Profile Setup) | Supplier | Critical |
| UC-12 | MOD-05 | Mời nhà cung cấp và liên kết tài khoản chống trùng (Supplier Invitation & Deduplicated Claim) | Procurement Officer /Supplier | Critical |
| UC-13 | MOD-05 | Xác minh và quản lý quan hệ BuyerSupplier độc lập (Supplier Verification & Relationship Control) | Procurement Manager /Platform Admin | Critical |

---

<!-- pdf-page: 556 -->
#### [Trang 556 / 687]


| UC ID | Module | Tên Use Case (Use Case Name) | Tác nhân chính (Primary Actor) | Ưu tiên |
| --- | --- | --- | --- | --- |
| UC-14 | MOD-06 | Quản lý danh mục sản phẩm, dịch vụ và liên kết NCC (Product/Service Catalog Management) | Company Admin /Procurement Manager | High |
| UC-15 | MOD-07 | Tạo, chỉnh sửa, sao chép và hủy Yêu cầu mua hàng (Create, Edit, Clone & Cancel PR) | Requester | Critical |
| UC-16 | MOD-07 | Gửi phê duyệt PR kèm kiểm tra ngân sách (Submit PR with Budget Validation) | Requester | Critical |
| UC-17 | MOD-07 | Tách một PR đã duyệt thành nhiều RFQ hoặc PO (Split PR into Multiple RFQs / POs) | Procurement Officer | Critical |
| UC-18 | MOD-08 | Lập và quản lý kế hoạch mua sắm (Purchase Plan Creation & Consolidation) | Procurement Officer /Procurement Manager | High |
| UC-19 | MOD-09 | Cấu hình và phát hành phiên bản quy trình phê duyệt (Configure & Publish Approval Workflow) | Company Admin | Critical |
| UC-20 | MOD-09 | Thực hiện quyết định phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi (Process Approval Decision) | Approver / Submitter | Critical |
| UC-21 | MOD-09 | Thiết lập ủy quyền và thay thế người phê duyệt (Approval Delegation & Reassignment) | Approver / Company Admin | High |
| UC-22 | MOD-10 | Tạo và phát hành RFQ cho nhiều nhà cung cấp (Create & Publish Multi-Supplier RFQ) | Procurement Officer | Critical |
| UC-23 | MOD-10 | Gia hạn, làm rõ, đóng và hủy RFQ (RFQ Extension, Clarification, Closure & Cancellation) | Procurement Officer /Supplier | High |
| UC-24 | MOD-11 | Nhà cung cấp lập, nộp, cập nhật phiên bản và rút báo giá (Submit, Revise & Withdraw Quotation) | Supplier | Critical |
| UC-25 | MOD-12 | So sánh và chấm điểm đánh giá báo giá (Quotation Comparison & Weighted Scoring) | Procurement Officer /Procurement Manager | High |
| UC-26 | MOD-12 | Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award (Supplier Award & Split Award) | Procurement Officer /Procurement Manager | Critical |
| UC-27 | MOD-13 | Tạo, phê duyệt và phát hành Đơn đặt hàng (Create, Approve & Issue PO) | Procurement Officer | Critical |

---

<!-- pdf-page: 557 -->
#### [Trang 557 / 687]


| UC ID | Module | Tên Use Case (Use Case Name) | Tác nhân chính (Primary Actor) | Ưu tiên |
| --- | --- | --- | --- | --- |
| UC-28 | MOD-13 | Xác nhận, sửa đổi phiên bản và hủy PO (Acknowledge, Revise & Cancel PO) | Supplier / Procurement Officer | High |
| UC-29 | MOD-14 | Quản lý hợp đồng, gia hạn, chấm dứt và nhắc hạn (Contract Lifecycle Management) | Procurement Officer /Procurement Manager | High |
| UC-30 | MOD-15 | Tạo phiếu nhận hàng nhiều đợt và chống nhận vượt lượng đặt (Goods Receipt Creation) | Warehouse Staff | Critical |
| UC-31 | MOD-15 | Kiểm tra chất lượng, xác nhận nhận hàng và lập phiếu trả hàng (Quality Inspection & Purchase Return) | Warehouse Staff /Procurement Officer | Critical |
| UC-32 | MOD-16 | Tiếp nhận hóa đơn và trích xuất OCR (Supplier Invoice Intake & OCR Extraction) | Supplier / Finance Officer | Critical |
| UC-33 | MOD-16 | Thực hiện đối chiếu ba bên, xử lý sai lệch và phê duyệt hóa đơn (Three-way Matching & Invoice Approval) | Finance Officer | Critical |
| UC-34 | MOD-17 | Lập yêu cầu thanh toán, phê duyệt và thanh toán một phần/nhiều đợt (Payment Execution) | Finance Officer | Critical |
| UC-35 | MOD-17 | Xử lý Webhook thanh toán và đối soát giao dịch (Payment Webhook & Reconciliation) | External Payment Gateway / Finance Officer | High |
| UC-36 | MOD-18 | Quản lý tải lên, phiên bản và phân quyền tải tài liệu (Document Upload, Versioning & Secure Download) | All Authenticated Actors | High |
| UC-37 | MOD-19 | Quản lý và nhận thông báo đa kênh (In-app & Email Notification Delivery) | All Authenticated Actors /Notification Service | High |
| UC-38 | MOD-20 | Theo dõi hiệu suất và cảnh báo rủi ro nhà cung cấp (Supplier Performance & Risk Analytics) | Procurement Manager /Procurement Officer | Medium |
| UC-39 | MOD-21 | Xem bảng điều khiển và xuất báo cáo phân tích (Role-Based Dashboard & Reporting) | Requester / Department Manager / Procurement /Finance | High |
| UC-40 | MOD-22 | Hỏi đáp và tra cứu dữ liệu bằng ngôn ngữ tự nhiên qua Trợ lý AI (Scoped AI Assistant Query) | All Buyer Roles | High |

---

<!-- pdf-page: 558 -->
#### [Trang 558 / 687]


| UC ID | Module | Tên Use Case (Use Case Name) | Tác nhân chính (Primary Actor) | Ưu tiên |
| --- | --- | --- | --- | --- |
| UC-41 | MOD-22 | AI phân tích báo giá, lịch sử giá, gợi ý NCC và tóm tắt tài liệu (AI Analysis & Drafting Support) | Procurement Officer /Procurement Manager /Finance Officer | High |
| UC-42 | MOD-23 | Tra cứu Nhật ký kiểm toán, AI Usage và cấu hình tích hợp (Audit Log & Integration Administration) | Company Admin /Platform Admin | Critical |

---
