# Bounded Contexts

1. **Identity, Organization & Centralized Audit (`SVC-01`)**: Tenants, users, RBAC permissions, departments, and append-only audit collection.
2. **Supplier & Performance (`SVC-02`)**: Supplier profiles, invitations, independent per-buyer `BuyerSupplier` relationships, KPIs.
3. **Sourcing & Procurement (`SVC-03`)**: Catalog units/items, Purchase Requisitions, Purchase Plans, RFQs, Quotations, Supplier Awards.
4. **Approval Workflow (`SVC-04`)**: Versioned multi-level/parallel approval orchestration.
5. **Order & Contract (`SVC-05`)**: Purchase Orders, revisions, contracts.
6. **Warehouse & QC (`SVC-06`)**: Goods Receipts, Quality Inspections, Purchase Returns.
7. **Budget, Invoice & Payment (`SVC-07`)**: Budget reservations/commitments, Supplier Invoices, 3-Way Matching, Idempotent Payments.
8. **Document Storage (`SVC-08`)**: File metadata, ACL links, MinIO pre-signed access.
9. **Notification (`SVC-09`)**: Email and in-app notification dispatch.
10. **Analytics (`SVC-10`)**: CQRS spend and performance read projections.
11. **AI Advisory (`SVC-11`)**: OCR, embeddings, and strictly advisory analysis.
