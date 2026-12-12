# Google Stitch MCP Setup — Procurement Hub

- **Target Stitch Project**: `https://stitch.google.com/projects/3792609349290992439` (Project ID: `3792609349290992439`)
- **Official MCP Endpoint**: `https://stitch.googleapis.com/mcp` (Streamable HTTP)
- **Authentication Header**: `X-Goog-Api-Key`
- **Secret Mechanism**: Process/session environment variable `STITCH_API_KEY` (never committed to Git, never written to config files, never stored in User/System environment variables without explicit user action)
- **Official Skills Source**: `https://github.com/google-labs-code/stitch-skills`

---

## 1. Project-Scoped MCP Configuration

All project-scoped MCP configurations reference environment variables or interactive password prompts—zero API keys are stored on disk:

| Agent / Client | Project Config Path | Key Reference Mechanism |
|---|---|---|
| **Antigravity (Project Plugin)** | `.agents/plugins/stitch-design/mcp_config.json` | `${STITCH_API_KEY}` |
| **Claude Code / Universal MCP** | `.mcp.json` | `${STITCH_API_KEY}` |
| **Cursor** | `.cursor/mcp.json` | `${env:STITCH_API_KEY}` |
| **VS Code / GitHub Copilot** | `.vscode/mcp.json` | `${input:stitch_api_key}` (masked prompt) |

> **Important Note on Antigravity Process Inheritance**: When `STITCH_API_KEY` is set only in an external terminal session (`$env:STITCH_API_KEY = "..."`), an already-running Antigravity IDE/agent process does not automatically inherit that terminal's session-only environment variable. To allow Antigravity's MCP runtime to read `${STITCH_API_KEY}`, launch Antigravity from the same terminal session where `STITCH_API_KEY` is exported (or use the agent's native MCP reload after launching from that shell).

---

## 2. Official Google Stitch Skills Installation

All 3 official Stitch plugin bundles (**16 skills total**) from `google-labs-code/stitch-skills` were installed at project scope in both:
- **Universal Agent Skills path**: `.agents/skills/<skill-name>/SKILL.md` (16 skills — discovered by Antigravity, Claude Code, Codex, Cursor, GitHub Copilot, and OpenCode)
- **Antigravity Plugin bundles**: `.agents/plugins/{stitch-design,stitch-build,stitch-utilities}/`
  > **Scope Deviation Note**: During initial setup, these 3 bundles were also mirrored to `~/.gemini/config/plugins/` (global). They are preserved untouched pending your approval; no additional global skills or global MCP edits will be made.

| Plugin Bundle | Location | Included Skills |
|---|---|---|
| **`stitch-design`** | `.agents/plugins/stitch-design/` | `stitch::code-to-design`, `stitch::generate-design`, `stitch::manage-design-system`, `stitch::extract-design-md`, `stitch::extract-static-html`, `stitch::upload-to-stitch` |
| **`stitch-build`** | `.agents/plugins/stitch-build/` | `stitch::react-components`, `stitch::react-native`, `react-vite-dashboard`, `remotion`, `shadcn-ui` |
| **`stitch-utilities`** | `.agents/plugins/stitch-utilities/` | `design-md`, `enhance-prompt`, `site-md`, `stitch-loop`, `taste-design` |

---

## 3. Secret Hygiene & `.gitignore`

- `.gitignore` already excludes `.env`, `.env.local`, `.env.*.local`, `*.pem`, `*.key`, and `.vscode/`.
- No `.env` file or plaintext API key was created in `procurement-hub/`.
- Global `~/.gemini/config/mcp_config.json` was **not** modified with a Stitch key, preserving existing global MCP servers (`context7`, `github`, `playwright`, `chrome-devtools`, `firecrawl`, `google-developer-knowledge`).

---

## 4. Unified AI Harness Compliance

- `AGENTS.md` Section 6 documents the Stitch MCP & Skills integration as tooling aids strictly subordinate to `.harness/` governance gates.
- `.harness/` governance files (`RULES.md`, `WORKFLOW.md`, `PROJECT_STATE.md`, `COMMAND_STANDARD.md`) remain unmodified.
- Business tasks `T01`–`T66` remain untouched (`0/66` started; `T01` `UNLOCKED / NOT_STARTED`, `T02`–`T66` `LOCKED`).
- No product UI code in `frontend/` was modified.
