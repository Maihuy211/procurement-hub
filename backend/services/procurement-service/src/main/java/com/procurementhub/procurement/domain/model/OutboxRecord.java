package com.procurementhub.procurement.domain.model;

import java.time.Instant;
import java.util.UUID;

public record OutboxRecord(
        UUID eventId,
        UUID tenantId,
        String aggregateType,
        UUID aggregateId,
        String eventType,
        String brokerTarget,
        String destination,
        String payloadJson,
        String correlationId,
        Instant createdAt
) {}
