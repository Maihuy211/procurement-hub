package com.procurementhub.notification.application;

import com.procurementhub.notification.infrastructure.persistence.ProcessedEventAdapter;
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
        "spring.datasource.url=jdbc:h2:mem:db_notification_test;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=validate",
        "spring.flyway.enabled=true"
})
@Import({IdempotentNotificationDispatcher.class, ProcessedEventAdapter.class})
class IdempotentNotificationDispatcherTest {

    @Autowired
    private IdempotentNotificationDispatcher dispatcher;

    @Test
    void processesFirstDeliveryAndDeduplicatesReplay() {
        UUID eventId = UUID.randomUUID();
        boolean first = dispatcher.processIfNew(eventId, "rmq-inapp-worker", "RABBITMQ_INAPP", "{\"ok\":true}");
        boolean duplicate = dispatcher.processIfNew(eventId, "rmq-inapp-worker", "RABBITMQ_INAPP", "{\"ok\":true}");
        boolean otherGroup = dispatcher.processIfNew(eventId, "cg-notification-sourcing", "KAFKA_EVENT", "{\"ok\":true}");

        assertThat(first).isTrue();
        assertThat(duplicate).isFalse();
        assertThat(otherGroup).isTrue();
    }
}
