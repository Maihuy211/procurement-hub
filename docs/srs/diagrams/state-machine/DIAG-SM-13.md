# DIAG-SM-13 — Hình 18. Sơ đồ trạng thái Nhân sự và Đơn vị Tổ chức [MOD-03] (Employee & Organization Unit State Machine) [DIAG-SM-13]

- **Diagram ID**: `DIAG-SM-13`
- **Hình gốc**: `Hình 18`
- **Trang PDF**: `p.124` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-13_fig018.jpeg](../../assets/DIAG-SM-13_fig018.jpeg) (`2042x1629` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 18. Sơ đồ trạng thái Nhân sự và Đơn vị Tổ chức [MOD-03] (Employee & Organization Unit State Machine) [DIAG-SM-13]](../../assets/DIAG-SM-13_fig018.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-13` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> ACTIVE
    ACTIVE --> ACTIVE: Điều chuyển Phòng ban
    ACTIVE --> ON_LEAVE: Chuyển Tạm nghỉ (API-ORG-005)
    ON_LEAVE --> ACTIVE: Quay lại làm việc (API-ORG-005)
    ACTIVE --> INACTIVE: Ngừng hoạt động nhân sự (API-ORG-005)
    ON_LEAVE --> INACTIVE: Ngừng hoạt động từ Tạm nghỉ
    INACTIVE --> [*]
```
