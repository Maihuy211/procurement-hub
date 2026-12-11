# DIAG-SM-18 — Hình 33. Sơ đồ trạng thái Tài liệu và Quét An toàn Tệp [MOD-18] (Document & Malware Scan State Machine) [DIAG-SM-18]

- **Diagram ID**: `DIAG-SM-18`
- **Hình gốc**: `Hình 33`
- **Trang PDF**: `p.158` ([Chương 6. Yêu cầu chức năng (Functional Requirements)](../../06-functional-requirements.md))
- **Danh mục**: `state-machine`
- **Công cụ nguồn (Phụ lục N.1)**: `PlantUML`
- **Asset gốc**: [DIAG-SM-18_fig033.jpeg](../../assets/DIAG-SM-18_fig033.jpeg) (`2036x1979` px)

## Hình ảnh gốc trích xuất từ SRS

![Hình 33. Sơ đồ trạng thái Tài liệu và Quét An toàn Tệp [MOD-18] (Document & Malware Scan State Machine) [DIAG-SM-18]](../../assets/DIAG-SM-18_fig033.jpeg)

## Biểu đồ Mermaid (Chuyển đổi chính xác từ Bảng `SM-18` Phụ lục H, Trang 579)

```mermaid
stateDiagram-v2
    [*] --> UPLOADING
    UPLOADING --> PENDING_SCAN: Lưu MinIO & Đẩy quét mã độc (API-DOC-001)
    PENDING_SCAN --> CLEAN: Quét an toàn đạt (CLEAN)
    PENDING_SCAN --> INFECTED_QUARANTINED: Phát hiện mã độc (INFECTED)
    CLEAN --> ARCHIVED: Thay phiên bản mới / Hết hạn lưu trữ
    INFECTED_QUARANTINED --> [*]
    ARCHIVED --> [*]
```
