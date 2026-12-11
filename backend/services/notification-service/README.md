# Notification Service (`SVC-09`)

- **Owned Modules (SRS)**: `MOD-19` (Notification Management).
- **Database Ownership**: `db_notification` (PostgreSQL 16, least-privilege role `ph_svc_09_app`).
- **Messaging**:
  - RabbitMQ Consumer (`q.notifications.inapp`, `q.notifications.email`) with Manual Ack and Dead-Letter Queue (`q.notifications.dlq`).
  - Kafka Consumer (`ph.sourcing.events`, `cg-notification-sourcing`) with idempotent `processed_events` deduplication.
- **Commands**: `../../gradlew :services:notification-service:test`
