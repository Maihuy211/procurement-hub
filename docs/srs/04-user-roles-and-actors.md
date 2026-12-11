# Chương 4. Tác nhân và phân quyền (Actors and Access Control)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `95` – `103`

---

<!-- pdf-page: 95 -->
#### [Trang 95 / 687]

# CHƯƠNG 4. TÁC NHÂN VÀ PHÂN QUYỀN (ACTORS AND ACCESS CONTROL)

## 4.1. Danh sách tác nhân (Actor Catalogue)

Hệ thống phân định 13 tác nhân tham gia vận hành và tích hợp, tách biệt rõ tác nhân quản trị nền tảng, các vai trò nội bộ trong Tổ chức mua hàng, đối tác Nhà cung cấp và các hệ thống bên ngoài:

**Bảng 38. Danh mục tác nhân hệ thống Procurement Hub (Actor Catalogue)**


| Actor ID | Tên tác nhân (Tiếng Việt /English) | Phân loại | Phạm vi dữ liệu (Data Scope) | Mô tả trách nhiệm |
| --- | --- | --- | --- | --- |
| ACT-01 | Quản trị viên nền tảng (Platform Admin) | Platform | System Scope | Người vận hành cấp nền tảng SaaS (BẮT BUỘC xác thực đa yếu tố MFA/TOTP khi đăng nhập), quản lý Tenant, gói cước, cấu hình hệ thống toàn cục, giám sát an toàn và mức sử dụng tài nguyên/AI (không truy cập trái phép dữ liệu giao dịch kinh doanh nội bộ của từng Tenant trừ tác vụ hỗ trợ có kiểm toán). |
| ACT-02 | Tổ chức mua hàng (Buyer Organization) | Logical Entity / Tenant | Tenant Scope | Tổ chức doanh nghiệp thuê bao sử dụng Procurement Hub để quản lý toàn bộ vòng đời mua sắm, nhân sự, ngân sách, nhà cung cấp, đơn hàng và thanh toán trong vùng dữ liệu cách ly riêng. |
| ACT-03 | Quản trị viên doanh nghiệp (Company Admin) | Buyer Internal | Tenant Scope | Quản trị viên cao nhất trong một Buyer Organization, chịu trách nhiệm cấu hình hồ sơ doanh nghiệp, phòng ban, người dùng, vai trò RBAC, danh mục nội bộ, quy trình phê duyệt và tích hợp. |
| ACT-04 | Nhân viên yêu cầu mua hàng (Requester) | Buyer Internal | Own Data / Department Scope | Nhân viên thuộc các phòng ban khởi tạo Yêu cầu mua hàng (PR), đính kèm tài liệu nhu cầu, theo dõi tiến trình phê duyệt và xác nhận tiếp nhận nhu cầu. |
| ACT-05 | Trưởng phòng ban (Department Manager) | Buyer Internal | Department Scope | Người phụ trách phòng ban chuyên môn, xem xét tính hợp lý của PR phát sinh trong phòng ban, theo dõi ngân sách phòng ban và phê duyệt cấp 1 theo phân cấp. |

---

<!-- pdf-page: 96 -->
#### [Trang 96 / 687]


