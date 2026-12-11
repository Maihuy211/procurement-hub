# Messaging Architecture (Dual-Broker: RabbitMQ + Apache Kafka)

Procurement Hub separates messaging responsibilities strictly per SRS Section 11.12:
- **RabbitMQ**: Asynchronous commands, background jobs, email/in-app notifications, OCR/embedding tasks, malware scans, ERP webhooks, report exports.
- **Apache Kafka (KRaft)**: Durable domain event streaming, cross-service state distribution, CQRS read projections, analytics pipelines, and event replay.

Never duplicate the same message across both brokers without an explicit architectural requirement.
