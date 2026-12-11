package com.procurementhub.identity.presentation;

import java.time.Instant;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/identity")
public class FoundationHealthController {

    @GetMapping("/health/foundation")
    public Map<String, Object> health() {
        return Map.of(
                "serviceId", "SVC-01",
                "serviceName", "identity-org-service",
                "database", "db_identity_org",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }
}
