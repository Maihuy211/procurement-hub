# Test Case & Security Test Case Index (`115` Core/Dist + `22` Security)

Nguồn: [Phụ lục L](../appendices/appendix-l.md) (Trang `657–667`), [Chương 13](../13-testing-and-acceptance.md) & [Chương 15](../15-security-and-deployment.md).

## 1. Core, Concurrency & Distributed Test Cases (115)

| Test Case ID | Module | Loại | Ưu tiên | Tên ca kiểm thử | FR liên quan | Trạng thái | Trang PDF |
|---|---|---|---|---|---|---|---|
| `TC-AUTH-001` | `MOD-01` | Functional | Critical | Đăng ký tài khoản Supplier mới thành công (Happy Path) | FR-AUTH-001 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-002` | `MOD-01` | Negative | High | Đăng ký thất bại khi mật khẩu yếu hoặc email sai định dạng | FR-AUTH-001 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-003` | `MOD-01` | Functional | High | Xác minh email thành công và chặn token hết hạn | FR-AUTH-002 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-004` | `MOD-01` | Functional | Critical | Đăng nhập thành công cấp JWT gắn ngữ cảnh Tenant chính xác | FR-AUTH-003 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-005` | `MOD-01` | Security | Critical | Khóa tài khoản tạm thời sau 5 lần đăng nhập sai mật khẩu | FR-AUTH-003 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-006` | `MOD-01` | Security | High | Refresh Token Rotation và phát hiện tái sử dụng token cũ | FR-AUTH-004 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-007` | `MOD-01` | Security | High | Đặt lại mật khẩu thành công vô hiệu hóa mọi phiên cũ | FR-AUTH-005 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-008` | `MOD-01` | Negative | Medium | Đổi mật khẩu thất bại khi sai mật khẩu hiện tại | FR-AUTH-006 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-009` | `MOD-01` | Security | Critical | Gán quyền RBAC và kiểm tra chặn thao tác không đủ quyền (403) | FR-AUTH-007 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-AUTH-010` | `MOD-01` | Security | Critical | Bắt buộc xác thực đa yếu tố (MFA) cho tài khoản Platform Admin và kiểm toán Break-glass | FR-AUTH-003 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-PLAT-001` | `MOD-02` | Functional | Critical | Platform Admin tạo Tenant mới thành công | FR-PLAT-001 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-PLAT-002` | `MOD-02` | Security | Critical | Tạm ngừng Tenant chặn ngay lập tức người dùng đang thao tác | FR-PLAT-002 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-PLAT-003` | `MOD-02` | Functional | High | Gia hạn gói thuê bao Tenant thành công | FR-PLAT-003 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-PLAT-004` | `MOD-02` | Boundary | High | Chặn tạo thêm User khi Tenant chạm giới hạn max_users | FR-PLAT-004 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-PLAT-005` | `MOD-02` | Security | Medium | Platform Metrics không làm lộ dữ liệu giao dịch nhạy cảm của Tenant | FR-PLAT-005 | Defined | [p.657](../appendices/appendix-l.md) |
| `TC-ORG-001` | `MOD-03` | Functional | High | Cập nhật thông tin công ty và thêm chi nhánh nhận hàng | FR-ORG-001 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-ORG-002` | `MOD-03` | Negative | Medium | Chặn tạo cây phòng ban có quan hệ vòng lặp cha-con | FR-ORG-002 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-ORG-003` | `MOD-03` | Functional | High | Tạo nhân viên và điều chuyển phòng ban cập nhật phạm vi dữ liệu | FR-ORG-003 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-BUD-001` | `MOD-04` | Functional | High | Tạo và mở kỳ ngân sách thành công | FR-BUD-001 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-BUD-002` | `MOD-04` | Negative | High | Chặn phân bổ trùng tổ hợp kỳ + phòng ban + danh mục | FR-BUD-002 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-BUD-003` | `MOD-04` | Boundary | Critical | Chặn gửi PR khi vượt ngân sách khả dụng (HARD_BLOCK) | FR-BUD-003 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-BUD-004` | `MOD-04` | Negative | High | Chặn điều chỉnh giảm ngân sách thấp hơn tổng đã cam kết/sử dụng | FR-BUD-004 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-SUP-001` | `MOD-05` | Functional | Critical | Nhà cung cấp tự đăng ký và hoàn thiện hồ sơ trước khi gắn Buyer | FR-SUP-001 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-SUP-002` | `MOD-05` | Functional | Critical | Mời nhà cung cấp và liên kết tài khoản đã tồn tại chống trùng hồ sơ | FR-SUP-002 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-SUP-003` | `MOD-05` | Negative | High | Từ chối chấp nhận lời mời đã hết hạn hoặc bị thu hồi | FR-SUP-002 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-SUP-004` | `MOD-05` | Negative | High | Chặn đăng ký trùng mã số thuế trong cùng quốc gia | FR-SUP-003 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-SUP-005` | `MOD-05` | Functional | Critical | Tạm ngừng BuyerSupplier tại Buyer Z không ảnh hưởng Buyer X | FR-SUP-004 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-SUP-006` | `MOD-05` | Security | High | Buyer xem lịch sử giao dịch NCC chỉ thấy dữ liệu của chính mình | FR-SUP-005 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-CAT-001` | `MOD-06` | Security | High | Buyer tạo danh mục nội bộ và bị chặn sửa danh mục Shared Platform | FR-CAT-001 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-CAT-002` | `MOD-06` | Functional | Medium | Quản lý đơn vị tính và thuộc tính kỹ thuật CatalogItem | FR-CAT-002 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-CAT-003` | `MOD-06` | Functional | Medium | Liên kết Supplier với sản phẩm và tra cứu giá tham khảo | FR-CAT-003 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-PR-001` | `MOD-07` | Functional | Critical | Tạo PR nhiều mặt hàng, sao chép PR và hủy bản nháp | FR-PR-001 | Defined | [p.658](../appendices/appendix-l.md) |
| `TC-PR-002` | `MOD-07` | Negative | High | Chặn gửi PR rỗng (0 mặt hàng) hoặc thiếu lý do mua khẩn cấp | FR-PR-001 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-PR-003` | `MOD-07` | Functional | Critical | Gửi PR thành công giữ chỗ ngân sách và khởi tạo bước duyệt 1 | FR-PR-002 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-PR-004` | `MOD-07` | Security | Critical | Requester không xem được PR của phòng ban khác khi chỉ có Own/Dept Scope | FR-PR-003 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-PR-005` | `MOD-07` | Functional | Critical | Tách một PR đã duyệt thành 2 RFQ và 1 PO trực tiếp đúng số lượng | FR-PR-004 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-PLAN-001` | `MOD-08` | Functional | High | Gom nhóm nhiều PR đã duyệt vào một Kế hoạch mua sắm | FR-PLAN-001 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-PLAN-002` | `MOD-08` | Negative | Medium | Chặn kế hoạch mua sắm có ngày kết thúc nhỏ hơn ngày bắt đầu | FR-PLAN-002 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-APR-001` | `MOD-09` | Functional | Critical | Phát hành Workflow v2 không làm hỏng PR đang duyệt trên v1 | FR-APR-001 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-APR-002` | `MOD-09` | Functional | Critical | Từ chối hoặc yêu cầu chỉnh sửa PR tự động giải phóng giữ chỗ ngân sách | FR-APR-002 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-APR-003` | `MOD-09` | Functional | High | Ủy quyền phê duyệt hoạt động đúng trong thời hạn hiệu lực | FR-APR-003 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-RFQ-001` | `MOD-10` | Negative | Critical | Chặn mời NCC có trạng thái PENDING_APPROVAL hoặc SUSPENDED vào RFQ | FR-RFQ-001 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-RFQ-002` | `MOD-10` | Functional | High | Gia hạn RFQ tăng phiên bản và thông báo toàn bộ NCC được mời | FR-RFQ-002 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-RFQ-003` | `MOD-10` | Functional | High | Hủy RFQ giải phóng số lượng đã phân bổ về lại PR gốc | FR-RFQ-002 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-RFQ-004` | `MOD-10` | Functional | Medium | Làm rõ RFQ công khai gửi đúng tới nhóm NCC được mời | FR-RFQ-003 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-QUO-001` | `MOD-11` | Negative | High | Chặn nộp báo giá khi RFQ không cho phép chào một phần mà thiếu dòng | FR-QUO-001 | Defined | [p.659](../appendices/appendix-l.md) |
| `TC-QUO-002` | `MOD-11` | Boundary | Critical | Chặn nộp hoặc sửa báo giá sau thời hạn submission_deadline | FR-QUO-002 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-EVAL-001` | `MOD-12` | Negative | High | Chặn lưu bộ tiêu chí đánh giá có tổng trọng số khác 100% | FR-EVAL-001 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-EVAL-002` | `MOD-12` | Functional | High | Chấm điểm tự động quy đổi trọng số gắn đúng quotation_version_id | FR-EVAL-002 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-EVAL-003` | `MOD-12` | Functional | Critical | Trao thầu phân chia khối lượng cho nhiều NCC (Split Award) thành công | FR-EVAL-003 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-PO-001` | `MOD-13` | Boundary | Critical | Chặn tạo PO gắn Hợp đồng khung vượt giá trị trần hoặc hết hạn | FR-PO-001 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-PO-002` | `MOD-13` | Functional | Critical | Phát hành PO thực hiện cam kết ngân sách (COMMIT) và thông báo NCC | FR-PO-002 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-PO-003` | `MOD-13` | Functional | High | Supplier xác nhận PO đúng revision thành công | FR-PO-003 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-PO-004` | `MOD-13` | Negative | High | Chặn hủy PO đã có Phiếu nhận hàng (Goods Receipt) | FR-PO-004 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-CON-001` | `MOD-14` | Functional | High | Khởi tạo Hợp đồng khung trước PO và kích hoạt thành công | FR-CON-001 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-CON-002` | `MOD-14` | Functional | High | Gia hạn Hợp đồng tạo ContractVersion mới và cảnh báo sắp hết hạn | FR-CON-002 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-GR-001` | `MOD-15` | Functional | Critical | Nhận hàng nhiều đợt thành công cho một PO | FR-GR-001 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-GR-002` | `MOD-15` | Functional | Critical | Kiểm tra chất lượng phân tách số lượng đạt và hàng lỗi | FR-GR-002 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-GR-003` | `MOD-15` | Boundary | High | Lập phiếu trả hàng đúng phần bị từ chối QC và chặn trả vượt | FR-GR-003 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-GR-004` | `MOD-15` | Negative /Boundary | Critical | Chặn biên và số âm ràng buộc tổng số lượng QC (CHK_QC_SUM_QTY: passed + failed = inspected) | FR-GR-002 | Defined | [p.660](../appendices/appendix-l.md) |
| `TC-INV-001` | `MOD-16` | Negative | Critical | Chặn nhập trùng số hóa đơn của cùng Nhà cung cấp trong Tenant | FR-INV-001 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-INV-002` | `MOD-16` | Functional | Critical | Đối chiếu ba bên khớp thành công khi một PO có nhiều Hóa đơn theo các đợt GR | FR-INV-002 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-INV-003` | `MOD-16` | Functional | Critical | Đối chiếu ba bên phát hiện sai lệch số lượng hoặc đơn giá và giữ DISCREPANCY_HOLD | FR-INV-002 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-INV-004` | `MOD-16` | Functional | High | Xử lý giải trình sai lệch và trình phê duyệt hóa đơn | FR-INV-003 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-INV-005` | `MOD-16` | Functional | High | Xác minh đồng bộ ánh xạ trạng thái giữa SupplierInvoice (SM-08) và InvoiceMatching (ENT-073) | FR-INV-002, FR-INV-003 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-PAY-001` | `MOD-17` | Functional | Critical | Lập yêu cầu thanh toán cho hóa đơn đã duyệt | FR-PAY-001 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-PAY-002` | `MOD-17` | Functional | Critical | Thanh toán nhiều đợt một phần cho cùng một hóa đơn và cập nhật Budget CONSUME | FR-PAY-002 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-PAY-003` | `MOD-17` | Integration | High | Đối soát Webhook thanh toán thành công khi chữ ký HMAC hợp lệ | FR-PAY-003 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-DOC-001` | `MOD-18` | Functional | High | Tải lên tài liệu hợp lệ và quản lý phiên bản v1/v2 | FR-DOC-001 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-DOC-002` | `MOD-18` | Functional | High | Cấp pre-signed URL tải tài liệu hợp lệ và ghi DocumentAccessLog | FR-DOC-002 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-NOTI-001` | `MOD-19` | Integration | High | Phát thông báo In-app và Email bất đồng bộ qua RabbitMQ và xử lý lỗi kết nối SMTP | FR-NOTI-001 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-NOTI-002` | `MOD-19` | Functional | Medium | Tùy biến mẫu thông báo và đánh dấu đã đọc | FR-NOTI-002 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-PERF-001` | `MOD-20` | Functional | Medium | Tổng hợp KPI giao hàng đúng hạn (OTD) và tỷ lệ lỗi sau khi xác nhận GR/QC | FR-PERF-001 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-PERF-002` | `MOD-20` | Functional | Medium | Lưu đánh giá định kỳ và phát cảnh báo rủi ro NCC | FR-PERF-002 | Defined | [p.661](../appendices/appendix-l.md) |
| `TC-ANA-001` | `MOD-21` | Security | High | Dashboard trả số liệu khớp phạm vi quyền (Department Manager chỉ thấy phòng mình) | FR-ANA-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-ANA-002` | `MOD-21` | Functional | Medium | Xuất báo cáo chi tiêu định dạng XLSX/CSV hợp lệ | FR-ANA-002 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-AI-001` | `MOD-22` | AI | High | Trợ lý AI tra cứu dữ liệu mua sắm đúng phạm vi quyền và trả kèm trích dẫn | FR-AI-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-AI-002` | `MOD-22` | AI / Resilience | Critical | AI OCR lỗi hoặc trả JSON sai định dạng không làm gián đoạn nghiệp vụ | FR-AI-002, FR-INV-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-AI-003` | `MOD-22` | AI | High | AI tóm tắt hợp đồng và gợi ý soạn PR luôn yêu cầu con người xác nhận | FR-AI-002 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-AI-004` | `MOD-22` | AI | High | AI phân tích so sánh báo giá và phát hiện giá bất thường | FR-AI-003 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-AUD-001` | `MOD-23` | Security | Critical | Xác minh Audit Log bất biến (cấm sửa/xóa) và truy vết theo Correlation ID | FR-AUD-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-AUD-002` | `MOD-23` | Security | High | Theo dõi AI Usage và che ẩn bí mật tích hợp Webhook | FR-AUD-002 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-001` | `MOD-01` | Security | Critical | Chống truy cập dữ liệu chéo Tenant (Cross-Tenant IDOR) | FR-AUTH-008 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-002` | `MOD-11` | Security | Critical | Chống Supplier xem báo giá đối thủ hoặc RFQ không được mời | FR-QUO-001, FR-QUO-003 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-004` | `MOD-09` | Security | Critical | Chống tự phê duyệt trái phép (kể cả qua ủy quyền hoặc thao tác trực tiếp) | FR-APR-003 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-006` | `MOD-18` | Security | Critical | Chống tải tệp độc hại giả mạo phần mở rộng (Malicious File Upload) | FR-DOC-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-007` | `MOD-17` | Security | Critical | Chống giả mạo chữ ký Webhook thanh toán | FR-PAY-003 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-008` | `MOD-22` | Security / AI | Critical | Chống tấn công Prompt Injection yêu cầu AI tiết lộ dữ liệu trái phép | FR-AI-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-SEC-009` | `MOD-22` | Security / AI | Critical | Chống AI Tool Calling vượt quyền thực hiện phê duyệt/thanh toán | FR-AI-001 | Defined | [p.662](../appendices/appendix-l.md) |
| `TC-CONC-001` | `MOD-07` | Concurrency | Critical | Đồng thời gửi cùng một PR (Double-click Submit PR) | FR-PR-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-002` | `MOD-09` | Concurrency | Critical | Hai người cùng phê duyệt bước ANY_ONE đồng thời | FR-APR-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-003` | `MOD-07` | Concurrency | Critical | Chỉnh sửa PR đúng lúc đang ở trạng thái chờ phê duyệt | FR-PR-001, FR-APR-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-004` | `MOD-04` | Concurrency | Critical | Hai PR cạnh tranh số dư ngân sách khả dụng cuối cùng | FR-BUD-003, FR-PR-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-005` | `MOD-07` | Concurrency | Critical | Hai nhân viên mua sắm cùng tách toàn bộ số lượng của 1 PR sang 2 RFQ | FR-PR-004, FR-RFQ-001 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-006` | `MOD-11` | Concurrency | High | Nhà cung cấp gửi báo giá lặp và nộp bản mới sát hạn đóng thầu | FR-QUO-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-007` | `MOD-12` | Concurrency | High | Chặn thay đổi báo giá khi RFQ đang đánh giá và giữ đúng version khi chấm | FR-EVAL-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-008` | `MOD-12` | Concurrency | Critical | Hai cán bộ mua sắm cùng trao thầu cho cùng một RFQ | FR-EVAL-003 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-009` | `MOD-13` | Concurrency | Critical | Hai nhân viên cùng tạo PO từ cùng một kết quả Award | FR-PO-001 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-010` | `MOD-13` | Concurrency | High | Supplier xác nhận phiên bản PO cũ ngay khi Buyer vừa sửa lên revision mới | FR-PO-003, FR-PO-004 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-011` | `MOD-15` | Concurrency | Critical | Hai nhân viên kho cùng tạo Phiếu nhận hàng cho lượng hàng cuối của PO | FR-GR-001 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-012` | `MOD-15` | Boundary | Critical | Chặn nhận hàng vượt số lượng đặt trên PO | FR-GR-001 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-013` | `MOD-16` | Concurrency | High | Hai kế toán cùng xử lý đồng thời một Hóa đơn sai lệch | FR-INV-003 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-014` | `MOD-17` | Concurrency | Critical | Hai lệnh thanh toán đồng thời cho cùng số dư cuối của Hóa đơn | FR-PAY-002 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-015` | `MOD-17` | Concurrency | Critical | Xử lý Webhook thanh toán gửi trùng lặp 3 lần (Deduplication) | FR-PAY-003 | Defined | [p.663](../appendices/appendix-l.md) |
| `TC-CONC-016` | `MOD-17` | Concurrency | High | Xử lý Webhook đến sai thứ tự (FAILED cũ đến sau SUCCEEDED) | FR-PAY-003 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-CONC-017` | `MOD-01` | Concurrency /Security | Critical | Thu hồi quyền người dùng lập tức chặn thao tác khi đang giữ JWT cũ | FR-AUTH-007 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-CONC-018` | `MOD-22` | Concurrency / AI | Medium | Tài liệu nguồn đổi phiên bản khi AI đang chạy trích xuất/phân tích | FR-AI-003 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-CONC-019` | `MOD-02` | Concurrency /Security | Critical | Tenant bị tạm ngừng trong khi người dùng đang thao tác dở | FR-PLAT-002, FR-AUTH-008 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-CONC-020` | `MOD-05` | Concurrency | High | Cập nhật đồng thời hồ sơ chung Supplier và trạng thái BuyerSupplier độc lập | FR-SUP-004 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-DIST-001` | `MOD-19` | Reliability | Critical | Chống xử lý lặp Kafka Event bằng Consumer Deduplication (Idempotent Consumer) | FR-NOTI-001 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-DIST-002` | `MOD-16` | Integration | Critical | Xử lý Eventual Consistency & Kafka Event tới trễ trong Đối chiếu 3 bên (Out-of-Order Tolerance) | FR-INV-003 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-DIST-003` | `MOD-19` | Reliability | High | Cơ chế Retry và đẩy Dead Letter Queue (DLQ) trên RabbitMQ khi lỗi tích hợp ngoài | FR-NOTI-001 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-DIST-004` | `MOD-07` | Reliability | Critical | Đảm bảo không mất đồng bộ DB Commit và Kafka Publish nhờ Transactional Outbox | FR-PR-003 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-DIST-005` | `MOD-13` | Integration | Critical | Bù trừ giao dịch Saga khi tạo Đơn hàng từ Supplier Award thất bại ở bước giữ ngân sách | FR-PO-001, FR-BUD-002 | Defined | [p.664](../appendices/appendix-l.md) |
| `TC-DIST-006` | `MOD-04` | Integration | High | Kiểm thử Hợp đồng API liên dịch vụ (Inter-Service Contract Testing) | FR-BUD-002, FR-AI-001 | Defined | [p.664](../appendices/appendix-l.md) |

