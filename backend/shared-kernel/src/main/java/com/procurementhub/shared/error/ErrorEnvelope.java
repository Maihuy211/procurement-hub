package com.procurementhub.shared.error;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

/**
 * Canonical SRS v2.2 Error Envelope (Section 12.6 Table 383 & Appendix J).
 * Format: {"error": {"code", "message", "fieldErrors", "correlationId", "timestamp"}}.
 */
public record ErrorEnvelope(ErrorDetail error) {

    public ErrorEnvelope {
        Objects.requireNonNull(error, "error detail is required");
    }

    public static ErrorEnvelope of(String code, String message, String correlationId) {
        return of(code, message, List.of(), correlationId);
    }

    public static ErrorEnvelope of(
            String code, String message, List<FieldErrorItem> fieldErrors, String correlationId) {
        return new ErrorEnvelope(new ErrorDetail(
                code,
                message,
                fieldErrors == null ? List.of() : List.copyOf(fieldErrors),
                correlationId,
                Instant.now()));
    }

    public record ErrorDetail(
            String code,
            String message,
            List<FieldErrorItem> fieldErrors,
            String correlationId,
            Instant timestamp
    ) {
        public ErrorDetail {
            if (code == null || code.isBlank()) {
                throw new IllegalArgumentException("error code is required");
            }
            if (message == null || message.isBlank()) {
                throw new IllegalArgumentException("error message is required");
            }
            fieldErrors = fieldErrors == null ? List.of() : List.copyOf(fieldErrors);
            timestamp = timestamp == null ? Instant.now() : timestamp;
        }
    }

    public record FieldErrorItem(String field, String message) {
        public FieldErrorItem {
            Objects.requireNonNull(field, "field is required");
            message = message == null ? "invalid" : message;
        }
    }
}
