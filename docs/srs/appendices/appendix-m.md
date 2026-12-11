# Phụ lục M. Ma trận Truy vết (Traceability Matrix)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `668` – `674`

---

<!-- pdf-page: 668 -->
#### [Trang 668 / 687]

# PHỤ LỤC M. MA TRẬN TRUY VẾT (TRACEABILITY MATRIX)

Ma trận truy vết đầu cuối liên kết toàn bộ 74 yêu cầu chức năng theo chuỗi: Module → FR → Use Case → Business Rule → Actor / Permission → Diagram → Entity → API → Test Case:

**Bảng 669. Ma trận truy vết đầu cuối toàn hệ thống (End-to-End Traceability Matrix)**


| Module / FR | Tên yêu cầu | Use Case | Business Rule | Actor & Perm | Diagram | Entity | API | Test Case |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| MOD-01 FR-AUTH-001 | Đăng ký tài khoản Buyer Admin / Supplier | UC-01, UC-05 | BR-003 | ACT-03, ACT-11 (PERM-AUTH-USER-MANAGE, PERM-SUP-PORTAL) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 | ENT-006, ENT-021 | API-AUTH-001 | TC-AUTH-001, TC-AUTH-002 |
| MOD-01 FR-AUTH-002 | Xác thực tài khoản qua email | UC-01 | BR-003 | ACT-03, ACT-04, ACT-11 (PERM-AUTH-USER-MANAGE) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 | ENT-006, ENT-021 | API-AUTH-002 | TC-AUTH-003 |
| MOD-01 FR-AUTH-003 | Đăng nhập và cấp phát cặp JWT Access/Refresh Token | UC-02 | BR-001, BR-003 | ACT-01, ACT-03, ACT-04, ACT-11 (PERM-AUTH-USER-MANAGE) | DIAG-SM-11, DIAG-SEQ-13, DIAG-SEC-02 | ENT-001, ENT-006, ENT-007, ENT-021 | API-AUTH-003 | TC-AUTH-004, TC-AUTH-005, TC-AUTH-010 |
| MOD-01 FR-AUTH-004 | Đăng xuất và quản lý phiên làm việc | UC-02 | BR-002 | ACT-03, ACT-04, ACT-11 (PERM-AUTH-USER-MANAGE) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 | ENT-007 | API-AUTH-004, API-AUTH-005, API-AUTH-010, API-AUTH-011 | TC-AUTH-006 |
| MOD-01 FR-AUTH-005 | Quên mật khẩu và đặt lại mật khẩu | UC-03 | BR-002 | ACT-03, ACT-04, ACT-11 (PERM-AUTH-USER-MANAGE) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 | ENT-006, ENT-007 | API-AUTH-006, API-AUTH-012 | TC-AUTH-007 |
| MOD-01 FR-AUTH-006 | Đổi mật khẩu | UC-03 | BR-002 | ACT-03, ACT-04, ACT-11 (PERM-AUTH-USER-MANAGE) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 | ENT-006, ENT-021 | API-AUTH-007 | TC-AUTH-008 |
| MOD-01 FR-AUTH-007 | Quản lý vai trò, quyền hạn, gán và thu hồi quyền | UC-04 | BR-001, BR-002, BR-005 | ACT-03 (PERM-AUTH-ROLE-MANAGE, PERM-AUTH-USER-MANAGE) | DIAG-UC-01, DIAG-SM-11, DIAG-SEQ-13 | ENT-008, ENT-009, ENT-010, ENT-011 | API-AUTH-008, API-AUTH-009, API-AUTH-013, API-AUTH-014 | TC-AUTH-009, TC-CONC-017 |
| MOD-01 FR-AUTH-008 | Kiểm soát truy cập theo ngữ cảnh Tenant | UC-02, UC-04 | BR-001, BR-002 | ACT-01, ACT-03, ACT-04 (PERM-AUTH-USER-MANAGE) | DIAG-ARC-05, DIAG-SM-11, DIAG-SEQ-13 | ENT-003, ENT-006 | API-AUTH-003 | TC-SEC-001, TC-CONC-019 |
| MOD-02 FR-PLAT-001 | Đăng ký và quản lý Tenant doanh nghiệp | UC-05 | BR-001, BR-003 | ACT-01 (PERM-PLAT-MANAGE) | DIAG-UC-01, DIAG-SM-12, DIAG-SEQ-05 | ENT-003, ENT-012 | API-PLAT-001, API-PLAT-002 | TC-PLAT-001 |
| MOD-02 FR-PLAT-002 | Kích hoạt và tạm ngừng Tenant | UC-06 | BR-002 | ACT-01 (PERM-PLAT-MANAGE) | DIAG-UC-01, DIAG-SM-12, DIAG-SEQ-05 | ENT-003 | API-PLAT-003 | TC-PLAT-002, TC-CONC-019 |
| MOD-02 FR-PLAT-003 | Quản lý gói dịch vụ và thông tin thuê bao | UC-05 | BR-004 | ACT-01 (PERM-PLAT-MANAGE, PERM-PLAT-READ) | DIAG-UC-01, DIAG-SM-12, DIAG-SEQ-05 | ENT-002, ENT-004 | API-PLAT-004 | TC-PLAT-003 |
| MOD-02 FR-PLAT-004 | Quản lý giới hạn sử dụng và cấu hình nền tảng | UC-06 | BR-004 | ACT-01 (PERM-PLAT-MANAGE) | DIAG-UC-01, DIAG-SM-12, DIAG-SEQ-05 | ENT-002, ENT-004, ENT-005 | API-PLAT-005 | TC-PLAT-004 |
| MOD-02 FR-PLAT-005 | Theo dõi hoạt động và sức khỏe nền tảng | UC-06 | BR-001 | ACT-01 (PERM-PLAT-READ) | DIAG-UC-01, DIAG-SM-12, DIAG-SEQ-05 | ENT-003, ENT-087, ENT-088 | API-PLAT-006 | TC-PLAT-005 |
| MOD-03 FR-ORG-001 | Quản lý thông tin doanh nghiệp và chi nhánh | UC-07 | BR-001 | ACT-03 (PERM-ORG-MANAGE, PERM-ORG-READ) | DIAG-UC-02, DIAG-SM-13, DIAG-SEQ-14 | ENT-012, ENT-013 | API-ORG-001, API-ORG-002 | TC-ORG-001 |

