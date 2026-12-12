# Google Stitch Design Inventory — Procurement Hub

- **Stitch Project**: `https://stitch.google.com/projects/3792609349290992439` (`projects/3792609349290992439` — `Procurement Hub UI System`)
- **Last Verified**: `2026-12-12T04:30:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Retrieval Status**: **VERIFIED_COMPLETE** via live Stitch MCP (`https://stitch.googleapis.com/mcp`)
- **Project Metadata**: `projectType = DESIGN_V2`, `visibility = PRIVATE`, `origin = WEB`, `userRole = OWNER`, `updateTime = 2026-12-11T21:22:37.521968Z`
- **Design System Asset**: `assets/canvas_node_node_17252421760147512150` (`Procurement Hub - Design System`, `DESIGN_SYSTEM_INSTANCE` `node_17252421760147512150`)

---

## 1. Extraction Checklist Summary

| Category | Status | Verified Summary |
|---|---|---|
| **All Screens** | **CAPTURED** | `77` screens (`63` Desktop screens + `14` Modal / Alert component screens) + `1` `DESIGN_SYSTEM_INSTANCE` (`78` `screenInstances` total) |
| **Light Mode** | **CAPTURED** | Dedicated Light Landing Page (`node_6094354341811283933`) + Light palette tokens (`#F5F7F6` bg, `#FFFFFF` surface, `#0B6B5F` primary, `#112A36` on-surface) |
| **Dark Mode** | **CAPTURED** | Dedicated Dark Landing Page (`node_15132504087716865737`) + Dark palette tokens (`#0D1A20` bg, `#14262E` surface, `#4FC4B0` primary, `#E6F0EE` on-surface) + `dark:` Tailwind classes in screen HTML |
| **Registration Pages** | **CAPTURED** | Buyer Portal (`node_6681959284707217404`, `1280x1180`) & Supplier Portal (`node_14836326262726133650`, `1280x1180`); HTML inspected for Buyer Registration |
| **Navigation & Layout Hierarchy** | **CAPTURED** | Desktop target `1440px` (usable down to `1280px`), `240px` fixed left sidebar, `68px` top bar, `1160px` max-width for marketing/auth, `<900px` (`lg`) drawer collapse |
| **Reusable Components** | **CAPTURED** | `5` canonical HTML component families in Design System (`badge`, `button`, `card`, `input-field`, `table`) + `14` Modal/Alert screens |
| **Design Tokens** | **CAPTURED** | `12` color tokens, `11` typography tokens (`Be Vietnam Pro`), `7` spacing tokens, `6` radius tokens, `3` motion tokens |
| **Icons & Images** | **CAPTURED** | `Material Symbols Outlined` icon font + `3` official SVG logos (`uploads/logo-horizontal-91a61c.svg`, `uploads/logo-horizontal-white.svg`, `uploads/logo-mark-d7f139.svg`) |
| **Responsive Layouts** | **CAPTURED** | `1160px` marketing/auth container, `20px` page margin, `<900px` drawer nav, horizontally scrollable data table wrappers |
| **Interactive States** | **CAPTURED** | `100ms ease-out` state transitions, `200ms` surface enter / `150ms` exit, `focus-visible:ring-2`, `aria-selected`, `aria-sort`, `tabular-nums` |

---

## 2. Design Tokens (`Procurement Hub - Design System`)

### 2.1 Color Tokens (Light & Dark Modes)

