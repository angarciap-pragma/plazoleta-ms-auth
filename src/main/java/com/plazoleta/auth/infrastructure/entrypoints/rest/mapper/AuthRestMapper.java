package com.plazoleta.auth.infrastructure.entrypoints.rest.mapper;

import com.plazoleta.auth.application.command.LoginCommand;
import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.infrastructure.entrypoints.rest.dto.request.LoginRequestDto;
import com.plazoleta.auth.infrastructure.entrypoints.rest.dto.response.LoginResponseDto;
import org.mapstruct.Mapper;

/**
 * Mapea los contratos HTTP del modulo de autenticacion.
 */
@Mapper(componentModel = "spring")
public interface AuthRestMapper {

    LoginCommand toCommand(LoginRequestDto loginRequestDto);

    LoginResponseDto toDto(LoginResponse loginResponse);
}
