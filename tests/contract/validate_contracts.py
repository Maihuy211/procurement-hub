"""Contract validation suite for Procurement Hub (OpenAPI, AsyncAPI, JSON Schemas, Event Envelopes)."""
import json
from pathlib import Path
import yaml

ROOT = Path(__file__).resolve().parents[2]
CONTRACTS = ROOT / "contracts"


def validate_contracts() -> None:
    error_schema = json.loads((CONTRACTS / "schemas" / "error-envelope.v1.json").read_text(encoding="utf-8"))
    assert "error" in error_schema["required"]

    event_schema = json.loads((CONTRACTS / "schemas" / "event-envelope.v1.json").read_text(encoding="utf-8"))
    for req_field in ("eventId", "eventType", "schemaVersion", "tenantId"):
        assert req_field in event_schema["required"], f"Missing required field {req_field}"

    sample_event = json.loads(
        (CONTRACTS / "events" / "ph.sourcing.events.catalog-unit-registered.v1.json").read_text(encoding="utf-8")
    )
    for req_field in event_schema["required"]:
        assert req_field in sample_event, f"Sample event missing {req_field}"

    openapi = yaml.safe_load((CONTRACTS / "openapi" / "procurement-hub-foundation.v1.yaml").read_text(encoding="utf-8"))
    assert str(openapi["openapi"]).startswith("3.")
    assert "/procurement/units" in openapi["paths"]

    asyncapi = yaml.safe_load((CONTRACTS / "asyncapi" / "procurement-hub-messaging.v1.yaml").read_text(encoding="utf-8"))
    assert "ph.sourcing.events" in asyncapi["channels"]
    assert "ex.ph.commands/cmd.notification.inapp" in asyncapi["channels"]

    print("ALL CONTRACT CHECKS PASSED (OpenAPI, AsyncAPI, Error & Event Schemas).")


if __name__ == "__main__":
    validate_contracts()
