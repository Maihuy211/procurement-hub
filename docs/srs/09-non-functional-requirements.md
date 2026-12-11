# Chương 9. Yêu cầu phi chức năng (Non-Functional Requirements)

- **Nguồn tài liệu**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2)
- **Phạm vi trang PDF**: Trang `248` – `259`

---

<!-- pdf-page: 248 -->
#### [Trang 248 / 687]

# CHƯƠNG 9. YÊU CẦU PHI CHỨC NĂNG (NON-FUNCTIONAL REQUIREMENTS)

Chương này xác định toàn bộ yêu cầu phi chức năng trên 19 khía cạnh chất lượng (Mục 9.1–9.19) cho kiến trúc Microservices. Phù hợp quy định phân loại quyết định (Decision Management), mỗi yêu cầu phân biệt rõ trạng thái: [CONFIRMED] (quyết định kiến trúc/quy tắc bắt buộc đã thống nhất), [PROPOSED] (ngưỡng định lượng kỹ thuật đề xuất phục vụ kiểm thử nội bộ, chưa phải cam kết SLA thương mại) và [OPEN] (thông số hạ tầng chờ benchmark ở pha triển khai sau).

## 9.1. Hiệu năng (Performance)

**Bảng 149. Đặc tả phi chức năng NFR-PERF-001 – Hiệu năng phản hồi giao dịch API chuẩn qua API Gateway [PROPOSED Thresholds]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-PERF-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-PERF-001 |
| Tên yêu cầu (Name) | Hiệu năng phản hồi giao dịch API chuẩn qua API Gateway [PROPOSED Thresholds] |
| Mô tả (Description) | Đảm bảo hiệu năng phản hồi giao dịch api chuẩn qua api gateway [proposed thresholds] áp dụng cho các api đọc/lọc danh sách có phân trang, dashboard từ read model và api tạo/cập nhật đi qua nginx + spring cloud gateway trong tải chuẩn. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Backend Tech Lead / Performance QA Lead |
| Điều kiện áp dụng (Applicable Conditions) | Các API đọc/lọc danh sách có phân trang, Dashboard từ Read Model và API tạo/cập nhật đi qua Nginx + Spring Cloud Gateway trong tải chuẩn. |
| Cách đo lường (Measurement Method) | Đo thời gian phản hồi p95 tại API Gateway/Prometheus kết hợp OpenTelemetry Distributed Tracing theo từng Service hop. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Chỉ tiêu đề xuất nội bộ [PROPOSED – chưa chốt SLA vận hành]: p95 <= 500ms cho truy vấn chỉ mục / Dashboard Analytics từ CQRS Read DB và <= 1200ms cho giao dịch đồng bộ xuyên <= 2 services có khóa DB; tuyệt đối tránh chuỗi gọi REST nối tiếp > 2 bước. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử tải (Load Testing) k6 trên Staging có API Gateway + Microservices đầy đủ. |

**Bảng 150. Đặc tả phi chức năng NFR-PERF-002 – Thời gian xử lý tác vụ bất đồng bộ (RabbitMQ) và luồng sự kiện (Kafka) [PROPOSED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-PERF-002 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-PERF-002 |
| Tên yêu cầu (Name) | Thời gian xử lý tác vụ bất đồng bộ (RabbitMQ) và luồng sự kiện (Kafka) [PROPOSED] |
| Mô tả (Description) | Đảm bảo thời gian xử lý tác vụ bất đồng bộ (rabbitmq) và luồng sự kiện (kafka) [proposed] áp dụng cho các tác vụ ocr, gửi email, xuất báo cáo qua rabbitmq và cập nhật read projections / kpi qua apache kafka. |
| Mức ưu tiên (Priority) | Medium |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Backend Tech Lead / Performance QA Lead |

---

<!-- pdf-page: 249 -->
#### [Trang 249 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-PERF-002 |
| --- | --- |
| Điều kiện áp dụng (Applicable Conditions) | Các tác vụ OCR, gửi Email, xuất báo cáo qua RabbitMQ và cập nhật Read Projections / KPI qua Apache Kafka. |
| Cách đo lường (Measurement Method) | Đo thời gian trả HTTP 202 ở API đầu vào, độ trễ tiêu thụ hàng đợi RabbitMQ và Consumer Lag trên Kafka. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [PROPOSED] API kích hoạt tác vụ bất đồng bộ trả HTTP 202 trong <= 2 giây; độ trễ đồng bộ Eventual Consistency mục tiêu p95 <= 5 giây trên mạng nội bộ; kích hoạt cảnh báo khi Consumer Lag > 1,000 messages hoặc độ trễ xử lý > 60 giây (hiệu chỉnh sau benchmark). |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử tích hợp bất đồng bộ với Testcontainers RabbitMQ + Kafka và FastAPI. |

## 9.2. Khả năng mở rộng (Scalability)

**Bảng 151. Đặc tả phi chức năng NFR-SCAL-001 – Khả năng mở rộng độc lập theo từng Microservice [CONFIRMED Architecture / PROPOSED Scaling]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-SCAL-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-SCAL-001 |
| Tên yêu cầu (Name) | Khả năng mở rộng độc lập theo từng Microservice [CONFIRMED Architecture / PROPOSED Scaling] |
| Mô tả (Description) | Đảm bảo khả năng mở rộng độc lập theo từng microservice [confirmed architecture / proposed scaling] áp dụng cho từng java 21 microservice, api gateway, notification/ai workers, kafka partitions và cqrs analytics service. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Enterprise & Cloud Architect / DevOps Lead |
| Điều kiện áp dụng (Applicable Conditions) | Từng Java 21 Microservice, API Gateway, Notification/AI Workers, Kafka Partitions và CQRS Analytics Service. |
| Cách đo lường (Measurement Method) | Kiểm tra thiết kế stateless của service container, chiến lược phân vùng Partition Kafka và tách độc lập Analytics Service khỏi DB giao dịch. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] Mọi Domain Service thiết kế không trạng thái cục bộ (state đặt ở DB riêng hoặc Redis) cho phép nhân bản độc lập từng service (ví dụ nhân bản Procurement/Notification/AI riêng biệt khi cao điểm RFQ mà không cần nhân bản Finance). |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử triển khai multi-replica từng service riêng lẻ trên Docker Compose và kiểm tra phân tải. |

