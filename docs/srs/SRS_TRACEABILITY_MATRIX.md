# SRS_TRACEABILITY_MATRIX.md — Machine-Verified SRS v2.2 End-to-End Traceability Matrix

- **Authoritative Baseline**: `Procurement_Hub_SRS.pdf` (`PH-SRS-2026-004` v2.2, `687` pages)
- **Machine-Readable Companion**: [requirement-index.json](./requirement-index.json)
- **Total Indexed SRS Artifacts**: `712` items

---

## 1. Quantitative Coverage Summary

| Requirement / Artifact Type | Indexed Count | Authoritative SRS Source |
|---|---:|---|
| `BUSINESS_RULE` | 32 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `CONCURRENCY_SCENARIO` | 24 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `DATABASE_ENTITY` | 96 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `DIAGRAM` | 102 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `DISTRIBUTED_SAGA` | 4 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `ERROR_CODE` | 35 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `FUNCTIONAL_REQUIREMENT` | 74 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `INTERNAL_API` | 13 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `MODULE` | 23 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `NON_FUNCTIONAL_REQUIREMENT` | 20 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `PUBLIC_API` | 110 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `SECURITY_TEST_CASE` | 22 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `TEST_CASE` | 115 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |
| `USE_CASE` | 42 | Verified in `docs/srs/` + `Procurement_Hub_SRS.pdf` |

---

## 2. Functional Requirement End-to-End Matrix (`FR-*`: 74 -> `UC` -> `BR` -> `ENT` -> `API` -> `TC/SEC`)

