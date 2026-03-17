package com.plazoleta.auth.domain.spi;

import com.plazoleta.auth.domain.model.AuthUser;
import java.util.Optional;

/**
 * Define el acceso a usuarios autenticables persistidos.
 */
public interface AuthUserPersistencePort {

    Optional<AuthUser> findByEmail(String email);

    boolean existsByEmail(String email);

    void save(AuthUser authUser);
}
