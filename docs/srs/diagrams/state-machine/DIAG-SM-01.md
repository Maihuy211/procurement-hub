# DIAG-SM-01 — Hình 22. Sơ đồ trạng thái Yêu cầu mua hàng [MOD-07] (Purchase Requisition State Machine) [DIAG-SM-01]

- **Diagram ID**: `DIAG-SM-01`
- **Hình gốc**: `Hình 22`
- **Trang PDF**: `p.133` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-01_fig022.jpeg](../../assets/DIAG-SM-01_fig022.jpeg) (`2835x1981` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 22. Sơ đồ trạng thái Yêu cầu mua hàng [MOD-07] (Purchase Requisition State Machine) [DIAG-SM-01]](../../assets/DIAG-SM-01_fig022.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-01` Phụ lục H, Trang 577)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PENDING_APPROVAL: Gửi duyệt PR
    PENDING_APPROVAL --> RETURNED_FOR_REVISION: Yêu cầu chỉnh sửa
    RETURNED_FOR_REVISION --> PENDING_APPROVAL: Gửi duyệt lại PR
    PENDING_APPROVAL --> APPROVED: Phê duyệt bước cuối
    PENDING_APPROVAL --> REJECTED: Từ chối PR
    PENDING_APPROVAL --> DRAFT: Thu hồi PR
    APPROVED --> PARTIALLY_SOURCED: Phân bổ một phần
    APPROVED --> FULLY_SOURCED: Phân bổ toàn bộ
    PARTIALLY_SOURCED --> FULLY_SOURCED: Hoàn tất phân bổ
    DRAFT --> CANCELLED: Hủy bản nháp PR
    RETURNED_FOR_REVISION --> CANCELLED: Hủy PR trả sửa
    FULLY_SOURCED --> [*]
    REJECTED --> [*]
    CANCELLED --> [*]
```
