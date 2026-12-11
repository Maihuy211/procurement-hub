# API Index (`110` Public APIs + `13` Internal APIs)

Nguồn: [Phụ lục G](../appendices/appendix-g.md) (Trang `569–576`) & [Chương 12](../12-api-and-messaging.md).

## 1. Public REST APIs (110)

| API ID | Module | Method | Endpoint | Tên chức năng & UC liên quan | Trang PDF |
|---|---|---|---|---|---|
| `API-AUTH-001` | `MOD-01` | `POST` | `/api/v1/auth/register` | Đăng ký tài khoản (Register Account) [UC-01, UC-11] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-002` | `MOD-01` | `POST` | `/api/v1/auth/verify-email` | Xác minh email tài khoản (Verify Email) [UC-01] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-003` | `MOD-01` | `POST` | `/api/v1/auth/login` | Đăng nhập hệ thống & Xác thực MFA Platform Admin (Login & MFA) [UC-02] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-004` | `MOD-01` | `POST` | `/api/v1/auth/refresh` | Làm mới phiên đăng nhập (Refresh Token) [UC-02] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-010` | `MOD-01` | `POST` | `/api/v1/auth/logout` | Đăng xuất phiên hiện tại (Logout) [UC-02] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-005` | `MOD-01` | `GET` | `/api/v1/auth/sessions` | Xem danh sách phiên đăng nhập (List Sessions) [UC-02] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-011` | `MOD-01` | `DELETE` | `/api/v1/auth/sessions/{id}` | Thu hồi phiên đăng nhập từ xa (Revoke Session) [UC-02] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-006` | `MOD-01` | `POST` | `/api/v1/auth/password/forgot` | Yêu cầu quên mật khẩu (Forgot Password) [UC-03] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-012` | `MOD-01` | `POST` | `/api/v1/auth/password/reset` | Đặt lại mật khẩu bằng token (Reset Password) [UC-03] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-007` | `MOD-01` | `PUT` | `/api/v1/auth/password` | Đổi mật khẩu (Change Password) [UC-03] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-008` | `MOD-01` | `POST` | `/api/v1/roles` | Tạo vai trò RBAC mới (Create Role) [UC-04] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-013` | `MOD-01` | `GET` | `/api/v1/roles` | Danh sách vai trò RBAC trong Tenant (List Roles) [UC-04] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-014` | `MOD-01` | `PUT` | `/api/v1/roles/{id}` | Cập nhật vai trò và quyền RBAC (Update Role) [UC-04] | [p.569](../appendices/appendix-g.md) |
| `API-AUTH-009` | `MOD-01` | `PUT` | `/api/v1/users/{userId}/roles` | Gán và thu hồi vai trò cho người dùng (Assign/Revoke User Roles) [UC-04] | [p.569](../appendices/appendix-g.md) |
| `API-PLAT-001` | `MOD-02` | `GET` | `/api/v1/platform/tenants` | Danh sách và tìm kiếm Tenant (List Tenants) [UC-05, UC-06] | [p.569](../appendices/appendix-g.md) |
| `API-PLAT-002` | `MOD-02` | `POST` | `/api/v1/platform/tenants` | Khởi tạo Tenant doanh nghiệp mới (Create Tenant) [UC-05] | [p.569](../appendices/appendix-g.md) |
| `API-PLAT-003` | `MOD-02` | `PATCH` | `/api/v1/platform/tenants/{tenantId}/status` | Kích hoạt hoặc tạm ngừng Tenant (Update Tenant Status) [UC-06] | [p.569](../appendices/appendix-g.md) |
| `API-PLAT-004` | `MOD-02` | `POST` | `/api/v1/platform/subscriptions` | Quản lý gói dịch vụ và gia hạn thuê bao (Plans & Subscriptions) [UC-05] | [p.569](../appendices/appendix-g.md) |
| `API-PLAT-005` | `MOD-02` | `PUT` | `/api/v1/platform/settings/{key}` | Quản lý cấu hình nền tảng toàn cục (Platform Settings) [UC-06] | [p.569](../appendices/appendix-g.md) |
| `API-PLAT-006` | `MOD-02` | `GET` | `/api/v1/platform/metrics` | Giám sát chỉ số sử dụng & sức khỏe nền tảng (Platform Metrics) [UC-06] | [p.569](../appendices/appendix-g.md) |
| `API-ORG-001` | `MOD-03` | `PUT` | `/api/v1/org/company` | Xem và cập nhật hồ sơ doanh nghiệp (Company Profile) [UC-07] | [p.570](../appendices/appendix-g.md) |
| `API-ORG-002` | `MOD-03` | `POST` | `/api/v1/org/branches` | Quản lý chi nhánh và điểm giao nhận (Company Branches) [UC-07] | [p.570](../appendices/appendix-g.md) |
| `API-ORG-003` | `MOD-03` | `POST` | `/api/v1/org/departments` | Tạo và cập nhật phòng ban (Create / Update Department) [UC-07] | [p.570](../appendices/appendix-g.md) |
| `API-ORG-006` | `MOD-03` | `GET` | `/api/v1/org/departments/tree` | Truy xuất cây phòng ban tổ chức (Get Department Tree) [UC-07] | [p.570](../appendices/appendix-g.md) |
| `API-ORG-004` | `MOD-03` | `POST` | `/api/v1/org/employees` | Quản lý hồ sơ nhân viên (Manage Employees) [UC-08] | [p.570](../appendices/appendix-g.md) |
| `API-ORG-005` | `MOD-03` | `PATCH` | `/api/v1/org/employees/{employeeId}` | Cập nhật trạng thái và điều chuyển nhân viên (Update Employee Status/Dept) [UC-08] | [p.570](../appendices/appendix-g.md) |
| `API-BUD-001` | `MOD-04` | `POST` | `/api/v1/budgets/periods` | Quản lý kỳ ngân sách (Budget Periods) [UC-09] | [p.570](../appendices/appendix-g.md) |
| `API-BUD-002` | `MOD-04` | `POST` | `/api/v1/budgets` | Tạo và phân bổ hạng mục ngân sách (Create Budget Allocation) [UC-09] | [p.570](../appendices/appendix-g.md) |
| `API-BUD-003` | `MOD-04` | `GET` | `/api/v1/budgets/{budgetId}/availability` | Kiểm tra số dư và tra cứu sổ cái ngân sách (Check Balance & Ledger) [UC-10] | [p.570](../appendices/appendix-g.md) |
| `API-BUD-004` | `MOD-04` | `POST` | `/api/v1/budgets/{budgetId}/adjustments` | Điều chỉnh ngân sách (Adjust Budget Allocation) [UC-10] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-001` | `MOD-05` | `PUT` | `/api/v1/supplier-portal/profile` | Hoàn thiện hồ sơ Nhà cung cấp tự đăng ký (Complete Supplier Self-Profile) [UC-11] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-002` | `MOD-05` | `POST` | `/api/v1/suppliers/invitations` | Gửi lời mời Nhà cung cấp (Send Supplier Invitation) [UC-12] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-003` | `MOD-05` | `POST` | `/api/v1/supplier-portal/invitations/accept` | Chấp nhận lời mời Nhà cung cấp (Accept Supplier Invitation) [UC-12] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-004` | `MOD-05` | `POST` | `/api/v1/supplier-portal/documents` | Quản lý tài liệu pháp lý Nhà cung cấp (Supplier Legal Documents) [UC-11] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-005` | `MOD-05` | `POST` | `/api/v1/suppliers/{supplierId}/verifications` | Xác minh hồ sơ KYB Nhà cung cấp (Verify Supplier KYB) [UC-13] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-006` | `MOD-05` | `PATCH` | `/api/v1/buyer-suppliers/{buyerSupplierId}/status` | Quản lý trạng thái quan hệ BuyerSupplier (Manage BuyerSupplier Relationship) [UC-13] | [p.570](../appendices/appendix-g.md) |
| `API-SUP-007` | `MOD-05` | `GET` | `/api/v1/buyer-suppliers` | Xem danh sách NCC và lịch sử giao dịch tại Buyer (List Buyer Suppliers) [UC-13] | [p.570](../appendices/appendix-g.md) |
| `API-CAT-001` | `MOD-06` | `POST` | `/api/v1/catalog/categories` | Quản lý danh mục sản phẩm/dịch vụ (Manage Catalog Categories) [UC-14] | [p.570](../appendices/appendix-g.md) |
| `API-CAT-002` | `MOD-06` | `POST` | `/api/v1/catalog/items` | Quản lý mặt hàng CatalogItem (Manage Catalog Items) [UC-14] | [p.571](../appendices/appendix-g.md) |
| `API-CAT-003` | `MOD-06` | `POST` | `/api/v1/catalog/units` | Quản lý đơn vị tính (Manage Product Units) [UC-14] | [p.571](../appendices/appendix-g.md) |
| `API-CAT-004` | `MOD-06` | `POST` | `/api/v1/catalog/supplier-items` | Liên kết sản phẩm với Nhà cung cấp (Supplier Catalog Mapping) [UC-14] | [p.571](../appendices/appendix-g.md) |
| `API-PR-001` | `MOD-07` | `POST` | `/api/v1/purchase-requisitions` | Tạo Yêu cầu mua hàng mới (Create PR) [UC-15] | [p.571](../appendices/appendix-g.md) |
| `API-PR-006` | `MOD-07` | `POST` | `/api/v1/purchase-requisitions/{id}/clone` | Sao chép Yêu cầu mua hàng (Clone PR) [UC-15] | [p.571](../appendices/appendix-g.md) |
| `API-PR-002` | `MOD-07` | `PUT` | `/api/v1/purchase-requisitions/{prId}` | Cập nhật hoặc hủy PR (Update or Cancel PR) [UC-15] | [p.571](../appendices/appendix-g.md) |
| `API-PR-003` | `MOD-07` | `POST` | `/api/v1/purchase-requisitions/{prId}/submit` | Gửi phê duyệt PR kèm giữ chỗ ngân sách (Submit PR) [UC-16] | [p.571](../appendices/appendix-g.md) |
| `API-PR-004` | `MOD-07` | `GET` | `/api/v1/purchase-requisitions` | Tra cứu danh sách, chi tiết và lịch sử PR (Get PRs & History) [UC-15] | [p.571](../appendices/appendix-g.md) |
| `API-PR-005` | `MOD-07` | `POST` | `/api/v1/purchase-requisitions/{prId}/allocations` | Phân tách PR sang nhiều RFQ hoặc PO (Allocate/Split PR) [UC-17] | [p.571](../appendices/appendix-g.md) |
| `API-PLAN-001` | `MOD-08` | `POST` | `/api/v1/purchase-plans` | Tạo và gom nhóm Kế hoạch mua sắm (Create Purchase Plan) [UC-18] | [p.571](../appendices/appendix-g.md) |
| `API-PLAN-002` | `MOD-08` | `POST` | `/api/v1/purchase-plans/{planId}/submit` | Cập nhật và gửi duyệt Kế hoạch mua sắm (Update & Submit Plan) [UC-18] | [p.571](../appendices/appendix-g.md) |
| `API-PLAN-003` | `MOD-08` | `GET` | `/api/v1/purchase-plans/{planId}` | Theo dõi tiến độ Kế hoạch mua sắm (Get Purchase Plan Progress) [UC-18] | [p.571](../appendices/appendix-g.md) |
| `API-APR-001` | `MOD-09` | `POST` | `/api/v1/approval-workflows` | Tạo và quản lý cấu hình Approval Workflow (Manage Workflows) [UC-19] | [p.571](../appendices/appendix-g.md) |
| `API-APR-002` | `MOD-09` | `POST` | `/api/v1/approval-workflows/{workflowId}/versions/{versionId}/publish` | Phát hành phiên bản Workflow mới (Publish Workflow Version) [UC-19] | [p.571](../appendices/appendix-g.md) |
| `API-APR-003` | `MOD-09` | `POST` | `/api/v1/approvals/{requestId}/actions` | Thực hiện quyết định phê duyệt/từ chối/chỉnh sửa (Decide Approval Step) [UC-20] | [p.571](../appendices/appendix-g.md) |
| `API-APR-004` | `MOD-09` | `POST` | `/api/v1/approvals/{requestId}/withdraw` | Thu hồi yêu cầu đang chờ duyệt (Withdraw Approval Request) [UC-20] | [p.571](../appendices/appendix-g.md) |
| `API-APR-005` | `MOD-09` | `POST` | `/api/v1/approval-delegations` | Thiết lập ủy quyền phê duyệt (Create Delegation) [UC-21] | [p.571](../appendices/appendix-g.md) |
| `API-APR-006` | `MOD-09` | `POST` | `/api/v1/approvals/{requestId}/reassign` | Thay thế người phê duyệt (Reassign Approval) [UC-21] | [p.571](../appendices/appendix-g.md) |
| `API-RFQ-001` | `MOD-10` | `POST` | `/api/v1/rfqs` | Tạo mới Yêu cầu báo giá (Create Draft RFQ) [UC-22] | [p.571](../appendices/appendix-g.md) |
| `API-RFQ-002` | `MOD-10` | `POST` | `/api/v1/rfqs/{rfqId}/publish` | Phát hành RFQ tới Nhà cung cấp (Publish RFQ) [UC-22] | [p.571](../appendices/appendix-g.md) |
| `API-RFQ-003` | `MOD-10` | `POST` | `/api/v1/rfqs/{rfqId}/extend` | Gia hạn hoặc sửa đổi phụ lục RFQ (Extend / Revise RFQ) [UC-23] | [p.572](../appendices/appendix-g.md) |
| `API-RFQ-004` | `MOD-10` | `POST` | `/api/v1/rfqs/{rfqId}/close` | Đóng hoặc hủy RFQ (Close or Cancel RFQ) [UC-23] | [p.572](../appendices/appendix-g.md) |
| `API-RFQ-005` | `MOD-10` | `POST` | `/api/v1/rfqs/{rfqId}/clarifications` | Quản lý hỏi đáp làm rõ RFQ (RFQ Clarifications) [UC-23] | [p.572](../appendices/appendix-g.md) |
| `API-QUO-001` | `MOD-11` | `POST` | `/api/v1/supplier-portal/rfqs/{rfqId}/quotations/draft` | Tạo hoặc sửa nháp Báo giá trên Supplier Portal (Save Draft Quotation) [UC-24] | [p.572](../appendices/appendix-g.md) |
| `API-QUO-002` | `MOD-11` | `POST` | `/api/v1/supplier-portal/quotations/{quotationId}/submit` | Gửi báo giá hoặc nộp phiên bản mới (Submit/Revise Quotation) [UC-24] | [p.572](../appendices/appendix-g.md) |
| `API-QUO-003` | `MOD-11` | `POST` | `/api/v1/supplier-portal/quotations/{quotationId}/withdraw` | Rút báo giá trước khi đánh giá (Withdraw Quotation) [UC-24] | [p.572](../appendices/appendix-g.md) |
| `API-QUO-004` | `MOD-11` | `GET` | `/api/v1/rfqs/{rfqId}/quotations` | Xem báo giá với ranh giới bảo mật (Get Quotations) [UC-24, UC-25] | [p.572](../appendices/appendix-g.md) |
| `API-EVAL-001` | `MOD-12` | `GET` | `/api/v1/rfqs/{rfqId}/evaluation-matrix` | Lấy ma trận so sánh báo giá (Get Evaluation Matrix) [UC-25] | [p.572](../appendices/appendix-g.md) |
| `API-EVAL-004` | `MOD-12` | `PUT` | `/api/v1/rfqs/{rfqId}/criteria` | Cấu hình tiêu chí đánh giá RFQ (Configure Evaluation Criteria) [UC-25] | [p.572](../appendices/appendix-g.md) |
| `API-EVAL-002` | `MOD-12` | `POST` | `/api/v1/rfqs/{rfqId}/evaluations` | Chấm điểm phiên bản báo giá (Score Quotation Version) [UC-25] | [p.572](../appendices/appendix-g.md) |
| `API-EVAL-003` | `MOD-12` | `POST` | `/api/v1/rfqs/{rfqId}/awards` | Đề xuất và phê duyệt lựa chọn NCC (Create & Submit Supplier Award) [UC-26] | [p.572](../appendices/appendix-g.md) |
| `API-PO-001` | `MOD-13` | `POST` | `/api/v1/purchase-orders` | Tạo PO từ Award / Hợp đồng / Mua trực tiếp (Create Purchase Order) [UC-27] | [p.572](../appendices/appendix-g.md) |
| `API-PO-002` | `MOD-13` | `POST` | `/api/v1/purchase-orders/{poId}/issue` | Phê duyệt và phát hành PO (Approve & Issue PO) [UC-27] | [p.572](../appendices/appendix-g.md) |
| `API-PO-003` | `MOD-13` | `POST` | `/api/v1/supplier-portal/purchase-orders/{poId}/acknowledge` | Nhà cung cấp xác nhận PO (Supplier Acknowledge PO) [UC-28] | [p.572](../appendices/appendix-g.md) |
| `API-PO-004` | `MOD-13` | `PUT` | `/api/v1/purchase-orders/{poId}/revisions` | Sửa đổi tạo phiên bản mới hoặc hủy PO (Revise or Cancel PO) [UC-28] | [p.572](../appendices/appendix-g.md) |
| `API-PO-005` | `MOD-13` | `GET` | `/api/v1/purchase-orders/{poId}` | Tra cứu PO và tiến độ giao hàng (Get PO & Fulfillment Progress) [UC-28] | [p.572](../appendices/appendix-g.md) |
| `API-CON-001` | `MOD-14` | `POST` | `/api/v1/contracts` | Tạo và trình duyệt Hợp đồng (Create & Submit Contract) [UC-29] | [p.572](../appendices/appendix-g.md) |
| `API-CON-002` | `MOD-14` | `POST` | `/api/v1/contracts/{contractId}/activate` | Kích hoạt Hợp đồng sau ký (Activate Signed Contract) [UC-29] | [p.572](../appendices/appendix-g.md) |
| `API-CON-003` | `MOD-14` | `POST` | `/api/v1/contracts/{contractId}/amendments` | Tạo phụ lục gia hạn/sửa đổi Hợp đồng (Amend or Renew Contract) [UC-29] | [p.572](../appendices/appendix-g.md) |
| `API-CON-004` | `MOD-14` | `POST` | `/api/v1/contracts/{contractId}/terminate` | Chấm dứt hợp đồng sớm (Terminate Contract) [UC-29] | [p.573](../appendices/appendix-g.md) |
| `API-CON-005` | `MOD-14` | `GET` | `/api/v1/contracts/expiring` | Danh sách hợp đồng sắp hết hạn (List Expiring Contracts) [UC-29] | [p.573](../appendices/appendix-g.md) |
| `API-GR-001` | `MOD-15` | `POST` | `/api/v1/goods-receipts` | Lập phiếu nhận hàng nhiều đợt (Create Goods Receipt) [UC-30] | [p.573](../appendices/appendix-g.md) |
| `API-GR-002` | `MOD-15` | `POST` | `/api/v1/goods-receipts/{grId}/quality-inspection` | Ghi nhận Kiểm tra chất lượng (Submit Quality Inspection) [UC-31] | [p.573](../appendices/appendix-g.md) |
| `API-GR-003` | `MOD-15` | `POST` | `/api/v1/goods-receipts/{grId}/confirm` | Xác nhận Phiếu nhận hàng (Confirm Goods Receipt) [UC-31] | [p.573](../appendices/appendix-g.md) |
| `API-GR-004` | `MOD-15` | `POST` | `/api/v1/purchase-returns` | Lập phiếu trả hàng cho NCC (Create Purchase Return) [UC-31] | [p.573](../appendices/appendix-g.md) |
| `API-INV-001` | `MOD-16` | `POST` | `/api/v1/invoices` | Tiếp nhận và tạo Hóa đơn nhà cung cấp (Submit Supplier Invoice) [UC-32] | [p.573](../appendices/appendix-g.md) |
| `API-INV-002` | `MOD-16` | `POST` | `/api/v1/invoices/extract-ocr` | Kích hoạt OCR trích xuất dữ liệu Hóa đơn (Trigger Invoice OCR Extraction) [UC-32] | [p.573](../appendices/appendix-g.md) |
| `API-INV-003` | `MOD-16` | `POST` | `/api/v1/invoices/{invoiceId}/three-way-match` | Thực hiện Đối chiếu ba bên (Run Three-way Matching) [UC-33] | [p.573](../appendices/appendix-g.md) |
| `API-INV-004` | `MOD-16` | `POST` | `/api/v1/invoices/{invoiceId}/resolve-discrepancy` | Xử lý sai lệch đối chiếu ba bên (Resolve Invoice Discrepancy) [UC-33] | [p.573](../appendices/appendix-g.md) |
| `API-INV-005` | `MOD-16` | `POST` | `/api/v1/invoices/{invoiceId}/submit-approval` | Phê duyệt hóa đơn chờ thanh toán (Approve Invoice for Payment) [UC-33] | [p.573](../appendices/appendix-g.md) |
| `API-PAY-001` | `MOD-17` | `POST` | `/api/v1/payment-requests` | Tạo Đề nghị thanh toán (Create Payment Request) [UC-34] | [p.573](../appendices/appendix-g.md) |
| `API-PAY-002` | `MOD-17` | `POST` | `/api/v1/payments` | Khởi tạo giao dịch thanh toán nhiều đợt/một phần (Execute Payment) [UC-34] | [p.573](../appendices/appendix-g.md) |
| `API-PAY-003` | `MOD-17` | `POST` | `/api/v1/payments/{paymentId}/confirm-settlement` | Xác nhận hoàn tất đối soát thanh toán thủ công (Confirm Payment Settlement) [UC-34] | [p.573](../appendices/appendix-g.md) |
| `API-PAY-004` | `MOD-17` | `POST` | `/api/v1/webhooks/payments/{providerCode}` | Tiếp nhận Webhook kết quả thanh toán (Payment Webhook Endpoint) [UC-35] | [p.573](../appendices/appendix-g.md) |
| `API-DOC-001` | `MOD-18` | `POST` | `/api/v1/documents` | Tải lên tài liệu mua sắm (Upload Document) [UC-36] | [p.573](../appendices/appendix-g.md) |
| `API-DOC-002` | `MOD-18` | `POST` | `/api/v1/documents/{documentId}/links` | Liên kết tài liệu với chứng từ nghiệp vụ (Link Document to Entity) [UC-36] | [p.573](../appendices/appendix-g.md) |
| `API-DOC-003` | `MOD-18` | `GET` | `/api/v1/documents/{documentId}/download-url` | Lấy liên kết tải xuống bảo mật và lịch sử truy cập (Get Pre-signed Download URL) [UC-36] | [p.573](../appendices/appendix-g.md) |
| `API-NOTI-001` | `MOD-19` | `GET` | `/api/v1/notifications` | Lấy danh sách thông báo và số lượng chưa đọc (List Notifications) [UC-37] | [p.574](../appendices/appendix-g.md) |
| `API-NOTI-002` | `MOD-19` | `PATCH` | `/api/v1/notifications/{notificationId}/read` | Đánh dấu đã đọc một thông báo (Mark Notification Read) [UC-37] | [p.574](../appendices/appendix-g.md) |
| `API-NOTI-004` | `MOD-19` | `POST` | `/api/v1/notifications/read-all` | Đánh dấu đã đọc tất cả thông báo (Mark All Notifications Read) [UC-37] | [p.574](../appendices/appendix-g.md) |
| `API-NOTI-003` | `MOD-19` | `PUT` | `/api/v1/notification-templates/{templateCode}` | Quản lý mẫu thông báo (Manage Notification Templates) [UC-37] | [p.574](../appendices/appendix-g.md) |
| `API-PERF-001` | `MOD-20` | `GET` | `/api/v1/buyer-suppliers/{buyerSupplierId}/performance` | Xem chỉ số KPI hiệu suất và cảnh báo rủi ro NCC (Get Supplier KPI & Risk) [UC-38] | [p.574](../appendices/appendix-g.md) |
| `API-PERF-002` | `MOD-20` | `POST` | `/api/v1/buyer-suppliers/{buyerSupplierId}/evaluations` | Chấm điểm đánh giá định kỳ Nhà cung cấp (Create Supplier Evaluation) [UC-38] | [p.574](../appendices/appendix-g.md) |
| `API-ANA-001` | `MOD-21` | `GET` | `/api/v1/analytics/dashboard` | Lấy dữ liệu Dashboard tổng quan theo vai trò (Get Role Dashboard) [UC-39] | [p.574](../appendices/appendix-g.md) |
| `API-ANA-002` | `MOD-21` | `GET` | `/api/v1/analytics/reports` | Xuất báo cáo phân tích chi tiêu (Generate & Export Analytics Report) [UC-39] | [p.574](../appendices/appendix-g.md) |
| `API-AI-001` | `MOD-22` | `POST` | `/api/v1/ai/chat` | Chat Trợ lý mua sắm AI (AI Assistant Natural Language Query) [UC-40] | [p.574](../appendices/appendix-g.md) |
| `API-AI-002` | `MOD-22` | `POST` | `/api/v1/ai/draft-assistant` | AI hỗ trợ soạn PR / RFQ nháp (AI Draft PR/RFQ Assistant) [UC-41] | [p.574](../appendices/appendix-g.md) |
| `API-AI-003` | `MOD-22` | `POST` | `/api/v1/ai/summarize` | AI tóm tắt PR hoặc Hợp đồng (AI Summarize PR /Contract) [UC-41] | [p.574](../appendices/appendix-g.md) |
| `API-AI-004` | `MOD-22` | `POST` | `/api/v1/ai/analyze` | AI phân tích báo giá, lịch sử giá, gợi ý NCC và bất thường (AI Procurement Insights) [UC-41] | [p.574](../appendices/appendix-g.md) |
| `API-AUD-001` | `MOD-23` | `GET` | `/api/v1/audit-logs` | Tra cứu Nhật ký kiểm toán (Query Audit Logs) [UC-42] | [p.574](../appendices/appendix-g.md) |
| `API-AUD-002` | `MOD-23` | `GET` | `/api/v1/admin/ai-usage` | Thống kê sử dụng AI và giám sát lỗi hệ thống (AI Usage & System Events) [UC-42] | [p.574](../appendices/appendix-g.md) |
| `API-AUD-003` | `MOD-23` | `POST` | `/api/v1/admin/integrations` | Quản lý cấu hình tích hợp và Webhook (Manage Integrations) [UC-42] | [p.574](../appendices/appendix-g.md) |

