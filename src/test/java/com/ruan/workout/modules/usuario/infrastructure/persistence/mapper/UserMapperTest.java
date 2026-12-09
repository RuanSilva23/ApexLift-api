package com.ruan.workout.modules.usuario.infrastructure.persistence.mapper;

import com.ruan.workout.modules.usuario.domain.enums.UserRole;
import com.ruan.workout.modules.usuario.domain.enums.UserStatus;
import com.ruan.workout.modules.usuario.domain.model.User;
import com.ruan.workout.modules.usuario.infrastructure.persistence.entity.UserEntity;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class UserMapperTest {
    @Test
    void shouldConvertNewUserToEntity() {
        User user = User.create("Ruan", "ruan@email.com", "ruan", "123");

        UserEntity entity = UserMapper.toEntity(user);

        assertNotNull(entity);

        assertEquals(user.getId(), entity.getId());

        assertEquals(user.getName(), entity.getName());

        assertEquals(user.getEmail(), entity.getEmail());

        assertEquals(user.getUsername(), entity.getUsername());

        assertEquals(user.getPasswordHash(), entity.getPasswordHash());

        assertEquals(user.getRole(), entity.getRole());

        assertEquals(user.getRegistrationDate(), entity.getRegistrationDate());

        assertEquals(user.getStatus(), entity.getStatus());
    }

    @Test
    void shouldConvertExistingUserToEntity() {
        Instant date = Instant.parse("2026-10-01T12:00:00Z");

        User user = User.restore(1L, "Ruan", "ruan@email.com", "ruan", "123", UserRole.USER, date, UserStatus.ATIVO);

        UserEntity entity = UserMapper.toEntity(user);

        assertNotNull(entity);

        assertEquals(user.getId(), entity.getId());

        assertEquals(user.getName(), entity.getName());

        assertEquals(user.getEmail(), entity.getEmail());

        assertEquals(user.getUsername(), entity.getUsername());

        assertEquals(user.getPasswordHash(), entity.getPasswordHash());

        assertEquals(user.getRole(), entity.getRole());

        assertEquals(user.getRegistrationDate(), entity.getRegistrationDate());

        assertEquals(user.getStatus(), entity.getStatus());
    }

    @Test
    void shouldConvertEntityToDomain() {
        Instant date = Instant.parse("2026-10-01T12:00:00Z");

        UserEntity entity = new UserEntity(1L, "Ruan", "ruan@email.com", "ruan", "123", UserRole.DEVELOPER, date, UserStatus.ATIVO);

        User user = UserMapper.toDomain(entity);

        assertNotNull(user);

        assertEquals(entity.getId(), user.getId());

        assertEquals(entity.getName(), user.getName());

        assertEquals(entity.getEmail(), user.getEmail());

        assertEquals(entity.getUsername(), user.getUsername());

        assertEquals(entity.getPasswordHash(), user.getPasswordHash());

        assertEquals(entity.getRole(), user.getRole());

        assertEquals(entity.getRegistrationDate(), user.getRegistrationDate());

        assertEquals(entity.getStatus(), user.getStatus());
    }

    @Test
    void shouldRestoreBlockedUserPreservingAllAttributes() {
        Instant date = Instant.parse("2026-10-01T12:00:00Z");

        UserEntity entity = new UserEntity(1L, "Ruan", "ruan@email.com", "ruan", "123", UserRole.DEVELOPER, date, UserStatus.BLOQUEADO);

        User user = UserMapper.toDomain(entity);

        assertNotNull(user);

        assertEquals(entity.getId(), user.getId());

        assertEquals(entity.getName(), user.getName());

        assertEquals(entity.getEmail(), user.getEmail());

        assertEquals(entity.getUsername(), user.getUsername());

        assertEquals(entity.getPasswordHash(), user.getPasswordHash());

        assertEquals(entity.getRole(), user.getRole());

        assertEquals(entity.getRegistrationDate(), user.getRegistrationDate());

        assertEquals(entity.getStatus(), user.getStatus());

    }

    @Test
    void shouldRejectNullUser() {
        assertThrows(IllegalArgumentException.class, () -> UserMapper.toEntity(null));
    }

    @Test
    void shouldRejectNullEntity() {
        assertThrows(IllegalArgumentException.class, () -> UserMapper.toDomain(null));
    }

    @Test
    void shouldRejectEntityWithoutId() {
        Instant date = Instant.parse("2026-10-01T12:00:00Z");

        UserEntity entity = new UserEntity(null, "Ruan", "ruan@email.com", "ruan", "123", UserRole.DEVELOPER, date, UserStatus.BLOQUEADO );

        assertThrows(IllegalArgumentException.class, () -> UserMapper.toDomain(entity));
    }
}
