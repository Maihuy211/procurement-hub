# Security Architecture

- **Defense in Depth**: Nginx Edge -> `GW-01` API Gateway -> Service-level Spring Security -> PostgreSQL Least-Privilege Roles -> MinIO Private Buckets.
- **Never Trust Client Input**: `GW-01` strips incoming `X-Tenant-Id`, `X-User-Id`, `X-Actor-Type`, and `X-Internal-Context` headers (`CorrelationAndTenantHeaderSanitizerFilter`).
- **AI Guardrails**: `SVC-11` (`ai-service`) is strictly advisory and blocks autonomous approval/payment instructions.
