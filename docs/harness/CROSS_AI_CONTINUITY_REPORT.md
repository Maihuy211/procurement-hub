# CROSS_AI_CONTINUITY_REPORT.md

- **Task IDs**: `UH-007`, `UH-019`, `UH-029`
- **Core Components**: `AGENTS.md`, `.harness/context/generator.py`, `.harness/handoff/engine.py`, `.harness/core/execution/manager.py`, `.harness/harness_cli.py bootstrap`

---

## 1. Cross-AI Transfer Architecture

Session state is externalized completely out of conversation memory into `.harness/storage/harness.db` + derived context files (`.harness/context/{PROJECT_CONTEXT.md, CURRENT_PROJECT_STATE.json, ACTIVE_TASK_CONTEXT.md, NEXT_ACTIONS.md, LAST_HANDOFF.md}`).

Transfer handshake verified in `SyntheticAndCrossAiTests.test_cross_ai_continuity_across_independent_cli_processes` (`tst_761a53036bb4`):
1. **Session A** (`backend_developer`) creates `part1.py`, persists `chk_*` + 20-field `hof_*` (`to_agent: frontend_developer`), and pauses execution (`INTERRUPTED`).
2. **Session B** runs in a **separate OS subprocess** (`harness_cli.py bootstrap --session-id ai-tool-b-fresh`) with zero shared memory and detects `agents_md_present=True`, `incomplete_executions=[...]`, and `latest_handoff`.
3. **Unacknowledged Resume Guard**: Session B attempting `resume` without calling `handoff-ack` fails (`returncode != 0`).
4. **Safe Resume**: After `handoff-ack`, `resume` transfers lease ownership cleanly and preserves `completed_subtasks=["create_part1"]` and `pending_subtasks=["create_part2_and_verify"]`.
5. **Independent Verification & Human Accept**: Session B finishes testing cleanly via `IndependentTestRunner` (`TEST_PASSED`), submits for approval, and a `HUMAN` actor marks `ACCEPT -> APPROVED`.

## 2. Live Remote LLM Switching Disclosure

- Per `.harness/config/models.yaml` and live host inspection (`bootstrap`), `OPENAI_API_KEY`, `ANTHROPIC_API_KEY`, `GEMINI_API_KEY`, and `GOOGLE_API_KEY` are **unset**.
- External remote LLM providers honestly report **`NOT_CONFIGURED`** (`H-04`). Cross-AI verification was proved across independent CLI subprocesses using the `deterministic_offline` adapter (`DETERMINISTIC_OFFLINE`) and persistent SQLite/file state.
