# Phụ lục C. Danh mục Yêu cầu Chức năng (Functional Requirements Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `540` – `548`

---

<!-- pdf-page: 540 -->
#### [Trang 540 / 687]

# PHỤ LỤC C. DANH MỤC YÊU CẦU CHỨC NĂNG (FUNCTIONAL REQUIREMENT CATALOGUE)

**Bảng 634. Tổng hợp 74 Yêu cầu chức năng (Functional Requirement Catalogue)**


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-AUTH-001 | MOD-01 | Đăng ký tài khoản Buyer Admin / Supplier (Account Registration) | Hệ thống cho phép đăng ký tài khoản mới cho doanh nghiệp (khi tạo Tenant) hoặc tài khoản Nhà cung cấp tự đăng ký với kiểm tra email hợp lệ và độ mạnh mật khẩu. | Critical |
| FR-AUTH-002 | MOD-01 | Xác thực tài khoản qua email (Account Email Verification) | Gửi token xác minh có thời hạn về email đã đăng ký để kích hoạt trạng thái ACTIVE trước khi đăng nhập lần đầu. | High |
| FR-AUTH-003 | MOD-01 | Đăng nhập và cấp phát cặp JWT Access/Refresh Token (Login, Mandatory Platform MFA & Token Issuance) | Xác thực thông tin đăng nhập (Buyer User, Supplier User, Platform Admin — BẮT BUỘC MFA/TOTP cho Platform Admin trước khi cấp phiên đầy đủ), áp dụng khóa tạm thời khi sai quá ngưỡng, cấp Access Token ngắn hạn và Refresh Token lưu trong user_sessions. | Critical |
| FR-AUTH-004 | MOD-01 | Đăng xuất và quản lý phiên làm việc (Logout & Session Management) | Cho phép người dùng xem danh sách phiên thiết bị đang hoạt động, đăng xuất phiên hiện tại hoặc thu hồi từ xa toàn bộ phiên. | High |
| FR-AUTH-005 | MOD-01 | Quên mật khẩu và đặt lại mật khẩu (Forgot & Reset Password) | Gửi liên kết đặt lại mật khẩu dùng một lần có thời hạn ngắn qua email; sau khi đặt lại mật khẩu thành công phải vô hiệu hóa toàn bộ phiên cũ. | High |
| FR-AUTH-006 | MOD-01 | Đổi mật khẩu (Change Password) | Người dùng đang đăng nhập đổi mật khẩu khi nhập đúng mật khẩu hiện tại; tăng auth_version để ép đăng nhập lại các thiết bị khác. | Medium |
| FR-AUTH-007 | MOD-01 | Quản lý vai trò, quyền hạn, gán và thu hồi quyền (RBAC Role & Permission Management) | Company Admin tạo/sửa vai trò trong Tenant, gán/thu hồi tập quyền Permission cho Role và gán/thu hồi Role cho User (kèm phạm vi phòng ban nếu có), cập nhật auth_version tức thì. | Critical |
| FR-AUTH-008 | MOD-01 | Kiểm soát truy cập theo ngữ cảnh Tenant (Tenant-Scoped Access Control) | Bộ lọc bảo mật trích xuất tenant_id từ JWT, xác minh Tenant đang ACTIVE và chặn mọi truy vấn chéo Tenant ngay tại lớp ứng dụng và dữ liệu. | Critical |

---

