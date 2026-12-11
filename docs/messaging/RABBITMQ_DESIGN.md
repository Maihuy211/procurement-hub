# RabbitMQ Design

- **Exchange**: `ex.ph.commands` (Direct Exchange), Dead-Letter Exchange `ex.ph.dlx`.
- **Representative Queues**: `q.notifications.inapp` (`cmd.notification.inapp`), `q.notifications.email` (`cmd.notification.email`), `q.notifications.dlq` (`dlq.notifications`), plus `q.ai.ocr.commands`, `q.ai.embedding.jobs`, `q.doc.malware.scan`, `q.webhooks.erp.outbound`, `q.reports.export`.
- **Reliability**: Persistent delivery mode, manual consumer `basicAck` / `basicNack(requeue=false)` to DLQ, consumer idempotency via `processed_events`.
