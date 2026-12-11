# Phụ lục F. Danh mục Thực thể (Entity Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `559` – `568`

---

<!-- pdf-page: 559 -->
#### [Trang 559 / 687]

# PHỤ LỤC F. DANH MỤC THỰC THỂ (ENTITY CATALOGUE)

**Bảng 637. Tổng hợp 96 Thực thể dữ liệu theo Microservice (Entity Catalogue)**


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-001 | PlatformUser | platform_users | SVC-01 (db_identity_org) | Platform | Quản lý tài khoản Quản trị viên nền tảng (Platform Admin) tách biệt hoàn toàn khỏi người dùng doanh nghiệp Tenant. |
| ENT-002 | SubscriptionPlan | subscription_plans | SVC-01 (db_identity_org) | Platform | Định nghĩa các gói thuê bao SaaS và giới hạn tài nguyên (users, storage, AI tokens, active suppliers). |
| ENT-003 | Tenant | tenants | SVC-01 (db_identity_org) | Platform Root Entity | Đại diện cho một Tổ chức mua hàng thuê bao trên nền tảng SaaS; khóa gốc để cách ly toàn bộ dữ liệu nghiệp vụ. |
| ENT-004 | TenantSubscription | tenant_subscriptions | SVC-01 (db_identity_org) | Tenant-Scoped | Quản lý chu kỳ thuê bao, gia hạn gói dịch vụ và hạn mức áp dụng hiện thời cho mỗi Tenant. |
| ENT-005 | PlatformSetting | platform_settings | SVC-01 (db_identity_org) | Platform | Lưu cấu hình toàn cục của nền tảng (chính sách mật khẩu, kích thước tệp tối đa, cấu hình LLM mặc định). |
| ENT-006 | User | users | SVC-01 (db_identity_org) | Scoped Auth Account | Tài khoản đăng nhập thống nhất do Identity Service sở hữu cho cả Buyer User (gắn tenant_id) và Supplier Portal User (gắn supplier_id logic), bảo đảm một cổng cấp JWT và một cơ chế khóa/thu hồi duy nhất. |
| ENT-007 | UserSession | user_sessions | SVC-01 (db_identity_org) | Identity Service Owned | Quản lý Refresh Token Rotation theo thiết bị với khóa ngoại SQL chặt chẽ về bảng users hoặc platform_users (loại bỏ tham chiếu đa hình không kiểm chứng). |
| ENT-008 | Role | roles | SVC-01 (db_identity_org) | Tenant-Scoped | Định nghĩa vai trò RBAC trong từng Tenant (bao gồm vai trò mẫu chuẩn và vai trò tùy chỉnh). |
| ENT-009 | Permission | permissions | SVC-01 (db_identity_org) | Platform | Danh mục quyền nguyên tử cấp hệ thống (PERM-*) ánh xạ trực tiếp vào kiểm tra @PreAuthorize ở Backend. |

---

