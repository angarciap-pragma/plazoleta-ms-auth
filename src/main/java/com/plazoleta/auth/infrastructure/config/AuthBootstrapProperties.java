package com.plazoleta.auth.infrastructure.config;

import java.util.ArrayList;
import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Representa los usuarios de bootstrap configurables para ambientes locales.
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "auth.bootstrap")
public class AuthBootstrapProperties {

    private List<BootstrapUser> users = new ArrayList<>();

    @Getter
    @Setter
    public static class BootstrapUser {
        private Long userId;
        private String email;
        private String password;
        private String role;
        private boolean active;
    }
}
