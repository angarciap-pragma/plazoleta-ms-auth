package com.plazoleta.auth.application.response;

import java.time.OffsetDateTime;
import lombok.Builder;

/**
 * Representa la respuesta de autenticacion exitosa.
 *
 * @param token token JWT emitido
 * @param tokenType tipo de token
 * @param expiresAt fecha de expiracion del token
 * @param userId identificador del usuario autenticado
 * @param email correo autenticado
 * @param role rol autenticado
 */
@Builder
public record LoginResponse(
        String token,
        String tokenType,
        OffsetDateTime expiresAt,
        Long userId,
        String email,
        String role
) {
}
