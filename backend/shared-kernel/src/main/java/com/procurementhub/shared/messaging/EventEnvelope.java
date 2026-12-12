package com.procurementhub.shared.messaging;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/**
 * Canonical SRS v2.2 Domain Event Envelope (Section 12.12, schemaVersion = "1.0").
 * All 10 fields are mandatory on Kafka/Outbox domain events.
 */
public record EventEnvelope(
        UUID eventId,
        String eventType,
        String schemaVersion,
        Instant occurredAt,
        UUID tenantId,
        String correlationId,
        String producerService,
        String aggregateType,
        String aggregateId,
        Map<String, Object> payload
) {
    public static final String CURRENT_SCHEMA_VERSION = "1.0";

    public EventEnvelope {
        Objects.requireNonNull(eventId, "eventId is required");
        if (eventType == null || eventType.isBlank()) {
            throw new IllegalArgumentException("eventType is required");
        }
        if (schemaVersion == null || schemaVersion.isBlank()) {
            throw new IllegalArgumentException("schemaVersion is required");
        }
        Objects.requireNonNull(occurredAt, "occurredAt is required");
        if (correlationId == null || correlationId.isBlank()) {
            throw new IllegalArgumentException("correlationId is required");
        }
        if (producerService == null || producerService.isBlank()) {
            throw new IllegalArgumentException("producerService is required");
        }
        if (aggregateType == null || aggregateType.isBlank()) {
            throw new IllegalArgumentException("aggregateType is required");
        }
        if (aggregateId == null || aggregateId.isBlank()) {
            throw new IllegalArgumentException("aggregateId is required");
        }
        payload = payload == null ? Map.of() : Map.copyOf(payload);
    }

    public static EventEnvelope v1(
            String eventType,
            UUID tenantId,
            String correlationId,
            String producerService,
            String aggregateType,
            String aggregateId,
            Map<String, Object> payload) {
        return new EventEnvelope(
                UUID.randomUUID(),
                eventType,
                CURRENT_SCHEMA_VERSION,
                Instant.now(),
                tenantId,
                correlationId,
                producerService,
                aggregateType,
                aggregateId,
                payload);
    }
}
