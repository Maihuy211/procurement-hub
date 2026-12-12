# HARNESS_OPERATIONS_GUIDE.md

- **Operational Interface**: `procurement-hub/.harness/harness_cli.py` (wrappers `.harness/scripts/harness.ps1` & `.harness/scripts/harness.sh`)
- **Session Entrypoint**: `procurement-hub/AGENTS.md`

---

## 1. Startup & Environment Verification

From `procurement-hub/`:
```powershell
python .harness/harness_cli.py validate-config
python .harness/harness_cli.py init
python .harness/harness_cli.py --json health
```

## 2. Optional Live AI Provider Configuration

External LLM keys are not stored in the repository (`NOT_CONFIGURED` by default):
```powershell
$env:OPENAI_API_KEY = "<your-key>"      # enables openai_responses
$env:ANTHROPIC_API_KEY = "<your-key>"   # enables anthropic_messages
$env:GEMINI_API_KEY = "<your-key>"      # enables gemini_api
```

## 3. Exact Verification Test Commands

```powershell
# Unified Harness self-tests (includes HARNESS-DEMO-001 + Cross-AI subprocess continuity)
python .harness/harness_cli.py --json test-run --suite harness_self --task UH-027

# Monorepo foundation suites via Independent Testing Harness
python .harness/harness_cli.py --json test-run --suite contracts --task UH-006
python .harness/harness_cli.py --json test-run --suite backend_unit --task UH-006
python .harness/harness_cli.py --json test-run --suite frontend_unit --task UH-006
python .harness/harness_cli.py --json test-run --suite ai_service_unit --task UH-006
```

## 4. Workflows: Execution, Recovery, Handoff & AI Switching

- **Inspect Task & SRS Context**:
  ```powershell
  python .harness/harness_cli.py task-show T01
  python .harness/harness_cli.py check-deps T01
  python .harness/harness_cli.py --json trace-check --task T01
  ```
- **Switch AI Session / Crash Recovery**:
  ```powershell
  python .harness/harness_cli.py --json bootstrap --session-id "cursor-session-2"
  python .harness/harness_cli.py recovery-scan
  python .harness/harness_cli.py recovery-plan --execution <EXEC_ID>
  python .harness/harness_cli.py handoff-ack --handoff <HANDOFF_ID> --agent backend_developer --session-id "cursor-session-2"
  python .harness/harness_cli.py resume --execution <EXEC_ID> --agent backend_developer --session-id "cursor-session-2"
  ```
- **Human Approval Gate (Strictly Human Actor)**:
  ```powershell
  python .harness/harness_cli.py approve --task <TASK_ID> --decision ACCEPT --actor-type HUMAN --actor-id "human:owner" --comment "Verified"
  ```

## 5. Known Limitations & Remaining Blockers

1. **Remote LLM Providers (`NOT_CONFIGURED`)**: Unattended live OpenAI/Anthropic/Gemini transport requires setting provider env keys and enabling HTTP transport hooks.
2. **Excel `Dependencies` Column Absent**: `Procurement_Hub_Project_Plan.xlsx` lacks a native `Dependencies` column (`SRS-SPEC-005`); `T01`–`T66` prerequisites carry explicit `UNRESOLVED_IN_EXCEL` annotations until reviewed per task.
3. **`T01`–`T66` Locked Intentionally (`H-23`)**: Set `gates.business_tasks_execution_enabled: true` in `.harness/config/harness.yaml` **only** after the human user issues `ACCEPT` on this foundation + harness baseline.
4. **Live Multi-Container Compose Runtime**: `docker-compose.yml` syntax passes (`exit 0`) and Docker Engine `29.7.2` is running, but live container startup (`up-infra.ps1`) and Testcontainers suites were not launched during this non-destructive foundation phase.