| Actor ID | Tên tác nhân (Tiếng Việt /English) | Phân loại | Phạm vi dữ liệu (Data Scope) | Mô tả trách nhiệm |
| --- | --- | --- | --- | --- |
| ACT-06 | Nhân viên mua sắm (Procurement Officer) | Buyer Internal | Tenant Scope (Assigned Categories/PRs) | Chuyên viên mua sắm trực tiếp xử lý PR đã duyệt, tìm nguồn cung, lập kế hoạch mua sắm, phát hành RFQ, điều phối làm rõ với nhà cung cấp, đánh giá báo giá và lập PO/Hợp đồng. |
| ACT-07 | Quản lý mua sắm (Procurement Manager) | Buyer Internal | Tenant Scope | Người điều hành bộ phận mua sắm, phê duyệt kế hoạch mua sắm, rà soát và phê duyệt kết quả lựa chọn nhà cung cấp, phê duyệt PO/Hợp đồng theo hạn mức, phê duyệt/tạm ngừng BuyerSupplier và theo dõi KPI nhà cung cấp. |
| ACT-08 | Người phê duyệt (Approver) | Buyer Internal (Role Abstraction) | Transaction / Department / Tenant Scope | Vai trò tổng quát đại diện cho bất kỳ cá nhân nào được giao nhiệm vụ duyệt tại một bước của Approval Workflow (Trưởng phòng, Quản lý mua sắm, Giám đốc tài chính, Ban lãnh đạo hoặc người được ủy quyền hợp lệ). |
| ACT-09 | Nhân viên tài chính (Finance Officer) | Buyer Internal | Tenant Scope | Nhân sự phụ trách ngân sách, kiểm tra tính hợp lệ của hóa đơn, xử lý sai lệch đối chiếu ba bên (Three-way Matching), phê duyệt hóa đơn, lập và thực hiện yêu cầu thanh toán, đối soát chi. |
| ACT-10 | Nhân viên kho (Warehouse Staff) | Buyer Internal | Tenant / Branch Scope | Nhân sự tiếp nhận hàng hóa/dịch vụ thực tế theo PO, lập Phiếu nhận hàng (Goods Receipt), thực hiện hoặc ghi nhận Kiểm tra chất lượng (Quality Inspection) và tạo Phiếu trả hàng (Purchase Return). |
| ACT-11 | Nhà cung cấp (Supplier) | External Partner | Supplier & BuyerSupplier Scope | Doanh nghiệp hoặc cá nhân cung ứng hàng hóa/dịch vụ tham gia hệ thống qua tự đăng ký hoặc lời mời, quản lý hồ sơ năng lực, tiếp nhận RFQ, nộp báo giá, xác nhận PO, ký hợp đồng, gửi hóa đơn và theo dõi thanh toán trong phạm vi Buyer liên kết. |
| ACT-12 | Dịch vụ trí tuệ nhân tạo (AI Service (Python/FastAPI & LLM Provider)) | External/System Actor | Authorized User Context Only | Dịch vụ AI độc lập thực hiện OCR, trích xuất hóa đơn/báo giá, embedding tìm kiếm ngữ nghĩa và gọi công cụ phân tích theo đúng ngữ cảnh Tenant và quyền hạn của người dùng gửi yêu cầu. |

---

<!-- pdf-page: 97 -->
#### [Trang 97 / 687]


| Actor ID | Tên tác nhân (Tiếng Việt /English) | Phân loại | Phạm vi dữ liệu (Data Scope) | Mô tả trách nhiệm |
| --- | --- | --- | --- | --- |
| ACT-13 | Hệ thống bên ngoài (External Systems (SMTP/Email, Payment Gateway, ERP Webhook)) | External System | External Integration Boundary | Các dịch vụ bên ngoài tích hợp qua API/Webhook bảo mật gồm: máy chủ Email (SMTP/API), cổng thanh toán/ngân hàng doanh nghiệp (gửi Webhook kết quả chi), và hệ thống ERP/Kế toán đối tác của Buyer (nếu cấu hình đồng bộ). |

## 4.2. Quản trị viên nền tảng (Platform Admin)

[ACT-01] Vận hành toàn cục nền tảng SaaS ở System Scope (BẮT BUỘC xác thực đa yếu tố MFA/TOTP khi đăng nhập). Chịu trách nhiệm đăng ký/kích hoạt/tạm ngừng Tenant, quản lý gói dịch vụ SubscriptionPlan, hạn mức tài nguyên, danh mục chuẩn dùng chung toàn nền tảng và giám sát tình trạng vận hành hệ thống. Platform Admin không tự ý truy cập dữ liệu thương mại nhạy cảm (như báo giá mật) trong giao dịch mua sắm thường nhật của Tenant.

## 4.3. Tổ chức mua hàng (Buyer Organization)

