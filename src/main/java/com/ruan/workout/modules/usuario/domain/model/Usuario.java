package com.ruan.workout.modules.usuario.domain.model;

import java.time.LocalDateTime;

public class Usuario {
    private Long id;
    private String name;
    private String email;
    private String username;
    private String passwordHash;
    private String role;
    private LocalDateTime registrationDate;

    public Usuario(Long id, String name, String email, String username, String passwordHash) {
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

        this.id = id;
        this.name = name;
        this.email = email;
        this.username = username;
        this.passwordHash = passwordHash;
        this.registrationDate = LocalDateTime.now();
    }

    public Usuario(String name, String email, String username, String password) {
        this(null, name, email, username, password);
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

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }
}
