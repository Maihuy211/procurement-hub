package com.procurementhub.notification.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-09",
                "serviceName", "notification-service",
                "database", "db_notification",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
