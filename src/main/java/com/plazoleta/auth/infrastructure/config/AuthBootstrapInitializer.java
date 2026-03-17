package com.plazoleta.auth.infrastructure.config;

import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.domain.spi.AuthUserPersistencePort;
import com.plazoleta.auth.domain.spi.PasswordEncryptionPort;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * Inicializa usuarios locales de bootstrap cuando son configurados.
 */
@Component
@RequiredArgsConstructor
public class AuthBootstrapInitializer implements ApplicationRunner {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthBootstrapInitializer.class);

    private final AuthBootstrapProperties authBootstrapProperties;
    private final AuthUserPersistencePort authUserPersistencePort;
    private final PasswordEncryptionPort passwordEncryptionPort;

    @Override
    public void run(final ApplicationArguments args) {
        authBootstrapProperties.getUsers().forEach(user -> {
            if (!authUserPersistencePort.existsByEmail(user.getEmail())) {
                authUserPersistencePort.save(AuthUser.builder()
                        .userId(user.getUserId())
                        .email(user.getEmail())
                        .passwordHash(passwordEncryptionPort.encode(user.getPassword()))
                        .role(user.getRole())
                        .active(user.isActive())
                        .build());
                LOGGER.info("Bootstrap auth user created for email {}", user.getEmail());
            }
        });
    }
}