---

<!-- pdf-page: 669 -->
#### [Trang 669 / 687]


| Module / FR | Tên yêu cầu | Use Case | Business Rule | Actor & Perm | Diagram | Entity | API | Test Case |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| MOD-03 FR-ORG-002 | Quản lý phòng ban và cơ cấu tổ chức phân cấp | UC-07 | BR-005 | ACT-03 (PERM-ORG-MANAGE, PERM-ORG-READ) | DIAG-UC-02, DIAG-SM-13, DIAG-SEQ-14 | ENT-014 | API-ORG-003, API-ORG-006 | TC-ORG-002 |
| MOD-03 FR-ORG-003 | Quản lý nhân viên, chức danh và trạng thái | UC-08 | BR-005 | ACT-03 (PERM-ORG-MANAGE) | DIAG-UC-02, DIAG-SM-13, DIAG-SEQ-14 | ENT-015, ENT-006 | API-ORG-004, API-ORG-005 | TC-ORG-003 |
| MOD-04 FR-BUD-001 | Quản lý kỳ ngân sách | UC-09 | BR-006 | ACT-09, ACT-03 (PERM-BUD-MANAGE) | DIAG-UC-02, DIAG-SM-14, DIAG-SEQ-06 | ENT-016 | API-BUD-001 | TC-BUD-001 |
| MOD-04 FR-BUD-002 | Tạo và phân bổ ngân sách theo phòng ban và danh mục | UC-09 | BR-006 | ACT-09 (PERM-BUD-MANAGE, PERM-BUD-READ) | DIAG-UC-02, DIAG-SM-14, DIAG-SEQ-06 | ENT-017, ENT-018 | API-BUD-002 | TC-BUD-002 |
| MOD-04 FR-BUD-003 | Kiểm tra, giữ chỗ và cam kết ngân sách an toàn đồng thời | UC-10 | BR-006, BR-007, BR-008 | ACT-04, ACT-06, ACT-09 (PERM-BUD-READ, PERM-PR-CREATE) | DIAG-SM-14, DIAG-SEQ-06, DIAG-SEQ-01 | ENT-017, ENT-019 | API-BUD-003 | TC-BUD-003, TC-CONC-004 |
| MOD-04 FR-BUD-004 | Điều chỉnh ngân sách và theo dõi lịch sử sử dụng | UC-10 | BR-006, BR-008 | ACT-09, ACT-05, ACT-07 (PERM-BUD-MANAGE, PERM-BUD-READ) | DIAG-UC-02, DIAG-SM-14, DIAG-SEQ-06 | ENT-017, ENT-018, ENT-019 | API-BUD-004 | TC-BUD-004 |
| MOD-05 FR-SUP-001 | Nhà cung cấp tự đăng ký hồ sơ | UC-11 | BR-009, BR-010 | ACT-11 (PERM-SUP-PORTAL) | DIAG-BPMN-02, DIAG-SM-10, DIAG-SEQ-07 | ENT-020, ENT-021, ENT-022, ENT-023, ENT-024, ENT-028 | API-SUP-001 | TC-SUP-001 |
| MOD-05 FR-SUP-002 | Mời nhà cung cấp bằng token định danh | UC-12 | BR-009, BR-010 | ACT-06, ACT-07, ACT-11 (PERM-SUP-INVITE, PERM-SUP-PORTAL) | DIAG-BPMN-03, DIAG-SM-10, DIAG-SEQ-07 | ENT-020, ENT-026, ENT-027 | API-SUP-002, API-SUP-003 | TC-SUP-002, TC-SUP-003 |
| MOD-05 FR-SUP-003 | Quản lý hồ sơ, liên hệ, địa chỉ, chứng chỉ và tài liệu pháp lý NCC | UC-11 | BR-009, BR-030 | ACT-11 (PERM-SUP-PORTAL, PERM-SUP-READ) | DIAG-UC-03, DIAG-SM-10, DIAG-SEQ-07 | ENT-020, ENT-022, ENT-023, ENT-024 | API-SUP-004 | TC-SUP-004 |
| MOD-05 FR-SUP-004 | Xác minh, phê duyệt và quản lý quan hệ BuyerSupplier độc lập | UC-13 | BR-009, BR-011, BR-012 | ACT-07, ACT-03, ACT-01 (PERM-SUP-APPROVE) | DIAG-SM-10, DIAG-SEQ-07 | ENT-025, ENT-026 | API-SUP-005, API-SUP-006 | TC-SUP-005, TC-CONC-020 |
| MOD-05 FR-SUP-005 | Xem lịch sử giao dịch và đánh giá nhà cung cấp theo Buyer | UC-13 | BR-001, BR-012 | ACT-06, ACT-07, ACT-09 (PERM-SUP-READ) | DIAG-UC-03, DIAG-SM-10, DIAG-SEQ-07 | ENT-026, ENT-029, ENT-062 | API-SUP-007 | TC-SUP-006 |
| MOD-06 FR-CAT-001 | Quản lý danh mục sản phẩm và dịch vụ dùng chung và nội bộ | UC-14 | BR-013 | ACT-01, ACT-03, ACT-07 (PERM-CAT-MANAGE, PERM-CAT-READ) | DIAG-UC-03, DIAG-SM-15, DIAG-SEQ-15 | ENT-031, ENT-033 | API-CAT-001, API-CAT-002 | TC-CAT-001 |
| MOD-06 FR-CAT-002 | Quản lý đơn vị tính, mã SKU và thuộc tính sản phẩm/dịch vụ | UC-14 | BR-013 | ACT-03, ACT-07 (PERM-CAT-MANAGE) | DIAG-UC-03, DIAG-SM-15, DIAG-SEQ-15 | ENT-032, ENT-033, ENT-034 | API-CAT-003 | TC-CAT-002 |
| MOD-06 FR-CAT-003 | Liên kết nhà cung cấp với sản phẩm và tra cứu Catalog | UC-14 | BR-011, BR-013 | ACT-06, ACT-11 (PERM-CAT-READ, PERM-CAT-MANAGE) | DIAG-UC-03, DIAG-SM-15, DIAG-SEQ-15 | ENT-035 | API-CAT-004 | TC-CAT-003 |
| MOD-07 FR-PR-001 | Tạo, sửa, sao chép và hủy Yêu cầu mua hàng | UC-15 | BR-014, BR-015, BR-016 | ACT-04, ACT-05 (PERM-PR-CREATE, PERM-PR-READ) | DIAG-SM-01, DIAG-SEQ-01 | ENT-038, ENT-039, ENT-079 | API-PR-001, API-PR-002, API-PR-006 | TC-PR-001, TC-PR-002 |

