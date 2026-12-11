# Phụ lục I. Danh mục Sơ đồ Lớp (Class Diagram Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `590` – `590`

---

<!-- pdf-page: 590 -->
#### [Trang 590 / 687]

# PHỤ LỤC I. DANH MỤC SƠ ĐỒ LỚP (CLASS DIAGRAM CATALOGUE)

**Bảng 664. Danh mục Sơ đồ lớp miền nghiệp vụ (Class Diagram Catalogue)**


| Diagram ID | Tên sơ đồ lớp (Tiếng Việt /English) | Các lớp chính & Trách nhiệm cốt lõi | Vị trí chính |
| --- | --- | --- | --- |
| DIAG-CLS-01 | Sơ đồ lớp miền Mua sắm theo Bounded Context (Sourcing Bounded Context Class Diagram) | Phân rã theo Bounded Context Microservices (SVC-01 Identity/Tenant, SVC-07 Budget, SVC-03 PR/RFQ/Quotation, SVC-04 ApprovalRequest) với liên kết Logical Ref / Kafka thay cho coupling liên DB. | Chương 11 (Mục 11.6) |
| DIAG-CLS-02 | Sơ đồ lớp miền Thực hiện đơn hàng và Tài chính theo Bounded Context (Fulfillment Bounded Contexts) | Phân rã theo Bounded Context (SVC-02 BuyerSupplier/SupplierMember, SVC-05 Contract/PurchaseOrder, SVC-06 GoodsReceipt, SVC-07 SupplierInvoice/Payment) với liên kết Snapshot / API Verify. | Chương 11 (Mục 11.6) |

---
