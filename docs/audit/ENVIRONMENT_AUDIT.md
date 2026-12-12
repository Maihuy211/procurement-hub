# ENVIRONMENT_AUDIT.md

- **Audit Date**: `2026-12-11`
- **Task ID**: `UH-001` (Stage A — Local Runtime, Toolchain & AI Provider Audit)
- **Host OS**: Windows (Windows PowerShell 5.1)
- **Workspace Path**: `c:\Users\Admin\OneDrive\Tài liệu\code\workspace\procurement-hub` *(note: contains NFD Unicode characters in `Tài liệu`)*

---

## 1. Verified Host Runtimes & Tools

| Runtime / Tool | Status | Observed Details (Command-Verified) |
|---|---|---|
| **Java (`JAVA_HOME` & JDKs)** | **AVAILABLE (Env Misconfigured)** | Host `JAVA_HOME` is set to a **non-existent path** (`JAVA_HOME_EXISTS: False` -> `C:\Program Files\Java\jdk-17`). Default `PATH` `java` is Oracle/system path; installed JDKs found include Microsoft OpenJDK 21 (`C:\Users\Admin\.jdks\ms-21.0.13.1`, verified `openjdk version "21.0.13.1" 2026-11-17 LTS`), `C:\Users\Admin\.jdks\ms-21.0.10`, `ms-21.0.11`, `corretto-22.0.2`, `jdk-23`, `temurin-24.0.2`. |
| **Gradle / Maven** | **WRAPPER BROKEN AT BASELINE** | No global `gradle` or `mvn` on `PATH`. Bundled `backend/gradlew` (`9.9.3`) fails on Windows `cmd.exe` via `%~dp0` mangling `Tài liệu`, and extracted `backend/build-logic/build/` `ReadOnly`/`ReparsePoint` attributes break `:build-logic:extractPluginRequests`. |
| **Python (Host Conda)** | **AVAILABLE** | `C:\Users\Admin\miniconda3\python.EXE` (`3.13.12`). Verified installed packages: `fitz` (PyMuPDF), `openpyxl`, `yaml` (`PyYAML`), `jsonschema`, `pydantic`, `sqlite3`. (`pytest` is absent from base Conda, present in `ai-service/.venv`). |
| **Python (`ai-service/.venv`)** | **AVAILABLE** | `ai-service\.venv\Scripts\python.exe` passes `pytest 8.3.4` (`-m pytest --version` exit `0`). |
| **Node.js / npm** | **AVAILABLE** | `node v22.18.0`, `npm 10.9.3` (verified). `frontend/node_modules` installed and working for Vitest/tsc/Vite. |
| **Git** | **AVAILABLE** | `git version 2.47.1.windows.2`. Global `user.name` (`Maihuy211`) configured. Repository initialized at `procurement-hub/.git` (`5c0ed9b`). |
| **Docker Engine & Compose** | **AVAILABLE & RUNNING** | `docker 29.7.2`, `docker compose v5.3.1`. Verified `docker info` exit `0` against `Server Version: 29.7.2` (`Docker Desktop`, WSL2 kernel `6.18.33.2-microsoft-standard-WSL2`, `8` CPUs, `7.672GiB` RAM, `0` containers running at baseline). |

---

## 2. AI Provider & Coding Tool Integrations (Names & Availability Only)

> **Security Hygiene**: Zero credential values were printed or stored. Only binary presence and environment-variable existence flags were checked.

| Integration / Variable | Status | Observed Details |
|---|---|---|
| `OPENAI_API_KEY` | **UNSET (`False`)** | Not configured in host shell environment. |
| `ANTHROPIC_API_KEY` | **UNSET (`False`)** | Not configured in host shell environment. |
| `GEMINI_API_KEY` / `GOOGLE_API_KEY` | **UNSET (`False`)** | Not configured in host shell environment. |
| `AZURE_OPENAI_API_KEY` | **UNSET (`False`)** | Not configured in host shell environment. |
| `gemini` CLI (`gemini.CMD`) | **CLI PRESENT** | `C:\Users\Admin\AppData\Roaming\npm\gemini.CMD` found on `PATH` (API key/session auth unverified for headless scripting). |
| `cursor` CLI (`cursor.CMD`) | **CLI PRESENT** | `C:\Users\Admin\AppData\Local\Programs\cursor\resources\app\bin\cursor.CMD` found on `PATH`. |
| `claude` / `codex` / `copilot` CLIs | **NOT FOUND (`None`)** | Not present on `PATH`. |

**Impact on Unified AI Harness Design (`UH-012`, `UH-013`)**:
- Because no live LLM provider API keys are configured in the environment, external LLM provider adapters must cleanly validate configuration and report **`NOT_CONFIGURED`** rather than simulating fake remote API calls.
- Deterministic local adapters (`MockDeterministicAdapter` / scripted verification adapters) plus host tool/CLI wrappers will power repeatable Harness unit/integration tests and `HARNESS-DEMO-001`, with live cross-provider execution transparently flagged `NOT_CONFIGURED`.
