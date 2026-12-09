package com.ruan.workout.modules.usuario.infrastructure.persistence.entity;

import com.ruan.workout.modules.usuario.domain.enums.UserRole;
import com.ruan.workout.modules.usuario.domain.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.Instant;

@Entity
@Table(name = "usuario")
@Getter
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "usuario", unique = true, nullable = false)
    private String username;

    @Column(name = "password", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserRole role;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserStatus status;

    @Column(name = "data_cadastro", nullable = false)
    private Instant registrationDate;

    protected UserEntity() {}

    public UserEntity(Long id, String name, String email, String username, String passwordHash, UserRole role, Instant registrationDate, UserStatus status) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.username = username;
        this.passwordHash = passwordHash;
        this.role = role;
        this.status = status;
        this.registrationDate = registrationDate;
    }
}
