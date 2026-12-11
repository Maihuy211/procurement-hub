# Chương 3. Mô hình hóa quy trình nghiệp vụ (Business Process Modeling)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `71` – `94`

---

<!-- pdf-page: 71 -->
#### [Trang 71 / 687]

# CHƯƠNG 3. MÔ HÌNH HÓA QUY TRÌNH NGHIỆP VỤ (BUSINESS PROCESS MODELING)

Chương này mô hình hóa toàn bộ 28 quy trình nghiệp vụ của Procurement Hub theo ký pháp BPMN 2.0 phân tách rõ trách nhiệm giữa Tổ chức mua hàng (Buyer Organization – các làn Requester, Department Manager, Procurement, Approver, Finance, Warehouse), Nhà cung cấp (Supplier) và Dịch vụ hệ thống/AI. Mọi quy trình đều đặc tả đầy đủ 12 thành phần chuẩn hóa.

## 3.1. Tổng quan quy trình mua sắm (Procurement Overview)


![Hình 3. Sơ đồ BPMN vòng đời mua sắm tổng thể (End-to-End Procurement Lifecycle BPMN) [DIAG-BPMN-01]](./assets/DIAG-BPMN-01_fig003.jpeg)

**Hình 3. Sơ đồ BPMN vòng đời mua sắm tổng thể (End-to-End Procurement Lifecycle BPMN) [DIAG-BPMN-01]**

**Bảng 10. Đặc tả quy trình PROC-01 – Tổng quan quy trình mua sắm (Procurement Overview)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Chuẩn hóa chuỗi phối hợp xuyên suốt từ lúc phát sinh nhu cầu mua hàng đến thanh toán và đánh giá nhà cung cấp. |
| 2. Phạm vi (Scope) | Toàn bộ vòng đời Source-to-Pay trong một Tenant, hỗ trợ linh hoạt luồng chuẩn qua RFQ, mua trực tiếp, mua khẩn cấp và hợp đồng có trước PO. |
| 3. Tác nhân (Actors) | Requester, Department Manager, Procurement Officer/Manager, Approver, Supplier, Warehouse Staff, Finance Officer. |
| 4. Điều kiện bắt đầu (Start Condition) | Nhu cầu mua hàng hóa hoặc dịch vụ phát sinh tại một phòng ban thuộc Buyer Organization. |
| 5. Điều kiện tiên quyết (Preconditions) | Tenant đang ACTIVE; phòng ban, ngân sách kỳ mở và danh mục cơ bản đã được thiết lập. |
| 6. Luồng chính (Main Flow) | 1. Requester khởi tạo Yêu cầu mua hàng (PR), hệ thống kiểm tra & giữ chỗ ngân sách. 2. Approval Engine định tuyến phê duyệt PR đa cấp. 3. Procurement Officer xử lý PR đã duyệt: gom vào Purchase Plan, tách sang nhiều RFQ hoặc tạo PO mua trực tiếp/khẩn cấp/theo hợp đồng khung. 4. Phát hành RFQ tới các BuyerSupplier đạt chuẩn; Supplier nộp báo giá (nhiều phiên bản trước hạn). 5. Procurement chấm điểm theo trọng số và trình duyệt kết quả lựa chọn nhà cung cấp (Supplier Award / Split Award). 6. Ký kết/gắn Hợp đồng và phát hành PO cho Supplier xác nhận. 7. Warehouse Staff nhận hàng nhiều đợt (Goods Receipt), kiểm tra chất lượng (QC) và lập Purchase Return nếu có hàng lỗi. 8. Finance Officer tiếp nhận hóa đơn, chạy Đối chiếu ba bên (Three-way Matching), lập đề nghị chi và thực hiện Thanh toán nhiều đợt. 9. Hệ thống cập nhật KPI hiệu suất nhà cung cấp. |

---

<!-- pdf-page: 72 -->
#### [Trang 72 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 7. Luồng thay thế (Alternative Flow) | A1: Mua sắm trực tiếp hoặc khẩn cấp đi thẳng từ PR đã duyệt sang lập PO mà không mở RFQ. A2: Hợp đồng khung ký trước làm cơ sở phát hành nhiều PO rút hàng (Call-off PO). A3: Một PR tách ra nhiều RFQ/PO; một PO giao nhiều đợt, nhiều hóa đơn và thanh toán nhiều đợt. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Vượt ngân sách -> chặn gửi PR/PO theo chế độ HARD_BLOCK. E2: Không có báo giá hợp lệ -> hủy/mở lại RFQ; sai lệch đối chiếu 3 bên -> giữ hóa đơn tại DISCREPANCY_HOLD. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-006, BR-009, BR-014, BR-015, BR-022, BR-023, BR-025, BR-027, BR-028 |
| 10. Trạng thái dữ liệu (Data States) | PR (DRAFT->FULLY_SOURCED) -> RFQ (DRAFT->AWARDED) -> PO (DRAFT->CLOSED) -> GR (CONFIRMED) -> Invoice (PAID) -> Payment (SUCCEEDED). |
| 11. Kết quả đầu ra (Outputs) | Chuỗi chứng từ mua sắm liên kết đầu cuối kèm sổ cái ngân sách và Audit Log. |
| 12. Điều kiện kết thúc (End Condition) | Toàn bộ hàng hóa/dịch vụ đã nghiệm thu, hóa đơn đã thanh toán đủ và ghi nhận đánh giá nhà cung cấp. |

## 3.2. Quy trình đăng ký nhà cung cấp (Supplier Registration Process)


![Hình 4. Sơ đồ BPMN quy trình tự đăng ký và xác minh nhà cung cấp (Supplier Self-Registration & Verification BPMN) [DIAG-BPMN-02]](./assets/DIAG-BPMN-02_fig004.jpeg)

**Hình 4. Sơ đồ BPMN quy trình tự đăng ký và xác minh nhà cung cấp (Supplier Self-Registration & Verification BPMN) [DIAG-BPMN-02]**

