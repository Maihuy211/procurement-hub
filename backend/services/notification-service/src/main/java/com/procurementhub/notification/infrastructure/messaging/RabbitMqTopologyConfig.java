package com.procurementhub.notification.infrastructure.messaging;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ topology for SVC-09 (SRS Table 11.12):
 * ex.ph.commands -> q.notifications.inapp / q.notifications.email -> ex.ph.dlx -> q.notifications.dlq.
 */
@Configuration
public class RabbitMqTopologyConfig {

    public static final String COMMANDS_EXCHANGE = "ex.ph.commands";
    public static final String DLX_EXCHANGE = "ex.ph.dlx";
    public static final String INAPP_QUEUE = "q.notifications.inapp";
    public static final String EMAIL_QUEUE = "q.notifications.email";
    public static final String DLQ_QUEUE = "q.notifications.dlq";

    @Bean
    DirectExchange commandsExchange() {
        return new DirectExchange(COMMANDS_EXCHANGE, true, false);
    }

    @Bean
    DirectExchange deadLetterExchange() {
        return new DirectExchange(DLX_EXCHANGE, true, false);
    }

    @Bean
    Queue inAppQueue() {
        return QueueBuilder.durable(INAPP_QUEUE)
                .withArgument("x-dead-letter-exchange", DLX_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", "dlq.notifications")
                .build();
    }

    @Bean
    Queue emailQueue() {
        return QueueBuilder.durable(EMAIL_QUEUE)
                .withArgument("x-dead-letter-exchange", DLX_EXCHANGE)
                .withArgument("x-dead-letter-routing-key", "dlq.notifications")
                .build();
    }

    @Bean
    Queue notificationsDlq() {
        return QueueBuilder.durable(DLQ_QUEUE).build();
    }

    @Bean
    Binding bindInAppQueue(Queue inAppQueue, DirectExchange commandsExchange) {
        return BindingBuilder.bind(inAppQueue).to(commandsExchange).with("cmd.notification.inapp");
    }

    @Bean
    Binding bindEmailQueue(Queue emailQueue, DirectExchange commandsExchange) {
        return BindingBuilder.bind(emailQueue).to(commandsExchange).with("cmd.notification.email");
    }

    @Bean
    Binding bindDlq(Queue notificationsDlq, DirectExchange deadLetterExchange) {
        return BindingBuilder.bind(notificationsDlq).to(deadLetterExchange).with("dlq.notifications");
    }
}