---

<!-- pdf-page: 670 -->
#### [Trang 670 / 687]


| Module / FR | Tên yêu cầu | Use Case | Business Rule | Actor & Perm | Diagram | Entity | API | Test Case |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| MOD-07 FR-PR-002 | Gửi phê duyệt PR kèm kiểm tra ngân sách tự động | UC-16 | BR-006, BR-007, BR-016 | ACT-04, ACT-08 (PERM-PR-CREATE) | DIAG-BPMN-04, DIAG-SM-01, DIAG-SEQ-01 | ENT-038, ENT-017, ENT-044 | API-PR-003 | TC-PR-003, TC-CONC-001, TC-CONC-004 |
| MOD-07 FR-PR-003 | Theo dõi trạng thái và lịch sử PR | UC-15 | BR-005 | ACT-04, ACT-05, ACT-06 (PERM-PR-READ) | DIAG-UC-04, DIAG-SM-01, DIAG-SEQ-01 | ENT-038, ENT-046, ENT-088 | API-PR-004 | TC-PR-004 |
| MOD-07 FR-PR-004 | Tách một PR thành nhiều nhu cầu mua sắm /RFQ / PO | UC-17 | BR-014 | ACT-06, ACT-07 (PERM-PR-SPLIT) | DIAG-UC-04, DIAG-SM-01, DIAG-SEQ-01 | ENT-039, ENT-050, ENT-063 | API-PR-005 | TC-PR-005, TC-CONC-005 |
| MOD-08 FR-PLAN-001 | Lập kế hoạch mua sắm và gom nhóm nhu cầu từ PR | UC-18 | BR-014 | ACT-06, ACT-07 (PERM-PLAN-MANAGE) | DIAG-UC-04, DIAG-SM-16, DIAG-SEQ-16 | ENT-036, ENT-037, ENT-039 | API-PLAN-001, API-PLAN-002 | TC-PLAN-001 |
| MOD-08 FR-PLAN-002 | Dự kiến ngân sách, phê duyệt và theo dõi tiến độ kế hoạch | UC-18 | BR-006, BR-017 | ACT-07, ACT-09 (PERM-PLAN-MANAGE, PERM-APR-DECIDE) | DIAG-UC-04, DIAG-SM-16, DIAG-SEQ-16 | ENT-036, ENT-044 | API-PLAN-003 | TC-PLAN-002 |
| MOD-09 FR-APR-001 | Cấu hình và quản lý phiên bản quy trình phê duyệt | UC-19 | BR-017, BR-018 | ACT-03, ACT-07 (PERM-APR-CONFIG) | DIAG-UC-04, DIAG-SM-02, DIAG-SEQ-08 | ENT-040, ENT-041, ENT-042, ENT-043 | API-APR-001, API-APR-002 | TC-APR-001 |
| MOD-09 FR-APR-002 | Thực hiện phê duyệt, từ chối, yêu cầu chỉnh sửa và thu hồi | UC-20 | BR-016, BR-018 | ACT-08, ACT-05, ACT-07, ACT-09, ACT-04 (PERM-APR-DECIDE) | DIAG-SM-02, DIAG-BPMN-05, DIAG-SEQ-08 | ENT-044, ENT-045, ENT-046 | API-APR-003, API-APR-004 | TC-APR-002, TC-CONC-002, TC-CONC-003 |
| MOD-09 FR-APR-003 | Ủy quyền, thay thế người phê duyệt và chống tự phê duyệt | UC-21 | BR-018, BR-019 | ACT-08, ACT-03 (PERM-APR-DECIDE, PERM-APR-CONFIG) | DIAG-UC-04, DIAG-SM-02, DIAG-SEQ-08 | ENT-045, ENT-047 | API-APR-005, API-APR-006 | TC-APR-003, TC-SEC-004 |
| MOD-10 FR-RFQ-001 | Tạo và phát hành RFQ cho nhiều nhà cung cấp hợp lệ | UC-22 | BR-011, BR-014, BR-020 | ACT-06, ACT-07 (PERM-RFQ-MANAGE) | DIAG-BPMN-06, DIAG-SM-03, DIAG-SEQ-17 | ENT-048, ENT-049, ENT-050, ENT-051 | API-RFQ-001, API-RFQ-002 | TC-RFQ-001 |
| MOD-10 FR-RFQ-002 | Quản lý phiên bản, gia hạn, đóng và hủy RFQ | UC-23 | BR-020 | ACT-06, ACT-07 (PERM-RFQ-MANAGE) | DIAG-SM-03, DIAG-SEQ-17 | ENT-048, ENT-049 | API-RFQ-003, API-RFQ-004 | TC-RFQ-002, TC-RFQ-003 |
| MOD-10 FR-RFQ-003 | Làm rõ yêu cầu và theo dõi phản hồi RFQ | UC-23 | BR-012, BR-020 | ACT-06, ACT-11 (PERM-RFQ-MANAGE, PERM-RFQ-SUP-VIEW) | DIAG-UC-05, DIAG-SM-03, DIAG-SEQ-17 | ENT-051, ENT-052 | API-RFQ-005 | TC-RFQ-004 |
| MOD-11 FR-QUO-001 | Tiếp nhận RFQ và lập báo giá nhiều mặt hàng/một phần | UC-24 | BR-012, BR-021 | ACT-11 (PERM-QUO-SUBMIT, PERM-RFQ-SUP-VIEW) | DIAG-BPMN-06, DIAG-SM-04, DIAG-SEQ-02 | ENT-053, ENT-054, ENT-055, ENT-079 | API-QUO-001 | TC-QUO-001, TC-SEC-002 |
| MOD-11 FR-QUO-002 | Gửi báo giá, cập nhật phiên bản và rút báo giá trước hạn | UC-24 | BR-021 | ACT-11 (PERM-QUO-SUBMIT) | DIAG-SM-04, DIAG-SEQ-02 | ENT-053, ENT-054 | API-QUO-002, API-QUO-003 | TC-QUO-002, TC-CONC-006 |
| MOD-11 FR-QUO-003 | Theo dõi và xem báo giá cách ly bảo mật | UC-25 | BR-001, BR-012 | ACT-06, ACT-07, ACT-11 (PERM-QUO-READ, PERM-QUO-SUBMIT) | DIAG-UC-05, DIAG-SM-04, DIAG-SEQ-02 | ENT-053, ENT-054 | API-QUO-004 | TC-SEC-002 |
| MOD-12 FR-EVAL-001 | So sánh báo giá và thiết lập tiêu chí trọng số | UC-25 | BR-022 | ACT-06, ACT-07 (PERM-EVAL-SCORE, PERM-QUO-READ) | DIAG-UC-05, DIAG-SM-17, DIAG-SEQ-09 | ENT-056, ENT-054, ENT-055 | API-EVAL-001, API-EVAL-004 | TC-EVAL-001 |
| MOD-12 FR-EVAL-002 | Chấm điểm báo giá theo tiêu chí đa chiều | UC-25 | BR-022 | ACT-06, ACT-07 (PERM-EVAL-SCORE) | DIAG-UC-05, DIAG-SM-17, DIAG-SEQ-09 | ENT-057 | API-EVAL-002 | TC-EVAL-002, TC-CONC-007 |

