package com.procurementhub.gateway.filter;

import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import reactor.core.publisher.Mono;

import static org.assertj.core.api.Assertions.assertThat;

class CorrelationAndTenantHeaderSanitizerFilterTest {

    @Test
    void stripsUntrustedTenantAndIdentityHeadersAndSetsCorrelationId() {
        var filter = new CorrelationAndTenantHeaderSanitizerFilter();
        var request = MockServerHttpRequest.get("/api/v1/procurement/health/foundation")
                .header("X-Tenant-Id", "spoofed-tenant")
                .header("X-User-Id", "spoofed-user")
                .header("X-Internal-Context", "forged")
                .build();
        var exchange = MockServerWebExchange.from(request);

        GatewayFilterChain chain = mutatedExchange -> {
            var headers = mutatedExchange.getRequest().getHeaders();
            assertThat(headers.containsKey("X-Tenant-Id")).isFalse();
            assertThat(headers.containsKey("X-User-Id")).isFalse();
            assertThat(headers.containsKey("X-Internal-Context")).isFalse();
            assertThat(headers.getFirst("X-Correlation-Id")).isNotBlank();
            return Mono.empty();
        };

        filter.filter(exchange, chain).block();
        assertThat(exchange.getResponse().getHeaders().getFirst("X-Correlation-Id")).isNotBlank();
    }
}