[ACT-02] Là tác nhân tổ chức đại diện cho một doanh nghiệp thuê bao (Tenant) sử dụng Procurement Hub. Mọi phòng ban, nhân viên, ngân sách, đơn hàng, hợp đồng, hóa đơn, thanh toán và quan hệ nhà cung cấp đều thuộc ranh giới sở hữu cách ly của Buyer Organization.

## 4.4. Quản trị viên doanh nghiệp (Company Admin)

[ACT-03] Quản trị viên cao nhất trong phạm vi một Buyer Organization (Tenant Scope). Thực hiện cấu hình hồ sơ công ty, chi nhánh, cây phòng ban, nhân viên, tạo/gán vai trò RBAC nội bộ, thiết lập và phát hành phiên bản quy trình phê duyệt (Approval Workflow), cấu hình tích hợp Webhook và tra cứu Audit Log của Tenant mình.

## 4.5. Nhân viên yêu cầu mua hàng (Requester)

[ACT-04] Nhân viên tại các phòng ban chuyên môn phát sinh nhu cầu mua sắm. Thực hiện tạo, sửa, sao chép, hủy bản nháp PR, đính kèm tài liệu nhu cầu, gửi phê duyệt PR, thu hồi trước khi chốt duyệt và theo dõi tiến độ xử lý PR trong phạm vi dữ liệu cá nhân (Own Data Scope).

## 4.6. Trưởng phòng ban (Department Manager)

[ACT-05] Người phụ trách một phòng ban hoặc đơn vị trực thuộc (Department Scope). Theo dõi toàn bộ PR và mức tiêu thụ ngân sách thuộc phòng ban mình quản lý, thực hiện rà soát tính hợp lý của nhu cầu và phê duyệt cấp phòng ban.

## 4.7. Nhân viên mua sắm (Procurement Officer)

[ACT-06] Chuyên viên tác nghiệp mua sắm ở Tenant Scope. Tiếp nhận PR đã duyệt, thực hiện tách PR, lập kế hoạch mua sắm, mời nhà cung cấp, phát hành và gia hạn/làm rõ RFQ, lập ma trận so sánh và chấm điểm báo giá, tạo dự thảo PO và Hợp đồng, theo dõi giao nhận và trả hàng.

---

<!-- pdf-page: 98 -->
#### [Trang 98 / 687]

## 4.8. Quản lý mua sắm (Procurement Manager)

[ACT-07] Lãnh đạo bộ phận mua sắm (Tenant Scope). Phê duyệt kế hoạch mua sắm, thẩm định và phê duyệt/tạm ngừng quan hệ BuyerSupplier, duyệt kết quả lựa chọn nhà cung cấp (Supplier Award), duyệt PO/Hợp đồng theo hạn mức, theo dõi KPI hiệu suất và cảnh báo rủi ro nhà cung cấp.

## 4.9. Người phê duyệt (Approver)

[ACT-08] Vai trò trừu tượng tổng quát (Abstract Role) đại diện cho bất kỳ người dùng nào được chỉ định xử lý một bước trong Approval Workflow (có thể là Department Manager, Procurement Manager, Finance Officer hoặc người được ủy quyền hợp lệ). Thẩm quyền bị giới hạn trong Transaction Scope của chứng từ đang chờ duyệt và chịu ràng buộc chống tự phê duyệt.

## 4.10. Nhân viên tài chính (Finance Officer)

[ACT-09] Phụ trách quản trị tài chính mua sắm (Tenant Scope): thiết lập kỳ và phân bổ ngân sách, điều chỉnh hạn mức, kiểm tra hóa đơn, chạy đối chiếu ba bên (Three-way Matching), xử lý sai lệch hóa đơn, lập yêu cầu thanh toán, thực hiện giải ngân nhiều đợt và đối soát giao dịch.

## 4.11. Nhân viên kho (Warehouse Staff)

