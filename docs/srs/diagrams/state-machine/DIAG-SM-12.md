# DIAG-SM-12 — Hình 17. Sơ đồ trạng thái Tổ chức Thuê bao Tenant [MOD-02] (Tenant Lifecycle State Machine) [DIAG-SM-12]

- **Diagram ID**: `DIAG-SM-12`
- **Hình gốc**: `Hình 17`
- **Trang PDF**: `p.122` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-12_fig017.jpeg](../../assets/DIAG-SM-12_fig017.jpeg) (`2312x1786` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 17. Sơ đồ trạng thái Tổ chức Thuê bao Tenant [MOD-02] (Tenant Lifecycle State Machine) [DIAG-SM-12]](../../assets/DIAG-SM-12_fig017.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-12` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> PENDING_ACTIVATION
    PENDING_ACTIVATION --> ACTIVE: Kích hoạt Tenant (API-PLAT-003)
    ACTIVE --> ACTIVE: Nâng cấp Gói / Gia hạn (API-PLAT-004)
    ACTIVE --> SUSPENDED: Tạm ngừng Tenant (API-PLAT-003)
    SUSPENDED --> ACTIVE: Khôi phục Tenant (API-PLAT-003)
    PENDING_ACTIVATION --> TERMINATED: Hủy khởi tạo Tenant
    ACTIVE --> TERMINATED: Chấm dứt thuê bao
    SUSPENDED --> TERMINATED: Chấm dứt sau tạm ngừng
    TERMINATED --> [*]
```
