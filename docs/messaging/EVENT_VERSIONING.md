# Event Versioning

All events adhere to `contracts/schemas/event-envelope.v1.json` and include `schemaVersion` (`v1`, `v2`, ...). Additive optional fields preserve backward compatibility within `v1`; breaking schema changes require a new `schemaVersion` and parallel consumer support during migration.
