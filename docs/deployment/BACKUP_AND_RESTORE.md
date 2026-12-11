# Backup and Restore

- **PostgreSQL**: Logical backups per database (`pg_dump -Fc db_<service>`) + WAL archiving / PITR in production.
- **MinIO**: Bucket versioning & scheduled mirror backups for `ph-contracts`, `ph-quotations`, `ph-invoices`, `ph-documents`, `ph-ai-sources`.
