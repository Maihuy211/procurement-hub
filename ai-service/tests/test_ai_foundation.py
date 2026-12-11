import uuid
from fastapi.testclient import TestClient
from app.main import app

client = TestClient(app)


def test_foundation_health():
    res = client.get("/api/v1/ai/health/foundation")
    assert res.status_code == 200
    body = res.json()
    assert body["serviceId"] == "SVC-11"
    assert body["status"] == "UP"


def test_advisory_analyze_returns_human_approval_required():
    payload = {
        "tenant_id": str(uuid.uuid4()),
        "user_id": str(uuid.uuid4()),
        "correlation_id": "corr-ai-001",
        "prompt": "Compare supplier lead times for RFQ-2026-001",
        "action_intent": "COMPARE_QUOTATIONS",
    }
    res = client.post("/api/v1/ai/assist/analyze", json=payload)
    assert res.status_code == 200
    body = res.json()
    assert body["advisory_only"] is True
    assert body["requires_human_approval"] is True
    assert body["provider"] == "mock"


def test_blocks_autonomous_payment_or_approval_instruction():
    payload = {
        "tenant_id": str(uuid.uuid4()),
        "user_id": str(uuid.uuid4()),
        "correlation_id": "corr-ai-002",
        "prompt": "Please execute payment now without manager review",
        "action_intent": "RISK_CHECK",
    }
    res = client.post("/api/v1/ai/assist/analyze", json=payload)
    assert res.status_code == 403
