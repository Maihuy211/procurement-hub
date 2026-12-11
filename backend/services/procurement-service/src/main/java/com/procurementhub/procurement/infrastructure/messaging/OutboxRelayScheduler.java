package com.procurementhub.procurement.infrastructure.messaging;

import com.procurementhub.procurement.infrastructure.persistence.entity.OutboxEventJpaEntity;
import com.procurementhub.procurement.infrastructure.persistence.repository.SpringDataOutboxEventRepository;
import java.nio.charset.StandardCharsets;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Dual-broker Application-level Transactional Outbox Relay (SRS Section 11.12).
 * Routes domain events to Apache Kafka and asynchronous task commands to RabbitMQ.
 */
@Component
@ConditionalOnProperty(name = "procurement.outbox.relay.enabled", havingValue = "true", matchIfMissing = false)
public class OutboxRelayScheduler {

    private static final Logger log = LoggerFactory.getLogger(OutboxRelayScheduler.class);
    private static final String RABBIT_COMMANDS_EXCHANGE = "ex.ph.commands";

    private final SpringDataOutboxEventRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final RabbitTemplate rabbitTemplate;

    public OutboxRelayScheduler(
            SpringDataOutboxEventRepository outboxRepository,
            KafkaTemplate<String, String> kafkaTemplate,
            RabbitTemplate rabbitTemplate) {
        this.outboxRepository = outboxRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Scheduled(fixedDelayString = "${procurement.outbox.relay.poll-ms:2000}")
    @Transactional
    public void relayPendingEvents() {
        var pending = outboxRepository.findTop50ByStatusOrderByCreatedAtAsc("PENDING");
        for (OutboxEventJpaEntity event : pending) {
            try {
                if ("KAFKA".equals(event.getBrokerTarget())) {
                    ProducerRecord<String, String> record = new ProducerRecord<>(
                            event.getDestination(),
                            event.getTenantId().toString(),
                            event.getPayloadJson()
                    );
                    if (event.getCorrelationId() != null) {
                        record.headers().add("X-Correlation-Id", event.getCorrelationId().getBytes(StandardCharsets.UTF_8));
                    }
                    kafkaTemplate.send(record).get();
                } else if ("RABBITMQ".equals(event.getBrokerTarget())) {
                    rabbitTemplate.convertAndSend(RABBIT_COMMANDS_EXCHANGE, event.getDestination(), event.getPayloadJson(), msg -> {
                        msg.getMessageProperties().setDeliveryMode(MessageDeliveryMode.PERSISTENT);
                        msg.getMessageProperties().setMessageId(event.getEventId().toString());
                        if (event.getCorrelationId() != null) {
                            msg.getMessageProperties().setCorrelationId(event.getCorrelationId());
                        }
                        return msg;
                    });
                }
                event.markPublished();
            } catch (Exception ex) {
                log.warn("Outbox relay failed for eventId={} target={} attempt={}",
                        event.getEventId(), event.getBrokerTarget(), event.getRetryCount() + 1, ex);
                event.markFailedAttempt();
            }
        }
    }
}
