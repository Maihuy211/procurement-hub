# HARNESS_TEST_RESULTS.md

- **Verification Date**: `2026-12-11`
- **Git Baseline Reference**: `5c0ed9b4cbbfe5b2da76954dd778de87ea910e77` (`baseline/pre-repair` + uncommitted Stage A–F deliverables)

---

## 1. Executed Test & Verification Matrix

| Check / Suite | Exact Command Executed | Exit Code | Result Status | Observed Counts / Evidence | Log / Report Artifact |
|---|---|---:|---|---|---|
| **Harness Automated Suite (`UH-027..029`)** | `python .harness/harness_cli.py --json test-run --suite harness_self --task UH-027` | `0` | **TEST_PASSED** | `9` passed, `0` failed (`HarnessCoreTests` 7 + `HARNESS-DEMO-001` 1 + `Cross-AI CLI` 1) | `.harness/logs/tests/tst_761a53036bb4.log` |
| **Backend 12-Module Gradle (Cold Rerun)** | `cd procurement-hub/backend; .\gradlew.bat test --no-daemon --rerun-tasks` | `0` | **TEST_PASSED** | `54` tasks executed; `23` tests across `:shared-kernel` (5), `:api-gateway` (1), `:procurement-service` (8), `:notification-service` (1), and `8` service ArchUnit checks PASS | Command output (`1m 25s`), tracked via `tst_cde90cfdfb56` in CLI (`exit=0`) |
| **Frontend Typecheck (`tsc`)** | `cd procurement-hub/frontend; npm run typecheck` | `0` | **TEST_PASSED** | `0` TypeScript compilation errors | Verified Stage C post-edit |
| **Frontend Unit Tests (`Vitest`)** | `python .harness/harness_cli.py --json test-run --suite frontend_unit --task UH-006` | `0` | **TEST_PASSED** | `3` tests passed across `2` files (`CatalogUnitForm.test.tsx`, `AppRouter.test.tsx`) | `.harness/logs/tests/tst_7598027b4054.log` |
| **AI Service Tests (`pytest`)** | `python .harness/harness_cli.py --json test-run --suite ai_service_unit --task UH-006` | `0` | **TEST_PASSED** | `3` passed (`test_ai_foundation.py`, `MockLLMProvider`) | `.harness/logs/tests/tst_1524fab66056.log` |
| **API & Event Schema Contracts** | `python .harness/harness_cli.py --json test-run --suite contracts --task UH-006` | `0` | **TEST_PASSED** | `jsonschema.validate()` on SRS v2.2 Error & Event envelopes + OpenAPI + AsyncAPI PASS | `.harness/logs/tests/tst_f252b43574b6.log` |
| **SRS Integrity Audit & Verify** | `python .../verify_srs_conversion.py` & `stage_b_deep_audit.py` | `0` | **PASS** | `687/687` pages, `141+` MD files, `0` broken links, `INDEX_ISSUES: {}`, `712` indexed JSON items | [SRS_INTEGRITY_AUDIT.md](../srs/SRS_INTEGRITY_AUDIT.md) |
| **Docker Compose Config** | `cd procurement-hub; docker compose config --quiet` | `0` | **PASS** | YAML syntax & dual Kafka listener valid | Direct CLI verification |
| **CLI Guard: Block `T01` Start** | `python .harness/harness_cli.py start --task T01 --agent backend_developer` | `2` | **PASS (Blocked as Designed)** | `SECURITY_OR_POLICY_BLOCK: Business task 'T01' cannot transition...` | Direct CLI execution (`T01` stays `NOT_STARTED`) |
| **CLI Guard: Block AI Self-Approval** | `python .harness/harness_cli.py approve --task UH-027 --decision ACCEPT --actor-type AI_AGENT --actor-id backend_developer` | `2` | **PASS (Blocked as Designed)** | `SECURITY_OR_POLICY_BLOCK: AI self-approval blocked`; logged `DENIED` in `audit_events` | Direct CLI execution + SQLite `audit_events` |
| **Live Compose Up / Testcontainers** | *(Not started cleanly inside Phase Foundation Boundary)* | — | **NOT_EXECUTED** | Docker Desktop `29.7.2` daemon reachable (`docker info` exit `0`), live containers intentionally not booted to keep host clean before approval | Deferred to `T01`/`T02` execution |
| **Live Remote LLM API Execution** | *(Env keys `OPENAI_API_KEY`, `ANTHROPIC_API_KEY`, `GEMINI_API_KEY` unset)* | — | **NOT_CONFIGURED** | Adapters honestly report `NOT_CONFIGURED` | `.harness/config/models.yaml` & `bootstrap` JSON |
