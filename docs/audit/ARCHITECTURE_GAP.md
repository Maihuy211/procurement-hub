# ARCHITECTURE_GAP.md — Target Architecture Gap Analysis (SRS v2.2 vs Current Codebase)

- **Audit Date**: `2026-12-11`
- **Target Baseline**: `Procurement_Hub_SRS.pdf` (PH-SRS-2026-004 v2.2 — Chapters 7, 8, 10, 11, 12, 15)
- **Current Baseline**: Extracted `procurement-hub/` repository (built against SRS v2.0 skeleton)

---

## 1. API Gateway (`GW-01`) & Edge Security Gaps

| SRS v2.2 Requirement (Ref) | Current Implementation | Gap / Defect | Severity |
|---|---|---|---|
| **JWT Validation & Redis AuthVersion / Tenant Status / MFA Guard** (Ch. 11.3 Table 364, Ch. 12.5, Ch. 15.4 Table 624, `CONC-017`, `CONC-019`) | `GatewaySecurityConfig.java` permits all `/api/v1/**` (`.permitAll()`). `jjwt` & `spring-boot-starter-data-redis-reactive` are declared in `build.gradle` but unused. | Zero JWT verification, zero Redis `user:auth_ver:{id}` / `tenant:status:{id}` checks, zero `API-INT-003` fallback, zero `mfa_verified=true` enforcement on `/api/v1/platform/**`. | **CRITICAL** |
| **Canonical 3-Portal `X-Tenant-Id` Contract & Signed Internal Context** (Ch. 12.5 Table 382, `SEC-021`) | `CorrelationAndTenantHeaderSanitizerFilter.java` unconditionally deletes `X-Tenant-Id`, `X-User-Id`, `X-Actor-Type`, `X-Internal-Context` before any JWT parse. | Does NOT validate Buyer `X-Tenant-Id == JWT.tenant_id` (`HTTP 403 ERR-PLAT-001`), does NOT block `X-Tenant-Id` spoofing on `/platform/**`, and does NOT mint HMAC-signed `X-Internal-Context` token (`exp <= 60s`). | **CRITICAL** |
| **Canonical Public Route Table** (Appendix G, Ch. 12.2) | `api-gateway/src/main/resources/application.yml` routes `/api/v1/identity/**`, `/organizations/**`, `/audit/**`, `/procurement/**`, `/orders/**`, `/warehouse/**`, `/finance/**`, etc. | Missing SRS paths: `/api/v1/auth/**`, `/roles/**`, `/users/**`, `/platform/**`, `/org/**`, `/audit-logs/**`, `/admin/**`, `/supplier-portal/**`, `/buyer-suppliers/**`, `/catalog/**`, `/purchase-requisitions/**`, `/purchase-plans/**`, `/approval-workflows/**`, `/approval-delegations/**`, `/purchase-orders/**`, `/goods-receipts/**`, `/purchase-returns/**`, `/payment-requests/**`, `/webhooks/**`, `/notification-templates/**`. | **HIGH** |
| **Rate Limiting, CORS, Circuit Breaker** (Ch. 11.3, 15.5, `T06`) | None configured in `api-gateway` or `nginx.conf`. | No Redis `RequestRateLimiter` (HTTP 429), no CORS allowlist, no Resilience4j Circuit Breaker / RFC 7807 `503` fallback, no Nginx TLS 1.3 / CSP / HSTS / `client_max_body_size`. | **HIGH** |

---

## 2. Shared Kernel & Service Internal Architecture Gaps

