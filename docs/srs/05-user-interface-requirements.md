# Chương 5. Yêu cầu giao diện người dùng (User Interface Requirements)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `104` – `114`

---

<!-- pdf-page: 104 -->
#### [Trang 104 / 687]

# CHƯƠNG 5. YÊU CẦU GIAO DIỆN NGƯỜI DÙNG (USER INTERFACE REQUIREMENTS)

## 5.1. Nguyên tắc thiết kế giao diện (UI Design Principles)

- Nhất quán và rõ ràng theo ngữ cảnh vai trò (Role-Contextual Clarity): Tách biệt trực quan 3 cổng làm việc (Buyer Portal, Supplier Portal, Platform Admin Console) để người dùng luôn nhận biết chính xác tổ chức/tài khoản đang thao tác.

- Phản hồi tức thời và an toàn dữ liệu (Responsive & Safe Interaction): Mọi thao tác quan trọng (Gửi PR, Phê duyệt, Phát hành PO, Thanh toán) đều có hộp thoại xác nhận tóm tắt số tiền/đối tượng và tự gắn Idempotency-Key chống click đúp.

- Ngôn ngữ Việt – thuật ngữ chuẩn (Terminology Consistency): Toàn bộ nhãn màn hình, thông báo lỗi và trạng thái dùng thống nhất bảng thuật ngữ Chương 1, kèm Badge màu phân biệt trạng thái chứng từ.

- Thiết kế đáp ứng (Responsive Web Design): Tối ưu hiển thị bảng dữ liệu lớn trên desktop (>=1280px) với cuộn ngang bảng an toàn, đồng thời hỗ trợ thao tác xem và duyệt nhanh trên thiết bị >=375px.

## 5.2. Bố cục tổng thể (Application Layout)

Giao diện web ứng dụng mô hình App Shell chuẩn doanh nghiệp xây dựng trên React + TypeScript + Tailwind CSS + shadcn/ui gồm 4 vùng cố định: (1) Thanh điều hướng dọc bên trái (Sidebar Navigation) hiển thị động các module theo tập permissions hiện có của người dùng; (2) Thanh đầu trang (Top Bar) hiển thị tên Tenant/Supplier hiện tại, ô tìm kiếm nhanh mã chứng từ, chuông thông báo chưa đọc (Notification Drawer), nút mở ngăn kéo Trợ lý mua sắm AI và menu hồ sơ cá nhân; (3) Vùng nội dung chính (Main Workspace) chứa Breadcrumb, tiêu đề trang, thanh hành động chính, bộ lọc và bảng dữ liệu/biểu mẫu; (4) Hộp thoại / Ngăn kéo (Drawer/Modal) cho xem nhanh lịch sử phê duyệt, Audit Log hoặc khung chat AI.

## 5.3. Giao diện xác thực (Authentication Interface)

**Bảng 41. Đặc tả giao diện Đăng nhập, Đăng ký, Xác minh & Khôi phục mật khẩu (Authentication Screens)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cung cấp cổng đăng nhập phân biệt Buyer Organization (kèm Tenant Code), Supplier Portal và Platform Admin; hỗ trợ tự đăng ký NCC, xác minh email và đặt lại mật khẩu. |
| Người dùng mục tiêu (Users) | Tất cả người dùng chưa đăng nhập hoặc đang đổi mật khẩu. |
| Quyền truy cập (Access Control) | Public (có Rate Limit và kiểm tra khóa tạm sau 5 lần sai). |
| Thành phần giao diện (UI Components) | Card đăng nhập chọn loại Portal (Buyer / Supplier), Form nhập Tenant Code/Email/Password, liên kết Quên mật khẩu, màn hình Tự đăng ký NCC đa bước, Trang Quản lý phiên đăng nhập. |
| Dữ liệu hiển thị (Displayed Data) | Trạng thái xác minh email, danh sách phiên hoạt động (IP, trình duyệt, thời gian). |
| Bộ lọc (Filters) | Không áp dụng ở màn hình đăng nhập; màn quản lý phiên lọc theo trạng thái đang hoạt động. |
| Tìm kiếm (Search) | Không áp dụng. |
| Các hành động (Actions) | Đăng nhập, Đăng ký Supplier, Gửi lại email xác minh, Quên mật khẩu, Đặt lại mật khẩu, Đăng xuất / Thu hồi phiên thiết bị. |

---

<!-- pdf-page: 105 -->
#### [Trang 105 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: spinner trên nút Submit & khóa form. Empty: chưa có phiên khác. Error: banner lỗi trung tính khi sai thông tin hoặc thông báo thời gian mở khóa 423. Success: chuyển hướng vào Portal tương ứng. |
| Quy tắc xác thực đầu vào (Validation Rules) | Zod schema kiểm tra email RFC, tenantCode bắt buộc khi chọn Buyer, mật khẩu >= 10 ký tự đủ chữ hoa/thường/số/ký tự đặc biệt. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Chuyển hướng về /login nếu JWT/Refresh Token hết hạn hoặc bị thu hồi (ERR-AUTH-004). |

## 5.4. Giao diện quản trị nền tảng (Platform Admin Interface)

