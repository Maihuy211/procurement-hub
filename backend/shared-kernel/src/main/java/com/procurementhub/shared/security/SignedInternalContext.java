package com.procurementhub.shared.security;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Gateway-minted internal identity & tenant context payload (SRS v2.2 Section 12.5, SEC-021, DEC-003).
 * Contains strictly technical security claims; zero domain entities or business state.
 */
public record SignedInternalContext(
        UUID userId,
        UUID tenantId,
        UUID supplierId,
        String actorType,
        String portalScope,
        List<String> permissions,
        long authVersion,
        boolean mfaVerified,
        String correlationId,
        Instant issuedAt,
        Instant expiresAt
) {
    public SignedInternalContext {
        Objects.requireNonNull(userId, "userId is required");
        Objects.requireNonNull(actorType, "actorType is required");
        Objects.requireNonNull(portalScope, "portalScope is required");
        Objects.requireNonNull(issuedAt, "issuedAt is required");
        Objects.requireNonNull(expiresAt, "expiresAt is required");
        permissions = permissions == null ? List.of() : List.copyOf(permissions);
    }
}
