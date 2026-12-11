# Coding Standards

- **Java**: Clean Architecture (`domain`, `application`, `infrastructure`, `presentation`), enforced by ArchUnit.
- **TypeScript**: `strict: true`, feature-based organization, Zod + React Hook Form at boundaries, TanStack Query for server state.
- **Python**: Pydantic v2 validation, provider abstraction (`LLMProvider`), never place procurement business ownership in `ai-service`.
