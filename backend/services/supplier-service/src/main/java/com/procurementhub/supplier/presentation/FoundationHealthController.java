package com.procurementhub.supplier.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/suppliers")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-02",
                "serviceName", "supplier-service",
                "database", "db_supplier",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
