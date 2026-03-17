package com.plazoleta.auth.infrastructure.entrypoints.rest.controller;

import com.plazoleta.auth.infrastructure.entrypoints.rest.dto.request.LoginRequestDto;
import com.plazoleta.auth.infrastructure.entrypoints.rest.dto.response.LoginResponseDto;
import com.plazoleta.auth.infrastructure.entrypoints.rest.mapper.AuthRestMapper;
import com.plazoleta.auth.infrastructure.service.handler.AuthHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Expone los endpoints HTTP del microservicio de autenticacion.
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Endpoints for JWT authentication")
public class AuthController {

    private final AuthHandler authHandler;
    private final AuthRestMapper authRestMapper;

    @PostMapping("/login")
    @Operation(
            summary = "Authenticate user and issue JWT",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Successful authentication"),
                    @ApiResponse(responseCode = "401", description = "Invalid credentials")
            }
    )
    public ResponseEntity<LoginResponseDto> login(@Valid @RequestBody final LoginRequestDto loginRequestDto) {
        return ResponseEntity.ok(
                authRestMapper.toDto(
                        authHandler.login(authRestMapper.toCommand(loginRequestDto))
                )
        );
    }
}