<!-- pdf-page: 541 -->
#### [Trang 541 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-PLAT-001 | MOD-02 | Đăng ký và quản lý Tenant doanh nghiệp (Tenant Registration & Lifecycle Management) | Platform Admin khởi tạo hoặc phê duyệt đăng ký doanh nghiệp mới (Tenant), cấp tài khoản Company Admin đầu tiên và tạo cấu trúc mặc định. | Critical |
| FR-PLAT-002 | MOD-02 | Kích hoạt và tạm ngừng Tenant (Tenant Activation & Suspension) | Platform Admin chuyển trạng thái Tenant (PENDING_ACTIVATION -> ACTIVE -> SUSPENDED /TERMINATED) kèm lý do bắt buộc và đồng bộ xóa cache Redis tức thì. | Critical |
| FR-PLAT-003 | MOD-02 | Quản lý gói dịch vụ và thông tin thuê bao (Subscription Plan & Tenant Subscription Management) | Quản lý gói dịch vụ (SubscriptionPlan), gán/gia hạn chu kỳ thuê bao (TenantSubscription) cho từng Tenant. | High |
| FR-PLAT-004 | MOD-02 | Quản lý giới hạn sử dụng và cấu hình nền tảng (Quota & Platform Settings Management) | Thực thi kiểm tra hạn mức số người dùng, dung lượng lưu trữ và token AI hàng tháng của Tenant; quản lý tham số cấu hình toàn cục. | High |
| FR-PLAT-005 | MOD-02 | Theo dõi hoạt động và sức khỏe nền tảng (Platform Activity Monitoring) | Platform Admin xem thống kê tổng quan các Tenant (trạng thái, tỷ lệ dùng quota, lỗi hệ thống, AI usage) mà không lộ nội dung báo giá/PR mật của Tenant. | Medium |
| FR-ORG-001 | MOD-03 | Quản lý thông tin doanh nghiệp và chi nhánh (Company & Branch Management) | Company Admin cập nhật thông tin pháp nhân doanh nghiệp (MST, tiền tệ mặc định, năm tài chính) và quản lý các chi nhánh/địa điểm giao nhận hàng. | High |
| FR-ORG-002 | MOD-03 | Quản lý phòng ban và cơ cấu tổ chức phân cấp (Department & Org Tree Management) | Tạo/sửa phòng ban dạng cây (parent_department_id), gán trưởng phòng ban (manager_employee_id), mã trung tâm chi phí và hiển thị sơ đồ cơ cấu tổ chức. | High |
| FR-ORG-003 | MOD-03 | Quản lý nhân viên, chức danh và trạng thái (Employee & Job Title Management) | Quản lý hồ sơ nhân viên trong phạm vi phục vụ mua sắm, chức danh, gắn tài khoản User, chuyển phòng ban và cập nhật trạng thái (ACTIVE/ON_LEAVE/INACTIVE). | High |
| FR-BUD-001 | MOD-04 | Quản lý kỳ ngân sách (Budget Period Management) | Finance Officer thiết lập kỳ ngân sách (năm/quý/tháng), mở (OPEN) hoặc đóng (CLOSED) kỳ ngân sách. | High |
| FR-BUD-002 | MOD-04 | Tạo và phân bổ ngân sách theo phòng ban và danh mục (Budget Creation & Allocation) | Tạo bản ghi ngân sách theo kỳ, phòng ban và danh mục hàng hóa/dịch vụ; thiết lập chế độ kiểm soát vượt ngân sách (HARD_BLOCK, WARN_ONLY, OVERRIDE_WITH_APPROVAL) . | Critical |

---

