# Google Stitch MCP Verification Report — Procurement Hub

- **Verification Date**: `2026-12-12T04:30:00+07:00` (`Asia/Ho_Chi_Minh`)
- **Workspace**: `procurement-hub/` (`main` branch)
- **Target Stitch Project**: `3792609349290992439` (`https://stitch.google.com/projects/3792609349290992439`)
- **Official MCP Endpoint**: `https://stitch.googleapis.com/mcp`

---

## 1. Verification Summary Matrix

| Check | Status | Observed Evidence |
|---|---|---|
| **OS & Shell** | **PASS** | Windows, PowerShell 5.1 |
| **Node.js / npm / npx / Git** | **PASS** | Node `v22.18.0`, npm `10.9.3`, npx `10.9.3`, git `2.47.1.windows.2` |
| **`STITCH_API_KEY` in Agent Process Env** | **PASS** | `[Environment]::GetEnvironmentVariable('STITCH_API_KEY')` verified: `SET=True`, `LEN=53`, `HAS_CTRL=False` (value never printed or stored) |
| **Official `stitch-skills` Installation** | **PASS (Untouched)** | `16` skills in `.agents/skills/` and `.agents/plugins/{stitch-design,stitch-build,stitch-utilities}/` preserved without reinstallation |
| **Project-Scoped MCP Config Files** | **PASS** | `.agents/plugins/stitch-design/mcp_config.json`, `.mcp.json`, `.cursor/mcp.json`, `.vscode/mcp.json` present and valid (zero secrets on disk) |
| **Existing Global Config Preserved** | **PASS** | `~/.gemini/config/mcp_config.json` and global skills untouched |
| **Antigravity Built-In MCP Client (`stitch-design_stitch`)** | **STALE / `Unauthorized`** | `call_mcp_tool(ServerName="stitch-design_stitch", ToolName="list_projects")` returned `Encountered error in tool execution: calling "tools/call": sending "tools/call": Unauthorized`; the Antigravity MCP host has not reconnected `stitch-design_stitch` with the updated session env (requires MCP server reload/reconnect in Antigravity UI) |
| **Live Stitch MCP Endpoint (`https://stitch.googleapis.com/mcp`)** | **PASS (`HTTP 200`)** | Direct JSON-RPC `tools/call` with `X-Goog-Api-Key: $env:STITCH_API_KEY` succeeded (`HTTP 200`) for `list_projects`, `get_project`, `list_screens`, `list_design_systems`, `get_screen`, and `download_file` |
| **Stitch Project `3792609349290992439` Access** | **PASS** | Retrieved `projects/3792609349290992439` (`Procurement Hub UI System`, `DESIGN_V2`, `PRIVATE`, `OWNER`, updated `2026-12-11T21:22:37.521968Z`) |
| **Screens, Themes, Tokens, Components & Assets** | **PASS** | Retrieved `77` screens (`78` `screenInstances` including `1` `DESIGN_SYSTEM_INSTANCE`), `1` Design System (`Procurement Hub - Design System`) with `DESIGN.md`, `12` color tokens (Light/Dark), `11` typography tokens, `7` spacing tokens, `6` radius tokens, `5` HTML component sets, and `3` SVG logo upload references. Documented in [STITCH_DESIGN_INVENTORY.md](./STITCH_DESIGN_INVENTORY.md) |
| **Secret Exposure Check** | **PASS** | Zero API keys written to config files, Markdown, `.env`, logs, or Git |
| **Unified AI Harness Compliance** | **PASS** | `AGENTS.md`, `.harness/`, `Procurement_Hub_Project_Plan.xlsx`, and `T01`–`T66` untouched; zero UI screens implemented |

---

## 2. Live MCP Tool Call Evidence (`https://stitch.googleapis.com/mcp`)

| MCP Tool | Arguments | HTTP Status | Observed Result |
|---|---|---|---|
| `list_projects` | `{}` | `200` | `1` project: `projects/3792609349290992439` (`Procurement Hub UI System`) |
| `get_project` | `{"name": "projects/3792609349290992439"}` | `200` | `38,582` bytes; `78` `screenInstances` (`77` screens + `1` `DESIGN_SYSTEM_INSTANCE` `node_17252421760147512150`) |
| `list_screens` | `{"projectId": "3792609349290992439"}` | `200` | `50,630` bytes; `77` screens (`63` Desktop pages + `14` Modal/Toast patterns) |
| `list_design_systems` | `{"projectId": "3792609349290992439"}` | `200` | `120,692` bytes; `1` Design System (`assets/canvas_node_node_17252421760147512150` — `Procurement Hub - Design System`) |
| `get_screen` | `{"name": "projects/3792609349290992439/screens/node_6681959284707217404"}` (and 4 other screens) | `200` | Returned screen metadata + `htmlCode` reference (`projects/3792609349290992439/files/<node_id>`, `text/html`) |
| `download_file` | `{"name": "projects/3792609349290992439/files/node_6681959284707217404"}` | `200` | `101,889` bytes JSON containing `48,055`-char HTML for `Đăng ký Doanh nghiệp (Buyer Portal)` |

---

## 3. Antigravity Built-In MCP Host Note

- Although the current Antigravity agent process inherited `STITCH_API_KEY` (`SET=True`, `LEN=53`, `HAS_CTRL=False`) and direct calls to `https://stitch.googleapis.com/mcp` succeed with `HTTP 200`, Antigravity's internal MCP client `stitch-design_stitch` still returned `Unauthorized` during `call_mcp_tool`.
- This indicates the Antigravity IDE/MCP host still holds a stale `stitch-design_stitch` connection from before `STITCH_API_KEY` was fixed. Reconnecting/restarting the `stitch` MCP server in Antigravity's MCP Manager (or restarting the Antigravity host process) will clear that cached `Unauthorized` state for `call_mcp_tool`.

---

## 4. Discovered Stitch MCP Tools (`stitch-design_stitch` — 18 Tools)

Observed in `~/.gemini/antigravity/mcp/stitch-design_stitch/`:

- `apply_design_system`
- `create_design_system`
- `create_design_system_from_design_md`
- `create_project`
- `delete_project`
- `download_file`
- `edit_screens`
- `generate_screen_from_text`
- `generate_variants`
- `get_project`
- `get_screen`
- `list_design_systems`
- `list_projects`
- `list_screens`
- `update_design_system`
- `update_project`
- `update_screen`
- `upload_design_md`
