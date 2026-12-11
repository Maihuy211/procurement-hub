# Apache Kafka Design

- **Topics (SRS Table 376)**: `ph.identity.events`, `ph.supplier.events`, `ph.sourcing.events`, `ph.approval.events`, `ph.order.events`, `ph.warehouse.events`, `ph.finance.events`, `ph.document.events`, `ph.ai.events`, `ph.audit.events`.
- **Partition Key**: `tenant_id` (or `supplier_id` for `ph.supplier.events`) to guarantee per-tenant ordering.
- **Outbox**: Application-level `outbox_events` table polled by service relay schedulers.
- **Idempotency**: Every consumer records `(event_id, consumer_group)` in `processed_events`.
