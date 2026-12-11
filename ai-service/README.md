# Procurement Hub AI Service (`SVC-11`)

Independent Python + FastAPI + Pydantic foundation for `MOD-22` (AI Procurement Assistant).

- **Guardrail**: Strictly advisory (`advisory_only=true`, `requires_human_approval=true`). Cannot approve PR/PO, issue RFQs, sign contracts, or execute payments.
- **Run locally**: `uvicorn app.main:app --port 8090`
- **Test**: `pytest`
