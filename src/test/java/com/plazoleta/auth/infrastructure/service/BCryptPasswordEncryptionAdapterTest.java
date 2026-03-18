package com.plazoleta.auth.infrastructure.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

class BCryptPasswordEncryptionAdapterTest {

    private final PasswordEncoder passwordEncoder = Mockito.mock(PasswordEncoder.class);
    private final BCryptPasswordEncryptionAdapter adapter = new BCryptPasswordEncryptionAdapter(passwordEncoder);

    @Test
    @DisplayName("should delegate password matching to encoder")
    void shouldDelegatePasswordMatchingToEncoder() {
        when(passwordEncoder.matches("raw", "encoded")).thenReturn(true);

        assertThat(adapter.matches("raw", "encoded")).isTrue();
    }

    @Test
    @DisplayName("should delegate password encoding to encoder")
    void shouldDelegatePasswordEncodingToEncoder() {
        when(passwordEncoder.encode("raw")).thenReturn("encoded");

        assertThat(adapter.encode("raw")).isEqualTo("encoded");
    }
}
