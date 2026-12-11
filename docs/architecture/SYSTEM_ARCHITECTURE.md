# System Architecture

Procurement Hub is an Enterprise B2B SaaS Procurement Management Platform built on **Microservices Architecture** with **Database per Service**, **API Gateway**, **Dual-Broker Messaging (RabbitMQ + Apache Kafka)**, and an independent **Python FastAPI AI Service**.

## Core Components
- **Edge & Gateway**: Nginx Reverse Proxy -> `GW-01` Spring Cloud Gateway (`backend/api-gateway/`).
- **10 Java Microservices (`SVC-01..SVC-10`)**: Independent Spring Boot services under `backend/services/` following 4-layer Clean Architecture (`domain`, `application`, `infrastructure`, `presentation`).
- **AI Service (`SVC-11`)**: Python + FastAPI under `ai-service/` providing strictly advisory intelligence (never autonomous approval/payment execution).
- **Frontend SPA**: Feature-based React + TypeScript application under `frontend/`.
- **Data & Storage**: PostgreSQL 16 cluster partitioned into 11 isolated Logical Databases + least-privilege roles (`ph_svc_01_app..ph_svc_11_app`), Redis 7 cache/rate-limiting, MinIO private object storage.
- **Observability**: Prometheus + Loki + Grafana + OpenTelemetry Collector.