| SRS v2.2 / Excel Requirement | Current Implementation | Gap / Defect | Severity |
|---|---|---|---|
| **`shared-kernel` Cross-Cutting Technical Library** (`T03`, `T04`) | Does not exist in `backend/` (`settings.gradle` omits it; `ADR-009` rejected shared domain models). | Need a pure technical `shared-kernel` (Signed Internal Context parser/HMAC verifier, `TenantContextHolder`, Correlation ID MDC filter, standard `ERR-*` Error Envelope, `OutboxRelay` with `SKIP LOCKED`, `processed_events` dedup guard, `BaseAuditEntity` soft delete) without violating Bounded Context isolation. | **HIGH** |
| **Downstream Security Enforcement** (`SEC-005`, `SEC-006`, `SEC-021`, Ch. 15.4) | Only `procurement-service` has `FoundationSecurityConfig.java` with `/api/v1/procurement/**` `.permitAll()`. Other 9 services have no security configuration or dependencies. | Downstream services accept unauthenticated calls and trust client-supplied `tenantId` (`CatalogUnitController` accepts `@RequestParam tenantId` and body `tenantId`). Missing Signed Internal Context filter, `@PreAuthorize("hasAuthority('PERM-*')")`, and Domain `ScopeGuard` (`TENANT`/`DEPARTMENT`/`OWN`/`SUPPLIER`). | **CRITICAL** |
| **Error Envelope Standard** (Ch. 11.17, Ch. 12.6 Table 383, Appendix J) | `procurement-service` `GlobalExceptionHandler` returns `{"error":{"code":"ERR-PROC-VALIDATION","message":...,"correlationId":...,"timestamp":...,"details":{...}}}` (HTTP 422). | Schema diverges from SRS 12.6 (`fieldErrors` array vs `details` map) and Appendix J (`ERR-VAL-001` HTTP 400 vs `ERR-PROC-VALIDATION` HTTP 422). Other 9 services lack `GlobalExceptionHandler`. | **MEDIUM** |
| **Transactional Outbox (`FOR UPDATE SKIP LOCKED`)** (Ch. 8.12, 11.10, `CONC-024`, `T04`) | `procurement-service` `OutboxRelayScheduler` queries `findTop50ByStatusOrderByCreatedAtAsc("PENDING")` without row locking; disabled by default (`OUTBOX_RELAY_ENABLED=false`). Other 9 services lack `outbox_events`. | Risk of duplicate relay under multi-replica deployment (`SKIP LOCKED` absent). No centralized `ph.audit.events` emitter (`T28`). | **HIGH** |

---

## 3. Database-per-Service & Data Security Gaps (Ch. 10 & Ch. 15.6)

| SRS v2.2 Requirement | Current Implementation | Gap / Defect | Severity |
|---|---|---|---|
| **96 Entities Across Isolated Logical DBs** (`ENT-001..096`, `T02` 8 MVP DBs vs 11 SRS DBs) | `01-init-databases.sql` creates 11 DBs + 11 roles. In Flyway `V1`: 9 services create only `processed_events`; `SVC-03` creates `catalog_units`, `outbox_events`, `processed_events`. | `catalog_units` diverges from SRS `ENT-032 product_units`. Remaining ~94 business entities, `CHECK` constraints (`CHK_*`), partial unique indexes (`WHERE deleted_at IS NULL`), composite cursor indexes, and Read Projections (`ENT-093..096`) are unimplemented. | **CRITICAL** |
| **Least-Privilege DB Roles & Append-Only Audit Protection** (Ch. 15.6 Table 626, `SEC-019`) | `01-init-databases.sql` runs `CREATE DATABASE ... OWNER ph_svc_XX_app`. | Runtime app roles own their DBs (full DDL privilege, no `migrator` vs `_app` split), no `REVOKE ALL ON SCHEMA public`, no `REVOKE UPDATE, DELETE, TRUNCATE ON audit_logs / budget_transactions / document_access_logs`, no TLS / `scram-sha-512` enforcement. | **HIGH** |
| **MVP 8-DB vs SRS 11-DB Alignment** (`T02` vs `01-init-databases.sql`) | `01-init-databases.sql` initializes all 11 DBs including `db_document`, `db_analytics`, `db_ai_vector`. | Requires documented ADR deciding whether 11-DB init remains superset-compatible with 8-DB MVP runtime or is profiled for MVP vs Phase 2. | **MEDIUM** |

---

## 4. Dual-Broker Messaging & Distributed Saga Gaps (Ch. 8 & Ch. 11.12)

