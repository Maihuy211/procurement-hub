package com.procurementhub.procurement.domain.model;

import java.util.Objects;
import java.util.UUID;

public record TenantId(UUID value) {
    public TenantId {
        Objects.requireNonNull(value, "tenantId must not be null");
    }

    public static TenantId of(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("tenantId must not be blank");
        }
        return new TenantId(UUID.fromString(raw));
    }
}