<!-- pdf-page: 560 -->
#### [Trang 560 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-010 | UserRole | user_roles | SVC-01 (db_identity_org) | Tenant-Scoped | Bảng nối gán vai trò cho User kèm phạm vi phòng ban tùy chọn. |
| ENT-011 | RolePermission | role_permissions | SVC-01 (db_identity_org) | Tenant-Scoped | Bảng nối xác định tập Permission được cấp cho từng Role của Tenant. |
| ENT-012 | Company | companies | SVC-01 (db_identity_org) | Tenant-Scoped | Hồ sơ pháp nhân doanh nghiệp mua hàng tương ứng với một Tenant (mã số thuế, tiền tệ mặc định, địa chỉ trụ sở). |
| ENT-013 | CompanyBranch | company_branches | SVC-01 (db_identity_org) | Tenant-Scoped | Quản lý chi nhánh, văn phòng hoặc điểm nhận hàng (kho) phục vụ địa chỉ giao hàng trên PR/PO và Goods Receipt. |
| ENT-014 | Department | departments | SVC-01 (db_identity_org) | Tenant-Scoped | Cơ cấu phòng ban phân cấp dạng cây phục vụ phân quyền phạm vi phòng ban, phê duyệt cấp phòng và ngân sách. |
| ENT-015 | Employee | employees | SVC-01 (db_identity_org) | Tenant-Scoped | Hồ sơ nhân viên trong phạm vi phục vụ mua sắm (gắn phòng ban, chức danh, quản lý trực tiếp và tài khoản User). |
| ENT-016 | BudgetPeriod | budget_periods | SVC-07 (db_finance) | Tenant-Scoped | Quản lý các kỳ ngân sách (theo năm, quý hoặc tháng) và trạng thái đóng/mở kỳ. |
| ENT-017 | Budget | budgets | SVC-07 (db_finance) | Tenant-Scoped | Theo dõi hạn mức ngân sách theo kỳ, phòng ban và/hoặc danh mục; khóa bi quan khi phát sinh giữ chỗ/cam kết. |
| ENT-018 | BudgetAllocation | budget_allocations | SVC-07 (db_finance) | Tenant-Scoped | Ghi nhận lịch sử cấp mới, bổ sung hoặc điều chuyển ngân sách giữa các phòng ban/danh mục. |
| ENT-019 | BudgetTransaction | budget_transactions | SVC-07 (db_finance) | Tenant-Scoped | Sổ cái bất biến ghi nhận mọi giao dịch RESERVE, COMMIT, RELEASE, CONSUME gắn chứng từ PR/PO/Payment. |
| ENT-020 | Supplier | suppliers | SVC-02 (db_supplier) | Supplier Global Identity | Hồ sơ định danh pháp nhân chung của Nhà cung cấp (tách khỏi dữ liệu giao dịch và trạng thái riêng của từng Buyer). |

---

<!-- pdf-page: 561 -->
#### [Trang 561 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-021 | SupplierMember | supplier_members | SVC-02 (db_supplier) | Supplier-Owned | Hồ sơ thành viên doanh nghiệp của Nhà cung cấp trên Supplier Portal; tách biệt chức năng đăng nhập/mật khẩu về Identity Service (SVC-01) và chỉ giữ khóa định danh logic identity_user_id. |
| ENT-022 | SupplierContact | supplier_contacts | SVC-02 (db_supplier) | Supplier-Owned | Lưu danh sách đầu mối kinh doanh, kỹ thuật và kế toán của nhà cung cấp (tối ưu Index cho email và phone). |
| ENT-023 | SupplierAddress | supplier_addresses | SVC-02 (db_supplier) | Supplier-Owned | Lưu trụ sở chính, kho xuất hàng và địa chỉ thanh toán của nhà cung cấp. |
| ENT-024 | SupplierDocument | supplier_documents | SVC-02 (db_supplier) | Supplier-Owned | Quản lý giấy phép kinh doanh, chứng chỉ ISO/chất lượng và hồ sơ năng lực gắn với tệp trong bảng documents. |
| ENT-025 | SupplierVerification | supplier_verifications | SVC-02 (db_supplier) | Platform or Buyer-Scoped | Lưu lịch sử thẩm định hồ sơ pháp lý và phê duyệt xác minh nhà cung cấp (KYB). |
| ENT-026 | BuyerSupplier | buyer_suppliers | SVC-02 (db_supplier) | Tenant-Scoped | Thực thể then chốt quản lý quan hệ độc lập giữa từng Buyer Tenant với Supplier (trạng thái APPROVED/SUSPENDED riêng biệt không ảnh hưởng Buyer khác). |
| ENT-027 | SupplierInvitation | supplier_invitations | SVC-02 (db_supplier) | Tenant-Scoped | Quản lý lời mời tham gia có mã định danh duy nhất, thời hạn sử dụng và phạm vi truy cập cho Supplier bên ngoài. |
| ENT-028 | SupplierCategory | supplier_categories | SVC-02 (db_supplier) | Supplier-Owned | Ánh xạ các ngành hàng sản phẩm/dịch vụ mà Supplier có năng lực cung ứng. |
| ENT-029 | SupplierEvaluation | supplier_evaluations | SVC-02 (db_supplier) | Tenant-Scoped | Lưu kết quả đánh giá định kỳ hiệu suất nhà cung cấp theo từng Buyer. |
| ENT-030 | SupplierPerformanceRecord | supplier_performance_records | SVC-02 (db_supplier) | Tenant-Scoped | Ghi nhận chỉ số vận hành thực tế theo từng sự kiện PO/GR/QC/Tranh chấp phục vụ tính KPI và cảnh báo rủi ro. |