<!-- pdf-page: 542 -->
#### [Trang 542 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-BUD-003 | MOD-04 | Kiểm tra, giữ chỗ và cam kết ngân sách an toàn đồng thời (Budget Validation, Reserve & Commit) | Tự động kiểm tra số dư khả dụng khi gửi duyệt PR và khi phát hành PO; dùng Pessimistic Locking (SELECTFOR UPDATE) ghi sổ BudgetTransaction chống vượt ngân sách đồng thời. | Critical |
| FR-BUD-004 | MOD-04 | Điều chỉnh ngân sách và theo dõi lịch sử sử dụng (Budget Adjustment & Ledger History) | Cho phép bổ sung, giảm trừ hoặc điều chuyển ngân sách giữa các hạng mục có lý do bắt buộc và xem toàn bộ lịch sử biến động RESERVE/COMMIT/RELEASE /CONSUME. | High |
| FR-SUP-001 | MOD-05 | Nhà cung cấp tự đăng ký hồ sơ (Supplier Self-Registration) | Nhà cung cấp tự tạo tài khoản trên Supplier Portal, khai báo thông tin pháp lý, người liên hệ, địa chỉ, ngành hàng và tải tài liệu xác minh trước khi được một Buyer phê duyệt. | Critical |
| FR-SUP-002 | MOD-05 | Mời nhà cung cấp bằng token định danh (Invitation-based Supplier Registration) | Buyer gửi lời mời chứa token duy nhất, thời hạn và phạm vi truy cập; Supplier có thể tạo tài khoản mới hoặc dùng tài khoản đã tồn tại để liên kết đúng hồ sơ Supplier chống trùng. | Critical |
| FR-SUP-003 | MOD-05 | Quản lý hồ sơ, liên hệ, địa chỉ, chứng chỉ và tài liệu pháp lý NCC (Supplier Profile & Legal Docs) | Supplier cập nhật thông tin doanh nghiệp, đầu mối liên hệ, địa chỉ kho/trụ sở, chứng chỉ năng lực và theo dõi hạn hiệu lực tài liệu pháp lý. | High |
| FR-SUP-004 | MOD-05 | Xác minh, phê duyệt và quản lý quan hệ BuyerSupplier độc lập (Verification & Independent Relationship Management) | Platform/Buyer thẩm định hồ sơ (SupplierVerification); từng Buyer quản lý độc lập trạng thái BuyerSupplier (PENDING_APPROVAL, APPROVED, SUSPENDED, BLACKLISTED), không ảnh hưởng các Buyer khác. | Critical |
| FR-SUP-005 | MOD-05 | Xem lịch sử giao dịch và đánh giá nhà cung cấp theo Buyer (Buyer-Scoped Supplier History) | Buyer xem lịch sử RFQ, báo giá, PO, hợp đồng, hóa đơn và đánh giá của Supplier trong đúng phạm vi Tenant của mình. | Medium |
| FR-CAT-001 | MOD-06 | Quản lý danh mục sản phẩm và dịch vụ dùng chung và nội bộ (Shared & Internal Catalog Management) | Platform Admin quản lý danh mục chuẩn dùng chung (tenant_id IS NULL); Company Admin /Procurement Manager quản lý danh mục sản phẩm/dịch vụ nội bộ Tenant (tenant_id riêng). | High |
| FR-CAT-002 | MOD-06 | Quản lý đơn vị tính, mã SKU và thuộc tính sản phẩm/dịch vụ (UOM, SKU & Attributes Management) | Quản lý đơn vị tính (ProductUnit), mã sản phẩm/dịch vụ và các cặp thuộc tính kỹ thuật (ItemAttributeValue). | Medium |

---

