package com.procurementhub.procurement.integration;

import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase;
import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase.RegisterCatalogUnitCommand;
import com.procurementhub.procurement.infrastructure.persistence.repository.CatalogUnitRepositoryAdapter;
import com.procurementhub.procurement.infrastructure.persistence.repository.OutboxRepositoryAdapter;
import com.procurementhub.procurement.infrastructure.persistence.repository.SpringDataOutboxEventRepository;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.TestPropertySource;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(properties = {
        "spring.datasource.url=jdbc:h2:mem:db_procurement_test;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.flyway.enabled=true"
})
@Import({
        RegisterCatalogUnitUseCase.class,
        CatalogUnitRepositoryAdapter.class,
        OutboxRepositoryAdapter.class
})
class CatalogUnitRepositoryIntegrationTest {

    @Autowired
    private RegisterCatalogUnitUseCase registerUseCase;

    @Autowired
    private SpringDataOutboxEventRepository outboxRepo;

    @Test
    void persistsCatalogUnitAndDualBrokerOutboxRecordsAtomically() {
        UUID tenantId = UUID.randomUUID();
        var result = registerUseCase.execute(new RegisterCatalogUnitCommand(tenantId, "box", "Standard Box", "corr-test-01"));

        assertThat(result.code()).isEqualTo("BOX");
        var outbox = outboxRepo.findTop50ByStatusOrderByCreatedAtAsc("PENDING");
        assertThat(outbox).hasSize(2);
        assertThat(outbox).extracting("brokerTarget").containsExactlyInAnyOrder("KAFKA", "RABBITMQ");
    }
}
