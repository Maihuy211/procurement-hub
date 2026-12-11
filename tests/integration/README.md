# Cross-Service Integration Tests

Houses Testcontainers / Docker Compose cross-service integration suites verifying:
- `GW-01` -> `SVC-03` header sanitization and routing.
- `SVC-03` Transactional Outbox -> Kafka `ph.sourcing.events` -> `SVC-09` idempotent consumption.
- `SVC-03` -> RabbitMQ `ex.ph.commands` -> `SVC-09` `q.notifications.inapp` + DLQ handling.
