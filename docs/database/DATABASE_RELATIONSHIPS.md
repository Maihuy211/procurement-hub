# Cross-Service Database Relationships

Because Procurement Hub enforces **Database per Service**, cross-service references use logical UUID identifiers (e.g., `tenant_id`, `identity_user_id`, `po_id`) rather than database-level foreign keys.

Consistency across service boundaries is maintained via:
- Synchronous Internal APIs (`API-INT-001..012`) when immediate validation/reservation is required.
- Transactional Outbox + Apache Kafka events (`ph.*.events`) + Read Projections (`ENT-093..096`) for asynchronous state synchronization.
