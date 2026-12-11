package com.procurementhub.notification.infrastructure.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "processed_events")
public class ProcessedEventJpaEntity {

    @EmbeddedId
    private ProcessedEventKey id;

    @Column(name = "processed_at", nullable = false)
    private Instant processedAt;

    protected ProcessedEventJpaEntity() {}

    public ProcessedEventJpaEntity(UUID eventId, String consumerGroup) {
        this.id = new ProcessedEventKey(eventId, consumerGroup);
        this.processedAt = Instant.now();
    }

    @Embeddable
    public static class ProcessedEventKey implements Serializable {
        @Column(name = "event_id", nullable = false)
        private UUID eventId;

        @Column(name = "consumer_group", nullable = false, length = 100)
        private String consumerGroup;

        protected ProcessedEventKey() {}

        public ProcessedEventKey(UUID eventId, String consumerGroup) {
            this.eventId = eventId;
            this.consumerGroup = consumerGroup;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof ProcessedEventKey that)) return false;
            return Objects.equals(eventId, that.eventId) && Objects.equals(consumerGroup, that.consumerGroup);
        }

        @Override
        public int hashCode() {
            return Objects.hash(eventId, consumerGroup);
        }
    }
}