[ACT-10] Nhân sự vận hành tiếp nhận thực tế tại các điểm giao hàng/chi nhánh (Tenant / Branch Scope). Lập Phiếu nhận hàng (Goods Receipt) theo PO (một phần hoặc nhiều đợt), thực hiện Kiểm tra chất lượng (Quality Inspection), ghi nhận hàng lỗi và lập Phiếu trả hàng (Purchase Return).

## 4.12. Nhà cung cấp (Supplier)

[ACT-11] Đối tác cung ứng hàng hóa/dịch vụ truy cập Supplier Portal (Supplier Scope & BuyerSupplier Scope).

Tự đăng ký hoặc nhận lời mời qua token, quản lý hồ sơ pháp lý chung, tiếp nhận RFQ được mời, nộp/cập nhật/rút báo giá của riêng mình, xác nhận phiên bản PO, xem hợp đồng liên quan, nộp hóa đơn và theo dõi trạng thái thanh toán.

## 4.13. Các hệ thống bên ngoài (External Actors)

[ACT-12 & ACT-13] Bao gồm: (1) Dịch vụ trí tuệ nhân tạo Python/FastAPI kết nối LLM/OCR thực hiện hỗ trợ phân tích và trích xuất theo đúng quyền user gọi; (2) Máy chủ Email SMTP gửi thông báo và lời mời; (3) Cổng thanh toán / Ngân hàng xử lý chuyển khoản và gửi Webhook HMAC; (4) Hệ thống ERP/Kế toán đối tác của Buyer (tùy cấu hình tích hợp).

## 4.14. Mô hình kế thừa vai trò (Actor Generalization)

Mô hình kế thừa tác nhân phân tách nhóm tác nhân đã xác thực cơ sở thành ba nhánh độc lập (Platform Admin, Buyer User và Supplier), trong đó vai trò trừu tượng Approver được tổng quát hóa cho các vị trí có thẩm quyền phê duyệt:

---

<!-- pdf-page: 99 -->
#### [Trang 99 / 687]


![Hình 15. Sơ đồ phân cấp và kế thừa vai trò tác nhân (Actor Generalization & RBAC Hierarchy Diagram) [DIAG-ACT-01]](./assets/DIAG-ACT-01_fig015.jpeg)

**Hình 15. Sơ đồ phân cấp và kế thừa vai trò tác nhân (Actor Generalization & RBAC Hierarchy Diagram) [DIAG-ACT-01]**

## 4.15. Mô hình RBAC (Role-Based Access Control)

Procurement Hub áp dụng mô hình phân quyền dựa trên vai trò kết hợp phạm vi dữ liệu (RBAC + Scope-based Authorization). Mỗi Tenant khởi tạo sẵn bộ vai trò chuẩn (Company Admin, Requester, Department Manager, Procurement Officer, Procurement Manager, Finance Officer, Warehouse Staff) và cho phép Company Admin tạo thêm vai trò tùy chỉnh bằng cách tổ hợp từ danh mục 41 quyền nguyên tử (Permission) của hệ thống.

- Tách biệt danh mục quyền toàn cục và vai trò Tenant: Bảng permissions định nghĩa tập hành động bất biến được mã hóa gắn vào Controller/Use Case; bảng roles và role_permissions thuộc phạm vi từng tenant_id.

- Gán nhiều vai trò trên một nhân sự: Một người dùng có thể giữ đồng thời nhiều Role (ví dụ vừa là Department Manager phòng IT vừa là thành viên hội đồng đánh giá); quyền hiệu lực là hợp (Union) các quyền trong phiên bản mới nhất, nhưng phạm vi dữ liệu luôn kiểm tra chính xác theo ngữ cảnh hành động.

- Thu hồi quyền tức thì: Mọi thao tác sửa Role/UserRole đều tăng users.auth_version và xóa cache quyền trong Redis ngay sau commit DB, chặn mọi JWT cũ tức thì.

## 4.16. Kiểm soát theo phạm vi dữ liệu (Scope-based Authorization)

Mỗi yêu cầu truy cập API đều phải thỏa mãn cả hai lớp kiểm tra: (1) Có quyền thực hiện hành động (Permission) và (2) Đối tượng đích nằm trong Phạm vi dữ liệu (Data Scope) cho phép:

