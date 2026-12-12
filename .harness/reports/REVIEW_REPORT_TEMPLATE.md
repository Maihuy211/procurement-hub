# REVIEW_REPORT_TEMPLATE.md — Self-Review & Security Checklist Before Human Gate

Run this review after finishing implementation edits and BEFORE creating the final `TASK-<ID>-REPORT-v<N>.md`.

---

- **Task ID**: `<TASK_ID>`
- **Reviewer Role**: `Self-Review (Architecture / Security / Quality / SRS)`
- **Review Timestamp (`+07:00`)**: `<ISO-8601>`

## 1. Architecture & SRS Boundaries Checklist
- [ ] Zero business logic inside `api-gateway/` or `backend/shared-kernel/` (`DEC-003`)
- [ ] Zero cross-service SQL Foreign Keys (`Database per Service`)
- [ ] Tenant isolation (`tenant_id` extracted from verified internal context, NEVER spoofable by client)
- [ ] Error Envelope conforms to SRS `12.6` (`error.code`, `message`, `fieldErrors`, `traceId`)
- [ ] Event Envelope conforms to SRS `12.12` (`schemaVersion: "1.0"`, `10` fields)
- [ ] Zero unapproved Phase 2 (`F10`) features leaked into MVP code

## 2. Security Checklist
- [ ] No hardcoded passwords, tokens, signing secrets, or `.env` commits
- [ ] Input validation & authorization checks (`RBAC` / `IDOR` / `tenant_id`) enforced on endpoints
- [ ] No unparameterized SQL or XSS/CSRF gaps introduced

## 3. Code Quality & Scope Discipline
- [ ] Changes strictly scoped to authorized `TASK_ID`
- [ ] Unrelated `APPROVED` tasks / SRS baselines left untouched
- [ ] All tests actually executed with saved outputs (no simulated results)

## 4. Findings Requiring Action or Human Confirmation
- `<None or numbered findings>`