---

<!-- pdf-page: 562 -->
#### [Trang 562 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-031 | CatalogCategory | catalog_categories | SVC-03 (db_procurement) | Shared | Hợp nhất danh mục sản phẩm và dịch vụ phân cấp (GOODS/SERVICE) hỗ trợ cả danh mục dùng chung nền tảng và danh mục nội bộ Tenant. |
| ENT-032 | ProductUnit | product_units | SVC-03 (db_procurement) | Shared | Đơn vị tính chuẩn (Cái, Hộp, Kg, Tháng, Gói dịch vụ) dùng chung hoặc tùy chỉnh theo Tenant. |
| ENT-033 | CatalogItem | catalog_items | SVC-03 (db_procurement) | Shared | Hợp nhất sản phẩm (Product) và dịch vụ (Service) thành một thực thể thống nhất có trường item_type và scope, tránh trùng cấu trúc bảng. |
| ENT-034 | ItemAttributeValue | item_attribute_values | SVC-03 (db_procurement) | Kế thừa từ CatalogItem | Lưu cặp mã thuộc tính chuẩn hóa - giá trị kỹ thuật và liên kết ID đơn vị đo (tránh lưu chuỗi chữ tự do) cho từng CatalogItem. |
| ENT-035 | SupplierCatalogItem | supplier_catalog_items | SVC-03 (db_procurement) | Supplier or Buyer-Scoped | Liên kết Supplier (và BuyerSupplier tùy chọn) với sản phẩm/dịch vụ cung ứng kèm giá tham chiếu và lead time. |
| ENT-036 | PurchasePlan | purchase_plans | SVC-03 (db_procurement) | Tenant-Scoped | Kế hoạch mua sắm gom nhóm nhiều nhu cầu mua hàng theo kỳ, dự toán ngân sách và lịch tìm nguồn cung. |
| ENT-037 | PurchasePlanItem | purchase_plan_items | SVC-03 (db_procurement) | Tenant-Scoped | Liên kết dòng kế hoạch mua sắm với dòng PR gốc và danh mục hàng hóa để tổng hợp nhu cầu. |
| ENT-038 | PurchaseRequisition | purchase_requisitions | SVC-03 (db_procurement) | Tenant-Scoped | Chứng từ Yêu cầu mua hàng (PR) từ phòng ban, hỗ trợ mua sắm qua RFQ, mua trực tiếp và mua khẩn cấp. |
| ENT-039 | PurchaseRequisitionItem | purchase_requisition_items | SVC-03 (db_procurement) | Tenant-Scoped | Dòng hàng hóa/dịch vụ của PR; lưu sourced_qty cho phép tách một PR thành nhiều RFQ hoặc nhiều PO độc lập. |
| ENT-040 | ApprovalWorkflow | approval_workflows | SVC-04 (db_approval) | Tenant-Scoped | Định nghĩa quy trình phê duyệt theo đối tượng nghiệp vụ (PR, PurchasePlan, Award, PO, Contract, Invoice, Payment). |

---