**Bảng 39. Phân loại 6 phạm vi kiểm soát dữ liệu (Six-Tier Data Scope Model)**


| Phạm vi dữ liệu (Data Scope) | Ý nghĩa kiểm soát (Enforcement Semantics) | Ví dụ áp dụng thực tế |
| --- | --- | --- |
| System Scope | Phạm vi toàn nền tảng SaaS; chỉ dành cho Platform Admin đã xác thực từ bảng platform_users. | Quản lý Tenant, gói cước, cấu hình nền tảng, giám sát toàn hệ thống. |

---

<!-- pdf-page: 100 -->
#### [Trang 100 / 687]


| Phạm vi dữ liệu (Data Scope) | Ý nghĩa kiểm soát (Enforcement Semantics) | Ví dụ áp dụng thực tế |
| --- | --- | --- |
| Tenant Scope | Giới hạn tuyệt đối trong tenant_id trích xuất từ JWT của người dùng Buyer. | Company Admin, Procurement Officer/Manager, Finance Officer xem dữ liệu toàn công ty mình. |
| Department Scope | Giới hạn thêm theo department_id của người dùng hoặc department_scope_id được gán trên UserRole. | Department Manager xem PR, ngân sách và báo cáo chi tiêu thuộc phòng ban mình quản lý. |
| Own Data Scope | Giới hạn chỉ các bản ghi do chính user_id đó tạo (requester_id, recipient_id, conversation_id). | Requester sửa/xem PR mình tạo; bất kỳ user nào xem thông báo và lịch sử chat AI của chính mình. |
| Supplier Scope | Giới hạn theo supplier_id gắn với SupplierAccount và trạng thái quan hệ BuyerSupplier / danh sách mời RFQSupplier. | Supplier chỉ xem RFQ được mời, Quotation của chính mình, PO/Hợp đồng/Hóa đơn/Thanh toán của riêng mình với từng Buyer. |
| Transaction Scope | Quyền phát sinh động dựa trên sự tham gia vào một giao dịch cụ thể dù không có quyền đọc toàn Tenant. | Approver chỉ xem và quyết định chứng từ mà mình nằm trong approval_assignees bước hiện hành; tải file gắn chứng từ được phép xem. |

## 4.17. Ma trận quyền hạn (Permission Matrix)

Quy tắc phân giải phạm vi theo Tác nhân (Actor-Scope Resolution Rule): Khi một Permission hỗ trợ nhiều phạm vi (ví dụ PERM-PR-READ: OWN | DEPARTMENT | TENANT), tầng ScopeGuard phân giải theo thứ tự ưu tiên từ rộng đến hẹp dựa trên vai trò thực tế gán cho User trong UserRole: (1) Vai trò cấp toàn công ty (Procurement Officer/Manager, Finance Officer, Company Admin) -> TENANT; (2) Vai trò quản lý phòng ban (Department Manager) -> DEPARTMENT (department_scope_id hoặc user.department_id); (3) Vai trò nhân viên thông thường (Requester) -> OWN (created_by = user_id). Đối với Supplier (PERM-CAT-SHARED-READ), phạm vi chỉ giới hạn ở danh mục dùng chung nền tảng (SHARED-CATALOGUE) và mặt hàng thuộc RFQ được mời (INVITED-RFQ), tuyệt đối không đọc TENANT-INTERNAL của Buyer.

Bảng dưới đây tổng hợp ma trận phân quyền đầy đủ trên toàn bộ 23 module và 41 quyền nguyên tử của hệ thống (ký hiệu: C=Create, R=Read, U=Update, D=Delete/Cancel, A=Approve/Decide, E=Execute/Special Action):

**Bảng 40. Ma trận quyền hạn chi tiết trên 23 module (Comprehensive Permission Matrix)**