<!-- pdf-page: 543 -->
#### [Trang 543 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-CAT-003 | MOD-06 | Liên kết nhà cung cấp với sản phẩm và tra cứu Catalog (Supplier-Catalog Mapping & Search) | Liên kết Supplier với CatalogItem kèm mã hàng NCC, đơn giá tham chiếu và thời gian giao hàng dự kiến để hỗ trợ lập PR và tìm nguồn cung nhanh. | Medium |
| FR-PR-001 | MOD-07 | Tạo, sửa, sao chép và hủy Yêu cầu mua hàng (Create, Edit, Clone & Cancel PR) | Requester tạo PR nhiều mặt hàng (từ Catalog hoặc nhập tự do), đính kèm tài liệu, sao chép từ PR cũ, chỉnh sửa khi còn ở DRAFT/RETURNED_FOR_REVISION hoặc hủy theo điều kiện. | Critical |
| FR-PR-002 | MOD-07 | Gửi phê duyệt PR kèm kiểm tra ngân sách tự động (Submit PR with Budget Check) | Khi Requester gửi duyệt PR, hệ thống xác thực tối thiểu 1 mặt hàng, kiểm tra & giữ chỗ ngân sách nguyên tử, khởi tạo ApprovalRequest và khóa sửa PR. | Critical |
| FR-PR-003 | MOD-07 | Theo dõi trạng thái và lịch sử PR (PR Status Tracking & History) | Hiển thị tiến độ phê duyệt, ngân sách đã giữ chỗ, tỷ lệ đã phân bổ sang RFQ/PO và toàn bộ lịch sử thay đổi của PR. | High |
| FR-PR-004 | MOD-07 | Tách một PR thành nhiều nhu cầu mua sắm / RFQ /PO (Split PR Allocation) | Procurement Officer phân chia các mặt hàng hoặc số lượng của một PR đã duyệt vào nhiều RFQ khác nhau hoặc kết hợp với PO mua trực tiếp, kiểm soát chống phân bổ vượt requested_qty. | Critical |
| FR-PLAN-001 | MOD-08 | Lập kế hoạch mua sắm và gom nhóm nhu cầu từ PR (Purchase Plan Creation & Demand Consolidation) | Procurement Officer/Manager tạo kế hoạch mua sắm theo kỳ ngân sách, tổng hợp nhiều dòng PR đã duyệt cùng nhóm danh mục và lập lịch tìm nguồn cung. | High |
| FR-PLAN-002 | MOD-08 | Dự kiến ngân sách, phê duyệt và theo dõi tiến độ kế hoạch (Plan Budget & Progress Tracking) | Tính tổng dự toán kế hoạch đối chiếu ngân sách kỳ, trình phê duyệt kế hoạch và theo dõi tỷ lệ hoàn thành tìm nguồn cung từ kế hoạch sang RFQ/PO. | Medium |
| FR-APR-001 | MOD-09 | Cấu hình và quản lý phiên bản quy trình phê duyệt (Approval Workflow & Version Configuration) | Company Admin thiết kế quy trình phê duyệt nhiều cấp theo điều kiện (giá trị, phòng ban, loại mua sắm khẩn cấp/trực tiếp), hỗ trợ tuần tự và song song (ALL/ANY_ONE), phát hành phiên bản bất biến. | Critical |
| FR-APR-002 | MOD-09 | Thực hiện phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi (Execute Approval Decision & Withdraw) | Approver thực hiện phê duyệt/từ chối/trả về chỉnh sửa kèm nhận xét; người gửi có thể thu hồi trước khi bước cuối hoàn tất; xử lý đồng thời bước ANY_ONE/ALL_PARALLEL an toàn. | Critical |

---

