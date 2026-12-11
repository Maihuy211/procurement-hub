# Event Catalog

Contracts live in `contracts/events/` and `contracts/asyncapi/procurement-hub-messaging.v1.yaml`.

| Event Type | Channel | Producer | Consumers |
|---|---|---|---|
| `CatalogUnitRegistered` | `ph.sourcing.events` | `SVC-03` | `SVC-09`, `SVC-10` |
| `NotifyCatalogUnitRegistered` | `ex.ph.commands` -> `q.notifications.inapp` | `SVC-03` | `SVC-09` |
