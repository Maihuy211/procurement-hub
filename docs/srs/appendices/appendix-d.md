# Phụ lục D. Danh mục Quy tắc Nghiệp vụ (Business Rules Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `549` – `554`

---

<!-- pdf-page: 549 -->
#### [Trang 549 / 687]

# PHỤ LỤC D. DANH MỤC QUY TẮC NGHIỆP VỤ (BUSINESS RULE CATALOGUE)

**Bảng 635. Tổng hợp 32 Quy tắc nghiệp vụ (Business Rule Catalogue)**


| BR ID | Tên quy tắc nghiệp vụ (Rule Name) | Module | Nội dung quy định chi tiết | Đối tượng chịu ảnh hưởng |
| --- | --- | --- | --- | --- |
| BR-001 | Cách ly dữ liệu đa tổ chức tuyệt đối xuyên Microservices (Absolute Tenant Isolation) | MOD-01, MOD-02 | Mọi truy vấn và thao tác dữ liệu Buyer thuộc Tenant bắt buộc lấy tenant_id từ Signed Internal Context do GW-01 API Gateway cấp (từ JWT.tenant_id, luôn là nguồn chuẩn). Header X-Tenant-Id từ Client là tùy chọn; nếu Client gửi lên mà khác JWT.tenant_id -> chặn tức thì HTTP 403 (ERR-PLAT-001); GW-01 strip sạch header X-Tenant-Id thô trước khi chuyển xuống Microservice sở hữu DB riêng. | Tất cả Entity Tenant-Scoped trên 11 Services |
| BR-002 | Vô hiệu hóa phiên tức thì khi thay đổi quyền hoặc tạm ngừng Tenant | MOD-01, MOD-02 | Khi tài khoản bị khóa/đổi vai trò hoặc Tenant bị chuyển sang SUSPENDED, auth_version / cache trạng thái được cập nhật ngay trong Redis để từ chối mọi JWT cũ ở request kế tiếp. | User, SupplierAccount, Tenant, UserSession |
| BR-003 | Phân biệt vai trò xác thực Platform, Buyer và Supplier tại Identity Service | MOD-01, MOD-05 | Identity Service (SVC-01) quản lý thống nhất xác thực và phiên nhưng phân tách rạch ròi platform_users (Platform Admin — BẮT BUỘC MFA/TOTP với mfa_enabled = TRUE và mfa_verified = true trong JWT) với users.account_scope (BUYER_USER gắn tenant_id vs SUPPLIER_USER gắn supplier_id logic tới SupplierMember). | PlatformUser, User, SupplierMember, UserSession |
| BR-004 | Kiểm soát hạn mức gói dịch vụ SaaS (Subscription Quota Enforcement) | MOD-02 | Không cho phép tạo thêm người dùng, tải vượt dung lượng MinIO hoặc vượt hạn mức token AI tháng nếu Tenant đã chạm giới hạn của gói SubscriptionPlan hiệu lực. | TenantSubscription, User, Document, AIModelUsage |

---

<!-- pdf-page: 550 -->
#### [Trang 550 / 687]


