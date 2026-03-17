package com.plazoleta.auth.infrastructure.service;

import com.plazoleta.auth.domain.spi.PasswordEncryptionPort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Implementa el puerto de contrasenas usando BCrypt.
 */
@Component
@RequiredArgsConstructor
public class BCryptPasswordEncryptionAdapter implements PasswordEncryptionPort {

    private final PasswordEncoder passwordEncoder;

    @Override
    public boolean matches(final String rawPassword, final String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }

    @Override
    public String encode(final String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }
}
