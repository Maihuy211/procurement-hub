# DIAG-SM-17 — Hình 27. Sơ đồ trạng thái Đánh giá và Lựa chọn Nhà cung cấp [MOD-12] (Supplier Award State Machine) [DIAG-SM-17]

- **Diagram ID**: `DIAG-SM-17`
- **Hình gốc**: `Hình 27`
- **Trang PDF**: `p.143` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-17_fig027.jpeg](../../assets/DIAG-SM-17_fig027.jpeg) (`2058x1798` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 27. Sơ đồ trạng thái Đánh giá và Lựa chọn Nhà cung cấp [MOD-12] (Supplier Award State Machine) [DIAG-SM-17]](../../assets/DIAG-SM-17_fig027.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-17` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PENDING_APPROVAL: Trình duyệt Trao thầu (API-EVAL-003)
    PENDING_APPROVAL --> APPROVED: Phê duyệt Quyết định Award
    APPROVED --> ALLOCATED: Phân bổ xong sang PO (API-INT-005)
    PENDING_APPROVAL --> REJECTED: Từ chối Trao thầu
    DRAFT --> CANCELLED: Hủy nháp Trao thầu
    PENDING_APPROVAL --> DRAFT: Trả về chỉnh sửa
    ALLOCATED --> [*]
    REJECTED --> [*]
    CANCELLED --> [*]
```
