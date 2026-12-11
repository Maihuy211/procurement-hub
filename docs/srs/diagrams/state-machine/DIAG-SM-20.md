# DIAG-SM-20 — Hình 35. Sơ đồ trạng thái Hiệu suất và Mức Rủi ro Nhà cung cấp [MOD-20] (Supplier Performance & Risk State Machine) [DIAG-SM-20]

- **Diagram ID**: `DIAG-SM-20`
- **Hình gốc**: `Hình 35`
- **Trang PDF**: `p.162` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-20_fig035.jpeg](../../assets/DIAG-SM-20_fig035.jpeg) (`2063x2104` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 35. Sơ đồ trạng thái Hiệu suất và Mức Rủi ro Nhà cung cấp [MOD-20] (Supplier Performance & Risk State Machine) [DIAG-SM-20]](../../assets/DIAG-SM-20_fig035.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-20` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> LOW
    LOW --> MEDIUM: Gia tăng tỷ lệ trễ/lỗi (UC-38)
    MEDIUM --> HIGH: Rủi ro cao (Defect / Pháp lý sắp hết hạn)
    HIGH --> CRITICAL: Rủi ro nghiêm trọng / Vi phạm nặng
    CRITICAL --> HIGH: Khắc phục bước đầu
    HIGH --> MEDIUM: Cải thiện KPI qua kỳ đánh giá mới
    MEDIUM --> LOW: Khôi phục hiệu suất ổn định
    CRITICAL --> RISK_MITIGATED_CLOSED: Đóng theo dõi sau xử lý /Blacklist
    RISK_MITIGATED_CLOSED --> [*]
```
