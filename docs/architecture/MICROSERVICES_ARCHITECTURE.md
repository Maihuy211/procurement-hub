# Microservices Architecture & Service Boundaries

The service catalog aligns strictly with the approved `Procurement_Hub_SRS.docx` (v2.0, Table 165 & Section 11.3):

| Service ID | Monorepo Path | Owned Modules | Logical DB | DB Role |
|---|---|---|---|---|
| `GW-01` | `backend/api-gateway` | Edge Routing & Security | Redis 7 | — |
| `SVC-01` | `backend/services/identity-org-service` | MOD-01, 02, 03, 23 | `db_identity_org` | `ph_svc_01_app` |
| `SVC-02` | `backend/services/supplier-service` | MOD-05, 20 | `db_supplier` | `ph_svc_02_app` |
| `SVC-03` | `backend/services/procurement-service` | MOD-06, 07, 08, 10, 11, 12 | `db_procurement` | `ph_svc_03_app` |
| `SVC-04` | `backend/services/approval-service` | MOD-09 | `db_approval` | `ph_svc_04_app` |
| `SVC-05` | `backend/services/order-service` | MOD-13, 14 | `db_order` | `ph_svc_05_app` |
| `SVC-06` | `backend/services/warehouse-service` | MOD-15 | `db_warehouse` | `ph_svc_06_app` |
| `SVC-07` | `backend/services/finance-service` | MOD-04, 16, 17 | `db_finance` | `ph_svc_07_app` |
| `SVC-08` | `backend/services/document-service` | MOD-18 | `db_document` + MinIO | `ph_svc_08_app` |
| `SVC-09` | `backend/services/notification-service` | MOD-19 | `db_notification` | `ph_svc_09_app` |
| `SVC-10` | `backend/services/analytics-service` | MOD-21 | `db_analytics` + Redis | `ph_svc_10_app` |
| `SVC-11` | `ai-service` | MOD-22 | `db_ai_vector` (`pgvector`) | `ph_svc_11_app` |

## Deviation from Prompt Initial Draft
The prompt's initial Section 5.1 snippet listed `organization-service` separately and omitted `approval-service`. Per approved `Procurement_Hub_SRS.docx` (v2.0), Organization Management (`MOD-03`) is owned by `SVC-01` (`identity-org-service`), and Approval Workflow Engine (`MOD-09`) is an independent service `SVC-04` (`approval-service`). The monorepo follows the approved SRS.
