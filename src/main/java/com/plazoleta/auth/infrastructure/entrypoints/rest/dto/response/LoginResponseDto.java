package com.plazoleta.auth.infrastructure.entrypoints.rest.dto.response;

import java.time.OffsetDateTime;
import lombok.Builder;

/**
 * Representa la respuesta HTTP del login.
 *
 * @param token token JWT emitido
 * @param tokenType tipo del token
 * @param expiresAt fecha de expiracion
 * @param userId identificador del usuario
 * @param email correo autenticado
 * @param role rol autenticado
 */
@Builder
public record LoginResponseDto(
        String token,
        String tokenType,
        OffsetDateTime expiresAt,
        Long userId,
        String email,
        String role
) {
}
