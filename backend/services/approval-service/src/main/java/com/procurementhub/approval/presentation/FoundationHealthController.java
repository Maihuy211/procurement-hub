package com.procurementhub.approval.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/approvals")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-04",
                "serviceName", "approval-service",
                "database", "db_approval",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
