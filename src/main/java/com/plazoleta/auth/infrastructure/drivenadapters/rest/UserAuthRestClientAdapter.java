package com.plazoleta.auth.infrastructure.drivenadapters.rest;

import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.domain.spi.AuthUserQueryPort;
import com.plazoleta.auth.infrastructure.config.UserServiceClientProperties;
import com.plazoleta.auth.infrastructure.drivenadapters.rest.dto.UserAuthenticationClientResponse;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

/**
 * Consulta usuarios autenticables en ms-user por medio de REST.
 */
@Component
@RequiredArgsConstructor
public class UserAuthRestClientAdapter implements AuthUserQueryPort {

    private final RestClient.Builder restClientBuilder;
    private final UserServiceClientProperties userServiceClientProperties;

    @Override
    public Optional<AuthUser> findByEmail(final String email) {
        try {
            UserAuthenticationClientResponse response = restClientBuilder.build()
                    .get()
                    .uri(
                            userServiceClientProperties.getBaseUrl() + "/users/internal/authentication?email={email}",
                            email
                    )
                    .retrieve()
                    .body(UserAuthenticationClientResponse.class);

            if (response == null) {
                return Optional.empty();
            }

            return Optional.of(AuthUser.builder()
                    .userId(response.id())
                    .email(response.email())
                    .passwordHash(response.password())
                    .role(response.role())
                    .active(response.active())
                    .build());
        } catch (HttpClientErrorException.NotFound exception) {
            return Optional.empty();
        }
    }
}