<!-- pdf-page: 544 -->
#### [Trang 544 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-APR-003 | MOD-09 | Ủy quyền, thay thế người phê duyệt và chống tự phê duyệt (Delegation, Reassignment & Anti-Self-Approval) | Hỗ trợ thiết lập ủy quyền có thời hạn (ApprovalDelegation), thay thế người duyệt khi vắng đột xuất, ghi đầy đủ lịch sử và chặn tuyệt đối người tạo tự phê duyệt cho chính mình. | Critical |
| FR-RFQ-001 | MOD-10 | Tạo và phát hành RFQ cho nhiều nhà cung cấp hợp lệ (Create & Publish Multi-Supplier RFQ) | Procurement Officer tạo RFQ từ một/nhiều PR đã duyệt hoặc Kế hoạch mua sắm, chọn các BuyerSupplier ở trạng thái APPROVED, đặt hạn chót nộp và phát hành RFQ. | Critical |
| FR-RFQ-002 | MOD-10 | Quản lý phiên bản, gia hạn, đóng và hủy RFQ (RFQ Versioning, Extension, Closure & Cancellation) | Cho phép gia hạn thời hạn nộp hoặc phát hành phụ lục làm tăng RFQVersion, đóng nhận báo giá đúng hạn hoặc hủy RFQ có lý do và giải phóng lượng PR liên kết. | High |
| FR-RFQ-003 | MOD-10 | Làm rõ yêu cầu và theo dõi phản hồi RFQ (RFQ Clarification Q&A & Response Tracking) | Supplier được mời đặt câu hỏi làm rõ; Buyer trả lời riêng tư hoặc công bố chung cho toàn bộ danh sách NCC được mời; theo dõi trạng thái đã xem/từ chối/đã báo giá. | Medium |
| FR-QUO-001 | MOD-11 | Tiếp nhận RFQ và lập báo giá nhiều mặt hàng/một phần (Receive RFQ & Create Quotation) | Supplier được mời xem thông số RFQ, lập báo giá đầy đủ hoặc một phần mặt hàng (nếu RFQ cho phép) với đơn giá, thuế, chiết khấu, thời gian giao hàng, điều kiện thanh toán và tệp đính kèm. | Critical |
| FR-QUO-002 | MOD-11 | Gửi báo giá, cập nhật phiên bản và rút báo giá trước hạn (Submit, Revise & Withdraw Quotation) | Supplier gửi báo giá chính thức, nộp phiên bản mới trước hạn chót (tạo QuotationVersion kế tiếp) hoặc rút báo giá khi RFQ chưa đóng/chưa mở đánh giá. | Critical |
| FR-QUO-003 | MOD-11 | Theo dõi và xem báo giá cách ly bảo mật (Isolated Quotation Viewing) | Supplier chỉ xem các báo giá và lịch sử phiên bản của chính mình; Buyer chỉ xem báo giá hợp lệ trong phạm vi RFQ thuộc Tenant của mình. | Critical |
| FR-EVAL-001 | MOD-12 | So sánh báo giá và thiết lập tiêu chí trọng số (Quotation Comparison & Weighted Criteria) | Hiển thị ma trận so sánh báo giá từ nhiều Supplier theo từng mặt hàng (đơn giá, tổng tiền, giao hàng, thanh toán, hiệu suất lịch sử NCC) và cấu hình bộ tiêu chí có trọng số tổng 100%. | High |
| FR-EVAL-002 | MOD-12 | Chấm điểm báo giá theo tiêu chí đa chiều (Multi-Criteria Quotation Scoring) | Cán bộ mua sắm/chuyên môn chấm điểm từng phiên bản báo giá theo giá, chất lượng, thời gian giao hàng, điều kiện thanh toán và lịch sử NCC; tự tính điểm quy đổi trọng số. | High |

---

