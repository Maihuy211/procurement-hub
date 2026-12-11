package com.procurementhub.procurement.domain.model;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Representative clean-domain entity for CatalogUnit (product_units foundation in MOD-06 / SVC-03).
 * Contains zero framework/JPA/messaging imports.
 */
public final class CatalogUnit {
    private final UUID id;
    private final TenantId tenantId;
    private final String code;
    private final String name;
    private final boolean active;
    private final Instant createdAt;

    public CatalogUnit(UUID id, TenantId tenantId, String code, String name, boolean active, Instant createdAt) {
        this.id = Objects.requireNonNull(id, "id must not be null");
        this.tenantId = Objects.requireNonNull(tenantId, "tenantId must not be null");
        if (code == null || code.isBlank() || code.length() > 32) {
            throw new IllegalArgumentException("Unit code must be 1..32 non-blank characters");
        }
        if (name == null || name.isBlank() || name.length() > 120) {
            throw new IllegalArgumentException("Unit name must be 1..120 non-blank characters");
        }
        this.code = code.trim().toUpperCase();
        this.name = name.trim();
        this.active = active;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt must not be null");
    }

    public static CatalogUnit register(TenantId tenantId, String code, String name) {
        return new CatalogUnit(UUID.randomUUID(), tenantId, code, name, true, Instant.now());
    }

    public UUID id() { return id; }
    public TenantId tenantId() { return tenantId; }
    public String code() { return code; }
    public String name() { return name; }
    public boolean active() { return active; }
    public Instant createdAt() { return createdAt; }
}
