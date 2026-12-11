# Procurement Hub — Base Project Monorepo

Enterprise B2B Procurement Management System (**PH**) — Production-oriented Microservices Monorepo foundation aligned with `Procurement_Hub_SRS.docx` (v2.0).

## Technology Stack
- **Backend**: Java 21, Spring Boot 3.4.1, Spring Cloud Gateway 2024.0.0, Spring Data JPA, Spring Security, Flyway, Gradle 9.9.3 (Groovy DSL + Convention Plugins)
- **Frontend**: React 18.3, TypeScript 5.6, Vite 6, Tailwind CSS, React Router, TanStack Query, React Hook Form, Zod, Recharts, Vitest
- **AI Service**: Python 3.12+, FastAPI, Pydantic v2, pytest
- **Data & Messaging**: PostgreSQL 16 + `pgvector` (Database per Service: 11 Logical DBs), Redis 7, RabbitMQ 3.13, Apache Kafka 3.8 (KRaft), MinIO
- **Observability**: Prometheus, Grafana, Loki, OpenTelemetry Collector
- **CI/CD**: GitHub Actions path-filtered monorepo pipeline (`.github/workflows/ci-monorepo.yml`)

## Prerequisites
- JDK 21+ (on Windows, ensure `JAVA_HOME` points to a valid JDK such as `C:\Program Files\Java\jdk-23`; Gradle compiles with `--release 21`)
- Node.js 22+ & npm 10+
- Python 3.11+
- Docker & Docker Compose v2+

## Quick Start
1. **Environment**:
   ```powershell
   Copy-Item .env.example .env
   ```
2. **Infrastructure (PostgreSQL 11 DBs, Redis, RabbitMQ, Kafka, MinIO, Observability)**:
   ```powershell
   .\scripts\up-infra.ps1
   .\scripts\health-check.ps1
   ```
3. **Backend Build & Test**:
   ```powershell
   cd backend
   .\gradlew.bat test
   .\gradlew.bat :services:procurement-service:test
   ```
4. **Frontend Typecheck, Test & Build**:
   ```powershell
   cd frontend
   npm install
   npm run typecheck
   npm test
   npm run build
   ```
5. **AI Service Tests**:
   ```powershell
   cd ai-service
   .\.venv\Scripts\python.exe -m pytest -v
   ```
6. **Contract Validation**:
   ```powershell
   .\ai-service\.venv\Scripts\python.exe tests\contract\validate_contracts.py
   ```

## Documentation Index
- [PROJECT_STRUCTURE.md](./PROJECT_STRUCTURE.md)
- [BASE_PROJECT_STATUS.md](./BASE_PROJECT_STATUS.md)
- Architecture: [docs/architecture/SYSTEM_ARCHITECTURE.md](./docs/architecture/SYSTEM_ARCHITECTURE.md)
- Database: [docs/database/DATABASE_OWNERSHIP.md](./docs/database/DATABASE_OWNERSHIP.md)
- Messaging: [docs/messaging/MESSAGING_ARCHITECTURE.md](./docs/messaging/MESSAGING_ARCHITECTURE.md)
- Security: [docs/security/SECURITY_ARCHITECTURE.md](./docs/security/SECURITY_ARCHITECTURE.md)
- ADRs: [docs/decisions/](./docs/decisions/)
