package com.plazoleta.auth.domain.model;

import com.plazoleta.auth.domain.exception.AuthErrorCode;
import com.plazoleta.common.exception.ForbiddenException;
import lombok.Builder;
import lombok.Getter;

/**
 * Representa el usuario autenticable del microservicio.
 */
@Getter
@Builder
public class AuthUser {

    private final Long userId;
    private final String email;
    private final String passwordHash;
    private final String role;
    private final boolean active;

    public void ensureActive() {
        if (!active) {
            throw new ForbiddenException(AuthErrorCode.INACTIVE_USER);
        }
    }
}
