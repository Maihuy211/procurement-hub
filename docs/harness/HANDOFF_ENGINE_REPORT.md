# HANDOFF_ENGINE_REPORT.md

- **Task ID**: `UH-018`
- **Implementation**: `.harness/handoff/engine.py`
- **Schema Validation**: `.harness/registry/schemas/handoff.schema.json` + Pydantic `HandoffPackage`

---

## 1. Handoff Package Contract (All 20 Mandatory Fields Enforced)

Every generated handoff (`hof_<hex12>`) validates and persists to SQLite (`handoffs`) plus `.harness/handoff/<task_id>/<handoff_id>.json` & `.md`:
1. `task_id`
2. `original_requirement`
3. `srs_references`
4. `acceptance_criteria`
5. `analysis`
6. `implementation_plan`
7. `completed_work`
8. `files_created`
9. `files_modified`
10. `files_deleted`
11. `architecture_decisions`
12. `api_database_changes`
13. `exact_test_commands`
14. `actual_test_results`
15. `evidence_references`
16. `commit_or_snapshot_id`
17. `known_issues` *(automatically appends `MISSING_TEST_EVIDENCE` warning when `test_runs` is empty)*
18. `remaining_work`
19. `next_recommended_action`
20. `approval_status`

## 2. Receiver Acknowledgement Enforcement

- Receiving session/agent must record an explicit `handoff_acknowledgements` row (`python .harness/harness_cli.py handoff-ack --handoff <id> --agent <role> --session-id <sess>`).
- Verified in `test_cross_ai_continuity_across_independent_cli_processes` (`tst_761a53036bb4`): calling `resume` under a new agent role without prior acknowledgement exits non-zero (`RuntimeError`), and succeeds immediately after `handoff-ack`.
