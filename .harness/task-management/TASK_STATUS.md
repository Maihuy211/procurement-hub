# TASK_STATUS.md — Lifecycle States & Valid Transitions

---

## 1. The 13 Unified Harness Task Statuses (Excel Column `T`)

| Harness Status | Meaning | Synced Excel Col `H` (`Trạng thái`) | Transition Owner |
|---|---|---|---|
| `NOT_STARTED` | Original baseline, zero work performed | `Chưa bắt đầu` | Baseline / Human |
| `READY` | Prerequisites `APPROVED`, design gates checked, awaiting start order | `Chưa bắt đầu` | AI (check) + Human (authorize) |
| `IN_PROGRESS` | Actively analyzing/implementing under active session lock | `Đang làm` | AI |
| `BLOCKED` | Halted by missing dependency, environment failure, or SRS conflict (`NEED DISCUSSION`) | `Bị chặn` | AI |
| `IMPLEMENTED` | Code/docs edited; tests NOT yet executed or verified (MUST NOT stop here as "done") | `Đang làm` | AI (transient before testing) |
| `TESTING` | Executing verification suites and recording real evidence | `Đang làm` | AI |
| `TEST_FAILED` | At least one required check failed; must fix inside task scope | `Đang làm` *(or `Bị chặn`)* | AI |
| `TEST_PASSED` | Required automated/manual checks ran cleanly with saved log evidence (NOT `APPROVED`) | `Đang làm` | AI (transient before report) |
| `REVIEW_REQUIRED` | Task Report + Handoff + Excel updated; waiting for human decision | `Chờ review` | AI (STOP POINT) |
| `REVISION_REQUIRED` | Human selected `REQUEST CHANGES`; rework underway inside same task ID | `Đang làm` | Human -> AI |
| `REJECTED` | Human selected `REJECT`; execution halted permanently pending user direction | `Bị chặn` | **Human Only** |
| `PAUSED` | Safe pause triggered via `PAUSE` or session interruption; state saved in `CURRENT_HANDOFF.md` | `Đang làm` *(or `Bị chặn`)* | Human / Crash recovery |
| `APPROVED` | Human explicitly responded `ACCEPT`; task closed and immutable without CR | `Hoàn thành` | **Human Only** |

---

## 2. Hard Invariants

1. `IMPLEMENTED != TEST_PASSED`.
2. `TEST_PASSED != APPROVED`.
3. `APPROVED != PRODUCTION_DEPLOYED`.
4. **AI Agents NEVER write `APPROVED` in Excel (`T`), `Hoàn thành` in Excel (`H`), or `ACCEPT` in Excel (`AA`).**
5. If user does not reply when status is `REVIEW_REQUIRED`, status MUST stay `REVIEW_REQUIRED`.

---

## 3. Allowed Transition Matrix

```text
NOT_STARTED -> READY              (when dependencies APPROVED & SRS clear)
READY / NOT_STARTED -> IN_PROGRESS (ONLY when Col AD Execution Gate = UNLOCKED & explicit Human START Txx)
IN_PROGRESS -> BLOCKED            (missing env / dependency / SRS ambiguity -> NEED DISCUSSION)
IN_PROGRESS -> PAUSED             (Human PAUSE or session interruption -> Handoff saved)
IN_PROGRESS -> IMPLEMENTED        (initial edits complete -> immediately enter TESTING)
IMPLEMENTED -> TESTING            (run actual test/build commands)
TESTING -> TEST_FAILED            (exit code != 0 or check fails -> fix & re-test)
TESTING -> BLOCKED                (Docker/service missing -> record NOT_EXECUTED/BLOCKED)
TESTING -> TEST_PASSED            (all applicable checks pass with log evidence)
TEST_PASSED -> REVIEW_REQUIRED    (after Task Report vN + CURRENT_HANDOFF + Excel updated)
REVIEW_REQUIRED -> APPROVED       (HUMAN ACCEPT ONLY)
REVIEW_REQUIRED -> REVISION_REQUIRED (HUMAN REQUEST CHANGES)
REVIEW_REQUIRED -> REJECTED       (HUMAN REJECT ONLY)
REVISION_REQUIRED -> IN_PROGRESS  (resume fixes -> TESTING -> REVIEW_REQUIRED with Report vN+1)
PAUSED -> IN_PROGRESS             (Human resume instruction + Handoff Acknowledgement)
BLOCKED -> IN_PROGRESS            (blocker resolved / NEED DISCUSSION answered by Human)
```

---

## 4. Current Live Task Portfolio Snapshot (`2026-12-12`)

- **Business MVP Tasks (`T01`–`T66`)**: `66 / 66` are **`NOT_STARTED`** (`Chưa bắt đầu`), `Human Decision = PENDING`.
- **Execution Gate (`Excel Col AD`)**: `T01` = **`UNLOCKED`** (`READY_FOR_T01_EXECUTION`, awaiting explicit `START T01`); `T02`–`T66` = **`LOCKED`**.
- **Harness Mode**: Markdown Unified AI Harness **`ACCEPTED`** (`APR-2026-003`); `APR-2026-008` **`ACCEPTED`** (`62 VERIFIED / 4 NEEDS_CONFIRMATION`).
