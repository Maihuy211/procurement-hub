package com.procurementhub.procurement.infrastructure.persistence.repository;

import com.procurementhub.procurement.domain.model.OutboxRecord;
import com.procurementhub.procurement.domain.port.OutboxRepository;
import com.procurementhub.procurement.infrastructure.persistence.entity.OutboxEventJpaEntity;
import org.springframework.stereotype.Repository;

@Repository
public class OutboxRepositoryAdapter implements OutboxRepository {

    private final SpringDataOutboxEventRepository jpaRepository;

    public OutboxRepositoryAdapter(SpringDataOutboxEventRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public void save(OutboxRecord r) {
        jpaRepository.save(new OutboxEventJpaEntity(
                r.eventId(),
                r.tenantId(),
                r.aggregateType(),
                r.aggregateId(),
                r.eventType(),
                r.brokerTarget(),
                r.destination(),
                r.payloadJson(),
                r.correlationId(),
                r.createdAt()
        ));
    }
}
