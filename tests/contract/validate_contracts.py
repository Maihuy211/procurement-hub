"""Contract validation suite for Procurement Hub (OpenAPI, AsyncAPI, SRS v2.2 Error & Event Envelopes)."""
import json
from pathlib import Path
import jsonschema
import yaml

ROOT = Path(__file__).resolve().parents[2]
CONTRACTS = ROOT / "contracts"


def validate_contracts() -> None:
    error_schema = json.loads((CONTRACTS / "schemas" / "error-envelope.v1.json").read_text(encoding="utf-8"))
    jsonschema.Draft202012Validator.check_schema(error_schema)
    sample_error = {
        "error": {
            "code": "ERR-VAL-001",
            "message": "Invalid input field",
            "fieldErrors": [{"field": "code", "message": "must not be blank"}],
            "correlationId": "trc_contract_check",
            "timestamp": "2026-12-11T08:00:00Z",
        }
    }
    jsonschema.validate(instance=sample_error, schema=error_schema)

    event_schema = json.loads((CONTRACTS / "schemas" / "event-envelope.v1.json").read_text(encoding="utf-8"))
    jsonschema.Draft202012Validator.check_schema(event_schema)
    expected_event_fields = (
        "eventId",
        "eventType",
        "schemaVersion",
        "occurredAt",
        "tenantId",
        "correlationId",
        "producerService",
        "aggregateType",
        "aggregateId",
        "payload",
    )
    for req_field in expected_event_fields:
        assert req_field in event_schema["required"], f"Missing required field {req_field}"

    sample_event = json.loads(
        (CONTRACTS / "events" / "ph.sourcing.events.catalog-unit-registered.v1.json").read_text(encoding="utf-8")
    )
    jsonschema.validate(instance=sample_event, schema=event_schema)

    openapi = yaml.safe_load((CONTRACTS / "openapi" / "procurement-hub-foundation.v1.yaml").read_text(encoding="utf-8"))
    assert str(openapi["openapi"]).startswith("3.")
    assert "/procurement/units" in openapi["paths"]

    asyncapi = yaml.safe_load((CONTRACTS / "asyncapi" / "procurement-hub-messaging.v1.yaml").read_text(encoding="utf-8"))
    assert "ph.sourcing.events" in asyncapi["channels"]
    assert "ex.ph.commands/cmd.notification.inapp" in asyncapi["channels"]

    print("ALL CONTRACT CHECKS PASSED (OpenAPI, AsyncAPI, SRS v2.2 Error & Event Envelope Schemas).")


if __name__ == "__main__":
    validate_contracts()
