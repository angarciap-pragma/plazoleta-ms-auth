package com.plazoleta.auth.domain.spi;

/**
 * Define el contrato para validacion y generacion de hashes de contrasena.
 */
public interface PasswordEncryptionPort {

    boolean matches(String rawPassword, String encodedPassword);

    String encode(String rawPassword);
}
