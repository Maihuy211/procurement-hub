# API Governance

- **Contract-First**: Public REST contracts live in `contracts/openapi/` and AsyncAPI contracts in `contracts/asyncapi/`.
- **Gateway Edge**: All external client traffic enters through `GW-01` (`backend/api-gateway/`).
- **Internal APIs**: Synchronous service-to-service contracts (`API-INT-001..012`) use `/internal/v1/*` and are never exposed externally via Nginx/Gateway public routes.
- **Validation**: Jakarta Bean Validation at `presentation/` controllers; never trust client-supplied `X-Tenant-Id`.
