# Multi-Tenancy Security

- Every tenant-owned record carries `tenant_id` (`NOT NULL`).
- Client-supplied `X-Tenant-Id` headers are stripped at `GW-01` (`SEC-021`).
- Supplier access is scoped per `BuyerSupplier` relationship (`SVC-02`), preventing cross-tenant or competitor quotation leakage (`SEC-006`, `SEC-007`).
