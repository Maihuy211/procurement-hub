# Chương 8. Xử lý đồng thời và nhất quán dữ liệu (Concurrency and Data Consistency)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `235` – `247`

---

<!-- pdf-page: 235 -->
#### [Trang 235 / 687]

# CHƯƠNG 8. XỬ LÝ ĐỒNG THỜI VÀ NHẤT QUÁN DỮ LIỆU (CONCURRENCY AND DATA CONSISTENCY)

## 8.1. Tổng quan (Overview)

Trong kiến trúc Microservices + Database per Service, không tồn tại một transaction ACID duy nhất bao trùm nhiều CSDL dịch vụ. Tranh chấp đồng thời (race condition) trên ngân sách, PR, báo giá, nhận hàng, thanh toán cộng thêm rủi ro trễ/lặp thông điệp Kafka & RabbitMQ đòi hỏi cơ chế kiểm soát nhất quán nghiêm ngặt.

Chương này quy định các nguyên tắc xử lý và 24 kịch bản bắt buộc (CONC-001..CONC-024).

## 8.2. Giao dịch cục bộ và ranh giới ACID (Local ACID Transactions)

Mỗi Microservice chỉ mở @Transactional cục bộ trên Logical PostgreSQL Database do mình sở hữu (Database per Service), tuyệt đối KHÔNG sử dụng Distributed 2-Phase Commit (2PC/XA). Tránh giữ Transaction mở khi gọi dịch vụ mạng bên ngoài (SMTP, LLM, Payment Gateway, Internal REST chậm); mọi đồng bộ bất đồng bộ sau commit phải đi qua bảng outbox_events trong cùng Local Transaction.

## 8.3. Kiểm soát cập nhật đồng thời (Concurrent Updates)

Hệ thống phân loại rõ hai chiến lược khóa: dùng Khóa lạc quan cho các biểu mẫu chỉnh sửa cấu hình/hồ sơ có tranh chấp thấp, và dùng Khóa bi quan kết hợp Idempotency Key cho các biến động số dư, phân bổ số lượng và chuyển trạng thái tài chính có tranh chấp cao.

## 8.4. Khóa lạc quan (Optimistic Locking)

Các thực thể chính (Tenant, User, BuyerSupplier, PurchaseRequisition, PurchaseOrder, Contract, SupplierInvoice, Payment, v.v.) mang cột version BIGINT. JPA tự động sinh mệnh đề UPDATE ... SET version = version + 1 WHERE id = ? AND version = ?. Nếu số dòng cập nhật bằng 0, hệ thống ném lỗi xung đột HTTP 409 (ERR-CONC-001) yêu cầu tải lại bản mới nhất.

## 8.5. Khóa bi quan (Pessimistic Locking)

Áp dụng SELECT ... FOR UPDATE (LockModeType.PESSIMISTIC_WRITE) với lock_timeout ngắn trên các điểm nóng tranh chấp: (1) Bảng budgets khi giữ chỗ/cam kết; (2) purchase_requisition_items khi tách PR;

(3) approval_requests khi duyệt bước; (4) rfqs khi chốt Award; (5) supplier_award_items khi tạo PO; (6) purchase_order_items khi tạo GR; (7) supplier_invoices khi phân bổ thanh toán.

## 8.6. Chống thao tác trùng (Idempotency)

Các API tạo hành động quan trọng (Submit PR, Approve, Submit Quotation, Create Award, Create PO, Create GR, Submit Invoice, Execute Payment) hỗ trợ/bắt buộc Header Idempotency-Key. Server lưu khóa kèm hash request và response trong bảng chuyên trách/cột idempotency_key có Unique Index theo Tenant để trả lại kết quả ban đầu nếu client retry, ngăn tuyệt đối tạo giao dịch lặp.

## 8.7. Ràng buộc duy nhất (Unique Constraints)

Cơ sở dữ liệu đóng vai trò chốt chặn cuối cùng (Final Safety Net) qua các ràng buộc UNIQUE ở mức schema:

UNIQUE(tenant_id, pr_number), UNIQUE(tenant_id, supplier_id, invoice_number) chống trùng hóa đơn, UNIQUE(quotation_id, version_number), UNIQUE(tenant_id, idempotency_key) trên thanh toán và UNIQUE(provider_code, external_event_id) trên Webhook.

---

<!-- pdf-page: 236 -->
#### [Trang 236 / 687]

## 8.8. Kiểm soát chuyển trạng thái (State Transition Control)

Mọi Aggregate Root cài đặt hàm chuyển trạng thái tập trung đối chiếu ma trận hợp lệ (SM-01..SM-10) ngay trong Domain Layer trước khi lưu DB; mọi chuyển trạng thái không hợp lệ (ví dụ sửa PR đang PENDING_APPROVAL, duyệt lại yêu cầu đã APPROVED, hủy PO đã có GR) bị từ chối tức thì với HTTP 409.

## 8.9. Xử lý thông điệp Kafka & RabbitMQ và Khử trùng Consumer (Broker Messaging & Deduplication)

Áp dụng hai cơ chế theo broker đã chốt: (1) Với Apache Kafka Event Streaming, Producer dùng Transactional Outbox bảo đảm không mất sự kiện sau DB commit; mọi Consumer bắt buộc chèn event_id vào bảng processed_events (UNIQUE(consumer_group, event_id)) trong cùng Transaction nghiệp vụ để chống trùng lặp khi Rebalance/Replay; (2) Với RabbitMQ Work Queues, Worker dùng Manual Acknowledgment, Prefetch giới hạn, Exponential Backoff Retry và định tuyến lỗi cứng về Dead Letter Queue (DLQ).

## 8.10. Xử lý Webhook trùng (Webhook Deduplication)

Mọi Webhook đến tại SVC-07 Finance Service được xác thực chữ ký HMAC trước, sau đó thực hiện ghi vào webhook_events với ràng buộc UNIQUE(provider_code, external_event_id). Nếu vi phạm trùng khóa, trả HTTP 200 OK xác nhận đã nhận và ghi trạng thái DEDUPLICATED mà không xử lý nghiệp vụ lần hai.

