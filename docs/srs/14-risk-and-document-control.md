# Chương 14. Phân tích rủi ro và quản lý tài liệu (Risk Analysis and Document Control)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `504` – `508`

---

<!-- pdf-page: 504 -->
#### [Trang 504 / 687]

# CHƯƠNG 14. PHÂN TÍCH RỦI RO VÀ QUẢN LÝ TÀI LIỆU (RISK ANALYSIS AND DOCUMENT CONTROL)

## 14.1. Rủi ro nghiệp vụ (Business Risks)

**Bảng 611. Phân tích 14.1. Rủi ro nghiệp vụ (Business Risks)**


| Mã rủi ro | Mô tả rủi ro (Risk Description) | Mức độ | Khả năng | Biện pháp kiểm soát & Giảm thiểu |
| --- | --- | --- | --- | --- |
| RSK-BUS-01 | Người dùng bỏ qua quy trình mua sắm chuẩn (Maverick Buying) bằng cách lạm dụng mua sắm trực tiếp hoặc khẩn cấp. | High | High | Cấu hình ngưỡng hạn mức chặt chẽ cho Direct/Emergency Procurement; bắt buộc phê duyệt qua Approval Service và lý do giải trình; cảnh báo trên Dashboard Analytics. |
| RSK-BUS-02 | Xung đột phân bổ khối lượng khi tách PR sang nhiều RFQ/PO hoặc phát hành Call-off PO vượt trần Hợp đồng. | High | Medium | Giữ PR/Award trong Procurement và Contract/PO trong Order với khóa bi quan cục bộ + API nội bộ idempotent + Saga bù trừ khi phát hành PO thất bại. |

## 14.2. Rủi ro kỹ thuật Microservices (Technical Risks)

**Bảng 612. Phân tích 14.2. Rủi ro kỹ thuật Microservices (Technical Risks)**


| Mã rủi ro | Mô tả rủi ro (Risk Description) | Mức độ | Khả năng | Biện pháp kiểm soát & Giảm thiểu |
| --- | --- | --- | --- | --- |
| RSK-TECH-01 | Phân tán nghiệp vụ làm gia tăng độ phức tạp giao tiếp Microservices (Latency, Partial Failure, Distributed Debugging, chuỗi gọi REST dài). | High | High | Giới hạn ranh giới 11 Services gắn kết cao; cấm gọi REST nối tiếp > 2 bước; áp dụng Resilience4j Circuit Breaker/Timeout + OpenTelemetry Distributed Tracing gắn X-Correlation-ID. |

## 14.3. Rủi ro bảo mật (Security Risks)

**Bảng 613. Phân tích 14.3. Rủi ro bảo mật (Security Risks)**


| Mã rủi ro | Mô tả rủi ro (Risk Description) | Mức độ | Khả năng | Biện pháp kiểm soát & Giảm thiểu |
| --- | --- | --- | --- | --- |
| RSK-SEC-01 | Rò rỉ dữ liệu chéo Tenant khi truyền ngữ cảnh qua API Gateway xuống nhiều Microservices, hoặc Supplier truy cập báo giá đối thủ, hoặc truy cập trái phép vào Kafka/RabbitMQ. | Critical | Low | API Gateway xác minh External JWT & phát Signed Internal Context Token; các cổng Internal Service chỉ mở trên mạng riêng; áp dụng ACL riêng cho Kafka Topics, RabbitMQ Vhost và từng Service DB User. |

---

<!-- pdf-page: 505 -->
#### [Trang 505 / 687]

## 14.4. Rủi ro dữ liệu phân tán (Data Consistency Risks)

**Bảng 614. Phân tích 14.4. Rủi ro dữ liệu phân tán (Data Consistency Risks)**


| Mã rủi ro | Mô tả rủi ro (Risk Description) | Mức độ | Khả năng | Biện pháp kiểm soát & Giảm thiểu |
| --- | --- | --- | --- | --- |
| RSK-DATA-01 | Bất nhất quán tạm thời (Eventual Consistency), trùng sự kiện Kafka/RabbitMQ, hoặc lệch thứ tự Webhook làm sai lệch số dư ngân sách /3-Way Match / thanh toán. | Critical | Medium | Áp dụng Transactional Outbox (outbox_events), Consumer Deduplication (processed_events), khóa bi quan nội bộ DB Tài chính, Idempotency-Key và REST Verify đồng bộ tại bước chốt chi. |

## 14.5. Rủi ro tích hợp và Dual Broker (Integration & Broker Risks)

**Bảng 615. Phân tích 14.5. Rủi ro tích hợp và Dual Broker (Integration & Broker Risks)**


