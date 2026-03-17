package com.plazoleta.auth.domain.spi;

import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.domain.model.AuthUser;

/**
 * Define el contrato para generacion de JWT.
 */
public interface TokenGenerationPort {

    LoginResponse generateToken(AuthUser authUser);
}
