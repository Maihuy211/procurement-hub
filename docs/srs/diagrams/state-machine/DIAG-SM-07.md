# DIAG-SM-07 — Hình 30. Sơ đồ trạng thái Phiếu nhận hàng [MOD-15] (Goods Receipt State Machine) [DIAG-SM-07]

- **Diagram ID**: `DIAG-SM-07`
- **Hình gốc**: `Hình 30`
- **Trang PDF**: `p.150` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-07_fig030.jpeg](../../assets/DIAG-SM-07_fig030.jpeg) (`2053x1998` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 30. Sơ đồ trạng thái Phiếu nhận hàng [MOD-15] (Goods Receipt State Machine) [DIAG-SM-07]](../../assets/DIAG-SM-07_fig030.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-07` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> RECEIVED_PENDING_QC: Ghi nhận giao hàng
    RECEIVED_PENDING_QC --> QC_PASSED: QC đạt toàn bộ
    RECEIVED_PENDING_QC --> PARTIALLY_REJECTED: QC đạt một phần
    RECEIVED_PENDING_QC --> REJECTED: QC không đạt toàn bộ
    QC_PASSED --> CONFIRMED: Xác nhận Phiếu nhận
    PARTIALLY_REJECTED --> CONFIRMED: Xác nhận phần đạt QC
    REJECTED --> [*]
    CONFIRMED --> [*]
```