<!-- pdf-page: 545 -->
#### [Trang 545 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-EVAL-003 | MOD-12 | Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award (Supplier Award, Split Award & Approval) | Đề xuất trao thầu toàn phần hoặc chia khối lượng cho nhiều NCC (Split Award), bắt buộc ghi lý do lựa chọn và trình phê duyệt kết quả trao thầu qua Approval Workflow. | Critical |
| FR-PO-001 | MOD-13 | Tạo PO từ kết quả lựa chọn hoặc mua sắm trực tiếp/khẩn cấp (Create PO from Award or Direct/Emergency) | Tạo đơn đặt hàng từ SupplierAward đã duyệt (chống tạo vượt lượng trao thầu), từ Hợp đồng khung hiệu lực hoặc từ PR mua sắm trực tiếp/khẩn cấp hợp lệ. | Critical |
| FR-PO-002 | MOD-13 | Quản lý dòng PO, phê duyệt và phát hành PO (PO Item Management, Approval & Issuance) | Quản lý mặt hàng PO, trình phê duyệt PO theo hạn mức, thực hiện bút toán COMMIT ngân sách và phát hành PO tới Supplier qua Supplier Portal & Email. | Critical |
| FR-PO-003 | MOD-13 | Xác nhận PO bởi nhà cung cấp (Supplier PO Acknowledgement) | Supplier xem PO được phát hành cho mình, xác nhận tiếp nhận đơn hàng đúng current_revision_number hoặc gửi phản hồi cần điều chỉnh. | High |
| FR-PO-004 | MOD-13 | Sửa đổi phiên bản, hủy PO và theo dõi tiến độ giao hàng (PO Revision, Cancellation & Delivery Tracking) | Cho phép sửa PO phát sinh PurchaseOrderRevision mới (yêu cầu duyệt lại và NCC xác nhận lại), hủy PO khi chưa có GR/Invoice và theo dõi lũy kế giao nhận/hóa đơn. | High |
| FR-CON-001 | MOD-14 | Tạo và quản lý hợp đồng gắn Supplier và PO (Contract Creation & Linking) | Tạo hợp đồng khung (trước PO) hoặc hợp đồng gắn PO, thiết lập giá trị trần (max_value_amount), thời hạn hiệu lực, điều khoản và tài liệu hợp đồng đính kèm. | High |
| FR-CON-002 | MOD-14 | Quản lý phiên bản, gia hạn, chấm dứt và cảnh báo hết hạn hợp đồng (Contract Versioning, Renewal & Expiry Alerts) | Quản lý phụ lục sửa đổi theo ContractVersion, thực hiện gia hạn, chấm dứt hợp đồng có lý do, kiểm soát không cho PO mới vượt trần/hết hạn và tự động nhắc hạn sắp hết hiệu lực. | High |
| FR-GR-001 | MOD-15 | Lập phiếu nhận hàng một phần hoặc nhiều đợt (Partial & Multi-Delivery Goods Receipt) | Warehouse Staff ghi nhận phiếu nhận hàng cho một PO (một phần hoặc nhiều lần), áp dụng khóa bi quan trên dòng PO để chặn nhận vượt số lượng đặt. | Critical |
| FR-GR-002 | MOD-15 | Kiểm tra chất lượng, ghi nhận hàng lỗi và xác nhận nhận hàng (Quality Inspection & GR Confirmation) | Thực hiện biên bản QC cho từng dòng phiếu nhận, ghi nhận số lượng đạt (passed_qty) và lỗi (failed_qty) kèm mã lỗi thỏa mãn bất biến passed_qty + failed_qty = inspected_qty (CHK_QC_SUM_QTY); chỉ cộng accepted_qty vào PO khi xác nhận GR. | Critical |

---

