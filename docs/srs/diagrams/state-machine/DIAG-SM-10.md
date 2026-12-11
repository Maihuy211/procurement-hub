# DIAG-SM-10 — Hình 20. Sơ đồ trạng thái Quan hệ Buyer – Supplier [MOD-05] (BuyerSupplier State Machine) [DIAG-SM-10]

- **Diagram ID**: `DIAG-SM-10`
- **Hình gốc**: `Hình 20`
- **Trang PDF**: `p.129` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-10_fig020.jpeg](../../assets/DIAG-SM-10_fig020.jpeg) (`3268x2032` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 20. Sơ đồ trạng thái Quan hệ Buyer – Supplier [MOD-05] (BuyerSupplier State Machine) [DIAG-SM-10]](../../assets/DIAG-SM-10_fig020.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-10` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> INVITED
    INVITED --> PENDING_APPROVAL: NCC nộp hồ sơ xác minh
    PENDING_APPROVAL --> APPROVED: Phê duyệt NCC cho Buyer
    PENDING_APPROVAL --> ON_HOLD: Tạm giữ chờ bổ sung
    ON_HOLD --> PENDING_APPROVAL: NCC nộp bổ sung hồ sơ
    PENDING_APPROVAL --> REJECTED: Từ chối hồ sơ NCC
    REJECTED --> PENDING_APPROVAL: Nộp hồ sơ đăng ký lại
    APPROVED --> SUSPENDED: Tạm ngừng quan hệ
    SUSPENDED --> APPROVED: Khôi phục hợp tác
    APPROVED --> BLACKLISTED: Đưa vào Danh sách đen
    SUSPENDED --> BLACKLISTED: Đưa vào Danh sách đen
    BLACKLISTED --> [*]
```
