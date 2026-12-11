# Service Dependencies

- **Synchronous Internal REST (`/internal/v1/*`)**: Strictly limited to SRS `API-INT-001..012` (e.g., `SVC-03 -> SVC-07` budget reserve, `SVC-05 -> SVC-03` award allocation, `SVC-07 -> SVC-06` GR authority verification). No multi-hop synchronous chains.
- **Asynchronous Kafka (`ph.*.events`)**: Primary mechanism for cross-context state propagation and CQRS read projections.
- **Asynchronous RabbitMQ (`ex.ph.commands`)**: Primary mechanism for background jobs, email/in-app notifications, OCR, embeddings, and ERP webhooks.
- **Build Dependencies**: Services have zero Gradle compile dependencies on one another; only `backend/build-logic/` convention plugins are shared.
