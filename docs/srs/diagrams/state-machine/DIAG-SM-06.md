# DIAG-SM-06 — Hình 29. Sơ đồ trạng thái Hợp đồng [MOD-14] (Contract State Machine) [DIAG-SM-06]

- **Diagram ID**: `DIAG-SM-06`
- **Hình gốc**: `Hình 29`
- **Trang PDF**: `p.148` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-06_fig029.jpeg](../../assets/DIAG-SM-06_fig029.jpeg) (`2749x1995` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 29. Sơ đồ trạng thái Hợp đồng [MOD-14] (Contract State Machine) [DIAG-SM-06]](../../assets/DIAG-SM-06_fig029.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-06` Phụ lục H, Trang 577)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PENDING_APPROVAL: Trình duyệt Hợp đồng
    PENDING_APPROVAL --> PENDING_SIGNATURE: Duyệt điều khoản
    PENDING_SIGNATURE --> ACTIVE: Kích hoạt Hợp đồng
    ACTIVE --> AMENDMENT_PENDING: Lập phụ lục / Gia hạn
    AMENDMENT_PENDING --> ACTIVE: Duyệt phụ lục hợp đồng
    ACTIVE --> EXPIRED: Hết hạn hiệu lực
    ACTIVE --> TERMINATED: Chấm dứt trước hạn
    ACTIVE --> CLOSED: Thanh lý / Đóng hợp đồng
    EXPIRED --> [*]
    TERMINATED --> [*]
    CLOSED --> [*]
```