<!-- pdf-page: 563 -->
#### [Trang 563 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-041 | ApprovalWorkflowVersion | approval_workflow_versions | SVC-04 (db_approval) | Tenant-Scoped | Đóng băng cấu trúc bước và điều kiện rẽ nhánh theo phiên bản để các hồ sơ đang duyệt không bị xáo trộn khi Admin sửa cấu hình. |
| ENT-042 | ApprovalStep | approval_steps | SVC-04 (db_approval) | Tenant-Scoped | Cấu hình từng bước duyệt (tuần tự theo step_order, hỗ trợ nhiều người cùng cấp với chế độ ALL hoặc ANY_ONE). |
| ENT-043 | ApprovalRule | approval_rules | SVC-04 (db_approval) | Tenant-Scoped | Định nghĩa điều kiện động (ngưỡng giá trị, phòng ban, loại mua sắm khẩn cấp/trực tiếp) để áp dụng bước hoặc phiên bản workflow. |
| ENT-044 | ApprovalRequest | approval_requests | SVC-04 (db_approval) | Tenant-Scoped | Phiên chạy thực tế của một quy trình phê duyệt gắn với chứng từ mục tiêu (PR, PO, Award, Contract, Invoice, Payment). |
| ENT-045 | ApprovalAssignee | approval_assignees | SVC-04 (db_approval) | Tenant-Scoped | Ghi nhận từng cá nhân cụ thể (kể cả người nhận ủy quyền/thay thế) được giao xử lý ở mỗi bước của ApprovalRequest. |
| ENT-046 | ApprovalAction | approval_actions | SVC-04 (db_approval) | Tenant-Scoped | Lưu lịch sử bất biến mọi quyết định phê duyệt, từ chối, yêu cầu chỉnh sửa, thu hồi hoặc thay thế người duyệt. |
| ENT-047 | ApprovalDelegation | approval_delegations | SVC-04 (db_approval) | Tenant-Scoped | Quản lý ủy quyền phê duyệt có thời hạn (khi quản lý đi công tác/nghỉ phép), bảo đảm không tạo chuỗi ủy quyền vòng hoặc tự duyệt. |
| ENT-048 | RFQ | rfqs | SVC-03 (db_procurement) | Tenant-Scoped | Yêu cầu báo giá gửi cho một hoặc nhiều nhà cung cấp hợp lệ; hỗ trợ gia hạn, làm rõ, đa phiên bản và đóng thầu. |
| ENT-049 | RFQVersion | rfq_versions | SVC-03 (db_procurement) | Tenant-Scoped | Lưu chụp bất biến nội dung và thời hạn RFQ ở mỗi lần phát hành hoặc gia hạn/phát hành phụ lục. |
| ENT-050 | RFQItem | rfq_items | SVC-03 (db_procurement) | Tenant-Scoped | Mặt hàng mời báo giá trong RFQ; liên kết về từng dòng PR gốc để bảo đảm khả năng tách 1 PR thành nhiều RFQ. |

---

<!-- pdf-page: 564 -->
#### [Trang 564 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-051 | RFQSupplier | rfq_suppliers | SVC-03 (db_procurement) | Tenant-Scoped | Danh sách nhà cung cấp được mời vào RFQ (phải có BuyerSupplier APPROVED); dùng kiểm tra quyền xem RFQ và nộp báo giá. |
| ENT-052 | RFQClarification | rfq_clarifications | SVC-03 (db_procurement) | Tenant-Scoped | Quản lý câu hỏi làm rõ yêu cầu của Supplier và trả lời công khai/riêng tư của Buyer trong thời hạn RFQ. |
| ENT-053 | Quotation | quotations | SVC-03 (db_procurement) | Tenant-Scoped + Supplier-Isolated | Hồ sơ báo giá chính của một Supplier cho một RFQ; cách ly tuyệt đối khỏi các Supplier cạnh tranh khác. |
| ENT-054 | QuotationVersion | quotation_versions | SVC-03 (db_procurement) | Tenant-Scoped + Supplier-Isolated | Phiên bản cụ thể bất biến của báo giá tại thời điểm nộp; chấm điểm đánh giá luôn gắn chặt vào quotation_version_id. |
| ENT-055 | QuotationItem | quotation_items | SVC-03 (db_procurement) | Tenant-Scoped + Supplier-Isolated | Chi tiết đơn giá, thuế, chiết khấu, số lượng có thể đáp ứng và thời gian giao hàng của từng dòng RFQ trong một phiên bản báo giá. |
| ENT-056 | EvaluationCriteria | evaluation_criteria | SVC-03 (db_procurement) | Tenant-Scoped | Bộ tiêu chí chấm điểm báo giá theo trọng số (Giá, Chất lượng, Thời gian giao hàng, Điều kiện thanh toán, Hiệu suất lịch sử). |
| ENT-057 | QuotationEvaluation | quotation_evaluations | SVC-03 (db_procurement) | Tenant-Scoped | Lưu bảng chấm điểm chi tiết của cán bộ đánh giá cho từng phiên bản báo giá theo tiêu chí. |
| ENT-058 | SupplierAward | supplier_awards | SVC-03 (db_procurement) | Tenant-Scoped | Quyết định lựa chọn nhà cung cấp cho RFQ (hỗ trợ trao 1 nhà cung cấp hoặc phân bổ nhiều nhà cung cấp) kèm phê duyệt. |
| ENT-059 | SupplierAwardItem | supplier_award_items | SVC-03 (db_procurement) | Tenant-Scoped | Chi tiết phân bổ khối lượng trúng thầu cho từng Supplier theo từng dòng RFQ (hỗ trợ Split Award giữa nhiều NCC). |
| ENT-060 | Contract | contracts | SVC-05 (db_order) | Tenant-Scoped + Supplier-Visible | Quản lý hợp đồng mua sắm (hợp đồng khung có trước PO hoặc hợp đồng gắn PO), giá trị trần, thời hạn, điều khoản, gia hạn và chấm dứt. |

