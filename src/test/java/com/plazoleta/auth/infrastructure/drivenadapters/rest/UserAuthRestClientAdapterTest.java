package com.plazoleta.auth.infrastructure.drivenadapters.rest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withStatus;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import com.plazoleta.auth.infrastructure.config.UserServiceClientProperties;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

class UserAuthRestClientAdapterTest {

    @Test
    @DisplayName("should fetch auth user from ms-user")
    void shouldFetchAuthUserFromMsUser() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        UserServiceClientProperties properties = new UserServiceClientProperties();
        properties.setBaseUrl("http://localhost:8082");
        UserAuthRestClientAdapter adapter = new UserAuthRestClientAdapter(builder, properties);

        server.expect(requestTo("http://localhost:8082/users/internal/authentication?email=admin%40plazoleta.com"))
                .andRespond(withSuccess(
                        "{\"id\":1,\"email\":\"admin@plazoleta.com\",\"password\":\"encoded\",\"role\":\"ADMIN\",\"active\":true}",
                        MediaType.APPLICATION_JSON
                ));

        var result = adapter.findByEmail("admin@plazoleta.com");

        assertThat(result).isPresent();
        assertThat(result.orElseThrow().getRole()).isEqualTo("ADMIN");
    }

    @Test
    @DisplayName("should return empty when ms-user returns not found")
    void shouldReturnEmptyWhenMsUserReturnsNotFound() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        UserServiceClientProperties properties = new UserServiceClientProperties();
        properties.setBaseUrl("http://localhost:8082");
        UserAuthRestClientAdapter adapter = new UserAuthRestClientAdapter(builder, properties);

        server.expect(requestTo("http://localhost:8082/users/internal/authentication?email=missing%40plazoleta.com"))
                .andRespond(withStatus(HttpStatus.NOT_FOUND));

        assertThat(adapter.findByEmail("missing@plazoleta.com")).isEmpty();
    }

    @Test
    @DisplayName("should return empty when ms-user returns empty body")
    void shouldReturnEmptyWhenMsUserReturnsEmptyBody() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        UserServiceClientProperties properties = new UserServiceClientProperties();
        properties.setBaseUrl("http://localhost:8082");
        UserAuthRestClientAdapter adapter = new UserAuthRestClientAdapter(builder, properties);

        server.expect(requestTo("http://localhost:8082/users/internal/authentication?email=admin%40plazoleta.com"))
                .andRespond(withSuccess("", MediaType.APPLICATION_JSON));

        assertThat(adapter.findByEmail("admin@plazoleta.com")).isEmpty();
    }

    @Test
    @DisplayName("should rethrow non not-found errors")
    void shouldRethrowNonNotFoundErrors() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        UserServiceClientProperties properties = new UserServiceClientProperties();
        properties.setBaseUrl("http://localhost:8082");
        UserAuthRestClientAdapter adapter = new UserAuthRestClientAdapter(builder, properties);

        server.expect(requestTo("http://localhost:8082/users/internal/authentication?email=admin%40plazoleta.com"))
                .andRespond(withStatus(HttpStatus.BAD_REQUEST));

        assertThatThrownBy(() -> adapter.findByEmail("admin@plazoleta.com"))
                .isInstanceOf(HttpClientErrorException.class);
    }
}