---

<!-- pdf-page: 671 -->
#### [Trang 671 / 687]


| Module / FR | Tên yêu cầu | Use Case | Business Rule | Actor & Perm | Diagram | Entity | API | Test Case |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| MOD-12 FR-EVAL-003 | Lựa chọn nhà cung cấp, chia khối lượng và phê duyệt Award | UC-26 | BR-022 | ACT-06, ACT-07, ACT-08 (PERM-EVAL-AWARD) | DIAG-BPMN-07, DIAG-SM-17, DIAG-SEQ-09 | ENT-058, ENT-059, ENT-044 | API-EVAL-003, API-APR-003 | TC-EVAL-003, TC-CONC-008 |
| MOD-13 FR-PO-001 | Tạo PO từ kết quả lựa chọn hoặc mua sắm trực tiếp/khẩn cấp | UC-27 | BR-011, BR-015, BR-023 | ACT-06, ACT-07 (PERM-PO-MANAGE) | DIAG-BPMN-08, DIAG-SM-05, DIAG-SEQ-18 | ENT-062, ENT-063, ENT-059 | API-PO-001 | TC-PO-001, TC-CONC-009 |
| MOD-13 FR-PO-002 | Quản lý dòng PO, phê duyệt và phát hành PO | UC-27 | BR-006, BR-024 | ACT-06, ACT-08 (PERM-PO-MANAGE, PERM-APR-DECIDE) | DIAG-SM-05, DIAG-SEQ-18 | ENT-062, ENT-063, ENT-019 | API-PO-002 | TC-PO-002 |
| MOD-13 FR-PO-003 | Xác nhận PO bởi nhà cung cấp | UC-28 | BR-012, BR-024 | ACT-11 (PERM-PO-CONFIRM) | DIAG-SM-05, DIAG-SEQ-18 | ENT-062, ENT-064 | API-PO-003 | TC-PO-003, TC-CONC-010 |
| MOD-13 FR-PO-004 | Sửa đổi phiên bản, hủy PO và theo dõi tiến độ giao hàng | UC-28 | BR-008, BR-024 | ACT-06, ACT-07 (PERM-PO-MANAGE) | DIAG-SM-05, DIAG-SEQ-18 | ENT-062, ENT-064 | API-PO-004, API-PO-005 | TC-PO-004, TC-CONC-010 |
| MOD-14 FR-CON-001 | Tạo và quản lý hợp đồng gắn Supplier và PO | UC-29 | BR-011, BR-023 | ACT-06, ACT-07, ACT-09 (PERM-CON-MANAGE) | DIAG-SM-06, DIAG-SEQ-10 | ENT-060, ENT-061, ENT-079 | API-CON-001, API-CON-002 | TC-CON-001 |
| MOD-14 FR-CON-002 | Quản lý phiên bản, gia hạn, chấm dứt và cảnh báo hết hạn hợp đồng | UC-29 | BR-023 | ACT-06, ACT-07, ACT-11 (PERM-CON-MANAGE, PERM-NOTI-READ) | DIAG-SM-06, DIAG-SEQ-10 | ENT-060, ENT-061, ENT-082 | API-CON-003, API-CON-004, API-CON-005 | TC-CON-002 |
| MOD-15 FR-GR-001 | Lập phiếu nhận hàng một phần hoặc nhiều đợt | UC-30 | BR-025 | ACT-10 (PERM-GR-MANAGE) | DIAG-BPMN-09, DIAG-SM-07, DIAG-SEQ-11 | ENT-065, ENT-066, ENT-063 | API-GR-001 | TC-GR-001, TC-CONC-011, TC-CONC-012 |
| MOD-15 FR-GR-002 | Kiểm tra chất lượng, ghi nhận hàng lỗi và xác nhận nhận hàng | UC-31 | BR-026 | ACT-10, ACT-06 (PERM-GR-MANAGE) | DIAG-BPMN-09, DIAG-SM-07, DIAG-SEQ-11 | ENT-067, ENT-068, ENT-066 | API-GR-002, API-GR-003 | TC-GR-002, TC-GR-004 |
| MOD-15 FR-GR-003 | Lập phiếu trả hàng và xử lý hàng từ chối | UC-31 | BR-026 | ACT-10, ACT-06, ACT-11 (PERM-GR-MANAGE) | DIAG-UC-06, DIAG-SM-07, DIAG-SEQ-11 | ENT-069, ENT-070, ENT-030 | API-GR-004 | TC-GR-003 |
| MOD-16 FR-INV-001 | Tiếp nhận hóa đơn, tải tài liệu và trích xuất OCR | UC-32 | BR-027, BR-030 | ACT-09, ACT-11, ACT-12 (PERM-INV-SUBMIT, PERM-INV-PROCESS) | DIAG-BPMN-10, DIAG-SM-08, DIAG-SEQ-19 | ENT-071, ENT-072, ENT-083 | API-INV-001, API-INV-002 | TC-INV-001, TC-AI-002 |
| MOD-16 FR-INV-002 | Kiểm tra trùng hóa đơn và thực hiện đối chiếu ba bên | UC-33 | BR-027 | ACT-09 (PERM-INV-PROCESS) | DIAG-SM-08, DIAG-SEQ-19, DIAG-SEQ-03 | ENT-071, ENT-072, ENT-073 | API-INV-003 | TC-INV-002, TC-INV-003, TC-INV-005 |
| MOD-16 FR-INV-003 | Xử lý sai lệch đối chiếu và phê duyệt hóa đơn | UC-33 | BR-027 | ACT-09, ACT-08 (PERM-INV-PROCESS, PERM-APR-DECIDE) | DIAG-SM-08, DIAG-SEQ-19 | ENT-071, ENT-073, ENT-044 | API-INV-004, API-INV-005 | TC-INV-004, TC-INV-005, TC-CONC-013 |
| MOD-17 FR-PAY-001 | Tạo yêu cầu thanh toán và kiểm tra chứng từ | UC-34 | BR-028 | ACT-09, ACT-08 (PERM-PAY-MANAGE, PERM-PAY-APPROVE) | DIAG-BPMN-11, DIAG-SM-09, DIAG-SEQ-03 | ENT-074, ENT-071, ENT-044 | API-PAY-001 | TC-PAY-001 |
| MOD-17 FR-PAY-002 | Thanh toán một phần/nhiều đợt, phân bổ và chống thanh toán trùng | UC-34 | BR-007, BR-028 | ACT-09, ACT-13 (PERM-PAY-MANAGE) | DIAG-SEQ-03, DIAG-SM-09 | ENT-075, ENT-076, ENT-019 | API-PAY-002, API-PAY-003 | TC-PAY-002, TC-CONC-014 |

