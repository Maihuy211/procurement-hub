# DIAG-SM-09 — Hình 32. Sơ đồ trạng thái Thanh toán [MOD-17] (Payment State Machine) [DIAG-SM-09]

- **Diagram ID**: `DIAG-SM-09`
- **Hình gốc**: `Hình 32`
- **Trang PDF**: `p.156` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-09_fig032.jpeg](../../assets/DIAG-SM-09_fig032.jpeg) (`2219x2394` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 32. Sơ đồ trạng thái Thanh toán [MOD-17] (Payment State Machine) [DIAG-SM-09]](../../assets/DIAG-SM-09_fig032.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-09` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> INITIATED
    INITIATED --> PENDING_APPROVAL: Trình duyệt chi
    PENDING_APPROVAL --> APPROVED: Phê duyệt chi
    APPROVED --> PROCESSING: Thực thi chuyển tiền
    PROCESSING --> SUCCEEDED: Xác nhận thanh toán
    PROCESSING --> FAILED: Thanh toán thất bại
    FAILED --> PROCESSING: Thử lại giao dịch
    SUCCEEDED --> REVERSED: Ghi nhận hoàn trả
    INITIATED --> CANCELLED: Hủy đề nghị chi
    SUCCEEDED --> [*]
    REVERSED --> [*]
    CANCELLED --> [*]
```
