package com.plazoleta.auth.infrastructure.drivenadapters.jpa.mapper;

import com.plazoleta.auth.domain.model.AuthUser;
import com.plazoleta.auth.infrastructure.drivenadapters.jpa.entity.AuthUserEntity;
import org.mapstruct.Mapper;

/**
 * Mapea la frontera entre dominio y persistencia del usuario autenticable.
 */
@Mapper(componentModel = "spring")
public interface AuthUserEntityMapper {

    default AuthUser toDomain(final AuthUserEntity entity) {
        return AuthUser.builder()
                .userId(entity.getUserId())
                .email(entity.getEmail())
                .passwordHash(entity.getPasswordHash())
                .role(entity.getRole())
                .active(entity.isActive())
                .build();
    }

    default AuthUserEntity toEntity(final AuthUser authUser) {
        return AuthUserEntity.builder()
                .userId(authUser.getUserId())
                .email(authUser.getEmail())
                .passwordHash(authUser.getPasswordHash())
                .role(authUser.getRole())
                .active(authUser.isActive())
                .build();
    }
}
