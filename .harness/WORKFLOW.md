# WORKFLOW.md — Master Execution & Quality-Gate Workflow

---

## 1. Task Execution Loop (Mandatory for Every Task)

> **Standalone Commands & 6-Stage Gate**: All agents obey [`.harness/COMMAND_STANDARD.md`](./COMMAND_STANDARD.md) (`START Txx`, `ACCEPT Txx`, `REQUEST CHANGES Txx`, `REJECT Txx`, `PAUSE Txx`) and the mandatory lifecycle: `IMPLEMENTATION -> SELF-TEST -> CODE REVIEW -> HANDOFF -> AWAITING HUMAN ACCEPTANCE -> HUMAN DECISION`.

```text
1. READ PROJECT STATE (.harness/PROJECT_STATE.md + CURRENT_HANDOFF.md + SESSION_LOG.md)
       |
2. READ EXCEL TASK REGISTRY (../Procurement_Hub_Project_Plan.xlsx -> row for Task ID)
       |
3. CHECK SRS REQUIREMENTS (docs/srs/requirement-index.json + exact Ch./Appendix + PDF page)
       |
4. CHECK DEPENDENCIES (.harness/task-management/TASK_DEPENDENCY_RULES.md -> prerequisites APPROVED?)
       |
5. CHECK HUMAN AUTHORIZATION (Explicitly assigned to current session? No pending revision?)
       |
6. START CURRENT TASK (Open SESSION-YYYY-NNN, record Start Time TZ, Excel Status = IN_PROGRESS)
       |
7. CHECK DESIGN GATES (Database Design Gate 8.1 & API Design Gate 8.2 satisfied before coding)
       |
8. IMPLEMENT WITHIN TASK SCOPE ONLY (Minimal clean changes + unit/integration/security tests)
       |
9. SELF REVIEW (Architecture, Clean Arch, SRS compliance, secret hygiene, diff inspection)
       |
10. RUN TESTS (Execute real build/unit/contract/integration/UI/security commands -> capture evidence)
       |
   +-- Failed? -> FIX FAILURES (within approved scope ONLY) -> RUN TESTS AGAIN
   |              (If fix impacts SRS, DB, API, or Approved tasks -> STOP via NEED DISCUSSION!)
       |
11. GENERATE TASK REPORT (.harness/reports/tasks/TASK-<ID>-REPORT-v<N>.md -> state READY_FOR_REVIEW)
       |
12. GENERATE HANDOFF & LOG SESSION (.harness/handoff/CURRENT_HANDOFF.md + HANDOFF_HISTORY.md + SESSION_LOG.md)
       |
13. UPDATE EXCEL & PENDING APPROVAL (Excel -> REVIEW_REQUIRED, Actual Time, Evidence, Report path; .harness/approval/PENDING_APPROVAL.md)
       |
14. STOP AND WAIT FOR HUMAN REVIEW (DO NOT START NEXT TASK)
       |
       +---- ACCEPT ----------> Update Excel = APPROVED, Trạng thái = Hoàn thành, log APPROVAL_HISTORY.md -> Evaluate Col R & set Col AD = UNLOCKED on eligible downstream tasks -> Wait for separate explicit START Txx (NEVER auto-start)
       +---- REQUEST CHANGES -> Status = REVISION_REQUIRED -> Fix per feedback -> Retest -> Report v(N+1) -> Wait again
       +---- REJECT ----------> Keep code/evidence intact, Status = REJECTED, wait for human instruction (DO NOT delete/rollback)
       +---- PAUSE -----------> Status = PAUSED, save CURRENT_HANDOFF.md + PROJECT_STATE.md + SESSION_LOG.md -> Wait for resume
       +---- NEED DISCUSSION -> STOP affected scope -> Col T = BLOCKED, Col H = Bị chặn, Col AA = NEED DISCUSSION -> Record question/evidence/impact/options in CURRENT_HANDOFF.md & DECISION_LOG.md -> Wait for ruling
```

---

## 2. SRS-Driven Development Order (Stage E Sequence)

Tasks and engineering design follow this grounded sequence unless explicit human decisions or validated dependencies dictate otherwise:
1. Verify SRS section & acceptance criteria (`docs/srs/`).
2. Analyze business rules (`BR-*`) & use cases (`UC-*`).
3. Verify requirement traceability (`SRS_TRACEABILITY_RULES.md`).
4. Identify bounded context (`SVC-01..SVC-11`) & module interactions.
5. Verify architecture & security boundaries (`DEC-001`–`DEC-008`, `CONC-*`, `SAGA-*`).
6. Satisfy **Database Design Gate** before writing Flyway DDLs (`ENT-001..096`, internal FKs only, partial unique `WHERE deleted_at IS NULL`, `CHECK` constraints, indexes, `_migrator`/`_app` role least-privilege, append-only `REVOKE`).
7. Satisfy **API Design Gate** before writing controllers/clients (`110` Public + `13` Internal APIs, Appendix G paths, SRS `12.6` Error & `12.12` Event Envelopes, `SignedInternalContext`, RBAC `@PreAuthorize` + `ScopeGuard`, `Idempotency-Key`).
8. Satisfy **Implementation Gate**: never code business logic before required designs exist or for doc-only tasks.
9. Execute tests per `.harness/reports/TEST_REPORT_TEMPLATE.md`.

---

## 3. Absolute Stop Rules

- **Strict Single-Task Focus**: Complete, verify, report, update Excel, and await human review for one task before any follow-up task starts.
- **No Unapproved Side-Effects**: Any change affecting SRS interpretation, approved DB schemas, approved API routes, or previously `APPROVED` tasks halts immediately at `NEED DISCUSSION`.
