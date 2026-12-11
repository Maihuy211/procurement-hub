# DIAG-SM-02 — Hình 24. Sơ đồ trạng thái Yêu cầu phê duyệt [MOD-09] (Approval Request State Machine) [DIAG-SM-02]

- **Diagram ID**: `DIAG-SM-02`
- **Hình gốc**: `Hình 24`
- **Trang PDF**: `p.137` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-02_fig024.jpeg](../../assets/DIAG-SM-02_fig024.jpeg) (`3204x1393` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 24. Sơ đồ trạng thái Yêu cầu phê duyệt [MOD-09] (Approval Request State Machine) [DIAG-SM-02]](../../assets/DIAG-SM-02_fig024.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-02` Phụ lục H, Trang 577)

```mermaid
stateDiagram-v2
    [*] --> PENDING
    PENDING --> IN_PROGRESS: Bắt đầu bước 1
    IN_PROGRESS --> IN_PROGRESS: Chuyển bước kế tiếp
    IN_PROGRESS --> APPROVED: Hoàn tất bước cuối
    IN_PROGRESS --> CHANGES_REQUESTED: Yêu cầu chỉnh sửa
    IN_PROGRESS --> REJECTED: Từ chối hồ sơ
    PENDING --> WITHDRAWN: Thu hồi trước duyệt
    IN_PROGRESS --> WITHDRAWN: Thu hồi khi đang duyệt
    IN_PROGRESS --> EXPIRED: Quá hạn SLA
    APPROVED --> [*]
    REJECTED --> [*]
    WITHDRAWN --> [*]
    EXPIRED --> [*]
```