| Module | FR ID | Use Cases | Business Rules | Entities | APIs | Test Cases | Catalogue Page |
|---|---|---|---|---|---|---|---|
| `MOD-01` | `FR-AUTH-001` | UC-01, UC-05 | BR-003 | ENT-006, ENT-021 | API-AUTH-001 | TC-AUTH-001, TC-AUTH-002 | p.540 |
| `MOD-01` | `FR-AUTH-002` | UC-01 | BR-003 | ENT-006, ENT-021 | API-AUTH-002 | TC-AUTH-003 | p.540 |
| `MOD-01` | `FR-AUTH-003` | UC-02 | BR-001, BR-003 | ENT-001, ENT-006, ENT-007, ENT-021 | API-AUTH-003 | TC-AUTH-004, TC-AUTH-005, TC-AUTH-010 | p.540 |
| `MOD-01` | `FR-AUTH-004` | UC-02 | BR-002 | ENT-007 | API-AUTH-004, API-AUTH-005, API-AUTH-010, API-AUTH-011 | TC-AUTH-006 | p.540 |
| `MOD-01` | `FR-AUTH-005` | UC-03 | BR-002 | ENT-006, ENT-007 | API-AUTH-006, API-AUTH-012 | TC-AUTH-007 | p.540 |
| `MOD-01` | `FR-AUTH-006` | UC-03 | BR-002 | ENT-006, ENT-021 | API-AUTH-007 | TC-AUTH-008 | p.540 |
| `MOD-01` | `FR-AUTH-007` | UC-04 | BR-001, BR-002, BR-005 | ENT-008, ENT-009, ENT-010, ENT-011 | API-AUTH-008, API-AUTH-009, API-AUTH-013, API-AUTH-014 | TC-AUTH-009, TC-CONC-017 | p.540 |
| `MOD-01` | `FR-AUTH-008` | UC-02, UC-04 | BR-001, BR-002 | ENT-003, ENT-006 | API-AUTH-003 | TC-CONC-019, TC-SEC-001 | p.540 |
| `MOD-02` | `FR-PLAT-001` | UC-05 | BR-001, BR-003 | ENT-003, ENT-012 | API-PLAT-001, API-PLAT-002 | TC-PLAT-001 | p.541 |
| `MOD-02` | `FR-PLAT-002` | UC-06 | BR-002 | ENT-003 | API-PLAT-003 | TC-CONC-019, TC-PLAT-002 | p.541 |
| `MOD-02` | `FR-PLAT-003` | UC-05 | BR-004 | ENT-002, ENT-004 | API-PLAT-004 | TC-PLAT-003 | p.541 |
| `MOD-02` | `FR-PLAT-004` | UC-06 | BR-004 | ENT-002, ENT-004, ENT-005 | API-PLAT-005 | TC-PLAT-004 | p.541 |
| `MOD-02` | `FR-PLAT-005` | UC-06 | BR-001 | ENT-003, ENT-087, ENT-088 | API-PLAT-006 | TC-PLAT-005 | p.541 |
| `MOD-03` | `FR-ORG-001` | UC-07 | BR-001 | ENT-012, ENT-013 | API-ORG-001, API-ORG-002 | TC-ORG-001 | p.541 |
| `MOD-03` | `FR-ORG-002` | UC-07 | BR-005 | ENT-014 | API-ORG-003, API-ORG-006 | TC-ORG-002 | p.541 |
| `MOD-03` | `FR-ORG-003` | UC-08 | BR-005 | ENT-006, ENT-015 | API-ORG-004, API-ORG-005 | TC-ORG-003 | p.541 |
| `MOD-04` | `FR-BUD-001` | UC-09 | BR-006 | ENT-016 | API-BUD-001 | TC-BUD-001 | p.541 |
| `MOD-04` | `FR-BUD-002` | UC-09 | BR-006 | ENT-017, ENT-018 | API-BUD-002 | TC-BUD-002 | p.541 |
| `MOD-04` | `FR-BUD-003` | UC-10 | BR-006, BR-007, BR-008 | ENT-017, ENT-019 | API-BUD-003 | TC-BUD-003, TC-CONC-004 | p.542 |
| `MOD-04` | `FR-BUD-004` | UC-10 | BR-006, BR-008 | ENT-017, ENT-018, ENT-019 | API-BUD-004 | TC-BUD-004 | p.542 |
| `MOD-05` | `FR-SUP-001` | UC-11 | BR-009, BR-010 | ENT-020, ENT-021, ENT-022, ENT-023, ENT-024, ENT-028 | API-SUP-001 | TC-SUP-001 | p.542 |
| `MOD-05` | `FR-SUP-002` | UC-12 | BR-009, BR-010 | ENT-020, ENT-026, ENT-027 | API-SUP-002, API-SUP-003 | TC-SUP-002, TC-SUP-003 | p.542 |
| `MOD-05` | `FR-SUP-003` | UC-11 | BR-009, BR-030 | ENT-020, ENT-022, ENT-023, ENT-024 | API-SUP-004 | TC-SUP-004 | p.542 |
| `MOD-05` | `FR-SUP-004` | UC-13 | BR-009, BR-011, BR-012 | ENT-025, ENT-026 | API-SUP-005, API-SUP-006 | TC-CONC-020, TC-SUP-005 | p.542 |
| `MOD-05` | `FR-SUP-005` | UC-13 | BR-001, BR-012 | ENT-026, ENT-029, ENT-062 | API-SUP-007 | TC-SUP-006 | p.542 |
| `MOD-06` | `FR-CAT-001` | UC-14 | BR-013 | ENT-031, ENT-033 | API-CAT-001, API-CAT-002 | TC-CAT-001 | p.542 |
| `MOD-06` | `FR-CAT-002` | UC-14 | BR-013 | ENT-032, ENT-033, ENT-034 | API-CAT-003 | TC-CAT-002 | p.542 |
| `MOD-06` | `FR-CAT-003` | UC-14 | BR-011, BR-013 | ENT-035 | API-CAT-004 | TC-CAT-003 | p.543 |
| `MOD-07` | `FR-PR-001` | UC-15 | BR-014, BR-015, BR-016 | ENT-038, ENT-039, ENT-079 | API-PR-001, API-PR-002, API-PR-006 | TC-PR-001, TC-PR-002 | p.543 |
| `MOD-07` | `FR-PR-002` | UC-16 | BR-006, BR-007, BR-016 | ENT-017, ENT-038, ENT-044 | API-PR-003 | TC-CONC-001, TC-CONC-004, TC-PR-003 | p.543 |
| `MOD-07` | `FR-PR-003` | UC-15 | BR-005 | ENT-038, ENT-046, ENT-088 | API-PR-004 | TC-PR-004 | p.543 |
| `MOD-07` | `FR-PR-004` | UC-17 | BR-014 | ENT-039, ENT-050, ENT-063 | API-PR-005 | TC-CONC-005, TC-PR-005 | p.543 |
| `MOD-08` | `FR-PLAN-001` | UC-18 | BR-014 | ENT-036, ENT-037, ENT-039 | API-PLAN-001, API-PLAN-002 | TC-PLAN-001 | p.543 |
| `MOD-08` | `FR-PLAN-002` | UC-18 | BR-006, BR-017 | ENT-036, ENT-044 | API-PLAN-003 | TC-PLAN-002 | p.543 |
| `MOD-09` | `FR-APR-001` | UC-19 | BR-017, BR-018 | ENT-040, ENT-041, ENT-042, ENT-043 | API-APR-001, API-APR-002 | TC-APR-001 | p.543 |
| `MOD-09` | `FR-APR-002` | UC-20 | BR-016, BR-018 | ENT-044, ENT-045, ENT-046 | API-APR-003, API-APR-004 | TC-APR-002, TC-CONC-002, TC-CONC-003 | p.543 |
| `MOD-09` | `FR-APR-003` | UC-21 | BR-018, BR-019 | ENT-045, ENT-047 | API-APR-005, API-APR-006 | TC-APR-003, TC-SEC-004 | p.544 |
| `MOD-10` | `FR-RFQ-001` | UC-22 | BR-011, BR-014, BR-020 | ENT-048, ENT-049, ENT-050, ENT-051 | API-RFQ-001, API-RFQ-002 | TC-RFQ-001 | p.544 |
| `MOD-10` | `FR-RFQ-002` | UC-23 | BR-020 | ENT-048, ENT-049 | API-RFQ-003, API-RFQ-004 | TC-RFQ-002, TC-RFQ-003 | p.544 |
| `MOD-10` | `FR-RFQ-003` | UC-23 | BR-012, BR-020 | ENT-051, ENT-052 | API-RFQ-005 | TC-RFQ-004 | p.544 |
| `MOD-11` | `FR-QUO-001` | UC-24 | BR-012, BR-021 | ENT-053, ENT-054, ENT-055, ENT-079 | API-QUO-001 | TC-QUO-001, TC-SEC-002 | p.544 |
| `MOD-11` | `FR-QUO-002` | UC-24 | BR-021 | ENT-053, ENT-054 | API-QUO-002, API-QUO-003 | TC-CONC-006, TC-QUO-002 | p.544 |
| `MOD-11` | `FR-QUO-003` | UC-25 | BR-001, BR-012 | ENT-053, ENT-054 | API-QUO-004 | TC-SEC-002 | p.544 |
| `MOD-12` | `FR-EVAL-001` | UC-25 | BR-022 | ENT-054, ENT-055, ENT-056 | API-EVAL-001, API-EVAL-004 | TC-EVAL-001 | p.544 |
| `MOD-12` | `FR-EVAL-002` | UC-25 | BR-022 | ENT-057 | API-EVAL-002 | TC-CONC-007, TC-EVAL-002 | p.544 |
| `MOD-12` | `FR-EVAL-003` | UC-26 | BR-022 | ENT-044, ENT-058, ENT-059 | API-APR-003, API-EVAL-003 | TC-CONC-008, TC-EVAL-003 | p.545 |
| `MOD-13` | `FR-PO-001` | UC-27 | BR-011, BR-015, BR-023 | ENT-059, ENT-062, ENT-063 | API-PO-001 | TC-CONC-009, TC-PO-001 | p.545 |
| `MOD-13` | `FR-PO-002` | UC-27 | BR-006, BR-024 | ENT-019, ENT-062, ENT-063 | API-PO-002 | TC-PO-002 | p.545 |
| `MOD-13` | `FR-PO-003` | UC-28 | BR-012, BR-024 | ENT-062, ENT-064 | API-PO-003 | TC-CONC-010, TC-PO-003 | p.545 |
| `MOD-13` | `FR-PO-004` | UC-28 | BR-008, BR-024 | ENT-062, ENT-064 | API-PO-004, API-PO-005 | TC-CONC-010, TC-PO-004 | p.545 |
| `MOD-14` | `FR-CON-001` | UC-29 | BR-011, BR-023 | ENT-060, ENT-061, ENT-079 | API-CON-001, API-CON-002 | TC-CON-001 | p.545 |
| `MOD-14` | `FR-CON-002` | UC-29 | BR-023 | ENT-060, ENT-061, ENT-082 | API-CON-003, API-CON-004, API-CON-005 | TC-CON-002 | p.545 |
| `MOD-15` | `FR-GR-001` | UC-30 | BR-025 | ENT-063, ENT-065, ENT-066 | API-GR-001 | TC-CONC-011, TC-CONC-012, TC-GR-001 | p.545 |
| `MOD-15` | `FR-GR-002` | UC-31 | BR-026 | ENT-066, ENT-067, ENT-068 | API-GR-002, API-GR-003 | TC-GR-002, TC-GR-004 | p.545 |
| `MOD-15` | `FR-GR-003` | UC-31 | BR-026 | ENT-030, ENT-069, ENT-070 | API-GR-004 | TC-GR-003 | p.546 |
| `MOD-16` | `FR-INV-001` | UC-32 | BR-027, BR-030 | ENT-071, ENT-072, ENT-083 | API-INV-001, API-INV-002 | TC-AI-002, TC-INV-001 | p.546 |
| `MOD-16` | `FR-INV-002` | UC-33 | BR-027 | ENT-071, ENT-072, ENT-073 | API-INV-003 | TC-INV-002, TC-INV-003, TC-INV-005 | p.546 |
| `MOD-16` | `FR-INV-003` | UC-33 | BR-027 | ENT-044, ENT-071, ENT-073 | API-INV-004, API-INV-005 | TC-CONC-013, TC-INV-004, TC-INV-005 | p.546 |
| `MOD-17` | `FR-PAY-001` | UC-34 | BR-028 | ENT-044, ENT-071, ENT-074 | API-PAY-001 | TC-PAY-001 | p.546 |
| `MOD-17` | `FR-PAY-002` | UC-34 | BR-007, BR-028 | ENT-019, ENT-075, ENT-076 | API-PAY-002, API-PAY-003 | TC-CONC-014, TC-PAY-002 | p.546 |
| `MOD-17` | `FR-PAY-003` | UC-35 | BR-029 | ENT-075, ENT-090 | API-PAY-004 | TC-CONC-015, TC-CONC-016, TC-PAY-003 | p.546 |
| `MOD-18` | `FR-DOC-001` | UC-36 | BR-004, BR-030 | ENT-077, ENT-078 | API-DOC-001 | TC-DOC-001, TC-SEC-006 | p.546 |
| `MOD-18` | `FR-DOC-002` | UC-36 | BR-001, BR-012, BR-030 | ENT-077, ENT-079, ENT-080 | API-DOC-002, API-DOC-003 | TC-DOC-002 | p.547 |
| `MOD-19` | `FR-NOTI-001` | UC-37 | BR-001 | ENT-081, ENT-082 | API-NOTI-001, API-NOTI-002, API-NOTI-004 | TC-NOTI-001 | p.547 |
| `MOD-19` | `FR-NOTI-002` | UC-37 | BR-001 | ENT-081, ENT-082 | API-NOTI-003 | TC-NOTI-002 | p.547 |
| `MOD-20` | `FR-PERF-001` | UC-38 | BR-009 | ENT-026, ENT-029, ENT-030 | API-PERF-001 | TC-PERF-001 | p.547 |
| `MOD-20` | `FR-PERF-002` | UC-38 | BR-009 | ENT-026, ENT-029, ENT-030 | API-PERF-002 | TC-PERF-002 | p.547 |
| `MOD-21` | `FR-ANA-001` | UC-39 | BR-001, BR-005 | ENT-017, ENT-038, ENT-048, ENT-062, ENT-071, ENT-075 | API-ANA-001 | TC-ANA-001 | p.547 |
| `MOD-21` | `FR-ANA-002` | UC-39 | BR-001, BR-005 | ENT-017, ENT-029, ENT-062 | API-ANA-002 | TC-ANA-002 | p.547 |
| `MOD-22` | `FR-AI-001` | UC-40 | BR-001, BR-031 | ENT-084, ENT-085, ENT-087 | API-AI-001 | TC-AI-001, TC-SEC-008, TC-SEC-009 | p.547 |
| `MOD-22` | `FR-AI-002` | UC-41 | BR-031 | ENT-083, ENT-086, ENT-087 | API-AI-002, API-AI-003 | TC-AI-002, TC-AI-003 | p.547 |
| `MOD-22` | `FR-AI-003` | UC-41 | BR-001, BR-031 | ENT-086, ENT-087 | API-AI-004 | TC-AI-004, TC-CONC-018 | p.548 |
| `MOD-23` | `FR-AUD-001` | UC-42 | BR-001, BR-032 | ENT-088 | API-AUD-001 | TC-AUD-001 | p.548 |
| `MOD-23` | `FR-AUD-002` | UC-42 | BR-004, BR-029, BR-032 | ENT-087, ENT-089, ENT-090 | API-AUD-002, API-AUD-003 | TC-AUD-002 | p.548 |

