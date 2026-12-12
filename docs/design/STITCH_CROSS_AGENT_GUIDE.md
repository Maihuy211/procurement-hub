# Google Stitch Cross-Agent Integration Guide — Procurement Hub

This guide ensures Procurement Hub's Google Stitch MCP integration and Design Skills work portably across AI Coding Agents without vendor lock-in.

---

## 1. Shared Connection Contract

| Parameter | Value |
|---|---|
| **MCP Endpoint** | `https://stitch.googleapis.com/mcp` |
| **Transport** | Streamable HTTP (`http`) |
| **Auth Header** | `X-Goog-Api-Key` |
| **Environment Variable** | `STITCH_API_KEY` |
| **Target Project URL** | `https://stitch.google.com/projects/3792609349290992439` |
| **Official Skills Repo** | `https://github.com/google-labs-code/stitch-skills` |

---

## 2. Agent-Specific Configuration Matrix

| Agent | Project Config Path | Global Config Path | Auth Header Syntax | Status in Repo |
|---|---|---|---|---|
| **Antigravity** | `.agents/plugins/stitch-design/mcp_config.json` | `~/.gemini/config/mcp_config.json` | `"X-Goog-Api-Key": "${STITCH_API_KEY}"` | Direct HTTPS endpoint verified `HTTP 200` (`STITCH_MCP_VERIFICATION.md`); built-in `stitch-design_stitch` client requires MCP reconnect/reload |
| **Claude Code** | `.mcp.json` | `~/.claude.json` (via `claude mcp add --scope user`) | `"X-Goog-Api-Key": "${STITCH_API_KEY}"` | Project `.mcp.json` created (not tested with Claude CLI) |
| **OpenAI Codex** | `.codex/config.toml` (if project-scoped) | `~/.codex/config.toml` | `[mcp_servers.stitch.env_http_headers]` -> `X-Goog-Api-Key = "STITCH_API_KEY"` | Documented only (not configured) |
| **Cursor** | `.cursor/mcp.json` | `~/.cursor/mcp.json` | `"X-Goog-Api-Key": "${env:STITCH_API_KEY}"` | Project `.cursor/mcp.json` created (not tested in Cursor) |
| **VS Code / GitHub Copilot** | `.vscode/mcp.json` | User `mcp.json` | `"X-Goog-Api-Key": "${input:stitch_api_key}"` | Project `.vscode/mcp.json` created (not tested in VS Code) |
| **OpenCode** | `opencode.json` | `~/.config/opencode/opencode.json` | `"X-Goog-Api-Key": "{env:STITCH_API_KEY}"` | Documented only (not configured) |

### OpenAI Codex Snippet (`~/.codex/config.toml`)

```toml
[mcp_servers.stitch]
url = "https://stitch.googleapis.com/mcp"

[mcp_servers.stitch.env_http_headers]
X-Goog-Api-Key = "STITCH_API_KEY"
```

---

## 3. Required Skills & Cross-Agent Discovery

All 16 official Stitch skills are already installed at project scope in:
- `.agents/skills/<skill-name>/SKILL.md` (universal Agent Skills standard — auto-discovered by Antigravity, Claude Code, Codex, Cursor, GitHub Copilot, and OpenCode)
- `.agents/plugins/{stitch-design,stitch-build,stitch-utilities}/` (Antigravity plugin bundles)

For global installation in other agents, install from `google-labs-code/stitch-skills` using the universal Skills CLI:

```bash
# Project-scoped install (auto-detects or targets specific agent)
npx skills add google-labs-code/stitch-skills --skill '*'

# Or target a specific agent globally (-g)
npx skills add google-labs-code/stitch-skills --skill '*' -a claude-code -g
npx skills add google-labs-code/stitch-skills --skill '*' -a cursor -g
npx skills add google-labs-code/stitch-skills --skill '*' -a codex -g
npx skills add google-labs-code/stitch-skills --skill '*' -a github-copilot -g
```

---

## 4. Connection Verification Procedure

1. Ensure `STITCH_API_KEY` is exported in the **same terminal session** used to launch the coding agent:
   - PowerShell: `$env:STITCH_API_KEY = "<your-key>"` (or masked via `Read-Host -AsSecureString`)
   - Bash/Zsh: `export STITCH_API_KEY="<your-key>"`
2. Start the agent from that shell and open MCP status (`/mcp` in Antigravity/Claude Code, or MCP panel in Cursor/VS Code).
3. Confirm `stitch` reports connected and exposes Stitch project/screen tools.
4. Run a read-only query against project `3792609349290992439` to list screens.

---

## 5. Troubleshooting

| Symptom | Likely Cause | Fix |
|---|---|---|
| `401 Unauthorized` / `403 Forbidden` | `STITCH_API_KEY` missing, expired, or not inherited by agent process | Export `STITCH_API_KEY` in the shell **before** launching the agent; verify key in Stitch Settings -> API Keys |
| Agent shows `stitch` server but 0 tools | Client did not reload MCP config after edit | Restart the agent session or reload MCP servers in UI |
| Env var `${STITCH_API_KEY}` not expanded | Client expects `${env:STITCH_API_KEY}` (Cursor) or literal header in user-only global config | Use the client-specific syntax from Section 2 |
| Skills not discovered | Agent looks in `.agents/skills/` or `~/.claude/skills/` instead of `.agents/plugins/` | Run `npx skills add google-labs-code/stitch-skills --skill '*' -a <agent>` |

---

## 6. Migrating Between Agents

1. **Harness State**: Always follow `AGENTS.md` Steps 1–12 and `.harness/handoff/CURRENT_HANDOFF.md` so task state (`T01`–`T66`) stays synchronized.
2. **MCP**: Export `STITCH_API_KEY` in the new agent's launch shell; project configs (`.mcp.json`, `.cursor/mcp.json`, `.vscode/mcp.json`, `.agents/plugins/stitch-design/mcp_config.json`) are already in place.
3. **Skills**: Run `npx skills add google-labs-code/stitch-skills --skill '*' -a <new-agent>` if the new agent does not read `.agents/plugins/`.
