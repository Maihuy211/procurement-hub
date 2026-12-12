# UNIFIED_HARNESS_ARCHITECTURE.md

- **Date**: `2026-12-11`
- **Scope**: `UH-007`–`UH-026` (Unified AI Development & Testing Harness)
- **Trust Boundary**: Development & QA Control Plane (`.harness/` + `AGENTS.md`) — strictly separated from product `SVC-11` (`ai-service/`).

---

## 1. System Topology & Layered Design

```text
procurement-hub/
├── AGENTS.md                         <- Cross-AI canonical instruction entrypoint
└── .harness/
    ├── config/                       <- Validated YAML rules (harness, agents, models, permissions, env, testing)
    ├── storage/                      <- SQLite WAL durable state + 001_init_harness.sql migrations
    ├── core/
    │   ├── orchestrator/engine.py    <- Central workflow coordinator & gatekeeper
    │   ├── execution/manager.py      <- Execution lease locking, stage tracking & cancellation
    │   ├── lifecycle/state_machine.py<- 17-state FSM + Human-only APPROVED + T01-T66 execution lock
    │   ├── dependency/dag.py         <- DFS cycle detector & prerequisite readiness validator
    │   └── recovery/crash_recovery.py<- Interrupted scan, SHA-256 drift detection & non-destructive resume
    ├── agents/                       <- AgentRuntime + 8 Development Agents + 5 Testing Agents
    ├── providers/                    <- LLMProvider interface, RemoteEnv (NOT_CONFIGURED if unkeyed), LocalCLI, DeterministicOffline
    ├── registry/                     <- Excel T01-T66 + UH-001..030 importer + requirement-task-mapping.json
    ├── checkpoints/                  <- Atomic SHA-256 & git-bound checkpoint JSON + SQLite ledger
    ├── handoff/                      <- 20-field Pydantic/JSON-Schema handoff packages + ack ledger
    ├── testing/runner.py             <- Independent subprocess executor, secret-redacted log & result parser
    ├── approvals/gate.py             <- Human Approval Gate blocking AI self-approval
    ├── policies/enforcer.py          <- Command allow/deny, path write guard, protected input protection
    ├── context/                      <- Durable-to-Markdown/JSON context bundle generator
    ├── state/context_lookup.py       <- Scoped SRS retrieval from requirement-index.json
    ├── cli/ & harness_cli.py         <- Cross-platform operational CLI (PowerShell / Bash / Python)
    └── tests/                        <- Automated self-tests + HARNESS-DEMO-001 + Cross-AI continuity test
```

## 2. Persistence & Transactional Guarantees

- **11 Relational Tables (`001_init_harness.sql`)**: `schema_migrations`, `tasks`, `task_dependencies`, `task_transitions`, `executions`, `agent_runs`, `checkpoints`, `handoffs`, `handoff_acknowledgements`, `test_runs`, `approvals`, `audit_events` *(all mutations execute under `BEGIN IMMEDIATE` SQLite WAL transactions)*.
- **Zero Memory Reliance**: Context files (`.harness/context/*`) are purely derived projections regenerated from SQLite + Git state.