| SRS v2.2 Requirement | Current Implementation | Gap / Defect | Severity |
|---|---|---|---|
| **Kafka KRaft Internal/External Networking & SASL/ACL** (Ch. 15.7, `SEC-022`) | `docker-compose.yml` configures `KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092`. | Other Docker containers cannot reach Kafka via `kafka:9092` (it advertises `localhost`). Plaintext protocol with zero SASL/SCRAM-SHA-512 and zero per-service ACLs. | **CRITICAL** |
| **Kafka Topics, DLT & Event Envelope** (Ch. 11.12 Table 381, Ch. 12.12) | `init-topics.sh` creates 10 `ph.*.events` topics plus only 1 DLT (`ph.sourcing.events.dlt`). `event-envelope.v1.json` has 4 required fields and `schemaVersion: "v1"`. | Missing `.dlt` topics for `ph.identity.events`, `ph.supplier.events`, `ph.approval.events`, `ph.order.events`, `ph.warehouse.events`, `ph.finance.events`, `ph.document.events`, `ph.ai.events`, `ph.audit.events`. Event envelope lacks SRS-mandated `occurredAt`, `correlationId`, `producerService`, `aggregateType`, `aggregateId`, `payload`, and `"1.0"` versioning. `NotificationMessagingListeners` hashes raw key+payload into UUID instead of reading `eventId`. | **HIGH** |
| **RabbitMQ Topology, Retry & Per-Service Auth** (Ch. 11.12 Table 380, `SEC-022`) | `SVC-09` declares `ex.ph.commands`, `q.notifications.inapp`, `q.notifications.email`, `ex.ph.dlx`, `q.notifications.dlq`. Single `ph_mq_user` in `rabbitmq.conf`. | Missing exponential backoff retry (`30s/2m/10m`) before DLQ (`NotificationMessagingListeners` immediately `basicNack(requeue=false)` on any error), missing queues (`q.ai.ocr.commands`, `q.ai.embedding.jobs`, `q.doc.malware.scan`, `q.webhooks.erp.outbound`, `q.reports.export`), missing per-service RabbitMQ credentials & TLS. | **HIGH** |
| **Distributed Sagas (`SAGA-01..04`) & 24 Concurrency Guards** (Ch. 8, Ch. 11.6) | None implemented. | No `SAGA-01` (`RESERVE` + `RELEASE`), `SAGA-02` (`API-INT-005` + `COMMIT` + `RELEASE`), `SAGA-03` (`API-INT-008` + `GRConfirmed`), `SAGA-04`, `Idempotency-Key` persistence, or `SELECT ... FOR UPDATE` hot-row locks. | **CRITICAL** |

---

## 5. Containerization, Network Isolation & Observability Gaps (Ch. 11.18–11.19, Ch. 15.7)

- **Incomplete Docker Compose Stack**: `docker-compose.yml` only brings up `postgres`, `redis`, `rabbitmq`, `kafka`, `minio`, `prometheus`, `loki`, `grafana`, `otel-collector`, and optional `ai-service`. Missing `nginx`, `frontend`, `api-gateway`, and `SVC-01..SVC-10` (violating `T64` one-command compose).
- **Network Isolation Missing (`SEC-020`, Ch. 15.7)**:
  - `data_net` is NOT marked `internal: true`, and Postgres/Redis/RabbitMQ/Kafka/MinIO expose host ports directly in base `docker-compose.yml`.
  - `dmz_public_net` does not exist; `app_net` is unused by Java services.
- **Container Hardening Missing (`CHK-13`, `T64`)**: Java Dockerfiles use `eclipse-temurin:21-jre-alpine` with `COPY build/libs/*.jar` (single-stage Dockerfile requiring external host Gradle build, no multi-stage build, no `-XX:MaxRAMPercentage`, no `cap_drop: [ALL]`, no `no-new-privileges: true`, no memory limits).
- **Observability Wiring Gap (`T30`)**: `prometheus.yml` scrapes `host.docker.internal:8080..8091` instead of container service names; no structured Logback JSON encoder (`logstash-logback-encoder`) or OTel tracing / correlation ID MDC filter exists in Java services yet.

---

## 6. AI Service (`SVC-11`) & AI Harness Trust-Domain Gaps

- **Product AI (`SVC-11`, Phase 2 `F10`)**:
  - Exposes only `/api/v1/ai/health/foundation` and `/api/v1/ai/assist/analyze` (SRS defines `API-AI-001..004`: `/chat`, `/draft-assistant`, `/summarize`, `/analyze`).
  - Lacks Signed Internal Context verification, `db_ai_vector` (`pgvector`) tenant-scoped queries, 5 Internal Scoped Read-Only Tool clients (`API-INT-006/008/011/012/013`), RabbitMQ OCR/embedding consumers, grounded citation enforcement, and comprehensive prompt-injection filtering (`SEC-016..018`).
- **AI Development & Testing Harness (`.harness/`, `tests/`)**:
  - Completely missing (`0` files in `.harness/`). Must be built as a strictly isolated development/QA control plane independent from `SVC-11`.
