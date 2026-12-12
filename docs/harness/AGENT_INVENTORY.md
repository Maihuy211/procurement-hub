# AGENT_INVENTORY.md

- **Source Config**: `.harness/config/agents.yaml`
- **Runtime Manager**: `.harness/agents/shared/runtime.py`
- **Verified Agent Count**: `13` (`8` Development Agents + `5` Testing Agents), verified in `HarnessCoreTests.test_config_and_agents_inventory_valid` (`tst_761a53036bb4`). All `13` have `can_approve: false`.

---

## 1. Development Agents (`UH-020`: 8 Roles)

| Agent Name | Role | Write Scope (`permissions` enforced) | Implementation Handler |
|---|---|---|---|
| `requirement_analyst` | Requirement Analyst | `.harness/reports/`, `.harness/context/` | `.harness/agents/development/registry.py` |
| `software_architect` | Software Architect | `.harness/reports/`, `docs/architecture/` | `.harness/agents/development/registry.py` |
| `backend_developer` | Backend Developer | `backend/`, `contracts/`, `infrastructure/` | `.harness/agents/development/registry.py` |
| `frontend_developer` | Frontend Developer | `frontend/`, `contracts/` | `.harness/agents/development/registry.py` |
| `ai_service_developer` | AI Service Developer | `ai-service/` | `.harness/agents/development/registry.py` |
| `database_engineer` | Database Engineer | `backend/`, `infrastructure/postgres/`, `docs/database/` | `.harness/agents/development/registry.py` |
| `code_reviewer` | Code Reviewer | `.harness/reports/` | `.harness/agents/development/registry.py` |
| `documentation_agent` | Documentation Agent | `docs/`, `.harness/context/`, `.harness/reports/`, `AGENTS.md` | `.harness/agents/development/registry.py` |

## 2. Testing Agents (`UH-021`: 5 Roles)

| Agent Name | Role | Independent Authority | Implementation Handler |
|---|---|---|---|
| `test_planner` | Test Planner | Plans suites mapped to FR/NFR/CONC/SEC IDs | `.harness/agents/testing/registry.py` |
| `test_executor` | Test Executor | Executes real subprocesses via `IndependentTestRunner` (`runner.py`) | `.harness/agents/testing/registry.py` |
| `security_tester` | Security Tester | Checks self-approval blocks, secret redaction, boundaries | `.harness/agents/testing/registry.py` |
| `qa_acceptance_agent` | QA Acceptance Agent | Verifies `TEST_PASSED` evidence before human handoff (cannot approve) | `.harness/agents/testing/registry.py` |
| `regression_testing_agent` | Regression Testing Agent | Tracks cross-module regression runs after changes/resume | `.harness/agents/testing/registry.py` |
