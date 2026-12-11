# ADR-003: Gradle Groovy DSL with Convention Plugins

- **Status**: Accepted
- **Date**: 2026-12-10
- **Context**: Multi-service Java 21 + Spring Boot builds require shared standards without cross-service compile coupling.
- **Decision**: Use Gradle Groovy DSL (`build.gradle`, `settings.gradle`, `gradle.properties`), `libs.versions.toml`, and `build-logic/` convention plugins.
- **Alternatives Considered**: Maven (`pom.xml`) or Kotlin DSL (`*.kts`) (rejected per project constraints).
- **Consequences**: Consistent Java 21 (`--release 21`), JUnit 5, and ArchUnit enforcement across all 11 backend subprojects.
- **Related Decisions**: ADR-001, ADR-002.
