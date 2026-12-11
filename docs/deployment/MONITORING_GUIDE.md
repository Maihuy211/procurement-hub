# Monitoring Guide

- **Prometheus**: Scrapes `/actuator/prometheus` (`http://localhost:9090`).
- **Grafana**: Pre-provisioned datasources & overview dashboard (`http://localhost:3001`).
- **Loki**: Log aggregation (`http://localhost:3100`).
- **OpenTelemetry Collector**: OTLP gRPC (`4317`) and HTTP (`4318`).
