# Phụ lục J. Danh mục Mã lỗi (Error Code Catalogue)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `591` – `593`

---

<!-- pdf-page: 591 -->
#### [Trang 591 / 687]

# PHỤ LỤC J. DANH MỤC MÃ LỖI (ERROR CODE CATALOGUE)

**Bảng 665. Danh mục 35 Mã lỗi chuẩn hóa (Error Code Catalogue)**


| Mã lỗi | HTTP | Module | Thông điệp chuẩn & Nguyên nhân | Hướng xử lý khuyến nghị |
| --- | --- | --- | --- | --- |
| ERR-AUTH-001 | 401 | AUTH | Thông tin đăng nhập không chính xác hoặc tài khoản chưa được xác minh. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-AUTH-002 | 401 | AUTH | Access Token hoặc Refresh Token đã hết hạn hoặc không hợp lệ. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-AUTH-003 | 403 | AUTH | Người dùng không có quyền thực hiện thao tác này. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-AUTH-004 | 401 | AUTH | Phiên làm việc đã bị thu hồi do thay đổi quyền hoặc mật khẩu. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-AUTH-005 | 423 | AUTH | Tài khoản tạm bị khóa do đăng nhập sai vượt số lần quy định. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PLAT-001 | 403 | PLAT | Truy cập chéo Tenant bị từ chối tuyệt đối (Cross-tenant access denied). | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PLAT-002 | 403 | PLAT | Tổ chức (Tenant) đang ở trạng thái tạm ngừng hoặc hết hạn thuê bao. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PLAT-003 | 429 | PLAT | Tenant đã vượt hạn mức sử dụng của gói dịch vụ (Quota exceeded). | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-BUD-001 | 422 | BUD | Số dư ngân sách khả dụng không đủ để thực hiện giữ chỗ/cam kết. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-BUD-002 | 422 | BUD | Kỳ ngân sách đã đóng hoặc chưa được kích hoạt. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-SUP-001 | 403 | SUP | Nhà cung cấp không có quyền xem dữ liệu của Buyer khác hoặc báo giá đối thủ. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-SUP-002 | 422 | SUP | Quan hệ BuyerSupplier chưa ở trạng thái APPROVED nên không thể mời RFQ hoặc tạo PO. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-SUP-003 | 410 | SUP | Mã lời mời nhà cung cấp (Invitation Token) không hợp lệ, đã sử dụng hoặc hết hạn. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |

---

<!-- pdf-page: 592 -->
#### [Trang 592 / 687]


| Mã lỗi | HTTP | Module | Thông điệp chuẩn & Nguyên nhân | Hướng xử lý khuyến nghị |
| --- | --- | --- | --- | --- |
| ERR-PR-001 | 422 | PR | Yêu cầu mua hàng phải có ít nhất một mặt hàng hợp lệ. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PR-003 | 409 | PR | Không thể chỉnh sửa PR khi đang ở trạng thái chờ phê duyệt hoặc đã xử lý. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PR-004 | 409 | PR | Số lượng mặt hàng PR còn lại không đủ để phân bổ sang RFQ/PO. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-APR-001 | 403 | APR | Vi phạm quy tắc chống tự phê duyệt (Self-approval forbidden). | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-APR-002 | 409 | APR | Bước phê duyệt này đã được xử lý trước đó hoặc trạng thái yêu cầu đã thay đổi. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-RFQ-001 | 422 | RFQ | Thời hạn nộp báo giá của RFQ phải lớn hơn thời điểm hiện tại. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-RFQ-002 | 422 | RFQ | Đã quá thời hạn nộp báo giá hoặc RFQ đã đóng; thao tác báo giá bị từ chối. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-QUO-001 | 403 | QUO | Nhà cung cấp không nằm trong danh sách được mời của RFQ này. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-EVAL-001 | 409 | EVAL | RFQ đã có kết quả lựa chọn nhà cung cấp hoặc chưa đóng nhận báo giá. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PO-001 | 409 | PO | Số lượng tạo PO vượt quá số lượng đã trao thầu hoặc đã được tạo PO trước đó. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PO-002 | 409 | PO | Phiên bản PO đã thay đổi; vui lòng tải lại phiên bản mới nhất trước khi xác nhận/cập nhật. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-CON-001 | 422 | CON | Giá trị tích lũy các PO vượt quá giá trị trần của Hợp đồng hoặc Hợp đồng đã hết hiệu lực. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-GR-001 | 422 | GR | Số lượng nhận hàng vượt quá số lượng đặt còn lại cho phép trên PO. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-INV-001 | 409 | INV | Số hóa đơn đã tồn tại cho nhà cung cấp này trong Tenant (Phát hiện hóa đơn trùng). | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |

---

<!-- pdf-page: 593 -->
#### [Trang 593 / 687]


| Mã lỗi | HTTP | Module | Thông điệp chuẩn & Nguyên nhân | Hướng xử lý khuyến nghị |
| --- | --- | --- | --- | --- |
| ERR-INV-002 | 409 | INV | Hóa đơn đang có sai lệch đối chiếu ba bên chưa được giải trình hoặc đã đổi trạng thái. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-PAY-001 | 409 | PAY | Tổng số tiền thanh toán vượt quá số dư công nợ còn lại của hóa đơn hoặc trùng Idempotency Key. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-DOC-001 | 415 | DOC | Định dạng hoặc dung lượng tệp không được phép, hoặc tệp không qua kiểm tra an toàn. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-AI-001 | 403 | AI | Yêu cầu AI bị chặn do vượt phạm vi quyền người dùng hoặc phát hiện nghi vấn Prompt Injection. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-AI-002 | 502 | AI | Dịch vụ AI trả về dữ liệu sai lược đồ hoặc quá thời gian xử lý; đã chuyển về xử lý thủ công an toàn. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-CONC-001 | 409 | CONC | Xung đột cập nhật đồng thời (Optimistic Lock mismatch); dữ liệu đã bị thay đổi bởi giao dịch khác. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-VAL-001 | 400 | VAL | Dữ liệu đầu vào không hợp lệ theo quy tắc kiểm tra trường dữ liệu. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |
| ERR-SYS-001 | 500 | SYS | Lỗi hệ thống nội bộ không mong muốn; chi tiết được ghi nhận theo Trace ID. | Kiểm tra dữ liệu/quyền/trạng thái; tải lại bản mới nếu 409; tra Trace ID nếu 5xx. |

---
