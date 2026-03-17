package com.plazoleta.auth.infrastructure.drivenadapters.jpa.repository;

import com.plazoleta.auth.infrastructure.drivenadapters.jpa.entity.AuthUserEntity;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Expone acceso JPA a usuarios autenticables.
 */
public interface AuthUserRepository extends JpaRepository<AuthUserEntity, Long> {

    Optional<AuthUserEntity> findByEmail(String email);

    boolean existsByEmail(String email);
}
