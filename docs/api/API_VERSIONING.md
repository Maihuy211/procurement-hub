# API Versioning

- Public REST endpoints are prefixed with `/api/v1/<domain>/...`.
- Internal REST endpoints are prefixed with `/internal/v1/...`.
- Backward-compatible additive changes stay within `v1`; breaking changes require a new major path version (`/api/v2/...`) and deprecation schedule.
