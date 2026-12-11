# ADR-001: Monorepo Strategy

- **Status**: Accepted
- **Date**: 2026-12-10
- **Context**: Procurement Hub spans 10 Java microservices, Spring Cloud Gateway, React SPA, Python FastAPI AI service, shared contracts, infrastructure, and docs.
- **Decision**: Use a unified Monorepo while keeping each service's source, domain model, migrations, build file, tests, and Dockerfile independent.
- **Alternatives Considered**: Multi-repo per service (rejected due to contract drift and high coordination overhead in early phases).
- **Consequences**: Centralized CI/CD path filtering and consistent tooling without collapsing microservices into a monolith.
- **Related Decisions**: ADR-002, ADR-003.
