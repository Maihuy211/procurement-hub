# ADR-009: Centralized Contract Governance

- **Status**: Accepted
- **Date**: 2026-12-10
- **Context**: Independent services and Frontend/AI consumers require versioned REST, event, and error schemas without sharing domain entity JARs.
- **Decision**: Centralize OpenAPI, AsyncAPI, event payloads, and JSON schemas under `contracts/` and validate them via `tests/contract/validate_contracts.py` in CI.
- **Alternatives Considered**: Shared domain model library across services (rejected to avoid tight coupling).
- **Consequences**: Backward-compatible contract evolution with automated CI validation.
- **Related Decisions**: ADR-002, ADR-005, ADR-007.
