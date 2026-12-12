# REPORT_RULES.md — Task Reporting, Evidence & Honest Progress Rules

---

## 1. Mandatory Reporting Triggers

Every task reaching `REVIEW_REQUIRED` (or halting at `BLOCKED` / `TEST_FAILED` / `REVISION_REQUIRED`) MUST produce a dedicated report under `.harness/reports/tasks/` following [`./TASK_REPORT_TEMPLATE.md`](./TASK_REPORT_TEMPLATE.md) (Sections `A`–`H`, including Work Completion Matrix and 7-state test outcomes `PASS | FAIL | BLOCKED | NOT_EXECUTED | NOT_CONFIGURED | NOT_VERIFIED | NOT_APPLICABLE`):

- **File Naming**: `.harness/reports/tasks/TASK-<TASK_ID>-REPORT-v<N>.md` (e.g., `TASK-T05-REPORT-v1.md`, revision `TASK-T05-REPORT-v2.md`).
- **Never Overwrite Previous Versions**: Retain `v1` cleanly when creating `v2` after `REQUEST CHANGES`.

---

## 2. Strictly Verified Content Rules

1. **Verifiable Testing Only (`Stage H`)**: Every test claim MUST include command, working directory, start/end timestamps (`+07:00`), exit code, counts (`pass/fail/skip`), environment, Git revision, and saved log path.
2. **Real Timestamps Only**: Never estimate or round start/end time or elapsed duration (`Asia/Ho_Chi_Minh`, `+07:00`).
3. **Zero Fabricated File Paths / Citations**: Inspect actual `git status`, `git diff`, and terminal outputs before listing files or results.
4. **Honest Assessment Only (`Stage I Sec. H`)**: `Final AI Assessment` MUST be one of `READY_FOR_REVIEW`, `INCOMPLETE`, `BLOCKED`, `TEST_FAILED`. AI NEVER writes `APPROVED`.
5. **Project Progress Integrity**: [`./PROJECT_PROGRESS_REPORT.md`](./PROJECT_PROGRESS_REPORT.md) reports strictly verified `T01`–`T66` Excel status (`APPROVED` count / `66`) separately from foundation/migration progress.

---

## 3. Standard Product Build, Runtime & Test Suite Command Matrix

Migrated cleanly from deprecated `.harness/config/{testing.yaml, environments.yaml}` so all AI coding tools execute native project tests uniformly:

| Suite / Check | Working Dir | Windows Command | Linux/macOS Command | Runtime Baseline |
|---|---|---|---|---|
| **Contract Schemas** (`contracts`) | `.` | `python tests/contract/validate_contracts.py` | `python3 tests/contract/validate_contracts.py` | Python 3.11+ (`jsonschema`) |
| **Shared Kernel** (`shared_kernel`) | `backend/` | `.\gradlew.bat :shared-kernel:test --no-daemon` | `./gradlew :shared-kernel:test --no-daemon` | Java 21 (`~/.jdks/ms-21*`) |
| **Backend All Modules** (`backend_unit`) | `backend/` | `.\gradlew.bat test --no-daemon` | `./gradlew test --no-daemon` | Java 21, JUnit 5, ArchUnit, H2/Testcontainers |
| **Frontend UI** (`frontend_unit`) | `frontend/` | `npm test -- --run` | `npm test -- --run` | Node 20+, Vitest, RTL |
| **AI Service (`SVC-11`)** (`ai_service_unit`) | `ai-service/` | `.venv\Scripts\python.exe -m pytest -v` | `.venv/bin/python -m pytest -v` | Isolated `.venv` Python, pytest |
| **Docker Infra Stack** (`docker`) | `.` | `docker compose -f docker-compose.yml config --quiet` | `docker compose -f docker-compose.yml config --quiet` | Docker Engine (`required_for_integration_containers: true`) |
