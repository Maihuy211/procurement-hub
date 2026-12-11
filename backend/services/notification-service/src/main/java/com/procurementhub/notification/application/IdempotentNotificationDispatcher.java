package com.procurementhub.notification.application;

import com.procurementhub.notification.domain.port.ProcessedEventPort;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Enforces consumer-side idempotency across both RabbitMQ and Kafka listeners (SRS Section 8.12 / 11.12).
 */
@Service
public class IdempotentNotificationDispatcher {

    private static final Logger log = LoggerFactory.getLogger(IdempotentNotificationDispatcher.class);
    private final ProcessedEventPort processedEventPort;

    public IdempotentNotificationDispatcher(ProcessedEventPort processedEventPort) {
        this.processedEventPort = processedEventPort;
    }

    @Transactional
    public boolean processIfNew(UUID eventId, String consumerGroup, String channel, String payload) {
        if (!processedEventPort.tryMarkProcessed(eventId, consumerGroup)) {
            log.info("Skipping duplicate message eventId={} consumerGroup={} channel={}", eventId, consumerGroup, channel);
            return false;
        }
        log.info("Dispatched notification channel={} eventId={} consumerGroup={} payloadBytes={}",
                channel, eventId, consumerGroup, payload == null ? 0 : payload.length());
        return true;
    }
}
