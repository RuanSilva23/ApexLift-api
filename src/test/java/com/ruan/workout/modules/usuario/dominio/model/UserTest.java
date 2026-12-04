package com.ruan.workout.modules.usuario.dominio.model;

import com.ruan.workout.modules.usuario.domain.enums.UserRole;
import com.ruan.workout.modules.usuario.domain.enums.UserStatus;
import com.ruan.workout.modules.usuario.domain.model.User;
import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    void shouldCreateUserWithValidData() {
        String name = "Ruan";
        String email = "ruan@email.com";
        String username = "ruan";
        String password = "123";


        User user = User.create(name, email, username, password);

        assertNotNull(user);
        assertNull(user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(username, user.getUsername());
        assertEquals(UserRole.USER, user.getRole());
        assertEquals(UserStatus.ATIVO, user.getStatus());
        assertNotNull(user.getRegistrationDate());
    }

    @Test
    void shouldRejectUserWithNullName() {
        assertThrows(IllegalArgumentException.class, () -> User.create(null, "ruan@email.com", "ruan", "123"));
    }

    @Test
    void shouldRejectUserWithBlankEmail() {
        assertThrows(IllegalArgumentException.class, () -> User.create("Ruan", "", "ruan", "123"));
    }

    @Test
    void shouldRejectUserWithBlankUsername() {
        assertThrows(IllegalArgumentException.class, () -> User.create("Ruan", "ruan@email.com", "", "123"));
    }

    @Test
    void shouldRejectUserWithBlankPasswordHash() {
        assertThrows(IllegalArgumentException.class, () -> User.create("Ruan", "ruan@email.com", "ruan", ""));
    }

    @Test
    void shouldRestoreUserWithOriginalData() {
        Long id = 1L;
        String name = "Ruan";
        String email = "ruan@email.com";
        String username = "ruan";
        String password = "123";
        UserRole role = UserRole.USER;
        Instant registrationDate = Instant.parse("2026-12-10T12:00:00Z");
        UserStatus status = UserStatus.BLOQUEADO;

        User user = User.restore(id, name, email, username, password, role, registrationDate, status);

        assertNotNull(user);
        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(registrationDate, user.getRegistrationDate());
        assertEquals(role, user.getRole());
    }

    @Test
    void shouldRestoreBlockerUser() {
        Long id = 1L;
        String name = "Ruan";
        String email = "ruan@email.com";
        String username = "ruan";
        String password = "123";
        UserRole role = UserRole.USER;
        Instant registrationDate = Instant.parse("2026-12-10T12:00:00Z");
        UserStatus status = UserStatus.BLOQUEADO;

        User user = User.restore(id, name, email, username, password, role, registrationDate, status);

        assertNotNull(user);
        assertEquals(id, user.getId());
        assertEquals(name, user.getName());
        assertEquals(email, user.getEmail());
        assertEquals(role, user.getRole());
        assertEquals(status, user.getStatus());
    }

    @Test
    void shouldRejectRestorationWithNullId() {
        assertThrows(IllegalArgumentException.class, () -> User.restore(null, "Ruan", "ruan@email.com", "ruan", "123", UserRole.USER, Instant.now(), UserStatus.ATIVO));
    }

    @Test
    void shouldRejectRestorationWithNegativeId() {
        assertThrows(IllegalArgumentException.class, () -> User.restore(-2L, "Ruan", "ruan@email.com", "ruan", "123", UserRole.USER, Instant.now(), UserStatus.ATIVO));
    }

    @Test
    void shouldRejectRestorationWithNullRole() {
        assertThrows(IllegalArgumentException.class, () -> User.restore(2L, "Ruan", "ruan@email.com", "ruan", "123",null, Instant.now(), UserStatus.ATIVO));
    }

    @Test
    void shouldRejectRestorationWithNullStatus() {
        assertThrows(IllegalArgumentException.class, () -> User.restore(1L, "Ruan", "ruan@email.com", "ruan", "123", UserRole.USER, Instant.now(), null));
    }

    @Test
    void shouldRejectRestorationWithNullRegistrationDate() {
        assertThrows(IllegalArgumentException.class, () -> User.restore(1L, "Ruan", "ruan@email.com", "ruan", "123", UserRole.USER,null, UserStatus.ATIVO));
    }
}
