package com.plazoleta.auth.infrastructure.security;

import static org.assertj.core.api.Assertions.assertThat;

import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.domain.model.AuthUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import javax.crypto.SecretKey;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JwtTokenGeneratorTest {

    @Test
    @DisplayName("should generate jwt with expected claims")
    void shouldGenerateJwtWithExpectedClaims() {
        AuthTokenProperties properties = new AuthTokenProperties();
        properties.setSecret("test-auth-shared-secret-please-change-123456789");
        properties.setIssuer("plazoleta-auth-test");
        properties.setExpirationMinutes(60);

        JwtTokenGenerator generator = new JwtTokenGenerator(properties);
        LoginResponse response = generator.generateToken(AuthUser.builder()
                .userId(8L)
                .email("owner@plazoleta.com")
                .passwordHash("hash")
                .role("OWNER")
                .active(true)
                .build());

        SecretKey key = Keys.hmacShaKeyFor(properties.getSecret().getBytes(StandardCharsets.UTF_8));
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .requireIssuer("plazoleta-auth-test")
                .build()
                .parseSignedClaims(response.token())
                .getPayload();

        assertThat(response.tokenType()).isEqualTo("Bearer");
        assertThat(claims.getSubject()).isEqualTo("owner@plazoleta.com");
        assertThat(claims.get("userId", Long.class)).isEqualTo(8L);
        assertThat(claims.get("role", String.class)).isEqualTo("OWNER");
        assertThat(claims.get("email", String.class)).isEqualTo("owner@plazoleta.com");
        assertThat(response.expiresAt()).isNotNull();
    }
}
