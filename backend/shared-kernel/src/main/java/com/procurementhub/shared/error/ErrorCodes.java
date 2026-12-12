package com.procurementhub.shared.error;

/**
 * Authoritative Appendix J error code constants (SRS v2.2 PH-SRS-2026-004).
 */
public final class ErrorCodes {

    public static final String AUTH_INVALID_CREDENTIALS = "ERR-AUTH-001";
    public static final String AUTH_TOKEN_INVALID = "ERR-AUTH-002";
    public static final String AUTH_FORBIDDEN = "ERR-AUTH-003";
    public static final String AUTH_SESSION_REVOKED = "ERR-AUTH-004";
    public static final String AUTH_ACCOUNT_LOCKED = "ERR-AUTH-005";

    public static final String PLAT_CROSS_TENANT_DENIED = "ERR-PLAT-001";
    public static final String PLAT_TENANT_SUSPENDED = "ERR-PLAT-002";
    public static final String PLAT_QUOTA_EXCEEDED = "ERR-PLAT-003";

    public static final String BUD_INSUFFICIENT_BALANCE = "ERR-BUD-001";
    public static final String BUD_PERIOD_CLOSED = "ERR-BUD-002";

    public static final String SUP_COMPETITOR_FORBIDDEN = "ERR-SUP-001";
    public static final String SUP_NOT_APPROVED = "ERR-SUP-002";
    public static final String SUP_INVITATION_INVALID = "ERR-SUP-003";

    public static final String APR_SELF_APPROVAL_FORBIDDEN = "ERR-APR-001";
    public static final String APR_STEP_ALREADY_DECIDED = "ERR-APR-002";

    public static final String CONC_OPTIMISTIC_CONFLICT = "ERR-CONC-001";
    public static final String VALIDATION_FAILED = "ERR-VAL-001";
    public static final String SYSTEM_INTERNAL_ERROR = "ERR-SYS-001";

    private ErrorCodes() {}
}
