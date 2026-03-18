package com.plazoleta.auth.infrastructure.drivenadapters.jpa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.infrastructure.drivenadapters.jpa.entity.AuthUserEntity;
import com.plazoleta.auth.infrastructure.drivenadapters.jpa.mapper.AuthUserEntityMapper;
import com.plazoleta.auth.infrastructure.drivenadapters.jpa.repository.AuthUserRepository;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

class AuthUserJpaAdapterTest {

    private final AuthUserRepository authUserRepository = Mockito.mock(AuthUserRepository.class);
    private final AuthUserEntityMapper authUserEntityMapper = Mockito.mock(AuthUserEntityMapper.class);
    private final AuthUserJpaAdapter adapter = new AuthUserJpaAdapter(authUserRepository, authUserEntityMapper);

    @Test
    @DisplayName("should find auth user by email")
    void shouldFindAuthUserByEmail() {
        AuthUserEntity entity = AuthUserEntity.builder().email("admin@plazoleta.com").build();
        AuthUser user = AuthUser.builder().email("admin@plazoleta.com").role("ADMIN").active(true).build();

        when(authUserRepository.findByEmail("admin@plazoleta.com")).thenReturn(Optional.of(entity));
        when(authUserEntityMapper.toDomain(entity)).thenReturn(user);

        assertThat(adapter.findByEmail("admin@plazoleta.com")).contains(user);
    }

    @Test
    @DisplayName("should validate auth user existence by email")
    void shouldValidateAuthUserExistenceByEmail() {
        when(authUserRepository.existsByEmail("admin@plazoleta.com")).thenReturn(true);

        assertThat(adapter.existsByEmail("admin@plazoleta.com")).isTrue();
    }

    @Test
    @DisplayName("should save auth user")
    void shouldSaveAuthUser() {
        AuthUser user = AuthUser.builder()
                .userId(1L)
                .email("admin@plazoleta.com")
                .passwordHash("encoded")
                .role("ADMIN")
                .active(true)
                .build();
        AuthUserEntity entity = AuthUserEntity.builder().email("admin@plazoleta.com").build();

        when(authUserEntityMapper.toEntity(user)).thenReturn(entity);

        adapter.save(user);

        org.mockito.Mockito.verify(authUserRepository).save(entity);
    }
}