## 8.11. Thử lại và phục hồi lỗi phân tán (Retry and Distributed Recovery)

Khi gặp lỗi tạm thời (timeout Internal REST, SMTP, LLM, Deadlock cục bộ), dịch vụ áp dụng Retry Exponential Backoff + Jitter kèm Circuit Breaker. Đối với quy trình đa dịch vụ, trạng thái cuối cùng luôn hội tụ thông qua Saga Compensation hoặc Fallback Sync Verify (API-INT-008/009). Với Payment ở trạng thái PROCESSING quá ngưỡng chờ Webhook, job đối soát định kỳ chủ động truy vấn trạng thái cổng thanh toán.

## 8.12. Nhất quán cuối cùng và Transactional Outbox (Eventual Consistency & Outbox Pattern)

Nhất quán cuối cùng (Eventual Consistency) được áp dụng cho các luồng CQRS Read Projection (po_receiving_snapshots, po_match_snapshots, gr_accepted_snapshots, analytics_spend_projections), chỉ số KPI nhà cung cấp (SVC-02), gửi thông báo (SVC-09) và Audit Log tập trung (SVC-01). Bảng outbox_events tại từng Service Producer bảo đảm nguyên tử giữa ghi dữ liệu nghiệp vụ và phát sự kiện tới Kafka (xem kiến trúc chi tiết tại DIAG-MS-03, Chương 11).

## 8.13. Điều phối Saga và Bù trừ giao dịch (Distributed Saga Pattern & Compensation)

Hệ thống chỉ áp dụng Saga khi quy trình liên quan nhiều Microservices có cam kết tài nguyên hoặc trạng thái cần hoàn tác (không áp dụng máy móc cho thao tác đọc hay CRUD đơn lẻ). Các Saga đã xác định gồm: SAGA-01 (PR Submit -> Giữ chỗ Ngân sách), SAGA-02 (Supplier Award -> Cam kết Ngân sách -> Tạo PO & Bù trừ), SAGA-03 (GR Accepted -> Projection & REST Verify 3-Way Match) và SAGA-04 (Thanh toán ACID nội bộ tại Finance & Outbox), minh họa chi tiết tại DIAG-MS-04 (Chương 11).

## 8.14. Phân tích chi tiết 24 tình huống đồng thời và nhất quán phân tán (Detailed Concurrency & Distributed Scenarios)

Bảng đặc tả dưới đây phân tích đầy đủ 24 kịch bản xung đột đồng thời, giao dịch phân tán, khử trùng Kafka/RabbitMQ và bất biến nghiệp vụ (CONC-001..CONC-024):

---

<!-- pdf-page: 237 -->
#### [Trang 237 / 687]

**Bảng 125. Đặc tả xử lý đồng thời CONC-001 – Hai nhân viên cùng gửi PR (hoặc double-click nút Submit PR) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-001 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-001 |
| Mô tả tình huống (Scenario) | Hai nhân viên cùng gửi PR (hoặc double-click nút Submit PR) |
| Nguyên nhân gốc rễ (Root Cause) | Người dùng nhấn gửi hai lần liên tiếp hoặc hai phiên đồng thời gửi cùng một PR từ trạng thái DRAFT. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | purchase_requisitions, approval_requests, budget_transactions |
| Bất biến nghiệp vụ (Business Invariant) | Mỗi PR chỉ được kích hoạt tối đa 01 ApprovalRequest đang hoạt động và chỉ giữ chỗ (Reserve) ngân sách đúng 01 lần. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Sử dụng Optimistic Locking (cột version trên purchase_requisitions) + kiểm tra trạng thái DRAFT/RETURNED_FOR_REVISION trong Transaction + Idempotency-Key ở API Submit PR. |
| Kết quả Thành công / Thất bại (Outcome) | Yêu cầu đầu tiên chuyển PR sang PENDING_APPROVAL và tăng version; yêu cầu thứ hai thất bại với HTTP 409 Conflict (ERR-CONC-001) hoặc trả về kết quả Idempotent ban đầu. |
| Nhật ký kiểm toán (Audit Log) | Ghi 01 bản ghi Audit Log PR_SUBMITTED duy nhất; yêu cầu xung đột ghi cảnh báo mức INFO/WARN không làm biến đổi dữ liệu. |
| Test Case liên quan (Related Test Case) | TC-CONC-001 |

