package com.procurementhub.procurement.domain;

import com.procurementhub.procurement.domain.model.CatalogUnit;
import com.procurementhub.procurement.domain.model.TenantId;
import java.util.UUID;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CatalogUnitDomainTest {

    @Test
    void normalizesCodeToUppercaseAndPreservesTenant() {
        var tenantId = new TenantId(UUID.randomUUID());
        var unit = CatalogUnit.register(tenantId, " pcs ", "Pieces");

        assertThat(unit.code()).isEqualTo("PCS");
        assertThat(unit.name()).isEqualTo("Pieces");
        assertThat(unit.tenantId()).isEqualTo(tenantId);
        assertThat(unit.active()).isTrue();
    }

    @Test
    void rejectsBlankCode() {
        var tenantId = new TenantId(UUID.randomUUID());
        assertThatThrownBy(() -> CatalogUnit.register(tenantId, "   ", "Box"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