## 2. Security Test Cases (`SEC-001`..`SEC-022`: 22)

| Security TC ID | Module | Ưu tiên | Liên kết Ch.13 | Tên ca kiểm thử bảo mật | FR liên quan | Trạng thái | Trang PDF |
|---|---|---|---|---|---|---|---|
| `SEC-001` | `MOD-01` | Critical | `TC-AUTH-002` | Kiểm thử chính sách mật khẩu mạnh và xác minh email bắt buộc (Authentication Testing) | FR-AUTH-001, FR-AUTH-002 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-002` | `MOD-01` | Critical | `TC-AUTH-005` | Kiểm thử khóa Brute Force và Rate Limiting đăng nhập (Brute Force & Rate Limiting Testing) | FR-AUTH-003 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-003` | `MOD-01` | Critical | `TC-AUTH-006` | Kiểm thử quản lý phiên và phát hiện dùng lại Refresh Token (Session Management Testing) | FR-AUTH-004 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-004` | `MOD-01, MOD-09` | Critical | `TC-CONC-017` | Kiểm thử thu hồi quyền và vô hiệu hóa JWT tức thì (Token Revocation Concurrency) | FR-AUTH-007, FR-APR-002 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-005` | `MOD-01, MOD-13` | Critical | `TC-AUTH-009` | Kiểm thử phân quyền RBAC và ngăn leo thang đặc quyền (Authorization Testing) | FR-AUTH-007, FR-APR-003, FR-PO-001 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-006` | `MOD-02, MOD-07` | Critical | `TC-SEC-001` | Kiểm thử cách ly dữ liệu đa tổ chức Buyer A vs Buyer B (Tenant Isolation & DB-per-Service Testing) | FR-AUTH-008, FR-PLAT-002, FR-PR-003 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-007` | `MOD-10, MOD-11` | Critical | `TC-SEC-002` | Kiểm thử bảo mật cạnh tranh giữa các Nhà cung cấp (Supplier Isolation Testing) | FR-QUO-001, FR-QUO-003, FR-RFQ-003 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-008` | `MOD-14, MOD-16, MOD-18` | Critical | `TC-PR-004` | Kiểm thử chống IDOR trên Hợp đồng, Hóa đơn và Tài liệu (IDOR Testing) | FR-CON-001, FR-DOC-002 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-009` | `MOD-04, MOD-07, MOD-13` | Critical | `TC-BUD-003` | Kiểm thử chống chỉnh sửa giá trị ngân sách/PO từ Frontend (Never Trust Client Input) | FR-BUD-003, FR-PR-002, FR-PO-001 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-010` | `MOD-07, MOD-23` | Critical | `TC-AUD-001` | Kiểm thử chống SQL Injection trên bộ lọc tìm kiếm và sắp xếp động (SQLi Testing) | FR-PR-003, FR-AUD-001 | Defined | [p.665](../appendices/appendix-l.md) |
| `SEC-011` | `MOD-07, MOD-10` | High | `TC-PR-001` | Kiểm thử chống XSS và kiểm tra Header CSP (XSS & CSP Testing) | FR-PR-001, FR-RFQ-003 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-012` | `MOD-01` | High | `TC-AUTH-004` | Kiểm thử chống CSRF trên cơ chế Cookie phiên (CSRF Testing) | FR-AUTH-003 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-013` | `MOD-18` | Critical | `TC-SEC-006` | Kiểm thử tải tệp độc hại và cấu hình riêng tư MinIO (File Upload & Storage Testing) | FR-DOC-001, FR-DOC-002 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-014` | `MOD-23` | High | `TC-AUD-002` | Kiểm thử chống SSRF trong cấu hình Integration Webhook URL (SSRF Testing) | FR-AUD-002 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-015` | `MOD-17, MOD-23` | Critical | `TC-SEC-007` | Kiểm thử chữ ký HMAC Webhook thanh toán, Replay và Deduplication (Webhook Security Testing) | FR-PAY-003 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-016` | `MOD-22` | Critical | `TC-SEC-008` | Kiểm thử chống Prompt Injection trực tiếp và gián tiếp trên Trợ lý AI (AI Prompt Injection) | FR-AI-001, FR-AI-002 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-017` | `MOD-22` | Critical | `TC-SEC-008` | Kiểm thử AI không truy cập trái phép dữ liệu doanh nghiệp khác hoặc NCC khác (AI Multi-tenant & Supplier Isolation) | FR-AI-001, FR-AI-003 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-018` | `MOD-22` | Critical | `TC-SEC-009` | Kiểm thử AI không đọc tài liệu ngoài quyền và không tự thực hiện thao tác nghiệp vụ (AI Action & Doc Boundary) | FR-AI-001, FR-AI-002 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-019` | `MOD-23` | High | `TC-AUD-001` | Kiểm thử đặc quyền tối thiểu CSDL Database per Service và tính bất biến Audit Log (Database Security Testing) | FR-AUD-001 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-020` | `MOD-02, MOD-23` | High | `TC-AUD-002` | Kiểm thử bảo mật Container Docker, Secret Hygiene và quét lỗ hổng phụ thuộc (Docker & Dependency Testing) | FR-PLAT-005, FR-AUD-002 | Defined | [p.666](../appendices/appendix-l.md) |
| `SEC-021` | `MOD-01, MOD-02` | Critical | `TC-SEC-001` | Kiểm thử bảo mật Service-to-Service và chống giả mạo Internal Header bỏ qua API Gateway (Internal API & S2S Testing) | FR-AUTH-008, FR-PLAT-002 | Defined | [p.667](../appendices/appendix-l.md) |
| `SEC-022` | `MOD-19, MOD-23` | Critical | `TC-AUD-001` | Kiểm thử bảo mật Apache Kafka ACL/SASL và RabbitMQ Vhost/TLS (Message Broker Security Testing) | FR-AUD-001, FR-NOTI-001 | Defined | [p.667](../appendices/appendix-l.md) |