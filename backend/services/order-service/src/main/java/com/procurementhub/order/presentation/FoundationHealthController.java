package com.procurementhub.order.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/orders")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-05",
                "serviceName", "order-service",
                "database", "db_order",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
