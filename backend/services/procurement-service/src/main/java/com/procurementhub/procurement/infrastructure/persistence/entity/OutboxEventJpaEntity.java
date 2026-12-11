package com.procurementhub.procurement.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "outbox_events")
public class OutboxEventJpaEntity {

    @Id
    @Column(name = "event_id")
    private UUID eventId;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(name = "aggregate_type", nullable = false, length = 64)
    private String aggregateType;

    @Column(name = "aggregate_id", nullable = false)
    private UUID aggregateId;

    @Column(name = "event_type", nullable = false, length = 100)
    private String eventType;

    @Column(name = "broker_target", nullable = false, length = 16)
    private String brokerTarget;

    @Column(name = "destination", nullable = false, length = 128)
    private String destination;

    @Column(name = "payload_json", nullable = false, columnDefinition = "TEXT")
    private String payloadJson;

    @Column(name = "correlation_id", length = 64)
    private String correlationId;

    @Column(name = "status", nullable = false, length = 24)
    private String status = "PENDING";

    @Column(name = "retry_count", nullable = false)
    private int retryCount = 0;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "published_at")
    private Instant publishedAt;

    protected OutboxEventJpaEntity() {}

    public OutboxEventJpaEntity(
            UUID eventId, UUID tenantId, String aggregateType, UUID aggregateId,
            String eventType, String brokerTarget, String destination,
            String payloadJson, String correlationId, Instant createdAt) {
        this.eventId = eventId;
        this.tenantId = tenantId;
        this.aggregateType = aggregateType;
        this.aggregateId = aggregateId;
        this.eventType = eventType;
        this.brokerTarget = brokerTarget;
        this.destination = destination;
        this.payloadJson = payloadJson;
        this.correlationId = correlationId;
        this.status = "PENDING";
        this.createdAt = createdAt;
    }

    public UUID getEventId() { return eventId; }
    public UUID getTenantId() { return tenantId; }
    public String getEventType() { return eventType; }
    public String getBrokerTarget() { return brokerTarget; }
    public String getDestination() { return destination; }
    public String getPayloadJson() { return payloadJson; }
    public String getCorrelationId() { return correlationId; }
    public String getStatus() { return status; }
    public int getRetryCount() { return retryCount; }

    public void markPublished() {
        this.status = "PUBLISHED";
        this.publishedAt = Instant.now();
    }

    public void markFailedAttempt() {
        this.retryCount += 1;
        if (this.retryCount >= 5) {
            this.status = "FAILED";
        }
    }
}
