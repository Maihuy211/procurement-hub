# SESSION_RULES.md — Real-Time Tracking, Locks & Cross-Tool Continuity

---

## 1. Mandatory Session Lifecycle

Every AI working session (regardless of IDE/CLI tool: Cursor, Claude Code, Codex, Copilot, Antigravity) MUST:
1. **Acquire Task Lock on Start**: Add an active row to [`./SESSION_LOG.md`](./SESSION_LOG.md) with actual `Start Time` in ISO-8601 (`+07:00`, `Asia/Ho_Chi_Minh`) BEFORE modifying any product/doc file.
2. **Prevent Concurrent Corruption**: Check `SESSION_LOG.md` and `PROJECT_STATE.md`. If another session shows `ACTIVE` on the same task without a closing handoff, treat it as `[CRASH RECOVERY]` (`PAUSED` / interrupted) and verify `git status` + `CURRENT_HANDOFF.md` before touching code.
3. **Never Fabricate Durations**: Compute `Duration` and update Excel `Giờ thực tế` (`L`) + `Start Time` (`U`) / `End Time` (`V`) / `Duration` (`W`) strictly from observed start/stop timestamps. If session history lacks a recorded start timestamp, record `UNVERIFIED_DURATION` instead of guessing.
4. **Close Cleanly on Exit or Stop**: Update `End Time`, `Duration`, `Outcome`, [`./AI_WORK_HISTORY.md`](./AI_WORK_HISTORY.md), [`../handoff/CURRENT_HANDOFF.md`](../handoff/CURRENT_HANDOFF.md), and [`../PROJECT_STATE.md`](../PROJECT_STATE.md) before finishing the turn.

---

## 2. Session Fields Required

- `Session ID`: `SESSION-YYYY-NNN` (sequential).
- `AI Tool / Model`: Exact assistant identifier + model when known.
- `Task ID`: Authorized Task ID (`HARNESS-MIGRATION`, `T01`..`T66`, `CR-*`).
- `Start Time (+07:00)` & `End Time (+07:00)`.
- `Actual Duration`: Verified minutes/hours (`L` in Excel adds approved task work).
- `Outcome`: `IN_PROGRESS` / `REVIEW_REQUIRED` / `PAUSED` / `BLOCKED` / `INTERRUPTED` / `APPROVED`.
- `Handoff ID`: Corresponding entry in `../handoff/HANDOFF_HISTORY.md`.