| Token ID | Role | Light Mode (`bg` / `fg`) | Dark Mode (`bg` / `fg`) |
|---|---|---|---|
| `background` | Page canvas | `#F5F7F6` | `#0D1A20` |
| `surface` | Card / Panel | `#FFFFFF` (`onSurface: #112A36`) | `#14262E` (`onSurface: #E6F0EE`) |
| `surface-subtle` | Table header / Subtle fill | `#EEF3F1` | `#19303A` |
| `on-surface-muted` | Secondary text | `#566B74` | `#9DB3BA` |
| `border` | 1px structural border | `#D5DFDC` | `#2A4049` |
| `primary` | Primary action / Active nav | `#0B6B5F` (`on: #FFFFFF`) | `#4FC4B0` (`on: #06211D`) |
| `primary-soft` | Soft highlight | `#E2F1EE` (`on: #0B6B5F`) | `#173B38` (`on: #4FC4B0`) |
| `accent` | Priority highlight | `#F2B33D` (`on: #112A36`) | `#F2B33D` (`on: #112A36`) |
| `amber-soft` | Soft accent | `#FDF0D0` | `#FDF0D0` |
| `success` | `APPROVED` / `ACTIVE` | `#DCF2E4` (`on: #17613A`) | `#16361F` (`on: #7FDAA3`) |
| `warning` | `PENDING_APPROVAL` | `#FDF0D0` (`on: #8A5A00`) | `#3B2F10` (`on: #F0C46A`) |
| `danger` | `REJECTED` / `DISCREPANCY_HOLD` | `#FBE4E1` (`on: #A52A2A`) | `#3D1C1A` (`on: #FF9D94`) |
| `info` | Informational / `DRAFT` | `#E1ECFA` (`on: #1D4F8F`) | `#17304D` (`on: #8FBDF5`) |

### 2.2 Typography Scale (`Be Vietnam Pro`)

| Token ID | Size / Line Height | Weight | Letter Spacing |
|---|---|---|---|
| `display-lg` | `48px / 56px` | `800` | `-0.5px` |
| `display-lg-mobile` | `32px / 40px` | `800` | `-0.25px` |
| `headline-lg` | `32px / 40px` | `800` | `-0.4px` |
| `headline-md` | `27px / 34px` | `800` | `-0.3px` |
| `headline-sm` | `26px / 34px` | `800` | `-0.25px` |
| `title-lg` | `20px / 28px` | `700` | `-0.15px` |
| `title-md` | `16px / 24px` | `700` | `0px` |
| `body-md` | `16px / 26px` | `400` | `0px` |
| `body-sm` | `14px / 22px` | `400` | `0px` |
| `label-lg` | `14px / 20px` | `600` | `0px` |
| `label-md` | `14px / 20px` | `500` | `0px` |
| `label-sm` | `13px / 18px` | `600` | `0px` |

### 2.3 Spacing, Radii & Motion

- **Spacing**: `gutter-xs: 4px`, `gutter-sm: 8px`, `gutter-md: 14px`, `gutter-lg: 20px`, `gutter-xl: 24px`, `page-margin: 20px`, `section: 64px`.
- **Border Radius**: `sm: 4px`, `DEFAULT: 8px`, `md: 12px`, `lg: 14px`, `xl: 22px`, `full: 9999px`.
- **Motion**: `state-change` (`100ms ease-out`), `surface-enter` (`200ms cubic-bezier(0.2, 0, 0, 1)`), `surface-exit` (`150ms cubic-bezier(0.3, 0, 1, 1)`).

---

## 3. Reusable Components & Assets

### 3.1 Canonical Design System Components (`manifestJson.components`)

| Component | Category | File Path | Variants |
|---|---|---|---|
| **Badge** | `Feedback` | `components/badge.html` | `Status (Document States)`, `Numeric & Dot` |
| **Button** | `Actions` | `components/button.html` | `Primary & Secondary`, `Icon`, `With Icon` |
| **Card** | `Containment` | `components/card.html` | `Elevated (metric & Content)`, `Action`, `Interactive` |
| **Input Field** | `Forms` | `components/input-field.html` | `Text`, `With Icon` |
| **Table** | `Navigation` | `components/table.html` | `Standard`, `Interactive`, `Selectable` |

### 3.2 Brand & Icon Assets

- **Icons**: `Material Symbols Outlined` (`wght,FILL@100..700,0..1`)
- **Official SVG Logos** (referenced in `DESIGN.md` and downloaded screen HTML):
  - `uploads/logo-horizontal-91a61c.svg` (Light mode horizontal logo)
  - `uploads/logo-horizontal-white.svg` (Dark mode horizontal logo)
  - `uploads/logo-mark-d7f139.svg` (Square logo mark, `22px` corner radius on `96px` frame)

---

## 4. Registration Page Detail (`node_6681959284707217404` & `node_14836326262726133650`)

