package com.procurementhub.finance.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/finance")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-07",
                "serviceName", "finance-service",
                "database", "db_finance",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
