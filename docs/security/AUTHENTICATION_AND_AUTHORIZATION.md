# Authentication and Authorization

- **Unified Identity (`SVC-01`)**: Issues JWTs for Platform Admins, Buyer Users, and Supplier Users.
- **Edge + Service Enforcement**: `GW-01` validates JWTs and checks Redis `auth_version` (when wired in feature phase); each microservice enforces RBAC + scope-based authorization (`Tenant`, `Department`, `Own`, `BuyerSupplier`).