## 9.3. Tính sẵn sàng (Availability)

**Bảng 152. Đặc tả phi chức năng NFR-AVAIL-001 – Tính sẵn sàng, Circuit Breaker và Degraded Mode an toàn [CONFIRMED / PROPOSED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AVAIL-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-AVAIL-001 |
| Tên yêu cầu (Name) | Tính sẵn sàng, Circuit Breaker và Degraded Mode an toàn [CONFIRMED / PROPOSED] |

---

<!-- pdf-page: 250 -->
#### [Trang 250 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AVAIL-001 |
| --- | --- |
| Mô tả (Description) | Đảm bảo tính sẵn sàng, circuit breaker và degraded mode an toàn [confirmed / proposed] áp dụng cho api gateway, 11 domain services, postgresql, redis, rabbitmq, kafka, minio. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Backend Tech Lead / SRE Lead |
| Điều kiện áp dụng (Applicable Conditions) | API Gateway, 11 Domain Services, PostgreSQL, Redis, RabbitMQ, Kafka, MinIO. |
| Cách đo lường (Measurement Method) | Kiểm tra /actuator/health, Resilience4j Circuit Breaker, Timeout Policy và Graceful Shutdown. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Khi AI Service, Notification hoặc Analytics gặp sự cố tạm thời, quy trình mua sắm giao dịch cốt lõi (PR, Approval, PO, GR, Invoice, Payment) tiếp tục hoạt động với Fallback thủ công an toàn; Graceful Shutdown [PROPOSED: 30s] bảo toàn transaction đang mở. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử ngắt từng container phụ thuộc (Chaos/Failure Recovery Testing) trên Staging. |

## 9.4. Độ tin cậy (Reliability)

**Bảng 153. Đặc tả phi chức năng NFR-REL-001 – Độ tin cậy Dual-Broker (RabbitMQ DLQ & Kafka Outbox/DLT) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-REL-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-REL-001 |
| Tên yêu cầu (Name) | Độ tin cậy Dual-Broker (RabbitMQ DLQ & Kafka Outbox/DLT) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo độ tin cậy dual-broker (rabbitmq dlq & kafka outbox/dlt) [confirmed] áp dụng cho mọi lệnh nền rabbitmq (email, ocr, webhook) và toàn bộ luồng sự kiện kafka (sourcing, approval, order, finance, audit). |
| Mức ưu tiên (Priority) | Critical |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Microservices Architect / Backend Lead |
| Điều kiện áp dụng (Applicable Conditions) | Mọi lệnh nền RabbitMQ (Email, OCR, Webhook) và toàn bộ luồng sự kiện Kafka (Sourcing, Approval, Order, Finance, Audit). |
| Cách đo lường (Measurement Method) | Kiểm tra cơ chế outbox_events, processed_events, Manual Ack, Dead Letter Queue (RabbitMQ) và Dead Letter Topic (Kafka). |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 100% sự kiện miền liên service dùng Transactional Outbox bảo đảm không mất sự kiện khi DB commit; mọi Consumer bắt buộc Idempotent qua processed_events; thông điệp lỗi quá số lần Retry đẩy sạch sang DLQ/DLT để xử lý lại an toàn. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử ngắt Broker Kafka/RabbitMQ giữa giao dịch và kiểm thử Consumer crash. |

---

<!-- pdf-page: 251 -->
#### [Trang 251 / 687]

## 9.5. Khả năng bảo trì (Maintainability)

**Bảng 154. Đặc tả phi chức năng NFR-MAINT-001 – Khả năng bảo trì theo Microservices Bounded Context & Clean Architecture [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-MAINT-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-MAINT-001 |
| Tên yêu cầu (Name) | Khả năng bảo trì theo Microservices Bounded Context & Clean Architecture [CONFIRMED] |
| Mô tả (Description) | Đảm bảo khả năng bảo trì theo microservices bounded context & clean architecture [confirmed] áp dụng cho mã nguồn 10 java 21 spring boot microservices và 01 python fastapi ai service. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Chief Software Architect / Tech Lead |
| Điều kiện áp dụng (Applicable Conditions) | Mã nguồn 10 Java 21 Spring Boot Microservices và 01 Python FastAPI AI Service. |
| Cách đo lường (Measurement Method) | Kiểm tra ranh giới Database Ownership (0 cross-DB SQL JOIN/FK), Clean Architecture 4 lớp bên trong mỗi service và API/Event Contract versioning. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 0% truy cập trực tiếp database của service khác; bên trong mỗi service Java bảo đảm Domain Layer sạch không phụ thuộc Spring/Hibernate; hợp đồng REST & Kafka Event được kiểm chứng tương thích ngược bằng Contract Tests. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử ArchUnit nội bộ mỗi service + Consumer-Driven Contract Testing trong CI/CD. |

## 9.6. Khả năng kiểm thử (Testability)

**Bảng 155. Đặc tả phi chức năng NFR-TEST-001 – Khả năng kiểm thử độc lập và tự động hóa (Automated Testability)**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-TEST-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-TEST-001 |
| Tên yêu cầu (Name) | Khả năng kiểm thử độc lập và tự động hóa (Automated Testability) |
| Mô tả (Description) | Đảm bảo khả năng kiểm thử độc lập và tự động hóa (automated testability) áp dụng cho domain layer, application layer, api endpoints và luồng e2e giao diện chính. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | QA/QC Lead / Engineering Leads |
| Điều kiện áp dụng (Applicable Conditions) | Domain Layer, Application Layer, API Endpoints và luồng E2E giao diện chính. |
| Cách đo lường (Measurement Method) | Đo độ phủ Unit Test / Integration Test bằng JaCoCo / Pytest /Vitest và Testcontainers. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Lõi Domain và Application cho các luồng tính ngân sách, đối chiếu 3 bên, phê duyệt và tách PR có thể kiểm thử Unit Test không cần khởi động Web Server hay DB thật; Integration Test chạy tái lập được qua Testcontainers PostgreSQL. |
| Phương pháp kiểm thử (Testing Method) | Thực thi pipeline CI chạy JUnit 5, Mockito, Testcontainers, Vitest và Playwright. |

---

<!-- pdf-page: 252 -->
#### [Trang 252 / 687]

## 9.7. Khả năng sử dụng (Usability)

**Bảng 156. Đặc tả phi chức năng NFR-USAB-001 – Khả năng sử dụng và nhất quán ngôn ngữ giao diện (Usability & UX Consistency)**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-USAB-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-USAB-001 |
| Tên yêu cầu (Name) | Khả năng sử dụng và nhất quán ngôn ngữ giao diện (Usability & UX Consistency) |
| Mô tả (Description) | Đảm bảo khả năng sử dụng và nhất quán ngôn ngữ giao diện (usability & ux consistency) áp dụng cho toàn bộ portal cho buyer, supplier và platform admin. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | UX/UI Lead / Product Owner |
| Điều kiện áp dụng (Applicable Conditions) | Toàn bộ Portal cho Buyer, Supplier và Platform Admin. |
| Cách đo lường (Measurement Method) | Đánh giá theo checklist UI State (Loading, Empty, Error, Success), thông báo lỗi rõ ngữ cảnh và thao tác tối đa cho luồng chính. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | 100% màn hình nhập liệu có validation tức thì, hiển thị thông báo lỗi tiếng Việt rõ nguyên nhân và giữ nguyên dữ liệu người dùng vừa nhập khi gặp lỗi mạng/server. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử giao diện thủ công và tự động bằng Playwright trên desktop (1366x768, 1920x1080) và tablet/mobile responsive. |

## 9.8. Khả năng tiếp cận (Accessibility)

**Bảng 157. Đặc tả phi chức năng NFR-ACC-001 – Khả năng tiếp cận giao diện theo chuẩn WCAG 2.1 AA (Accessibility)**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-ACC-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-ACC-001 |
| Tên yêu cầu (Name) | Khả năng tiếp cận giao diện theo chuẩn WCAG 2.1 AA (Accessibility) |
| Mô tả (Description) | Đảm bảo khả năng tiếp cận giao diện theo chuẩn wcag 2.1 aa (accessibility) áp dụng cho các màn hình chính trên react + shadcn/ui. |
| Mức ưu tiên (Priority) | Medium |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Frontend Lead / QA Lead |
| Điều kiện áp dụng (Applicable Conditions) | Các màn hình chính trên React + shadcn/ui. |
| Cách đo lường (Measurement Method) | Quét tự động bằng axe-core / Lighthouse Accessibility và kiểm tra điều hướng bàn phím. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Độ tương phản văn bản chính >= 4.5:1; toàn bộ form control có <label> / aria-label; có thể điều hướng hoàn chỉnh bằng bàn phím (Tab, Enter, Escape). |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử tự động axe-core tích hợp Playwright. |

## 9.9. Khả năng tương thích (Compatibility)

**Bảng 158. Đặc tả phi chức năng NFR-COMP-001 – Khả năng tương thích trình duyệt và thiết bị (Browser Compatibility)**

Thuộc tính NFR (NFR Attribute) Đặc tả chi tiết – NFR-COMP-001

---

<!-- pdf-page: 253 -->
#### [Trang 253 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-COMP-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-COMP-001 |
| Tên yêu cầu (Name) | Khả năng tương thích trình duyệt và thiết bị (Browser Compatibility) |
| Mô tả (Description) | Đảm bảo khả năng tương thích trình duyệt và thiết bị (browser compatibility) áp dụng cho giao diện web client (buyer portal, supplier portal, admin console). |
| Mức ưu tiên (Priority) | Medium |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Frontend Lead / QA Lead |
| Điều kiện áp dụng (Applicable Conditions) | Giao diện Web Client (Buyer Portal, Supplier Portal, Admin Console). |
| Cách đo lường (Measurement Method) | Chạy kiểm thử E2E trên các trình duyệt phổ biến phiên bản ổn định mới nhất. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | Hoạt động ổn định không vỡ bố cục trên Google Chrome, Microsoft Edge, Mozilla Firefox và Safari (2 phiên bản chính gần nhất) ở độ phân giải từ 1280px trở lên (và responsive >= 375px cho thao tác duyệt nhanh). |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử tương thích đa trình duyệt (Cross-browser testing). |

## 9.10. Khả năng tích hợp (Interoperability)

**Bảng 159. Đặc tả phi chức năng NFR-INT-001 – Khả năng tích hợp chuẩn REST/OpenAPI và Webhook bảo mật (Interoperability)**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-INT-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-INT-001 |
| Tên yêu cầu (Name) | Khả năng tích hợp chuẩn REST/OpenAPI và Webhook bảo mật (Interoperability) |
| Mô tả (Description) | Đảm bảo khả năng tích hợp chuẩn rest/openapi và webhook bảo mật (interoperability) áp dụng cho đặc tả openapi 3.1 nội bộ (/v3/api-docs & swagger ui chỉ mở trên mạng nội bộ/staging, tách biệt khỏi bề mặt nghiệp vụ /api/v1/*), webhook outbound/inbound và xuất dữ liệu. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | API Architect / Integration Lead |
| Điều kiện áp dụng (Applicable Conditions) | Đặc tả OpenAPI 3.1 nội bộ (/v3/api-docs & Swagger UI chỉ mở trên mạng nội bộ/Staging, tách biệt khỏi bề mặt nghiệp vụ /api/v1/*), Webhook outbound/inbound và xuất dữ liệu. |
| Cách đo lường (Measurement Method) | Kiểm tra tuân thủ OpenAPI 3.1, chuẩn JSON ISO-8601 UTC và chữ ký HMAC-SHA256 cho Webhook. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | 100% API nghiệp vụ công khai tuân thủ tiền tố /api/v1/* và lược đồ OpenAPI 3.1; chuẩn tiền tệ DECIMAL, ngày giờ UTC ISO-8601 và Webhook có header chữ ký HMAC-SHA256 + timestamp chống replay. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử hợp đồng API (Contract testing) và xác minh chữ ký Webhook. |

---

<!-- pdf-page: 254 -->
#### [Trang 254 / 687]

## 9.11. Tính toàn vẹn dữ liệu (Data Integrity)

**Bảng 160. Đặc tả phi chức năng NFR-DATA-001 – Tính toàn vẹn dữ liệu tài chính cục bộ và nhất quán phân tán [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-DATA-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-DATA-001 |
| Tên yêu cầu (Name) | Tính toàn vẹn dữ liệu tài chính cục bộ và nhất quán phân tán [CONFIRMED] |
| Mô tả (Description) | Đảm bảo tính toàn vẹn dữ liệu tài chính cục bộ và nhất quán phân tán [confirmed] áp dụng cho toàn bộ database của 11 services (ngân sách, po, nhận hàng, hóa đơn, thanh toán, read projections). |
| Mức ưu tiên (Priority) | Critical |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Database Architect / Finance Tech Lead |
| Điều kiện áp dụng (Applicable Conditions) | Toàn bộ Database của 11 Services (ngân sách, PO, nhận hàng, hóa đơn, thanh toán, Read Projections). |
| Cách đo lường (Measurement Method) | Kiểm tra SQL FK nội bộ (ON DELETE RESTRICT), CHECK constraints, Pessimistic/Optimistic Lock, Saga Compensation và Đối chiếu Snapshot vs REST Verify. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] Mọi biến động trong cùng DB Service chạy trong ACID Transaction với NUMERIC(19,4)/NUMERIC(18,4); giao dịch xuyên service bảo đảm Eventual Consistency bằng Transactional Outbox + Saga Compensation + Idempotency Keys, không có SQLFK xuyên service. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử DB, kiểm thử Saga Partial Failure và Concurrency Stress Test. |

## 9.12. Khả năng phục hồi (Recoverability)

**Bảng 161. Đặc tả phi chức năng NFR-REC-001 – Khả năng sao lưu, phục hồi và Kafka Event Replay [CONFIRMED /PROPOSED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-REC-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-REC-001 |
| Tên yêu cầu (Name) | Khả năng sao lưu, phục hồi và Kafka Event Replay [CONFIRMED /PROPOSED] |
| Mô tả (Description) | Đảm bảo khả năng sao lưu, phục hồi và kafka event replay [confirmed / proposed] áp dụng cho 11 database logic postgresql (kèm db_ai_vector), minio buckets và apache kafka event logs. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Database Architect / DevOps Lead |
| Điều kiện áp dụng (Applicable Conditions) | 11 Database logic PostgreSQL (kèm db_ai_vector), MinIO Buckets và Apache Kafka Event Logs. |
| Cách đo lường (Measurement Method) | Thực hiện diễn tập sao lưu/khôi phục từng Service DB và chạy Kafka Offset Replay dựng lại Analytics Read Model. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] Sao lưu độc lập hoặc đồng bộ theo từng Service DB (WAL PITR) + MinIO replication; [PROPOSED Target] RPO <= 15 phút, RTO <= 2 giờ (chưa ký SLA vận hành); Analytics & Snapshots có khả năng Replay từ Kafka. |

---

<!-- pdf-page: 255 -->
#### [Trang 255 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-REC-001 |
| --- | --- |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử diễn tập Restore Drill và Kafka Replay Test trên Staging. |

## 9.13. Khả năng giám sát (Observability)

**Bảng 162. Đặc tả phi chức năng NFR-OBS-001 – Khả năng giám sát phân tán (Observability, Tracing & Broker Lag) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-OBS-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-OBS-001 |
| Tên yêu cầu (Name) | Khả năng giám sát phân tán (Observability, Tracing & Broker Lag) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo khả năng giám sát phân tán (observability, tracing & broker lag) [confirmed] áp dụng cho nginx, api gateway, 11 microservices, postgresql, redis, rabbitmq và apache kafka. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | SRE / DevOps Infrastructure Lead |
| Điều kiện áp dụng (Applicable Conditions) | Nginx, API Gateway, 11 Microservices, PostgreSQL, Redis, RabbitMQ và Apache Kafka. |
| Cách đo lường (Measurement Method) | Kiểm tra Log JSON tập trung Loki, Metric Prometheus (http_server_requests, kafka_consumer_lag, rabbitmq_dlq_messages, outbox_pending) và Trace đa bước OpenTelemetry. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 100% luồng từ Frontend → Gateway → Downstream Services → RabbitMQ/Kafka → AI Service giữ nguyên X-Correlation-ID & traceparent; Grafana hiển thị tình trạng sức khỏe toàn bộ 11 Services và cả 2 Message Broker. |
| Phương pháp kiểm thử (Testing Method) | Kiểm tra truy vết Distributed Trace đầu cuối và Alerting trên Staging. |

## 9.14. Khả năng kiểm toán (Auditability)

**Bảng 163. Đặc tả phi chức năng NFR-AUD-001 – Khả năng kiểm toán bất biến đa dịch vụ (Distributed Immutable Auditability) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AUD-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-AUD-001 |
| Tên yêu cầu (Name) | Khả năng kiểm toán bất biến đa dịch vụ (Distributed Immutable Auditability) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo khả năng kiểm toán bất biến đa dịch vụ (distributed immutable auditability) [confirmed] áp dụng cho thao tác nghiệp vụ, phê duyệt, truy cập tài liệu và gọi ai trên cả 11 microservices. |
| Mức ưu tiên (Priority) | Critical |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Security Architect / Compliance Lead |
| Điều kiện áp dụng (Applicable Conditions) | Thao tác nghiệp vụ, phê duyệt, truy cập tài liệu và gọi AI trên cả 11 Microservices. |
| Cách đo lường (Measurement Method) | Kiểm tra Outbox sự kiện ph.audit.events tại mọi service và quyền DB Append-only trên bảng phân vùng audit_logs ở db_identity_org. |

---

<!-- pdf-page: 256 -->
#### [Trang 256 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AUD-001 |
| --- | --- |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] Mọi service đều phát AuditEventRecorded qua Outbox -> Kafka ph.audit.events về Identity-Org-Governance; tài khoản ứng dụng chỉ được INSERT/SELECT (tuyệt đối không UPDATE/DELETE), che ẩn hoàn toàn secret/JWT. |
| Phương pháp kiểm thử (Testing Method) | Kiểm thử kiểm toán liên service và quyền DB Append-only (SEC-019). |

## 9.15. Độ tin cậy AI (AI Reliability)

**Bảng 164. Đặc tả phi chức năng NFR-AI-001 – Độ tin cậy và kiểm soát an toàn AI (AI Reliability & Human-in-the-Loop) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AI-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-AI-001 |
| Tên yêu cầu (Name) | Độ tin cậy và kiểm soát an toàn AI (AI Reliability & Human-in-the-Loop) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo độ tin cậy và kiểm soát an toàn ai (ai reliability & human-in-the-loop) [confirmed] áp dụng cho dịch vụ python fastapi ai (svc-11), rabbitmq ocr workers và pgvector. |
| Mức ưu tiên (Priority) | Critical |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | AI Engineering Lead / Security Architect |
| Điều kiện áp dụng (Applicable Conditions) | Dịch vụ Python FastAPI AI (SVC-11), RabbitMQ OCR Workers và pgvector. |
| Cách đo lường (Measurement Method) | Kiểm thử xác thực JSON Schema Pydantic, bộ lọc Prompt Injection và ranh giới Internal Scoped Read-Only Tools. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 100% đầu ra AI có cấu trúc xác thực qua Pydantic; AI Service không kết nối DB nghiệp vụ của service khác; Fallback thủ công tức thì khi LLM/OCR lỗi; 0 công cụ ghi phê duyệt, PO, hợp đồng hoặc thanh toán. |
| Phương pháp kiểm thử (Testing Method) | Bộ test AI Testing (SEC-016..018, Schema Validation & Circuit Breaker). |

## 9.16. Cách ly dữ liệu đa tổ chức (Multi-tenant Isolation)

**Bảng 165. Đặc tả phi chức năng NFR-ISO-001 – Cách ly dữ liệu đa tổ chức xuyên Microservices (Multi-tenant Isolation) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-ISO-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-ISO-001 |
| Tên yêu cầu (Name) | Cách ly dữ liệu đa tổ chức xuyên Microservices (Multi-tenant Isolation) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo cách ly dữ liệu đa tổ chức xuyên microservices (multi-tenant isolation) [confirmed] áp dụng cho api gateway, signed internal context, 11 service databases, redis keys, minio prefixes, pgvector và kafka partitions. |
| Mức ưu tiên (Priority) | Critical |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Security Architect / Chief Architect |

---

<!-- pdf-page: 257 -->
#### [Trang 257 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-ISO-001 |
| --- | --- |
| Điều kiện áp dụng (Applicable Conditions) | API Gateway, Signed Internal Context, 11 Service Databases, Redis Keys, MinIO Prefixes, pgvector và Kafka Partitions. |
| Cách đo lường (Measurement Method) | Kiểm thử xâm nhập chéo Tenant và chéo Supplier qua Gateway lẫn giả mạo gọi trực tiếp vào Downstream Services. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 0% rò rỉ dữ liệu giữa Tenant A và B hoặc giữa Supplier S1 và S2; GW-01 kiểm tra X-Tenant-Id tùy chọn từ Client phải khớp JWT.tenant_id rồi xóa header client trước khi chuyển tiếp; Downstream Service chỉ tin Signed Internal Context và từ chối mọi truy vấn thiếu Tenant Predicate. |
| Phương pháp kiểm thử (Testing Method) | Bộ test Tenant Isolation xuyên service (SEC-006, SEC-007, SEC-021). |

## 9.17. Khả năng mở rộng bảo mật (Security Maintainability)

**Bảng 166. Đặc tả phi chức năng NFR-SEC-001 – Bảo mật vòng đời phụ thuộc, Broker & Container (Security Maintainability) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-SEC-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-SEC-001 |
| Tên yêu cầu (Name) | Bảo mật vòng đời phụ thuộc, Broker & Container (Security Maintainability) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo bảo mật vòng đời phụ thuộc, broker & container (security maintainability) [confirmed] áp dụng cho phụ thuộc java/npm/python, kafka acl/tls, rabbitmq vhost/tls, secrets và container docker. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Security Lead / DevOps Lead |
| Điều kiện áp dụng (Applicable Conditions) | Phụ thuộc Java/npm/Python, Kafka ACL/TLS, RabbitMQ vhost/TLS, Secrets và Container Docker. |
| Cách đo lường (Measurement Method) | Quét lỗ hổng tự động (SAST/SCA/Trivy/Gitleaks) trong GitHub Actions và rà soát cấu hình mạng. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 0 secret plaintext trong Git hoặc Docker image; phân tách mạng nội bộ Docker (internal: true); kích hoạt xác thực riêng cho từng microservice vào Kafka, RabbitMQ, Redis và PostgreSQL. |
| Phương pháp kiểm thử (Testing Method) | Kiểm tra CI/CD Security Scanning & Broker Security Test (SEC-020, SEC-022). |

## 9.18. Quản trị tính sẵn sàng, thứ tự khôi phục và ma trận gián đoạn (Availability SLO and Restore Governance)

**Bảng 167. Đặc tả phi chức năng NFR-DR-001 – Quản trị tính sẵn sàng SLO và phục hồi thảm họa đa dịch vụ (Availability SLO & Restore Governance) [PROPOSED Thresholds / CONFIRMED Governance]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-DR-001 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-DR-001 |

---

<!-- pdf-page: 258 -->
#### [Trang 258 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-DR-001 |
| --- | --- |
| Tên yêu cầu (Name) | Quản trị tính sẵn sàng SLO và phục hồi thảm họa đa dịch vụ (Availability SLO & Restore Governance) [PROPOSED Thresholds /CONFIRMED Governance] |
| Mô tả (Description) | Đảm bảo quản trị tính sẵn sàng slo và phục hồi thảm họa đa dịch vụ (availability slo & restore governance) [proposed thresholds /confirmed governance] áp dụng cho 11 logical postgresql dbs, redis 7, kafka kraft, rabbitmq, minio và chế độ vận hành suy giảm của các dịch vụ lõi p2p. |
| Mức ưu tiên (Priority) | High |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | Infrastructure & DevOps Lead / Product Owner |
| Điều kiện áp dụng (Applicable Conditions) | 11 Logical PostgreSQL DBs, Redis 7, Kafka KRaft, RabbitMQ, MinIO và chế độ vận hành suy giảm của các dịch vụ lõi P2P. |
| Cách đo lường (Measurement Method) | Đo thời gian RPO/RTO thực tế trong diễn tập Restore Drill định kỳ hàng quý, kiểm chứng thứ tự khôi phục 4 bước và Chaos Test ngắt SVC-11 AI / SVC-10 Analytics / Redis. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [PROPOSED Thresholds - chờ Benchmark Staging trước khi ký SLA vận hành]: Availability >= 99.9% luồng P2P lõi, RPO <= 15 phút, RTO <= 2 giờ. [CONFIRMED Governance]: Phục hồi theo đúng thứ tự 4 bước (db_identity_org & Redis -> các DB nghiệp vụ -> Kafka/RabbitMQ & MinIO -> db_analytics/db_ai_vector qua Replay); luồng P2P lõi vận hành 100% thủ công khi AI/Analytics gián đoạn; lưu biên bản Restore Drill hàng quý. |
| Phương pháp kiểm thử (Testing Method) | Diễn tập Restore Drill định kỳ & Chaos Degraded-Mode Testing (NFR-AVAIL-001, NFR-REC-001, TC-DIST-003). |

Chi tiết vận hành cho NFR-DR-001 (lưu ý: các ngưỡng sau là chỉ tiêu thiết kế đề xuất [PROPOSED], KHÔNG phải cam kết SLA vận hành chính thức cho đến khi Product Owner và Operations/Security ký duyệt sau Benchmark hạ tầng [OPEN] trước Production Go-Live): (1) Chỉ tiêu đề xuất [PROPOSED]: Availability >= 99.9% cho luồng P2P lõi, RPO <= 15 phút, RTO <= 2 giờ; (2) Thứ tự khôi phục thảm họa 11 Logical Databases + Hạ tầng: bước 1 PostgreSQL db_identity_org & Redis -> bước 2 db_supplier, db_finance, db_procurement, db_approval, db_order, db_warehouse, db_document, db_notification -> bước 3 Kafka KRaft / RabbitMQ & MinIO -> bước 4 db_analytics & db_ai_vector (có thể tái tạo qua Kafka Replay); (3) Ma trận gián đoạn: nếu SVC-11 AI hoặc SVC-10 Analytics gián đoạn, luồng giao dịch cốt lõi PR -> PO -> GR -> 3-Way Match -> Payment tiếp tục vận hành 100% ở chế độ thủ công; nếu Redis gián đoạn, GW-01 fallback sang API-INT-003; định kỳ kiểm thử diễn tập phục hồi (Restore Drill) theo quý và lưu biên bản bằng chứng.

## 9.19. Quản trị vòng đời mô hình AI và kiểm soát chất lượng (AI Model Lifecycle Governance)

**Bảng 168. Đặc tả phi chức năng NFR-AI-002 – Quản trị vòng đời mô hình AI, kiểm soát hồi quy và quay lui (AI Model Lifecycle Governance) [CONFIRMED]**


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AI-002 |
| --- | --- |
| Mã định danh (NFR ID) | NFR-AI-002 |
| Tên yêu cầu (Name) | Quản trị vòng đời mô hình AI, kiểm soát hồi quy và quay lui (AI Model Lifecycle Governance) [CONFIRMED] |
| Mô tả (Description) | Đảm bảo quản trị vòng đời mô hình ai, kiểm soát hồi quy và quay lui (ai model lifecycle governance) [confirmed] áp dụng cho svc-11 python fastapi ai service, llmprovideradapter, cấu hình model version, system prompt và evaluation dataset. |
| Mức ưu tiên (Priority) | High |

---

<!-- pdf-page: 259 -->
#### [Trang 259 / 687]


| Thuộc tính NFR (NFR Attribute) | Đặc tả chi tiết – NFR-AI-002 |
| --- | --- |
| Chủ sở hữu nghiệm thu (Acceptance Owner) | AI Engineering Lead / Security Architect |
| Điều kiện áp dụng (Applicable Conditions) | SVC-11 Python FastAPI AI Service, LLMProviderAdapter, cấu hình Model Version, System Prompt và Evaluation Dataset. |
| Cách đo lường (Measurement Method) | Kiểm tra khóa phiên bản mô hình (Model Version Pinning), chính sách Zero-Retention tới LLM ngoài, tỷ lệ đạt Pydantic Schema trên bộ Eval hồi quy và thời gian Rollback. |
| Tiêu chí nghiệm thu (Acceptance Criteria) | [CONFIRMED] 100% mô hình LLM/OCR được khóa phiên bản phê duyệt; tuyệt đối không gửi JWT, mật khẩu hay báo giá đối thủ ra LLM thiếu cam kết Zero-Retention; 100% nâng cấp Model/Prompt phải vượt qua Evaluation Dataset (100% Pydantic pass & kháng Prompt Injection SEC-016..SEC-018) và cho phép Rollback tức thì qua LLMProviderAdapter. |
| Phương pháp kiểm thử (Testing Method) | CI/CD AI Regression Evaluation Suite & Adversarial Injection Testing (TC-AI-001..004, SEC-016..018). |

Chi tiết quản trị cho NFR-AI-002: Mọi nhà cung cấp LLM/OCR tích hợp vào SVC-11 phải tuân thủ 3 lớp kiểm soát vòng đời: (1) Khóa phiên bản mô hình (Model Version Pinning) theo danh mục phê duyệt và không gửi dữ liệu mật/JWT/báo giá đối thủ sang LLM ngoài chính sách lưu giữ bằng không (Zero-Retention Policy); (2) Trước khi nâng cấp mô hình hoặc prompt hệ thống, bắt buộc chạy bộ dữ liệu đánh giá hồi quy (Evaluation Dataset) kiểm tra Schema Validity (100% pass Pydantic) và Prompt Injection Resistance (SEC-016..SEC-018); (3) Có cơ chế chuyển đổi/quay lui phiên bản (Rollback) tức thì qua cấu hình LLMProviderAdapter khi tỷ lệ lỗi schema hoặc sai lệch trích xuất tăng vượt ngưỡng.

---