| Mã rủi ro | Mô tả rủi ro (Risk Description) | Mức độ | Khả năng | Biện pháp kiểm soát & Giảm thiểu |
| --- | --- | --- | --- | --- |
| RSK-INT-01 | Dịch vụ Email (SMTP), Cổng thanh toán hoặc nhà cung cấp LLM bên ngoài gặp sự cố gián đoạn. | High | Medium | Cô lập các tác vụ gọi ngoại vi qua RabbitMQ + Exponential Backoff + DLQ và Circuit Breaker; giữ nguyên luồng vận hành thủ công dự phòng cho OCR/AI và đối soát thanh toán. |

## 14.6. Rủi ro vận hành hạ tầng và AI (Operational & AI Risks)

**Bảng 616. Phân tích 14.6. Rủi ro vận hành hạ tầng và AI (Operational & AI Risks)**


| Mã rủi ro | Mô tả rủi ro (Risk Description) | Mức độ | Khả năng | Biện pháp kiểm soát & Giảm thiểu |
| --- | --- | --- | --- | --- |
| RSK-OPS-01 | Chi phí tài nguyên và độ phức tạp vận hành khi chạy đồng thời Apache Kafka, RabbitMQ, nhiều DB PostgreSQL và ~11 Services trên Docker Compose / Ubuntu VPS. | High | Medium | Tối ưu còn 11 Services thay vì 23; dùng Kafka KRaft (không ZooKeeper); phân chia rạch vai trò Broker; chạy trên cùng cụm PostgreSQL logic ban đầu và chuẩn bị hướng dẫn mở rộng theo cấu hình VPS (OPEN). |
| RSK-AI-01 | AI tạo thông tin sai lệch (Hallucination) hoặc bị Prompt Injection qua dữ liệu PR/PDF dẫn đến rò rỉ chéo dữ liệu. | Critical | Medium | AI Service (SVC-11) chỉ đọc dữ liệu qua Internal Scoped Read-Only Tools có chữ ký quyền của user; pgvector lọc cứng tenant_id; Pydantic validate JSON schema; bắt buộc Human-in-the-Loop. |

---

<!-- pdf-page: 506 -->
#### [Trang 506 / 687]

## 14.7. Biện pháp giảm thiểu tổng hợp (Risk Mitigation Plan)

Tổng hợp kế hoạch phòng ngừa và ứng phó rủi ro xuyên suốt các pha dự án Microservices: (1) Kiểm chứng ranh giới Bounded Context, zero cross-service FK và Consumer-Driven Contracts ngay từ Sprint 1; (2) Đưa bộ kiểm thử Tenant Isolation, 24 kịch bản Concurrency/Distributed (TC-CONC-*, TC-DIST-*) và 22 ca bảo mật (SEC-*) vào cổng bắt buộc CI/CD; (3) Giám sát Consumer Lag Kafka, Outbox backlog và cảnh báo DLQ RabbitMQ theo thời gian thực qua Grafana; (4) Áp dụng Human-in-the-Loop tuyệt đối cho AI Service (SVC-11) và luôn giữ luồng vận hành thủ công dự phòng.

## 14.8. Quản lý phiên bản tài liệu (Document Version Control)

Mọi thay đổi đối với tài liệu SRS sau khi ban hành Design Baseline v2.2 phải tuân thủ quy trình Change Request (CR): đánh giá tác động tới Service Boundaries, Database Schema per Service, API Contracts, Dual-Broker Events và Ma trận truy vết (Phụ lục M), tăng số phiên bản theo quy ước Major.Minor và cập nhật bảng Lịch sử thay đổi.

## 14.9. Lịch sử thay đổi (Revision History)

**Bảng 617. Lịch sử sửa đổi tài liệu SRS (Document Revision History)**


| Phiên bản | Ngày cập nhật | Người thực hiện | Tóm tắt nội dung thay đổi | Trạng thái |
| --- | --- | --- | --- | --- |
| 0.1 | 01/12/2026 | BA / SA Team | Thiết lập khung 14 chương và thống nhất phạm vi 23 module. | Draft |
| 0.5 | 05/12/2026 | Architect / DB / Security Team | Mở rộng chi tiết thực thể, 15 ERD, 99 API, 20 kịch bản đồng thời bản đầu và kiểm soát bảo mật AI. | Internal Review |
| 1.0 | 09/12/2026 | Enterprise Review Board | Hoàn thiện 42 Use Case 28 trường, Test Cases nền tảng, toàn bộ sơ đồ UML/BPMN và ma trận truy vết. | Superseded |
| 1.1 | 09/12/2026 | Security & DevOps Team | Bổ sung Chương 15 (Hướng dẫn bảo mật kỹ thuật và triển khai hệ thống), sơ đồ bảo mật (DIAG-SEC-01..07), kiểm thử SEC-*, cập nhật Thuật ngữ và Ma trận truy vết. | Superseded by v2.0 |
| 2.0 | 10/12/2026 | Enterprise & Microservices Architecture Board | Chuyển đổi toàn diện sang Kiến trúc Microservices (Gateway + 11 Services, DB per Service PostgreSQL, RabbitMQ + Kafka KRaft, Saga/Outbox), hoàn thiện kiểm định CSDL (96 thực thể, 24 CONC, 112 TC, 22 SEC, 12 Internal API, 70 sơ đồ) và loại bỏ hoàn toàn mã nguồn mẫu khỏi SRS. | Superseded by v2.1 |