| Mã quyền (Permission ID) | Module | Mô tả hành động & CRUD nghiệp vụ | Data Scope | Tác nhân mặc định được cấp |
| --- | --- | --- | --- | --- |
| PERM-PLAT-READ | MOD-02 | Xem thông tin Tenant và cấu hình nền tảng | SYSTEM | Platform Admin |
| PERM-PLAT-MANAGE | MOD-02 | Tạo, kích hoạt, tạm ngừng Tenant và gói dịch vụ | SYSTEM | Platform Admin |
| PERM-AUTH-USER-MANAGE | MOD-01 | Quản lý người dùng và gán vai trò trong Tenant | TENANT | Company Admin |
| PERM-AUTH-ROLE-MANAGE | MOD-01 | Cấu hình vai trò và quyền hạn nội bộ Tenant | TENANT | Company Admin |
| PERM-ORG-MANAGE | MOD-03 | Quản lý công ty, chi nhánh, phòng ban, nhân viên | TENANT | Company Admin |
| PERM-ORG-READ | MOD-03 | Xem sơ đồ tổ chức và danh sách phòng ban | TENANT | All Buyer Roles |

---

<!-- pdf-page: 101 -->
#### [Trang 101 / 687]


| Mã quyền (Permission ID) | Module | Mô tả hành động & CRUD nghiệp vụ | Data Scope | Tác nhân mặc định được cấp |
| --- | --- | --- | --- | --- |
| PERM-BUD-MANAGE | MOD-04 | Thiết lập kỳ ngân sách, phân bổ và điều chỉnh ngân sách | TENANT | Finance Officer, Company Admin |
| PERM-BUD-READ | MOD-04 | Xem số dư ngân sách phòng ban/danh mục được phân quyền | DEPARTMENT | Department Manager, Procurement Officer, Procurement Manager, Finance Officer |
| PERM-SUP-READ | MOD-05 | Xem danh sách và hồ sơ Supplier trong quan hệ Tenant | TENANT | Procurement Officer, Procurement Manager, Finance Officer, Warehouse Staff |
| PERM-SUP-INVITE | MOD-05 | Mời Supplier mới và liên kết quan hệ BuyerSupplier | TENANT | Procurement Officer, Procurement Manager |
| PERM-SUP-APPROVE | MOD-05 | Xác minh, phê duyệt, tạm ngừng hoặc chặn BuyerSupplier | TENANT | Procurement Manager, Company Admin |
| PERM-SUP-PORTAL | MOD-05 | Quản lý hồ sơ định danh Supplier trên Supplier Portal | SUPPLIER | Supplier |
| PERM-CAT-MANAGE | MOD-06 | Quản lý danh mục sản phẩm, dịch vụ, đơn vị tính nội bộ | TENANT | Procurement Manager, Company Admin |
| PERM-CAT-READ | MOD-06 | Tra cứu danh mục sản phẩm/dịch vụ nội bộ thuộc Tenant | TENANT-INTERNAL | All Buyer Roles (TENANT-INTERNAL) |
| PERM-CAT-SHARED-READ | MOD-06 | Tra cứu danh mục chuẩn dùng chung cấp nền tảng hoặc mặt hàng thuộc RFQ được mời | SHARED-CATALOGUE | All Buyer Roles (SHARED-CATALOGUE), Supplier (SHARED-CATALOGUE /INVITED-RFQ) |
| PERM-PR-CREATE | MOD-07 | Tạo, chỉnh sửa, sao chép và gửi duyệt PR của mình | OWN \| ASSIGNED-CATEGORY | Requester (OWN), Department Manager (OWN), Procurement Officer (OWN / ASSIGNED-CATEGORY) |
| PERM-PR-READ | MOD-07 | Xem PR theo phạm vi quyền (cá nhân / phòng ban / toàn công ty) | OWN \| DEPARTMENT \| TENANT | Requester (OWN), Department Manager (DEPARTMENT), Procurement/Finance (TENANT) |
| PERM-PR-SPLIT | MOD-07 | Tách PR đã duyệt thành nhiều nhu cầu/RFQ/PO | TENANT | Procurement Officer, Procurement Manager |
| PERM-PLAN-MANAGE | MOD-08 | Tạo và điều phối Kế hoạch mua sắm | TENANT | Procurement Officer, Procurement Manager |
| PERM-APR-CONFIG | MOD-09 | Thiết lập và phát hành phiên bản Approval Workflow | TENANT | Company Admin, Procurement Manager |
| PERM-APR-DECIDE | MOD-09 | Thực hiện phê duyệt, từ chối, yêu cầu chỉnh sửa hoặc ủy quyền | TRANSACTION | Approver (Department Manager, Procurement Manager, Finance Officer, Delegated) |
| PERM-RFQ-MANAGE | MOD-10 | Tạo, phát hành, gia hạn, làm rõ, đóng và hủy RFQ | TENANT | Procurement Officer, Procurement Manager |
| PERM-RFQ-SUP-VIEW | MOD-10 | Xem RFQ được mời và gửi câu hỏi làm rõ | SUPPLIER | Supplier |

