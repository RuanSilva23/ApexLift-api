package com.ruan.workout.modules.usuario.domain.model;

import com.ruan.workout.modules.usuario.domain.enums.UserRole;
import com.ruan.workout.modules.usuario.domain.enums.UserStatus;

import java.time.Instant;

public class User {
    private Long id;
    private String name;
    private String email;
    private String username;
    private String passwordHash;
    private UserRole role;
    private UserStatus status;
    private Instant registrationDate;

    private User(Long id, String name, String email, String username, String passwordHash, UserRole role, Instant registrationDate, UserStatus status) {
        if (id != null && id <= 0) {
            throw new IllegalArgumentException("O ID do usuário deve ser positivo");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("O nome não pode está em branco e nem ser nulo");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O email não deve está em branco ou ser nulo");
        }

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("O usuario não pode está em branco e nem ser nulo");
        }

        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("O password não pode está em branco e nem ser nulo");
        }

        if (role == null) {
            throw new IllegalArgumentException("A Role do Usuario não pode ser nula");
        }

        if (registrationDate == null) {
            throw new IllegalArgumentException("A Data de Cadastro não pode ser nula");
        }

        if (status == null) {
            throw new IllegalArgumentException("O Status do Usuario não pode ser nulo");
        }

        this.id = id;
        this.name = name;
        this.email = email;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public static User create(String name, String email, String username, String passwordHash) {
        return new User(null, name, email, username, passwordHash, UserRole.USER, Instant.now(), UserStatus.ATIVO);
    }

    public static User restore(Long id, String name, String email, String username, String passwordHash, UserRole role,Instant registrationDate, UserStatus status) {
        if (id == null) {
            throw new IllegalArgumentException("O ID do usuário não deve ser nulo");
        }
        return new User(id, name, email, username, passwordHash, role, registrationDate, status);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public UserRole getRole() {
        return role;
    }

    public UserStatus getStatus() {
        return status;
    }

    public Instant getRegistrationDate() {
        return registrationDate;
    }
}
