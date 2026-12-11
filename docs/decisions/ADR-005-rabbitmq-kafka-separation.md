# ADR-005: Dual-Broker Separation (RabbitMQ vs Apache Kafka)

- **Status**: Accepted (Confirmed by SRS v2.0)
- **Date**: 2026-12-10
- **Context**: Procurement Hub requires both retryable task queues and replayable domain event streams.
- **Decision**: Use RabbitMQ (`ex.ph.commands`) strictly for background jobs, notifications, OCR, and webhooks; use Apache Kafka KRaft (`ph.*.events`) strictly for durable domain events, projections, and centralized audit (`ph.audit.events`).
- **Alternatives Considered**: Single-broker RabbitMQ or Kafka-only (rejected per SRS v2.0).
- **Consequences**: Clear governance; requires application-level Transactional Outbox and `processed_events` consumer deduplication.
- **Related Decisions**: ADR-002, ADR-004, ADR-009.
