package com.procurementhub.shared.context;

import java.util.List;
import java.util.UUID;

/**
 * Immutable request-scoped tenant & actor security context derived solely from verified Gateway context.
 */
public record TenantContext(
        UUID tenantId,
        UUID userId,
        UUID supplierId,
        String actorType,
        String portalScope,
        List<String> permissions,
        String correlationId
) {
    public TenantContext {
        permissions = permissions == null ? List.of() : List.copyOf(permissions);
    }
}