| BR ID | Tên quy tắc nghiệp vụ (Rule Name) | Module | Nội dung quy định chi tiết | Đối tượng chịu ảnh hưởng |
| --- | --- | --- | --- | --- |
| BR-005 | Khả năng hiển thị nhân sự phòng ban theo phạm vi quyền | MOD-03 | Requester chỉ xem PR/dữ liệu do mình tạo; Department Manager xem phạm vi phòng ban mình quản lý; Procurement/Finance/Co mpany Admin xem theo Tenant Scope. | Department, Employee, PurchaseRequisition |
| BR-006 | Kiểm tra ngân sách khả dụng trước cam kết chi | MOD-04, MOD-07, MOD-13 | Công thức ngân sách khả dụng: available = allocated - (reserved + committed + consumed). Mọi PR gửi duyệt hoặc PO phát hành phải kiểm tra available >= amount (trừ chế độ WARN_ONLY hoặc OVERRIDE_WITH_APPROVAL được cấu hình rõ). | Budget, BudgetTransaction, PurchaseRequisition, PurchaseOrder |
| BR-007 | Chống vượt ngân sách khi nhiều giao dịch đồng thời | MOD-04 | Thao tác giữ chỗ (RESERVE) và cam kết (COMMIT) ngân sách phải dùng khóa bi quan (SELECT ... FOR UPDATE) trên bản ghi budgets trong transaction ngắn để tuần tự hóa kiểm tra số dư. | Budget, BudgetTransaction |
| BR-008 | Giải phóng ngân sách khi PR/PO bị từ chối hoặc hủy | MOD-04, MOD-07, MOD-13 | Khi PR đang chờ duyệt bị Reject/Withdraw/Cancel hoặc PO bị hủy/đóng phần dư, hệ thống tự động tạo bút toán RELEASE_RESERVE hoặc RELEASE_COMMIT trả lại hạn mức khả dụng. | Budget, BudgetTransaction, PurchaseRequisition, PurchaseOrder |
| BR-009 | Tách biệt hồ sơ định danh chung Supplier và quan hệ BuyerSupplier | MOD-05 | Thông tin pháp nhân chung nằm ở suppliers; trạng thái phê duyệt/tạm ngừng/chặn và điều khoản giao dịch với từng Buyer nằm độc lập ở buyer_suppliers và không ảnh hưởng giữa các Buyer. | Supplier, BuyerSupplier |
| BR-010 | Chống trùng lặp Supplier khi nhận lời mời | MOD-05 | Nhà cung cấp nhận lời mời có thể đăng nhập bằng tài khoản Supplier hiện hữu hoặc đăng ký mới; hệ thống kiểm tra (country_code, tax_code) để liên kết vào đúng hồ sơ Supplier tránh tạo trùng. | Supplier, SupplierInvitation, BuyerSupplier |

---

<!-- pdf-page: 551 -->
#### [Trang 551 / 687]


| BR ID | Tên quy tắc nghiệp vụ (Rule Name) | Module | Nội dung quy định chi tiết | Đối tượng chịu ảnh hưởng |
| --- | --- | --- | --- | --- |
| BR-011 | Điều kiện tham gia RFQ và PO của Supplier | MOD-05, MOD-10, MOD-13 | Chỉ những nhà cung cấp có quan hệ BuyerSupplier.relation ship_status == APPROVED tại Buyer Tenant tương ứng mới được mời vào RFQ chính thức, cấp quyền tạo PO hoặc ký hợp đồng. | BuyerSupplier, RFQSupplier, PurchaseOrder, Contract |
| BR-012 | Bảo mật thông tin cạnh tranh giữa các nhà cung cấp | MOD-05, MOD-10, MOD-11 | Supplier tuyệt đối chỉ xem được RFQ mình được mời và Quotation do chính mình nộp; bị cấm tuyệt đối xem báo giá của đối thủ, danh sách đối thủ tham gia RFQ hoặc chứng từ của Buyer khác. | RFQ, RFQSupplier, Quotation, PurchaseOrder, Contract, SupplierInvoice |
| BR-013 | Phân biệt danh mục dùng chung và danh mục nội bộ Tenant | MOD-06 | CatalogItem có tenant_id IS NULL dùng chung chỉ được sửa bởi Platform Admin; Buyer chỉ được tạo/sửa CatalogItem có tenant_id thuộc tổ chức mình. | CatalogCategory, CatalogItem, ProductUnit |
| BR-014 | Yêu cầu mua hàng linh hoạt và phân tách PR | MOD-07, MOD-10, MOD-13 | Một PR phải có tối thiểu 1 mặt hàng; sau khi APPROVED, một PR có thể được tách thành nhiều RFQ hoặc nhiều PO (theo quy tắc sum(sourced_qty) <= requested_qty). | PurchaseRequisition, PurchaseRequisitionItem, RFQItem, PurchaseOrderItem |
| BR-015 | Hỗ trợ các loại hình mua sắm ngoài luồng RFQ chuẩn | MOD-07, MOD-13 | Hệ thống hỗ trợ mua sắm qua RFQ (STANDARD_RFQ), mua sắm trực tiếp (DIRECT_PURCHASE) và mua sắm khẩn cấp (EMERGENCY), nhưng mua trực tiếp/khẩn cấp bắt buộc nhập lý do và tuân thủ phê duyệt theo ngưỡng cấu hình. | PurchaseRequisition, PurchaseOrder, ApprovalRule |
| BR-016 | Bất biến chứng từ trong khi chờ phê duyệt | MOD-07, MOD-09 | Khi đối tượng đang ở trạng thái PENDING_APPROVAL, không cho phép sửa nội dung thương mại/mặt hàng nếu chưa thu hồi (Withdraw) hoặc chưa bị yêu cầu chỉnh sửa (Request Revision). | PurchaseRequisition, ApprovalRequest, PurchaseOrder, Contract |
| BR-017 | Đóng băng phiên bản quy trình phê duyệt khi phát sinh yêu cầu duyệt | MOD-09 | Mỗi ApprovalRequest khóa chặt workflow_version_id tại thời điểm gửi duyệt; mọi chỉnh sửa Workflow sau đó tạo phiên bản mới và không làm hỏng hồ sơ đang chạy. | ApprovalWorkflow, ApprovalWorkflowVersion , ApprovalRequest |

