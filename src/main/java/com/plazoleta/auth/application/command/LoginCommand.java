package com.plazoleta.auth.application.command;

/**
 * Representa el comando para autenticar un usuario.
 *
 * @param email correo del usuario
 * @param password contrasena enviada por el cliente
 */
public record LoginCommand(
        String email,
        String password
) {
}