---

## 3. Module Summary Traceability (`MOD-01`..`MOD-23`)

| Module ID | Service / DB Owner | FR Count | Unique Entities Linked | Unique APIs Linked | Unique Test Cases Linked |
|---|---|---:|---:|---:|---:|
| `MOD-01` | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | 8 | 9 | 14 | 13 |
| `MOD-02` | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | 5 | 7 | 6 | 6 |
| `MOD-03` | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | 3 | 5 | 6 | 3 |
| `MOD-04` | SVC-07 (db_finance (PostgreSQL 16 riêng biệt)) | 4 | 4 | 4 | 5 |
| `MOD-05` | SVC-02 (db_supplier (PostgreSQL 16 riêng biệt)) | 5 | 11 | 7 | 7 |
| `MOD-06` | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | 3 | 5 | 4 | 3 |
| `MOD-07` | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | 4 | 9 | 6 | 8 |
| `MOD-08` | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | 2 | 4 | 3 | 2 |
| `MOD-09` | SVC-04 (db_approval (PostgreSQL 16 riêng biệt)) | 3 | 8 | 6 | 6 |
| `MOD-10` | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | 3 | 5 | 5 | 4 |
| `MOD-11` | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | 3 | 4 | 4 | 4 |
| `MOD-12` | SVC-03 (db_procurement (PostgreSQL 16 riêng biệt)) | 3 | 7 | 5 | 5 |
| `MOD-13` | SVC-05 (db_order (PostgreSQL 16 riêng biệt)) | 4 | 5 | 5 | 6 |
| `MOD-14` | SVC-05 (db_order (PostgreSQL 16 riêng biệt)) | 2 | 4 | 5 | 2 |
| `MOD-15` | SVC-06 (db_warehouse (PostgreSQL 16 riêng biệt)) | 3 | 8 | 4 | 6 |
| `MOD-16` | SVC-07 (db_finance (PostgreSQL 16 riêng biệt)) | 3 | 5 | 5 | 7 |
| `MOD-17` | SVC-07 (db_finance (PostgreSQL 16 riêng biệt)) | 3 | 7 | 4 | 6 |
| `MOD-18` | SVC-08 (db_document (PostgreSQL 16) + MinIO Object Storage) | 2 | 4 | 3 | 3 |
| `MOD-19` | SVC-09 (db_notification (PostgreSQL 16 riêng biệt)) | 2 | 2 | 4 | 2 |
| `MOD-20` | SVC-02 (db_supplier (PostgreSQL 16 riêng biệt)) | 2 | 3 | 2 | 2 |
| `MOD-21` | SVC-10 (db_analytics (PostgreSQL 16 CQRS Read Model) + Redis 7 Cache) | 2 | 7 | 2 | 2 |
| `MOD-22` | SVC-11 (db_ai_vector (PostgreSQL 16 + pgvector riêng biệt)) | 3 | 5 | 4 | 7 |
| `MOD-23` | SVC-01 (db_identity_org (PostgreSQL 16 riêng biệt)) | 2 | 4 | 3 | 2 |
