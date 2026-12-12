package com.procurementhub.shared.security;

/**
 * Canonical internal/edge HTTP headers defined by SRS v2.2 (Section 12.5 Table 382).
 */
public final class InternalHeaders {

    public static final String CORRELATION_ID = "X-Correlation-Id";
    public static final String INTERNAL_CONTEXT = "X-Internal-Context";
    public static final String TENANT_ID = "X-Tenant-Id";
    public static final String USER_ID = "X-User-Id";
    public static final String ACTOR_TYPE = "X-Actor-Type";
    public static final String PORTAL_SCOPE = "X-Portal-Scope";
    public static final String IDEMPOTENCY_KEY = "Idempotency-Key";

    public static final String[] UNTRUSTED_CLIENT_HEADERS = {
        TENANT_ID,
        USER_ID,
        ACTOR_TYPE,
        PORTAL_SCOPE,
        INTERNAL_CONTEXT
    };

    private InternalHeaders() {}
}
