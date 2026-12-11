# Phụ lục H. Danh mục Sơ đồ Trạng thái (State Machine Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `577` – `589`

---

<!-- pdf-page: 577 -->
#### [Trang 577 / 687]

# PHỤ LỤC H. DANH MỤC SƠ ĐỒ TRẠNG THÁI (STATE MACHINE CATALOGUE)

Tổng hợp toàn bộ 23 máy trạng thái chính thức bao phủ đầy đủ 23 module nghiệp vụ. Lưu ý: cột tập trạng thái liệt kê toàn bộ các trạng thái hợp lệ (không phải chuỗi chuyển tiếp tuyến tính); luồng chuyển tiếp có nhánh rẽ, điều kiện bảo vệ và trạng thái kết thúc tuân thủ tuyệt đối theo từng bảng chuyển trạng thái chi tiết bên dưới:

**Bảng 640. Tổng hợp 23 Máy trạng thái đối tượng nghiệp vụ (State Machine Summary)**


| SM ID | Đối tượng nghiệp vụ | Trạng thái đầu | Trạng thái kết thúc | Tập trạng thái hợp lệ (Valid State Set – Xem bảng nhánh chi tiết) |
| --- | --- | --- | --- | --- |
| SM-01 | Yêu cầu mua hàng (Purchase Requisition) Entity: PurchaseRequisition | DRAFT | FULLY_SOURCED, REJECTED, CANCELLED | DRAFT [Initial], PENDING_APPROVAL, RETURNED_FOR_REVISION, APPROVED, PARTIALLY_SOURCED, FULLY_SOURCED [Terminal], REJECTED [Terminal], CANCELLED [Terminal] |
| SM-02 | Yêu cầu phê duyệt (Approval Request) Entity: ApprovalRequest | PENDING | APPROVED, REJECTED, WITHDRAWN, EXPIRED | PENDING [Initial], IN_PROGRESS, CHANGES_REQUESTED, APPROVED [Terminal], REJECTED [Terminal], WITHDRAWN [Terminal], EXPIRED [Terminal] |
| SM-03 | Yêu cầu báo giá (Request for Quotation) Entity: RFQ | DRAFT | AWARDED, CANCELLED | DRAFT [Initial], PUBLISHED, EXTENDED, CLOSED, EVALUATING, AWARDED [Terminal], CANCELLED [Terminal] |
| SM-04 | Báo giá (Quotation) Entity: Quotation | DRAFT | WITHDRAWN, AWARDED, PARTIALLY_AWARDED, REJECTED | DRAFT [Initial], SUBMITTED, REVISED, WITHDRAWN [Terminal], UNDER_EVALUATION, SHORTLISTED, AWARDED [Terminal], PARTIALLY_AWARDED [Terminal], REJECTED [Terminal] |
| SM-05 | Đơn đặt hàng (Purchase Order) Entity: PurchaseOrder | DRAFT | CLOSED, CANCELLED | DRAFT [Initial], PENDING_APPROVAL, APPROVED, ISSUED, ACKNOWLEDGED, PARTIALLY_RECEIVED, FULLY_RECEIVED, CLOSED [Terminal], CANCELLED [Terminal] |
| SM-06 | Hợp đồng (Contract) Entity: Contract | DRAFT | EXPIRED, TERMINATED, CLOSED | DRAFT [Initial], PENDING_APPROVAL, PENDING_SIGNATURE, ACTIVE, AMENDMENT_PENDING, EXPIRED [Terminal], TERMINATED [Terminal], CLOSED [Terminal] |

---

<!-- pdf-page: 578 -->
#### [Trang 578 / 687]


| SM ID | Đối tượng nghiệp vụ | Trạng thái đầu | Trạng thái kết thúc | Tập trạng thái hợp lệ (Valid State Set – Xem bảng nhánh chi tiết) |
| --- | --- | --- | --- | --- |
| SM-07 | Phiếu nhận hàng (Goods Receipt) Entity: GoodsReceipt | DRAFT | REJECTED, CONFIRMED | DRAFT [Initial], RECEIVED_PENDING_QC, QC_PASSED, PARTIALLY_REJECTED, REJECTED [Terminal], CONFIRMED [Terminal] |
| SM-08 | Hóa đơn nhà cung cấp (Supplier Invoice) Entity: SupplierInvoice | DRAFT | PAID, REJECTED, CANCELLED | DRAFT [Initial], SUBMITTED, MATCHING_PENDING, DISCREPANCY_HOLD, MATCHED, PENDING_APPROVAL, APPROVED, PARTIALLY_PAID, PAID [Terminal], REJECTED [Terminal], CANCELLED [Terminal] |
| SM-09 | Thanh toán (Payment) Entity: Payment | INITIATED | SUCCEEDED, REVERSED, CANCELLED | INITIATED [Initial], PENDING_APPROVAL, APPROVED, PROCESSING, SUCCEEDED [Terminal], FAILED, REVERSED [Terminal], CANCELLED [Terminal] |
| SM-10 | Quan hệ Buyer – Supplier (Buyer-Supplier Relationship) Entity: BuyerSupplier | INVITED | BLACKLISTED | INVITED [Initial], PENDING_APPROVAL, ON_HOLD, APPROVED, SUSPENDED, REJECTED, BLACKLISTED [Terminal] |
| SM-11 | Tài khoản Người dùng và Phiên JWT (User Account & Session) Entity: User / UserSession | PENDING_VERIFICATION | DISABLED | PENDING_VERIFICATION [Initial], ACTIVE, LOCKED, DISABLED [Terminal] |
| SM-12 | Tổ chức Thuê bao (Tenant) (Tenant Lifecycle) Entity: Tenant | PENDING_ACTIVATION | TERMINATED | PENDING_ACTIVATION [Initial], ACTIVE, SUSPENDED, TERMINATED [Terminal] |
| SM-13 | Nhân sự và Đơn vị Tổ chức (Employee & Organization Unit) Entity: Employee /Department | ACTIVE | INACTIVE | ACTIVE [Initial], ON_LEAVE, INACTIVE [Terminal] |
| SM-14 | Kỳ và Vòng đời Thực thi Ngân sách (Budget Period & Execution) Entity: BudgetPeriod /Budget | DRAFT | CLOSED | DRAFT [Initial], OPEN, RESERVED, COMMITTED, CONSUMED, CLOSED [Terminal] |
| SM-15 | Danh mục Sản phẩm và Dịch vụ (Product & Service Catalog) Entity: CatalogItem | DRAFT | ARCHIVED | DRAFT [Initial], ACTIVE, INACTIVE, ARCHIVED [Terminal] |
| SM-16 | Kế hoạch Mua sắm (Purchase Plan) Entity: PurchasePlan | DRAFT | COMPLETED, CANCELLED | DRAFT [Initial], PENDING_APPROVAL, APPROVED, IN_PROGRESS, COMPLETED [Terminal], CANCELLED [Terminal] |

