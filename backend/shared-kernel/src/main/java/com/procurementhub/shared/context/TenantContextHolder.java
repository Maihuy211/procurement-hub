package com.procurementhub.shared.context;

import java.util.Optional;

/**
 * ThreadLocal holder for verified request-scoped {@link TenantContext}.
 * Always invoke {@link #clear()} in servlet/filter finally blocks to prevent thread-pool leaks.
 */
public final class TenantContextHolder {

    private static final ThreadLocal<TenantContext> HOLDER = new ThreadLocal<>();

    private TenantContextHolder() {}

    public static void set(TenantContext context) {
        if (context == null) {
            HOLDER.remove();
        } else {
            HOLDER.set(context);
        }
    }

    public static Optional<TenantContext> get() {
        return Optional.ofNullable(HOLDER.get());
    }

    public static TenantContext require() {
        TenantContext ctx = HOLDER.get();
        if (ctx == null) {
            throw new IllegalStateException("TenantContext is not bound to the current request thread");
        }
        return ctx;
    }

    public static void clear() {
        HOLDER.remove();
    }
}
