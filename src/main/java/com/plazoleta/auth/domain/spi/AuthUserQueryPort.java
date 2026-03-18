package com.plazoleta.auth.domain.spi;

import com.plazoleta.auth.domain.model.AuthUser;
import java.util.Optional;

/**
 * Define la consulta remota de usuarios autenticables.
 */
public interface AuthUserQueryPort {

    Optional<AuthUser> findByEmail(String email);
}
