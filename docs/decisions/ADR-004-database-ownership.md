# ADR-004: Database per Service Ownership on PostgreSQL 16

- **Status**: Accepted (Confirmed by SRS v2.0)
- **Date**: 2026-12-10
- **Context**: Services must never query or join tables belonging to another service.
- **Decision**: Partition a PostgreSQL 16 cluster (`pgvector/pgvector:pg16`) into 11 isolated Logical Databases (`db_identity_org`..`db_ai_vector`) with least-privilege roles (`ph_svc_01_app`..`ph_svc_11_app`) and service-owned Flyway migrations.
- **Alternatives Considered**: Shared schema with Row-Level Security (superseded by SRS v2.0).
- **Consequences**: Zero cross-service SQL foreign keys; cross-service state uses Internal APIs or Kafka events.
- **Related Decisions**: ADR-002, ADR-005.
