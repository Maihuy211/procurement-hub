package com.procurementhub.gateway.filter;

import java.util.UUID;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

/**
 * Enforces correlation ID propagation and strips untrusted client-supplied
 * tenant/identity headers at the edge (SRS SEC-021: never trust raw X-Tenant-Id).
 */
@Component
public class CorrelationAndTenantHeaderSanitizerFilter implements GlobalFilter, Ordered {

    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";
    private static final String[] UNTRUSTED_INTERNAL_HEADERS = {
        "X-Tenant-Id",
        "X-User-Id",
        "X-Actor-Type",
        "X-Internal-Context"
    };

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        String incomingCorrelationId = exchange.getRequest().getHeaders().getFirst(CORRELATION_ID_HEADER);
        String correlationId = (incomingCorrelationId == null || incomingCorrelationId.isBlank())
                ? UUID.randomUUID().toString()
                : incomingCorrelationId;

        ServerHttpRequest mutatedRequest = exchange.getRequest().mutate()
                .headers(headers -> {
                    for (String header : UNTRUSTED_INTERNAL_HEADERS) {
                        headers.remove(header);
                    }
                    headers.set(CORRELATION_ID_HEADER, correlationId);
                })
                .build();

        exchange.getResponse().getHeaders().set(CORRELATION_ID_HEADER, correlationId);
        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}
