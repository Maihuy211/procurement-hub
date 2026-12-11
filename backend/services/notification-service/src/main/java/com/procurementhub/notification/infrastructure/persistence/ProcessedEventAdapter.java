package com.procurementhub.notification.infrastructure.persistence;

import com.procurementhub.notification.domain.port.ProcessedEventPort;
import com.procurementhub.notification.infrastructure.persistence.ProcessedEventJpaEntity.ProcessedEventKey;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

interface SpringDataProcessedEventRepo extends JpaRepository<ProcessedEventJpaEntity, ProcessedEventKey> {}

@Repository
public class ProcessedEventAdapter implements ProcessedEventPort {

    private final SpringDataProcessedEventRepo repo;

    public ProcessedEventAdapter(SpringDataProcessedEventRepo repo) {
        this.repo = repo;
    }

    @Override
    public boolean tryMarkProcessed(UUID eventId, String consumerGroup) {
        var key = new ProcessedEventKey(eventId, consumerGroup);
        if (repo.existsById(key)) {
            return false;
        }
        repo.save(new ProcessedEventJpaEntity(eventId, consumerGroup));
        return true;
    }
}