---

<!-- pdf-page: 552 -->
#### [Trang 552 / 687]


| BR ID | Tên quy tắc nghiệp vụ (Rule Name) | Module | Nội dung quy định chi tiết | Đối tượng chịu ảnh hưởng |
| --- | --- | --- | --- | --- |
| BR-018 | Chống tự phê duyệt trái phép (Anti Self-Approval) | MOD-09 | Theo mặc định bắt buộc (allow_self_approval = FALSE), người tạo/gửi chứng từ (submitter_id) không được phép tự phê duyệt yêu cầu của chính mình, kể cả thông qua cơ chế ủy quyền. | ApprovalStep, ApprovalAssignee, ApprovalDelegation |
| BR-019 | Kiểm soát ủy quyền phê duyệt hợp lệ | MOD-09 | Ủy quyền (ApprovalDelegation) phải có thời hạn hiệu lực rõ ràng (start_at < end_at), không cho phép tự ủy quyền cho chính mình hoặc tạo chuỗi ủy quyền vòng. | ApprovalDelegation, ApprovalAssignee |
| BR-020 | Quản lý thời hạn và phiên bản RFQ | MOD-10 | Thời hạn nộp báo giá (submission_deadline) khi phát hành/gia hạn phải lớn hơn thời điểm hiện tại; mọi chỉnh sửa phụ lục hoặc gia hạn sau khi PUBLISHED phải sinh RFQVersion mới và thông báo tới toàn bộ NCC được mời. | RFQ, RFQVersion, RFQSupplier |
| BR-021 | Quản lý báo giá nhiều phiên bản và khóa sau hạn đóng thầu | MOD-11 | Supplier chỉ được nộp/cập nhật/rút báo giá khi RFQ ở trạng thái PUBLISHED hoặc EXTENDED và server_now <= submission_deadline; mỗi lần gửi tạo QuotationVersion mới giữ nguyên lịch sử phiên bản cũ. | Quotation, QuotationVersion, RFQ |
| BR-022 | Đánh giá báo giá theo trọng số và cho phép chia khối lượng nhiều NCC (Split Award) | MOD-12 | Tổng trọng số tiêu chí trên một RFQ phải bằng 100%; kết quả trao thầu (SupplierAward) có thể phân bổ một phần khối lượng của một dòng hàng cho nhiều nhà cung cấp (sum(awarded_qty) <= rfq_item.requested_qty) và bắt buộc ghi lý do lựa chọn. | EvaluationCriteria, QuotationEvaluation, SupplierAward, SupplierAwardItem |
| BR-023 | Hợp đồng có trước PO và kiểm soát giá trị trần hợp đồng | MOD-13, MOD-14 | PO có thể tạo gắn với Hợp đồng khung đã ACTIVE; tổng giá trị các PO gắn với Hợp đồng không được vượt quá max_value_amount và ngày tạo PO phải nằm trong hiệu lực [start_date, end_date] của Hợp đồng. | Contract, PurchaseOrder |

---

<!-- pdf-page: 553 -->
#### [Trang 553 / 687]


