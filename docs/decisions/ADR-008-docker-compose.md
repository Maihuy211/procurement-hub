# ADR-008: Docker Compose for Initial Development & Deployment

- **Status**: Accepted
- **Date**: 2026-12-10
- **Context**: Local development and initial staging need reproducible startup of 5 infra engines + observability stack without premature Kubernetes complexity.
- **Decision**: Use `docker-compose.yml` with separate `data_net`, `app_net`, and `obs_net` networks, health checks, persistent volumes, and an optional `apps` profile.
- **Alternatives Considered**: Kubernetes manifests from Day 1 (deferred per SRS v2.0).
- **Consequences**: Fast reproducible local bring-up while keeping service Dockerfiles Kubernetes-ready.
- **Related Decisions**: ADR-001, ADR-004.
