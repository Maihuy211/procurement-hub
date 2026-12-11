# ADR-002: Microservices Architecture from Initial Design

- **Status**: Accepted (Confirmed by SRS v2.0)
- **Date**: 2026-12-10
- **Context**: SRS v2.0 specifies 11 bounded-context microservices (`SVC-01..SVC-11`) plus `GW-01` API Gateway.
- **Decision**: Implement Microservices Architecture from Day 1, with `MOD-03` (Organization) inside `SVC-01` (`identity-org-service`) and `MOD-09` (Approval) as `SVC-04` (`approval-service`) per SRS Table 165.
- **Alternatives Considered**: Modular Monolith (rejected by SRS v2.0 confirmed decision).
- **Consequences**: Independent deployment and data ownership; requires Transactional Outbox, idempotent consumers, and contract governance.
- **Related Decisions**: ADR-001, ADR-004, ADR-005.
