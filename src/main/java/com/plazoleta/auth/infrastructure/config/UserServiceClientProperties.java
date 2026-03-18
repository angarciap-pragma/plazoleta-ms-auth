package com.plazoleta.auth.infrastructure.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Representa la configuración del cliente HTTP hacia ms-user.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "auth.clients.user-service")
public class UserServiceClientProperties {

    private String baseUrl;
}
