# AGENT_INSTRUCTIONS_REPORT.md

- **Task ID**: `UH-007`
- **Root Artifact**: `procurement-hub/AGENTS.md`
- **Companion Protocol**: `.harness/README.md` & `python .harness/harness_cli.py bootstrap`

---

## 1. Cross-Tool Bootstrap Coverage

Because different AI coding assistants vary in whether they auto-load repository instruction files:

1. **Tools Reading Root `AGENTS.md` (e.g., Codex / Cursor / compatible IDEs)**: Immediately receive the 7-step session startup protocol, the 8-level source-of-truth hierarchy, the `T01`–`T66` lock rule, and the prohibition on AI self-approval or auto-push.
2. **Tools Without Automatic `AGENTS.md` Ingestion**: `AGENTS.md` Sec. 1 Step 2 and `.harness/README.md` define an explicit single-command entrypoint:
   - Windows PowerShell: `python .harness/harness_cli.py --json bootstrap --session-id "<ai-tool-session>"`
   - Linux / macOS shell: `sh .harness/scripts/harness.sh --json bootstrap --session-id "<ai-tool-session>"`
3. **Host Tool Observation (`ENVIRONMENT_AUDIT.md`)**: `cursor.CMD` and `gemini.CMD` binaries were detected on host `PATH`, while `claude`, `codex`, and `copilot` CLIs were not installed and remote LLM env keys (`OPENAI_API_KEY`, `ANTHROPIC_API_KEY`, `GEMINI_API_KEY`) were unset (`NOT_CONFIGURED`). No claim is made that external providers auto-execute without configuration.