Inspected `Đăng ký Doanh nghiệp (Buyer Portal)` (`node_6681959284707217404`, `1280x1180`, `48,055` chars HTML):
- **Fields**: `Tên doanh nghiệp` (`#reg-company`), `Mã số thuế` (`#reg-tax`, `tabular-nums`), `Quy mô nhân sự` (`#reg-scale`: SME / Mid-Market / Enterprise), `Họ và tên người đại diện` (`#reg-fullname`), `Số điện thoại` (`#reg-phone`, `tabular-nums`), `Email công việc` (`#reg-email`), `Mật khẩu` (`#reg-password` with visibility toggle `#toggle-pw`), `Xác nhận mật khẩu` (`#reg-confirm`), Terms & Privacy consent checkbox.
- **Supplier Registration**: `Đăng ký Nhà cung cấp (Supplier Portal)` (`node_14836326262726133650`, `1280x1180`).
- **Route Parity Note**: Aligns with `/auth/register` (`API-AUTH-001` / `T07`–`T09` & `T14`–`T15` under `APR-2026-008`).

---

## 5. Complete Screen Inventory (`77` Screens)

### 5.1 Public, Authentication & Onboarding (`11` Screens)

| # | Screen ID | Screen Name | Device / Size | Notes |
|---|---|---|---|---|
| 01 | `node_17957497999595535640` | Landing Page — Procurement Hub | DESKTOP `1280x2851` | Default landing |
| 25 | `node_6094354341811283933` | Landing Page (Nền sáng) — Procurement Hub | DESKTOP `1280x2851` | Explicit Light Mode |
| 62 | `node_15132504087716865737` | Landing Page (Nền tối) — Procurement Hub | DESKTOP `1280x2851` | Explicit Dark Mode |
| 02 | `node_6936133129699499234` | Chọn cổng đăng nhập | DESKTOP `1280x1024` | Portal selector |
| 03 | `node_13919493299971646999` | Đăng nhập Buyer Portal | DESKTOP `1280x1024` | Buyer login |
| 26 | `node_13049363298961067627` | Đăng nhập Supplier Portal | DESKTOP `1280x1024` | Supplier login |
| 27 | `node_10790543308430125416` | Đăng nhập Platform Admin Console | DESKTOP `1280x1024` | Admin login |
| 24 | `node_6681959284707217404` | Đăng ký Doanh nghiệp (Buyer Portal) | DESKTOP `1280x1180` | Buyer registration |
| 63 | `node_14836326262726133650` | Đăng ký Nhà cung cấp (Supplier Portal) | DESKTOP `1280x1180` | Supplier registration |
| 28 | `node_5113295749823922235` | Xác minh email | DESKTOP `1280x1024` | Email verification |
| 29 | `node_17980256591822557312` | Quên mật khẩu | DESKTOP `1280x1024` | Forgot password |
| 30 | `node_4659923678626872560` | Đặt lại mật khẩu | DESKTOP `1280x1024` | Reset password |
| 31 | `node_13771450135092691279` | MFA — Xác thực đa yếu tố | DESKTOP `1280x1024` | TOTP / MFA |
| 77 | `node_11742516276974243202` | Xác minh qua SMS (OTP) | DESKTOP `1280x1024` | SMS OTP |

*(14 auth/landing screens total)*

### 5.2 Buyer Portal (`36` Screens)

