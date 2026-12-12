# API_CONSISTENCY_REPORT.md

- **Audit Date**: `2026-12-11`
- **Task ID**: `UH-005` (Stage C — API, Gateway Route & Envelope Consistency Audit)
- **Authoritative Baseline**: `Procurement_Hub_SRS.pdf` v2.2 (`Ch. 12`, `Appendix G`, `Appendix J`) & [DEC-004](../architecture/DECISION_LOG.md)

---

## 1. Error Envelope & HTTP Status Consistency (SRS `12.6` vs Code & Contracts)

| Aspect | SRS v2.2 Standard (`Ch. 12.6` & `Appendix J`) | Current Baseline State | Stage C Action & Scope Boundary |
|---|---|---|---|
| **JSON Error Schema** | `{"error": {"code": "ERR-*", "message": "...", "fieldErrors": [{"field": "...", "message": "..."}], "correlationId": "...", "timestamp": "..."}}` | `contracts/schemas/error-envelope.v1.json` uses `"details": {"<k>": "<v>"}` (`additionalProperties: false`); `SVC-03` `GlobalExceptionHandler` emits `"details": Map<String, String>`. | **Upgrade `error-envelope.v1.json` & add canonical `ErrorEnvelope` in `:shared-kernel` in Stage C**; keep `SVC-03` representative `CatalogUnitControllerTest` working until `T03` refactoring so `H-22` is preserved cleanly. |
| **Error Codes** | `35` standardized codes (`ERR-VAL-001` HTTP `400`, `ERR-AUTH-*`, `ERR-PLAT-*`, `ERR-PR-*`, etc.). | `GlobalExceptionHandler` emits `ERR-PROC-VALIDATION` (`422`), `ERR-PROC-DUPLICATE` (`409`), `ERR-PROC-BAD_REQUEST` (`400`). | Map & enforce canonical `ErrorCode` constants in `:shared-kernel`; schedule `GlobalExceptionHandler` migration cleanly under `T03` (`DO NOT` alter business test behavior without task approval). |
| **Success Envelope** | Single/Action: `{"data": ..., "meta": {"timestamp", "correlationId"}}`; Paged list: `{"data": {"items": [...], ...}, "meta": ...}`. | `CatalogUnitController` and `frontend/useCatalogUnits.ts` return/consume bare objects and arrays without `data`/`meta`. | Documented as `T03`/`T18`/`T49` target; preserved untouched for `CatalogUnit` baseline during Stage C. |

---

## 2. Event Envelope Consistency (SRS `12.12` vs Code & Contracts)

| Aspect | SRS v2.2 Standard (`12-api-and-messaging.md`) | Current Baseline State | Stage C Action |
|---|---|---|---|
| **Event Schema Fields** | **10 mandatory fields**: `eventId` (UUIDv4), `eventType`, `schemaVersion` (`"1.0"`), `occurredAt` (UTC ISO-8601), `tenantId`, `correlationId`, `producerService`, `aggregateType`, `aggregateId`, `payload` (object). | `event-envelope.v1.json` requires only `4` fields (`eventId`, `eventType`, `schemaVersion: "v1"`, `tenantId`) and sample event `ph.sourcing.events.catalog-unit-registered.v1.json` uses flat payload + `"v1"`. `SVC-03` `RegisterCatalogUnitUseCase` constructs the `"v1"` 4-field JSON string. | **Upgrade `event-envelope.v1.json`, `ph.sourcing.events.catalog-unit-registered.v1.json`, `validate_contracts.py` (with `jsonschema` validation), and provide canonical `EventEnvelope` in `:shared-kernel` during Stage C.** `RegisterCatalogUnitUseCase` migration assigned to `T04`/`T18`. |

---

## 3. Public REST API Route Prefixes (`110` Public + `13` Internal)

Inspected `backend/api-gateway/src/main/resources/application.yml` (`11` routes) against `docs/srs/indexes/api-index.md` (`110` Public APIs + `13` Internal APIs):

| Service | Current `application.yml` Route Predicates | Missing Canonical SRS Appendix G Prefixes (To Align in `T06`) |
|---|---|---|
| `SVC-01` | `/api/v1/identity/**`, `/api/v1/organizations/**`, `/api/v1/audit/**` | `/api/v1/auth/**`, `/api/v1/roles/**`, `/api/v1/users/**`, `/api/v1/platform/**`, `/api/v1/org/**`, `/api/v1/audit-logs/**`, `/api/v1/admin/**` |
| `SVC-02` | `/api/v1/suppliers/**` | `/api/v1/buyer-suppliers/**`, `/api/v1/supplier-portal/profile`, `/api/v1/supplier-portal/invitations/**`, `/api/v1/supplier-portal/documents` |
| `SVC-03` | `/api/v1/procurement/**`, `/api/v1/rfqs/**`, `/api/v1/quotations/**` | `/api/v1/catalog/**` (`API-CAT-001..004`), `/api/v1/purchase-requisitions/**`, `/api/v1/purchase-plans/**`, `/api/v1/supplier-portal/rfqs/**`, `/api/v1/supplier-portal/quotations/**` |
| `SVC-04` | `/api/v1/approvals/**` | `/api/v1/approval-workflows/**`, `/api/v1/approval-delegations/**` |
| `SVC-05` | `/api/v1/orders/**`, `/api/v1/contracts/**` | `/api/v1/purchase-orders/**`, `/api/v1/supplier-portal/purchase-orders/**` |
| `SVC-06` | `/api/v1/warehouse/**` | `/api/v1/goods-receipts/**`, `/api/v1/purchase-returns/**` |
| `SVC-07` | `/api/v1/finance/**`, `/api/v1/budgets/**`, `/api/v1/invoices/**`, `/api/v1/payments/**` | `/api/v1/payment-requests/**`, `/api/v1/webhooks/payments/**` |
| `SVC-08` | `/api/v1/documents/**` | Aligned (MVP minimal scope via `DEC-002`) |
| `SVC-09` | `/api/v1/notifications/**` | `/api/v1/notification-templates/**` |
| `SVC-10` | `/api/v1/analytics/**` | Aligned (Phase 2 `F10`) |
| `SVC-11` | `/api/v1/ai/**` (`/assist/analyze` active) | `/api/v1/ai/chat`, `/draft-assistant`, `/summarize`, `/analyze` (`API-AI-001..004`, Phase 2 `F10`) |
| **Internal** | `0 / 13` implemented | All `13` `/internal/v1/*` APIs (`API-INT-001..013`) remain unimplemented until feature tasks (`T08+`). |