---

<!-- pdf-page: 672 -->
#### [Trang 672 / 687]


| Module / FR | Tên yêu cầu | Use Case | Business Rule | Actor & Perm | Diagram | Entity | API | Test Case |
| --- | --- | --- | --- | --- | --- | --- | --- | --- |
| MOD-17 FR-PAY-003 | Đối soát thanh toán và tiếp nhận Webhook kết quả | UC-35 | BR-029 | ACT-09, ACT-13 (PERM-PAY-MANAGE) | DIAG-SM-09, DIAG-SEQ-03 | ENT-075, ENT-090 | API-PAY-004 | TC-PAY-003, TC-CONC-015, TC-CONC-016 |
| MOD-18 FR-DOC-001 | Tải lên, kiểm soát định dạng/dung lượng và phân loại tài liệu | UC-36 | BR-004, BR-030 | ACT-04, ACT-06, ACT-09, ACT-10, ACT-11 (PERM-DOC-MANAGE) | DIAG-UC-07, DIAG-SM-18, DIAG-SEQ-20 | ENT-077, ENT-078 | API-DOC-001 | TC-DOC-001, TC-SEC-006 |
| MOD-18 FR-DOC-002 | Liên kết nghiệp vụ, phân quyền truy cập, tìm kiếm và nhật ký tải xuống | UC-36 | BR-001, BR-012, BR-030 | ACT-04, ACT-06, ACT-09, ACT-11 (PERM-DOC-MANAGE) | DIAG-UC-07, DIAG-SM-18, DIAG-SEQ-20 | ENT-077, ENT-079, ENT-080 | API-DOC-002, API-DOC-003 | TC-DOC-002 |
| MOD-19 FR-NOTI-001 | Gửi thông báo trong hệ thống và Email cho các sự kiện vòng đời mua sắm | UC-37 | BR-001 | ACT-04, ACT-06, ACT-08, ACT-09, ACT-11, ACT-13 (PERM-NOTI-READ) | DIAG-UC-07, DIAG-SM-19, DIAG-SEQ-21 | ENT-081, ENT-082 | API-NOTI-001, API-NOTI-002, API-NOTI-004 | TC-NOTI-001 |
| MOD-19 FR-NOTI-002 | Quản lý mẫu thông báo và tác vụ nhắc hạn tự động | UC-37 | BR-001 | ACT-01, ACT-03 (PERM-NOTI-READ, PERM-ORG-MANAGE) | DIAG-UC-07, DIAG-SM-19, DIAG-SEQ-21 | ENT-081, ENT-082 | API-NOTI-003 | TC-NOTI-002 |
| MOD-20 FR-PERF-001 | Tổng hợp chỉ số giao hàng, chất lượng, đáp ứng và tranh chấp NCC | UC-38 | BR-009 | ACT-06, ACT-07 (PERM-PERF-MANAGE) | DIAG-UC-07, DIAG-SM-20, DIAG-SEQ-22 | ENT-029, ENT-030, ENT-026 | API-PERF-001 | TC-PERF-001 |
| MOD-20 FR-PERF-002 | Đánh giá định kỳ, phân tích và cảnh báo rủi ro nhà cung cấp | UC-38 | BR-009 | ACT-07 (PERM-PERF-MANAGE) | DIAG-UC-07, DIAG-SM-20, DIAG-SEQ-22 | ENT-026, ENT-029, ENT-030 | API-PERF-002 | TC-PERF-002 |
| MOD-21 FR-ANA-001 | Bảng điều khiển tổng quan mua sắm theo vai trò và phạm vi dữ liệu | UC-39 | BR-001, BR-005 | ACT-04, ACT-05, ACT-06, ACT-07, ACT-09 (PERM-ANA-READ) | DIAG-UC-07, DIAG-SM-21, DIAG-SEQ-23 | ENT-017, ENT-038, ENT-048, ENT-062, ENT-071, ENT-075 | API-ANA-001 | TC-ANA-001 |
| MOD-21 FR-ANA-002 | Báo cáo phân tích theo phòng ban, danh mục, thời gian, hiệu suất NCC và xuất tệp | UC-39 | BR-001, BR-005 | ACT-05, ACT-06, ACT-07, ACT-09 (PERM-ANA-READ) | DIAG-UC-07, DIAG-SM-21, DIAG-SEQ-23 | ENT-017, ENT-062, ENT-029 | API-ANA-002 | TC-ANA-002 |
| MOD-22 FR-AI-001 | Tra cứu dữ liệu mua sắm bằng ngôn ngữ tự nhiên và hỏi đáp nghiệp vụ có kiểm soát quyền | UC-40 | BR-001, BR-031 | ACT-04, ACT-06, ACT-07, ACT-09, ACT-12 (PERM-AI-USE) | DIAG-BPMN-12, DIAG-SM-22, DIAG-SEQ-04, DIAG-ARC-06 | ENT-084, ENT-085, ENT-087 | API-AI-001 | TC-AI-001, TC-SEC-008, TC-SEC-009 |
| MOD-22 FR-AI-002 | Hỗ trợ soạn PR/RFQ, tóm tắt PR/Hợp đồng và trích xuất tài liệu | UC-41 | BR-031 | ACT-04, ACT-06, ACT-09, ACT-12 (PERM-AI-USE) | DIAG-SM-22, DIAG-SEQ-04, DIAG-ARC-06 | ENT-083, ENT-086, ENT-087 | API-AI-002, API-AI-003 | TC-AI-002, TC-AI-003 |
| MOD-22 FR-AI-003 | Phân tích so sánh báo giá, lịch sử giá, gợi ý NCC, phát hiện bất thường và báo cáo AI | UC-41 | BR-001, BR-031 | ACT-06, ACT-07, ACT-09, ACT-12 (PERM-AI-USE) | DIAG-BPMN-12, DIAG-SM-22, DIAG-SEQ-04, DIAG-ARC-06 | ENT-086, ENT-087 | API-AI-004 | TC-AI-004, TC-CONC-018 |
| MOD-23 FR-AUD-001 | Quản lý Nhật ký kiểm toán bất biến và lịch sử thay đổi | UC-42 | BR-001, BR-032 | ACT-01, ACT-03 (PERM-AUD-READ) | DIAG-UC-07, DIAG-SM-23, DIAG-SEQ-12 | ENT-088 | API-AUD-001 | TC-AUD-001 |
| MOD-23 FR-AUD-002 | Theo dõi AI Usage, giám sát lỗi, quản lý cấu hình hệ thống và tích hợp Webhook | UC-42 | BR-004, BR-029, BR-032 | ACT-01, ACT-03 (PERM-AUD-READ, PERM-PLAT-MANAGE) | DIAG-UC-07, DIAG-SM-23, DIAG-SEQ-12 | ENT-087, ENT-089, ENT-090 | API-AUD-002, API-AUD-003 | TC-AUD-002 |

