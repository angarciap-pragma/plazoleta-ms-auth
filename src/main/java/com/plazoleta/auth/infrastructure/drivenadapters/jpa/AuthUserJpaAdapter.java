package com.plazoleta.auth.infrastructure.drivenadapters.jpa;

import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.domain.spi.AuthUserPersistencePort;
import com.plazoleta.auth.infrastructure.drivenadapters.jpa.mapper.AuthUserEntityMapper;
import com.plazoleta.auth.infrastructure.drivenadapters.jpa.repository.AuthUserRepository;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Implementa el puerto de persistencia del usuario autenticable con JPA.
 */
@Component
@RequiredArgsConstructor
public class AuthUserJpaAdapter implements AuthUserPersistencePort {

    private final AuthUserRepository authUserRepository;
    private final AuthUserEntityMapper authUserEntityMapper;

    @Override
    public Optional<AuthUser> findByEmail(final String email) {
        return authUserRepository.findByEmail(email).map(authUserEntityMapper::toDomain);
    }

    @Override
    public boolean existsByEmail(final String email) {
        return authUserRepository.existsByEmail(email);
    }

    @Override
    public void save(final AuthUser authUser) {
        authUserRepository.save(authUserEntityMapper.toEntity(authUser));
    }
}
