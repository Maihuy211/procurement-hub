# Database Conventions

- **Engine**: PostgreSQL 16 (`pgvector/pgvector:pg16` in Docker).
- **Migrations**: Flyway (`V{N}__{description}.sql`), `spring.jpa.hibernate.ddl-auto: validate`.
- **Naming**: `snake_case` tables/columns, explicit constraint names (`uq_*`, `chk_*`, `fk_*`, `idx_*`).
- **Timestamps**: Use `TIMESTAMP WITH TIME ZONE` (compatible with both PostgreSQL 16 and H2 PostgreSQL-mode tests).
- **SRS 8-Step Discipline**: `NOT NULL`, `UNIQUE`, internal `ON DELETE RESTRICT` FKs, explicit `CHECK` constraints, Soft Delete / Status-Locked / Append-Only lifecycle separation, and search/cursor pagination indexes.
