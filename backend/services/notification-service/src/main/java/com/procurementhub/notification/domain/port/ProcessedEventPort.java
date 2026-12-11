package com.procurementhub.notification.domain.port;

import java.util.UUID;

public interface ProcessedEventPort {
    boolean tryMarkProcessed(UUID eventId, String consumerGroup);
}
