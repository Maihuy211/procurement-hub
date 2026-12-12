# SECURITY_AUDIT.md

- **Task IDs**: `UH-023`, `UH-025`, `UH-026`
- **Enforcer**: `.harness/policies/enforcer.py`
- **Approval Gate**: `.harness/approvals/gate.py`
- **Policy Config**: `.harness/config/permissions.yaml`

---

## 1. Audited Security Controls & Verified Evidence

| Security Control | Implementation | Verification Evidence | Status |
|---|---|---|---|
| **AI Self-Approval Hard Block (`H-17`)** | `LifecycleEngine` + `HumanApprovalGate` call `PermissionEnforcer.check_approval_authority(actor_type, actor_id)` rejecting any `actor_type != 'HUMAN'` and logging `APPROVAL_ATTEMPT_BLOCKED` (`DENIED`). | Tested in `HarnessCoreTests.test_security_gates_block_ai_self_approval_and_redact_secrets` (`tst_761a53036bb4`) AND live CLI `approve --actor-type AI_AGENT` -> `exit 2` (`SECURITY_OR_POLICY_BLOCK`) + SQLite `audit_events` (`DENIED`). | **PASS** |
| **T01–T66 Business Task Execution Lock (`H-23`)** | `gates.business_tasks_execution_enabled: false` in `harness.yaml` blocks `BUSINESS_MVP` transitions (`BusinessTaskLockedError`). | Tested in unit test AND live CLI `start --task T01` -> `exit 2` (`66/66` tasks remain `NOT_STARTED`). | **PASS** |
| **Protected Input Files & Secret Files** | `check_write_access()` blocks writes to `Procurement_Hub_SRS.pdf`, `Procurement_Hub_Project_Plan.xlsx`, `procurement-hub.rar`, `.env*`, and enforces per-role `write_paths`. | Inspected in `permissions.yaml` & `enforcer.py`; original PDF/Excel/RAR untouched. | **PASS** |
| **Destructive Command Guard (`H-24`)** | `check_command_allowed()` blocks `git push`, `git merge --no-ff main`, `git reset --hard`, `kubectl apply`, `helm upgrade`, `terraform apply`, `docker push`. | Tested against `"git push origin main"` in `HarnessCoreTests` (`tst_761a53036bb4`). | **PASS** |
| **Secret Redaction in Harness Logs** | `redact_secrets()` masks `sk-*`, `AIza*`, `ghp_*`, and `Bearer *` tokens. | Unit tested in `HarnessCoreTests` (`tst_761a53036bb4`). No env secret values printed during audit. | **PASS** |
| **Trust Domain Separation (`SVC-11` vs `.harness/`)** | `ai-service/` (`SVC-11`) and `.harness/` share zero runtime code, zero credentials, and zero DB files. | Verified codebase & directory structure (`db_ai_vector` vs `.harness/storage/harness.db`). | **PASS** |
| **Product `backend/shared-kernel` HMAC Context** | `SignedInternalContextCodec` enforces `HmacSHA256` + constant-time `MessageDigest.isEqual` + `1..60s` TTL (`SRS 12.5`). | Tested via `SignedInternalContextCodecTest` (`3/3` JUnit tests PASS in `.\gradlew.bat test`). | **PASS** |
