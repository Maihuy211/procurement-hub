# PENDING_APPROVAL.md — Items Currently Waiting for Human Decision

- **Current Gate State**: **`READY_FOR_T01_EXECUTION`** (`T01` Gate: **`UNLOCKED`** | `T01` Status: **`NOT_STARTED`** | `T02`–`T66`: **`LOCKED`** | `T67`: **Absent**)
- **Markdown Harness Migration & Stage M Cleanup**: **`ACCEPTED`** (`2026-12-11T10:27:09+07:00`, `APR-2026-003`)
- **Final Controlled Decisions (`APR-2026-008`)**: **`ACCEPTED`** (`2026-12-12T02:56:44+07:00` — `62 VERIFIED`, `4 NEEDS_CONFIRMATION` on `T07, T09, T14, T52` — `DEC-013..019`)
- **Business Tasks (`T01`–`T66`) Executing Right Now**: **None (`0 / 66` — ALL strictly `NOT_STARTED` / `Chưa bắt đầu`; `T01` `UNLOCKED` awaiting start instruction; `T02`–`T66` `LOCKED`; `T67` NOT created)**

---

## Pending Item (`APR-2026-009`) — Remaining Unresolved Decisions & Proposed CRs

Per `APR-2026-008` Sections `1–9`, the controlled governance/ownership updates were applied cleanly to Excel & documentation, while **all unresolved technical gaps (`INSUFFICIENT_EVIDENCE`) and unauthorized scope/effort CRs remain `PENDING` without guessing**:

- **Reference Reports**:
  - [`../reports/FINAL_DECISION_APPLICATION_REPORT.md`](../reports/FINAL_DECISION_APPLICATION_REPORT.md)
  - [`../reports/DEPENDENCY_BEFORE_AFTER_FINAL.md`](../reports/DEPENDENCY_BEFORE_AFTER_FINAL.md)
  - [`../reports/FINAL_CR_PROPOSALS.md`](../reports/FINAL_CR_PROPOSALS.md)
  - [`../reports/FINAL_TASK_OWNERSHIP_EVIDENCE.md`](../reports/FINAL_TASK_OWNERSHIP_EVIDENCE.md)

### Explicit Items Requiring Human Decision (`NEEDS_CONFIRMATION` / `PENDING CR`)

1. **`T07` & `T09` (`[NEEDS_CONFIRMATION]` — Technical Contract Gaps Under `CR-PROP-001`)**:
   - Confirm exact Redis `user:auth_ver:{userId}` **key value encoding** (decimal string vs JSON), **numeric TTL**, **`allkeys-lru` eviction interaction**, and **post-commit `SET` vs `DEL` timing**.
   - Confirm **`API-INT-003` Gateway Service Token** mechanism (`X-Gateway-Service-Token` / mTLS / service claim distinct from user `SignedInternalContext`) and exact response/error schema.
   - Confirm **`ENT-001 platform_users`** TOTP secret/backup recovery code column storage & whether `platform_users` carries an `auth_version` column for immediate Platform Admin revocation (`INSUF-02`).
2. **`T14` (`[NEEDS_CONFIRMATION]` — `CR-PROP-003` MinIO Task Assignment & Route Parity)**:
   - MinIO `DEC-002` placement in `backend/shared-kernel` + 8 scope constraints are **approved** (`0` code written), **but exact task hours/scope are still pending CR authorization**: choose helper impl task (**`T04 +1h`** vs dedicated **`CR-MINIO-01`**), confirm upload integration tasks (**`T14/T15` `API-SUP-004`**, **`T19`**, **`T51/T55`**) + `T14 -> T04` dep if applicable, and confirm `/api/v1/auth/register` (`API-AUTH-001`) vs `/suppliers/register` routing.
3. **`T52` (`[NEEDS_CONFIRMATION]` — `CR-PROP-005` Proposed `API-INT-014` & `API-AUD-003` Ownership)**:
   - `ENT-089` (`T08`, `db_identity_org`) and `ENT-090` (`T50/T52`, `db_finance`) are separated with Cross-DB SQL forbidden. Authorize **`CR-PROP-005`** assigning **`API-AUD-003`** and proposed **`API-INT-014`** (`POST /internal/v1/integrations/verify-webhook-hmac` — zero secret exposure) to a specific `SVC-01` task (**`T53`** vs dedicated **`CR-INT-01`**) and adding its dependency onto `T52`.
4. **`SVC-07 BR-032` Budget Audit (`CR-PROP-006` — Separate Pending CR)**:
   - `T28` and `T53` remain untouched. Authorize **`CR-PROP-006`** scope & effort: **Option A (`T17 + T51 + T52` `SVC-07` `outbox_events` producers -> `ph.audit.events`)** vs **Option B (`CR-AUD-W2` dedicated W2 Audit Emission CR task)** ahead of `T53`/`T65`.
5. **`T01` Execution Gate (`UNLOCKED — NOT_STARTED`)**:
   - **`T01` is `UNLOCKED`** under `APR-2026-008` (`READY_FOR_T01_EXECUTION`), with `T01` status kept `NOT_STARTED` and `T02`–`T66` kept `LOCKED`. **DO NOT start `T01`** until the user issues an explicit instruction to begin `T01`. Remaining `APR-2026-009` items (`1`–`4` above) must still be resolved before their downstream tasks (`T04/T07/T08/T09/T14/T52`) are unlocked/executed.
