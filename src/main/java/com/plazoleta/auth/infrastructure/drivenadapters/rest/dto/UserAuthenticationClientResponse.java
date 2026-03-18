package com.plazoleta.auth.infrastructure.drivenadapters.rest.dto;

/**
 * Representa la respuesta remota de autenticación proveniente de ms-user.
 */
public record UserAuthenticationClientResponse(
        Long id,
        String email,
        String password,
        String role,
        boolean active
) {
}