---

<!-- pdf-page: 673 -->
#### [Trang 673 / 687]

## M.1. Ma trận truy vết bảo mật kỹ thuật và kiểm thử Chương 15 (Chapter 15 Security Traceability Matrix)

Ma trận mở rộng liên kết toàn bộ 22 ca kiểm thử bảo mật SEC-001..SEC-022 (Chương 15) tới mục đặc tả Chương 7 & Chương 15, Module, Yêu cầu chức năng (FR), Use Case, Thực thể CSDL, API Endpoint và Sơ đồ kiến trúc bảo mật:

**Bảng 670. Ma trận truy vết bảo mật Chương 15 (Chapter 15 Security Traceability Matrix)**


| Security TC & Ref | Mục Ch.7 / Ch.15 | Module | FR liên quan | Use Case | Entity liên quan | API liên quan | Sơ đồ liên quan |
| --- | --- | --- | --- | --- | --- | --- | --- |
| SEC-001 (TC-AUTH-002) | Mục 7.2, 15.2 | MOD-01 | FR-AUTH-001, FR-AUTH-002 | UC-01, UC-05 | ENT-006, ENT-021 | API-AUTH-001, API-AUTH-002 | DIAG-SEC-01, DIAG-SEC-02 |
| SEC-002 (TC-AUTH-005) | Mục 7.2, 7.13, 15.2, 15.3 | MOD-01 | FR-AUTH-003 | UC-02 | ENT-001, ENT-006, ENT-007, ENT-021 | API-AUTH-003 | DIAG-SEC-01, DIAG-SEC-02 |
| SEC-003 (TC-AUTH-006) | Mục 7.6, 15.2 | MOD-01 | FR-AUTH-004 | UC-02 | ENT-007 | API-AUTH-004, API-AUTH-005, API-AUTH-010, API-AUTH-011 | DIAG-SEC-02 |
| SEC-004 (TC-CONC-017) | Mục 7.6, 15.2, 15.4 | MOD-01, MOD-09 | FR-AUTH-007, FR-APR-002 | UC-04, UC-20 | ENT-008, ENT-009, ENT-010, ENT-011, ENT-044, ENT-045... | API-APR-003, API-APR-004, API-AUTH-008, API-AUTH-009, API-AUTH-013... | DIAG-SEC-02 |
| SEC-005 (TC-AUTH-009) | Mục 7.3, 15.4 | MOD-01, MOD-13 | FR-AUTH-007, FR-APR-003, FR-PO-001 | UC-04, UC-21, UC-27 | ENT-008, ENT-009, ENT-010, ENT-011, ENT-045, ENT-047... | API-APR-005, API-APR-006, API-AUTH-008, API-AUTH-009, API-AUTH-013... | DIAG-SEC-01, DIAG-SEC-04 |
| SEC-006 (TC-SEC-001) | Mục 7.4, 15.4, 15.6 | MOD-02, MOD-07 | FR-AUTH-008, FR-PLAT-002, FR-PR-003 | UC-02, UC-04, UC-06, UC-15 | ENT-003, ENT-006, ENT-038, ENT-046, ENT-088 | API-AUTH-003, API-PLAT-003, API-PR-004 | DIAG-ARC-05, DIAG-SEC-03 |
| SEC-007 (TC-SEC-002) | Mục 7.5, 15.3, 15.6 | MOD-10, MOD-11 | FR-QUO-001, FR-QUO-003, FR-RFQ-003 | UC-23, UC-24, UC-25 | ENT-051, ENT-052, ENT-053, ENT-054, ENT-055, ENT-079 | API-QUO-001, API-QUO-004, API-RFQ-005 | DIAG-SEC-03 |
| SEC-008 (TC-PR-004) | Mục 7.12, 7.15, 15.6 | MOD-14, MOD-16, MOD-18 | FR-CON-001, FR-DOC-002 | UC-29, UC-36 | ENT-060, ENT-061, ENT-077, ENT-079, ENT-080 | API-CON-001, API-CON-002, API-DOC-002, API-DOC-003 | DIAG-SEC-03, DIAG-SEC-05 |
| SEC-009 (TC-BUD-003) | Mục 7.16, 15.1, 15.5 | MOD-04, MOD-07, MOD-13 | FR-BUD-003, FR-PR-002, FR-PO-001 | UC-10, UC-16, UC-27 | ENT-017, ENT-019, ENT-038, ENT-044, ENT-059, ENT-062... | API-BUD-003, API-PO-001, API-PR-003 | DIAG-SEC-04 |
| SEC-010 (TC-AUD-001) | Mục 7.9, 15.3, 15.6 | MOD-07, MOD-23 | FR-PR-003, FR-AUD-001 | UC-15, UC-42 | ENT-038, ENT-046, ENT-088 | API-AUD-001, API-PR-004 | DIAG-SEC-03, DIAG-SEC-04 |
| SEC-011 (TC-PR-001) | Mục 7.10, 15.3, 15.5 | MOD-07, MOD-10 | FR-PR-001, FR-RFQ-003 | UC-15, UC-23 | ENT-038, ENT-039, ENT-051, ENT-052, ENT-079 | API-PR-001, API-PR-002, API-PR-006, API-RFQ-005 | DIAG-SEC-04 |
| SEC-012 (TC-AUTH-004) | Mục 7.11, 15.2, 15.5 | MOD-01 | FR-AUTH-003 | UC-02 | ENT-001, ENT-006, ENT-007, ENT-021 | API-AUTH-003 | DIAG-SEC-02, DIAG-SEC-04 |
| SEC-013 (TC-SEC-006) | Mục 7.15, 15.6 | MOD-18 | FR-DOC-001, FR-DOC-002 | UC-36 | ENT-077, ENT-078, ENT-079, ENT-080 | API-DOC-001, API-DOC-002, API-DOC-003 | DIAG-SEC-05 |
| SEC-014 (TC-AUD-002) | Mục 7.21, 15.3 | MOD-23 | FR-AUD-002 | UC-42 | ENT-087, ENT-089, ENT-090 | API-AUD-002, API-AUD-003 | DIAG-SEC-04, DIAG-SEC-06 |
| SEC-015 (TC-SEC-007) | Mục 7.21, 15.3, 15.5 | MOD-17, MOD-23 | FR-PAY-003 | UC-35 | ENT-075, ENT-090 | API-PAY-004 | DIAG-SEC-04 |
| SEC-016 (TC-SEC-008) | Mục 7.19, 15.9 | MOD-22 | FR-AI-001, FR-AI-002 | UC-40, UC-41 | ENT-083, ENT-084, ENT-085, ENT-086, ENT-087 | API-AI-001, API-AI-002, API-AI-003 | DIAG-ARC-06, DIAG-SEC-01 |
| SEC-017 (TC-SEC-008) | Mục 7.18, 15.6, 15.9 | MOD-22 | FR-AI-001, FR-AI-003 | UC-40, UC-41 | ENT-084, ENT-085, ENT-086, ENT-087 | API-AI-001, API-AI-004 | DIAG-ARC-06, DIAG-SEC-03 |
| SEC-018 (TC-SEC-009) | Mục 7.20, 15.9 | MOD-22 | FR-AI-001, FR-AI-002 | UC-40, UC-41 | ENT-083, ENT-084, ENT-085, ENT-086, ENT-087 | API-AI-001, API-AI-002, API-AI-003 | DIAG-ARC-06, DIAG-SEC-01 |

