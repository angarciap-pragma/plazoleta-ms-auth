package com.plazoleta.auth.infrastructure.config;

import com.plazoleta.auth.application.usecase.LoginUseCase;
import com.plazoleta.auth.domain.api.LoginServicePort;
import com.plazoleta.auth.domain.spi.AuthUserPersistencePort;
import com.plazoleta.auth.domain.spi.PasswordEncryptionPort;
import com.plazoleta.auth.domain.spi.TokenGenerationPort;
import com.plazoleta.auth.infrastructure.security.AuthTokenProperties;
import com.plazoleta.common.exception.GlobalExceptionHandler;
import com.plazoleta.common.logging.TraceIdFilter;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

/**
 * Registra los beans de aplicacion e inicializacion del microservicio.
 */
@Configuration
@Import(GlobalExceptionHandler.class)
@EnableConfigurationProperties({
        AuthTokenProperties.class,
        AuthBootstrapProperties.class
})
public class UseCaseConfig {

    @Bean
    public LoginServicePort loginServicePort(
            final AuthUserPersistencePort authUserPersistencePort,
            final PasswordEncryptionPort passwordEncryptionPort,
            final TokenGenerationPort tokenGenerationPort
    ) {
        return new LoginUseCase(authUserPersistencePort, passwordEncryptionPort, tokenGenerationPort);
    }

    @Bean
    public TraceIdFilter traceIdFilter() {
        return new TraceIdFilter();
    }
}
