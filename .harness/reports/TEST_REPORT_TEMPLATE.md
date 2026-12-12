# TEST_REPORT_TEMPLATE.md — Evidence-Only Execution Report Template

> **Strict Rule (`Stage H`)**: Never mark `TEST_PASSED` from code reading alone. Missing Docker/services/env MUST be logged as `NOT_EXECUTED` or `BLOCKED`.

---

## Execution Metadata

- **Task / Scope**: `<TASK_ID or Scope>`
- **Execution Timestamp (`+07:00`)**: `<ISO-8601>`
- **Test Environment**: `<OS / JDK / Python / Node / Docker state>`
- **Git Revision**: `<commit SHA + dirty/clean summary>`

---

## Executed Commands & Verifiable Counts

| Test Suite | Exact Command | Working Dir | Exit Code | Passed | Failed | Skipped | Final Status (`TEST_PASSED` / `TEST_FAILED` / `BLOCKED` / `NOT_EXECUTED`) | Saved Log Path |
|---|---|---|---|---|---|---|---|---|
| `<name>` | `<cmd>` | `<cwd>` | `<code>` | `<n>` | `<n>` | `<n>` | `<status>` | `<path>` |

---

## Failures / Blocked Items Detail

- **Failed Cases**: `<exact test name + assertion error>`
- **Blocked / Not Executed Checks**: `<exact missing dependency e.g. Docker broker container>`
