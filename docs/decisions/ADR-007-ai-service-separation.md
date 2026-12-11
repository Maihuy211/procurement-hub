# ADR-007: Independent Python FastAPI AI Service (`SVC-11`)

- **Status**: Accepted
- **Date**: 2026-12-10
- **Context**: AI/OCR/LLM workloads evolve rapidly on Python tooling and must never bypass human approval rules.
- **Decision**: Isolate AI capabilities inside `ai-service/` (Python + FastAPI + Pydantic) with replaceable `LLMProvider` adapters and strict advisory-only guardrails.
- **Alternatives Considered**: Embedding LLM calls inside Java services (rejected due to ecosystem mismatch and coupling).
- **Consequences**: Clean API boundary; zero procurement business ownership inside `ai-service`.
- **Related Decisions**: ADR-002, ADR-009.
