# DIAG-SM-05 — Hình 28. Sơ đồ trạng thái Đơn đặt hàng [MOD-13] (Purchase Order State Machine) [DIAG-SM-05]

- **Diagram ID**: `DIAG-SM-05`
- **Hình gốc**: `Hình 28`
- **Trang PDF**: `p.146` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-05_fig028.jpeg](../../assets/DIAG-SM-05_fig028.jpeg) (`2429x3192` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 28. Sơ đồ trạng thái Đơn đặt hàng [MOD-13] (Purchase Order State Machine) [DIAG-SM-05]](../../assets/DIAG-SM-05_fig028.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-05` Phụ lục H, Trang 577)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PENDING_APPROVAL: Gửi duyệt PO
    PENDING_APPROVAL --> APPROVED: Phê duyệt PO
    DRAFT --> APPROVED: Tự động duyệt từ Award
    APPROVED --> ISSUED: Phát hành PO cho NCC
    ISSUED --> ACKNOWLEDGED: NCC xác nhận đơn
    ISSUED --> PARTIALLY_RECEIVED: Nhận hàng đợt đầu
    ACKNOWLEDGED --> PARTIALLY_RECEIVED: Ghi nhận nhận một phần
    ACKNOWLEDGED --> FULLY_RECEIVED: Nhận đủ trong 1 đợt
    PARTIALLY_RECEIVED --> FULLY_RECEIVED: Hoàn tất đợt nhận cuối
    FULLY_RECEIVED --> CLOSED: Đóng đơn hàng PO
    DRAFT --> CANCELLED: Hủy PO nháp
    APPROVED --> CANCELLED: Hủy PO đã duyệt
    ISSUED --> CANCELLED: Hủy PO đã phát hành
    CLOSED --> [*]
    CANCELLED --> [*]
```
