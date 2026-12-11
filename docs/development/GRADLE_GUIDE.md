# Gradle Guide

- Uses Gradle Groovy DSL (`build.gradle`, `settings.gradle`, `gradle.properties`) and `gradle/libs.versions.toml`.
- Convention plugins in `backend/build-logic/` standardize Java 21 compilation (`--release 21`), UTF-8, JUnit 5, Spring Boot, and ArchUnit without cross-service compile coupling.
