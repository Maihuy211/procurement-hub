# DIAG-SM-23 — Hình 38. Sơ đồ trạng thái Sự kiện Webhook và Tích hợp Hệ thống [MOD-23] (Webhook Event & Integration State Machine) [DIAG-SM-23]

- **Diagram ID**: `DIAG-SM-23`
- **Hình gốc**: `Hình 38`
- **Trang PDF**: `p.168` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-23_fig038.jpeg](../../assets/DIAG-SM-23_fig038.jpeg) (`2165x1328` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 38. Sơ đồ trạng thái Sự kiện Webhook và Tích hợp Hệ thống [MOD-23] (Webhook Event & Integration State Machine) [DIAG-SM-23]](../../assets/DIAG-SM-23_fig038.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-23` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> RECEIVED
    RECEIVED --> PROCESSING: Xác thực HMAC & Timestamp hợp lệ (API-PAY-004)
    RECEIVED --> DEDUPLICATED: Trùng external_event_id (BR-029)
    PROCESSING --> PROCESSED: Xử lý cập nhật nghiệp vụ thành công
    PROCESSING --> IGNORED_OUT_OF_ORDER: Bỏ qua sự kiện đến trễ thứ tự
    PROCESSING --> FAILED_DLQ: Lỗi xử lý vượt ngưỡng Retry
    PROCESSED --> [*]
    DEDUPLICATED --> [*]
    IGNORED_OUT_OF_ORDER --> [*]
    FAILED_DLQ --> [*]
```
