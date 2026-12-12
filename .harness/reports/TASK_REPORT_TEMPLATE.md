# TASK-<TASK_ID>-REPORT-v<N>

> **Canonical Task Completion & Handoff Template**: Store completed reports at `.harness/reports/tasks/TASK-<TASK_ID>-REPORT-v<N>.md`. Never overwrite prior versions (`v1`, `v2`, ...) on `REQUEST CHANGES`. AI agents NEVER set `Human Decision = ACCEPT` or `Final Task State = APPROVED`.

---

## A. Task Overview

- **Task ID & Name**: `<TASK_ID>` — `<Original Excel Task Name>`
- **Authorization Source**: `<Human START Txx / APR-YYYY-NNN>`
- **Execution ID**: `<SESSION-YYYY-NNN>`
- **Assigned AI / Agent**: `<Tool / Model / Role>`
- **Start Timestamp (`+07:00`)**: `<YYYY-MM-DDTHH:MM:SS+07:00>`
- **Completion Timestamp (`+07:00`)**: `<YYYY-MM-DDTHH:MM:SS+07:00>`
- **Original Scope**: `<Excel Col E/F scope>`
- **SRS References**: `<FR-*, BR-*, ENT-*, API-*, SEC-*, TC-*>`
- **DoD Acceptance Criteria**: `<Exact Excel Col F DoD criteria>`
- **Final Task State**: `<REVIEW_REQUIRED | REVISION_REQUIRED | BLOCKED | PAUSED | TEST_FAILED>` *(NEVER `APPROVED`)*

---

## B. Work Completion Matrix

Record every planned activity honestly. Never hide incomplete work.

| Activity | Status (`COMPLETED` / `PARTIALLY_COMPLETED` / `NOT_STARTED` / `BLOCKED` / `NOT_APPLICABLE`) | Requested | Actually Done | Not Done & Reason | Evidence |
|---|---|---|---|---|---|
| `<activity>` | `<status>` | `<requested>` | `<done>` | `<not done / reason or None>` | `<file/log/cmd>` |

---

## C. File Change Inventory

### 1. Created / Modified / Deleted Files
| Path | Action (`CREATED` / `MODIFIED` / `DELETED`) | Reason |
|---|---|---|
| `<path>` | `<action>` | `<reason>` |

### 2. Unchanged Files Inspected
- `<path>` — `<inspection purpose>`

### 3. Impact Summary (Record `None` if not applicable)
- **Configuration Changes**: `<summary or None>`
- **API Changes**: `<summary or None>`
- **Database Changes**: `<summary or None>`
- **Architecture Changes**: `<summary or None>`

---

## D. Requirement and DoD Traceability

Never claim a requirement is satisfied without observed evidence.

| SRS ID | Source Reference | Task Acceptance Criterion | Implementation Result (`COMPLIANT` / `PARTIAL` / `NOT_MET`) | Verification Result (`VERIFIED` / `NOT_VERIFIED` / `BLOCKED`) | Evidence Reference |
|---|---|---|---|---|---|
| `<REQ-ID>` | `<docs/srs/... + PDF p.>` | `<criterion>` | `<result>` | `<result>` | `<file/test/log>` |

---

## E. Test Execution Report

Distinguish tests that were not run from tests that passed. Never report only `"all tests passed"`.

Supported outcomes: `PASS`, `FAIL`, `BLOCKED`, `NOT_EXECUTED`, `NOT_CONFIGURED`, `NOT_VERIFIED`, `NOT_APPLICABLE`.

| Test Run ID | Test Name & Category | Exact Command | Working Dir | Start (`+07:00`) | End (`+07:00`) | Exit Code | Passed | Failed | Skipped | Error Output | Log Path | Code Revision / Snapshot | Final Result |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| `<RUN-01>` | `<name (unit/contract/integration/e2e)>` | `<cmd>` | `<cwd>` | `<ts>` | `<ts>` | `<code>` | `<p>` | `<f>` | `<s>` | `<error or None>` | `<path>` | `<git SHA / snapshot>` | `<outcome>` |

---

## F. Code Review and Quality

- **Logic Review**: `<findings or Verified clean>`
- **Security Review**: `<applicable checks: tenant isolation, auth, secrets, input validation or N/A>`
- **Error Handling**: `<SRS 12.6 ErrorEnvelope / edge cases or N/A>`
- **Regression Risks**: `<risks + mitigation>`
- **Performance Considerations**: `<considerations or N/A>`
- **Known Defects**: `<list or None>`
- **Remaining Technical Debt**: `<list or None>`

---

## G. Outstanding Work and Risks

- **Incomplete Activities**: `<list or None>`
- **Open Bugs**: `<list or None>`
- **Blockers**: `<list or None>`
- **Unresolved Decisions**: `<list or None>`
- **Deferred Work**: `<list or None>`
- **Dependencies Affecting Future Tasks**: `<list or None>`

---

## H. Final Handoff (Human Acceptance Gate)

- **Final Task Status**: `REVIEW_REQUIRED` *(or `BLOCKED` / `PAUSED` / `TEST_FAILED`)*
- **Test Status**: `<TEST_PASSED | TEST_FAILED | BLOCKED | NOT_EXECUTED>`
- **Human Decision Status**: `PENDING` *(Awaiting Human `ACCEPT Txx` / `REQUEST CHANGES Txx` / `REJECT Txx` / `PAUSE Txx` / `NEED DISCUSSION Txx`)*
- **Evidence References**: `<log paths, git status/diff, backup paths>`
- **Checkpoint Reference**: `<HND-YYYY-NNN / SESSION-YYYY-NNN>`
- **Recovery Instructions**: `<exact resume steps if paused/blocked, or N/A>`
- **Next Eligible Task**: `<Txx or None>`
- **Next Task Gate State**: `<LOCKED | UNLOCKED>` *(Next task MUST NOT start without explicit `ACCEPT` + `START`)*