---

<!-- pdf-page: 579 -->
#### [Trang 579 / 687]


| SM ID | Đối tượng nghiệp vụ | Trạng thái đầu | Trạng thái kết thúc | Tập trạng thái hợp lệ (Valid State Set – Xem bảng nhánh chi tiết) |
| --- | --- | --- | --- | --- |
| SM-17 | Đánh giá và Lựa chọn Nhà cung cấp (Evaluation & Supplier Award) Entity: SupplierAward | DRAFT | ALLOCATED, REJECTED, CANCELLED | DRAFT [Initial], PENDING_APPROVAL, APPROVED, ALLOCATED [Terminal], REJECTED [Terminal], CANCELLED [Terminal] |
| SM-18 | Tài liệu và Quét An toàn Tệp (Document & Malware Scan) Entity: DocumentVersion | UPLOADING | INFECTED_QUARANTINED, ARCHIVED | UPLOADING [Initial], PENDING_SCAN, CLEAN, INFECTED_QUARANTINED [Terminal], ARCHIVED [Terminal] |
| SM-19 | Thông báo Đa kênh và Gửi Email (Notification & Email Delivery) Entity: Notification | CREATED_UNREAD | READ, EMAIL_DLQ | CREATED_UNREAD [Initial], EMAIL_QUEUED, EMAIL_SENT, EMAIL_RETRYING, EMAIL_DLQ [Terminal], READ [Terminal] |
| SM-20 | Hiệu suất và Mức Rủi ro Nhà cung cấp (Supplier Performance & Risk) Entity: BuyerSupplier.risk_level /Evaluation | LOW | RISK_MITIGATED_CLOSED | LOW [Initial], MEDIUM, HIGH, CRITICAL, RISK_MITIGATED_CLOSED [Terminal] |
| SM-21 | Phân tích Read Model và Xuất Báo cáo (Analytics Projection & Report Export) Entity: Analytics Projection / ReportExport | SYNCING | EXPORT_COMPLETED, EXPORT_FAILED | SYNCING [Initial], READY, STALE_REPLAYING, EXPORT_GENERATING, EXPORT_COMPLETED [Terminal], EXPORT_FAILED [Terminal] |
| SM-22 | Đầu ra Trợ lý AI và Kiểm soát Con người (AI Analysis & Extraction Lifecycle) Entity: AIAnalysis /DocumentExtraction | PENDING_PROCESS | ACCEPTED_BY_USER, DISMISSED_BY_USER, BLOCKED_OR_FAILED | PENDING_PROCESS [Initial], COMPLETED_DRAFT, PENDING_HUMAN_REVIEW, ACCEPTED_BY_USER [Terminal], DISMISSED_BY_USER [Terminal], BLOCKED_OR_FAILED [Terminal] |
| SM-23 | Sự kiện Webhook và Tích hợp Hệ thống (Webhook Event & Integration) Entity: WebhookEvent /Integration | RECEIVED | PROCESSED, DEDUPLICATED, IGNORED_OUT_OF_ORDER, FAILED_DLQ | RECEIVED [Initial], PROCESSING, PROCESSED [Terminal], DEDUPLICATED [Terminal], IGNORED_OUT_OF_ORDER [Terminal], FAILED_DLQ [Terminal] |

