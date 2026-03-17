package com.plazoleta.auth.infrastructure.entrypoints.rest.controller;

import static org.assertj.core.api.Assertions.assertThat;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.plazoleta.auth.infrastructure.entrypoints.rest.dto.request.LoginRequestDto;
import com.plazoleta.auth.infrastructure.entrypoints.rest.dto.response.LoginResponseDto;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(
        properties = "spring.profiles.active=test",
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@TestPropertySource(properties = {
        "auth.bootstrap.users[0].user-id=15",
        "auth.bootstrap.users[0].email=admin@plazoleta.com",
        "auth.bootstrap.users[0].password=Admin123*",
        "auth.bootstrap.users[0].role=ADMIN",
        "auth.bootstrap.users[0].active=true"
})
class AuthControllerTest {

    @LocalServerPort
    private int port;

    private final ObjectMapper objectMapper = new ObjectMapper().registerModule(new JavaTimeModule());

    @Test
    @DisplayName("should login successfully")
    void shouldLoginSuccessfully() throws Exception {
        HttpResponse<String> response = sendLoginRequest(new LoginRequestDto("admin@plazoleta.com", "Admin123*"));
        LoginResponseDto body = objectMapper.readValue(response.body(), LoginResponseDto.class);

        assertThat(response.statusCode()).isEqualTo(HttpStatus.OK.value());
        assertThat(body.tokenType()).isEqualTo("Bearer");
        assertThat(body.email()).isEqualTo("admin@plazoleta.com");
        assertThat(body.role()).isEqualTo("ADMIN");
        assertThat(body.token()).isNotBlank();
    }

    @Test
    @DisplayName("should reject invalid credentials")
    void shouldRejectInvalidCredentials() throws Exception {
        HttpResponse<String> response = sendLoginRequest(new LoginRequestDto("admin@plazoleta.com", "Wrong123*"));
        Map<String, Object> body = objectMapper.readValue(response.body(), new TypeReference<>() {
        });

        assertThat(response.statusCode()).isEqualTo(HttpStatus.UNAUTHORIZED.value());
        assertThat(body).containsEntry("code", "AUTH_401_INVALID_CREDENTIALS");
        assertThat(body).containsEntry("status", 401);
    }

    private HttpResponse<String> sendLoginRequest(final LoginRequestDto loginRequestDto) throws Exception {
        HttpClient httpClient = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(buildUrl("/auth/login")))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(objectMapper.writeValueAsString(loginRequestDto)))
                .build();

        return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    }

    private String buildUrl(final String path) {
        return "http://localhost:" + port + path;
    }
}
