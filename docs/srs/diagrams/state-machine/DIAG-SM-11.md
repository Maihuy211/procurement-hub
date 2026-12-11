# DIAG-SM-11 — Hình 16. Sơ đồ trạng thái Tài khoản Người dùng và Phiên JWT [MOD-01] (User Account & Session State Machine) [DIAG-SM-11]

- **Diagram ID**: `DIAG-SM-11`
- **Hình gốc**: `Hình 16`
- **Trang PDF**: `p.120` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-11_fig016.jpeg](../../assets/DIAG-SM-11_fig016.jpeg) (`2168x1750` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 16. Sơ đồ trạng thái Tài khoản Người dùng và Phiên JWT [MOD-01] (User Account & Session State Machine) [DIAG-SM-11]](../../assets/DIAG-SM-11_fig016.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-11` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> PENDING_VERIFICATION
    PENDING_VERIFICATION --> ACTIVE: Xác minh Email (API-AUTH-002)
    ACTIVE --> LOCKED: Khóa sai mật khẩu / Admin khóa
    LOCKED --> ACTIVE: Mở khóa tài khoản
    ACTIVE --> ACTIVE: Xoay vòng Refresh / Tăng auth_version
    PENDING_VERIFICATION --> DISABLED: Hủy tài khoản chưa kích hoạt
    ACTIVE --> DISABLED: Vô hiệu hóa tài khoản
    LOCKED --> DISABLED: Vô hiệu hóa tài khoản đang khóa
    DISABLED --> [*]
```
