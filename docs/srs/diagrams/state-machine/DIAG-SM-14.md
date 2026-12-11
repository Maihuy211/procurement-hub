# DIAG-SM-14 — Hình 19. Sơ đồ trạng thái Kỳ và Vòng đời Thực thi Ngân sách [MOD-04] (Budget Period & Execution State Machine) [DIAG-SM-14]

- **Diagram ID**: `DIAG-SM-14`
- **Hình gốc**: `Hình 19`
- **Trang PDF**: `p.126` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-14_fig019.jpeg](../../assets/DIAG-SM-14_fig019.jpeg) (`2351x2511` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 19. Sơ đồ trạng thái Kỳ và Vòng đời Thực thi Ngân sách [MOD-04] (Budget Period & Execution State Machine) [DIAG-SM-14]](../../assets/DIAG-SM-14_fig019.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-14` Phụ lục H, Trang 578)

```mermaid
stateDiagram-v2
    [*] --> DRAFT
    DRAFT --> OPEN: Mở kỳ ngân sách (API-BUD-001/002)
    OPEN --> RESERVED: Giữ chỗ cho PR (API-INT-010RESERVE)
    RESERVED --> OPEN: Giải phóng giữ chỗ (API-INT-010 RELEASE)
    RESERVED --> COMMITTED: Cam kết khi phát hành PO (API-INT-010 COMMIT)
    OPEN --> COMMITTED: Cam kết PO trực tiếp (API-INT-010 COMMIT)
    COMMITTED --> OPEN: Hoàn trả cam kết PO
    COMMITTED --> CONSUMED: Ghi nhận thực chi (Payment SUCCEEDED)
    OPEN --> CLOSED: Đóng kỳ ngân sách (API-BUD-001)
    CONSUMED --> CLOSED: Khóa sổ cuối kỳ (API-BUD-001)
    CLOSED --> [*]
```