---

<!-- pdf-page: 565 -->
#### [Trang 565 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-061 | ContractVersion | contract_versions | SVC-05 (db_order) | Tenant-Scoped | Lưu lịch sử phiên bản điều khoản, gia hạn thời gian hoặc tăng giảm giá trị trần hợp đồng (tài liệu đính kèm liên kết qua document_links). |
| ENT-062 | PurchaseOrder | purchase_orders | SVC-05 (db_order) | Tenant-Scoped + Supplier-Visible | Đơn đặt hàng chính thức sinh từ SupplierAward, hợp đồng khung hoặc mua sắm trực tiếp/khẩn cấp hợp lệ. |
| ENT-063 | PurchaseOrderItem | purchase_order_items | SVC-05 (db_order) | Tenant-Scoped + Supplier-Visible | Dòng hàng hóa trên PO; lưu lũy kế received_pending_qc_qty, accepted_qty, rejected_qty, invoiced_qty phục vụ kiểm soát giao nhận nhiều đợt và đối chiếu 3 bên. |
| ENT-064 | PurchaseOrderRevision | purchase_order_revisions | SVC-05 (db_order) | Tenant-Scoped | Lưu bản chụp bất biến từng phiên bản PO phát hành/sửa đổi để truy vết và đối chiếu xác nhận của Supplier. |
| ENT-065 | GoodsReceipt | goods_receipts | SVC-06 (db_warehouse) | Tenant-Scoped + Supplier-Visible | Phiếu nhận hàng xác nhận từng đợt giao hàng thực tế tại kho/chi nhánh cho một PO. |
| ENT-066 | GoodsReceiptItem | goods_receipt_items | SVC-06 (db_warehouse) | Tenant-Scoped | Số lượng nhận thực tế, đạt chuẩn và bị từ chối trên từng dòng PO trong một đợt giao hàng. |
| ENT-067 | QualityInspection | quality_inspections | SVC-06 (db_warehouse) | Tenant-Scoped | Biên bản kiểm tra chất lượng (QC) hàng hóa tiếp nhận từ Goods Receipt. |
| ENT-068 | QualityInspectionItem | quality_inspection_items | SVC-06 (db_warehouse) | Tenant-Scoped | Ghi nhận chi tiết số lượng đạt/hỏng và mã lỗi cho từng dòng hàng trong phiếu nhận hàng. |
| ENT-069 | PurchaseReturn | purchase_returns | SVC-06 (db_warehouse) | Tenant-Scoped + Supplier-Visible | Phiếu trả hàng cho nhà cung cấp đối với hàng hóa không đạt chất lượng hoặc giao nhầm từ Goods Receipt. |
| ENT-070 | PurchaseReturnItem | purchase_return_items | SVC-06 (db_warehouse) | Tenant-Scoped | Chi tiết số lượng mặt hàng trả về nhà cung cấp gắn đúng dòng hàng bị từ chối trong GR. |
| ENT-071 | SupplierInvoice | supplier_invoices | SVC-07 (db_finance) | Tenant-Scoped + Supplier-Visible | Hóa đơn nhà cung cấp gắn với PO và phiếu nhận hàng; thực thi ràng buộc chống trùng hóa đơn theo (tenant_id, supplier_id, invoice_number). |