| # | Screen ID | Screen Name | Device / Size |
|---|---|---|---|
| 04 | `node_9359621636928002239` | Tổng quan Buyer Portal | DESKTOP `1280x1222` |
| 05 | `node_7120552502224974847` | Danh sách Yêu cầu mua hàng (PR) | DESKTOP `1280x1086` |
| 06 | `node_7135255765890637343` | Tạo Yêu cầu mua hàng (PR) | DESKTOP `1280x1149` |
| 43 | `node_7594692458957750727` | Chi tiết Yêu cầu mua hàng (PR) | DESKTOP `1280x1414` |
| 44 | `node_16681059368370796524` | Chỉnh sửa Yêu cầu mua hàng (PR) | DESKTOP `1280x1086` |
| 07 | `node_14629087229012311419` | Trung tâm phê duyệt | DESKTOP `1280x1086` |
| 08 | `node_4914408491170117765` | Chi tiết phê duyệt (Split View) | DESKTOP `1280x1086` |
| 11 | `node_15169736613311271099` | Danh sách RFQ & Theo dõi báo giá | DESKTOP `1280x1086` |
| 45 | `node_18173425520187683661` | Tạo RFQ mời thầu 4 bước | DESKTOP `1280x1086` |
| 46 | `node_4439045938359014104` | Chi tiết RFQ & Theo dõi nhà cung cấp | DESKTOP `1280x1086` |
| 47 | `node_8475655917698718259` | Quản lý Hỏi đáp (Q&A) RFQ | DESKTOP `1280x1086` |
| 12 | `node_16495675837499319723` | Ma trận so sánh báo giá & Trao thầu | DESKTOP `1280x1086` |
| 14 | `node_2473971117949367346` | Đơn đặt hàng (PO) & Hợp đồng | DESKTOP `1280x1086` |
| 48 | `node_13489345966285274934` | Chi tiết Đơn đặt hàng (PO) | DESKTOP `1280x1086` |
| 49 | `node_157791411417391966` | Tạo Đơn đặt hàng (PO) từ RFQ | DESKTOP `1280x1086` |
| 15 | `node_16604301215031346600` | Nhận hàng (GR) & Kiểm tra chất lượng (QC) | DESKTOP `1280x1086` |
| 50 | `node_15645093395928712584` | Tạo Phiếu nhận hàng (GR) từ PO | DESKTOP `1280x1086` |
| 16 | `node_12076201880616253758` | OCR Hóa đơn & Đối chiếu 3 bên | DESKTOP `1280x1152` |
| 51 | `node_13374085468457611046` | Chi tiết Hóa đơn & Đối chiếu 3 bên | DESKTOP `1280x1086` |
| 17 | `node_8007840541319393248` | Thực hiện thanh toán & Lịch sử | DESKTOP `1280x1086` |
| 52 | `node_4474245174815751677` | Phê duyệt đề nghị thanh toán | DESKTOP `1280x1086` |
| 18 | `node_1001861145353615803` | Tổ chức, Ngân sách & Quy trình phê duyệt | DESKTOP `1280x1086` |
| 61 | `node_3048890814438997178` | Quản lý Ngân sách & Hạn mức (Buyer Portal) | DESKTOP `1280x1086` |
| 36 | `node_2984233708884996817` | Hồ sơ doanh nghiệp (Buyer Portal) | DESKTOP `1280x1086` |
| 37 | `node_8979746441861921433` | Quản lý chi nhánh & Kho nhận hàng | DESKTOP `1280x1086` |
| 38 | `node_17234210519924489986` | Quản lý nhân viên & Phân quyền RBAC | DESKTOP `1280x1086` |
| 39 | `node_7610111274741669814` | Workflow Designer — Thiết kế quy trình duyệt | DESKTOP `1280x1086` |
| 19 | `node_28942489596047741` | Quản lý Nhà cung cấp & Thẩm định KYB | DESKTOP `1280x1086` |
| 40 | `node_8334668196346491162` | Chi tiết Nhà cung cấp (Buyer Portal) | DESKTOP `1280x1086` |
| 41 | `node_8300489102445675230` | Đánh giá thẩm định KYB Nhà cung cấp | DESKTOP `1280x1086` |
| 42 | `node_7820250251979696658` | Phê duyệt / Tạm ngưng / Blacklist NCC | DESKTOP `1280x1086` |
| 20 | `node_13917232969068976784` | Báo cáo & Phân tích Mua sắm | DESKTOP `1280x1086` |
| 60 | `node_2438925795756195467` | Trung tâm Báo cáo & Xuất dữ liệu | DESKTOP `1280x1086` |
| 57 | `node_4917646264289103561` | Nhật ký kiểm toán hệ thống (Audit Log) | DESKTOP `1280x1086` |
| 58 | `node_15485155863903941777` | Trung tâm thông báo & Cảnh báo SLA | DESKTOP `1280x1086` |
| 59 | `node_14082016920290432490` | Trợ lý AI Mua sắm & Phân tích rủi ro | DESKTOP `1280x1086` |