**Bảng 641. Bảng chuyển trạng thái SM-01 – Yêu cầu mua hàng (Purchase Requisition State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | PENDING_APPROVAL | Gửi duyệt PR | Có >= 1 mặt hàng; kiểm tra ngân sách đạt (đã giữ chỗ) | Tạo ApprovalRequest; giữ chỗ ngân sách (Reserve) |
| PENDING_APPROVAL | RETURNED_FOR_REVISION | Yêu cầu chỉnh sửa | Người duyệt yêu cầu sửa đổi | Giải phóng giữ chỗ ngân sách; thông báo Requester |

---

<!-- pdf-page: 580 -->
#### [Trang 580 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| RETURNED_FOR_REVISION | PENDING_APPROVAL | Gửi duyệt lại PR | Requester cập nhật & nộp lại; kiểm tra lại ngân sách | Khởi tạo chu kỳ duyệt mới; giữ chỗ ngân sách |
| PENDING_APPROVAL | APPROVED | Phê duyệt bước cuối | Hoàn tất mọi bước phê duyệt bắt buộc | Chuyển sang phân bổ mềm; mở khóa tìm nguồn cung |
| PENDING_APPROVAL | REJECTED | Từ chối PR | Người duyệt từ chối | Giải phóng giữ chỗ ngân sách; thông báo Requester |
| PENDING_APPROVAL | DRAFT | Thu hồi PR | Requester thu hồi trước khi duyệt xong | Hủy ApprovalRequest; giải phóng giữ chỗ ngân sách |
| APPROVED | PARTIALLY_SOURCED | Phân bổ một phần | 0 < allocated_qty < total_qty | Liên kết RFQ/PO tương ứng |
| APPROVED | FULLY_SOURCED | Phân bổ toàn bộ | Toàn bộ số lượng đã gán cho RFQ/PO | Đánh dấu PR đã tìm đủ nguồn |
| PARTIALLY_SOURCED | FULLY_SOURCED | Hoàn tất phân bổ | Phần số lượng còn lại đã được gán đủ | Đánh dấu PR đã tìm đủ nguồn |
| DRAFT | CANCELLED | Hủy bản nháp PR | Người tạo hủy PR nháp | Đánh dấu PR đã hủy |
| RETURNED_FOR_REVISION | CANCELLED | Hủy PR trả sửa | Người tạo hủy PR bị trả về | Đánh dấu PR đã hủy |

**Bảng 642. Bảng chuyển trạng thái SM-02 – Yêu cầu phê duyệt (Approval Request State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| PENDING | IN_PROGRESS | Bắt đầu bước 1 | Quy tắc quy trình xác định được >= 1 bước | Giao việc người duyệt bước 1; gửi thông báo |
| IN_PROGRESS | IN_PROGRESS | Chuyển bước kế tiếp | Bước hiện tại đạt (ALL/ANY) & còn bước tiếp theo | Kích hoạt người duyệt của bước kế tiếp |
| IN_PROGRESS | APPROVED | Hoàn tất bước cuối | Bước phê duyệt cuối cùng được chấp thuận | Phát sự kiện miền ApprovalCompleted(APPROVED) |
| IN_PROGRESS | CHANGES_REQUESTED | Yêu cầu chỉnh sửa | Người được giao chọn trả về chỉnh sửa | Phát sự kiện ApprovalCompleted(CHANG ES_REQUESTED) |
| IN_PROGRESS | REJECTED | Từ chối hồ sơ | Người được giao từ chối | Phát sự kiện ApprovalCompleted(REJECTED) |
| PENDING | WITHDRAWN | Thu hồi trước duyệt | Người nộp thu hồi trước khi xử lý | Đóng toàn bộ phân công người duyệt |
| IN_PROGRESS | WITHDRAWN | Thu hồi khi đang duyệt | Người nộp thu hồi khi quy trình còn mở | Đóng toàn bộ phân công người duyệt |
| IN_PROGRESS | EXPIRED | Quá hạn SLA | Quá thời hạn xử lý và không có leo thang thay thế | Thông báo Quản trị viên và người nộp |

**Bảng 643. Bảng chuyển trạng thái SM-03 – Yêu cầu báo giá (Request for Quotation State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | PUBLISHED | Phát hành RFQ | Có >= 1 mặt hàng, >= 1 BuyerSupplier APPROVED/INVITED, hạn > hiện tại | Thông báo NCC được mời; chốt phiên bản RFQ v1 |
| PUBLISHED | EXTENDED | Gia hạn nộp giá | Hạn mới > hạn hiện tại; bắt buộc nhập lý do | Tăng RFQVersion; thông báo cho các NCC |
| PUBLISHED | CLOSED | Đóng RFQ | Đến hạn nộp HOẶC đóng thủ công hợp lệ | Khóa tiếp nhận báo giá mới/chỉnh sửa |
| EXTENDED | CLOSED | Đóng RFQ đã gia hạn | Đến hạn gia hạn HOẶC đóng thủ công hợp lệ | Khóa tiếp nhận báo giá mới/chỉnh sửa |

---

<!-- pdf-page: 581 -->
#### [Trang 581 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| CLOSED | EVALUATING | Bắt đầu đánh giá | Tồn tại ít nhất 1 báo giá đã nộp hợp lệ | Mở ma trận so sánh & chấm điểm báo giá |
| EVALUATING | AWARDED | Hoàn tất trao thầu | Quyết định SupplierAward được phê duyệt | Chốt trao thầu; cho phép chuyển tạo PO |
| DRAFT | CANCELLED | Hủy RFQ nháp | Người có thẩm quyền hủy | Giải phóng số lượng phân bổ trên PR |
| PUBLISHED | CANCELLED | Hủy RFQ đang mở | Bắt buộc nhập lý do hủy | Thông báo NCC; giải phóng số lượng trên PR |
| CLOSED | CANCELLED | Hủy RFQ đã đóng | Không có báo giá đạt / bắt buộc nhập lý do | Thông báo NCC; giải phóng số lượng trên PR |

**Bảng 644. Bảng chuyển trạng thái SM-04 – Báo giá (Quotation State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | SUBMITTED | Nộp báo giá | RFQ đang PUBLISHED/EXTENDED và còn trước hạn | Tạo bản ghi bất biến QuotationVersion v1 |
| SUBMITTED | REVISED | Cập nhật báo giá | RFQ đang PUBLISHED/EXTENDED và còn trước hạn | Tạo QuotationVersion v(n+1); thay thế bản trước |
| SUBMITTED | WITHDRAWN | Rút báo giá | RFQ chưa CLOSED/EVALUATING & đúng chính sách rút | Đánh dấu đã rút; loại khỏi danh sách chấm điểm |
| REVISED | WITHDRAWN | Rút bản báo giá sửa | RFQ chưa CLOSED/EVALUATING | Đánh dấu đã rút |
| SUBMITTED | UNDER_EVALUATION | Chuyển sang đánh giá | RFQ chuyển sang trạng thái EVALUATING | Mở cho hội đồng Buyer chấm điểm |
| REVISED | UNDER_EVALUATION | Chuyển bản mới đánh giá | RFQ chuyển sang trạng thái EVALUATING | Khóa phiên bản mới nhất để đánh giá |
| UNDER_EVALUATION | SHORTLISTED | Đưa vào danh sách ngắn | Người đánh giá chọn ứng viên nổi bật | Thông báo nhóm đánh giá nội bộ |
| UNDER_EVALUATION | AWARDED | Trúng thầu toàn bộ | 100% khối lượng trao cho báo giá này | Tạo liên kết sinh Đơn đặt hàng PO |
| SHORTLISTED | AWARDED | Trúng thầu toàn bộ | 100% khối lượng trao cho báo giá này | Tạo liên kết sinh Đơn đặt hàng PO |
| UNDER_EVALUATION | PARTIALLY_AWARDED | Trúng thầu một phần | Chia một phần dòng/số lượng (Split Award) | Tạo liên kết sinh PO theo phần được trao |
| SHORTLISTED | PARTIALLY_AWARDED | Trúng thầu một phần | Chia một phần dòng/số lượng (Split Award) | Tạo liên kết sinh PO theo phần được trao |
| UNDER_EVALUATION | REJECTED | Không được chọn | Quyết định trao thầu đã chốt cho NCC khác | Thông báo kết quả không trúng thầu cho NCC |

**Bảng 645. Bảng chuyển trạng thái SM-05 – Đơn đặt hàng (Purchase Order State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | PENDING_APPROVAL | Gửi duyệt PO | BuyerSupplier hợp lệ (APPROVED), >= 1 mặt hàng, đã kiểm ngân sách | Khởi tạo ApprovalRequest nếu quy trình yêu cầu |
| PENDING_APPROVAL | APPROVED | Phê duyệt PO | Quy trình phê duyệt hoàn tất chấp thuận | Cam kết ngân sách (Commit Budget) |
| DRAFT | APPROVED | Tự động duyệt từ Award | PO sinh từ Award đã duyệt & dưới ngưỡng duyệt lại | Cam kết ngân sách (Commit Budget) |

---

<!-- pdf-page: 582 -->
#### [Trang 582 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| APPROVED | ISSUED | Phát hành PO cho NCC | Nhân viên mua sắm phát hành PO | Lưu ảnh chụp PORevision; thông báo Nhà cung cấp |
| ISSUED | ACKNOWLEDGED | NCC xác nhận đơn | Nhà cung cấp xác nhận tiếp nhận trên cổng NCC | Ghi thời điểm xác nhận & cam kết lịch giao |
| ISSUED | PARTIALLY_RECEIVED | Nhận hàng đợt đầu | 0 < total_received < total_ordered (tự xác nhận khi giao) | Cập nhật số lượng đã nhận trên dòng PO |
| ACKNOWLEDGED | PARTIALLY_RECEIVED | Ghi nhận nhận một phần | 0 < total_received < total_ordered | Cập nhật số lượng đã nhận trên dòng PO |
| ACKNOWLEDGED | FULLY_RECEIVED | Nhận đủ trong 1 đợt | Mọi mặt hàng có accepted_qty >= ordered_qty | Đánh dấu PO đã nhận đủ hàng |
| PARTIALLY_RECEIVED | FULLY_RECEIVED | Hoàn tất đợt nhận cuối | Mọi mặt hàng có accepted_qty >= ordered_qty | Đánh dấu PO đã nhận đủ hàng |
| FULLY_RECEIVED | CLOSED | Đóng đơn hàng PO | Mọi hóa đơn đã khớp & thanh toán (hoặc đóng thủ công) | Giải phóng phần cam kết ngân sách chưa dùng hết |
| DRAFT | CANCELLED | Hủy PO nháp | Chưa có phiếu nhận hàng nào | Giải phóng ngân sách nếu đang giữ chỗ |
| APPROVED | CANCELLED | Hủy PO đã duyệt | Chưa có GR/Hóa đơn; bắt buộc nhập lý do hủy | Giải phóng phần ngân sách đã cam kết |
| ISSUED | CANCELLED | Hủy PO đã phát hành | Chưa có GR/Hóa đơn; thông báo Nhà cung cấp | Giải phóng phần ngân sách đã cam kết |

**Bảng 646. Bảng chuyển trạng thái SM-06 – Hợp đồng (Contract State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | PENDING_APPROVAL | Trình duyệt Hợp đồng | NCC hợp lệ, start_date < end_date, value_limit >= 0 | Khởi tạo ApprovalRequest |
| PENDING_APPROVAL | PENDING_SIGNATURE | Duyệt điều khoản | Phê duyệt nội bộ hoàn tất | Chuyển trạng thái theo dõi ký kết |
| PENDING_SIGNATURE | ACTIVE | Kích hoạt Hợp đồng | Đã tải bản ký đầy đủ & đến ngày hiệu lực | Cho phép tạo PO gắn trần giá trị Hợp đồng |
| ACTIVE | AMENDMENT_PENDING | Lập phụ lục / Gia hạn | Có yêu cầu sửa đổi hoặc gia hạn hợp đồng | Tạo bản nháp ContractVersion mới |
| AMENDMENT_PENDING | ACTIVE | Duyệt phụ lục hợp đồng | Phụ lục sửa đổi đã được duyệt & ký | Cập nhật điều khoản/giá trị trần/thời hạn mới |
| ACTIVE | EXPIRED | Hết hạn hiệu lực | Ngày hiện tại > end_date và chưa gia hạn | Chặn lập PO mới; gửi cảnh báo hết hạn |
| ACTIVE | TERMINATED | Chấm dứt trước hạn | Người có thẩm quyền chấm dứt kèm lý do | Chặn lập PO mới; thông báo Nhà cung cấp |
| ACTIVE | CLOSED | Thanh lý / Đóng hợp đồng | Đã dùng hết hạn mức hoặc hai bên hoàn tất | Lưu trữ hồ sơ hợp đồng |

**Bảng 647. Bảng chuyển trạng thái SM-07 – Phiếu nhận hàng (Goods Receipt State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | RECEIVED_PENDING_QC | Ghi nhận giao hàng | PO ở trạng thái ISSUED/ACKNOWLEDGED/P ARTIALLY_RECEIVED & lượng <= lượng còn lại | Khóa PO & cộng tạm số lượng chờ kiểm định |

---

<!-- pdf-page: 583 -->
#### [Trang 583 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| RECEIVED_PENDING_QC | QC_PASSED | QC đạt toàn bộ | Toàn bộ số lượng kiểm định đều đạt QC | Cập nhật accepted_qty |
| RECEIVED_PENDING_QC | PARTIALLY_REJECTED | QC đạt một phần | accepted_qty > 0 và rejected_qty > 0 | Mở tạo Phiếu trả hàng PurchaseReturn cho phần lỗi |
| RECEIVED_PENDING_QC | REJECTED | QC không đạt toàn bộ | accepted_qty == 0 và rejected_qty > 0 | Mở tạo PurchaseReturn; không cộng accepted_qty |
| QC_PASSED | CONFIRMED | Xác nhận Phiếu nhận | Nhân viên kho xác nhận hoàn tất GR | Cộng dồn số lượng đạt trên PO; mở đối chiếu 3 bên |
| PARTIALLY_REJECTED | CONFIRMED | Xác nhận phần đạt QC | Nhân viên kho xác nhận phần hàng đạt chuẩn | Chỉ cộng dồn phần accepted_qty đạt chuẩn vào PO |

**Bảng 648. Bảng chuyển trạng thái SM-08 – Hóa đơn nhà cung cấp (Supplier Invoice State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | SUBMITTED | Nộp hóa đơn | Duy nhất theo (tenant_id, supplier_id, invoice_number) | Đính kèm PDF/XML; kích hoạt OCR nếu cần |
| SUBMITTED | MATCHING_PENDING | Chạy đối chiếu 3 bên | Đã liên kết với PO và các GR tương ứng | Tạo bản ghi InvoiceMatching (matching_status='PENDING '); tính sai lệch số lượng/đơn giá/thuế |
| MATCHING_PENDING | MATCHED | Đối chiếu khớp tự động/thủ công | Mọi dòng hàng nằm trong dung sai cho phép | Cập nhật InvoiceMatching.matching_status='MATCHED'; sẵn sàng trình duyệt thanh toán |
| MATCHING_PENDING | DISCREPANCY_HOLD | Phát hiện sai lệch | Số lượng > GR đạt QC HOẶC đơn giá/thuế vượt dung sai | Cập nhật InvoiceMatching.matching_status='VARIANCE_DETECTE D'; chặn thanh toán & thông báo Finance/Procurement |
| DISCREPANCY_HOLD | MATCHED | Xử lý sai lệch / Đối chiếu lại đạt | OVERRIDE_MATCH (kèm giải trình) HOẶC chạy lại đối chiếu sau khi bổ sung GR đạt | Cập nhật InvoiceMatching.matching_status='OVERRIDDEN' (hoặc 'MATCHED' nếu đối chiếu lại đạt); ghi người duyệt & lý do |
| DISCREPANCY_HOLD | REJECTED | Từ chối hóa đơn sai lệch | Chi phí không hợp lệ hoặc sai lệch không thể xử lý | Cập nhật InvoiceMatching.matching_status='REJECTED'; thông báo NCC |
| MATCHED | PENDING_APPROVAL | Trình duyệt thanh toán | Hóa đơn đã hoàn tất đối chiếu hợp lệ | Khởi tạo yêu cầu duyệt chi hóa đơn |
| PENDING_APPROVAL | APPROVED | Phê duyệt hóa đơn | Quy trình phê duyệt hoàn tất chấp thuận | Đủ điều kiện lập Yêu cầu thanh toán PaymentRequest |
| APPROVED | PARTIALLY_PAID | Thanh toán một phần | 0 < paid_amount < total_amount | Cập nhật dư nợ phải trả còn lại |
| APPROVED | PAID | Thanh toán toàn bộ | paid_amount == total_amount | Đánh dấu hóa đơn đã tất toán |
| PARTIALLY_PAID | PAID | Thanh toán đợt cuối | paid_amount == total_amount | Đánh dấu hóa đơn đã tất toán |
| DRAFT | CANCELLED | Hủy hóa đơn nháp | Chưa đối chiếu và chưa phê duyệt | Đóng bản nháp hóa đơn |

---

<!-- pdf-page: 584 -->
#### [Trang 584 / 687]

**Bảng 649. Bảng chuyển trạng thái SM-09 – Thanh toán (Payment State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| INITIATED | PENDING_APPROVAL | Trình duyệt chi | Số tiền phân bổ <= dư nợ hóa đơn; kiểm tra Idempotency | Khóa phần dư nợ hóa đơn được phân bổ |
| PENDING_APPROVAL | APPROVED | Phê duyệt chi | Người có thẩm quyền tài chính phê duyệt | Sẵn sàng thực hiện chuyển tiền |
| APPROVED | PROCESSING | Thực thi chuyển tiền | Gửi lệnh sang cổng thanh toán/ngân hàng hoặc xử lý | Phát yêu cầu chuyển khoản ra hệ thống ngoài |
| PROCESSING | SUCCEEDED | Xác nhận thanh toán | Ngân hàng/Webhook/Đối soát xác nhận chi thành công | Cộng paid_amount Hóa đơn & thực chi Budget CONSUMED |
| PROCESSING | FAILED | Thanh toán thất bại | Cổng thanh toán quá hạn hoặc từ chối giao dịch | Nhả khóa phần chờ chi trên hóa đơn; cho phép thử lại |
| FAILED | PROCESSING | Thử lại giao dịch | Cho phép thử lại hợp lệ có kiểm soát Idempotent | Gửi lại lệnh với dấu vết lượt thử mới |
| SUCCEEDED | REVERSED | Ghi nhận hoàn trả | Hoàn trả / Chargeback từ ngân hàng được đối soát | Hoàn trừ paid_amount hóa đơn; ghi nhật ký kiểm toán |
| INITIATED | CANCELLED | Hủy đề nghị chi | Chưa chuyển sang bước xử lý | Giải phóng phần phân bổ trên hóa đơn |

**Bảng 650. Bảng chuyển trạng thái SM-10 – Quan hệ Buyer – Supplier (Buyer-Supplier Relationship State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| INVITED | PENDING_APPROVAL | NCC nộp hồ sơ xác minh | Nhà cung cấp hoàn tất đăng ký & tải tài liệu pháp lý | Thông báo Quản lý mua sắm thẩm định |
| PENDING_APPROVAL | APPROVED | Phê duyệt NCC cho Buyer | Kiểm tra KYB & tuân thủ đạt yêu cầu | Mở mời RFQ, lập PO, Hợp đồng CHỈ trong Tenant này |
| PENDING_APPROVAL | ON_HOLD | Tạm giữ chờ bổ sung | Thiếu tài liệu không trọng yếu | Yêu cầu bổ sung hồ sơ; tạm chặn RFQ/PO |
| ON_HOLD | PENDING_APPROVAL | NCC nộp bổ sung hồ sơ | Nhà cung cấp tải lên tài liệu được yêu cầu | Thông báo Quản lý mua sắm thẩm định lại |
| PENDING_APPROVAL | REJECTED | Từ chối hồ sơ NCC | Không đạt KYB hoặc sai lệch thông tin pháp lý | Đóng lượt đăng ký; cho nộp lại nếu chính sách cho phép |
| REJECTED | PENDING_APPROVAL | Nộp hồ sơ đăng ký lại | Nhận lời mời mới hoặc khắc phục hồ sơ đạt chuẩn | Mở lại quy trình thẩm định xác minh |
| APPROVED | SUSPENDED | Tạm ngừng quan hệ | Vi phạm vận hành hoặc chứng chỉ hết hiệu lực | Chặn RFQ/PO mới; không ảnh hưởng thanh toán PO cũ |
| SUSPENDED | APPROVED | Khôi phục hợp tác | Quản lý mua sắm xác nhận đã khắc phục đạt chuẩn | Khôi phục tư cách tham gia giao dịch |
| APPROVED | BLACKLISTED | Đưa vào Danh sách đen | Gian lận / vi phạm nghiêm trọng; bắt buộc nhập lý do | Khóa vĩnh viễn trên toàn bộ Tenant |
| SUSPENDED | BLACKLISTED | Đưa vào Danh sách đen | Vi phạm leo thang khi đang bị tạm ngừng | Khóa vĩnh viễn trên toàn bộ Tenant |

**Bảng 651. Bảng chuyển trạng thái SM-11 – Tài khoản Người dùng và Phiên JWT (User Account & Session State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| PENDING_VERIFICATION | ACTIVE | Xác minh Email (API-AUTH-002) | Token email hợp lệ và còn hiệu lực | Ghi email_verified_at; mở quyền đăng nhập RBAC |

---

<!-- pdf-page: 585 -->
#### [Trang 585 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| ACTIVE | LOCKED | Khóa sai mật khẩu / Admin khóa | Đăng nhập sai >= 5 lần liên tiếp (BR-003) | Đặt locked_until; chặn cấp Access Token mới |
| LOCKED | ACTIVE | Mở khóa tài khoản | Hết thời gian locked_until HOẶC Admin mở khóa | Xóa bộ đếm lỗi; giữ kiểm tra theo auth_version |
| ACTIVE | ACTIVE | Xoay vòng Refresh / Tăng auth_version | API-AUTH-004 xoay vòng token HOẶC đổi vai trò/mật khẩu | Thu hồi UserSession cũ (revoked_at); đồng bộ Gateway |
| PENDING_VERIFICATION | DISABLED | Hủy tài khoản chưa kích hoạt | Quá hạn xác minh hoặc Admin vô hiệu hóa | Đóng tài khoản trước khi kích hoạt |
| ACTIVE | DISABLED | Vô hiệu hóa tài khoản | Admin thu hồi tư cách truy cập | Tăng auth_version; thu hồi tức thì mọi UserSession |
| LOCKED | DISABLED | Vô hiệu hóa tài khoản đang khóa | Admin xác nhận chấm dứt quyền truy cập | Tăng auth_version; bảo lưu AuditLog bất biến |

**Bảng 652. Bảng chuyển trạng thái SM-12 – Tổ chức Thuê bao (Tenant) (Tenant Lifecycle State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| PENDING_ACTIVATION | ACTIVE | Kích hoạt Tenant (API-PLAT-003) | Đã gán Subscription TRIAL/ACTIVE & Company Admin hợp lệ | Mở truy cập Gateway; phân bổ Quota theo gói |
| ACTIVE | ACTIVE | Nâng cấp Gói / Gia hạn (API-PLAT-004) | Gói cước hợp lệ; cập nhật custom_quota_json | Đồng bộ TenantSubscription; làm mới org-context cache |
| ACTIVE | SUSPENDED | Tạm ngừng Tenant (API-PLAT-003) | Quá hạn thuê bao HOẶC sự cố an ninh; có lý do | Chặn tức thì truy cập Tenant qua Gateway Redis |
| SUSPENDED | ACTIVE | Khôi phục Tenant (API-PLAT-003) | Đã khắc phục/gia hạn & Platform Admin duyệt | Mở lại xác thực Tenant và đồng bộ AuthState |
| PENDING_ACTIVATION | TERMINATED | Hủy khởi tạo Tenant | Quá hạn kích hoạt hoặc hủy đăng ký | Đóng Tenant trước khi phát sinh giao dịch |
| ACTIVE | TERMINATED | Chấm dứt thuê bao | Yêu cầu đóng tài khoản & chốt lưu trữ dữ liệu | Thu hồi toàn bộ phiên; kích hoạt Retention Policy |
| SUSPENDED | TERMINATED | Chấm dứt sau tạm ngừng | Hết thời hạn ân hạn không gia hạn | Thu hồi phiên & chuyển dữ liệu sang lưu trữ lạnh |

**Bảng 653. Bảng chuyển trạng thái SM-13 – Nhân sự và Đơn vị Tổ chức (Employee & Organization Unit State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| ACTIVE | ACTIVE | Điều chuyển Phòng ban | Đích is_active=true; khớp version | Đổi department_id; xóa cache |
| ACTIVE | ON_LEAVE | Chuyển Tạm nghỉ (API-ORG-005) | Quản trị viên cập nhật nhân sự nghỉ dài hạn | Cảnh báo bàn giao bước ApprovalAssignee đang mở |
| ON_LEAVE | ACTIVE | Quay lại làm việc (API-ORG-005) | Quản trị viên kích hoạt lại trạng thái làm việc | Khôi phục quyền tham gia quy trình phòng ban |
| ACTIVE | INACTIVE | Ngừng hoạt động nhân sự (API-ORG-005) | Chấm dứt công tác & không còn phê duyệt treo | Thu hồi phiên Identity; bảo lưu lịch sử PR/PO |
| ON_LEAVE | INACTIVE | Ngừng hoạt động từ Tạm nghỉ | Xác nhận nghỉ việc chính thức | Đánh dấu INACTIVE (Soft Policy); giữ toàn vẹn tham chiếu |

---

<!-- pdf-page: 586 -->
#### [Trang 586 / 687]

**Bảng 654. Bảng chuyển trạng thái SM-14 – Kỳ và Vòng đời Thực thi Ngân sách (Budget Period & Execution State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | OPEN | Mở kỳ ngân sách (API-BUD-001/002) | Khoảng ngày hợp lệ & phân bổ allocated_amount >= 0 | Cho phép PR kiểm tra và giữ chỗ ngân sách |
| OPEN | RESERVED | Giữ chỗ cho PR (API-INT-010RESERVE) | Kỳ OPEN & đủ số dư (hoặc WARN_ONLY/OVERRIDE) | Khóa SELECT FOR UPDATE; ghi BudgetTransaction(RESERVE ) |
| RESERVED | OPEN | Giải phóng giữ chỗ (API-INT-010 RELEASE) | PR bị từ chối/thu hồi/hủy hoặc điều chỉnh giảm | Hoàn trả reserved_amount; ghi BudgetTransaction(RELEASE ) |
| RESERVED | COMMITTED | Cam kết khi phát hành PO (API-INT-010 COMMIT) | PO phát hành thành công từ PR đã giữ chỗ | Chuyển reserved_amountsang committed_amount |
| OPEN | COMMITTED | Cam kết PO trực tiếp (API-INT-010 COMMIT) | PO trực tiếp/khẩn cấp hợp lệ kiểm tra đủ ngân sách | Tăng committed_amount; ghi BudgetTransaction(COMMIT ) |
| COMMITTED | OPEN | Hoàn trả cam kết PO | Hủy PO đã phát hành trước khi có GR/Invoice | Giảm committed_amount; ghi BudgetTransaction(RELEASE ) |
| COMMITTED | CONSUMED | Ghi nhận thực chi (Payment SUCCEEDED) | Thanh toán hoàn tất qua Webhook/Confirm | Chuyển committed sang consumed_amount |
| OPEN | CLOSED | Đóng kỳ ngân sách (API-BUD-001) | Hết kỳ và không còn giữ chỗ PR mở | Chặn mọi giao dịch giữ chỗ mới (ERR-BUD-002) |
| CONSUMED | CLOSED | Khóa sổ cuối kỳ (API-BUD-001) | Hoàn tất quyết toán và đối chiếu kỳ ngân sách | Đưa kỳ sang trạng thái chỉ đọc vĩnh viễn |

**Bảng 655. Bảng chuyển trạng thái SM-15 – Danh mục Sản phẩm và Dịch vụ (Product & Service Catalog State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | ACTIVE | Kích hoạt mặt hàng (API-CAT-001/002) | Mã SKU duy nhất theo Tenant & UOM hợp lệ | Hiển thị trong PR/RFQ & bảng giá NCC |
| ACTIVE | ACTIVE | Liên kết Nhà cung cấp (API-CAT-004) | BuyerSupplier hợp lệ trên Tenant | Cập nhật SupplierCatalogItem & xóa Redis cache |
| ACTIVE | INACTIVE | Tạm ngừng sử dụng (API-CAT-002) | Quản trị viên đặt is_active=false | Ẩn khỏi danh sách chọn mới; giữ PO/Hợp đồng cũ |
| INACTIVE | ACTIVE | Kích hoạt lại mặt hàng | Quản trị viên đặt is_active=true | Mở lại quyền chọn trong PR/RFQ mới |
| INACTIVE | ARCHIVED | Lưu trữ ngưng sử dụng | Không còn giao dịch mở tham chiếu mặt hàng | Chuyển chỉ đọc phục vụ lịch sử báo cáo |

**Bảng 656. Bảng chuyển trạng thái SM-16 – Kế hoạch Mua sắm (Purchase Plan State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | PENDING_APPROVAL | Gửi duyệt Kế hoạch (API-PLAN-002) | >= 1 dòng nhu cầu hợp lệ & dự toán khớp kỳ ngân sách | Gọi API-INT-007 khởi tạo ApprovalRequest |
| PENDING_APPROVAL | APPROVED | Phê duyệt Kế hoạch | Quy trình phê duyệt chấp thuận hoàn toàn | Mở khóa chuyển đổi sang RFQ/PO theo lịch trình |
| PENDING_APPROVAL | DRAFT | Trả về / Thu hồi sửa đổi | Người duyệt yêu cầu sửa HOẶC người lập thu hồi | Cho phép chỉnh sửa lại hạng mục gom nhóm |

---

<!-- pdf-page: 587 -->
#### [Trang 587 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| APPROVED | IN_PROGRESS | Bắt đầu tìm nguồn cung | Phát hành RFQ/PO đầu tiên gắn với PurchasePlanItem | Cập nhật tỷ lệ tiến độ thực hiện kế hoạch |
| IN_PROGRESS | COMPLETED | Hoàn thành Kế hoạch (API-PLAN-003) | Toàn bộ dòng kế hoạch đã hoàn tất RFQ/PO | Đóng chu kỳ kế hoạch & ghi nhận chỉ số thực hiện |
| DRAFT | CANCELLED | Hủy kế hoạch nháp | Chưa gửi phê duyệt | Giải phóng tham chiếu PR liên quan |
| APPROVED | CANCELLED | Hủy kế hoạch chưa thực hiện | Chưa có RFQ/PO phát sinh; bắt buộc nhập lý do | Đóng kế hoạch và hoàn lại PR chưa phân bổ |

**Bảng 657. Bảng chuyển trạng thái SM-17 – Đánh giá và Lựa chọn Nhà cung cấp (Evaluation & Supplier Award State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| DRAFT | PENDING_APPROVAL | Trình duyệt Trao thầu (API-EVAL-003) | RFQ EVALUATING, tổng trọng số=100%, tổng Split <= 100%, có Rationale | Gọi API-INT-007 duyệt Award |
| PENDING_APPROVAL | APPROVED | Phê duyệt Quyết định Award | Người duyệt chấp thuận & chứng thực BuyerSupplier APPROVED | Chốt Quote trúng thầu; mở cấp phát PO (SAGA-02) |
| APPROVED | ALLOCATED | Phân bổ xong sang PO (API-INT-005) | Tổng po_created_qty == awarded_qty trên mọi dòng Award | Đánh dấu hoàn tất chuyển hóa sang Đơn đặt hàng |
| PENDING_APPROVAL | REJECTED | Từ chối Trao thầu | Người duyệt không chấp thuận phương án chọn NCC | Mở lại đánh giá trên RFQ hoặc hủy gói thầu |
| DRAFT | CANCELLED | Hủy nháp Trao thầu | Chưa gửi duyệt; cho phép chấm lại báo giá | Giải phóng trạng thái nháp |
| PENDING_APPROVAL | DRAFT | Trả về chỉnh sửa | Yêu cầu bổ sung giải trình lựa chọn NCC | Giữ bản nháp để Procurement Manager sửa |

**Bảng 658. Bảng chuyển trạng thái SM-18 – Tài liệu và Quét An toàn Tệp (Document & Malware Scan State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| UPLOADING | PENDING_SCAN | Lưu MinIO & Đẩy quét mã độc (API-DOC-001) | Khớp Allowlist Magic Bytes & đủ Storage Quota (ERR-PLAT-003) | Đẩy tác vụ RabbitMQ q.doc.malware.scan |
| PENDING_SCAN | CLEAN | Quét an toàn đạt (CLEAN) | Worker xác nhận không có mã độc | Mở API-DOC-002/003 cấp Pre-signed URL & chạy OCR |
| PENDING_SCAN | INFECTED_QUARANTINED | Phát hiện mã độc (INFECTED) | Trình quét cảnh báo tệp nguy hại | Cô lập đối tượng MinIO; chặn vĩnh viễn tải xuống |
| CLEAN | ARCHIVED | Thay phiên bản mới / Hết hạn lưu trữ | Tải lên DocumentVersion kế tiếp hoặc hết Retention | Giữ siêu dữ liệu/AccessLog; đưa bản cũ vào lưu trữ |

**Bảng 659. Bảng chuyển trạng thái SM-19 – Thông báo Đa kênh và Gửi Email (Notification & Email Delivery State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| CREATED_UNREAD | EMAIL_QUEUED | Đưa Email vào hàng đợi (UC-37) | Sự kiện yêu cầu gửi email & không trùng processed_events | Đẩy RabbitMQ q.notifications.email |
| EMAIL_QUEUED | EMAIL_SENT | Gửi SMTP thành công | SMTP Provider xác nhận 250OK | Cập nhật email_status=SENT; ACK thông điệp |

---

<!-- pdf-page: 588 -->
#### [Trang 588 / 687]


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| EMAIL_QUEUED | EMAIL_RETRYING | Gửi Email lỗi tạm thời | Timeout / SMTP lỗi tạm < 3 lần thử | Đưa sang Retry Exchange kèm Backoff |
| EMAIL_RETRYING | EMAIL_SENT | Thử lại thành công | SMTP Provider xác nhận ở lần thử kế tiếp | Cập nhật email_status=SENT |
| EMAIL_RETRYING | EMAIL_DLQ | Quá số lần thử (3 Retry) | Vượt ngưỡng Retry tối đa | Đẩy vào q.notifications.dlq; cảnh báo Platform/Admin |
| CREATED_UNREAD | READ | Người dùng đánh dấu đã đọc (API-NOTI-002/004) | Chủ sở hữu trong phạm vi OWN đánh dấu đọc | Cập nhật read_at & giảm bộ đếm chưa đọc |
| EMAIL_SENT | READ | Người dùng đọc In-app sau khi gửi Email | Người nhận mở chi tiết thông báo | Đồng bộ trạng thái đã đọc In-app |

**Bảng 660. Bảng chuyển trạng thái SM-20 – Hiệu suất và Mức Rủi ro Nhà cung cấp (Supplier Performance & Risk State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| LOW | MEDIUM | Gia tăng tỷ lệ trễ/lỗi (UC-38) | OTD giảm dưới ngưỡng hoặc có PurchaseReturn lặp lại | Cảnh báo Procurement Officer trên thẻ điểm |
| MEDIUM | HIGH | Rủi ro cao (Defect / Pháp lý sắp hết hạn) | Điểm SupplierEvaluation < ngưỡng HOẶC thiếu KYB | Phát cảnh báo rủi ro cho Procurement Manager |
| HIGH | CRITICAL | Rủi ro nghiêm trọng / Vi phạm nặng | Sự cố chất lượng lớn HOẶC chứng chỉ pháp lý hết hạn | Đề xuất chuyển BuyerSupplier sang SUSPENDED (SM-10) |
| CRITICAL | HIGH | Khắc phục bước đầu | NCC nộp bổ sung hồ sơ & cam kết khắc phục | Giảm mức rủi ro sau tái thẩm định |
| HIGH | MEDIUM | Cải thiện KPI qua kỳ đánh giá mới | SupplierEvaluation kỳ mới đạt ngưỡng an toàn | Hạ cảnh báo rủi ro xuống mức trung bình |
| MEDIUM | LOW | Khôi phục hiệu suất ổn định | OTD >= 95% & lỗi đạt chuẩn | Đưa về theo dõi chuẩn |
| CRITICAL | RISK_MITIGATED_CLOSED | Đóng theo dõi sau xử lý /Blacklist | Chấm dứt hợp tác theo quyết định quản lý (SM-10) | Lưu hồ sơ rủi ro phục vụ kiểm toán |

**Bảng 661. Bảng chuyển trạng thái SM-21 – Phân tích Read Model và Xuất Báo cáo (Analytics Projection & Report Export State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| SYNCING | READY | Đồng bộ Kafka Read Model (cg-analytics) | Áp dụng xong batch event vào OLAP & check processed_events | Sẵn sàng phục vụ Dashboard API-ANA-001 (Redis TTL) |
| READY | STALE_REPLAYING | Phát hiện lệch số / Yêu cầu Replay | Rebalance consumer hoặc phát hiện sai lệch đối soát | Đánh dấu dữ liệu tạm thời cũ và chạy Replay Kafka |
| STALE_REPLAYING | READY | Hoàn tất bù dữ liệu đồng bộ | Offset Kafka khớp và đối soát chuẩn xác | Làm mới Cache Dashboard theo từng Tenant |
| READY | EXPORT_GENERATING | Yêu cầu xuất báo cáo (API-ANA-002) | Hợp lệ bộ lọc Tenant/Dept Scope & date_from <= date_to | Truy vấn Read Model tạo tệp CSV/XLSX/PDF |
| EXPORT_GENERATING | EXPORT_COMPLETED | Xuất tệp thành công | Đẩy tệp báo cáo an toàn qua luồng tải | Ghi Audit Log EXPORT_REPORT; trả tệp người dùng |
| EXPORT_GENERATING | EXPORT_FAILED | Quá thời gian / Lỗi xuất tệp | Tập dữ liệu vượt ngưỡng hoặc lỗi định dạng | Trả RFC 7807 giữ nguyên hệ thống ổn định |

---

<!-- pdf-page: 589 -->
#### [Trang 589 / 687]

**Bảng 662. Bảng chuyển trạng thái SM-22 – Đầu ra Trợ lý AI và Kiểm soát Con người (AI Analysis & Extraction Lifecycle State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| PENDING_PROCESS | COMPLETED_DRAFT | Suy luận AI / OCR thành công (API-AI-001..004) | Hợp lệ JSON Schema, đủ AI Quota & Scoped Tools hợp lệ | Lưu AIAnalysis/DocumentExtract ion kèm Citations; trừ Quota |
| PENDING_PROCESS | BLOCKED_OR_FAILED | Bị chặn chính sách / Lỗi nhà cung cấp | Hỏi vượt quyền (ERR-AI-001) HOẶC LLM lỗi/hết quota (ERR-AI-002) | Ghi AIModelUsage(BLOCKED_POLICY/PROVIDER_ERROR); báo an toàn |
| COMPLETED_DRAFT | PENDING_HUMAN_REVIEW | Hiển thị nhãn tham khảo cho người dùng | Luôn gắn cờ 'Nội dung AI gợi ý – chờ con người xác nhận' | Tuyệt đối KHÔNG tự ghi đè dữ liệu duyệt hay thanh toán |
| PENDING_HUMAN_REVIEW | ACCEPTED_BY_USER | Người dùng chấp nhận áp dụng nháp | Người có thẩm quyền chọn áp dụng vào form nháp PR/RFQ/Hóa đơn | Cập nhật user_feedback_status=ACCEPTED; ghi Audit |
| PENDING_HUMAN_REVIEW | DISMISSED_BY_USER | Người dùng bỏ qua gợi ý | Người dùng không dùng kết quả AI | Cập nhật user_feedback_status=DISMISSED |

**Bảng 663. Bảng chuyển trạng thái SM-23 – Sự kiện Webhook và Tích hợp Hệ thống (Webhook Event & Integration State Transitions)**


| Từ trạng thái | Sang trạng thái | Sự kiện kích hoạt (Trigger) | Điều kiện bảo vệ (Guard) | Hành động đi kèm (Action) |
| --- | --- | --- | --- | --- |
| RECEIVED | PROCESSING | Xác thực HMAC & Timestamp hợp lệ (API-PAY-004) | Integration ACTIVE & khớp X-Signature-HMAC | Lưu WebhookEvent chống trùng theo external_event_id |
| RECEIVED | DEDUPLICATED | Trùng external_event_id (BR-029) | Sự kiện đã từng xử lý thành công trước đó | Trả HTTP 200 Idempotent; không biến đổi dữ liệu |
| PROCESSING | PROCESSED | Xử lý cập nhật nghiệp vụ thành công | Thứ tự trạng thái hợp lệ với bản ghi thanh toán/ERP | Cập nhật Payment/Integration; phát AuditEventRecorded |
| PROCESSING | IGNORED_OUT_OF_ORDER | Bỏ qua sự kiện đến trễ thứ tự | Sự kiện cũ hơn trạng thái hiện tại trên hệ thống | Ghi log kiểm toán để truy vết; không ghi đè lùi |
| PROCESSING | FAILED_DLQ | Lỗi xử lý vượt ngưỡng Retry | Lỗi kết nối nội bộ / sai lệch dữ liệu bất thường | Đẩy RabbitMQ DLQ chờ Admin đối soát xử lý (API-AUD-002) |

---