---

<!-- pdf-page: 566 -->
#### [Trang 566 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-072 | InvoiceItem | invoice_items | SVC-07 (db_finance) | Tenant-Scoped | Dòng hàng hóa trên hóa đơn nhà cung cấp phục vụ đối chiếu chi tiết theo từng dòng PO và Goods Receipt. |
| ENT-073 | InvoiceMatching | invoice_matchings | SVC-07 (db_finance) | Tenant-Scoped | Ghi nhận kết quả đối chiếu ba bên (PO vs Goods Receipt vs Supplier Invoice), mức sai lệch và quyết định xử lý. |
| ENT-074 | PaymentRequest | payment_requests | SVC-07 (db_finance) | Tenant-Scoped | Đề nghị thanh toán nội bộ gom một hoặc nhiều hóa đơn đã duyệt gửi qua quy trình phê duyệt tài chính trước khi giải ngân. |
| ENT-075 | Payment | payments | SVC-07 (db_finance) | Tenant-Scoped + Supplier-Visible | Giao dịch thanh toán thực tế hỗ trợ thanh toán một phần/nhiều đợt, đối soát ngân hàng và Idempotency Key chống chi trùng. |
| ENT-076 | PaymentAllocation | payment_allocations | SVC-07 (db_finance) | Tenant-Scoped | Phân bổ số tiền của một Payment cho một hoặc nhiều Hóa đơn (cho phép 1 hóa đơn trả nhiều đợt hoặc 1 đợt trả gộp nhiều hóa đơn). |
| ENT-077 | Document | documents | SVC-08 (db_document) | Tenant-Scoped hoặc Supplier-Owned | Thực thể quản lý tài liệu thống nhất trên MinIO cho toàn bộ hệ thống (hỗ trợ phiên bản, phân loại, kiểm soát loại file & dung lượng). |
| ENT-078 | DocumentVersion | document_versions | SVC-08 (db_document) | Kế thừa từ Document | Lưu metadata bất biến cho mỗi phiên bản tệp vật lý trên MinIO (đường dẫn object key, SHA-256, MIME type, kích thước). |
| ENT-079 | DocumentLink | document_links | SVC-08 (db_document) | Tenant-Scoped | Liên kết thống nhất một tài liệu với PR, RFQ, QuotationVersion, Contract, GoodsReceipt hoặc Invoice, loại bỏ các bảng đính kèm lặp lại. |
| ENT-080 | DocumentAccessLog | document_access_logs | SVC-08 (db_document) | Tenant-Scoped | Ghi vết mọi lần xem, cấp pre-signed URL hoặc tải xuống tài liệu nhạy cảm. |
| ENT-081 | NotificationTemplate | notification_templates | SVC-09 (db_notification) | Platform Default hoặc Tenant Override | Quản lý mẫu thông báo In-app và Email song ngữ/biến động theo từng sự kiện nghiệp vụ. |

---

