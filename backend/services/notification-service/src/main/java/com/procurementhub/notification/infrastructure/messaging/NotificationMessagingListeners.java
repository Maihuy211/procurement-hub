package com.procurementhub.notification.infrastructure.messaging;

import com.procurementhub.notification.application.IdempotentNotificationDispatcher;
import com.rabbitmq.client.Channel;
import java.io.IOException;
import java.util.UUID;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "procurement.messaging.consumers.enabled", havingValue = "true", matchIfMissing = false)
public class NotificationMessagingListeners {

    private final IdempotentNotificationDispatcher dispatcher;

    public NotificationMessagingListeners(IdempotentNotificationDispatcher dispatcher) {
        this.dispatcher = dispatcher;
    }

    @RabbitListener(queues = RabbitMqTopologyConfig.INAPP_QUEUE)
    public void onInAppCommand(String payload, Message message, Channel channel) throws IOException {
        long tag = message.getMessageProperties().getDeliveryTag();
        try {
            String rawId = message.getMessageProperties().getMessageId();
            UUID eventId = (rawId != null && !rawId.isBlank()) ? UUID.fromString(rawId) : UUID.nameUUIDFromBytes(payload.getBytes());
            dispatcher.processIfNew(eventId, "rmq-inapp-worker", "RABBITMQ_INAPP", payload);
            channel.basicAck(tag, false);
        } catch (Exception ex) {
            // Route permanently failed messages to q.notifications.dlq without infinite requeue loop
            channel.basicNack(tag, false, false);
        }
    }

    @KafkaListener(topics = "ph.sourcing.events", groupId = "cg-notification-sourcing")
    public void onSourcingEvent(String payload, @Header(value = "kafka_receivedMessageKey", required = false) String key) {
        UUID eventId = UUID.nameUUIDFromBytes((String.valueOf(key) + ":" + payload).getBytes());
        dispatcher.processIfNew(eventId, "cg-notification-sourcing", "KAFKA_EVENT", payload);
    }
}
