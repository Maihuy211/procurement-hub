# API Gateway (`GW-01`)

- **Role**: Unified edge entry point for all client traffic (`/api/v1/**`).
- **SRS Mapping**: `GW-01`, `SEC-021` (Gateway Bypass & Header Spoofing Protection).
- **Responsibilities**:
  - Route traffic to `SVC-01..SVC-11`.
  - Generate/propagate `X-Correlation-Id`.
  - Strip untrusted client `X-Tenant-Id`, `X-User-Id`, `X-Actor-Type`, and `X-Internal-Context` headers before forwarding.
  - Integrate with Redis for rate limiting and JWT `auth_version` checks.
- **Build & Test**: `../gradlew :api-gateway:test`
