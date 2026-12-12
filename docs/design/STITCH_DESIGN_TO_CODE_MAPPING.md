# Google Stitch Design-to-Code Mapping Plan — Procurement Hub

- **Visual Source of Truth**: Google Stitch Project `3792609349290992439` (`https://stitch.google.com/projects/3792609349290992439`)
- **Live Stitch Extraction Status**: **VERIFIED_COMPLETE** (`2026-12-12T04:30:00+07:00`, `77` screens + `1` Design System retrieved; see [STITCH_DESIGN_INVENTORY.md](./STITCH_DESIGN_INVENTORY.md) & [STITCH_MCP_VERIFICATION.md](./STITCH_MCP_VERIFICATION.md))
- **Governance Gate**: UI implementation MUST NOT start outside authorized `T01`–`T66` tasks under `.harness/RULES.md` and `AGENTS.md`.

---

## 1. Verified Current Frontend Baseline (`frontend/`)

Inspected directly on disk (`frontend/package.json`, `frontend/tailwind.config.js`, `frontend/src/`, `docs/development/FRONTEND_GUIDE.md`):

- **Core Stack**: `react` `^18.3.1`, `react-dom` `^18.3.1`, `typescript` `^5.6.3`, `vite` `^6.0.5`, `tailwindcss` `^3.4.17`
- **Routing & State**: `react-router-dom` `^6.28.0`, `@tanstack/react-query` `^5.62.7`
- **Forms & Validation**: `react-hook-form` `^7.54.2`, `@hookform/resolvers` `^3.9.1`, `zod` `^3.24.1`
- **UI & Charts**: `lucide-react` `^0.468.0`, `class-variance-authority` `^0.7.1`, `clsx` `^2.1.1`, `tailwind-merge` `^2.5.5`, `recharts` `^2.15.0`
- **Testing**: `vitest` `^2.1.8`, `@testing-library/react` `^16.1.0`, `@testing-library/jest-dom` `^6.6.3`, `jsdom` `^25.0.1`
- **Current Tailwind Tokens** (`frontend/tailwind.config.js`): `brand.navy` (`#1E3A5F`), `brand.slate` (`#334155`), `brand.accent` (`#2563EB`)
- **Existing `frontend/src/` Structure**:
  - `app/layouts/AppLayout.tsx`, `app/providers/AppProviders.tsx`, `app/router/AppRouter.tsx`
  - `components/common/`, `components/forms/`, `components/ui/Button.tsx`
  - `services/apiClient.ts` (`X-Correlation-Id`, `ApiRequestError`), `utils/cn.ts`
  - `features/`: `ai-assistant`, `approvals`, `authentication`, `contracts`, `dashboard`, `finance`, `organizations`, `procurement-requests`, `purchase-orders`, `quotations`, `reports`, `sourcing`, `suppliers`, `warehouse`

---

## 2. Target Stitch-to-Code Workflow (Once Live MCP Connects & Task Is Authorized)

1. **Extract Design System (`design-md`)**:
   - Generate `DESIGN.md` from Stitch project `3792609349290992439` capturing Light Mode, Dark Mode, typography, spacing, and color tokens.
2. **Map Tokens to Tailwind (`frontend/tailwind.config.js` & `frontend/src/index.css`)**:
   - Align CSS variables (`:root` and `.dark`) and Tailwind `theme.extend` with `DESIGN.md` tokens while preserving `frontend/src/utils/cn.ts` and `class-variance-authority` patterns.
3. **Map Reusable Components (`frontend/src/components/`)**:
   - Map Stitch primitives into `frontend/src/components/ui/` (extending `Button.tsx` and adding missing primitives), `components/forms/`, and `components/common/`.
4. **Map Feature Screens (`frontend/src/features/*` & `app/router/AppRouter.tsx`)**:
   - Use `stitch::react-components` and `react-vite-dashboard` to translate each authorized Stitch screen into its matching `frontend/src/features/<feature>/` module, wired to `services/apiClient.ts` and TanStack Query hooks.
5. **Verify (`npm run typecheck`, `npm run test`, `npm run build`)**:
   - Run full TypeScript, Vitest, and Vite build verification per `.harness/RULES.md` before submitting `TASK-<ID>-REPORT-v<N>.md` for Human `ACCEPT`.

---

## 3. Screen-to-Feature Mapping Table (Pending Authorized UI Tasks)

| Stitch Screen | Target `frontend/src/` Path | Authorized Harness Task | Mapping Status |
|---|---|---|---|
| Buyer & Supplier Registration (`node_6681959284707217404`, `node_14836326262726133650`) | `features/authentication/` | *Per Excel Task Plan* | `INVENTORY_CAPTURED (Awaiting Authorized Task)` |
| Light/Dark Landing & App Shell (`node_6094354341811283933`, `node_15132504087716865737`, + `63` Desktop screens) | `app/layouts/AppLayout.tsx`, `features/dashboard/` | *Per Excel Task Plan* | `INVENTORY_CAPTURED (Awaiting Authorized Task)` |
| Remaining Screens & `14` Modal/Alert Patterns (`77` total in [STITCH_DESIGN_INVENTORY.md](./STITCH_DESIGN_INVENTORY.md)) | `features/*`, `components/ui/` | *Per Excel Task Plan* | `INVENTORY_CAPTURED (Awaiting Authorized Task)` |
