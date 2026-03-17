package com.plazoleta.auth.infrastructure.service.handler;

import com.plazoleta.auth.application.command.LoginCommand;
import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.domain.api.LoginServicePort;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Orquesta las solicitudes HTTP del modulo de autenticacion.
 */
@Component
@RequiredArgsConstructor
public class AuthHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(AuthHandler.class);

    private final LoginServicePort loginServicePort;

    public LoginResponse login(final LoginCommand command) {
        LOGGER.info("Authenticating user with email {}", command.email());
        return loginServicePort.login(command);
    }
}