---

<!-- pdf-page: 507 -->
#### [Trang 507 / 687]


| Phiên bản | Ngày cập nhật | Người thực hiện | Tóm tắt nội dung thay đổi | Trạng thái |
| --- | --- | --- | --- | --- |
| 2.1 | 10/12/2026 | Enterprise Architecture & QA Audit Board | Chuẩn hóa 110 Public APIs 1:1 Method/Path, 13 Internal APIs, SAGA-02 -> API-INT-005, Ma trận 5 AI Read Tools (bổ sung API-INT-013), Actor-Scope Resolution, kiểm định sơ đồ SM và cập nhật Appendix M (còn 1 High H-001 & 6 Medium M-001..M-006 xử lý tại v2.2). | Superseded by v2.2 |
| 2.2 | 11/12/2026 (04:19 ICT) | Enterprise Architecture, Security & QA Board | Đóng toàn bộ 1 High (H-001 CHK_QC_SUM_QTY passed + failed = inspected), 6 Medium (M-001 làm mới TOC/LOF/LOT Word, M-002 đăng ký NFR-DR-001 & NFR-AI-002 đủ 19 khía cạnh Ch.9, M-003 chuẩn hóa lịch sử phiên bản PH-SRS-2026-004, M-004 chuẩn hóa hợp đồng X-Tenant-Id & Signed Internal Context qua 3 Portal, M-005 chốt bắt buộc MUST MFA Platform Admin + TC-AUTH-010, M-006 ánh xạ 1-1 SupplierInvoice SM-08 <- > InvoiceMatching ENT-073 + TC-INV-005), 1 Low (L-001 chuẩn hóa mã tham chiếu NFR-OBS-001 tại Chương 15 + ID Lint toàn SRS) nâng lên 115 Test Cases, Việt hóa đồng bộ nhãn toàn bộ sơ đồ, và mở rộng đầy đủ 102 sơ đồ kỹ thuật với 23 State Machine (DIAG-SM-01..DIAG-SM-23 tại Mục 6.2) cùng 23 Sequence Diagram (DIAG-SEQ-01..DIAG-SEQ-23 tại Mục 6.3) bảo đảm 23/23 module đủ cả 2 loại sơ đồ. | Approved (Design Baseline v2.2) |

## 14.10. Phê duyệt tài liệu (Document Approval)

**Bảng 618. Bảng phê duyệt ban hành tài liệu SRS (Document Sign-Off Approval)**


| Vai trò phê duyệt (Approver Role) | Họ và tên / Đại diện | Trạng thái (Status) | Ngày ký duyệt |
| --- | --- | --- | --- |
| Product Owner / Business Sponsor | Đại diện Ban điều hành sản phẩm | Approved (Design Baseline v2.2 – SLO chờ Benchmark) | 11/12/2026 (04:19 ICT) |
| Lead Business & System Analyst | Trưởng nhóm BA / SA | Approved (Design Baseline v2.2) | 11/12/2026 (04:19 ICT) |
| Chief Microservices & Security Architect | Trưởng nhóm Kiến trúc & Bảo mật | Approved (Design Baseline v2.2) | 11/12/2026 (04:19 ICT) |

---

<!-- pdf-page: 508 -->
#### [Trang 508 / 687]


| Vai trò phê duyệt (Approver Role) | Họ và tên / Đại diện | Trạng thái (Status) | Ngày ký duyệt |
| --- | --- | --- | --- |
| QA / QC Lead | Trưởng nhóm Đảm bảo chất lượng | Approved (Design Baseline v2.2 – Chưa thực thi test) | 11/12/2026 (04:19 ICT) |
| Security & DevOps Infrastructure Lead | Trưởng nhóm Bảo mật & Hạ tầng | Approved (Design Baseline v2.2 – Hạ tầng [OPEN]) | 11/12/2026 (04:19 ICT) |

---
