package com.plazoleta.auth.infrastructure.security;

import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.domain.spi.TokenGenerationPort;
import com.plazoleta.common.constants.SecurityConstants;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Date;
import javax.crypto.SecretKey;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Genera JWT para usuarios autenticados.
 */
@Component
@RequiredArgsConstructor
public class JwtTokenGenerator implements TokenGenerationPort {

    private final AuthTokenProperties authTokenProperties;

    @Override
    public LoginResponse generateToken(final AuthUser authUser) {
        OffsetDateTime now = OffsetDateTime.now(ZoneOffset.UTC);
        OffsetDateTime expiresAt = now.plusMinutes(authTokenProperties.getExpirationMinutes());

        String token = Jwts.builder()
                .subject(authUser.getEmail())
                .issuer(authTokenProperties.getIssuer())
                .issuedAt(Date.from(now.toInstant()))
                .expiration(Date.from(expiresAt.toInstant()))
                .claim(SecurityConstants.CLAIM_USER_ID, authUser.getUserId())
                .claim(SecurityConstants.CLAIM_ROLE, authUser.getRole())
                .claim(SecurityConstants.CLAIM_EMAIL, authUser.getEmail())
                .signWith(getSigningKey())
                .compact();

        return LoginResponse.builder()
                .token(token)
                .tokenType("Bearer")
                .expiresAt(expiresAt)
                .userId(authUser.getUserId())
                .email(authUser.getEmail())
                .role(authUser.getRole())
                .build();
    }

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(authTokenProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }
}
