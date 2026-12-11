# Docker Compose Guide

- Start core infrastructure (PostgreSQL 16 + pgvector, Redis 7, RabbitMQ 3.13, Kafka KRaft 3.8, MinIO, Prometheus, Loki, Grafana, OpenTelemetry Collector): `.\scripts\up-infra.ps1`
- Check container status/health: `.\scripts\health-check.ps1`
- Stop infrastructure: `.\scripts\down-infra.ps1`
- Include application containers using `--profile apps`.
