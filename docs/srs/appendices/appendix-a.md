# Phụ lục A. Danh mục Tác nhân (Actor Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `534` – `536`

---

<!-- pdf-page: 534 -->
#### [Trang 534 / 687]

# PHỤ LỤC A. DANH MỤC TÁC NHÂN (ACTOR CATALOGUE)

**Bảng 632. Tổng hợp danh mục Tác nhân (Actor Catalogue)**


| Actor ID | Tên tác nhân (Tiếng Việt /English) | Phân loại | Phạm vi dữ liệu | Mô tả trách nhiệm & Mục tiêu |
| --- | --- | --- | --- | --- |
| ACT-01 | Quản trị viên nền tảng (Platform Admin) | Platform | System Scope | Người vận hành cấp nền tảng SaaS (BẮT BUỘC xác thực đa yếu tố MFA/TOTP khi đăng nhập), quản lý Tenant, gói cước, cấu hình hệ thống toàn cục, giám sát an toàn và mức sử dụng tài nguyên/AI (không truy cập trái phép dữ liệu giao dịch kinh doanh nội bộ của từng Tenant trừ tác vụ hỗ trợ có kiểm toán). |
| ACT-02 | Tổ chức mua hàng (Buyer Organization) | Logical Entity / Tenant | Tenant Scope | Tổ chức doanh nghiệp thuê bao sử dụng Procurement Hub để quản lý toàn bộ vòng đời mua sắm, nhân sự, ngân sách, nhà cung cấp, đơn hàng và thanh toán trong vùng dữ liệu cách ly riêng. |
| ACT-03 | Quản trị viên doanh nghiệp (Company Admin) | Buyer Internal | Tenant Scope | Quản trị viên cao nhất trong một Buyer Organization, chịu trách nhiệm cấu hình hồ sơ doanh nghiệp, phòng ban, người dùng, vai trò RBAC, danh mục nội bộ, quy trình phê duyệt và tích hợp. |
| ACT-04 | Nhân viên yêu cầu mua hàng (Requester) | Buyer Internal | Own Data / Department Scope | Nhân viên thuộc các phòng ban khởi tạo Yêu cầu mua hàng (PR), đính kèm tài liệu nhu cầu, theo dõi tiến trình phê duyệt và xác nhận tiếp nhận nhu cầu. |
| ACT-05 | Trưởng phòng ban (Department Manager) | Buyer Internal | Department Scope | Người phụ trách phòng ban chuyên môn, xem xét tính hợp lý của PR phát sinh trong phòng ban, theo dõi ngân sách phòng ban và phê duyệt cấp 1 theo phân cấp. |
| ACT-06 | Nhân viên mua sắm (Procurement Officer) | Buyer Internal | Tenant Scope (Assigned Categories/PRs) | Chuyên viên mua sắm trực tiếp xử lý PR đã duyệt, tìm nguồn cung, lập kế hoạch mua sắm, phát hành RFQ, điều phối làm rõ với nhà cung cấp, đánh giá báo giá và lập PO/Hợp đồng. |

---

<!-- pdf-page: 535 -->
#### [Trang 535 / 687]


| Actor ID | Tên tác nhân (Tiếng Việt /English) | Phân loại | Phạm vi dữ liệu | Mô tả trách nhiệm & Mục tiêu |
| --- | --- | --- | --- | --- |
| ACT-07 | Quản lý mua sắm (Procurement Manager) | Buyer Internal | Tenant Scope | Người điều hành bộ phận mua sắm, phê duyệt kế hoạch mua sắm, rà soát và phê duyệt kết quả lựa chọn nhà cung cấp, phê duyệt PO/Hợp đồng theo hạn mức, phê duyệt/tạm ngừng BuyerSupplier và theo dõi KPI nhà cung cấp. |
| ACT-08 | Người phê duyệt (Approver) | Buyer Internal (Role Abstraction) | Transaction / Department / Tenant Scope | Vai trò tổng quát đại diện cho bất kỳ cá nhân nào được giao nhiệm vụ duyệt tại một bước của Approval Workflow (Trưởng phòng, Quản lý mua sắm, Giám đốc tài chính, Ban lãnh đạo hoặc người được ủy quyền hợp lệ). |
| ACT-09 | Nhân viên tài chính (Finance Officer) | Buyer Internal | Tenant Scope | Nhân sự phụ trách ngân sách, kiểm tra tính hợp lệ của hóa đơn, xử lý sai lệch đối chiếu ba bên (Three-way Matching), phê duyệt hóa đơn, lập và thực hiện yêu cầu thanh toán, đối soát chi. |
| ACT-10 | Nhân viên kho (Warehouse Staff) | Buyer Internal | Tenant / Branch Scope | Nhân sự tiếp nhận hàng hóa/dịch vụ thực tế theo PO, lập Phiếu nhận hàng (Goods Receipt), thực hiện hoặc ghi nhận Kiểm tra chất lượng (Quality Inspection) và tạo Phiếu trả hàng (Purchase Return). |
| ACT-11 | Nhà cung cấp (Supplier) | External Partner | Supplier & BuyerSupplier Scope | Doanh nghiệp hoặc cá nhân cung ứng hàng hóa/dịch vụ tham gia hệ thống qua tự đăng ký hoặc lời mời, quản lý hồ sơ năng lực, tiếp nhận RFQ, nộp báo giá, xác nhận PO, ký hợp đồng, gửi hóa đơn và theo dõi thanh toán trong phạm vi Buyer liên kết. |
| ACT-12 | Dịch vụ trí tuệ nhân tạo (AI Service (Python/FastAPI & LLM Provider)) | External/System Actor | Authorized User Context Only | Dịch vụ AI độc lập thực hiện OCR, trích xuất hóa đơn/báo giá, embedding tìm kiếm ngữ nghĩa và gọi công cụ phân tích theo đúng ngữ cảnh Tenant và quyền hạn của người dùng gửi yêu cầu. |

---

<!-- pdf-page: 536 -->
#### [Trang 536 / 687]


| Actor ID | Tên tác nhân (Tiếng Việt /English) | Phân loại | Phạm vi dữ liệu | Mô tả trách nhiệm & Mục tiêu |
| --- | --- | --- | --- | --- |
| ACT-13 | Hệ thống bên ngoài (External Systems (SMTP/Email, Payment Gateway, ERP Webhook)) | External System | External Integration Boundary | Các dịch vụ bên ngoài tích hợp qua API/Webhook bảo mật gồm: máy chủ Email (SMTP/API), cổng thanh toán/ngân hàng doanh nghiệp (gửi Webhook kết quả chi), và hệ thống ERP/Kế toán đối tác của Buyer (nếu cấu hình đồng bộ). |

---
