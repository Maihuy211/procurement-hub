# EXISTING_ARCHITECTURE_AUDIT.md

- **Audit Date**: `2026-12-11`
- **Task ID**: `UH-001` (Stage A — Existing Architecture Audit)
- **Authoritative Baseline**: `Procurement_Hub_SRS.pdf` v2.2 (`PH-SRS-2026-004`) + [DECISION_LOG.md](../architecture/DECISION_LOG.md) (`DEC-001`–`DEC-007`)
- **Detailed Gap Reference**: [ARCHITECTURE_GAP.md](./ARCHITECTURE_GAP.md), [SRS_GAP.md](./SRS_GAP.md), [LEGACY_TO_CANONICAL_MAPPING.md](../architecture/LEGACY_TO_CANONICAL_MAPPING.md)

---

## 1. Component-by-Component Implementation Reality

| Component | Target Role (SRS v2.2) | Current Status | Verified Source Evidence |
|---|---|---|---|
| `backend/build-logic/` & `gradlew.bat` | Java 21 + Spring Boot `3.4.1` build system | **BROKEN** | `gradlew.bat` corrupts Unicode `Tài liệu` via `%~dp0`; extracted `build-logic/build/` & `backend/**/.gradle/` hold `ReadOnly`/`ReparsePoint` flags failing `:build-logic:extractPluginRequests`. |
| `backend/shared-kernel/` | Cross-cutting technical infra (`DEC-003`) | **MISSING** | Absent from `backend/` and `settings.gradle`. |
| `backend/api-gateway/` (`GW-01`) | Public edge router, JWT + Redis auth_ver + MFA check, Signed Internal Context HMAC, Rate Limiting | **PARTIAL** | Only `CorrelationAndTenantHeaderSanitizerFilter` + 1 unit test (`GatewaySecurityConfig` permits all `/api/v1/**`; v2.0 routes). `jjwt` and `data-redis-reactive` declared but unused. |
| `backend/services/procurement-service/` (`SVC-03`) | `MOD-06/07/08/10/11/12` (Catalog, PR, RFQ, Quote, Eval/Award) | **PARTIAL** | Only representative `CatalogUnit` entity/CRUD using legacy `catalog_units` table (vs `ENT-032 product_units`), legacy `/api/v1/procurement/units` route (vs `API-CAT-003 /api/v1/catalog/units`), `.permitAll()`, client-passed `tenantId`, legacy `ERR-PROC-VALIDATION`, and `OutboxRelayScheduler` without `SKIP LOCKED`. |
| `backend/services/notification-service/` (`SVC-09`) | `MOD-19` Notifications (`API-NOTI-001..004`, templates, email/in-app dispatch, retry/DLQ) | **PARTIAL** | RabbitMQ topology (`ex.ph.commands`, `q.notifications.*`, `ex.ph.dlx`) + H2 `processed_events` dedup test (`IdempotentNotificationDispatcherTest`); synthesizes `eventId` via MD5 instead of parsing SRS `EventEnvelope`, immediate `basicNack` without backoff retry. |
| `backend/services/identity-org-service` (`SVC-01`) | `MOD-01/02/03/23` Auth, MFA (`DEC-005`), Tenant, Org, Audit | **PARTIAL (Skeleton)** | `IdentityOrgServiceApplication`, `FoundationHealthController`, `V1` (`processed_events` 6 lines), `CleanArchitectureTest` (empty layers permitted). |
| `backend/services/supplier-service` (`SVC-02`) | `MOD-05` (+ `MOD-20` in `F10`) | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `backend/services/approval-service` (`SVC-04`) | `MOD-09` Approval Engine | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `backend/services/order-service` (`SVC-05`) | `MOD-13` PO (`+ MOD-14` in `F10`) | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `backend/services/warehouse-service` (`SVC-06`) | `MOD-15` GR & QC (`CHK_QC_SUM_QTY`) | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `backend/services/finance-service` (`SVC-07`) | `MOD-04/16/17` Budget, 3-Way Match, Payment | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `backend/services/document-service` (`SVC-08`) | `MOD-18` (Phase 2 `F10`; minimal MinIO upload/download permitted in MVP via `DEC-002`) | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `backend/services/analytics-service` (`SVC-10`) | `MOD-21` Analytics (Phase 2 `F10`) | **PARTIAL (Skeleton)** | Same 3-file + 6-line SQL skeleton. |
| `ai-service/` (`SVC-11`) | `MOD-22` AI Procurement Assistant (Phase 2 `F10`, independent trust domain from `.harness`) | **PARTIAL** | FastAPI skeleton with `MockLLMProvider`, `/api/v1/ai/assist/analyze` (v2.0 route vs `API-AI-001..004`), `3` pytest cases passing. No `db_ai_vector` or 5 Internal Scoped Tools. |
| `frontend/` | React 18 Buyer/Supplier Dual Portal | **PARTIAL** | `AppLayout`, `DashboardPage`, `ProcurementUnitsPage` calling `/procurement/units` with `DEFAULT_DEV_TENANT`. `3` Vitest unit tests + `tsc` + `vite build` pass. `12` feature directories empty. |
| `contracts/` | OpenAPI 3.1 (`110+13`), AsyncAPI, SRS Error/Event Envelopes | **PARTIAL** | Outdated `v1` schemas (`details` vs `fieldErrors`, `"v1"` + 4 fields vs `"1.0"` + 10 fields). |
| `infrastructure/` & `docker-compose.yml` | 11 DBs (`_migrator` + `_app`), Kafka KRaft SASL/ACL, RabbitMQ, Redis, MinIO, Nginx, Monitoring | **PARTIAL** | `01-init-databases.sql` grants full `OWNER` to `_app` roles; `kafka` advertises `localhost:9092`; `init-topics.sh` lacks 9 `.dlt` topics; `data_net` lacks `internal: true`; `docker-compose.yml` omits `GW-01`, `SVC-01..10`, `frontend`, `nginx`. |

---

## 2. Boundary & Security Observations

1. **Cross-Service Database Isolation**: Verified `0` cross-service SQL foreign keys in existing `V1__*.sql` migrations (only `processed_events` and legacy `catalog_units` exist). `ArchUnit` rules exist per service but use `.allowEmptyShould(true)`.
2. **Gateway Bypass Risk (Current State)**: Because downstream services currently have no `SignedInternalContext` HMAC filter and `procurement-service` exposes `/api/v1/procurement/**` with `.permitAll()` + client-supplied `tenantId`, direct traffic bypassing `GW-01` is unguarded until Stage C (`shared-kernel`) + `F02` Gateway hardening.
3. **Architecture Decisions Baseline**: Resolved conflicts (`CONF-001`–`CONF-014`) are codified in [DECISION_LOG.md](../architecture/DECISION_LOG.md). Any newly uncovered business-architecture mismatch in Stage B/C must be logged rather than silently patched.
