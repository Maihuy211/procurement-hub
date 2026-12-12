package com.procurementhub.shared;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.procurementhub.shared.context.TenantContext;
import com.procurementhub.shared.context.TenantContextHolder;
import com.procurementhub.shared.error.ErrorCodes;
import com.procurementhub.shared.error.ErrorEnvelope;
import com.procurementhub.shared.error.ErrorEnvelope.FieldErrorItem;
import com.procurementhub.shared.messaging.AuditEventPayload;
import com.procurementhub.shared.messaging.EventEnvelope;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class SharedKernelContractsTest {

    @AfterEach
    void cleanup() {
        TenantContextHolder.clear();
    }

    @Test
    void buildsCanonicalSrsErrorAndEventEnvelopes() {
        ErrorEnvelope err = ErrorEnvelope.of(
                ErrorCodes.VALIDATION_FAILED,
                "Invalid field value",
                List.of(new FieldErrorItem("code", "must not be blank")),
                "corr-err-1"
        );
        assertThat(err.error().code()).isEqualTo("ERR-VAL-001");
        assertThat(err.error().fieldErrors()).hasSize(1);
        assertThat(err.error().correlationId()).isEqualTo("corr-err-1");
        assertThat(err.error().timestamp()).isNotNull();

        UUID tenantId = UUID.randomUUID();
        EventEnvelope event = EventEnvelope.v1(
                "CatalogUnitRegistered",
                tenantId,
                "corr-evt-1",
                "SVC-03",
                "ProductUnit",
                UUID.randomUUID().toString(),
                Map.of("code", "KG")
        );
        assertThat(event.schemaVersion()).isEqualTo("1.0");
        assertThat(event.producerService()).isEqualTo("SVC-03");
        assertThat(event.payload()).containsEntry("code", "KG");
    }

    @Test
    void tenantContextHolderBindsAndClearsSafely() {
        assertThat(TenantContextHolder.get()).isEmpty();
        assertThatThrownBy(TenantContextHolder::require).isInstanceOf(IllegalStateException.class);

        UUID tenantId = UUID.randomUUID();
        TenantContextHolder.set(new TenantContext(
                tenantId, UUID.randomUUID(), null, "BUYER_USER", "BUYER_PORTAL", List.of(), "corr-ctx"));
        assertThat(TenantContextHolder.require().tenantId()).isEqualTo(tenantId);

        TenantContextHolder.clear();
        assertThat(TenantContextHolder.get()).isEmpty();

        AuditEventPayload audit = new AuditEventPayload(
                tenantId, UUID.randomUUID(), "BUYER_USER", "SVC-03",
                "UNIT_REGISTERED", "ProductUnit", "id-1", "corr-ctx", null, Map.of());
        assertThat(audit.occurredAt()).isNotNull();
    }
}
