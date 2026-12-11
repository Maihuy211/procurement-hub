# DIAG-SM-22 — Hình 37. Sơ đồ trạng thái Đầu ra Trợ lý AI và Kiểm soát Con người [MOD-22] (AI Output & Human Review State Machine) [DIAG-SM-22]

- **Diagram ID**: `DIAG-SM-22`
- **Hình gốc**: `Hình 37`
- **Trang PDF**: `p.166` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-22_fig037.jpeg](../../assets/DIAG-SM-22_fig037.jpeg) (`2181x1765` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 37. Sơ đồ trạng thái Đầu ra Trợ lý AI và Kiểm soát Con người [MOD-22] (AI Output & Human Review State Machine) [DIAG-SM-22]](../../assets/DIAG-SM-22_fig037.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-22` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> PENDING_PROCESS
    PENDING_PROCESS --> COMPLETED_DRAFT: Suy luận AI / OCR thành công (API-AI-001..004)
    PENDING_PROCESS --> BLOCKED_OR_FAILED: Bị chặn chính sách / Lỗi nhà cung cấp
    COMPLETED_DRAFT --> PENDING_HUMAN_REVIEW: Hiển thị nhãn tham khảo cho người dùng
    PENDING_HUMAN_REVIEW --> ACCEPTED_BY_USER: Người dùng chấp nhận áp dụng nháp
    PENDING_HUMAN_REVIEW --> DISMISSED_BY_USER: Người dùng bỏ qua gợi ý
    ACCEPTED_BY_USER --> [*]
    DISMISSED_BY_USER --> [*]
    BLOCKED_OR_FAILED --> [*]
```
