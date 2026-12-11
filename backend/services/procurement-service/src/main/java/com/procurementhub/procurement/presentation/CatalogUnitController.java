package com.procurementhub.procurement.presentation;

import com.procurementhub.procurement.application.ListCatalogUnitsUseCase;
import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase;
import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase.CatalogUnitResult;
import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase.RegisterCatalogUnitCommand;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/procurement")
public class CatalogUnitController {

    private final RegisterCatalogUnitUseCase registerUseCase;
    private final ListCatalogUnitsUseCase listUseCase;

    public CatalogUnitController(RegisterCatalogUnitUseCase registerUseCase, ListCatalogUnitsUseCase listUseCase) {
        this.registerUseCase = registerUseCase;
        this.listUseCase = listUseCase;
    }

    @GetMapping("/health/foundation")
    public Map<String, Object> foundationHealth() {
        return Map.of(
                "serviceId", "SVC-03",
                "serviceName", "procurement-service",
                "database", "db_procurement",
                "status", "UP",
                "timestamp", Instant.now().toString()
        );
    }

    @PostMapping("/units")
    public ResponseEntity<CatalogUnitResponse> createUnit(
            @RequestHeader(value = "X-Correlation-Id", required = false) String correlationId,
            @Valid @RequestBody CreateCatalogUnitRequest request) {
        String effectiveCorrelationId = (correlationId == null || correlationId.isBlank())
                ? UUID.randomUUID().toString()
                : correlationId;
        CatalogUnitResult res = registerUseCase.execute(
                new RegisterCatalogUnitCommand(request.tenantId(), request.code(), request.name(), effectiveCorrelationId));
        return ResponseEntity.status(HttpStatus.CREATED).body(CatalogUnitResponse.from(res));
    }

    @GetMapping("/units")
    public List<CatalogUnitResponse> listUnits(@RequestParam("tenantId") UUID tenantId) {
        return listUseCase.execute(tenantId).stream()
                .map(CatalogUnitResponse::from)
                .toList();
    }

    public record CreateCatalogUnitRequest(
            @NotNull(message = "tenantId is required") UUID tenantId,
            @NotBlank(message = "code is required") @Size(max = 32, message = "code max length is 32") String code,
            @NotBlank(message = "name is required") @Size(max = 120, message = "name max length is 120") String name
    ) {}

    public record CatalogUnitResponse(UUID id, UUID tenantId, String code, String name, boolean active, Instant createdAt) {
        public static CatalogUnitResponse from(CatalogUnitResult r) {
            return new CatalogUnitResponse(r.id(), r.tenantId(), r.code(), r.name(), r.active(), r.createdAt());
        }
    }
}