---

<!-- pdf-page: 674 -->
#### [Trang 674 / 687]


| Security TC & Ref | Mục Ch.7 / Ch.15 | Module | FR liên quan | Use Case | Entity liên quan | API liên quan | Sơ đồ liên quan |
| --- | --- | --- | --- | --- | --- | --- | --- |
| SEC-019 (TC-AUD-001) | Mục 7.17, 15.6, 15.8 | MOD-23 | FR-AUD-001 | UC-42 | ENT-088 | API-AUD-001 | DIAG-SEC-03, DIAG-SEC-07 |
| SEC-020 (TC-AUD-002) | Mục 7.1, 15.7 | MOD-02, MOD-23 | FR-PLAT-005, FR-AUD-002 | UC-06, UC-42 | ENT-003, ENT-087, ENT-088, ENT-089, ENT-090 | API-AUD-002, API-AUD-003, API-PLAT-006 | DIAG-SEC-06, DIAG-SEC-07 |
| SEC-021 (TC-SEC-001) | Mục 7.24, 15.4, 15.5 | MOD-01, MOD-02 | FR-AUTH-008, FR-PLAT-002 | UC-02, UC-04, UC-06 | ENT-003, ENT-006 | API-AUTH-003, API-PLAT-003 | DIAG-ARC-05, DIAG-SEC-03, DIAG-SEC-06 |
| SEC-022 (TC-AUD-001) | Mục 7.25, 15.7, 15.9 | MOD-19, MOD-23 | FR-AUD-001, FR-NOTI-001 | UC-37, UC-42 | ENT-081, ENT-082, ENT-088 | API-AUD-001, API-NOTI-001, API-NOTI-002, API-NOTI-004 | DIAG-MS-05, DIAG-SEC-06 |

---
