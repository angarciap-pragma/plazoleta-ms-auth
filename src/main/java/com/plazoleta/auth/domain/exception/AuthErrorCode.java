package com.plazoleta.auth.domain.exception;

import com.plazoleta.common.error.ErrorCode;
import org.springframework.http.HttpStatus;

/**
 * Define los codigos de error propios del microservicio de autenticacion.
 */
public enum AuthErrorCode implements ErrorCode {
    INVALID_CREDENTIALS("AUTH_401_INVALID_CREDENTIALS", "Invalid credentials", HttpStatus.UNAUTHORIZED),
    INACTIVE_USER("AUTH_403_INACTIVE_USER", "Inactive user", HttpStatus.FORBIDDEN);

    private final String code;
    private final String defaultMessage;
    private final HttpStatus status;

    AuthErrorCode(final String code, final String defaultMessage, final HttpStatus status) {
        this.code = code;
        this.defaultMessage = defaultMessage;
        this.status = status;
    }

    @Override
    public String code() {
        return code;
    }

    @Override
    public String defaultMessage() {
        return defaultMessage;
    }

    @Override
    public HttpStatus status() {
        return status;
    }
}
