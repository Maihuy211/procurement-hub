# Testing Guide

- **Backend**: Unit tests, ArchUnit architecture tests, `@WebMvcTest`, `@DataJpaTest` (H2 PostgreSQL-mode + Flyway).
- **Frontend**: Vitest + React Testing Library (`CatalogUnitForm.test.tsx`, `AppRouter.test.tsx`).
- **AI Service**: `pytest` with FastAPI `TestClient` and mocked LLM provider.
- **Contracts**: `tests/contract/validate_contracts.py`.
