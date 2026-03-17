package com.plazoleta.auth.infrastructure.entrypoints.rest.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * Representa el request HTTP para autenticacion.
 *
 * @param email correo del usuario
 * @param password contrasena del usuario
 */
public record LoginRequestDto(
        @NotBlank(message = "email is required")
        @Email(message = "email must be valid")
        String email,
        @NotBlank(message = "password is required")
        String password
) {
}
