package com.plazoleta.auth.domain.api;

import com.plazoleta.auth.application.command.LoginCommand;
import com.plazoleta.auth.application.response.LoginResponse;

/**
 * Define el contrato de autenticacion del microservicio.
 */
public interface LoginServicePort {

    LoginResponse login(LoginCommand command);
}