<!-- pdf-page: 546 -->
#### [Trang 546 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-GR-003 | MOD-15 | Lập phiếu trả hàng và xử lý hàng từ chối (Purchase Return Processing) | Tạo phiếu trả hàng (PurchaseReturn) tối đa bằng số lượng rejected_qty, ghi nhận phương án đổi bù hàng/ghi có và cập nhật lịch sử chất lượng nhà cung cấp. | High |
| FR-INV-001 | MOD-16 | Tiếp nhận hóa đơn, tải tài liệu và trích xuất OCR (Invoice Intake & OCR Extraction) | Supplier hoặc Finance Officer tạo hóa đơn gắn với PO, tải tệp hóa đơn PDF/ảnh/XML; hỗ trợ gọi AI/OCR trích xuất cấu trúc các trường và dòng hàng hóa đơn để đối chiếu trước khi lưu. | Critical |
| FR-INV-002 | MOD-16 | Kiểm tra trùng hóa đơn và thực hiện đối chiếu ba bên (Duplicate Detection & Three-way Matching) | Chặn hóa đơn trùng theo (tenant_id, supplier_id, invoice_number); tự động đối chiếu số lượng, đơn giá, thuế giữa PO Item, GR Accepted Qty và Invoice Item; đồng bộ kết quả InvoiceMatching.matchi ng_status (MATCHED/VARIANCE_DETECTED) sang SupplierInvoice.status (MATCHED/DISCREPANCY_HOLD). | Critical |
| FR-INV-003 | MOD-16 | Xử lý sai lệch đối chiếu và phê duyệt hóa đơn (Discrepancy Resolution & Invoice Approval) | Đưa hóa đơn có sai lệch (VARIANCE_DETECTED) vào trạng thái DISCREPANCY_HOLD, cho phép giải trình/chấp nhận ngoại lệ (OVERRIDDEN -> MATCHED) hoặc từ chối (REJECTED) hoặc đối chiếu lại khi bổ sung GR và trình phê duyệt thanh toán. | High |
| FR-PAY-001 | MOD-17 | Tạo yêu cầu thanh toán và kiểm tra chứng từ (Payment Request & Document Verification) | Finance Officer lập PaymentRequest từ các hóa đơn đã APPROVED, tự động kiểm tra đủ chứng từ PO/GR/Invoice và trình phê duyệt chi. | Critical |
| FR-PAY-002 | MOD-17 | Thanh toán một phần/nhiều đợt, phân bổ và chống thanh toán trùng (Partial/Installment Payment & Idempotency) | Thực hiện giải ngân một phần hoặc nhiều đợt với Idempotency-Key bắt buộc, khóa bi quan trên hóa đơn chống vượt dư nợ, phân bổ chi tiết (PaymentAllocation) và ghi sổ ngân sách CONSUME. | Critical |
| FR-PAY-003 | MOD-17 | Đối soát thanh toán và tiếp nhận Webhook kết quả (Payment Reconciliation & Webhook Handling) | Xử lý Webhook xác nhận kết quả chuyển khoản từ cổng thanh toán/ngân hàng với xác thực HMAC, khử trùng external_event_id và chống đảo thứ tự sự kiện. | High |
| FR-DOC-001 | MOD-18 | Tải lên, kiểm soát định dạng/dung lượng và phân loại tài liệu (Document Upload, Validation & Classification) | Kiểm tra định dạng allowlist, magic bytes, giới hạn dung lượng, lưu tệp lên MinIO theo tiền tố Tenant và quản lý nhiều phiên bản tài liệu. | High |

---