<!-- pdf-page: 567 -->
#### [Trang 567 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-082 | Notification | notifications | SVC-09 (db_notification) | Tenant-Scoped hoặc Supplier-Scoped | Lưu hộp thư thông báo trong hệ thống và trạng thái gửi email bất đồng bộ cho người dùng/Supplier. |
| ENT-083 | DocumentExtraction | document_extractions | SVC-11 (db_ai_vector) | Tenant-Scoped | Lưu kết quả OCR và trích xuất cấu trúc JSON (hóa đơn, báo giá, hợp đồng) gắn với document_version_id bất biến. |
| ENT-084 | AIConversation | ai_conversations | SVC-11 (db_ai_vector) | Tenant-Scoped + User-Owned | Quản lý phiên hội thoại với Trợ lý mua sắm AI, khóa chặt theo tenant_id và user_id. |
| ENT-085 | AIMessage | ai_messages | SVC-11 (db_ai_vector) | Tenant-Scoped | Lưu từng thông điệp người dùng, tool calls được phép thực thi và phản hồi có trích dẫn nguồn của AI. |
| ENT-086 | AIAnalysis | ai_analyses | SVC-11 (db_ai_vector) | Tenant-Scoped | Hợp nhất kết quả phân tích thông minh và đề xuất AI (so sánh báo giá, tóm tắt hợp đồng, phát hiện bất thường giá, gợi ý NCC) luôn đòi hỏi xác nhận con người. |
| ENT-087 | AIModelUsage | ai_model_usages | SVC-11 (db_ai_vector) | Tenant-Scoped | Theo dõi chi tiết lượt gọi LLM/OCR, token đầu vào/đầu ra, độ trễ và kiểm soát Quota AI theo từng Tenant. |
| ENT-088 | AuditLog | audit_logs | SVC-01 (db_identity_org) | Tenant-Scoped hoặc Platform-Scoped | Nhật ký kiểm toán bất biến (append-only) lưu mọi thay đổi dữ liệu, quyết định phê duyệt, truy cập bảo mật và tương tác AI. |
| ENT-089 | Integration | integrations | SVC-01 (db_identity_org) | Tenant-Scoped | Quản lý cấu hình tích hợp cổng thanh toán, Webhook ERP/Kế toán và bí mật ký HMAC theo từng Tenant. |
| ENT-090 | WebhookEvent | webhook_events | SVC-07 (db_finance) | Tenant-Scoped | Chống xử lý trùng (Deduplication) và sai thứ tự đối với Webhook thanh toán/ERP đến hoặc gửi đi. |
| ENT-091 | OutboxEvent | outbox_events | TEMPLATE-OUTBOX (Per-Producer Service DB (Bảng vật lý riêng từng DB)) | Per-Producer Service DB | Bảo đảm ghi dữ liệu nghiệp vụ và phát sự kiện Kafka / lệnh RabbitMQ nguyên tử trong cùng ACID Transaction cục bộ của từng service. |

---

<!-- pdf-page: 568 -->
#### [Trang 568 / 687]


| Entity ID | Tên Entity | Bảng DB | Service / DB Owner | Sở hữu Tenant | Mục đích nghiệp vụ |
| --- | --- | --- | --- | --- | --- |
| ENT-092 | ProcessedEvent | processed_events | TEMPLATE-INBOX (Per-Consumer Service DB (Bảng vật lý riêng từng DB)) | Per-Consumer Service DB | Chống xử lý trùng sự kiện Kafka hoặc thông điệp RabbitMQ do cơ chế giao nhận At-Least-Once bằng ràng buộc UNIQUE. |
| ENT-093 | POMatchSnapshot | po_match_snapshots | SVC-07 (db_finance) | Tenant-Scoped | Bản chiếu dữ liệu PO Item đồng bộ qua Kafka từ Order Service vào db_finance giúp Finance Service thực hiện Three-Way Matching cục bộ nhanh chóng không JOIN xuyên DB. |
| ENT-094 | GRAcceptedSnapshot | gr_accepted_snapshots | SVC-07 (db_finance) | Tenant-Scoped | Bản chiếu số lượng thực nhận đạt chuẩn QC từ Warehouse Service vào db_finance qua Kafka (ph.warehouse.events) phục vụ đối chiếu ba bên. |
| ENT-095 | AnalyticsSpendProjection | analytics_spend_projections | SVC-10 (db_analytics) | Tenant-Scoped | Bảng tổng hợp chi tiêu & chỉ số Dashboard được cập nhật bất đồng bộ qua Kafka để triệt tiêu các câu lệnh JOIN 8–10 bảng ở quy mô 1M user. |
| ENT-096 | POReceivingSnapshot | po_receiving_snapshots | SVC-06 (db_warehouse) | Tenant-Scoped | Bản chiếu các dòng PO đang mở giao hàng đồng bộ qua Kafka vào db_warehouse giúp nhân viên kho kiểm tra nhanh lượng đặt còn lại trước khi tạo GR. |

---