### 5.3 Supplier Portal (`8` Screens)

| # | Screen ID | Screen Name | Device / Size |
|---|---|---|---|
| 09 | `node_5950858109397483868` | Tổng quan Supplier Portal | DESKTOP `1280x1024` |
| 10 | `node_10883010654772103509` | Nộp báo giá RFQ (Supplier Portal) | DESKTOP `1280x1024` |
| 54 | `node_15478884886528106782` | Chi tiết RFQ & Hỏi đáp (Supplier Portal) | DESKTOP `1280x1024` |
| 21 | `node_10647068431942482110` | Đơn đặt hàng (PO) & Giao hàng (Supplier Portal) | DESKTOP `1280x1186` |
| 55 | `node_11674396357709507494` | Chi tiết PO & Xác nhận giao hàng (NCC) | DESKTOP `1280x1024` |
| 22 | `node_1618023218471947720` | Hóa đơn & Theo dõi thanh toán (Supplier Portal) | DESKTOP `1280x1024` |
| 56 | `node_7447387773169265781` | Tạo & Gửi hóa đơn điện tử (NCC) | DESKTOP `1280x1024` |
| 53 | `node_13279434395786283468` | Hồ sơ doanh nghiệp & Chứng từ KYB (NCC) | DESKTOP `1280x1024` |

### 5.4 Platform Admin Console (`6` Screens)

| # | Screen ID | Screen Name | Device / Size |
|---|---|---|---|
| 13 | `node_18375510860926756838` | Tổng quan Platform Admin Console | DESKTOP `1280x1310` |
| 23 | `node_12048831461276821141` | Quản lý Tenant & Phân quyền (Platform Admin) | DESKTOP `1280x1024` |
| 32 | `node_15721369036667903822` | Quản lý Tenant (Platform Admin) | DESKTOP `1280x1024` |
| 33 | `node_11836909495244248730` | Tạo Tenant mới (Platform Admin) | DESKTOP `1280x1024` |
| 34 | `node_14654637771061936477` | Tenant Health & Giám sát hệ thống | DESKTOP `1280x1024` |
| 35 | `node_1692072322597157580` | Cài đặt nền tảng (Platform Settings) | DESKTOP `1280x1024` |

### 5.5 Shared Modals & Notification Patterns (`13` Screens, `deviceType: None`)

| # | Screen ID | Screen Name | Size |
|---|---|---|---|
| 64 | `node_10074320566741798428` | Modal Thêm / Sửa hạng mục | `600x1061` |
| 65 | `node_15120721981858630749` | Modal Xác nhận xóa | `520x464` |
| 66 | `node_6753650821991370249` | Modal Phê duyệt / Từ chối | `560x593` |
| 67 | `node_16757811279467105228` | Kiểu mẫu Thông báo (Alerts & Toasts) | `680x787` |
| 68 | `node_7364418856091327039` | Modal Mời NCC / Thêm thành viên | `540x537` |
| 69 | `node_323900255158597337` | Modal Tải lên Chứng từ & Hình ảnh KYB | `580x701` |
| 70 | `node_6113607245403403806` | Modal Thêm / Sửa Chi nhánh & Kho | `580x637` |
| 71 | `node_5041635771020220491` | Modal Trao thầu & Tạo PO nhanh | `580x625` |
| 72 | `node_10316048924958531559` | Modal Cập nhật Giao hàng & Ảnh kiện hàng | `580x597` |
| 73 | `node_14001901688854955809` | Modal Cấp phát & Điều chỉnh Ngân sách | `580x708` |
| 74 | `node_13264890169244089476` | Modal Báo cáo Sai lệch & Lỗi QC (GR) | `580x669` |
| 75 | `node_1347374717205433686` | Modal Xác nhận Ủy nhiệm chi & Thanh toán | `580x645` |
| 76 | `node_5636002336622358742` | Modal Điều chỉnh Gói cước & Hạn mức Tenant | `580x708` |