**Bảng 126. Đặc tả xử lý đồng thời CONC-002 – Hai người cùng phê duyệt một bước của PR (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-002 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-002 |
| Mô tả tình huống (Scenario) | Hai người cùng phê duyệt một bước của PR |
| Nguyên nhân gốc rễ (Root Cause) | Trong bước phê duyệt có cơ chế ANY_ONE (một trong nhiều người duyệt) hoặc cùng một người mở hai tab phê duyệt đồng thời. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | approval_requests, approval_assignees, approval_actions, purchase_requisitions |
| Bất biến nghiệp vụ (Business Invariant) | Một bước chỉ được quyết định 01 lần; không được ghi nhận 02 quyết định trái ngược hoặc tiến nhảy 02 bước liên tiếp. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Transaction mức READ_COMMITTED kết hợp Pessimistic Locking (SELECT ... FOR UPDATE) trên dòng approval_requests và kiểm tra approval_assignees.status = PENDING. |
| Kết quả Thành công / Thất bại (Outcome) | Thao tác đến trước hoàn tất quyết định bước, đóng các approval_assignees còn lại của bước đó; thao tác sau nhận HTTP 409 (ERR-APR-002: Bước phê duyệt đã được xử lý). |
| Nhật ký kiểm toán (Audit Log) | Ghi 01 bản ghi ApprovalAction thành công; nỗ lực thứ hai không tạo bản ghi trùng. |
| Test Case liên quan (Related Test Case) | TC-CONC-002 |

**Bảng 127. Đặc tả xử lý đồng thời CONC-003 – PR bị chỉnh sửa trong lúc đang chờ phê duyệt (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-003 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-003 |
| Mô tả tình huống (Scenario) | PR bị chỉnh sửa trong lúc đang chờ phê duyệt |
| Nguyên nhân gốc rễ (Root Cause) | Requester cố tình gọi API cập nhật mặt hàng hoặc số tiền PR trong khi Approver đang xem xét để duyệt phiên bản cũ. |

---

<!-- pdf-page: 238 -->
#### [Trang 238 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-003 |
| --- | --- |
| Dữ liệu bị ảnh hưởng (Affected Tables) | purchase_requisitions, purchase_requisition_items, approval_requests |
| Bất biến nghiệp vụ (Business Invariant) | PR đang ở trạng thái PENDING_APPROVAL tuyệt đối bất biến (immutable) trừ khi được thu hồi (Withdraw) hoặc trả về chỉnh sửa (Return for Revision). |
| Cơ chế kiểm soát Backend (Backend Mechanism) | State Transition Guard tại Domain Layer chặn mọi lệnh UPDATE khi status != DRAFT && status != RETURNED_FOR_REVISION kết hợp Optimistic Locking (version). |
| Kết quả Thành công / Thất bại (Outcome) | API cập nhật trả về HTTP 409 (ERR-PR-003); quy trình phê duyệt không bị sai lệch dữ liệu giữa lúc xem và lúc bấm Duyệt. |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log PR_UPDATE_BLOCKED_IN_APPROVAL kèm user_id và pr_id. |
| Test Case liên quan (Related Test Case) | TC-CONC-003 |

**Bảng 128. Đặc tả xử lý đồng thời CONC-004 – Hai yêu cầu mua hàng cùng sử dụng phần ngân sách còn lại (Cross-Service Sync Reserve) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-004 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-004 |
| Mô tả tình huống (Scenario) | Hai yêu cầu mua hàng cùng sử dụng phần ngân sách còn lại (Cross-Service Sync Reserve) |
| Nguyên nhân gốc rễ (Root Cause) | Phòng ban còn 50 triệu VND trong kỳ ngân sách tại db_finance; PR-A (40 triệu) và PR-B (35 triệu) từ Procurement Service gửi giữ chỗ ngân sách tới Finance Service cùng thời điểm. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | db_finance.budgets, db_finance.budget_transactions, db_procurement.purchase_requisitions |
| Bất biến nghiệp vụ (Business Invariant) | Tổng reserved + committed + consumed <= allocated tại db_finance; PR bị từ chối hoặc hoàn tác Approval phải bù trừ RELEASE_RESERVE đúng 1 lần. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Procurement gọi API đồng bộ idempotent (API-INT-010) tới Finance Service; Finance thực hiện SELECT * FROM budgets WHERE id = ? FOR UPDATE trong transaction ngắn kèm bảng idempotency_keys (SAGA-01). |
| Kết quả Thành công / Thất bại (Outcome) | Giao dịch đầu giữ chỗ 40 triệu thành công (còn 10 triệu); giao dịch thứ hai nhận HTTP 422 (ERR-BUD-001); nếu bước Approval sau lỗi sẽ bù trừ hoàn trả ngân sách. |
| Nhật ký kiểm toán (Audit Log) | Ghi BudgetTransaction(RESERVE) tại db_finance và phát AuditEventRecorded qua Kafka ph.audit.events. |
| Test Case liên quan (Related Test Case) | TC-CONC-004 |

**Bảng 129. Đặc tả xử lý đồng thời CONC-005 – Hai nhân viên mua sắm cùng tạo RFQ từ một PR (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-005 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-005 |
| Mô tả tình huống (Scenario) | Hai nhân viên mua sắm cùng tạo RFQ từ một PR |
| Nguyên nhân gốc rễ (Root Cause) | Hai Procurement Officer cùng thao tác tạo RFQ cho toàn bộ số lượng của cùng một dòng PR đã duyệt. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | purchase_requisition_items, rfqs, rfq_items |

---

<!-- pdf-page: 239 -->
#### [Trang 239 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-005 |
| --- | --- |
| Bất biến nghiệp vụ (Business Invariant) | Tổng rfq_allocated_qty + direct_po_qty trên mỗi PurchaseRequisitionItem không được vượt quá approved_qty của dòng PR đó. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Áp dụng SELECT ... FOR UPDATE trên các dòng purchase_requisition_items liên quan khi xác nhận phân bổ sang RFQ/PO. |
| Kết quả Thành công / Thất bại (Outcome) | Giao dịch đầu cập nhật allocated_qty và tạo RFQ thành công; giao dịch sau kiểm tra remaining_qty < requested_qty và báo lỗi HTTP409 (ERR-PR-004: Số lượng PR đã được phân bổ). |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log RFQ_CREATED_FROM_PR liên kết chính xác pr_item_id. |
| Test Case liên quan (Related Test Case) | TC-CONC-005 |

**Bảng 130. Đặc tả xử lý đồng thời CONC-006 – Nhà cung cấp gửi báo giá nhiều lần (retry hoặc cập nhật sát giờ đóng) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-006 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-006 |
| Mô tả tình huống (Scenario) | Nhà cung cấp gửi báo giá nhiều lần (retry hoặc cập nhật sát giờ đóng) |
| Nguyên nhân gốc rễ (Root Cause) | Supplier bấm Submit liên tiếp do mạng chậm hoặc gửi bản chỉnh sửa khi RFQ sắp hết hạn. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | quotations, quotation_versions, quotation_items |
| Bất biến nghiệp vụ (Business Invariant) | Mỗi lần gửi hợp lệ tạo tối đa một QuotationVersion tăng tuần tự (1, 2, ...), và tuyệt đối từ chối nếu now() > rfq.deadline. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Kiểm tra Idempotency-Key cho retry mạng + khóa bi quan trên bản ghi quotations + ràng buộc UNIQUE(quotation_id, version_number) + kiểm tra thời gian máy chủ UTC trên dòng rfqs. |
| Kết quả Thành công / Thất bại (Outcome) | Retry trùng Idempotency Key trả về cùng response cũ; cập nhật mới hợp lệ tạo version mới; gửi sau deadline bị chặn với HTTP 422 (ERR-RFQ-002). |
| Nhật ký kiểm toán (Audit Log) | Lưu đủ lịch sử phiên bản QuotationVersion và Audit Log QUOTATION_SUBMITTED / QUOTATION_REVISED. |
| Test Case liên quan (Related Test Case) | TC-CONC-006 |

**Bảng 131. Đặc tả xử lý đồng thời CONC-007 – Báo giá thay đổi trong khi Buyer đang đánh giá (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-007 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-007 |
| Mô tả tình huống (Scenario) | Báo giá thay đổi trong khi Buyer đang đánh giá |
| Nguyên nhân gốc rễ (Root Cause) | Một RFQ đã chuyển sang giai đoạn đánh giá hoặc gia hạn, nhân viên đánh giá đang chấm điểm trên phiên bản báo giá cũ. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | rfqs, quotations, quotation_versions, quotation_evaluations |
| Bất biến nghiệp vụ (Business Invariant) | Chỉ được chấm điểm khi RFQ ở trạng thái CLOSED/EVALUATING (lúc này Supplier bị khóa sửa/rút báo giá); nếu RFQ được mở lại/gia hạn, điểm chấm cũ bị đánh dấu STALE. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | State Machine khóa hoàn toàn thao tác nộp/sửa/rút báo giá khi rfq.status IN ('CLOSED','EVALUATING','AWARDED') + lưu quotation_version_id cụ thể trong bảng quotation_evaluations. |

---

<!-- pdf-page: 240 -->
#### [Trang 240 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-007 |
| --- | --- |
| Kết quả Thành công / Thất bại (Outcome) | Supplier không thể sửa báo giá sau khi đóng RFQ; Buyer luôn chấm điểm trên đúng quotation_version_id bất biến. |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log RFQ_CLOSED_FOR_EVALUATION và lưu tham chiếu quotation_version_id trong mỗi đánh giá. |
| Test Case liên quan (Related Test Case) | TC-CONC-007 |

**Bảng 132. Đặc tả xử lý đồng thời CONC-008 – Hai người cùng lựa chọn nhà cung cấp (Supplier Award) cho một RFQ (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-008 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-008 |
| Mô tả tình huống (Scenario) | Hai người cùng lựa chọn nhà cung cấp (Supplier Award) cho một RFQ |
| Nguyên nhân gốc rễ (Root Cause) | Hai cán bộ mua sắm cùng bấm chốt trao thầu cho hai nhà cung cấp khác nhau trên cùng một RFQ. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | rfqs, supplier_awards, supplier_award_items |
| Bất biến nghiệp vụ (Business Invariant) | Mỗi RFQ chỉ được có 01 bộ kết quả trao thầu hiệu lực (tổng tỷ lệ/số lượng trao cho từng dòng RFQ không vượt 100% nhu cầu). |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Khóa bi quan SELECT ... FOR UPDATE trên dòng rfqs khi tạo/duyệt SupplierAward + kiểm tra rfq.status == EVALUATING + Unique Index phần tử active. |
| Kết quả Thành công / Thất bại (Outcome) | Giao dịch đầu tạo Award và chuyển RFQ sang AWARDED (hoặc khóa đợi duyệt Award); giao dịch thứ hai nhận HTTP 409 (ERR-EVAL-001). |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log SUPPLIER_AWARD_CREATED và khóa đánh giá tiếp theo. |
| Test Case liên quan (Related Test Case) | TC-CONC-008 |

**Bảng 133. Đặc tả xử lý đồng thời CONC-009 – Hai người cùng tạo PO từ cùng một kết quả Award (Cross-Service Order-Procurement Allocation) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-009 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-009 |
| Mô tả tình huống (Scenario) | Hai người cùng tạo PO từ cùng một kết quả Award (Cross-Service Order-Procurement Allocation) |
| Nguyên nhân gốc rễ (Root Cause) | Hai Procurement Officer cùng bấm tạo PO ở Order Service cho cùng dòng supplier_award_item_id nằm tại Procurement Service. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | db_procurement.supplier_award_items, db_order.purchase_orders, db_order.purchase_order_items |
| Bất biến nghiệp vụ (Business Invariant) | Tổng số lượng tạo PO không vượt quá awarded_qty; nếu ghi PO trong db_order thất bại, lượng phân bổ tại db_procurement phải được hoàn trả. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Order Service gọi API nội bộ khóa phân bổ (API-INT-005 kèm Idempotency-Key), Procurement dùng SELECT ... FOR UPDATE trên supplier_award_items; nếu bước sau lỗi, thực thi Saga Compensation hoàn tác (SAGA-02). |
| Kết quả Thành công / Thất bại (Outcome) | Giao dịch đầu sinh PO và cam kết giữ lượng trao thầu thành công; giao dịch sau nhận HTTP 409 (ERR-PO-001). |
| Nhật ký kiểm toán (Audit Log) | Ghi Outbox POIssued tại Order Service và AuditEventRecorded qua Kafka. |
| Test Case liên quan (Related Test Case) | TC-CONC-009 |

---

<!-- pdf-page: 241 -->
#### [Trang 241 / 687]

**Bảng 134. Đặc tả xử lý đồng thời CONC-010 – PO bị sửa đồng thời bởi hai người hoặc Supplier vừa xác nhận khi Buyer đang sửa (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-010 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-010 |
| Mô tả tình huống (Scenario) | PO bị sửa đồng thời bởi hai người hoặc Supplier vừa xác nhận khi Buyer đang sửa |
| Nguyên nhân gốc rễ (Root Cause) | Buyer đang tạo phiên bản chỉnh sửa (PO Revision) trong khi Supplier bấm xác nhận phiên bản PO cũ. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | purchase_orders, purchase_order_items, purchase_order_revisions |
| Bất biến nghiệp vụ (Business Invariant) | Supplier chỉ được xác nhận đúng current_revision_number của PO; hai chỉnh sửa đồng thời không được ghi đè nhau. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Optimistic Locking (version trên purchase_orders) + bắt buộc truyền expected_revision_number trong API Supplier Acknowledge PO. |
| Kết quả Thành công / Thất bại (Outcome) | Nếu PO vừa chuyển revision mới, yêu cầu xác nhận bản cũ bị từ chối HTTP 409 (ERR-PO-002: PO đã được cập nhật phiên bản mới, vui lòng xem lại). |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log PO_REVISION_CREATED và PO_ACKNOWLEDGED theo từng revision_number. |
| Test Case liên quan (Related Test Case) | TC-CONC-010 |

**Bảng 135. Đặc tả xử lý đồng thời CONC-011 – Hai nhân viên kho cùng lập Phiếu nhận hàng cho cùng một PO (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-011 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-011 |
| Mô tả tình huống (Scenario) | Hai nhân viên kho cùng lập Phiếu nhận hàng cho cùng một PO |
| Nguyên nhân gốc rễ (Root Cause) | Kho nhận hàng hai cổng cùng lúc hoặc nhập liệu trùng cho cùng một đợt giao hàng của PO có số lượng đặt là 100. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | purchase_orders, purchase_order_items, goods_receipts, goods_receipt_items |
| Bất biến nghiệp vụ (Business Invariant) | Tổng số lượng đã nhận đang chờ QC + đã chấp nhận trên mỗi purchase_order_item không vượt quá ordered_qty (trừ dung sai cấu hình nếu có). |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Khóa bi quan SELECT ... FOR UPDATE trên các dòng purchase_order_items thuộc PO khi xác nhận tạo/gửi Phiếu nhận hàng. |
| Kết quả Thành công / Thất bại (Outcome) | Giao dịch đầu giữ chỗ phần số lượng nhận; giao dịch sau kiểm tra số lượng còn lại khả dụng trước khi ghi, tránh nhận trùng hai lần cùng một lô. |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log GR_CREATED gắn po_id và từng po_item_id. |
| Test Case liên quan (Related Test Case) | TC-CONC-011 |

**Bảng 136. Đặc tả xử lý đồng thời CONC-012 – Số lượng nhận vượt số lượng đặt trên PO (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-012 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-012 |
| Mô tả tình huống (Scenario) | Số lượng nhận vượt số lượng đặt trên PO |
| Nguyên nhân gốc rễ (Root Cause) | Nhân viên kho nhập số lượng nhận là 60 trong khi PO đặt 100 và đã nhận trước đó 50 (chỉ còn 50). |

---

<!-- pdf-page: 242 -->
#### [Trang 242 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-012 |
| --- | --- |
| Dữ liệu bị ảnh hưởng (Affected Tables) | purchase_order_items, goods_receipt_items |
| Bất biến nghiệp vụ (Business Invariant) | Với mọi po_item, received_pending_qc_qty + accepted_qty <= ordered_qty * (1 + over_delivery_tolerance_pct) (mặc định tolerance = 0%). |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Domain Validation + Pessimistic Lock trên purchase_order_items tại thời điểm tạo/confirm GR. |
| Kết quả Thành công / Thất bại (Outcome) | Từ chối tạo/xác nhận GR với HTTP 422 (ERR-GR-001: Số lượng nhận vượt quá số lượng còn lại của PO). |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log cảnh báo từ chối vượt lượng nhận. |
| Test Case liên quan (Related Test Case) | TC-CONC-012 |

**Bảng 137. Đặc tả xử lý đồng thời CONC-013 – Hai nhân viên tài chính cùng xử lý/đối chiếu một Supplier Invoice (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-013 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-013 |
| Mô tả tình huống (Scenario) | Hai nhân viên tài chính cùng xử lý/đối chiếu một Supplier Invoice |
| Nguyên nhân gốc rễ (Root Cause) | Finance Officer A bấm 'Chấp nhận sai lệch / Phê duyệt hóa đơn' trong khi Finance Officer B bấm 'Từ chối hóa đơn'. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | supplier_invoices, invoice_matchings |
| Bất biến nghiệp vụ (Business Invariant) | Một hóa đơn chỉ chuyển trạng thái hợp lệ theo State Machine tuần tự, không cho phép vừa Approved vừa Rejected. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Optimistic Locking (version) kết hợp State Transition Guard trong transaction DB. |
| Kết quả Thành công / Thất bại (Outcome) | Người thao tác sau nhận HTTP 409 (ERR-INV-002: Trạng thái hóa đơn đã thay đổi bởi phiên khác). |
| Nhật ký kiểm toán (Audit Log) | Ghi 01 Audit Log duy nhất phản ánh quyết định thắng cuối cùng. |
| Test Case liên quan (Related Test Case) | TC-CONC-013 |

**Bảng 138. Đặc tả xử lý đồng thời CONC-014 – Tạo thanh toán trùng cho một hóa đơn (hoặc thanh toán vượt số dư nợ) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-014 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-014 |
| Mô tả tình huống (Scenario) | Tạo thanh toán trùng cho một hóa đơn (hoặc thanh toán vượt số dư nợ) |
| Nguyên nhân gốc rễ (Root Cause) | Hai Finance Officer cùng lập PaymentRequest 100% giá trị hóa đơn hoặc double-click nút Thanh toán. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | supplier_invoices, payment_requests, payments, payment_allocations |
| Bất biến nghiệp vụ (Business Invariant) | Tổng allocated_amount của các Payment đang PENDING_APPROVAL / APPROVED / PROCESSING / SUCCEEDED cho một hóa đơn không được vượt quá invoice.total_amount. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Pessimistic Lock (SELECT ... FOR UPDATE) trên supplier_invoices khi khởi tạo/duyệt Payment + Idempotency-Key bắt buộc trên endpoint POST /payments. |
| Kết quả Thành công / Thất bại (Outcome) | Yêu cầu thứ hai bị chặn với HTTP 409 (ERR-PAY-001: Hóa đơn đã được phân bổ hết số dư chờ thanh toán) hoặc trả lại response idempotent. |

---

<!-- pdf-page: 243 -->
#### [Trang 243 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-014 |
| --- | --- |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log PAYMENT_INITIATED với idempotency_key duy nhất. |
| Test Case liên quan (Related Test Case) | TC-CONC-014 |

**Bảng 139. Đặc tả xử lý đồng thời CONC-015 – Webhook kết quả thanh toán từ cổng ngoài gửi lặp nhiều lần (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-015 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-015 |
| Mô tả tình huống (Scenario) | Webhook kết quả thanh toán từ cổng ngoài gửi lặp nhiều lần |
| Nguyên nhân gốc rễ (Root Cause) | Cổng thanh toán / Ngân hàng gửi lại cùng một Webhook payment.succeeded 3 lần do timeout mạng phía đối tác. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | webhook_events, payments, supplier_invoices, budget_transactions |
| Bất biến nghiệp vụ (Business Invariant) | Một sự kiện Webhook có cùng external_event_id chỉ được xử lý nghiệp vụ đúng 01 lần (Exactly-Once Effect). |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Bảng webhook_events có ràng buộc UNIQUE(provider_code, external_event_id); chèn trước khi xử lý; nếu trùng trả HTTP 200OK (acknowledged) và bỏ qua không cộng tiền/đổi trạng thái lần nữa. |
| Kết quả Thành công / Thất bại (Outcome) | Lần 1 cập nhật Payment = SUCCEEDED và Invoice = PAID; lần 2 và 3 bỏ qua an toàn, không ghi trùng giao dịch tài chính. |
| Nhật ký kiểm toán (Audit Log) | Lưu đủ trạng thái DEDUPLICATED trong webhook_events. |
| Test Case liên quan (Related Test Case) | TC-CONC-015 |

**Bảng 140. Đặc tả xử lý đồng thời CONC-016 – Webhook thanh toán đến sai thứ tự (ví dụ: SUCCEEDED đến trước hoặc FAILED đến sau SUCCEEDED) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-016 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-016 |
| Mô tả tình huống (Scenario) | Webhook thanh toán đến sai thứ tự (ví dụ: SUCCEEDED đến trước hoặc FAILED đến sau SUCCEEDED) |
| Nguyên nhân gốc rễ (Root Cause) | Do độ trễ mạng, Webhook FAILED phát sinh lúc 10:00:01 đến sau Webhook SUCCEEDED của lần thử lại lúc 10:00:05. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | payments, webhook_events, supplier_invoices |
| Bất biến nghiệp vụ (Business Invariant) | Trạng thái SUCCEEDED là trạng thái chốt giao dịch; sự kiện FAILED cũ hơn không được phép ghi đè ngược SUCCEEDED thành FAILED. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Lưu event_timestamp / sequence_number của Webhook + State Machine Guard chỉ cho phép chuyển tiến từ PROCESSING -> SUCCEEDED/FAILED và khóa lùi trạng thái. |
| Kết quả Thành công / Thất bại (Outcome) | Webhook đến trễ/lạc thứ tự bị đánh dấu IGNORED_OUT_OF_ORDER trong webhook_events, bảo toàn trạng thái SUCCEEDED. |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log cảnh báo WEBHOOK_OUT_OF_ORDER_IGNORED. |
| Test Case liên quan (Related Test Case) | TC-CONC-016 |

**Bảng 141. Đặc tả xử lý đồng thời CONC-017 – Người dùng bị thu hồi quyền hoặc vô hiệu hóa trong khi đang giữ phiên JWT (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-017 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-017 |

---

<!-- pdf-page: 244 -->
#### [Trang 244 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-017 |
| --- | --- |
| Mô tả tình huống (Scenario) | Người dùng bị thu hồi quyền hoặc vô hiệu hóa trong khi đang giữ phiên JWT |
| Nguyên nhân gốc rễ (Root Cause) | Company Admin thu hồi vai trò Approver hoặc khóa tài khoản nhân viên A, nhưng nhân viên A vẫn giữ Access Token JWT còn hạn 10 phút và bấm Duyệt PR. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | users, user_roles, user_sessions, approval_requests |
| Bất biến nghiệp vụ (Business Invariant) | Người dùng bị vô hiệu hóa hoặc mất quyền phải bị chặn ngay lập tức ở các thao tác ghi/nhạy cảm, không chờ Access Token hết hạn. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Khi thay đổi vai trò/trạng thái user, cập nhật auth_version (hoặc blacklist/invalidate Redis cache quyền perm:user:{id}) -> Filter bảo mật đối chiếu token.auth_version == current_auth_version trong Redis/DB trước khi ủy quyền. |
| Kết quả Thành công / Thất bại (Outcome) | Yêu cầu sử dụng token cũ bị từ chối tức thì với HTTP 401/403 (ERR-AUTH-004: Quyền hạn hoặc trạng thái phiên đã thay đổi). |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log UNAUTHORIZED_REVOKED_SESSION_ATTEMPT. |
| Test Case liên quan (Related Test Case) | TC-CONC-017 |

**Bảng 142. Đặc tả xử lý đồng thời CONC-018 – AI xử lý/trích xuất tài liệu trong khi tài liệu nguồn bị xóa hoặc thay đổi phiên bản (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-018 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-018 |
| Mô tả tình huống (Scenario) | AI xử lý/trích xuất tài liệu trong khi tài liệu nguồn bị xóa hoặc thay đổi phiên bản |
| Nguyên nhân gốc rễ (Root Cause) | AI Service đang chạy OCR/phân tích cho DocumentVersion v1 thì người dùng tải lên DocumentVersion v2 hoặc xóa nháp tài liệu. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | documents, document_versions, document_extractions, ai_analyses |
| Bất biến nghiệp vụ (Business Invariant) | Kết quả trích xuất AI luôn gắn chặt với document_version_id bất biến và chỉ áp dụng lên bản ghi nghiệp vụ nếu phiên bản đó vẫn là phiên bản hiện hành. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Worker AI đọc theo document_version_id bất biến; trước khi ghi kết quả gợi ý vào Draft Invoice/Contract, kiểm tra document.current_version_id == job.document_version_id && deleted_at IS NULL. |
| Kết quả Thành công / Thất bại (Outcome) | Nếu tài liệu đã đổi version mới, kết quả cũ được lưu ở trạng thái SUPERSEDED và không ghi đè dữ liệu mới của người dùng. |
| Nhật ký kiểm toán (Audit Log) | Lưu document_version_id trong ai_analyses và document_extractions. |
| Test Case liên quan (Related Test Case) | TC-CONC-018 |

**Bảng 143. Đặc tả xử lý đồng thời CONC-019 – Tenant bị tạm ngừng (Suspended) trong lúc người dùng của Tenant đang thao tác (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-019 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-019 |
| Mô tả tình huống (Scenario) | Tenant bị tạm ngừng (Suspended) trong lúc người dùng của Tenant đang thao tác |
| Nguyên nhân gốc rễ (Root Cause) | Platform Admin chuyển trạng thái Tenant X sang SUSPENDED trong khi nhân viên của Tenant X đang gửi PR hoặc phát hành PO. |

---

<!-- pdf-page: 245 -->
#### [Trang 245 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-019 |
| --- | --- |
| Dữ liệu bị ảnh hưởng (Affected Tables) | tenants, all_tenant_scoped_tables |
| Bất biến nghiệp vụ (Business Invariant) | Ngay khi Tenant chuyển SUSPENDED, mọi thao tác ghi và truy cập API nghiệp vụ của Tenant X phải bị chặn nhất quán. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Tenant Context Filter đọc trạng thái Tenant từ Redis cache (được invalidate tức thì khi Platform Admin đổi trạng thái Tenant) và kiểm tra tenant.status == ACTIVE trước khi vào Controller/Application Service. |
| Kết quả Thành công / Thất bại (Outcome) | Mọi request đang gửi sau thời điểm suspend bị chặn với HTTP 403 (ERR-PLAT-002: Tổ chức đang bị tạm ngừng hoạt động); giao dịch DB đang dở được rollback sạch. |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log TENANT_SUSPENDED ở mức Platform và từ chối truy cập tương ứng. |
| Test Case liên quan (Related Test Case) | TC-CONC-019 |

**Bảng 144. Đặc tả xử lý đồng thời CONC-020 – Hai thao tác cập nhật cùng một bản ghi Supplier / BuyerSupplier đồng thời (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-020 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-020 |
| Mô tả tình huống (Scenario) | Hai thao tác cập nhật cùng một bản ghi Supplier / BuyerSupplier đồng thời |
| Nguyên nhân gốc rễ (Root Cause) | Supplier tự cập nhật địa chỉ/tài liệu trên Supplier Portal đồng thời Procurement Manager của Buyer A phê duyệt trạng thái BuyerSupplier từ PENDING_APPROVAL sang APPROVED. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | db_supplier.suppliers, db_supplier.buyer_suppliers, db_supplier.supplier_documents |
| Bất biến nghiệp vụ (Business Invariant) | Thông tin định danh chung (suppliers) tách biệt thực thể khỏi trạng thái quan hệ riêng (buyer_suppliers); cập nhật đồng thời trên cùng một bảng không làm mất dữ liệu lẫn nhau. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Tách bảng suppliers (version) và buyer_suppliers (version riêng) bên trong db_supplier (cách ly khỏi Identity Service); áp dụng Optimistic Locking độc lập trên từng bảng. |
| Kết quả Thành công / Thất bại (Outcome) | Thao tác của Supplier cập nhật suppliers và thao tác duyệt của Buyer A cập nhật buyer_suppliers đều thành công độc lập; nếu hai người cùng sửa buyer_suppliers của Buyer A thì người sau nhận HTTP 409. |
| Nhật ký kiểm toán (Audit Log) | Ghi Audit Log tách biệt SUPPLIER_PROFILE_UPDATED và BUYER_SUPPLIER_STATUS_CHANGED đẩy qua ph.audit.events. |
| Test Case liên quan (Related Test Case) | TC-CONC-020 |

**Bảng 145. Đặc tả xử lý đồng thời CONC-021 – Sự kiện Apache Kafka gửi lặp nhiều lần tới nhiều Consumer Group (Duplicate Kafka Events) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-021 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-021 |
| Mô tả tình huống (Scenario) | Sự kiện Apache Kafka gửi lặp nhiều lần tới nhiều Consumer Group (Duplicate Kafka Events) |
| Nguyên nhân gốc rễ (Root Cause) | Kafka Broker tái giao (re-deliver) cùng một sự kiện POIssued hoặc PaymentSucceeded do Consumer Rebalance hoặc timeout commit offset. |

---

<!-- pdf-page: 246 -->
#### [Trang 246 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-021 |
| --- | --- |
| Dữ liệu bị ảnh hưởng (Affected Tables) | processed_events (mọi Consumer DB), db_finance.po_match_snapshots, db_analytics.analytics_spend_projections |
| Bất biến nghiệp vụ (Business Invariant) | Mỗi (consumer_group, event_id) chỉ được biến đổi trạng thái nghiệp vụ đúng 01 lần (Idempotent Consumer Processing). |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Consumer mở ACID Transaction cục bộ, thực thi INSERT INTO processed_events(consumer_group, event_id, ...) với ràng buộc UNIQUE(consumer_group, event_id) trước khi cộng dồn số liệu hoặc cập nhật Snapshot. |
| Kết quả Thành công / Thất bại (Outcome) | Lần xử lý đầu thành công và commit Offset; mọi lần re-deliver trùng event_id vi phạm Unique Constraint nên bỏ qua sạch sẽ, ACK Offset bình thường không đẩy nhầm sang DLT. |
| Nhật ký kiểm toán (Audit Log) | Ghi log debug deduplicated và metric Prometheus kafka_consumer_dedup_total. |
| Test Case liên quan (Related Test Case) | TC-DIST-001 |

**Bảng 146. Đặc tả xử lý đồng thời CONC-022 – Sự kiện Kafka đến lệch thứ tự hoặc trễ giữa các Service (Out-of-Order & Eventual Consistency) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-022 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-022 |
| Mô tả tình huống (Scenario) | Sự kiện Kafka đến lệch thứ tự hoặc trễ giữa các Service (Out-of-Order & Eventual Consistency) |
| Nguyên nhân gốc rễ (Root Cause) | Finance Service nhận sự kiện PORevised (rev=2) trước hoặc chưa kịp nhận sự kiện GRConfirmed mới nhất từ Warehouse Service khi Kế toán vừa mở hóa đơn đối chiếu. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | db_finance.po_match_snapshots, db_finance.gr_accepted_snapshots, db_warehouse.po_receiving_snapshots |
| Bất biến nghiệp vụ (Business Invariant) | Không bao giờ để sự kiện cũ ghi đè lùi phiên bản mới hơn; thanh toán cuối cùng phải đối chiếu đúng số liệu mới nhất. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Snapshot lưu cột revision_number & synced_at (chặn cập nhật nếu event.revision < snapshot.revision); đồng thời trước bước phê duyệt chi/thanh toán, Finance Service gọi API Verify tức thời sang Order & Warehouse (API-INT-008/009). |
| Kết quả Thành công / Thất bại (Outcome) | Sự kiện lỗi thời bị bỏ qua hoặc giữ đúng revision mới nhất; Finance phát hiện ngay số lượng cập nhật mới qua REST Verify nếu Kafka lag. |
| Nhật ký kiểm toán (Audit Log) | Ghi trace CORRELATION_ID kiểm chứng đồng bộ snapshot và REST reconciliation. |
| Test Case liên quan (Related Test Case) | TC-DIST-002 |

**Bảng 147. Đặc tả xử lý đồng thời CONC-023 – Lỗi Worker tiêu thụ hàng đợi RabbitMQ giữa chừng hoặc gửi trùng Command (RabbitMQ Consumer Failure) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-023 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-023 |
| Mô tả tình huống (Scenario) | Lỗi Worker tiêu thụ hàng đợi RabbitMQ giữa chừng hoặc gửi trùng Command (RabbitMQ Consumer Failure) |
| Nguyên nhân gốc rễ (Root Cause) | Worker gửi Email/OCR của Notification Service hoặc AI Service bị ngắt kết nối SMTP/LLM giữa chừng khi đang xử lý bản tin trên RabbitMQ. |

---

<!-- pdf-page: 247 -->
#### [Trang 247 / 687]


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-023 |
| --- | --- |
| Dữ liệu bị ảnh hưởng (Affected Tables) | RabbitMQ queues (q.notifications.email, q.ai.ocr.commands), processed_events, ai_service.document_extractions |
| Bất biến nghiệp vụ (Business Invariant) | Tác vụ nền không được mất âm thầm khi Worker crash và không gửi trùng email/OCR nếu bản tin đã xử lý xong ngay trước khi kịp gửi ACK. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Sử dụng Manual Ack, lưu messageId vào processed_events trước khi đánh dấu xong, Retry theo Exponential Backoff (tối đa 3 lần) và chuyển DLQ (*.dlq) khi quá số lần thử. |
| Kết quả Thành công / Thất bại (Outcome) | Bản tin lỗi mạng tạm thời tự thử lại thành công; lỗi vĩnh viễn nằm an toàn trong DLQ để vận hành kiểm tra mà không làm nghẽn hàng đợi chính. |
| Nhật ký kiểm toán (Audit Log) | Cảnh báo Prometheus/Alertmanager khi độ sâu DLQ > 0 và ghi AuditEventRecorded. |
| Test Case liên quan (Related Test Case) | TC-DIST-003 |

**Bảng 148. Đặc tả xử lý đồng thời CONC-024 – Đứt gãy giữa Transaction DB cục bộ và việc phát sự kiện sang Kafka/RabbitMQ (Outbox & Partial Failure) (Concurrency Scenario)**


| Thuộc tính kịch bản (Concurrency Attribute) | Chi tiết xử lý – CONC-024 |
| --- | --- |
| Mã tình huống (CONC ID) | CONC-024 |
| Mô tả tình huống (Scenario) | Đứt gãy giữa Transaction DB cục bộ và việc phát sự kiện sang Kafka/RabbitMQ (Outbox & Partial Failure) |
| Nguyên nhân gốc rễ (Root Cause) | Order Service vừa COMMIT phát hành PO vào db_order nhưng kết nối Kafka Broker gặp gián đoạn trong 5 giây đúng khoảnh khắc phát sự kiện POIssued. |
| Dữ liệu bị ảnh hưởng (Affected Tables) | outbox_events (trong từng Service DB), db_order.purchase_orders, db_finance.budgets |
| Bất biến nghiệp vụ (Business Invariant) | Cấm tuyệt đối trạng thái DB đã commit mà sự kiện vĩnh viễn mất tích hoặc chưa commit mà sự kiện đã phát ra. |
| Cơ chế kiểm soát Backend (Backend Mechanism) | Transactional Outbox Pattern (ENT-091): ghi outbox_events trong cùng ACID Transaction với dữ liệu nghiệp vụ; Outbox Relayer dùng SELECT ... FOR UPDATE SKIP LOCKED thử phát lại tới Kafka/RabbitMQ khi Broker phục hồi. |
| Kết quả Thành công / Thất bại (Outcome) | Bản ghi nghiệp vụ và bản ghi Outbox luôn đồng bộ 100%; ngay khi Kafka hoạt động lại, Relayer đẩy đầy đủ sự kiện theo thứ tự kèm Idempotent Consumer chống lặp ở đích. |
| Nhật ký kiểm toán (Audit Log) | Theo dõi metric outbox_pending_count trên Grafana; cảnh báo nếu bản ghi PENDING tồn đọng quá ngưỡng đề xuất. |
| Test Case liên quan (Related Test Case) | TC-DIST-004 |

---
