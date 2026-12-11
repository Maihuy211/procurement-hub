# DIAG-SM-04 — Hình 26. Sơ đồ trạng thái Báo giá [MOD-11] (Quotation State Machine) [DIAG-SM-04]

- **Diagram ID**: `DIAG-SM-04`
- **Hình gốc**: `Hình 26`
- **Trang PDF**: `p.141` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-04_fig026.jpeg](../../assets/DIAG-SM-04_fig026.jpeg) (`2458x2511` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 26. Sơ đồ trạng thái Báo giá [MOD-11] (Quotation State Machine) [DIAG-SM-04]](../../assets/DIAG-SM-04_fig026.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-04` Phụ lục H, Trang 577)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> SUBMITTED: Nộp báo giá
    SUBMITTED --> REVISED: Cập nhật báo giá
    SUBMITTED --> WITHDRAWN: Rút báo giá
    REVISED --> WITHDRAWN: Rút bản báo giá sửa
    SUBMITTED --> UNDER_EVALUATION: Chuyển sang đánh giá
    REVISED --> UNDER_EVALUATION: Chuyển bản mới đánh giá
    UNDER_EVALUATION --> SHORTLISTED: Đưa vào danh sách ngắn
    UNDER_EVALUATION --> AWARDED: Trúng thầu toàn bộ
    SHORTLISTED --> AWARDED: Trúng thầu toàn bộ
    UNDER_EVALUATION --> PARTIALLY_AWARDED: Trúng thầu một phần
    SHORTLISTED --> PARTIALLY_AWARDED: Trúng thầu một phần
    UNDER_EVALUATION --> REJECTED: Không được chọn
    WITHDRAWN --> [*]
    AWARDED --> [*]
    PARTIALLY_AWARDED --> [*]
    REJECTED --> [*]
```
