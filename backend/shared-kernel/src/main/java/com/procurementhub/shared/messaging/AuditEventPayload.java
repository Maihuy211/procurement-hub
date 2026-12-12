package com.procurementhub.shared.messaging;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Technical immutable audit event payload emitted via Outbox to Kafka topic ph.audit.events (BR-032).
 */
public record AuditEventPayload(
        UUID tenantId,
        UUID actorId,
        String actorType,
        String serviceName,
        String action,
        String resourceType,
        String resourceId,
        String correlationId,
        Instant occurredAt,
        Map<String, Object> metadata
) {
    public AuditEventPayload {
        Objects.requireNonNull(actorType, "actorType is required");
        Objects.requireNonNull(serviceName, "serviceName is required");
        Objects.requireNonNull(action, "action is required");
        Objects.requireNonNull(resourceType, "resourceType is required");
        Objects.requireNonNull(correlationId, "correlationId is required");
        occurredAt = occurredAt == null ? Instant.now() : occurredAt;
        metadata = metadata == null ? Map.of() : Map.copyOf(metadata);
    }
}
