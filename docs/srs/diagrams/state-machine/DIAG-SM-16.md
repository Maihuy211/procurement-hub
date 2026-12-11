# DIAG-SM-16 — Hình 23. Sơ đồ trạng thái Kế hoạch Mua sắm [MOD-08] (Purchase Plan State Machine) [DIAG-SM-16]

- **Diagram ID**: `DIAG-SM-16`
- **Hình gốc**: `Hình 23`
- **Trang PDF**: `p.135` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-16_fig023.jpeg](../../assets/DIAG-SM-16_fig023.jpeg) (`2056x2400` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 23. Sơ đồ trạng thái Kế hoạch Mua sắm [MOD-08] (Purchase Plan State Machine) [DIAG-SM-16]](../../assets/DIAG-SM-16_fig023.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-16` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PENDING_APPROVAL: Gửi duyệt Kế hoạch (API-PLAN-002)
    PENDING_APPROVAL --> APPROVED: Phê duyệt Kế hoạch
    PENDING_APPROVAL --> DRAFT: Trả về / Thu hồi sửa đổi
    APPROVED --> IN_PROGRESS: Bắt đầu tìm nguồn cung
    IN_PROGRESS --> COMPLETED: Hoàn thành Kế hoạch (API-PLAN-003)
    DRAFT --> CANCELLED: Hủy kế hoạch nháp
    APPROVED --> CANCELLED: Hủy kế hoạch chưa thực hiện
    COMPLETED --> [*]
    CANCELLED --> [*]
```
