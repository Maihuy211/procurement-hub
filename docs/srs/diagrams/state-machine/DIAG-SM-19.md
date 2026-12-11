# DIAG-SM-19 — Hình 34. Sơ đồ trạng thái Thông báo Đa kênh và Gửi Email [MOD-19] (Notification & Email Delivery State Machine) [DIAG-SM-19]

- **Diagram ID**: `DIAG-SM-19`
- **Hình gốc**: `Hình 34`
- **Trang PDF**: `p.160` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-19_fig034.jpeg](../../assets/DIAG-SM-19_fig034.jpeg) (`2258x1960` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 34. Sơ đồ trạng thái Thông báo Đa kênh và Gửi Email [MOD-19] (Notification & Email Delivery State Machine) [DIAG-SM-19]](../../assets/DIAG-SM-19_fig034.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-19` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> CREATED_UNREAD
    CREATED_UNREAD --> EMAIL_QUEUED: Đưa Email vào hàng đợi (UC-37)
    EMAIL_QUEUED --> EMAIL_SENT: Gửi SMTP thành công
    EMAIL_QUEUED --> EMAIL_RETRYING: Gửi Email lỗi tạm thời
    EMAIL_RETRYING --> EMAIL_SENT: Thử lại thành công
    EMAIL_RETRYING --> EMAIL_DLQ: Quá số lần thử (3 Retry)
    CREATED_UNREAD --> READ: Người dùng đánh dấu đã đọc (API-NOTI-002/004)
    EMAIL_SENT --> READ: Người dùng đọc In-app sau khi gửi Email
    READ --> [*]
    EMAIL_DLQ --> [*]
```
