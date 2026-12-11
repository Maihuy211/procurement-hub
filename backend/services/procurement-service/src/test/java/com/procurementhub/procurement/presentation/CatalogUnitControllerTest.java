package com.procurementhub.procurement.presentation;

import com.procurementhub.procurement.application.ListCatalogUnitsUseCase;
import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase;
import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase.CatalogUnitResult;
import com.procurementhub.procurement.infrastructure.security.FoundationSecurityConfig;
import java.time.Instant;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CatalogUnitController.class)
@Import({FoundationSecurityConfig.class, GlobalExceptionHandler.class})
class CatalogUnitControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private RegisterCatalogUnitUseCase registerUseCase;

    @MockitoBean
    private ListCatalogUnitsUseCase listUseCase;

    @Test
    void foundationHealthReturnsServiceIdentity() throws Exception {
        mockMvc.perform(get("/api/v1/procurement/health/foundation"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.serviceId").value("SVC-03"))
                .andExpect(jsonPath("$.database").value("db_procurement"))
                .andExpect(jsonPath("$.status").value("UP"));
    }

    @Test
    void createUnitReturnsValidationEnvelopeWhenCodeBlank() throws Exception {
        String body = """
                {"tenantId":"11111111-1111-1111-1111-111111111111","code":"","name":"Kilogram"}
                """;
        mockMvc.perform(post("/api/v1/procurement/units")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("X-Correlation-Id", "corr-123")
                        .content(body))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.error.code").value("ERR-PROC-VALIDATION"))
                .andExpect(jsonPath("$.error.correlationId").value("corr-123"));
    }

    @Test
    void createUnitReturns201WhenValid() throws Exception {
        UUID tenantId = UUID.fromString("11111111-1111-1111-1111-111111111111");
        UUID unitId = UUID.fromString("22222222-2222-2222-2222-222222222222");
        when(registerUseCase.execute(any()))
                .thenReturn(new CatalogUnitResult(unitId, tenantId, "KG", "Kilogram", true, Instant.now()));

        String body = """
                {"tenantId":"11111111-1111-1111-1111-111111111111","code":"kg","name":"Kilogram"}
                """;
        mockMvc.perform(post("/api/v1/procurement/units")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.code").value("KG"));
    }
}