| BR ID | Tên quy tắc nghiệp vụ (Rule Name) | Module | Nội dung quy định chi tiết | Đối tượng chịu ảnh hưởng |
| --- | --- | --- | --- | --- |
| BR-024 | Theo dõi phiên bản và xác nhận PO | MOD-13 | Mỗi lần sửa đổi PO đã phát hành phải tạo PurchaseOrderRevision tăng dần và yêu cầu Supplier xác nhận lại đúng current_revision_number; không cho sửa hoặc hủy PO đã phát sinh Goods Receipt/Invoice hiệu lực. | PurchaseOrder, PurchaseOrderRevision |
| BR-025 | Giao nhận hàng nhiều đợt và chống nhận vượt số lượng đặt | MOD-15 | Một PO có thể nhận hàng qua nhiều phiếu GoodsReceipt; tổng received_pending_qc_qty + accepted_qty không vượt quá ordered_qty (hoặc dung sai cấu hình nếu có). | PurchaseOrderItem, GoodsReceipt, GoodsReceiptItem |
| BR-026 | Tách bạch số lượng đạt chuẩn QC và trả hàng lỗi | MOD-15 | Chỉ số lượng accepted_qty sau bước kiểm tra chất lượng (QualityInspection) mới được tính là hợp lệ để đối chiếu thanh toán; số lượng rejected_qty được phép tạo phiếu trả hàng (PurchaseReturn) tối đa bằng rejected_qty. | QualityInspection, GoodsReceiptItem, PurchaseReturn |
| BR-027 | Chống trùng hóa đơn và bắt buộc đối chiếu ba bên (Three-way Matching) | MOD-16 | Ràng buộc duy nhất (tenant_id, supplier_id, invoice_number) chống nhập hóa đơn trùng; hóa đơn phải đối chiếu ba bên giữa PO Item, GR Accepted Qty và Invoice Item; mọi sai lệch vượt dung sai phải đưa vào trạng thái DISCREPANCY_HOLD để giải trình/xử lý trước khi duyệt chi. | SupplierInvoice, InvoiceItem, InvoiceMatching |
| BR-028 | Thanh toán từng đợt, phân bổ nhiều hóa đơn và chống thanh toán trùng | MOD-17 | Một hóa đơn đã duyệt có thể thanh toán một phần hoặc nhiều đợt miễn paid_amount + allocated_pending_amount <= total_amount; mọi lệnh tạo Payment bắt buộc có Idempotency-Key duy nhất và khóa bi quan trên hóa đơn. | PaymentRequest, Payment, PaymentAllocation, SupplierInvoice |
| BR-029 | Khử trùng và chống đảo thứ tự Webhook thanh toán/tích hợp | MOD-17, MOD-23 | Mọi Webhook đến phải xác thực chữ ký HMAC-SHA256, lưu UNIQUE(provider_code, external_event_id) trong webhook_events để bỏ qua bản tin lặp và kiểm tra event_timestamp /trạng thái đích không cho sự kiện trễ ghi đè lùi trạng thái đã chốt. | Integration, WebhookEvent, Payment |

---

<!-- pdf-page: 554 -->
#### [Trang 554 / 687]


| BR ID | Tên quy tắc nghiệp vụ (Rule Name) | Module | Nội dung quy định chi tiết | Đối tượng chịu ảnh hưởng |
| --- | --- | --- | --- | --- |
| BR-030 | Kiểm soát an toàn tệp tin tài liệu mua sắm | MOD-18 | Tài liệu tải lên phải kiểm tra phần mở rộng, MIME thực tế (magic bytes), giới hạn dung lượng và trạng thái quét an toàn trước khi cho phép tải xuống qua pre-signed URL ngắn hạn. | Document, DocumentVersion, DocumentAccessLog |
| BR-031 | Giới hạn quyền hạn Trợ lý AI và nguyên tắc Con người quyết định (Human-in-the-Loop) | MOD-22 | AI Service chỉ được truy xuất dữ liệu thông qua API/Tool áp đặt đúng tenant_id và permissions của người dùng gọi; AI tuyệt đối không được tự phê duyệt, phát hành PO, ký hợp đồng hay thực hiện thanh toán. | AIConversation, AIMessage, AIAnalysis, AIModelUsage |
| BR-032 | Bất biến Nhật ký kiểm toán đa dịch vụ (Distributed Immutable Audit Trail) | MOD-23 | Mọi Microservice ghi nhận sự kiện kiểm toán cục bộ kèm Outbox rồi phát qua Kafka ph.audit.events về SVC-01; tài khoản ứng dụng chỉ được INSERT và SELECT bảng phân vùng audit_logs kèm correlation_id. | AuditLog, OutboxEvent |

---
