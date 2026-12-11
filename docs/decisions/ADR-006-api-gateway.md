# ADR-006: API Gateway (`GW-01`) as Unified Edge

- **Status**: Accepted
- **Date**: 2026-12-10
- **Context**: Clients must not route directly to internal microservices or spoof tenant headers.
- **Decision**: Use Spring Cloud Gateway (`backend/api-gateway/`) to route `/api/v1/**`, propagate `X-Correlation-Id`, and strip untrusted `X-Tenant-Id` / `X-User-Id` / `X-Internal-Context` headers.
- **Alternatives Considered**: Nginx-only routing without header sanitization (rejected due to weaker JWT/Redis `auth_version` integration).
- **Consequences**: Centralized edge security without putting domain business logic in the Gateway.
- **Related Decisions**: ADR-002.