---

<!-- pdf-page: 102 -->
#### [Trang 102 / 687]


| Mã quyền (Permission ID) | Module | Mô tả hành động & CRUD nghiệp vụ | Data Scope | Tác nhân mặc định được cấp |
| --- | --- | --- | --- | --- |
| PERM-QUO-SUBMIT | MOD-11 | Tạo, cập nhật phiên bản, gửi và rút Quotation của mình | SUPPLIER | Supplier |
| PERM-QUO-READ | MOD-11 | Xem danh sách Quotation thuộc RFQ của Tenant (sau mở thầu/hợp lệ) | TENANT | Procurement Officer, Procurement Manager |
| PERM-EVAL-SCORE | MOD-12 | Thiết lập tiêu chí và chấm điểm đánh giá Quotation | TENANT | Procurement Officer, Procurement Manager |
| PERM-EVAL-AWARD | MOD-12 | Đề xuất và phê duyệt kết quả lựa chọn Supplier (Award) | TENANT | Procurement Manager, Approver |
| PERM-PO-MANAGE | MOD-13 | Tạo, chỉnh sửa phiên bản, phát hành và hủy PO | TENANT | Procurement Officer, Procurement Manager |
| PERM-PO-CONFIRM | MOD-13 | Xem PO phát hành cho mình và xác nhận/từ chối giao hàng | SUPPLIER | Supplier |
| PERM-CON-MANAGE | MOD-14 | Tạo, quản lý phiên bản, gia hạn và chấm dứt Hợp đồng | TENANT | Procurement Officer, Procurement Manager, Finance Officer |
| PERM-GR-MANAGE | MOD-15 | Lập Phiếu nhận hàng, Kiểm tra chất lượng và Phiếu trả hàng | TENANT | Warehouse Staff, Procurement Officer |
| PERM-INV-SUBMIT | MOD-16 | Tạo và nộp Hóa đơn đối với PO/GR thuộc mình | SUPPLIER | Supplier |
| PERM-INV-PROCESS | MOD-16 | Tiếp nhận, OCR, thực hiện đối chiếu ba bên và xử lý sai lệch hóa đơn | TENANT | Finance Officer |
| PERM-PAY-MANAGE | MOD-17 | Tạo yêu cầu thanh toán, phân bổ và ghi nhận giao dịch thanh toán | TENANT | Finance Officer |
| PERM-PAY-APPROVE | MOD-17 | Phê duyệt giải ngân yêu cầu thanh toán | TENANT | Finance Officer (Senior/Approver), Procurement Manager (by rule) |
| PERM-DOC-MANAGE | MOD-18 | Tải lên, phân loại, xem và tải xuống tài liệu theo phạm vi quyền | TRANSACTION | All Authenticated Actors (scoped) |
| PERM-NOTI-READ | MOD-19 | Xem thông báo và quản lý cấu hình nhận thông báo cá nhân | OWN | All Authenticated Actors |
| PERM-PERF-MANAGE | MOD-20 | Xem và chấm điểm đánh giá hiệu suất/rủi ro Supplier | TENANT | Procurement Officer, Procurement Manager |
| PERM-ANA-READ | MOD-21 | Xem Dashboard và xuất báo cáo trong phạm vi dữ liệu được cấp | DEPARTMENT | Buyer Roles (scoped) |
| PERM-AI-USE | MOD-22 | Sử dụng Trợ lý mua sắm AI (chỉ đọc/phân tích trong phạm vi quyền user) | TRANSACTION | All Buyer Roles (scoped), Supplier (optional FAQ/doc help scoped) |
| PERM-AUD-READ | MOD-23 | Xem Audit Log, lịch sử thay đổi và thống kê sử dụng AI | TENANT | Company Admin, Platform Admin (System scope) |