<!-- pdf-page: 547 -->
#### [Trang 547 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-DOC-002 | MOD-18 | Liên kết nghiệp vụ, phân quyền truy cập, tìm kiếm và nhật ký tải xuống (Document Linking, ACL & Access Audit) | Liên kết tài liệu với chứng từ nghiệp vụ (DocumentLink), cấp pre-signed URL tải xuống ngắn hạn theo đúng Tenant/Supplier Scope và ghi DocumentAccessLog. | High |
| FR-NOTI-001 | MOD-19 | Gửi thông báo trong hệ thống và Email cho các sự kiện vòng đời mua sắm (In-app & Async Email Notifications) | Phát thông báo bất đồng bộ qua RabbitMQ cho phê duyệt, RFQ, báo giá, PO, nhận hàng, hóa đơn, thanh toán và nhắc hạn hợp đồng/chứng chỉ; quản lý trạng thái đã đọc. | High |
| FR-NOTI-002 | MOD-19 | Quản lý mẫu thông báo và tác vụ nhắc hạn tự động (Notification Templates & Scheduled Reminders) | Company Admin/Platform Admin tùy biến nội dung mẫu thông báo; hệ thống chạy lịch nhắc hạn SLA phê duyệt, RFQ sắp đóng và hợp đồng sắp hết hạn. | Medium |
| FR-PERF-001 | MOD-20 | Tổng hợp chỉ số giao hàng, chất lượng, đáp ứng và tranh chấp NCC (Automated Supplier KPI Aggregation) | Tự động ghi nhận các sự kiện từ PO, GR, QC và Purchase Return để tính tỷ lệ giao đúng hạn (OTD), tỷ lệ hàng lỗi và điểm hiệu suất theo từng BuyerSupplier. | Medium |
| FR-PERF-002 | MOD-20 | Đánh giá định kỳ, phân tích và cảnh báo rủi ro nhà cung cấp (Supplier Scorecard & Risk Alerts) | Tạo bảng chấm điểm định kỳ (SupplierEvaluation), cập nhật mức rủi ro (LOW..CRITICAL) và cảnh báo khi hồ sơ pháp lý hết hạn hoặc tỷ lệ lỗi tăng cao. | Medium |
| FR-ANA-001 | MOD-21 | Bảng điều khiển tổng quan mua sắm theo vai trò và phạm vi dữ liệu (Role-Based Procurement Dashboard) | Hiển thị KPI theo đúng phạm vi quyền: tổng giá trị mua sắm, số PR/PR chờ duyệt, RFQ đang mở, báo giá đã nhận, PO đang thực hiện, hàng chờ nhận, hóa đơn chờ xử lý, thanh toán và ngân sách đã dùng. | High |
| FR-ANA-002 | MOD-21 | Báo cáo phân tích theo phòng ban, danh mục, thời gian, hiệu suất NCC và xuất tệp (Analytical Reports & Export) | Tổng hợp báo cáo chi tiêu theo phòng ban, danh mục sản phẩm, chuỗi thời gian và hiệu suất nhà cung cấp; hỗ trợ xuất CSV/Excel (.xlsx)/PDF theo đúng Tenant Scope. | Medium |
| FR-AI-001 | MOD-22 | Tra cứu dữ liệu mua sắm bằng ngôn ngữ tự nhiên và hỏi đáp nghiệp vụ có kiểm soát quyền (Scoped AI NL Query & Q&A) | Người dùng trò chuyện với Trợ lý AI để tra cứu PR/PO/RFQ/Ngân sách và hỏi đáp quy trình; AI chỉ truy vấn qua công cụ áp đặt đúng tenant_id và permissions của user, trích dẫn chứng từ nguồn. | High |
| FR-AI-002 | MOD-22 | Hỗ trợ soạn PR/RFQ, tóm tắt PR/Hợp đồng và trích xuất tài liệu (AI Drafting, Summarization & Extraction) | AI hỗ trợ gợi ý cấu trúc PR/RFQ từ mô tả, tóm tắt nội dung PR hoặc điều khoản Hợp đồng dài và trích xuất dữ liệu từ hóa đơn/báo giá/giấy phép (cần người dùng kiểm tra trước khi lưu chính thức). | High |

---

<!-- pdf-page: 548 -->
#### [Trang 548 / 687]


| FR ID | Module | Tên yêu cầu chức năng (Requirement Name) | Mô tả tóm tắt | Ưu tiên |
| --- | --- | --- | --- | --- |
| FR-AI-003 | MOD-22 | Phân tích so sánh báo giá, lịch sử giá, gợi ý NCC, phát hiện bất thường và báo cáo AI (AI Procurement Intelligence) | AI phân tích chênh lệch báo giá, so sánh với lịch sử giá mua cũ của Tenant, gợi ý nhà cung cấp phù hợp, cảnh báo rủi ro hoặc số liệu bất thường và hỗ trợ tạo tóm tắt báo cáo. | High |
| FR-AUD-001 | MOD-23 | Quản lý Nhật ký kiểm toán bất biến và lịch sử thay đổi (Immutable Audit Log & Change History) | Ghi nhận và cung cấp giao diện tra cứu lọc đa tiêu chí nhật ký thao tác nghiệp vụ, thay đổi trước/sau (old_value_json/new_val ue_json), sự kiện bảo mật và sự kiện hệ thống. | Critical |
| FR-AUD-002 | MOD-23 | Theo dõi AI Usage, giám sát lỗi, quản lý cấu hình hệ thống và tích hợp Webhook (AI Usage, Monitoring & Integration Admin) | Theo dõi lượng token/chi phí/trạng thái gọi AI theo Tenant, xem sự kiện lỗi/DLQ, quản lý danh mục chuẩn và cấu hình kết nối ERP/Payment Webhook kèm bí mật mã hóa. | High |

---