**Bảng 42. Đặc tả giao diện Cổng quản trị nền tảng (Platform Admin Console)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cho phép Platform Admin quản lý danh sách Tenant, gói dịch vụ thuê bao, kích hoạt/tạm ngừng Tenant, cấu hình tham số toàn cục và xem sức khỏe nền tảng. |
| Người dùng mục tiêu (Users) | Platform Admin (ACT-01). |
| Quyền truy cập (Access Control) | PERM-PLAT-READ, PERM-PLAT-MANAGE (System Scope). |
| Thành phần giao diện (UI Components) | KPI Cards tổng hợp nền tảng, Bảng Tenant, Modal Khởi tạo Tenant, Drawer Chi tiết gói thuê bao & Quota, Bảng Cấu hình PlatformSetting. |
| Dữ liệu hiển thị (Displayed Data) | Mã Tenant, Tên doanh nghiệp, Gói cước, Trạng thái (ACTIVE/SUSPENDED), % sử dụng User/Storage/AI Token, số lỗi hệ thống 24h. |
| Bộ lọc (Filters) | Trạng thái Tenant, Gói dịch vụ, Ngày tạo. |
| Tìm kiếm (Search) | Tìm theo tenant_code, tên doanh nghiệp, MST. |
| Các hành động (Actions) | Tạo Tenant mới, Kích hoạt, Tạm ngừng (yêu cầu lý do), Gia hạn/Đổi gói Subscription, Cập nhật PlatformSetting. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: Skeleton table. Empty: thông báo chưa có Tenant phù hợp bộ lọc. Error: toast/alert mã lỗi. Success: cập nhật bảng tức thì qua TanStack Query invalidation. |
| Quy tắc xác thực đầu vào (Validation Rules) | Bắt buộc lý do khi chuyển Tenant sang SUSPENDED/TERMINATED; kiểm tra start_date <= end_date. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Tài khoản Buyer hoặc Supplier truy cập URL /platform/* bị chặn ngay bằng trang 403 Forbidden. |

## 5.5. Giao diện doanh nghiệp (Buyer Portal)

**Bảng 43. Đặc tả giao diện Cổng điều hành doanh nghiệp mua hàng (Buyer Admin & Org Portal)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cung cấp không gian cho Company Admin và Finance Officer cấu hình thông tin công ty, chi nhánh, cây phòng ban, nhân sự, vai trò RBAC, kỳ ngân sách và quy trình phê duyệt. |
| Người dùng mục tiêu (Users) | Company Admin (ACT-03), Finance Officer (ACT-09). |

---

<!-- pdf-page: 106 -->
#### [Trang 106 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Quyền truy cập (Access Control) | PERM-ORG-MANAGE, PERM-AUTH-ROLE-MANAGE, PERM-BUD-MANAGE, PERM-APR-CONFIG. |
| Thành phần giao diện (UI Components) | Tab Hồ sơ công ty & Chi nhánh, Sơ đồ cây Phòng ban tương tác, Bảng Nhân viên & Phân quyền, Ma trận Role-Permission, Bảng Ngân sách & Biểu đồ sử dụng, Trình thiết kế Workflow theo bước/điều kiện. |
| Dữ liệu hiển thị (Displayed Data) | Cây phòng ban, trưởng phòng, số dư ngân sách (Allocated, Reserved, Committed, Consumed, Available), các phiên bản Workflow. |
| Bộ lọc (Filters) | Phòng ban, Trạng thái nhân viên, Kỳ ngân sách, Trạng thái phiên bản Workflow. |
| Tìm kiếm (Search) | Tìm nhân viên theo mã/tên/email; tìm hạng mục ngân sách. |
| Các hành động (Actions) | Tạo/Sửa phòng ban, Gán vai trò RBAC, Mở/Đóng kỳ ngân sách, Điều chỉnh ngân sách, Phát hành phiên bản Workflow mới. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: skeleton tree/table. Empty: hướng dẫn thiết lập bước đầu onboarding. Error: giữ nguyên dữ liệu form khi lỗi validation/409. Success: toast xác nhận & log kiểm toán. |
| Quy tắc xác thực đầu vào (Validation Rules) | Chống gán phòng ban vòng lặp, kiểm tra số tiền ngân sách >= 0, không cho giảm ngân sách âm số dư khả dụng. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Ẩn các tab quản trị không có quyền và hiển thị trang 403 nếu truy cập trực tiếp qua URL. |

## 5.6. Giao diện nhân viên doanh nghiệp (Employee Workspace)

**Bảng 44. Đặc tả giao diện Không gian làm việc nhân viên & tổng quan cá nhân (Employee Workspace)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Màn hình trang chủ làm việc hằng ngày cho nhân viên và trưởng phòng theo dõi PR của mình/phòng ban, thông báo cần xử lý và lối tắt tạo yêu cầu nhanh. |
| Người dùng mục tiêu (Users) | Requester (ACT-04), Department Manager (ACT-05), All Buyer Employees. |
| Quyền truy cập (Access Control) | Đã đăng nhập Buyer Portal (PERM-PR-READ, PERM-NOTI-READ). |
| Thành phần giao diện (UI Components) | Thẻ tóm tắt việc cần làm (PR nháp, PR đang duyệt, PR bị trả sửa, Việc cần duyệt), Bảng PR gần đây, Bảng thông báo mới, Nút hành động nhanh 'Tạo PR mới' & 'Hỏi Trợ lý AI'. |
| Dữ liệu hiển thị (Displayed Data) | Danh sách PR thuộc phạm vi cá nhân/phòng ban, trạng thái ngân sách phòng ban (nếu có quyền), thông báo chưa đọc. |
| Bộ lọc (Filters) | Trạng thái PR, Khoảng thời gian. |
| Tìm kiếm (Search) | Tìm theo mã PR-* hoặc tiêu đề nhu cầu. |
| Các hành động (Actions) | Mở nhanh biểu mẫu tạo PR, Sao chép PR cũ, Xem chi tiết, Đánh dấu đã đọc thông báo. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: skeleton cards. Empty: CTA mời tạo yêu cầu mua hàng đầu tiên. Error: banner thử lại khi mất kết nối API. Success: cập nhật badge số lượng realtime khi refetch. |
| Quy tắc xác thực đầu vào (Validation Rules) | Không áp dụng nhập liệu phức tạp ở trang chủ. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Redirect về /login nếu chưa xác thực; không hiển thị khối ngân sách/phê duyệt nếu user không có quyền tương ứng. |

---

<!-- pdf-page: 107 -->
#### [Trang 107 / 687]

## 5.7. Giao diện nhà cung cấp (Supplier Portal)

**Bảng 45. Đặc tả giao diện Cổng giao dịch Nhà cung cấp (Supplier Portal)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Không gian làm việc riêng biệt cho Nhà cung cấp quản lý hồ sơ pháp lý, nhận lời mời Buyer, xem RFQ được mời, nộp báo giá, xác nhận PO, gửi hóa đơn và theo dõi thanh toán. |
| Người dùng mục tiêu (Users) | Supplier (ACT-11). |
| Quyền truy cập (Access Control) | PERM-SUP-PORTAL, PERM-RFQ-SUP-VIEW, PERM-QUO-SUBMIT, PERM-PO-CONFIRM, PERM-INV-SUBMIT. |
| Thành phần giao diện (UI Components) | Banner trạng thái hồ sơ KYB & danh sách Buyer đang hợp tác độc lập, Bảng RFQ đang mời kèm đồng hồ đếm ngược hạn nộp, Bảng PO chờ xác nhận, Bảng Hóa đơn & Lịch sử thanh toán, Form Hồ sơ & Tài liệu pháp lý. |
| Dữ liệu hiển thị (Displayed Data) | Chỉ dữ liệu của chính Supplier đó theo từng Buyer hợp tác; tuyệt đối không hiển thị danh sách hay giá của đối thủ. |
| Bộ lọc (Filters) | Buyer liên kết, Trạng thái RFQ/PO/Hóa đơn, Hạn nộp. |
| Tìm kiếm (Search) | Tìm theo mã RFQ, mã PO, số Hóa đơn, tên Buyer. |
| Các hành động (Actions) | Cập nhật hồ sơ & chứng chỉ, Chấp nhận lời mời token, Đặt câu hỏi làm rõ RFQ, Tạo/Nộp/Rút Báo giá, Xác nhận PO, Nộp Hóa đơn. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: spinner/skeleton. Empty: thông báo chưa có RFQ được mời. Error: thông báo rõ khi hết hạn nộp báo giá hoặc sai revision PO. Success: biên nhận xác nhận nộp báo giá/PO. |
| Quy tắc xác thực đầu vào (Validation Rules) | Kiểm tra hạn chót nộp báo giá, đủ dòng nếu RFQ không cho chào một phần, bắt buộc file PDF/XML hợp lệ khi nộp hóa đơn. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Mọi URL dẫn tới ID của Buyer khác hoặc báo giá đối thủ đều trả màn hình 403 Không có quyền truy cập. |

## 5.8. Giao diện quản lý nhà cung cấp (Supplier Management Interface)

**Bảng 46. Đặc tả giao diện Màn hình Quản lý Nhà cung cấp & Quan hệ BuyerSupplier (Supplier Management)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cho phép bộ phận mua sắm của Buyer mời NCC mới, thẩm định hồ sơ pháp lý, phê duyệt/tạm ngừng/chặn quan hệ BuyerSupplier và quản lý danh mục sản phẩm cung ứng. |
| Người dùng mục tiêu (Users) | Procurement Officer (ACT-06), Procurement Manager (ACT-07). |
| Quyền truy cập (Access Control) | PERM-SUP-READ, PERM-SUP-INVITE, PERM-SUP-APPROVE. |
| Thành phần giao diện (UI Components) | Bảng danh sách BuyerSupplier với Badge trạng thái độc lập, Modal Gửi lời mời NCC, Drawer Hồ sơ pháp lý & Chứng chỉ có hạn hết hiệu lực, Tab Lịch sử PO/Hóa đơn/Đánh giá tại Buyer. |
| Dữ liệu hiển thị (Displayed Data) | Mã NCC nội bộ, Tên pháp lý, MST, Trạng thái quan hệ (APPROVED/SUSPENDED/...), Điều khoản thanh toán, Mức rủi ro, Ngày hết hạn chứng chỉ. |
| Bộ lọc (Filters) | Trạng thái quan hệ, Ngành hàng, Mức rủi ro, Tài liệu sắp hết hạn. |
| Tìm kiếm (Search) | Tìm theo tên công ty, MST, mã NCC nội bộ, email liên hệ. |

---

<!-- pdf-page: 108 -->
#### [Trang 108 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Các hành động (Actions) | Mời NCC mới, Thẩm định KYB, Phê duyệt / Tạm ngừng / Chặn (bắt buộc nhập lý do), Cập nhật điều khoản thanh toán. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: skeleton. Empty: gợi ý gửi lời mời NCC đầu tiên. Error: báo lỗi 409 nếu xung đột version. Success: toast cập nhật trạng thái quan hệ. |
| Quy tắc xác thực đầu vào (Validation Rules) | Email mời hợp lệ; bắt buộc nhập lý do khi chuyển sang SUSPENDED hoặc BLACKLISTED. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Procurement Officer chỉ có quyền Xem và Mời sẽ không thấy nút Phê duyệt/Chặn (và bị chặn ở Backend 403 nếu gọi API). |

## 5.9. Giao diện yêu cầu mua hàng (Purchase Requisition Interface)

**Bảng 47. Đặc tả giao diện Màn hình Yêu cầu mua hàng (PR Form & Detail)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cho phép tạo, chỉnh sửa, sao chép, theo dõi tiến độ phê duyệt, kiểm tra dự toán ngân sách và tách PR sang nhiều RFQ/PO. |
| Người dùng mục tiêu (Users) | Requester (ACT-04), Department Manager (ACT-05), Procurement Officer (ACT-06). |
| Quyền truy cập (Access Control) | PERM-PR-CREATE, PERM-PR-READ, PERM-PR-SPLIT. |
| Thành phần giao diện (UI Components) | Bảng danh sách PR, Biểu mẫu tạo/sửa PR với bảng dòng hàng động (chọn từ Catalog hoặc nhập tự do), Thẻ kiểm tra ngân sách khả dụng realtime, Khu vực đính kèm tài liệu, Timeline phê duyệt và Modal Tách phân bổ PR. |
| Dữ liệu hiển thị (Displayed Data) | Mã PR, Loại mua sắm (STANDARD_RFQ/DIRECT/EMERGENCY), Tổng dự toán, Trạng thái ngân sách, Số lượng đã phân bổ/còn lại từng dòng. |
| Bộ lọc (Filters) | Trạng thái PR, Phòng ban, Loại mua sắm, Mức khẩn cấp, Khoảng ngày. |
| Tìm kiếm (Search) | Tìm theo pr_number, tiêu đề, tên mặt hàng, người tạo. |
| Các hành động (Actions) | Lưu nháp, Sao chép, Hủy PR, Gửi phê duyệt (Submit), Thu hồi (Withdraw), Tách PR vào RFQ/PO. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: indicator khi tính ngân sách/submit. Empty: chưa có PR. Error: hiển thị banner chi tiết nếu vượt ngân sách ERR-BUD-001 và giữ nguyên dữ liệu form. Success: hiển thị mã PR và trạng thái PENDING_APPROVAL. |
| Quy tắc xác thực đầu vào (Validation Rules) | Tối thiểu 1 dòng hàng, requested_qty > 0, bắt buộc lý do nếu DIRECT_PURCHASE/EMERGENCY. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Requester không xem được PR của người khác/phòng ban khác; PR đang chờ duyệt chuyển toàn bộ input sang chế độ Read-only. |

## 5.10. Giao diện phê duyệt (Approval Interface)

**Bảng 48. Đặc tả giao diện Trung tâm phê duyệt & Ủy quyền (Approval Center)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Tổng hợp mọi nhiệm vụ cần phê duyệt (PR, Kế hoạch, Award, PO, Hợp đồng, Hóa đơn, Thanh toán) vào một hộp thư tập trung kèm lịch sử quyết định và thiết lập ủy quyền. |

---

<!-- pdf-page: 109 -->
#### [Trang 109 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Người dùng mục tiêu (Users) | Approver (ACT-08), Department Manager, Procurement Manager, Finance Officer. |
| Quyền truy cập (Access Control) | PERM-APR-DECIDE. |
| Thành phần giao diện (UI Components) | Danh sách chờ duyệt phân loại theo loại chứng từ, Khung xem chi tiết chứng từ + kiểm tra ngân sách + tài liệu đính kèm cạnh nhau (Split-view), Thanh hành động Approve/Reject/Request Revision, Tab Quản lý Ủy quyền có thời hạn. |
| Dữ liệu hiển thị (Displayed Data) | Thông tin chứng từ, Người gửi, Bước hiện tại, Chế độ bước (ANY_ONE/ALL_PARALLEL), Hạn SLA, Lịch sử các bước trước. |
| Bộ lọc (Filters) | Loại chứng từ, Trạng thái (Chờ tôi duyệt / Đã xử lý), Quá hạn SLA. |
| Tìm kiếm (Search) | Tìm theo mã chứng từ, tên người gửi. |
| Các hành động (Actions) | Phê duyệt, Từ chối (bắt buộc nhập lý do), Yêu cầu chỉnh sửa (bắt buộc nhập lý do), Thiết lập/Hủy ủy quyền. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: khóa nút tránh bấm 2 lần. Empty: thông báo 'Bạn đã xử lý hết yêu cầu chờ duyệt'. Error: báo 409 nếu đồng nghiệp đã duyệt xong bước ANY_ONE trước đó. Success: chuyển sang hồ sơ tiếp theo. |
| Quy tắc xác thực đầu vào (Validation Rules) | Bắt buộc nhập comment khi Từ chối/Yêu cầu sửa; validate start_at < end_at khi ủy quyền. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Không hiển thị nút Approve nếu user chính là submitter_id (chống tự phê duyệt) hoặc không nằm trong danh sách assignee hiện hành. |

## 5.11. Giao diện RFQ và báo giá (RFQ and Quotation Interface)

**Bảng 49. Đặc tả giao diện Màn hình Quản lý RFQ & Thu thập Báo giá (RFQ Workspace)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cho phép bộ phận mua sắm tạo, phát hành, gia hạn, trao đổi làm rõ Q&A và theo dõi phản hồi báo giá từ nhiều nhà cung cấp. |
| Người dùng mục tiêu (Users) | Procurement Officer (ACT-06), Procurement Manager (ACT-07). |
| Quyền truy cập (Access Control) | PERM-RFQ-MANAGE, PERM-QUO-READ. |
| Thành phần giao diện (UI Components) | Stepper tạo RFQ (1. Chọn dòng PR -> 2. Chọn NCC Approved -> 3. Thời hạn & Quy cách -> 4. Phát hành), Bảng theo dõi trạng thái từng NCC mời, Tab Hỏi đáp làm rõ (Private/Public), Modal Gia hạn/Đóng/Hủy RFQ. |
| Dữ liệu hiển thị (Displayed Data) | Mã RFQ, Phiên bản RFQ hiện tại, Đồng hồ đếm ngược tới hạn nộp, Danh sách NCC mời & trạng thái (Invited/Viewed/Declined/Quoted), Lịch sử Q&A. |
| Bộ lọc (Filters) | Trạng thái RFQ, Người phụ trách, Hạn đóng thầu. |
| Tìm kiếm (Search) | Tìm theo mã RFQ-*, tiêu đề gói thầu, tên NCC. |
| Các hành động (Actions) | Phát hành RFQ, Gia hạn thời hạn (tăng version), Trả lời câu hỏi (Private/All Invited), Đóng RFQ, Hủy RFQ (kèm lý do). |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: skeleton. Empty: chưa có câu hỏi/báo giá. Error: cảnh báo nếu chọn NCC chưa APPROVED hoặc hạn nộp trong quá khứ. Success: thông báo phát hành & gửi email thành công. |
| Quy tắc xác thực đầu vào (Validation Rules) | submission_deadline > now; ít nhất 1 mặt hàng và 1 NCC hợp lệ. |

---

<!-- pdf-page: 110 -->
#### [Trang 110 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Người dùng không có PERM-RFQ-MANAGE chỉ xem (nếu được phép) hoặc nhận 403; ẩn chi tiết giá niêm phong nếu bật chế độ chờ đóng thầu. |

## 5.12. Giao diện đánh giá nhà cung cấp (Supplier Evaluation Interface)

**Bảng 50. Đặc tả giao diện Màn hình So sánh Báo giá, Trao thầu & Hiệu suất NCC (Evaluation & Award)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cung cấp ma trận so sánh báo giá song song nhiều NCC, bảng chấm điểm theo trọng số 100%, giao diện chia khối lượng trao thầu (Split Award) và thẻ điểm hiệu suất NCC. |
| Người dùng mục tiêu (Users) | Procurement Officer (ACT-06), Procurement Manager (ACT-07). |
| Quyền truy cập (Access Control) | PERM-EVAL-SCORE, PERM-EVAL-AWARD, PERM-PERF-MANAGE. |
| Thành phần giao diện (UI Components) | Bảng Ma trận So sánh (dòng = hạng mục RFQ, cột = các Supplier kèm tô màu giá thấp nhất/lead time ngắn nhất), Panel Trợ lý AI tóm tắt chênh lệch, Form Chấm điểm trọng số, Bộ phân bổ Split Award (%) / Số lượng từng dòng, Thẻ điểm hiệu suất OTD/Defect Rate. |
| Dữ liệu hiển thị (Displayed Data) | Đơn giá từng dòng, Thuế, Chiết khấu, Tổng giá trị, Lead time, Điểm lịch sử NCC, Tổng điểm quy đổi, Lý do chọn thầu. |
| Bộ lọc (Filters) | Trạng thái đánh giá, Nhóm tiêu chí. |
| Tìm kiếm (Search) | Tìm theo tên NCC hoặc tên mặt hàng trong ma trận. |
| Các hành động (Actions) | Cấu hình trọng số (100%), Lưu điểm, Gọi AI Phân tích báo giá, Tạo & Gửi duyệt Quyết định Award (1 NCC hoặc Split Award). |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: tính toán bảng ma trận. Empty: chưa có báo giá hợp lệ. Error: báo đỏ nếu tổng trọng số != 100% hoặc tổng lượng chia > lượng RFQ. Success: chuyển sang trạng thái chờ duyệt trao thầu. |
| Quy tắc xác thực đầu vào (Validation Rules) | Tổng trọng số == 100%; 0 <= rawScore <= maxScore; bắt buộc nhập selectionRationale. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Chặn thao tác phê duyệt Award nếu không có PERM-EVAL-AWARD. |

## 5.13. Giao diện PO và hợp đồng (Purchase Order and Contract Interface)

**Bảng 51. Đặc tả giao diện Màn hình Đơn đặt hàng và Hợp đồng (PO & Contract Management)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Quản lý danh sách và chi tiết PO (từ Award, Hợp đồng khung hoặc Mua trực tiếp/khẩn cấp), theo dõi phiên bản Revision và quản lý Hợp đồng kèm cảnh báo hết hạn. |
| Người dùng mục tiêu (Users) | Procurement Officer (ACT-06), Procurement Manager (ACT-07), Finance Officer (ACT-09). |
| Quyền truy cập (Access Control) | PERM-PO-MANAGE, PERM-CON-MANAGE. |
| Thành phần giao diện (UI Components) | Bảng PO với thanh tiến độ nhận hàng & hóa đơn, Form tạo/sửa PO kiểm tra trần Hợp đồng & Ngân sách, Diff viewer so sánh các PO Revision, Bảng Hợp đồng với badge cảnh báo hết hạn, Tab Phụ lục ContractVersion. |

---

<!-- pdf-page: 111 -->
#### [Trang 111 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Dữ liệu hiển thị (Displayed Data) | Mã PO/Contract, NCC, Nguồn tạo, Giá trị trần/đã dùng Hợp đồng, Trạng thái xác nhận của NCC, Lũy kế ordered / accepted /invoiced. |
| Bộ lọc (Filters) | Trạng thái PO/Contract, NCC, Nguồn PO, Hợp đồng sắp hết hạn (30/15/7 ngày). |
| Tìm kiếm (Search) | Tìm theo mã PO, mã Hợp đồng, tên NCC. |
| Các hành động (Actions) | Tạo PO, Phát hành PO, Sửa đổi tạo Revision mới, Hủy PO, Tạo/Kích hoạt/Gia hạn/Chấm dứt Hợp đồng, Tóm tắt Hợp đồng bằng AI. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: skeleton. Empty: chưa có PO/Hợp đồng. Error: cảnh báo đỏ ERR-CON-001 khi vượt giá trị trần hợp đồng. Success: phát hành PO & gửi thông báo NCC. |
| Quy tắc xác thực đầu vào (Validation Rules) | Ngày hết hạn hợp đồng >= ngày bắt đầu; bắt buộc lý do khi sửa PO hoặc chấm dứt hợp đồng. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Không cho sửa hoặc hủy PO khi đã có GR/Invoice; chỉ người có quyền mới thấy nút Phát hành/Chấm dứt. |

## 5.14. Giao diện nhận hàng (Goods Receiving Interface)

**Bảng 52. Đặc tả giao diện Màn hình Nhận hàng, Kiểm tra chất lượng và Trả hàng (Receiving & QC)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cho phép nhân viên kho lập phiếu nhận hàng nhiều đợt theo PO, thực hiện kiểm tra chất lượng (QC) và lập phiếu trả hàng lỗi cho NCC. |
| Người dùng mục tiêu (Users) | Warehouse Staff (ACT-10), Procurement Officer (ACT-06). |
| Quyền truy cập (Access Control) | PERM-GR-MANAGE. |
| Thành phần giao diện (UI Components) | Bộ chọn PO cần nhận hàng (chỉ hiện các PO còn số lượng chưa nhận), Bảng nhập số lượng thực nhận từng dòng kèm số lượng còn lại tối đa, Form Biên bản QC nhập passed_qty / failed_qty + mã lỗi + đính kèm ảnh, Modal Lập Phiếu trả hàng. |
| Dữ liệu hiển thị (Displayed Data) | Mã GR, Mã PO, Số phiếu giao hàng NCC, Số lượng đặt / đã nhận /còn lại / đạt QC / lỗi QC. |
| Bộ lọc (Filters) | Trạng thái GR/QC, Chi nhánh nhận hàng, Khoảng ngày nhận. |
| Tìm kiếm (Search) | Tìm theo mã GR, mã PO, số phiếu giao hàng, tên NCC. |
| Các hành động (Actions) | Lưu phiếu nhận hàng, Nhập kết quả QC, Xác nhận GR (Confirm), Tạo Phiếu trả hàng (PurchaseReturn). |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: spinner khi khóa kiểm tra số lượng PO. Empty: không có PO chờ nhận. Error: báo đỏ ngay nếu nhập nhận vượt số lượng còn lại. Success: cập nhật tiến độ nhận hàng trên PO. |
| Quy tắc xác thực đầu vào (Validation Rules) | received_qty > 0 và <= remaining_qty; passed_qty + failed_qty == received_qty; bắt buộc defect_code nếu có hàng lỗi. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Kho chi nhánh chỉ thao tác phiếu nhận thuộc Tenant; không cho xác nhận nếu thiếu PERM-GR-MANAGE. |

---

<!-- pdf-page: 112 -->
#### [Trang 112 / 687]

## 5.15. Giao diện hóa đơn và thanh toán (Invoice and Payment Interface)

**Bảng 53. Đặc tả giao diện Màn hình Hóa đơn, Đối chiếu ba bên và Thanh toán (Invoice & Payment)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cho phép kế toán tiếp nhận hóa đơn (có hỗ trợ AI OCR xem trước), thực hiện đối chiếu ba bên PO–GR–Invoice, xử lý sai lệch và thực hiện thanh toán nhiều đợt. |
| Người dùng mục tiêu (Users) | Finance Officer (ACT-09). |
| Quyền truy cập (Access Control) | PERM-INV-PROCESS, PERM-PAY-MANAGE, PERM-PAY-APPROVE. |
| Thành phần giao diện (UI Components) | Màn hình chia đôi (Split View: Trái = Trình xem PDF hóa đơn, Phải = Dữ liệu hóa đơn trích xuất OCR để kiểm tra), Bảng Đối chiếu ba bên hiển thị trực quan cột PO / GR(QC) / Invoice và cột Chênh lệch màu đỏ/xanh, Bảng Tạo & Phân bổ Thanh toán nhiều đợt. |
| Dữ liệu hiển thị (Displayed Data) | Số hóa đơn, PO/GR liên kết, Chênh lệch lượng & tiền, Trạng thái đối chiếu, Dư nợ chưa thanh toán, Lịch sử đợt chi và Webhook đối soát. |
| Bộ lọc (Filters) | Trạng thái hóa đơn (DISCREPANCY_HOLD, APPROVED, PARTIALLY_PAID, PAID), NCC, Hạn thanh toán. |
| Tìm kiếm (Search) | Tìm theo số hóa đơn, mã PO, mã thanh toán, tên NCC. |
| Các hành động (Actions) | Chạy OCR trích xuất, Nộp hóa đơn, Chạy Đối chiếu 3 bên, Giải trình/Từ chối sai lệch, Lập Đề nghị thanh toán, Thực hiện Thanh toán (Idempotent), Đối soát chứng từ. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: trạng thái chờ OCR hoặc xử lý giao dịch ngân hàng. Empty: chưa có hóa đơn chờ đối chiếu. Error: cảnh báo trùng số hóa đơn ERR-INV-001 hoặc vượt số dư nợ ERR-PAY-001. Success: cập nhật thanh toán và trạng thái PAID. |
| Quy tắc xác thực đầu vào (Validation Rules) | Chống trùng (supplier_id, invoice_number); bắt buộc resolution_note khi xử lý ngoại lệ sai lệch; tổng phân bổ thanh toán <= số dư còn lại. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Chặn nút Thanh toán nếu hóa đơn chưa qua bước APPROVED hoặc user thiếu PERM-PAY-MANAGE. |

## 5.16. Giao diện báo cáo (Reporting Interface)

**Bảng 54. Đặc tả giao diện Bảng điều khiển và Báo cáo phân tích mua sắm (Dashboard & Analytics)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Trực quan hóa tình hình mua sắm, ngân sách, tiến độ chứng từ và hiệu suất nhà cung cấp theo đúng phạm vi quyền, hỗ trợ xuất tệp báo cáo. |
| Người dùng mục tiêu (Users) | Requester, Department Manager, Procurement Officer/Manager, Finance Officer. |
| Quyền truy cập (Access Control) | PERM-ANA-READ (áp dụng lọc dữ liệu theo Own / Department /Tenant Scope). |
| Thành phần giao diện (UI Components) | Hàng KPI Cards (Tổng chi tiêu, PR chờ duyệt, RFQ mở, PO đang chạy, Hàng chờ nhận, Hóa đơn chờ xử lý), Biểu đồ Recharts (Chi tiêu theo tháng, theo phòng ban, theo danh mục, So sánh Ngân sách vs Thực chi, Top NCC), Bảng chi tiết & Nút Xuất XLSX/CSV/PDF. |
| Dữ liệu hiển thị (Displayed Data) | Số liệu tổng hợp được Backend lọc sạch đúng phạm vi phòng ban/Tenant của người dùng. |

---

<!-- pdf-page: 113 -->
#### [Trang 113 / 687]


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Bộ lọc (Filters) | Khoảng thời gian, Kỳ ngân sách, Phòng ban (khóa nếu Dept Scope), Danh mục sản phẩm. |
| Tìm kiếm (Search) | Tìm kiếm nhanh trong bảng phân tích chi tiết. |
| Các hành động (Actions) | Thay đổi bộ lọc, Xem chi tiết drill-down sang chứng từ, Xuất báo cáo Excel/CSV/PDF. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: skeleton charts. Empty: thông báo chưa có giao dịch trong kỳ lọc. Error: nút tải lại widget lỗi. Success: tải tệp báo cáo hoàn tất. |
| Quy tắc xác thực đầu vào (Validation Rules) | date_from <= date_to. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Người dùng phạm vi phòng ban không xem được số liệu của phòng ban khác; nút xuất ẩn hoặc bị chặn nếu thiếu quyền. |

## 5.17. Giao diện trợ lý AI (AI Assistant Interface)

**Bảng 55. Đặc tả giao diện Giao diện Trợ lý mua sắm AI (AI Procurement Assistant Drawer & Insights)**


| Thuộc tính giao diện (UI Specification Field) | Mô tả chi tiết (Specification) |
| --- | --- |
| Mục đích (Purpose) | Cung cấp cửa sổ hội thoại ngôn ngữ tự nhiên và các panel hỗ trợ thông minh (Tóm tắt PR/Hợp đồng, Gợi ý soạn PR/RFQ, So sánh báo giá, Cảnh báo bất thường) có trích dẫn nguồn. |
| Người dùng mục tiêu (Users) | Buyer Users có quyền PERM-AI-USE. |
| Quyền truy cập (Access Control) | PERM-AI-USE + Kiểm tra quyền đọc trên từng chứng từ ngữ cảnh. |
| Thành phần giao diện (UI Components) | Ngăn kéo chat nổi (AI Drawer) lưu lịch sử hội thoại, Chip gợi ý câu hỏi theo màn hình đang mở, Thẻ trích dẫn chứng từ có link bấm xem trực tiếp (citations), Panel kết quả phân tích có nhãn cảnh báo 'Nội dung hỗ trợ tham khảo – cần người dùng xác nhận' và nút 'Áp dụng vào bản nháp' / 'Bỏ qua'. |
| Dữ liệu hiển thị (Displayed Data) | Lịch sử hội thoại cá nhân, câu trả lời AI, danh sách chứng từ nguồn trích dẫn, độ tin cậy OCR. |
| Bộ lọc (Filters) | Lọc danh sách hội thoại AI theo thời gian hoặc ngữ cảnh chứng từ. |
| Tìm kiếm (Search) | Tìm lại lịch sử hỏi đáp trước đó của bản thân. |
| Các hành động (Actions) | Gửi câu hỏi, Mở hội thoại mới, Yêu cầu tóm tắt/phân tích, Đưa gợi ý vào form nháp (không tự submit/duyệt), Đánh dấu Chấp nhận/Bỏ qua gợi ý. |
| Trạng thái UI (Loading / Empty / Error / Success) | Loading: hiệu ứng streaming / đang phân tích. Empty: hiển thị hướng dẫn gợi ý câu hỏi hợp lệ. Error: thông báo thân thiện khi lỗi kết nối/quá quota/bị chặn chính sách ERR-AI-001 kèm hướng dẫn thao tác thủ công. Success: hiển thị câu trả lời có nguồn trích dẫn. |
| Quy tắc xác thực đầu vào (Validation Rules) | Giới hạn độ dài đầu vào, lọc ký tự điều khiển bất thường. |
| Hành vi khi không đủ quyền (Unauthorized Behavior) | Ẩn nút Trợ lý AI nếu thiếu PERM-AI-USE; mọi yêu cầu đọc dữ liệu ngoài phạm vi bị chặn và thông báo rõ giới hạn quyền. |

## 5.18. Trạng thái giao diện (UI States)

Mọi màn hình dữ liệu và biểu mẫu trong Procurement Hub bắt buộc xử lý nhất quán bốn trạng thái chuẩn:

---

<!-- pdf-page: 114 -->
#### [Trang 114 / 687]

**Bảng 56. Quy chuẩn 4 trạng thái giao diện người dùng (Standard UI States Specification)**


| Trạng thái UI | Quy chuẩn hiển thị và hành vi bắt buộc |
| --- | --- |
| Loading (Đang tải) | Sử dụng Skeleton Placeholder khớp bố cục bảng/card khi tải dữ liệu lần đầu; hiển thị Spinner và vô hiệu hóa (disable) nút bấm ngay khi đang gửi giao dịch ghi (Submit/Approve/Pay) để chống click đúp. |
| Empty (Trống dữ liệu) | Hiển thị biểu tượng minh họa tối giản kèm thông điệp giải thích rõ nguyên nhân (chưa có dữ liệu hay không khớp bộ lọc) và nút hành động gợi ý (ví dụ 'Xóa bộ lọc' hoặc 'Tạo PR mới'). |
| Error (Lỗi) | Phân biệt lỗi Validation tại từng trường nhập (viền đỏ + thông báo ngay dưới input) và lỗi hệ thống/nghiệp vụ mức trang (Alert banner hiển thị mã lỗi ERR-* và Trace ID khi cần hỗ trợ), bảo toàn nguyên vẹn dữ liệu người dùng đã nhập. |
| Success (Thành công) | Hiển thị Toast xác nhận ngắn gọn kèm mã chứng từ vừa tạo/cập nhật và tự động làm mới dữ liệu liên quan qua TanStack Query. |

## 5.19. Khả năng sử dụng và tiếp cận (Usability and Accessibility)

- Tuân thủ WCAG 2.1 Level AA: Độ tương phản màu chữ chính trên nền đạt tối thiểu 4.5:1; không chỉ dùng màu sắc để phân biệt trạng thái (luôn kết hợp chữ và biểu tượng trên Badge trạng thái).

- Điều hướng bàn phím đầy đủ: Hỗ trợ hoàn chỉnh phím Tab, Shift+Tab, Enter, Escape cho toàn bộ menu, modal, dropdown và bảng dữ liệu với vòng tiêu điểm (focus-visible) rõ ràng.

- Ngữ nghĩa HTML & ARIA: Mọi input đều gắn <label> tường minh, thông báo lỗi sử dụng aria-live='polite' và aria-describedby để hỗ trợ trình đọc màn hình.

- Phòng ngừa sai sót người dùng: Mọi thao tác hủy chứng từ, tạm ngừng nhà cung cấp, chấm dứt hợp đồng hoặc giải ngân thanh toán đều có hộp thoại xác nhận tóm tắt và yêu cầu nhập lý do khi bắt buộc.

---