---

<!-- pdf-page: 103 -->
#### [Trang 103 / 687]

## 4.18. Kiểm soát quyền Backend (Backend Authorization)

Mọi kiểm soát quyền đều được thực thi cưỡng bức tại Backend (tuyệt đối không tin cậy trạng thái ẩn/hiện nút trên React Frontend):

- Chuỗi Filter bảo mật (Security Filter Chain): 1) JwtAuthenticationFilter xác thực chữ ký JWT, đối chiếu auth_version trên Redis và bắt buộc mfa_verified=true đối với Platform Admin; 2) TenantContextFilter tại GW-01 dùng JWT.tenant_id làm nguồn chuẩn cho Buyer, cho phép X-Tenant-Id tùy chọn (nếu gửi khác JWT.tenant_id -> HTTP 403 ERR-PLAT-001), từ chối X-Tenant-Id giả mạo ở /platform/** (tenant_id IS NULL), áp dụng supplier_id cho /supplier-portal/**, sau đó strip toàn bộ header X-Tenant-Id thô và ký Signed Internal Context; 3) @PreAuthorize kiểm tra Permission tại Controller/Application Service; 4) ScopeGuard kiểm tra sở hữu tenant_id, department_id, requester_id hoặc supplier_id trên thực thể tải từ DB.

- Kiểm tra quan hệ BuyerSupplier & RFQSupplier: Tại mọi API phía Supplier Portal, Backend truy vấn bắt buộc kèm điều kiện WHERE supplier_id = :currentSupplierId. Đối với RFQ và Quotation, kiểm tra thêm tồn tại bản ghi trong rfq_suppliers và từ chối mọi truy cập nếu quotation.supplier_id != :currentSupplierId.

- Chống tự phê duyệt: Ở tầng Application Service của Module 9, trước khi thực thi quyết định APPROVE, hệ thống kiểm tra actor_user_id != approval_request.submitter_id khi allow_self_approval == FALSE.

## 4.19. Quyền truy cập AI (AI Access Control)

Dịch vụ Trợ lý mua sắm AI (Module 22) hoạt động theo nguyên tắc Zero-Privilege Escalation và Human-in-the-Loop:

- Kế thừa nguyên vẹn ngữ cảnh quyền người dùng: Mọi yêu cầu tới AI Service đều mang chữ ký xác thực ngữ cảnh người gọi (tenant_id, user_id, department_id, permissions, data_scope). AI Service không giữ kết nối tài khoản superuser đọc toàn bộ bảng giao dịch.

- Công cụ truy xuất chỉ đọc (Scoped Read-Only Tools): Mọi công cụ mà LLM được phép gọi (tìm PR, đọc thông số RFQ, đọc giá lịch sử PO, đọc điều khoản hợp đồng) đều gọi qua Backend Internal Tool Gateway, nơi tái thực thi đúng bộ lọc Tenant và Data Scope của chính người dùng.

- Cấm tuyệt đối công cụ ghi tài chính/phê duyệt: AI không được cấp bất kỳ tool nào cho phép tự phê duyệt PR/PO/Invoice/Payment, tự phát hành PO, tự ký hợp đồng hay giải ngân. Mọi gợi ý của AI chỉ dừng ở mức đề xuất tham khảo (PENDING_REVIEW) chờ con người xác nhận thực hiện.

---
