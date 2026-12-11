package com.procurementhub.warehouse.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/warehouse")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-06",
                "serviceName", "warehouse-service",
                "database", "db_warehouse",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
