package com.plazoleta.auth.application.usecase;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

import com.plazoleta.auth.application.command.LoginCommand;
import com.plazoleta.auth.application.response.LoginResponse;
import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.domain.spi.AuthUserPersistencePort;
import com.plazoleta.auth.domain.spi.PasswordEncryptionPort;
import com.plazoleta.auth.domain.spi.TokenGenerationPort;
import com.plazoleta.common.exception.ForbiddenException;
import com.plazoleta.common.exception.UnauthorizedException;
import java.time.OffsetDateTime;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class LoginUseCaseTest {

    private final AuthUserPersistencePort authUserPersistencePort = Mockito.mock(AuthUserPersistencePort.class);
    private final PasswordEncryptionPort passwordEncryptionPort = Mockito.mock(PasswordEncryptionPort.class);
    private final TokenGenerationPort tokenGenerationPort = Mockito.mock(TokenGenerationPort.class);

    private final LoginUseCase loginUseCase =
            new LoginUseCase(authUserPersistencePort, passwordEncryptionPort, tokenGenerationPort);

    @Test
    @DisplayName("should authenticate user and generate token")
    void shouldAuthenticateUserAndGenerateToken() {
        AuthUser authUser = buildUser(true);
        LoginResponse expectedResponse = LoginResponse.builder()
                .token("jwt-token")
                .tokenType("Bearer")
                .expiresAt(OffsetDateTime.parse("2026-03-16T18:00:00Z"))
                .userId(1L)
                .email("admin@plazoleta.com")
                .role("ADMIN")
                .build();

        when(authUserPersistencePort.findByEmail("admin@plazoleta.com")).thenReturn(Optional.of(authUser));
        when(passwordEncryptionPort.matches("Admin123*", "hashed")).thenReturn(true);
        when(tokenGenerationPort.generateToken(authUser)).thenReturn(expectedResponse);

        LoginResponse response = loginUseCase.login(new LoginCommand("admin@plazoleta.com", "Admin123*"));

        assertThat(response).isEqualTo(expectedResponse);
    }

    @Test
    @DisplayName("should fail when user is not found")
    void shouldFailWhenUserIsNotFound() {
        when(authUserPersistencePort.findByEmail("missing@plazoleta.com")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> loginUseCase.login(new LoginCommand("missing@plazoleta.com", "secret")))
                .isInstanceOf(UnauthorizedException.class);
    }

    @Test
    @DisplayName("should fail when password does not match")
    void shouldFailWhenPasswordDoesNotMatch() {
        AuthUser authUser = buildUser(true);

        when(authUserPersistencePort.findByEmail("admin@plazoleta.com")).thenReturn(Optional.of(authUser));
        when(passwordEncryptionPort.matches("bad-password", "hashed")).thenReturn(false);

        assertThatThrownBy(() -> loginUseCase.login(new LoginCommand("admin@plazoleta.com", "bad-password")))
                .isInstanceOf(UnauthorizedException.class);
    }

    @Test
    @DisplayName("should fail when user is inactive")
    void shouldFailWhenUserIsInactive() {
        when(authUserPersistencePort.findByEmail("admin@plazoleta.com")).thenReturn(Optional.of(buildUser(false)));

        assertThatThrownBy(() -> loginUseCase.login(new LoginCommand("admin@plazoleta.com", "Admin123*")))
                .isInstanceOf(ForbiddenException.class);
    }

    private AuthUser buildUser(final boolean active) {
        return AuthUser.builder()
                .userId(1L)
                .email("admin@plazoleta.com")
                .passwordHash("hashed")
                .role("ADMIN")
                .active(active)
                .build();
    }
}
