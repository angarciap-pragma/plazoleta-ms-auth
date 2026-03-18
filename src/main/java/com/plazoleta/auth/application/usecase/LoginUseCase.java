package com.plazoleta.auth.application.usecase;

import com.plazoleta.auth.application.command.LoginCommand;
import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.domain.api.LoginServicePort;
import com.plazoleta.auth.domain.exception.AuthErrorCode;
import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.domain.spi.AuthUserQueryPort;
import com.plazoleta.auth.domain.spi.PasswordEncryptionPort;
import com.plazoleta.auth.domain.spi.TokenGenerationPort;
import com.plazoleta.common.exception.UnauthorizedException;

/**
 * Implementa el caso de uso de autenticacion por credenciales.
 */
public class LoginUseCase implements LoginServicePort {

    private final AuthUserQueryPort authUserQueryPort;
    private final PasswordEncryptionPort passwordEncryptionPort;
    private final TokenGenerationPort tokenGenerationPort;

    public LoginUseCase(
            final AuthUserQueryPort authUserQueryPort,
            final PasswordEncryptionPort passwordEncryptionPort,
            final TokenGenerationPort tokenGenerationPort
    ) {
        this.authUserQueryPort = authUserQueryPort;
        this.passwordEncryptionPort = passwordEncryptionPort;
        this.tokenGenerationPort = tokenGenerationPort;
    }

    @Override
    public LoginResponse login(final LoginCommand command) {
        AuthUser authUser = authUserQueryPort.findByEmail(command.email())
                .orElseThrow(() -> new UnauthorizedException(AuthErrorCode.INVALID_CREDENTIALS));

        authUser.ensureActive();

        if (!passwordEncryptionPort.matches(command.password(), authUser.getPasswordHash())) {
            throw new UnauthorizedException(AuthErrorCode.INVALID_CREDENTIALS);
        }

        return tokenGenerationPort.generateToken(authUser);
    }
}
