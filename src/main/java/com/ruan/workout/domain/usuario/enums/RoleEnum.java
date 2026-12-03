package com.ruan.workout.domain.usuario.enums;

import lombok.Getter;

@Getter
public enum RoleEnum {
    DESENVOLVEDOR("ROLE_DEV"),
    ADMINISTRADOR("ROLE_ADMIN"),
    USUARIOALUNO("ROLE_USER"),
    ALUNOPERSONAL("ROLE_ALUNOPERSONAL"),
    PERSONAL("ROLE_PERSON");

    private final String springRole;

    RoleEnum(String springRole){
        this.springRole = springRole;
    }
}