## 2. Internal Service APIs (13)

| Internal API ID | Provider | Consumer(s) | Method & Internal Path | Mục đích & Cơ chế Bảo mật | Trang PDF |
|---|---|---|---|---|---|
| `API-INT-001` | SVC-01 (Identity-Org) | SVC-02 (Supplier) | `POST /internal/v1/identities/supplier-users` | Tạo hoặc liên kết tài khoản đăng nhập phạm vi SUPPLIER_USER khi NCC tự đăng ký hoặc nhận lời mời; trả identity_user_id logic. (Signed Internal Token (SCOPE: INT_SUP_PROVISION) + Idempotency-Key) | [p.575](../appendices/appendix-g.md) |
| `API-INT-002` | SVC-01 (Identity-Org) | SVC-03, SVC-04, SVC-07, SVC-08 | `GET /internal/v1/tenants/{tenantId}/org-context` | Xác thực nhanh trạng thái Tenant, hạn mức gói Quota (users, storage, AI token), tồn tại Chi nhánh/Phòng ban/Danh sách trưởng phòng. (Signed Internal Token + Redis Cache fallback) | [p.575](../appendices/appendix-g.md) |
| `API-INT-003` | SVC-01 (Identity-Org) | GW-01 (API Gateway) | `GET /internal/v1/auth/state/{userId}` | Fallback tra cứu auth_version và trạng thái Tenant ACTIVE khi Redis bị cache miss. (Gateway Service Token) | [p.575](../appendices/appendix-g.md) |
| `API-INT-004` | SVC-02 (Supplier) | SVC-03 (Procurement), SVC-05 (Order) | `POST /internal/v1/buyer-suppliers/verify-eligibility` | Kiểm tra chắc chắn tại thời điểm hiện hành quan hệ BuyerSupplier đang APPROVED (ngay cả khi Kafka event trễ vài giây). (Signed Internal Token) | [p.575](../appendices/appendix-g.md) |
| `API-INT-005` | SVC-03 (Procurement) | SVC-05 (Order) | `POST /internal/v1/awards/allocate-for-po` | Phân bổ/khóa bi quan số lượng po_created_qty trên supplier_award_items hoặc purchase_requisition_items (direct purchase) cho PO. (Signed Internal Token + Idempotency-Key) | [p.575](../appendices/appendix-g.md) |
| `API-INT-006` | SVC-03 (Procurement) | SVC-11 (AI Service) | `GET /internal/v1/ai-tools/sourcing/search` | Công cụ AI Scoped Read-Only đọc PR/RFQ/Catalog/Báo giá được phép theo đúng tenant_id, user_id, department_id & data_scope. (Forwarded Signed User Context (NO privilege escalation)) | [p.575](../appendices/appendix-g.md) |
| `API-INT-007` | SVC-04 (Approval) | SVC-03, SVC-05, SVC-07 | `POST /internal/v1/approval-requests` | Khởi tạo chu trình phê duyệt cho PR, Plan, Award, PO, Contract, Invoice hoặc Payment Request theo phiên bản workflow hiệu lực. (Signed Internal Token + Idempotency-Key) | [p.575](../appendices/appendix-g.md) |
| `API-INT-008` | SVC-05 (Order) | SVC-06 (Warehouse), SVC-07 (Finance), SVC-11 (AI) | `GET /internal/v1/purchase-orders/{poId}/authoritative-snapshot` | Cung cấp thông số PO Revision mới nhất (ordered_qty, unit_price, trạng thái) để Verify tức thời trước khi chốt GR lớn hoặc giải quyết sai lệch 3-Way Match. (Signed Internal Token + User Context) | [p.575](../appendices/appendix-g.md) |
| `API-INT-009` | SVC-06 (Warehouse) | SVC-07 (Finance) | `GET /internal/v1/goods-receipts/by-po/{poId}/accepted-summary` | Verify trực tiếp số lượng đã QC accepted_qty theo từng po_item_id trước khi Finance phê duyệt giải ngân thanh toán. (Signed Internal Token) | [p.576](../appendices/appendix-g.md) |
| `API-INT-010` | SVC-07 (Finance) | SVC-03 (Procurement), SVC-05 (Order) | `POST /internal/v1/budgets/transactions` | Thực thi đồng bộ idempotent các lệnh RESERVE (khi nộp PR), COMMIT (khi phát hành PO), hoặc RELEASE (bù trừ/hủy). (Signed Internal Token + Idempotency-Key) | [p.576](../appendices/appendix-g.md) |
| `API-INT-011` | SVC-08 (Document) | SVC-11 (AI Service), SVC-02, SVC-03, SVC-05, SVC-07 | `POST /internal/v1/documents/{docId}/internal-access` | Kiểm tra DocumentLink + phạm vi người dùng và cấp Pre-signed Read URL ngắn hạn cho AI OCR hoặc xem chứng từ liên service. (Forwarded Signed User Context) | [p.576](../appendices/appendix-g.md) |
| `API-INT-012` | SVC-10 (Analytics) | SVC-11 (AI Service) | `GET /internal/v1/ai-tools/analytics/spend-summary` | Cung cấp số liệu chi tiêu & hiệu suất đã lọc sạch theo tenant_id + department_scope cho câu hỏi phân tích của Trợ lý AI. (Forwarded Signed User Context) | [p.576](../appendices/appendix-g.md) |
| `API-INT-013` | SVC-02 (Supplier) | SVC-11 (AI Service) | `GET /internal/v1/ai-tools/suppliers/profile` | Công cụ AI Scoped Read-Only đọc hồ sơ, năng lực và điểm hiệu suất BuyerSupplier trong phạm vi Tenant của người dùng (cấm lộ dữ liệu Buyer khác). (Forwarded Signed User Context (NO privilege escalation)) | [p.576](../appendices/appendix-g.md) |