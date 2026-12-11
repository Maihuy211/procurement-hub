package com.procurementhub.procurement.application;

import com.procurementhub.procurement.domain.model.CatalogUnit;
import com.procurementhub.procurement.domain.model.OutboxRecord;
import com.procurementhub.procurement.domain.model.TenantId;
import com.procurementhub.procurement.domain.port.CatalogUnitRepository;
import com.procurementhub.procurement.domain.port.OutboxRepository;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RegisterCatalogUnitUseCase {

    private final CatalogUnitRepository unitRepository;
    private final OutboxRepository outboxRepository;

    public RegisterCatalogUnitUseCase(CatalogUnitRepository unitRepository, OutboxRepository outboxRepository) {
        this.unitRepository = unitRepository;
        this.outboxRepository = outboxRepository;
    }

    @Transactional
    public CatalogUnitResult execute(RegisterCatalogUnitCommand command) {
        TenantId tenantId = new TenantId(command.tenantId());
        String normalizedCode = command.code().trim().toUpperCase();
        if (unitRepository.existsByTenantIdAndCode(tenantId, normalizedCode)) {
            throw new DuplicateCatalogUnitException(normalizedCode);
        }

        CatalogUnit saved = unitRepository.save(CatalogUnit.register(tenantId, normalizedCode, command.name()));

        // Dual-broker Transactional Outbox foundation:
        // 1. Domain event -> Kafka topic ph.sourcing.events
        String eventPayload = """
                {"eventId":"%s","eventType":"CatalogUnitRegistered","schemaVersion":"v1","tenantId":"%s","unitId":"%s","code":"%s","name":"%s"}
                """.formatted(UUID.randomUUID(), tenantId.value(), saved.id(), saved.code(), saved.name().replace("\"", "\\\"")).trim();

        outboxRepository.save(new OutboxRecord(
                UUID.randomUUID(),
                tenantId.value(),
                "CatalogUnit",
                saved.id(),
                "CatalogUnitRegistered",
                "KAFKA",
                "ph.sourcing.events",
                eventPayload,
                command.correlationId(),
                Instant.now()
        ));

        // 2. Async notification task -> RabbitMQ command queue via ex.ph.commands
        outboxRepository.save(new OutboxRecord(
                UUID.randomUUID(),
                tenantId.value(),
                "CatalogUnit",
                saved.id(),
                "NotifyCatalogUnitRegistered",
                "RABBITMQ",
                "cmd.notification.inapp",
                eventPayload,
                command.correlationId(),
                Instant.now()
        ));

        return CatalogUnitResult.from(saved);
    }

    public record RegisterCatalogUnitCommand(UUID tenantId, String code, String name, String correlationId) {}

    public record CatalogUnitResult(UUID id, UUID tenantId, String code, String name, boolean active, Instant createdAt) {
        public static CatalogUnitResult from(CatalogUnit unit) {
            return new CatalogUnitResult(unit.id(), unit.tenantId().value(), unit.code(), unit.name(), unit.active(), unit.createdAt());
        }
    }

    public static class DuplicateCatalogUnitException extends RuntimeException {
        public DuplicateCatalogUnitException(String code) {
            super("Catalog unit code already exists for tenant: " + code);
        }
    }
}
