package com.plazoleta.auth.infrastructure.security;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Representa las propiedades de emision del JWT.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "auth.jwt")
public class AuthTokenProperties {

    private String secret;
    private String issuer;
    private long expirationMinutes;
}
