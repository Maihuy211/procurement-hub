package com.procurementhub.procurement.presentation;

import com.procurementhub.procurement.application.RegisterCatalogUnitUseCase.DuplicateCatalogUnitException;
import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(FieldError::getField, fe -> fe.getDefaultMessage() == null ? "invalid" : fe.getDefaultMessage(), (a, b) -> a));
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(
                ApiErrorResponse.of("ERR-PROC-VALIDATION", "Request validation failed", request.getHeader("X-Correlation-Id"), fieldErrors)
        );
    }

    @ExceptionHandler(DuplicateCatalogUnitException.class)
    public ResponseEntity<ApiErrorResponse> handleDuplicate(DuplicateCatalogUnitException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                ApiErrorResponse.of("ERR-PROC-DUPLICATE", ex.getMessage(), request.getHeader("X-Correlation-Id"), Map.of())
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiErrorResponse> handleBadRequest(IllegalArgumentException ex, HttpServletRequest request) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ApiErrorResponse.of("ERR-PROC-BAD_REQUEST", ex.getMessage(), request.getHeader("X-Correlation-Id"), Map.of())
        );
    }

    public record ApiErrorResponse(ErrorDetail error) {
        public static ApiErrorResponse of(String code, String message, String correlationId, Map<String, String> details) {
            return new ApiErrorResponse(new ErrorDetail(code, message, correlationId, Instant.now().toString(), details));
        }
    }

    public record ErrorDetail(String code, String message, String correlationId, String timestamp, Map<String, String> details) {}
}
