package com.procurementhub.analytics.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/analytics")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-10",
                "serviceName", "analytics-service",
                "database", "db_analytics",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
