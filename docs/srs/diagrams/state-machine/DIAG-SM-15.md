# DIAG-SM-15 — Hình 21. Sơ đồ trạng thái Danh mục Sản phẩm và Dịch vụ [MOD-06] (Product & Service Catalog State Machine) [DIAG-SM-15]

- **Diagram ID**: `DIAG-SM-15`
- **Hình gốc**: `Hình 21`
- **Trang PDF**: `p.131` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-15_fig021.jpeg](../../assets/DIAG-SM-15_fig021.jpeg) (`2045x1930` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 21. Sơ đồ trạng thái Danh mục Sản phẩm và Dịch vụ [MOD-06] (Product & Service Catalog State Machine) [DIAG-SM-15]](../../assets/DIAG-SM-15_fig021.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-15` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> ACTIVE: Kích hoạt mặt hàng (API-CAT-001/002)
    ACTIVE --> ACTIVE: Liên kết Nhà cung cấp (API-CAT-004)
    ACTIVE --> INACTIVE: Tạm ngừng sử dụng (API-CAT-002)
    INACTIVE --> ACTIVE: Kích hoạt lại mặt hàng
    INACTIVE --> ARCHIVED: Lưu trữ ngưng sử dụng
    ARCHIVED --> [*]
```
