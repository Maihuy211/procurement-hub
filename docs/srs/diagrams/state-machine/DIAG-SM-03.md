# DIAG-SM-03 — Hình 25. Sơ đồ trạng thái Yêu cầu báo giá [MOD-10] (RFQ State Machine) [DIAG-SM-03]

- **Diagram ID**: `DIAG-SM-03`
- **Hình gốc**: `Hình 25`
- **Trang PDF**: `p.139` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-03_fig025.jpeg](../../assets/DIAG-SM-03_fig025.jpeg) (`2240x2445` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 25. Sơ đồ trạng thái Yêu cầu báo giá [MOD-10] (RFQ State Machine) [DIAG-SM-03]](../../assets/DIAG-SM-03_fig025.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-03` Phụ lục H, Trang 577)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> PUBLISHED: Phát hành RFQ
    PUBLISHED --> EXTENDED: Gia hạn nộp giá
    PUBLISHED --> CLOSED: Đóng RFQ
    EXTENDED --> CLOSED: Đóng RFQ đã gia hạn
    CLOSED --> EVALUATING: Bắt đầu đánh giá
    EVALUATING --> AWARDED: Hoàn tất trao thầu
    DRAFT --> CANCELLED: Hủy RFQ nháp
    PUBLISHED --> CANCELLED: Hủy RFQ đang mở
    CLOSED --> CANCELLED: Hủy RFQ đã đóng
    AWARDED --> [*]
    CANCELLED --> [*]
```
