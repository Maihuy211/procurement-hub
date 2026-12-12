package com.procurementhub.shared.security;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.procurementhub.shared.security.SignedInternalContextCodec.InvalidInternalContextException;
import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;

class SignedInternalContextCodecTest {

    private static final String SECRET = "test-shared-hmac-secret-at-least-32-bytes";
    private static final Instant FIXED_NOW = Instant.parse("2026-12-11T10:00:00Z");

    @Test
    void signsAndVerifiesValidContextWithinTtl() {
        Clock clock = Clock.fixed(FIXED_NOW, ZoneOffset.UTC);
        SignedInternalContextCodec codec = new SignedInternalContextCodec(SECRET, clock);

        SignedInternalContext ctx = new SignedInternalContext(
                UUID.randomUUID(),
                UUID.randomUUID(),
                null,
                "BUYER_USER",
                "BUYER_PORTAL",
                List.of("PERM-PR-CREATE", "PERM-CAT-READ"),
                3L,
                false,
                "corr-abc-123",
                FIXED_NOW,
                FIXED_NOW.plusSeconds(30)
        );

        String token = codec.sign(ctx);
        SignedInternalContext decoded = codec.verify(token);

        assertThat(decoded).isEqualTo(ctx);
    }

    @Test
    void rejectsTamperedPayloadOrSignature() {
        Clock clock = Clock.fixed(FIXED_NOW, ZoneOffset.UTC);
        SignedInternalContextCodec codec = new SignedInternalContextCodec(SECRET, clock);

        SignedInternalContext ctx = new SignedInternalContext(
                UUID.randomUUID(),
                UUID.randomUUID(),
                null,
                "BUYER_USER",
                "BUYER_PORTAL",
                List.of("PERM-PR-READ"),
                1L,
                false,
                "corr-tamper",
                FIXED_NOW,
                FIXED_NOW.plusSeconds(30)
        );

        String token = codec.sign(ctx);
        String[] parts = token.split("\\.");
        String tampered = parts[0] + ".tamperedSignature";

        assertThatThrownBy(() -> codec.verify(tampered))
                .isInstanceOf(InvalidInternalContextException.class);
    }

    @Test
    void rejectsExpiredTokenAndExcessiveTtl() {
        Clock signingClock = Clock.fixed(FIXED_NOW, ZoneOffset.UTC);
        Clock expiredClock = Clock.fixed(FIXED_NOW.plusSeconds(45), ZoneOffset.UTC);

        SignedInternalContextCodec signer = new SignedInternalContextCodec(SECRET, signingClock);
        SignedInternalContextCodec verifier = new SignedInternalContextCodec(SECRET, expiredClock);

        SignedInternalContext shortLived = new SignedInternalContext(
                UUID.randomUUID(),
                UUID.randomUUID(),
                null,
                "PLATFORM_ADMIN",
                "PLATFORM_ADMIN",
                List.of("PERM-PLAT-MANAGE"),
                1L,
                true,
                "corr-exp",
                FIXED_NOW,
                FIXED_NOW.plusSeconds(30)
        );
        String token = signer.sign(shortLived);

        assertThatThrownBy(() -> verifier.verify(token))
                .isInstanceOf(InvalidInternalContextException.class)
                .hasMessageContaining("Expired");

        SignedInternalContext tooLong = new SignedInternalContext(
                UUID.randomUUID(),
                null,
                null,
                "PLATFORM_ADMIN",
                "PLATFORM_ADMIN",
                List.of(),
                1L,
                true,
                "corr-ttl",
                FIXED_NOW,
                FIXED_NOW.plusSeconds(120)
        );
        assertThatThrownBy(() -> signer.sign(tooLong))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("1..60");
    }
}
