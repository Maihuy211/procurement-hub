# DIAG-SM-08 — Hình 31. Sơ đồ trạng thái Hóa đơn nhà cung cấp [MOD-16] (Supplier Invoice State Machine) [DIAG-SM-08]

- **Diagram ID**: `DIAG-SM-08`
- **Hình gốc**: `Hình 31`
- **Trang PDF**: `p.153` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-08_fig031.jpeg](../../assets/DIAG-SM-08_fig031.jpeg) (`2165x3678` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 31. Sơ đồ trạng thái Hóa đơn nhà cung cấp [MOD-16] (Supplier Invoice State Machine) [DIAG-SM-08]](../../assets/DIAG-SM-08_fig031.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-08` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> SUBMITTED: Nộp hóa đơn
    SUBMITTED --> MATCHING_PENDING: Chạy đối chiếu 3 bên
    MATCHING_PENDING --> MATCHED: Đối chiếu khớp tự động/thủ công
    MATCHING_PENDING --> DISCREPANCY_HOLD: Phát hiện sai lệch
    DISCREPANCY_HOLD --> MATCHED: Xử lý sai lệch / Đối chiếu lại đạt
    DISCREPANCY_HOLD --> REJECTED: Từ chối hóa đơn sai lệch
    MATCHED --> PENDING_APPROVAL: Trình duyệt thanh toán
    PENDING_APPROVAL --> APPROVED: Phê duyệt hóa đơn
    APPROVED --> PARTIALLY_PAID: Thanh toán một phần
    APPROVED --> PAID: Thanh toán toàn bộ
    PARTIALLY_PAID --> PAID: Thanh toán đợt cuối
    DRAFT --> CANCELLED: Hủy hóa đơn nháp
    PAID --> [*]
    REJECTED --> [*]
    CANCELLED --> [*]
```
