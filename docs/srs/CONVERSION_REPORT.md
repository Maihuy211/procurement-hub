# SRS PDF-to-Markdown Conversion Report (`PH-SRS-2026-004` v2.2)

- **Tài liệu nguồn**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004`, Version `2.2`, Baseline Date `11/12/2026 04:19 ICT`, `687` trang, `40,009,511` bytes)
- **Thư mục đích**: `procurement-hub/docs/srs/`
- **Quyết định ánh xạ áp dụng**: `DEC-006` (`docs/architecture/DECISION_LOG.md`) — ánh xạ tệp `01..15` theo đúng 15 chương thực tế của PDF v2.2.
- **Trạng thái kiểm định Stage B (`UH-002..UH-004`)**: **`VERIFIED_COMPLETE`** — đã kiểm tra đầy đủ 15 chương + 14 phụ lục + 7 chỉ mục + `requirement-index.json` (`712` bản ghi) đối chiếu trực tiếp với `Procurement_Hub_SRS.pdf`. Xem thêm: [SRS_INTEGRITY_AUDIT.md](./SRS_INTEGRITY_AUDIT.md), [SRS_GAP_REGISTER.md](./SRS_GAP_REGISTER.md), [SRS_TRACEABILITY_MATRIX.md](./SRS_TRACEABILITY_MATRIX.md), và [requirement-index.json](./requirement-index.json).

---

## 1. Thống kê tổng hợp chuyển đổi (Conversion Summary)

| Hạng mục (Metric) | Số lượng từ PDF gốc | Số lượng đã chuyển / xác minh | Trạng thái | Nguồn / Tệp đích |
|---|---:|---:|---|---|
| Tổng số trang PDF (`<!-- pdf-page: N -->`) | 687 | 687 | VERIFIED (`0` trang thiếu, `0` trang trùng) | `00-document-control.md` .. `appendices/appendix-n.md` |
| Tài liệu kiểm soát & Mục lục / LOF / LOT | 1 (p.1–46) | 1 | VERIFIED | [00-document-control.md](./00-document-control.md) |
| Số chương đã chuyển (Chapters) | 15 (Ch.1–Ch.15) | 15 | VERIFIED | [README.md](./README.md) |
| Số phụ lục đã chuyển (Appendices) | 14 (App.A–App.N) | 14 | VERIFIED | `appendices/appendix-a.md` .. `appendix-n.md` |
| Phân mảnh bảng biểu trích xuất (Table page-fragments) | 669 bảng đánh số (LOT) | 1,105 mảnh bảng theo trang | VERIFIED | Markdown Tables trên từng trang `p.1–p.687` |
| Tổng số tệp Markdown trong `docs/srs/` | — | 141 (`00..15`, `14` App, `7` Index, `102` Diag, `README`, Report) | VERIFIED (`0` broken relative links) | `docs/srs/**/*.md` |
| Tổng số sơ đồ trích xuất (Technical Diagrams) | 102 (`Hình 1..102`) | 102 raster assets + 102 diagram `.md` cards | VERIFIED (`0` file rỗng, khớp LOF `0` sai lệch) | `assets/` + `diagrams/*/` |
| Sơ đồ có Mermaid xác thực từ dữ liệu bảng | 23 State Machines (`SM-01..SM-23`) | 23 `stateDiagram-v2` (lấy từ Phụ lục H) | VERIFIED | `diagrams/state-machine/DIAG-SM-01..23.md` |
| Sơ đồ chỉ lưu ảnh raster gốc (không tự suy diễn Mermaid) | 79 (`ARC/BPMN/CLS/DFD/ERD/MS/SEC/SEQ/UC/ACT`) | 79 raster assets + thẻ metadata | VERIFIED (tuân thủ mục 2.2) | `diagrams/{architecture,bpmn,deployment,erd,security,sequence,use-case}/` |

---

## 2. Thống kê mã định danh đã lập chỉ mục (Indexed Identifiers vs. PDF)

| Loại mã (Identifier) | Số lượng trong PDF | Số lượng trong Index | Trùng khớp PDF | Tệp Chỉ mục (Index) |
|---|---:|---:|---|---|
| Modules (`MOD-01..MOD-23`) | 23 | 23 | MATCH (`23/23`) | [module-index.md](./indexes/module-index.md) |
| Database Entities (`ENT-001..ENT-096`) | 96 | 96 | MATCH (`96/96`) | [database-index.md](./indexes/database-index.md) |
| Public REST APIs (`API-*`) | 110 | 110 | MATCH (`110/110`) | [api-index.md](./indexes/api-index.md) |
| Internal Service APIs (`API-INT-*`) | 13 | 13 | MATCH (`13/13`) | [api-index.md](./indexes/api-index.md) |
| Functional Requirements (`FR-*`) | 74 | 74 | MATCH (`74/74`) | [requirements-index.md](./indexes/requirements-index.md) |
| Business Rules (`BR-001..BR-032`) | 32 | 32 | MATCH (`32/32`) | [requirements-index.md](./indexes/requirements-index.md) |
| Use Cases (`UC-01..UC-42`) | 42 | 42 | MATCH (`42/42`) | [requirements-index.md](./indexes/requirements-index.md) |
| Non-Functional Requirements (`NFR-*`) | 20 (19 khía cạnh) | 20 | MATCH (`20/20`) | [requirements-index.md](./indexes/requirements-index.md) |
| Concurrency Scenarios (`CONC-001..CONC-024`) | 24 | 24 | MATCH (`24/24`) | [requirements-index.md](./indexes/requirements-index.md) |
| Distributed Sagas (`SAGA-01..SAGA-04`) | 4 | 4 | MATCH (`4/4`) | [requirements-index.md](./indexes/requirements-index.md) |
| Error Codes (`ERR-*`) | 35 | 35 | MATCH (`35/35`) | [requirements-index.md](./indexes/requirements-index.md) |
| Core & Distributed Test Cases (`TC-*`) | 115 | 115 | MATCH (`115/115`) | [test-case-index.md](./indexes/test-case-index.md) |
| Security Test Cases (`SEC-001..SEC-022`) | 22 | 22 | MATCH (`22/22`) | [test-case-index.md](./indexes/test-case-index.md) |
| Technical Diagrams (`DIAG-*`) | 102 | 102 | MATCH (`102/102`) | [diagram-index.md](./indexes/diagram-index.md) |
| Thuật ngữ chuẩn (Glossary — Phụ lục N) | 41 | 41 | MATCH (`41/41`) | [glossary.md](./indexes/glossary.md) |

---

## 3. Phân bố 102 Sơ đồ theo thư mục (`docs/srs/diagrams/`)

- `diagrams/architecture/` (`11`): `DIAG-ARC-01..03`, `DIAG-ARC-05..06`, `DIAG-MS-01..05`, `DIAG-DFD-01`
- `diagrams/deployment/` (`1`): `DIAG-ARC-04`
- `diagrams/erd/` (`17`): `DIAG-ERD-01..15`, `DIAG-CLS-01..02`
- `diagrams/bpmn/` (`12`): `DIAG-BPMN-01..12`
- `diagrams/sequence/` (`23`): `DIAG-SEQ-01..23`
- `diagrams/state-machine/` (`23`): `DIAG-SM-01..23` (kèm Mermaid `stateDiagram-v2` dựng từ bảng chuyển tiếp Phụ lục H)
- `diagrams/use-case/` (`8`): `DIAG-ACT-01`, `DIAG-UC-01..07`
- `diagrams/security/` (`7`): `DIAG-SEC-01..07`

Chi tiết đầy đủ 102 mục xem tại [diagram-index.md](./indexes/diagram-index.md).

---

## 4. Báo cáo lỗi OCR, nội dung chưa chuyển đổi & điểm cần kiểm tra thủ công

### 4.1. Các trang PDF lỗi OCR
- **Số trang lỗi OCR**: `0` trang.
- **Lý do kỹ thuật**: `Procurement_Hub_SRS.pdf` là PDF sinh trực tiếp từ phần mềm soạn thảo (text-embedded PDF, không phải bản scan). Tuy nhiên, luồng text thô của PDF thiếu một số ký tự space tiếng Việt do cách WPS xuất tọa độ ký tự; toàn bộ khoảng trắng đã được khôi phục từ tọa độ `bbox` từng ký tự (`rawdict`, ngưỡng khoảng cách `> 0.16 * fontsize`), đạt `0` ký tự thay thế (`\ufffd`) và `0` ký tự Private Use Area (`U+E000..U+F8FF`) còn sót.

### 4.2. Nội dung chưa chuyển đổi sang định dạng văn bản/vector (Giữ nguyên bản gốc)
- **79 / 102 sơ đồ non-state-machine** (`DIAG-BPMN-*`, `DIAG-ARC-*`, `DIAG-MS-*`, `DIAG-DFD-*`, `DIAG-ERD-*`, `DIAG-CLS-*`, `DIAG-SEQ-*`, `DIAG-SEC-*`, `DIAG-UC-*`, `DIAG-ACT-*`): Nguồn PDF lưu ở dạng ảnh raster (`.jpeg`). Tuân thủ nguyên tắc Mục 2.2 ("Không thay thế hình gốc bằng sơ đồ tự suy diễn"), chỉ trích xuất ảnh gốc độ phân giải gốc vào `assets/` kèm thẻ liên kết trong `diagrams/*/` và ghi nhận trạng thái rõ ràng.
- **Các bảng đa trang tại điểm ngắt trang PDF**: Khi một bảng dài (như Bảng 666 Phụ lục K trang 594–656 hoặc đặc tả bảng Chương 6/10) trải qua nhiều trang PDF có lặp lại header, bảng được giữ nguyên cấu trúc tách theo từng mốc `<!-- pdf-page: N -->` để bảo toàn khả năng truy xuất chính xác số trang PDF từng dòng thay vì gộp mất số trang.

### 4.3. Các nội dung cần kiểm tra thủ công (Manual Review Notes)
1. **Ngắt dòng trong các ô cột hẹp ở văn bản mô tả chi tiết**: Sau bước rà soát và hiệu chỉnh tự động các đường dẫn `/api/v1/*`, `/internal/v1/*`, `{pathParam}`, `snake_case`, `PascalCase` và `UPPER_SNAKE_CASE` ở 15 tệp chỉ mục & đặc tả trọng yếu, vẫn có thể tồn tại rải rác một số chuỗi enum/ký hiệu dài bị ngắt dòng tại lề phải cột hẹp trong các bảng dài như Phụ lục K (ví dụ chuỗi liệt kê enum như `TE RMINATED` tại `p.595`). Cần đối chiếu lại bảng gốc nếu dùng làm giá trị enum copy-paste trực tiếp (giá trị DDL/Schema chuẩn sẽ dùng OpenAPI/JSON Schema ở Phase C).
2. **Độ sắc nét hình raster cho sơ đồ lớn**: Một số sơ đồ nhiều thành phần như `DIAG-ERD-01` (Overall ERD) hoặc `DIAG-ARC-02` cần được mở xem trực tiếp tệp ảnh gốc trong `assets/` khi kiểm tra chi tiết nhãn nhỏ.
3. **Thay đổi cấu trúc tên tệp chương theo `DEC-006`**: Tên tệp `01..15` ánh xạ chính xác theo Chương 1..15 của SRS v2.2 (khác với danh sách mẫu ở Mục 2 của Master Prompt ở các chương 3, 4, 7, 8, 11 và Phụ lục D) nhằm giữ nguyên tính toàn vẹn tài liệu nguồn.

---

## 5. Bằng chứng xác thực sau lần chỉnh sửa cuối (Verification Evidence)

- **Script xác thực**: `verify_srs_conversion.py` (chạy trên toàn bộ thư mục `procurement-hub/docs/srs/` và đối chiếu trực tiếp với `Procurement_Hub_SRS.pdf`).
- **Kết quả kỳ vọng xác nhận trước khi bàn giao Phase B**:
  - `687 / 687` thẻ `<!-- pdf-page: N -->` liên tục (`missing_pdf_pages = []`, `duplicate_pdf_pages = []`).
  - `102 / 102` tệp ảnh trong `assets/` kích thước `> 0` bytes (`empty_assets = []`).
  - `102 / 102` thẻ sơ đồ trong `diagrams/*/` và `23 / 23` khối Mermaid `stateDiagram-v2`.
  - `0` liên kết tương đối bị hỏng (`broken_links_count = 0`).
  - Khớp `100%` số lượng ID (`23 MOD`, `74 FR`, `32 BR`, `42 UC`, `96 ENT`, `110 Public API`, `13 Internal API`, `35 ERR`, `20 NFR`, `24 CONC`, `4 SAGA`, `115 TC`, `22 SEC`, `102 DIAG`, `41 Glossary terms`).
