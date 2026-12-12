package com.procurementhub.shared.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Objects;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Signs and verifies {@link SignedInternalContext} tokens using HMAC-SHA256.
 * Enforces SRS Section 12.5 requirement that internal tokens expire within 60 seconds.
 */
public class SignedInternalContextCodec {

    public static final Duration MAX_TTL = Duration.ofSeconds(60);
    private static final String HMAC_ALG = "HmacSHA256";
    private static final Base64.Encoder URL_ENCODER = Base64.getUrlEncoder().withoutPadding();
    private static final Base64.Decoder URL_DECODER = Base64.getUrlDecoder();

    private final byte[] secretBytes;
    private final ObjectMapper objectMapper;
    private final Clock clock;

    public SignedInternalContextCodec(String hmacSecret) {
        this(hmacSecret, Clock.systemUTC());
    }

    public SignedInternalContextCodec(String hmacSecret, Clock clock) {
        Objects.requireNonNull(hmacSecret, "hmacSecret is required");
        if (hmacSecret.isBlank() || hmacSecret.length() < 16) {
            throw new IllegalArgumentException("hmacSecret must be at least 16 characters");
        }
        this.secretBytes = hmacSecret.getBytes(StandardCharsets.UTF_8);
        this.clock = Objects.requireNonNull(clock, "clock is required");
        this.objectMapper = new ObjectMapper()
                .registerModule(new JavaTimeModule())
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public String sign(SignedInternalContext context) {
        Objects.requireNonNull(context, "context is required");
        Duration ttl = Duration.between(context.issuedAt(), context.expiresAt());
        if (ttl.isZero() || ttl.isNegative() || ttl.compareTo(MAX_TTL) > 0) {
            throw new IllegalArgumentException("Internal context TTL must be within 1..60 seconds");
        }
        try {
            byte[] json = objectMapper.writeValueAsBytes(context);
            String payloadB64 = URL_ENCODER.encodeToString(json);
            String sigB64 = URL_ENCODER.encodeToString(computeHmac(payloadB64.getBytes(StandardCharsets.UTF_8)));
            return payloadB64 + "." + sigB64;
        } catch (Exception ex) {
            throw new IllegalStateException("Failed to sign internal context", ex);
        }
    }

    public SignedInternalContext verify(String token) {
        if (token == null || token.isBlank()) {
            throw new InvalidInternalContextException("Missing X-Internal-Context token");
        }
        String[] parts = token.split("\\.", -1);
        if (parts.length != 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
            throw new InvalidInternalContextException("Malformed X-Internal-Context token");
        }
        byte[] expectedSig = computeHmac(parts[0].getBytes(StandardCharsets.UTF_8));
        byte[] actualSig;
        try {
            actualSig = URL_DECODER.decode(parts[1]);
        } catch (IllegalArgumentException ex) {
            throw new InvalidInternalContextException("Invalid signature encoding", ex);
        }
        if (!MessageDigest.isEqual(expectedSig, actualSig)) {
            throw new InvalidInternalContextException("Invalid X-Internal-Context HMAC signature");
        }

        SignedInternalContext context;
        try {
            byte[] payloadJson = URL_DECODER.decode(parts[0]);
            context = objectMapper.readValue(payloadJson, SignedInternalContext.class);
        } catch (Exception ex) {
            throw new InvalidInternalContextException("Unreadable X-Internal-Context payload", ex);
        }

        Instant now = clock.instant();
        if (!context.expiresAt().isAfter(now)) {
            throw new InvalidInternalContextException("Expired X-Internal-Context token");
        }
        Duration ttl = Duration.between(context.issuedAt(), context.expiresAt());
        if (ttl.compareTo(MAX_TTL) > 0) {
            throw new InvalidInternalContextException("X-Internal-Context TTL exceeds 60s limit");
        }
        return context;
    }

    private byte[] computeHmac(byte[] data) {
        try {
            Mac mac = Mac.getInstance(HMAC_ALG);
            mac.init(new SecretKeySpec(secretBytes, HMAC_ALG));
            return mac.doFinal(data);
        } catch (NoSuchAlgorithmException | InvalidKeyException ex) {
            throw new IllegalStateException("Unable to initialize HMAC-SHA256", ex);
        }
    }

    public static class InvalidInternalContextException extends RuntimeException {
        public InvalidInternalContextException(String message) {
            super(message);
        }

        public InvalidInternalContextException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
