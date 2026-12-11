# DIAG-SM-21 — Hình 36. Sơ đồ trạng thái Phân tích Read Model và Xuất Báo cáo [MOD-21] (Analytics Projection & Report Export State Machine) [DIAG-SM-21]

- **Diagram ID**: `DIAG-SM-21`
- **Hình gốc**: `Hình 36`
- **Trang PDF**: `p.164` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-21_fig036.jpeg](../../assets/DIAG-SM-21_fig036.jpeg) (`2233x1706` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 36. Sơ đồ trạng thái Phân tích Read Model và Xuất Báo cáo [MOD-21] (Analytics Projection & Report Export State Machine) [DIAG-SM-21]](../../assets/DIAG-SM-21_fig036.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-21` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> SYNCING
    SYNCING --> READY: Đồng bộ Kafka Read Model (cg-analytics)
    READY --> STALE_REPLAYING: Phát hiện lệch số / Yêu cầu Replay
    STALE_REPLAYING --> READY: Hoàn tất bù dữ liệu đồng bộ
    READY --> EXPORT_GENERATING: Yêu cầu xuất báo cáo (API-ANA-002)
    EXPORT_GENERATING --> EXPORT_COMPLETED: Xuất tệp thành công
    EXPORT_GENERATING --> EXPORT_FAILED: Quá thời gian / Lỗi xuất tệp
    EXPORT_COMPLETED --> [*]
    EXPORT_FAILED --> [*]
```
