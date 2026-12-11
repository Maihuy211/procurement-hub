# Error Handling

All backend services return the standard error envelope defined in `contracts/schemas/error-envelope.v1.json`:

```json
{
  "error": {
    "code": "ERR-PROC-VALIDATION",
    "message": "Request validation failed",
    "correlationId": "uuid",
    "timestamp": "2026-12-10T03:00:00Z",
    "details": { "code": "code is required" }
  }
}
```

- `400`: Malformed request / bad domain argument (`ERR-*-BAD_REQUEST`).
- `401` / `403`: Unauthenticated / Unauthorized.
- `409`: Duplicate / concurrency conflict (`ERR-*-DUPLICATE`).
- `422`: Semantic / Bean validation failure (`ERR-*-VALIDATION`).
- Never leak stack traces or SQL details in API responses.