**Bảng 11. Đặc tả quy trình PROC-02 – Quy trình đăng ký nhà cung cấp (Supplier Registration Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Cho phép nhà cung cấp chủ động gia nhập nền tảng Procurement Hub trước khi kết nối hoặc được phê duyệt bởi một Buyer cụ thể. |
| 2. Phạm vi (Scope) | Supplier Portal – khối đăng ký tài khoản, khai báo pháp nhân và tải hồ sơ năng lực. |
| 3. Tác nhân (Actors) | Supplier, Notification Service, Platform Admin / Buyer Procurement Manager. |
| 4. Điều kiện bắt đầu (Start Condition) | Doanh nghiệp cung ứng truy cập trang tự đăng ký Nhà cung cấp. |
| 5. Điều kiện tiên quyết (Preconditions) | Email người đại diện và cặp (Quốc gia, Mã số thuế) chưa tồn tại trên nền tảng. |

---

<!-- pdf-page: 73 -->
#### [Trang 73 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 6. Luồng chính (Main Flow) | 1. Supplier nhập email, mật khẩu, tên pháp lý, mã số thuế và quốc gia đăng ký. 2. Hệ thống kiểm tra trùng cặp (country_code, tax_code), tạo Supplier và SupplierAccount trạng thái PENDING_VERIFICATION. 3. Supplier xác minh email qua token 24h. 4. Đăng nhập hoàn thiện người liên hệ, địa chỉ, danh mục ngành hàng và tải lên giấy phép/chứng chỉ pháp lý. 5. Gửi hồ sơ xác minh KYB (UNDER_REVIEW). |
| 7. Luồng thay thế (Alternative Flow) | A1: Lưu nháp thông tin hồ sơ để tiếp tục bổ sung tài liệu sau. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Trùng (country_code, tax_code) -> từ chối nhân bản và hướng dẫn khôi phục quyền tài khoản tổ chức. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-003, BR-009, BR-010, BR-030 |
| 10. Trạng thái dữ liệu (Data States) | SupplierAccount: PENDING_VERIFICATION -> ACTIVE; Supplier.kyb_status: UNVERIFIED -> UNDER_REVIEW. |
| 11. Kết quả đầu ra (Outputs) | Hồ sơ định danh chung Supplier (ENT-020), tài khoản Portal và tài liệu KYB. |
| 12. Điều kiện kết thúc (End Condition) | Hồ sơ nhà cung cấp hoàn chỉnh sẵn sàng được thẩm định và kết nối với các Buyer. |

## 3.3. Quy trình mời nhà cung cấp (Supplier Invitation Process)


![Hình 5. Sơ đồ BPMN quy trình mời nhà cung cấp và liên kết chống trùng (Supplier Invitation & Claim BPMN) [DIAG-BPMN-03]](./assets/DIAG-BPMN-03_fig005.jpeg)

**Hình 5. Sơ đồ BPMN quy trình mời nhà cung cấp và liên kết chống trùng (Supplier Invitation & Claim BPMN) [DIAG-BPMN-03]**

**Bảng 12. Đặc tả quy trình PROC-03 – Quy trình mời nhà cung cấp (Supplier Invitation Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Cho phép Buyer mời nhà cung cấp bên ngoài tham gia hệ thống hoặc RFQ cụ thể có kiểm soát phạm vi và chống trùng hồ sơ. |
| 2. Phạm vi (Scope) | Module Quản lý nhà cung cấp và Supplier Portal. |
| 3. Tác nhân (Actors) | Procurement Officer / Manager, Supplier, Notification Service. |
| 4. Điều kiện bắt đầu (Start Condition) | Buyer cần mời một nhà cung cấp mới hoặc nhà cung cấp chưa liên kết với Tenant mình. |
| 5. Điều kiện tiên quyết (Preconditions) | Buyer Tenant ở trạng thái ACTIVE; email người được mời hợp lệ. |

---

<!-- pdf-page: 74 -->
#### [Trang 74 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 6. Luồng chính (Main Flow) | 1. Procurement Officer tạo lời mời nhập email, tên công ty, thời hạn hiệu lực, phạm vi truy cập và RFQ gắn kèm (nếu có). 2. Hệ thống tạo SupplierInvitation chứa token duy nhất (lưu hash) và gửi email mời. 3. Supplier mở liên kết mời trong thời hạn. 4. Nếu Supplier đã có tài khoản: đăng nhập và chấp nhận lời mời; nếu chưa có: tạo tài khoản mới và đối khớp MST tránh trùng. 5. Hệ thống đánh dấu Invitation = ACCEPTED và khởi tạo quan hệ BuyerSupplier riêng cho Tenant mời. |
| 7. Luồng thay thế (Alternative Flow) | A1: Buyer thu hồi (REVOKE) lời mời chưa chấp nhận hoặc phát hành lại lời mời mới. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Token hết hạn hoặc đã sử dụng -> báo lỗi HTTP 410 ERR-SUP-003. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-009, BR-010, BR-012 |
| 10. Trạng thái dữ liệu (Data States) | SupplierInvitation: PENDING -> ACCEPTED/EXPIRED/REVOKED; BuyerSupplier: INVITED -> PENDING_APPROVAL. |
| 11. Kết quả đầu ra (Outputs) | Bản ghi BuyerSupplier độc lập gắn đúng tenant_id của Buyer mời. |
| 12. Điều kiện kết thúc (End Condition) | Nhà cung cấp liên kết thành công vào mạng lưới của Buyer mà không tạo trùng hồ sơ gốc. |

## 3.4. Quy trình xác minh và phê duyệt nhà cung cấp (Supplier Verification Process)

**Bảng 13. Đặc tả quy trình PROC-04 – Quy trình xác minh và phê duyệt nhà cung cấp (Supplier Verification Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Thẩm định tính hợp pháp hồ sơ KYB và phê duyệt hoặc tạm ngừng/chặn quan hệ BuyerSupplier độc lập theo từng Buyer. |
| 2. Phạm vi (Scope) | Platform Admin (xác minh nền tảng) và Procurement Manager (duyệt tại Buyer Tenant). |
| 3. Tác nhân (Actors) | Platform Admin, Procurement Manager, Supplier. |
| 4. Điều kiện bắt đầu (Start Condition) | Có hồ sơ Supplier hoàn tất tự đăng ký hoặc vừa chấp nhận lời mời của Buyer. |
| 5. Điều kiện tiên quyết (Preconditions) | Supplier đã cung cấp thông tin pháp lý và tối thiểu tài liệu xác minh bắt buộc. |
| 6. Luồng chính (Main Flow) | 1. Người thẩm định kiểm tra giấy phép kinh doanh, mã số thuế và chứng chỉ còn hạn. 2. Ghi nhận bản ghi SupplierVerification (APPROVED /NEED_MORE_INFO / REJECTED). 3. Procurement Manager quyết định chuyển BuyerSupplier sang APPROVED (thiết lập điều khoản thanh toán và mức rủi ro). 4. Gửi thông báo kết quả tới Supplier. |
| 7. Luồng thay thế (Alternative Flow) | A1: Buyer tạm ngừng (SUSPENDED) hoặc khôi phục lại (APPROVED) quan hệ hợp tác; trạng thái tại các Buyer khác giữ nguyên. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Thiếu/hết hạn chứng từ onboarding -> chuyển ON_HOLD (yêu cầu bổ sung) hoặc REJECTED (từ chối hồ sơ mới, tách biệt khỏi SUSPENDED vận hành). |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-009, BR-011 |

---

<!-- pdf-page: 75 -->
#### [Trang 75 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 10. Trạng thái dữ liệu (Data States) | BuyerSupplier theo SM-10: Khởi tạo INVITED -> PENDING_APPROVAL; nhánh onboarding ON_HOLD / REJECTED; nhánh vận hành APPROVED <-> SUSPENDED -> BLACKLISTED. |
| 11. Kết quả đầu ra (Outputs) | Quyết định thẩm định và trạng thái BuyerSupplier hiệu lực riêng tại Tenant. |
| 12. Điều kiện kết thúc (End Condition) | Supplier đủ điều kiện nhận RFQ và PO (nếu APPROVED) hoặc bị chặn giao dịch mới tại Buyer này. |

## 3.5. Quy trình quản lý tổ chức (Organization Management Process)

**Bảng 14. Đặc tả quy trình PROC-05 – Quy trình quản lý tổ chức (Organization Management Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Thiết lập và duy trì hồ sơ công ty, chi nhánh nhận hàng, cây phòng ban và hồ sơ nhân viên trong phạm vi phục vụ mua sắm. |
| 2. Phạm vi (Scope) | Module 3 Organization Management trong từng Tenant. |
| 3. Tác nhân (Actors) | Company Admin, User (nhân viên được cấp tài khoản). |
| 4. Điều kiện bắt đầu (Start Condition) | Tenant được kích hoạt hoặc doanh nghiệp có thay đổi cơ cấu tổ chức/nhân sự. |
| 5. Điều kiện tiên quyết (Preconditions) | Tenant ACTIVE; chưa chạm giới hạn max_users khi tạo tài khoản mới. |
| 6. Luồng chính (Main Flow) | 1. Cập nhật thông tin pháp nhân doanh nghiệp (Company) và danh sách chi nhánh/kho giao nhận (CompanyBranch). 2. Thiết lập cây phòng ban (Department) kèm trưởng phòng phụ trách và mã trung tâm chi phí. 3. Tạo/cập nhật hồ sơ nhân viên (Employee), gắn phòng ban, chức danh và tài khoản User + vai trò RBAC. |
| 7. Luồng thay thế (Alternative Flow) | A1: Điều chuyển nhân viên sang phòng ban mới hoặc tạm khóa tài khoản khi nghỉ việc. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Tham chiếu phòng ban cha tạo vòng lặp -> chặn 422; vượt quota user -> chặn 429. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-004, BR-005 |
| 10. Trạng thái dữ liệu (Data States) | Department/Branch: active <-> inactive; Employee: ACTIVE /ON_LEAVE / INACTIVE. |
| 11. Kết quả đầu ra (Outputs) | Cơ cấu tổ chức chuẩn hóa làm nền cho phân quyền dữ liệu, ngân sách và định tuyến phê duyệt. |
| 12. Điều kiện kết thúc (End Condition) | Dữ liệu tổ chức cập nhật nhất quán. |

---

<!-- pdf-page: 76 -->
#### [Trang 76 / 687]

## 3.6. Quy trình quản lý ngân sách (Budget Management Process)


![Hình 6. Sơ đồ BPMN quy trình lập yêu cầu mua hàng và kiểm tra ngân sách (PR Creation & Budget Validation BPMN) [DIAG-BPMN-04]](./assets/DIAG-BPMN-04_fig006.jpeg)

**Hình 6. Sơ đồ BPMN quy trình lập yêu cầu mua hàng và kiểm tra ngân sách (PR Creation & Budget Validation BPMN) [DIAG-BPMN-04]**

**Bảng 15. Đặc tả quy trình PROC-06 – Quy trình quản lý ngân sách (Budget Management Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Quản lý kỳ ngân sách, phân bổ hạn mức theo phòng ban/danh mục, điều chỉnh và theo dõi sổ cái sử dụng ngân sách. |
| 2. Phạm vi (Scope) | Module 4 Budget Management. |
| 3. Tác nhân (Actors) | Finance Officer, Department Manager, Procurement Manager. |
| 4. Điều kiện bắt đầu (Start Condition) | Bắt đầu năm/quý tài chính mới hoặc có yêu cầu điều chỉnh ngân sách. |
| 5. Điều kiện tiên quyết (Preconditions) | Phòng ban và danh mục đã tồn tại trong Tenant. |
| 6. Luồng chính (Main Flow) | 1. Finance Officer tạo kỳ ngân sách (BudgetPeriod) và chuyển trạng thái OPEN. 2. Phân bổ hạn mức ngân sách (Budget) theo phòng ban và/hoặc danh mục, chọn chính sách kiểm soát (HARD_BLOCK, WARN_ONLY, OVERRIDE_WITH_APPROVAL). 3. Hệ thống ghi nhận BudgetAllocation(INITIAL). 4. Khi có nhu cầu điều chỉnh bổ sung/cắt giảm/điều chuyển, Finance Officer nhập số tiền điều chỉnh và lý do bắt buộc. |
| 7. Luồng thay thế (Alternative Flow) | A1: Đóng kỳ ngân sách (CLOSED) cuối chu kỳ để chặn phát sinh giữ chỗ mới. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Điều chỉnh giảm xuống dưới tổng reserved + committed + consumed -> từ chối 422 ERR-BUD-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-007, BR-008 |
| 10. Trạng thái dữ liệu (Data States) | BudgetPeriod: DRAFT -> OPEN -> CLOSED; Budget: cập nhật số dư theo sổ cái BudgetTransaction. |
| 11. Kết quả đầu ra (Outputs) | Các hạng mục ngân sách khả dụng và lịch sử cấp/điều chỉnh minh bạch. |
| 12. Điều kiện kết thúc (End Condition) | Ngân sách sẵn sàng cho kiểm tra tự động tại các bước PR, PO và Payment. |

---

<!-- pdf-page: 77 -->
#### [Trang 77 / 687]

## 3.7. Quy trình tạo yêu cầu mua hàng (Purchase Requisition Process)

**Bảng 16. Đặc tả quy trình PROC-07 – Quy trình tạo yêu cầu mua hàng (Purchase Requisition Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Chuẩn hóa việc tạo, chỉnh sửa, sao chép, đính kèm tài liệu, tách PR và hủy Yêu cầu mua hàng từ các phòng ban. |
| 2. Phạm vi (Scope) | Module 7 Purchase Requisition Management. |
| 3. Tác nhân (Actors) | Requester, Department Manager, Procurement Officer. |
| 4. Điều kiện bắt đầu (Start Condition) | Nhân viên phát sinh nhu cầu mua sắm hàng hóa hoặc dịch vụ. |
| 5. Điều kiện tiên quyết (Preconditions) | Requester thuộc một phòng ban hoạt động trong Tenant ACTIVE. |
| 6. Luồng chính (Main Flow) | 1. Requester tạo PR mới (hoặc sao chép từ PR cũ), chọn loại mua sắm (STANDARD_RFQ, DIRECT_PURCHASE, EMERGENCY). 2. Thêm một hoặc nhiều mặt hàng từ Catalog hoặc nhập quy cách tự do kèm số lượng, đơn vị tính và đơn giá dự toán. 3. Đính kèm tài liệu kỹ thuật/báo giá tham khảo và lưu DRAFT. 4. Kiểm tra và bấm Gửi phê duyệt (Submit) hoặc hủy PR nháp khi không còn nhu cầu. |
| 7. Luồng thay thế (Alternative Flow) | A1: Sau khi PR được APPROVED, Procurement Officer thực hiện tách một PR thành nhiều RFQ hoặc kết hợp tạo PO trực tiếp. A2: Nếu bị trả về chỉnh sửa (RETURNED_FOR_REVISION), Requester cập nhật và gửi duyệt lại. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: PR rỗng 0 mặt hàng hoặc thiếu lý do với mua trực tiếp/khẩn cấp -> từ chối 422. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-014, BR-015, BR-016 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-01: DRAFT -> PENDING_APPROVAL -> APPROVED -> PARTIALLY_SOURCED -> FULLY_SOURCED (hoặc REJECTED/CANCELLED). |
| 11. Kết quả đầu ra (Outputs) | Chứng từ PR hoàn chỉnh có mã định danh PR-YYYY-NNNN. |
| 12. Điều kiện kết thúc (End Condition) | PR được duyệt chuyển sang tìm nguồn cung hoặc bị hủy/từ chối. |

## 3.8. Quy trình kiểm tra ngân sách (Budget Validation Process)

**Bảng 17. Đặc tả quy trình PROC-08 – Quy trình kiểm tra ngân sách (Budget Validation Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Đảm bảo mọi PR gửi duyệt hoặc PO phát hành đều được đối chiếu số dư ngân sách khả dụng an toàn trước đồng thời. |
| 2. Phạm vi (Scope) | Module 4 Budget Management tích hợp với PR và PO. |
| 3. Tác nhân (Actors) | System (Budget Domain Service), Requester, Finance Officer. |
| 4. Điều kiện bắt đầu (Start Condition) | Người dùng kích hoạt Submit PR hoặc Issue PO. |
| 5. Điều kiện tiên quyết (Preconditions) | Chứng từ gắn với một Budget thuộc BudgetPeriod đang OPEN. |
| 6. Luồng chính (Main Flow) | 1. Mở DB transaction và khóa bi quan SELECT ... FOR UPDATE trên bản ghi budgets. 2. Tính available = allocated - (reserved + committed + consumed). 3. Kiểm tra available >= amount. 4. Nếu đạt: cộng reserved_amount (với PR) hoặc chuyển reserved sang committed_amount (với PO) và ghi BudgetTransaction. |

---

<!-- pdf-page: 78 -->
#### [Trang 78 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 7. Luồng thay thế (Alternative Flow) | A1: Nếu control_mode == WARN_ONLY -> cho phép tiếp tục kèm gắn cờ cảnh báo vượt ngân sách. A2: Nếu control_mode == OVERRIDE_WITH_APPROVAL -> đánh dấu vượt ngưỡng để kích hoạt cấp duyệt tài chính bổ sung. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Nếu HARD_BLOCK và thiếu số dư -> Rollback transaction và trả lỗi HTTP 422 ERR-BUD-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-007, BR-008 |
| 10. Trạng thái dữ liệu (Data States) | Ghi sổ cái bất biến BudgetTransaction (RESERVE / COMMIT /RELEASE). |
| 11. Kết quả đầu ra (Outputs) | Kết quả kiểm tra ngân sách hợp lệ và số dư giữ chỗ/cam kết cập nhật chính xác. |
| 12. Điều kiện kết thúc (End Condition) | Transaction đóng an toàn và giải phóng khóa dòng DB. |

## 3.9. Quy trình phê duyệt (Approval Process)


![Hình 7. Sơ đồ BPMN quy trình phê duyệt đa cấp, song song và ủy quyền (Multi-level Approval Workflow BPMN) [DIAG-BPMN-05]](./assets/DIAG-BPMN-05_fig007.jpeg)

**Hình 7. Sơ đồ BPMN quy trình phê duyệt đa cấp, song song và ủy quyền (Multi-level Approval Workflow BPMN) [DIAG-BPMN-05]**

**Bảng 18. Đặc tả quy trình PROC-09 – Quy trình phê duyệt (Approval Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Điều phối quy trình phê duyệt có điều kiện (tuần tự/song song ALL hoặc ANY_ONE), hỗ trợ ủy quyền, thay thế, thu hồi và chống tự duyệt. |
| 2. Phạm vi (Scope) | Module 9 áp dụng cho PR, PurchasePlan, SupplierAward, PO, Contract, SupplierInvoice và PaymentRequest. |
| 3. Tác nhân (Actors) | Submitter, Approver (Dept Manager, Procurement Manager, Finance Officer, Delegated User), Company Admin. |
| 4. Điều kiện bắt đầu (Start Condition) | Chứng từ mục tiêu chuyển sang trạng thái chờ phê duyệt (PENDING_APPROVAL). |
| 5. Điều kiện tiên quyết (Preconditions) | Tồn tại ApprovalWorkflowVersion ở trạng thái PUBLISHED khớp điều kiện của chứng từ. |

---

<!-- pdf-page: 79 -->
#### [Trang 79 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 6. Luồng chính (Main Flow) | 1. Đóng băng workflow_version_id cho ApprovalRequest và sinh ApprovalAssignee bước 1 (áp dụng ApprovalDelegation nếu còn hạn). 2. Áp dụng kiểm tra chống tự phê duyệt (assignee_user_id != submitter_id). 3. Người duyệt mở hồ sơ (được khóa sửa) và bấm Phê duyệt (APPROVE). 4. Nếu bước cấu hình ANY_ONE: hoàn tất bước ngay khi 1 người duyệt; nếu ALL_PARALLEL: đợi tất cả assignee duyệt xong. 5. Chuyển bước kế tiếp hoặc hoàn tất APPROVED ở bước cuối và phát Domain Event cập nhật chứng từ. |
| 7. Luồng thay thế (Alternative Flow) | A1: Approver từ chối (REJECT) hoặc yêu cầu chỉnh sửa (REQUEST_REVISION) kèm lý do bắt buộc. A2: Submitter thu hồi (WITHDRAW) yêu cầu trước khi bước cuối hoàn tất. A3: Company Admin thay thế (REASSIGN) người duyệt nếu assignee vắng mặt đột xuất. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Người tạo cố tự duyệt -> chặn HTTP 403 ERR-APR-001. E2: Hai người cùng duyệt bước ANY_ONE -> khóa bi quan chỉ nhận thao tác đầu, báo 409 cho người sau. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-016, BR-017, BR-018, BR-019 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-02: PENDING -> IN_PROGRESS -> APPROVED / REJECTED / CHANGES_REQUESTED / WITHDRAWN / EXPIRED. |
| 11. Kết quả đầu ra (Outputs) | Lịch sử quyết định ApprovalAction bất biến và trạng thái cuối của chứng từ gốc. |
| 12. Điều kiện kết thúc (End Condition) | Quy trình kết thúc hoàn toàn và giải phóng hoặc chuyển tiếp ngân sách. |

## 3.10. Quy trình lập kế hoạch mua sắm (Purchase Planning Process)

**Bảng 19. Đặc tả quy trình PROC-10 – Quy trình lập kế hoạch mua sắm (Purchase Planning Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Tổng hợp nhu cầu mua hàng từ nhiều PR đã duyệt theo kỳ ngân sách để lên lịch tìm nguồn cung tập trung. |
| 2. Phạm vi (Scope) | Module 8 Purchase Planning. |
| 3. Tác nhân (Actors) | Procurement Officer, Procurement Manager, Finance Officer. |
| 4. Điều kiện bắt đầu (Start Condition) | Nhiều PR đã APPROVED phát sinh cùng nhóm sản phẩm hoặc theo chu kỳ hoạch định quý/năm. |
| 5. Điều kiện tiên quyết (Preconditions) | Có ít nhất một kỳ ngân sách mở và các dòng PR đã duyệt còn số lượng chưa phân bổ. |
| 6. Luồng chính (Main Flow) | 1. Procurement Officer tạo PurchasePlan, chọn kỳ ngân sách và khoảng thời gian thực hiện. 2. Gom chọn các dòng PurchaseRequisitionItem đã duyệt vào PurchasePlanItem. 3. Hệ thống tổng hợp số lượng và dự toán chi phí đối chiếu ngân sách kỳ. 4. Trình duyệt kế hoạch qua Approval Workflow. 5. Triển khai tạo các gói RFQ tập trung từ kế hoạch và theo dõi tỷ lệ hoàn thành. |
| 7. Luồng thay thế (Alternative Flow) | A1: Bổ sung nhu cầu dự kiến trước khi PR chi tiết được tạo, sau đó đối chiếu liên kết khi có PR. |

---

<!-- pdf-page: 80 -->
#### [Trang 80 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Ngày kết thúc < ngày bắt đầu hoặc dự toán vượt khả dụng -> cảnh báo/chặn lưu. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-014, BR-017 |
| 10. Trạng thái dữ liệu (Data States) | PurchasePlan: DRAFT -> PENDING_APPROVAL -> APPROVED -> IN_PROGRESS -> COMPLETED / CANCELLED. |
| 11. Kết quả đầu ra (Outputs) | Kế hoạch mua sắm chuẩn hóa kèm mốc thời gian tìm nguồn cung. |
| 12. Điều kiện kết thúc (End Condition) | Toàn bộ hạng mục kế hoạch được chuyển hóa thành RFQ/PO hoặc kế hoạch kết thúc. |

## 3.11. Quy trình tìm nguồn cung (Sourcing Process)

**Bảng 20. Đặc tả quy trình PROC-11 – Quy trình tìm nguồn cung (Sourcing Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Xác định chiến lược xử lý tối ưu cho các nhu cầu đã duyệt: tách PR, gọi thầu RFQ cạnh tranh, gọi hàng từ Hợp đồng khung hoặc mua trực tiếp/khẩn cấp. |
| 2. Phạm vi (Scope) | Giao điểm giữa Module 7 (PR), Module 8 (Plan), Module 10 (RFQ), Module 13 (PO) và Module 14 (Contract). |
| 3. Tác nhân (Actors) | Procurement Officer, Procurement Manager. |
| 4. Điều kiện bắt đầu (Start Condition) | PR hoặc Purchase Plan đạt trạng thái APPROVED. |
| 5. Điều kiện tiên quyết (Preconditions) | Dòng nhu cầu còn số lượng khả dụng (requested_qty - sourced_qty > 0). |
| 6. Luồng chính (Main Flow) | 1. Procurement Officer rà soát quy cách kỹ thuật, loại hình mua sắm và kiểm tra Hợp đồng khung còn hiệu lực/hạn mức. 2. Rà soát danh sách nhà cung cấp APPROVED theo ngành hàng phù hợp (SupplierCategory / SupplierCatalogItem). 3. Quyết định phân bổ toàn bộ hoặc tách từng phần dòng PR sang một/nhiều RFQ hoặc lập PO trực tiếp/call-off hợp đồng. |
| 7. Luồng thay thế (Alternative Flow) | A1: Không có sẵn NCC đạt chuẩn -> kích hoạt quy trình mời NCC (3.3) và thẩm định (3.4) trước khi phát hành RFQ. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Hai nhân viên cùng phân bổ vượt quá requested_qty của dòng PR -> chặn 409 ERR-PR-004. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-011, BR-014, BR-015, BR-023 |
| 10. Trạng thái dữ liệu (Data States) | PR: APPROVED -> PARTIALLY_SOURCED -> FULLY_SOURCED. |
| 11. Kết quả đầu ra (Outputs) | Các gói RFQ nháp hoặc PO nháp được liên kết truy vết ngược về đúng dòng PR. |
| 12. Điều kiện kết thúc (End Condition) | Toàn bộ số lượng PR được phân bổ vào kênh mua sắm tương ứng. |

---

<!-- pdf-page: 81 -->
#### [Trang 81 / 687]

## 3.12. Quy trình tạo và phát hành RFQ (RFQ Process)


![Hình 8. Sơ đồ BPMN quy trình phát hành RFQ và nhà cung cấp gửi báo giá (RFQ & Quotation Submission BPMN) [DIAG-BPMN-06]](./assets/DIAG-BPMN-06_fig008.jpeg)

**Hình 8. Sơ đồ BPMN quy trình phát hành RFQ và nhà cung cấp gửi báo giá (RFQ & Quotation Submission BPMN) [DIAG-BPMN-06]**

**Bảng 21. Đặc tả quy trình PROC-12 – Quy trình tạo và phát hành RFQ (RFQ Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Quản lý vòng đời Yêu cầu báo giá gửi tới nhiều nhà cung cấp hợp lệ, làm rõ yêu cầu kỹ thuật, gia hạn phiên bản và đóng thầu. |
| 2. Phạm vi (Scope) | Module 10 RFQ Management. |
| 3. Tác nhân (Actors) | Procurement Officer, Procurement Manager, Invited Suppliers. |
| 4. Điều kiện bắt đầu (Start Condition) | Procurement Officer khởi tạo RFQ từ PR/Plan đã duyệt. |
| 5. Điều kiện tiên quyết (Preconditions) | Các nhà cung cấp mời phải có BuyerSupplier.relationship_status == APPROVED; submission_deadline > NOW(). |
| 6. Luồng chính (Main Flow) | 1. Chọn mặt hàng (từ các dòng PR phân bổ), thiết lập cấu hình cho phép chào một phần hay trọn gói và hạn nộp UTC. 2. Chọn danh sách BuyerSupplier được mời (RFQSupplier). 3. Phát hành RFQ (PUBLISHED) -> sinh RFQVersion v1 và gửi thông báo tới từng NCC được mời. 4. Tiếp nhận và trả lời câu hỏi làm rõ (RFQClarification: riêng tư hoặc công bố toàn bộ nhóm NCC mời). 5. Nếu cần sửa phụ lục/gia hạn: tăng RFQVersion và chuyển EXTENDED; đến hạn đóng thầu chuyển CLOSED. |
| 7. Luồng thay thế (Alternative Flow) | A1: Hủy RFQ khi nhu cầu thay đổi kèm lý do bắt buộc và hoàn trả lượng đã phân bổ về lại PR. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Mời NCC chưa APPROVED -> HTTP 422 ERR-SUP-002. E2: Đặt hạn nộp trong quá khứ -> HTTP 422 ERR-RFQ-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-011, BR-012, BR-014, BR-020 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-03: DRAFT -> PUBLISHED <-> EXTENDED -> CLOSED -> EVALUATING -> AWARDED (hoặc CANCELLED). |
| 11. Kết quả đầu ra (Outputs) | Gói RFQ phát hành chính thức kèm nhật ký Q&A và lịch sử phiên bản. |
| 12. Điều kiện kết thúc (End Condition) | RFQ đóng nhận báo giá sẵn sàng đánh giá, hoặc bị hủy. |

---

<!-- pdf-page: 82 -->
#### [Trang 82 / 687]

## 3.13. Quy trình nhà cung cấp gửi báo giá (Quotation Submission Process)

**Bảng 22. Đặc tả quy trình PROC-13 – Quy trình nhà cung cấp gửi báo giá (Quotation Submission Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Cho phép nhà cung cấp được mời phản hồi RFQ bằng báo giá nhiều phiên bản trước hạn chót trong môi trường cách ly bảo mật tuyệt đối. |
| 2. Phạm vi (Scope) | Supplier Portal – Module 11 Quotation Management. |
| 3. Tác nhân (Actors) | Supplier (Invited), Backend Quotation Service. |
| 4. Điều kiện bắt đầu (Start Condition) | Supplier nhận được thông báo mời tham gia RFQ. |
| 5. Điều kiện tiên quyết (Preconditions) | Supplier nằm trong rfq_suppliers; RFQ ở trạng thái PUBLISHED hoặc EXTENDED; server_now <= deadline. |
| 6. Luồng chính (Main Flow) | 1. Supplier mở chi tiết RFQ và tài liệu quy cách kỹ thuật trên Supplier Portal. 2. Nhập đơn giá, số lượng chào (một phần nếu được phép), thuế VAT, chiết khấu, thời gian giao hàng, điều kiện thanh toán và đính kèm bảng chào giá PDF. 3. Hệ thống tính toán tự động tổng tiền bằng số thập phân chính xác. 4. Khi nhấn Gửi (Submit): sinh QuotationVersion v1 bất biến và cập nhật RFQSupplier.response_status = QUOTED. |
| 7. Luồng thay thế (Alternative Flow) | A1: Trước hạn chót, Supplier chỉnh sửa và gửi lại -> tạo QuotationVersion v2..vn và chuyển trạng thái REVISED. A2: Supplier rút báo giá (WITHDRAWN) trước khi RFQ đóng/mở đánh giá. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Nộp sau thời hạn submission_deadline -> HTTP 422 ERR-RFQ-002. E2: NCC không được mời cố truy cập hoặc xem báo giá đối thủ -> HTTP 403 ERR-QUO-001 / ERR-SUP-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-012, BR-021 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-04: DRAFT -> SUBMITTED -> REVISED -> UNDER_EVALUATION -> AWARDED/PARTIALLY_AWARDED/REJECTED (hoặc WITHDRAWN). |
| 11. Kết quả đầu ra (Outputs) | Các phiên bản báo giá bất biến được niêm phong riêng biệt theo từng NCC. |
| 12. Điều kiện kết thúc (End Condition) | Báo giá nộp thành công hoặc bị rút trước khi đánh giá. |

## 3.14. Quy trình đánh giá báo giá (Quotation Evaluation Process)


![Hình 9. Sơ đồ BPMN quy trình đánh giá báo giá và lựa chọn nhà cung cấp (Evaluation & Split Award BPMN) [DIAG-BPMN-07]](./assets/DIAG-BPMN-07_fig009.jpeg)

**Hình 9. Sơ đồ BPMN quy trình đánh giá báo giá và lựa chọn nhà cung cấp (Evaluation & Split Award BPMN) [DIAG-BPMN-07]**

---

<!-- pdf-page: 83 -->
#### [Trang 83 / 687]

**Bảng 23. Đặc tả quy trình PROC-14 – Quy trình đánh giá báo giá (Quotation Evaluation Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | So sánh khách quan các báo giá nhận được và chấm điểm theo bộ tiêu chí có trọng số tổng 100%. |
| 2. Phạm vi (Scope) | Module 12 Quotation Evaluation. |
| 3. Tác nhân (Actors) | Procurement Officer, Procurement Manager, AI Service (hỗ trợ phân tích tùy chọn). |
| 4. Điều kiện bắt đầu (Start Condition) | RFQ đã đóng (CLOSED) và có ít nhất một báo giá ở trạng thái hợp lệ. |
| 5. Điều kiện tiên quyết (Preconditions) | Cấu hình bộ tiêu chí (EvaluationCriteria) có tổng weight_pct == 100.00%. |
| 6. Luồng chính (Main Flow) | 1. Chuyển RFQ sang trạng thái EVALUATING và khóa toàn bộ báo giá mới nhất ở trạng thái UNDER_EVALUATION. 2. Hệ thống dựng ma trận so sánh chi tiết từng mặt hàng giữa các NCC: đơn giá, tổng tiền, thời gian giao hàng, điều kiện thanh toán và điểm hiệu suất lịch sử của NCC tại Buyer. 3. Người đánh giá chấm điểm thành phần (raw_score) cho đúng quotation_version_id theo từng tiêu chí và ghi nhận xét. 4. Hệ thống tính tổng điểm quy đổi trọng số và xếp hạng đề xuất. |
| 7. Luồng thay thế (Alternative Flow) | A1: Kích hoạt Trợ lý AI tóm tắt điểm khác biệt và kiểm tra giá bất thường so với lịch sử PO. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Tổng trọng số khác 100% -> chặn lưu tiêu chí; E2: Mở gia hạn lại RFQ -> đánh dấu các điểm cũ is_stale=TRUE. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-022, BR-031 |
| 10. Trạng thái dữ liệu (Data States) | RFQ: CLOSED -> EVALUATING; Quotation: SUBMITTED/REVISED -> UNDER_EVALUATION -> SHORTLISTED. |
| 11. Kết quả đầu ra (Outputs) | Bảng ma trận so sánh và bảng điểm xếp hạng gắn chặt quotation_version_id. |
| 12. Điều kiện kết thúc (End Condition) | Hoàn tất chấm điểm, sẵn sàng lập đề xuất lựa chọn nhà cung cấp. |

## 3.15. Quy trình lựa chọn nhà cung cấp (Supplier Award Process)

**Bảng 24. Đặc tả quy trình PROC-15 – Quy trình lựa chọn nhà cung cấp (Supplier Award Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Chốt quyết định trao thầu cho một hoặc nhiều nhà cung cấp (Split Award), ghi nhận lý do lựa chọn và trình phê duyệt. |
| 2. Phạm vi (Scope) | Module 12 Supplier Selection & Award. |
| 3. Tác nhân (Actors) | Procurement Officer, Procurement Manager, Approver, Suppliers. |
| 4. Điều kiện bắt đầu (Start Condition) | Hoàn tất chấm điểm đánh giá báo giá cho RFQ. |
| 5. Điều kiện tiên quyết (Preconditions) | RFQ đang ở trạng thái EVALUATING; chưa có SupplierAward hiệu lực khác. |
| 6. Luồng chính (Main Flow) | 1. Procurement Officer chọn nhà cung cấp trúng thầu toàn bộ hoặc chia tỷ lệ khối lượng từng mặt hàng cho nhiều NCC (SupplierAwardItem). 2. Nhập lý do lựa chọn bắt buộc (selection_rationale). 3. Gửi quyết định trao thầu (SupplierAward) qua quy trình phê duyệt nội bộ. 4. Sau khi duyệt (APPROVED): chuyển RFQ -> AWARDED, cập nhật các Quotation trúng/trượt và gửi thông báo kết quả tới các NCC. |

---

<!-- pdf-page: 84 -->
#### [Trang 84 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 7. Luồng thay thế (Alternative Flow) | A1: Phân bổ 60% khối lượng cho NCC giá tốt nhất và 40% cho NCC dự phòng có tiến độ giao nhanh. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Hai người cùng chốt Award cho 1 RFQ -> khóa bi quan chặn giao dịch sau HTTP 409 ERR-EVAL-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-022 |
| 10. Trạng thái dữ liệu (Data States) | SupplierAward: DRAFT -> PENDING_APPROVAL -> APPROVED; RFQ: EVALUATING -> AWARDED. |
| 11. Kết quả đầu ra (Outputs) | Quyết định trao thầu AWD-YYYY-NNNN sẵn sàng sinh một hoặc nhiều PO. |
| 12. Điều kiện kết thúc (End Condition) | Award được phê duyệt và sẵn sàng chuyển đổi sang Đơn đặt hàng. |

## 3.16. Quy trình mua sắm trực tiếp (Direct Procurement Process)


![Hình 10. Sơ đồ BPMN quy trình mua sắm trực tiếp, khẩn cấp, hợp đồng và PO (Direct/Emergency, Contract & PO BPMN) [DIAG-BPMN-08]](./assets/DIAG-BPMN-08_fig010.jpeg)

**Hình 10. Sơ đồ BPMN quy trình mua sắm trực tiếp, khẩn cấp, hợp đồng và PO (Direct/Emergency, Contract & PO BPMN) [DIAG-BPMN-08]**

**Bảng 25. Đặc tả quy trình PROC-16 – Quy trình mua sắm trực tiếp (Direct Procurement Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Cho phép xử lý nhanh các nhu cầu mua hàng đặc thù (nhà cung cấp độc quyền, giá trị nhỏ dưới ngưỡng đấu thầu hoặc mua từ danh mục/hợp đồng sẵn có) mà không cần mở RFQ. |
| 2. Phạm vi (Scope) | Module 7 (PR), Module 13 (PO), Module 14 (Contract). |
| 3. Tác nhân (Actors) | Requester, Procurement Officer, Approver. |
| 4. Điều kiện bắt đầu (Start Condition) | Requester hoặc Procurement chọn hình thức DIRECT_PURCHASE khi tạo PR hoặc gọi hàng theo Hợp đồng khung. |
| 5. Điều kiện tiên quyết (Preconditions) | Nhà cung cấp được chọn phải có BuyerSupplier == APPROVED; ngân sách khả dụng đủ. |
| 6. Luồng chính (Main Flow) | 1. Requester tạo PR loại DIRECT_PURCHASE, bắt buộc nhập justification và đề xuất preferred_supplier_id. 2. Approval Workflow kiểm tra định tuyến duyệt theo quy tắc mua trực tiếp. 3. Sau khi PR được APPROVED, Procurement Officer tạo PO trực tiếp tham chiếu pr_item_id (và contract_id nếu thuộc hợp đồng khung). 4. Phê duyệt PO (nếu cấu hình yêu cầu), cam kết ngân sách và phát hành cho Supplier. |

---

<!-- pdf-page: 85 -->
#### [Trang 85 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 7. Luồng thay thế (Alternative Flow) | A1: Nếu có hợp đồng khung hiệu lực, hệ thống tự động đối chiếu đơn giá và trừ hạn mức consumed_value_amount của hợp đồng. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Thiếu lý do mua trực tiếp hoặc chọn NCC chưa APPROVED -> từ chối 422. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-011, BR-015, BR-023 |
| 10. Trạng thái dữ liệu (Data States) | PR (DIRECT_PURCHASE): DRAFT -> APPROVED -> FULLY_SOURCED; PO: DRAFT -> ISSUED. |
| 11. Kết quả đầu ra (Outputs) | PO trực tiếp có đầy đủ dấu vết phê duyệt và giải trình kiểm toán. |
| 12. Điều kiện kết thúc (End Condition) | PO được phát hành tới nhà cung cấp. |

## 3.17. Quy trình mua sắm khẩn cấp (Emergency Procurement Process)

**Bảng 26. Đặc tả quy trình PROC-17 – Quy trình mua sắm khẩn cấp (Emergency Procurement Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Đáp ứng tình huống sự cố vận hành khẩn cấp cần rút ngắn khâu mời thầu nhưng vẫn bảo đảm kiểm soát phê duyệt, ngân sách và truy vết hậu kiểm. |
| 2. Phạm vi (Scope) | Module 7 (PR), Module 9 (Approval), Module 13 (PO). |
| 3. Tác nhân (Actors) | Requester, Procurement Manager, Finance Officer / Approver. |
| 4. Điều kiện bắt đầu (Start Condition) | Phát sinh tình huống khẩn cấp (procurement_type = EMERGENCY, urgency_level = CRITICAL). |
| 5. Điều kiện tiên quyết (Preconditions) | Ngân sách hoặc chế độ OVERRIDE_WITH_APPROVAL được cấu hình cho tình huống khẩn cấp. |
| 6. Luồng chính (Main Flow) | 1. Khởi tạo PR khẩn cấp kèm giải trình rủi ro/sự cố bắt buộc và tài liệu hiện trường. 2. Động cơ Approval định tuyến theo luồng rút gọn ưu tiên (ví dụ duyệt song song hoặc cấp quản lý khẩn cấp có SLA ngắn). 3. Ngay khi duyệt, chuyển thẳng thành PO khẩn cấp, cam kết ngân sách và phát hành tới NCC đáp ứng nhanh. 4. Gắn nhãn EMERGENCY trong báo cáo và Audit Log phục vụ hậu kiểm. |
| 7. Luồng thay thế (Alternative Flow) | A1: Cho phép tách một phần khẩn cấp thành PO ngay, phần còn lại đi qua RFQ chuẩn. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Lạm dụng cờ EMERGENCY không có lý do hoặc vượt quyền phê duyệt khẩn cấp -> chặn tại Validation/Approval. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-015, BR-018, BR-032 |
| 10. Trạng thái dữ liệu (Data States) | PR (EMERGENCY) -> PO (po_source_type = EMERGENCY). |
| 11. Kết quả đầu ra (Outputs) | PO khẩn cấp phát hành kịp thời kèm hồ sơ giải trình kiểm toán đầy đủ. |
| 12. Điều kiện kết thúc (End Condition) | PO phát hành và chuyển sang giao nhận khẩn. |

## 3.18. Quy trình tạo và phát hành PO (Purchase Order Process)

**Bảng 27. Đặc tả quy trình PROC-18 – Quy trình tạo và phát hành PO (Purchase Order Process)**

Thuộc tính quy trình (Process Attribute) Mô tả chi tiết (Specification)

---

<!-- pdf-page: 86 -->
#### [Trang 86 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Khởi tạo, trình duyệt, cam kết ngân sách, phát hành, sửa đổi phiên bản và xác nhận Đơn đặt hàng với Nhà cung cấp. |
| 2. Phạm vi (Scope) | Module 13 Purchase Order Management. |
| 3. Tác nhân (Actors) | Procurement Officer, Approver, Budget Service, Supplier. |
| 4. Điều kiện bắt đầu (Start Condition) | Có kết quả Award đã duyệt, Hợp đồng khung hiệu lực hoặc PR trực tiếp/khẩn cấp đã duyệt. |
| 5. Điều kiện tiên quyết (Preconditions) | Quan hệ BuyerSupplier đang APPROVED; tổng lượng tạo PO không vượt phần còn lại của nguồn. |
| 6. Luồng chính (Main Flow) | 1. Tạo PO (DRAFT) kéo dữ liệu mặt hàng, đơn giá, thuế và điều khoản thanh toán từ nguồn. 2. Nếu gắn Hợp đồng: kiểm tra ngày hiệu lực và giá trị trần còn lại của Hợp đồng. 3. Trình duyệt PO (nếu cấu hình yêu cầu); khi chuyển APPROVED thực hiện bút toán COMMIT ngân sách (và giải phóng RESERVE từ PR). 4. Phát hành PO (ISSUED) -> lưu chụp PurchaseOrderRevision v1 và gửi thông báo/Email cho NCC. 5. Supplier đăng nhập Supplier Portal, rà soát đúng current_revision_number và nhấn Xác nhận (ACKNOWLEDGED). |
| 7. Luồng thay thế (Alternative Flow) | A1: Chỉnh sửa PO phát sinh PurchaseOrderRevision mới (tăng version), duyệt lại (nếu cần) và yêu cầu NCC xác nhận lại bản mới. A2: Hủy PO khi chưa phát sinh Phiếu nhận hàng/Hóa đơn hiệu lực, giải phóng ngân sách cam kết. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Hai người tạo PO trùng từ cùng award_item -> khóa bi quan chặn người sau HTTP 409 ERR-PO-001. E2: NCC xác nhận phiên bản cũ trong lúc Buyer vừa sửa PO -> HTTP 409 ERR-PO-002. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-006, BR-008, BR-011, BR-023, BR-024 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-05: DRAFT -> PENDING_APPROVAL -> APPROVED -> ISSUED -> ACKNOWLEDGED -> PARTIALLY_RECEIVED -> FULLY_RECEIVED -> CLOSED. |
| 11. Kết quả đầu ra (Outputs) | Đơn đặt hàng chính thức PO-YYYY-NNNN và lịch sử PurchaseOrderRevision. |
| 12. Điều kiện kết thúc (End Condition) | PO được NCC xác nhận sẵn sàng giao hàng, hoặc đóng/hủy. |

## 3.19. Quy trình quản lý hợp đồng (Contract Management Process)

**Bảng 28. Đặc tả quy trình PROC-19 – Quy trình quản lý hợp đồng (Contract Management Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Khởi tạo và quản lý vòng đời Hợp đồng (hợp đồng khung trước PO hoặc hợp đồng đơn hàng), giá trị trần, thời hạn, phiên bản, gia hạn, chấm dứt và nhắc hạn. |
| 2. Phạm vi (Scope) | Module 14 Contract Management. |
| 3. Tác nhân (Actors) | Procurement Officer, Procurement Manager, Finance Officer, Approver, Supplier. |
| 4. Điều kiện bắt đầu (Start Condition) | Cần thiết lập hợp đồng khung dài hạn với NCC hoặc ký hợp đồng từ kết quả trao thầu. |
| 5. Điều kiện tiên quyết (Preconditions) | BuyerSupplier ở trạng thái APPROVED. |

---

<!-- pdf-page: 87 -->
#### [Trang 87 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 6. Luồng chính (Main Flow) | 1. Tạo Contract (MASTER_FRAMEWORK, STANDARD, hoặc SERVICE_SLA), khai báo max_value_amount, start_date, end_date và tóm tắt điều khoản (ContractVersion v1). 2. Đính kèm tệp dự thảo PDF qua Module 18 và gửi phê duyệt nội bộ. 3. Tải lên bản hợp đồng đã ký kết hợp lệ để kích hoạt trạng thái ACTIVE. 4. Khi phát sinh PO gắn hợp đồng: khóa bi quan kiểm tra consumed_value_amount + po_total <= max_value_amount và ngày hiện tại nằm trong [start_date, end_date]. |
| 7. Luồng thay thế (Alternative Flow) | A1: Lập phụ lục gia hạn hoặc điều chỉnh giá trị tạo ContractVersion mới trình duyệt và cập nhật hiệu lực. A2: Chấm dứt hợp đồng sớm có lý do bắt buộc. A3: Tác vụ định kỳ gửi thông báo nhắc hạn trước ngày hết hạn và tự chuyển EXPIRED khi hết hiệu lực. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Phát hành PO vượt giá trị trần hợp đồng hoặc hợp đồng đã hết hạn -> chặn HTTP 422 ERR-CON-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-011, BR-023, BR-030 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-06: DRAFT -> PENDING_APPROVAL -> PENDING_SIGNATURE -> ACTIVE <-> AMENDMENT_PENDING -> EXPIRED/TERMINATED/CLOSED. |
| 11. Kết quả đầu ra (Outputs) | Hợp đồng CON-YYYY-NNNN hiệu lực kiểm soát ràng buộc thương mại với NCC. |
| 12. Điều kiện kết thúc (End Condition) | Hợp đồng hết hạn, hoàn thành giá trị hoặc chấm dứt hợp lệ. |

## 3.20. Quy trình nhận hàng (Goods Receiving Process)


![Hình 11. Sơ đồ BPMN quy trình nhận hàng, kiểm tra chất lượng và trả hàng (Receiving, QC & Purchase Return BPMN) [DIAG-BPMN-09]](./assets/DIAG-BPMN-09_fig011.jpeg)

**Hình 11. Sơ đồ BPMN quy trình nhận hàng, kiểm tra chất lượng và trả hàng (Receiving, QC & Purchase Return BPMN) [DIAG-BPMN-09]**

**Bảng 29. Đặc tả quy trình PROC-20 – Quy trình nhận hàng (Goods Receiving Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Ghi nhận tiếp nhận hàng hóa/dịch vụ một phần hoặc nhiều đợt theo PO, ngăn chặn nhận vượt số lượng đặt. |
| 2. Phạm vi (Scope) | Module 15 Goods Receiving. |
| 3. Tác nhân (Actors) | Warehouse Staff, Procurement Officer, Supplier. |

---

<!-- pdf-page: 88 -->
#### [Trang 88 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 4. Điều kiện bắt đầu (Start Condition) | Nhà cung cấp giao một lô hàng tới kho/chi nhánh nhận hàng hoặc hoàn thành nghiệm thu đợt dịch vụ. |
| 5. Điều kiện tiên quyết (Preconditions) | PO ở trạng thái ISSUED, ACKNOWLEDGED hoặc PARTIALLY_RECEIVED. |
| 6. Luồng chính (Main Flow) | 1. Warehouse Staff chọn PO, nhập số phiếu giao hàng của NCC (delivery_note_number) và số lượng thực nhận từng dòng. 2. Hệ thống khóa bi quan các dòng purchase_order_items kiểm tra received_pending_qc_qty + accepted_qty + received_qty <= ordered_qty. 3. Tạo GoodsReceipt (RECEIVED_PENDING_QC), cộng số lượng vào received_pending_qc_qty và chuyển sang bước Kiểm tra chất lượng. |
| 7. Luồng thay thế (Alternative Flow) | A1: Một PO có thể tạo nhiều phiếu GoodsReceipt qua nhiều đợt giao hàng độc lập. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Nhập vượt lượng đặt còn lại -> HTTP 422 ERR-GR-001. E2: Hai nhân viên kho nhập trùng lô cuối -> khóa bi quan chặn giao dịch sau. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-025 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-07: DRAFT -> RECEIVED_PENDING_QC -> ... -> CONFIRMED. |
| 11. Kết quả đầu ra (Outputs) | Phiếu nhận hàng GR-YYYY-NNNN liên kết chính xác tới từng dòng PO. |
| 12. Điều kiện kết thúc (End Condition) | Hàng được chuyển sang kiểm tra chất lượng và xác nhận nhập. |

## 3.21. Quy trình kiểm tra chất lượng (Quality Inspection Process)

**Bảng 30. Đặc tả quy trình PROC-21 – Quy trình kiểm tra chất lượng (Quality Inspection Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Kiểm định chất lượng hàng hóa nhận vào, tách bạch số lượng đạt chuẩn và số lượng hàng lỗi trước khi mở khóa thanh toán. |
| 2. Phạm vi (Scope) | Module 15 Quality Inspection. |
| 3. Tác nhân (Actors) | Warehouse Staff / QC Inspector, Procurement Officer. |
| 4. Điều kiện bắt đầu (Start Condition) | Phiếu nhận hàng đạt trạng thái RECEIVED_PENDING_QC. |
| 5. Điều kiện tiên quyết (Preconditions) | Tồn tại GoodsReceipt chưa xác nhận. |
| 6. Luồng chính (Main Flow) | 1. Nhân viên kiểm tra nhập kết quả kiểm định cho từng dòng GR: passed_qty và failed_qty (bắt buộc passed + failed == received_qty). 2. Nếu có hàng lỗi (failed_qty > 0), chọn defect_code, mô tả lỗi và đính kèm ảnh chứng cứ. 3. Lưu QualityInspection (PASSED, PARTIAL_FAIL, hoặc FAILED). 4. Xác nhận GoodsReceipt (CONFIRMED): giải phóng received_pending_qc_qty, cộng accepted_qty (phần đạt) và rejected_qty (phần lỗi) trên dòng PO; cập nhật PO thành PARTIALLY_RECEIVED hoặc FULLY_RECEIVED. |
| 7. Luồng thay thế (Alternative Flow) | A1: Nếu failed_qty == received_qty -> GR chuyển REJECTED, không tăng accepted_qty cho phép đối chiếu hóa đơn. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Tổng passed + failed không khớp received_qty hoặc thiếu mã lỗi khi có hàng hỏng -> HTTP 422. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-025, BR-026 |

---

<!-- pdf-page: 89 -->
#### [Trang 89 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 10. Trạng thái dữ liệu (Data States) | GR: RECEIVED_PENDING_QC -> QC_PASSED/PARTIALLY_REJECTED/REJECTED -> CONFIRMED. |
| 11. Kết quả đầu ra (Outputs) | Biên bản QC-YYYY-NNNN, số lượng accepted_qty hợp lệ và dữ liệu chất lượng nhà cung cấp. |
| 12. Điều kiện kết thúc (End Condition) | Kết quả kiểm tra chất lượng được chốt vào PO. |

## 3.22. Quy trình trả hàng (Purchase Return Process)

**Bảng 31. Đặc tả quy trình PROC-22 – Quy trình trả hàng (Purchase Return Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Lập phiếu hoàn trả nhà cung cấp đối với hàng hóa không đạt chất lượng hoặc giao sai quy cách. |
| 2. Phạm vi (Scope) | Module 15 Purchase Return. |
| 3. Tác nhân (Actors) | Warehouse Staff, Procurement Officer, Supplier. |
| 4. Điều kiện bắt đầu (Start Condition) | Phiếu nhận hàng ghi nhận rejected_qty > 0 sau bước Kiểm tra chất lượng. |
| 5. Điều kiện tiên quyết (Preconditions) | Dòng phiếu nhận hàng có rejected_qty > 0 chưa lập phiếu trả vượt quá số lỗi. |
| 6. Luồng chính (Main Flow) | 1. Warehouse Staff / Procurement tạo PurchaseReturn gắn với gr_id và po_id. 2. Chọn các dòng hàng lỗi, nhập return_qty (<= rejected_qty) và phương án xử lý (REPLACEMENT, CREDIT_NOTE, REFUND). 3. Phát hành phiếu trả hàng (ISSUED), gửi thông báo tới Supplier qua Supplier Portal. 4. Theo dõi giao trả hàng (SHIPPED), NCC xác nhận (ACKNOWLEDGED_BY_SUPPLIER) và hoàn tất (COMPLETED). |
| 7. Luồng thay thế (Alternative Flow) | A1: NCC xuất hóa đơn giảm trừ (CREDIT_NOTE) hoặc giao bù lô hàng thay thế tạo GR mới. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Tạo phiếu trả vượt rejected_qty -> từ chối 422. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-026 |
| 10. Trạng thái dữ liệu (Data States) | PurchaseReturn: DRAFT -> ISSUED -> SHIPPED -> ACKNOWLEDGED_BY_SUPPLIER -> COMPLETED. |
| 11. Kết quả đầu ra (Outputs) | Phiếu trả hàng PRN-YYYY-NNNN và bản ghi sự kiện chất lượng cho Module 20. |
| 12. Điều kiện kết thúc (End Condition) | Hàng lỗi được hoàn trả hoặc đối trừ công nợ hoàn tất. |

---

<!-- pdf-page: 90 -->
#### [Trang 90 / 687]

## 3.23. Quy trình tiếp nhận hóa đơn (Invoice Processing Process)


![Hình 12. Sơ đồ BPMN quy trình tiếp nhận hóa đơn và đối chiếu ba bên (Invoice Processing & 3-Way Matching BPMN) [DIAG-BPMN-10]](./assets/DIAG-BPMN-10_fig012.jpeg)

**Hình 12. Sơ đồ BPMN quy trình tiếp nhận hóa đơn và đối chiếu ba bên (Invoice Processing & 3-Way Matching BPMN) [DIAG-BPMN-10]**

**Bảng 32. Đặc tả quy trình PROC-23 – Quy trình tiếp nhận hóa đơn (Invoice Processing Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Tiếp nhận hóa đơn từ Supplier hoặc Kế toán, hỗ trợ trích xuất OCR và ngăn chặn tuyệt đối hóa đơn trùng. |
| 2. Phạm vi (Scope) | Module 16 Invoice Management. |
| 3. Tác nhân (Actors) | Supplier, Finance Officer, AI Service (OCR tùy chọn). |
| 4. Điều kiện bắt đầu (Start Condition) | Nhà cung cấp phát hành hóa đơn cho các lô hàng đã giao hoặc Kế toán tiếp nhận hóa đơn. |
| 5. Điều kiện tiên quyết (Preconditions) | PO tương ứng tồn tại; số hóa đơn chưa từng tồn tại cho cặp (tenant_id, supplier_id). |
| 6. Luồng chính (Main Flow) | 1. Người dùng tải lên tệp hóa đơn (PDF/ảnh/XML) qua Module 18. 2. (Tùy chọn) Kích hoạt AI OCR trích xuất số hóa đơn, ngày xuất, danh sách dòng hàng và thuế trả về dạng JSON kiểm tra. 3. Người dùng rà soát, đối chiếu với dòng PO và nhấn Nộp hóa đơn (SUBMITTED). 4. Hệ thống kiểm tra ràng buộc UNIQUE(tenant_id, supplier_id, invoice_number) và lưu SupplierInvoice + InvoiceItem. |
| 7. Luồng thay thế (Alternative Flow) | A1: Một PO giao nhiều đợt có thể tiếp nhận nhiều hóa đơn khác số hóa đơn tương ứng các đợt giao hàng. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Trùng số hóa đơn của cùng NCC trong Tenant -> chặn HTTP 409 ERR-INV-001. E2: Lỗi OCR -> cho phép nhập tay bình thường. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-027, BR-030, BR-031 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-08: DRAFT -> SUBMITTED -> ... |
| 11. Kết quả đầu ra (Outputs) | Chứng từ SupplierInvoice gắn tệp hóa đơn gốc và kết quả OCR (nếu dùng). |
| 12. Điều kiện kết thúc (End Condition) | Hóa đơn sẵn sàng bước vào quy trình Đối chiếu ba bên. |

## 3.24. Quy trình đối chiếu ba bên (Three-way Matching Process)

**Bảng 33. Đặc tả quy trình PROC-24 – Quy trình đối chiếu ba bên (Three-way Matching Process)**

Thuộc tính quy trình (Process Attribute) Mô tả chi tiết (Specification)

---

<!-- pdf-page: 91 -->
#### [Trang 91 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Tự động kiểm soát tính chính xác về số lượng, đơn giá và thuế giữa PO, Phiếu nhận hàng (đạt QC) và Hóa đơn trước khi duyệt chi. |
| 2. Phạm vi (Scope) | Module 16 Invoice Matching. |
| 3. Tác nhân (Actors) | Finance Officer, Procurement Officer, Approver. |
| 4. Điều kiện bắt đầu (Start Condition) | Hóa đơn ở trạng thái SUBMITTED được kích hoạt đối chiếu ba bên. |
| 5. Điều kiện tiên quyết (Preconditions) | Hóa đơn gắn với PO hợp lệ và có các dòng InvoiceItem ánh xạ về PurchaseOrderItem. |
| 6. Luồng chính (Main Flow) | 1. Chuyển hóa đơn sang MATCHING_PENDING. 2. So sánh từng dòng: (a) Lũy kế số lượng hóa đơn <= po_item.accepted_qty (từ các GR đã CONFIRMED); (b) Đơn giá và thuế suất hóa đơn khớp po_item.unit_price trong ngưỡng dung sai. 3. Ghi nhận kết quả vào InvoiceMatching. 4a. Nếu đạt: chuyển MATCHED -> gửi ApprovalRequest phê duyệt hóa đơn -> APPROVED. 4b. Nếu sai lệch: chuyển DISCREPANCY_HOLD, liệt kê từng dòng sai lệch và thông báo cho Kế toán/Mua sắm xử lý. |
| 7. Luồng thay thế (Alternative Flow) | A1: Kế toán/Cấp có thẩm quyền giải trình và phê duyệt ngoại lệ (OVERRIDDEN) khi có biên bản điều chỉnh hợp lệ. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Hóa đơn kê số lượng vượt lượng thực nhận đạt QC hoặc sai giá -> giữ tại DISCREPANCY_HOLD, chặn đưa vào thanh toán. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-027 |
| 10. Trạng thái dữ liệu (Data States) | MATCHING_PENDING -> MATCHED / DISCREPANCY_HOLD -> PENDING_APPROVAL -> APPROVED / REJECTED. |
| 11. Kết quả đầu ra (Outputs) | Biên bản đối chiếu InvoiceMatching làm điều kiện bắt buộc để tạo thanh toán. |
| 12. Điều kiện kết thúc (End Condition) | Hóa đơn được phê duyệt thanh toán hoặc bị từ chối. |

## 3.25. Quy trình thanh toán (Payment Process)


![Hình 13. Sơ đồ BPMN quy trình phê duyệt và thực hiện thanh toán nhiều đợt (Payment & Reconciliation BPMN) [DIAG-BPMN-11]](./assets/DIAG-BPMN-11_fig013.jpeg)

**Hình 13. Sơ đồ BPMN quy trình phê duyệt và thực hiện thanh toán nhiều đợt (Payment & Reconciliation BPMN) [DIAG-BPMN-11]**

**Bảng 34. Đặc tả quy trình PROC-25 – Quy trình thanh toán (Payment Process)**

Thuộc tính quy trình (Process Attribute) Mô tả chi tiết (Specification)

---

<!-- pdf-page: 92 -->
#### [Trang 92 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Thực hiện lập đề nghị chi, phê duyệt thanh toán, giải ngân một phần/nhiều đợt, chống chi trùng và đối soát Webhook cổng thanh toán. |
| 2. Phạm vi (Scope) | Module 17 Payment Management. |
| 3. Tác nhân (Actors) | Finance Officer, Approver, Payment Gateway (External), Supplier. |
| 4. Điều kiện bắt đầu (Start Condition) | Có một hoặc nhiều hóa đơn của cùng NCC đạt trạng thái APPROVED hoặc PARTIALLY_PAID. |
| 5. Điều kiện tiên quyết (Preconditions) | Số dư chưa phân bổ của hóa đơn (total - paid - allocated_pending) > 0. |
| 6. Luồng chính (Main Flow) | 1. Finance Officer lập PaymentRequest phân bổ số tiền cho từng hóa đơn và trình phê duyệt chi. 2. Khi tạo Payment: gửi kèm Idempotency-Key; Backend khóa bi quan các hóa đơn liên quan và tăng allocated_pending_amount. 3. Đẩy lệnh chuyển khoản qua cổng thanh toán hoặc thực hiện chuyển khoản ngân hàng. 4. Nhận Webhook HMAC (hoặc xác nhận đối soát thủ công): cập nhật Payment = SUCCEEDED, chuyển allocated_pending sang paid_amount, cập nhật hóa đơn PARTIALLY_PAID/PAID và hạch toán BudgetTransaction(CONSUME). |
| 7. Luồng thay thế (Alternative Flow) | A1: Thanh toán nhiều đợt cho cùng 1 hóa đơn hoặc gộp nhiều hóa đơn vào 1 lần chi. A2: Giao dịch FAILED được giải phóng lock hóa đơn và cho phép thử lại hợp lệ. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Chi trùng hoặc vượt tổng hóa đơn -> chặn HTTP 409 ERR-PAY-001. E2: Webhook lặp external_event_id -> bỏ qua an toàn (DEDUPLICATED); Webhook cũ sai thứ tự -> bỏ qua (IGNORED_OUT_OF_ORDER). |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-007, BR-028, BR-029 |
| 10. Trạng thái dữ liệu (Data States) | Theo SM-09: INITIATED -> PENDING_APPROVAL -> APPROVED -> PROCESSING -> SUCCEEDED (hoặc FAILED/REVERSED/CANCELLED). |
| 11. Kết quả đầu ra (Outputs) | Giao dịch PAY-YYYY-NNNN, chứng từ phân bổ PaymentAllocation và bút toán thực chi ngân sách. |
| 12. Điều kiện kết thúc (End Condition) | Hóa đơn đạt PAID và đối soát hoàn tất. |

## 3.26. Quy trình đánh giá hiệu suất nhà cung cấp (Supplier Performance Process)

**Bảng 35. Đặc tả quy trình PROC-26 – Quy trình đánh giá hiệu suất nhà cung cấp (Supplier Performance Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Tự động thu thập chỉ số vận hành và thực hiện đánh giá định kỳ hiệu suất, mức độ rủi ro nhà cung cấp theo từng Buyer. |
| 2. Phạm vi (Scope) | Module 20 Supplier Performance and Risk Management. |
| 3. Tác nhân (Actors) | System (Async Event Aggregator), Procurement Officer, Procurement Manager. |
| 4. Điều kiện bắt đầu (Start Condition) | Xác nhận Goods Receipt/QC, phát sinh Purchase Return/Tranh chấp hoặc đến kỳ đánh giá định kỳ. |
| 5. Điều kiện tiên quyết (Preconditions) | Quan hệ BuyerSupplier tồn tại trong Tenant. |

---

<!-- pdf-page: 93 -->
#### [Trang 93 / 687]


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 6. Luồng chính (Main Flow) | 1. Lắng nghe bất đồng bộ các sự kiện giao nhận: tính độ lệch ngày giao (OTD), tỷ lệ hàng đạt/lỗi QC, thời gian phản hồi RFQ và số lần tranh chấp. 2. Ghi SupplierPerformanceRecord gắn với buyer_supplier_id. 3. Procurement Manager tạo bảng đánh giá định kỳ (SupplierEvaluation), hệ thống tổng hợp điểm chuẩn và xếp hạng (A/B/C/D). 4. Nếu điểm giảm dưới ngưỡng hoặc chứng chỉ pháp lý hết hạn, cập nhật risk_level và phát cảnh báo. |
| 7. Luồng thay thế (Alternative Flow) | A1: Sử dụng điểm hiệu suất lịch sử này làm một tiêu chí trong ma trận chấm điểm RFQ mới (Module 12). |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Tuyệt đối không gộp dữ liệu giao dịch của Buyer khác vào điểm hiệu suất của Buyer hiện tại. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-009 |
| 10. Trạng thái dữ liệu (Data States) | BuyerSupplier.risk_level: LOW / MEDIUM / HIGH / CRITICAL; SupplierEvaluation created. |
| 11. Kết quả đầu ra (Outputs) | Thẻ điểm hiệu suất NCC và cảnh báo rủi ro phục vụ quyết định mua sắm. |
| 12. Điều kiện kết thúc (End Condition) | Báo cáo hiệu suất và mức rủi ro được cập nhật. |

## 3.27. Quy trình quản lý tài liệu (Document Management Process)

**Bảng 36. Đặc tả quy trình PROC-27 – Quy trình quản lý tài liệu (Document Management Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Chuẩn hóa việc tải lên, kiểm tra an toàn, quản lý phiên bản, liên kết chứng từ và cấp quyền tải xuống tài liệu mua sắm. |
| 2. Phạm vi (Scope) | Module 18 Procurement Document Management. |
| 3. Tác nhân (Actors) | All Authenticated Actors, MinIO Storage. |
| 4. Điều kiện bắt đầu (Start Condition) | Người dùng tải lên tệp mới, cập nhật phiên bản tài liệu hoặc yêu cầu tải xuống tài liệu đính kèm. |
| 5. Điều kiện tiên quyết (Preconditions) | Tenant chưa vượt dung lượng lưu trữ tối đa trong gói dịch vụ. |
| 6. Luồng chính (Main Flow) | 1. Kiểm tra phần mở rộng, magic bytes MIME thực tế và giới hạn kích thước tệp. 2. Tính SHA-256, quét an toàn và lưu lên MinIO phân tách tiền tố Tenant/Supplier. 3. Tạo Document, DocumentVersion và liên kết đa hình DocumentLink tới PR/RFQ/Quotation/Contract/GR/Invoice. 4. Khi tải xuống: xác minh quyền truy cập thực tế trên chứng từ liên kết, ghi DocumentAccessLog và trả Pre-signed URL ngắn hạn. |
| 7. Luồng thay thế (Alternative Flow) | A1: Tải lên phiên bản v2 cho Document cũ, giữ nguyên lịch sử v1 phục vụ đối chiếu kiểm toán. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Tệp độc hại giả mạo đuôi PDF -> HTTP 415 ERR-DOC-001. E2: Truy cập trái phép tài liệu Tenant/NCC khác -> HTTP 403. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-004, BR-012, BR-030 |
| 10. Trạng thái dữ liệu (Data States) | DocumentVersion.scan_status: PENDING -> CLEAN / INFECTED. |
| 11. Kết quả đầu ra (Outputs) | Tài liệu lưu trữ an toàn kèm nhật ký truy cập đầy đủ. |
| 12. Điều kiện kết thúc (End Condition) | Tệp được gắn kết hoặc tải xuống hợp lệ. |

---

<!-- pdf-page: 94 -->
#### [Trang 94 / 687]

## 3.28. Quy trình trợ lý AI (AI Procurement Assistant Process)


![Hình 14. Sơ đồ BPMN quy trình Trợ lý mua sắm AI tuân thủ phân quyền (AI Procurement Assistant BPMN) [DIAG-BPMN-12]](./assets/DIAG-BPMN-12_fig014.jpeg)

**Hình 14. Sơ đồ BPMN quy trình Trợ lý mua sắm AI tuân thủ phân quyền (AI Procurement Assistant BPMN) [DIAG-BPMN-12]**

**Bảng 37. Đặc tả quy trình PROC-28 – Quy trình trợ lý AI (AI Procurement Assistant Process)**


| Thuộc tính quy trình (Process Attribute) | Mô tả chi tiết (Specification) |
| --- | --- |
| 1. Mục đích (Purpose) | Cung cấp năng lực AI hỏi đáp dữ liệu, tóm tắt PR/Hợp đồng, hỗ trợ soạn PR/RFQ, phân tích báo giá, phát hiện bất thường và OCR trong ranh giới phân quyền tuyệt đối. |
| 2. Phạm vi (Scope) | Module 22 AI Procurement Assistant. |
| 3. Tác nhân (Actors) | Authenticated Buyer User, Backend Gateway, Python FastAPI AI Service, LLM Provider. |
| 4. Điều kiện bắt đầu (Start Condition) | Người dùng gửi câu hỏi chat hoặc kích hoạt tính năng phân tích/tóm tắt/OCR bằng AI. |
| 5. Điều kiện tiên quyết (Preconditions) | User có quyền PERM-AI-USE; Tenant còn hạn mức token AI tháng. |
| 6. Luồng chính (Main Flow) | 1. Backend xác thực JWT, kiểm tra quyền trên chứng từ liên quan, kiểm tra AI Quota và chạy bộ lọc Prompt Injection. 2. Backend chuyển tiếp yêu cầu sang FastAPI AI Service kèm ngữ cảnh quyền hạn đã ký (tenant_id, user_id, scope, permissions). 3. Khi cần đọc dữ liệu, AI Service gọi Backend Scoped Read-Only Tool API (tuyệt đối không truy cập thẳng CSDL bỏ qua Authorization). 4. LLM thực hiện phân tích/trích xuất; FastAPI xác thực chặt đầu ra theo Pydantic Schema và đính kèm trích dẫn chứng từ nguồn. 5. Trả kết quả hiển thị với nhãn tham khảo; mọi hành động chốt nghiệp vụ (duyệt, phát hành PO, ký hợp đồng, chi tiền) bắt buộc do con người xác nhận thực hiện qua Backend. |
| 7. Luồng thay thế (Alternative Flow) | A1: Nếu OCR/LLM lỗi kết nối hoặc sai định dạng -> trả thông báo lỗi thân thiện để người dùng thao tác thủ công an toàn. |
| 8. Luồng ngoại lệ (Exception Flow) | E1: Prompt yêu cầu xem dữ liệu Tenant khác hoặc ra lệnh tự phê duyệt/thanh toán -> bị chặn HTTP 403 ERR-AI-001. |
| 9. Quy tắc nghiệp vụ (Business Rules) | BR-001, BR-004, BR-031 |
| 10. Trạng thái dữ liệu (Data States) | AIAnalysis: PENDING_REVIEW -> ACCEPTED / DISMISSED; AIModelUsage: SUCCESS / BLOCKED_POLICY / SCHEMA_ERROR. |
| 11. Kết quả đầu ra (Outputs) | Phản hồi phân tích/tóm tắt có trích dẫn nguồn và nhật ký AI Model Usage. |
| 12. Điều kiện kết thúc (End Condition) | Người dùng nhận thông tin hỗ trợ hoặc tự xác nhận thực hiện bước nghiệp vụ tiếp theo. |

---
