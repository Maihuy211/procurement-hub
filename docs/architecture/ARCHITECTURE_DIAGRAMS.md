# Architecture Diagrams

```mermaid
flowchart LR
  FE[React SPA] --> NGINX[Nginx Edge]
  NGINX --> GW[GW-01 API Gateway]
  GW --> SVC1[SVC-01..10 Java Services]
  GW --> AI[SVC-11 FastAPI AI]
  SVC1 --> PG[(PostgreSQL 16 - 11 DBs)]
  SVC1 --> RMQ[(RabbitMQ Commands)]
  SVC1 --> KFK[(Kafka KRaft Events)]
  SVC1 --> MINIO[(MinIO Object Storage)]
  AI --> PG
```
