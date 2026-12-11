# Service-to-Service Security

- Internal endpoints (`/internal/v1/*`) are not routed by `GW-01` public predicates.
- Production inter-service calls carry HMAC/JWT `Signed Internal Context` tokens (`INTERNAL_CONTEXT_SIGNING_SECRET`) and `X-Correlation-Id`.
