# PROJECT_STRUCTURE.md — Procurement Hub Monorepo

This document reflects the actual implemented repository structure under `procurement-hub/`.

## Top-Level Directories

### `.harness/`
- **Purpose**: Reserved placeholder for the future AI Development Harness phase.
- **Contents**: Intentionally **EMPTY** (contains 0 files).
- **Restrictions**: Do not treat as a microservice or add temporary workflow/harness scripts.

### `backend/`
- **Purpose**: Java 21 + Spring Boot 3.4.1 microservices workspace orchestrated with Gradle 9.9.3 Groovy DSL.
- **Contains**: `settings.gradle`, `build.gradle`, `gradle.properties`, `gradlew`, `gradlew.bat`, `gradle/libs.versions.toml`, `build-logic/`, `api-gateway/`, and `services/`.
- **Restrictions**: No cross-service Gradle project dependencies; no `pom.xml` or `*.kts` files.

### `backend/build-logic/`
- **Purpose**: Gradle Convention Plugins (`procurement.java-conventions.gradle`, `procurement.spring-service-conventions.gradle`).
- **Responsibilities**: Standardize Java 21 (`--release 21`), UTF-8, JUnit 5, Spring Boot BOM, and ArchUnit across services.

### `backend/api-gateway/` (`GW-01`)
- **Purpose**: Unified Spring Cloud Gateway edge router.
- **Responsibilities**: Route `/api/v1/**`, inject/propagate `X-Correlation-Id`, strip untrusted `X-Tenant-Id`/`X-User-Id`/`X-Internal-Context` headers (`CorrelationAndTenantHeaderSanitizerFilter`).

### `backend/services/<service-name>/` (`SVC-01..SVC-10`)
Includes `identity-org-service`, `supplier-service`, `procurement-service`, `approval-service`, `order-service`, `warehouse-service`, `finance-service`, `document-service`, `notification-service`, and `analytics-service`.
Each service owns its `build.gradle`, `Dockerfile`, `README.md`, `src/main/resources/application.yml`, `src/main/resources/db/migration/V1__init_*_foundation.sql`, and 4-layer Clean Architecture packages:
- **`domain/`**: Entities, Value Objects, Repository Ports. Zero Spring, JPA, Kafka, or RabbitMQ imports (enforced by ArchUnit `CleanArchitectureTest`).
- **`application/`**: Use cases, commands/queries, service-boundary transactions (`RegisterCatalogUnitUseCase`, `IdempotentNotificationDispatcher`).
- **`infrastructure/`**: JPA entities/adapters, Flyway migrations, Kafka/RabbitMQ messaging adapters (`OutboxRelayScheduler`, `NotificationMessagingListeners`), Spring Security config.
- **`presentation/`**: REST controllers, Jakarta-validated DTOs, `GlobalExceptionHandler` returning standard `ERR-*` error envelopes.

### `frontend/`
- **Purpose**: Feature-based React 18 + TypeScript + Vite SPA.
- **Contains**:
  - `src/app/`: `router/` (`AppRouter.tsx`), `providers/` (`AppProviders.tsx`), `layouts/` (`AppLayout.tsx`).
  - `src/features/`: `authentication/`, `dashboard/`, `organizations/`, `suppliers/`, `procurement-requests/` (representative `CatalogUnitForm`, `catalogUnitSchema`, `useCatalogUnits`, `ProcurementUnitsPage`), `sourcing/`, `quotations/`, `purchase-orders/`, `contracts/`, `warehouse/`, `finance/`, `approvals/`, `reports/`, `ai-assistant/`.
  - `src/components/`: `ui/` (`Button.tsx`), `common/`, `forms/`.
  - `src/services/`: `apiClient.ts` (centralized fetch wrapper with `X-Correlation-Id` and `ApiRequestError`).

### `ai-service/` (`SVC-11`)
- **Purpose**: Independent Python + FastAPI + Pydantic v2 AI advisory service.
- **Contains**: `app/api/routes.py`, `app/core/config.py`, `app/models/schemas.py`, `app/integrations/llm_provider.py`, `tests/test_ai_foundation.py`, `Dockerfile`, `requirements.txt`, `pyproject.toml`.
- **Restrictions**: Strictly advisory; blocked from autonomous approvals or payments.

### `contracts/`
- **Purpose**: Centralized API & messaging contracts (`openapi/`, `asyncapi/`, `events/`, `schemas/`).

### `infrastructure/` & `docker-compose.yml` & `scripts/`
- **Purpose**: Reproducible local & staging infrastructure (`postgres/init/01-init-databases.sql` for 11 Logical DBs + `pgvector`, `redis/`, `rabbitmq/`, `kafka/`, `minio/`, `nginx/`, `monitoring/` for Prometheus/Loki/Grafana/OTel).

### `tests/`
- **Purpose**: Cross-cutting `contract/validate_contracts.py` plus `integration/`, `e2e/`, `performance/` foundations.

### `.github/workflows/`
- **Purpose**: Path-filtered monorepo CI pipeline (`ci-monorepo.yml`).

### `docs/`
- **Purpose**: Architecture, Database, API, Messaging, Security, Deployment, Development documentation and `decisions/ADR-001..ADR-009`.
