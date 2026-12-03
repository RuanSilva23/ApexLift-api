package com.ruan.workout.modules.usuario.dominio.model;

import com.ruan.workout.modules.usuario.domain.model.Usuario;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserTest {
    @Test
    void naodeveCriarUsuarioComIdNegativo() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(-1L, "Ruan", "ruan@email.com", "ruans", "123"));
    }

    @Test
    void naodeveCriarUsuarioComNomeNulo() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, null, "ruan@email.com", "ruans", "123"));
    }

    @Test
    void naodeveCriarUsuarioComNomeEmBranco() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L," " , "ruan@email.com", "ruans", "123"));
    }

    @Test
    void naodeveCriarUsuarioComEmailNull() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, "Ruan", null, "ruans", "123"));
    }

    @Test
    void naodeveCriarUsuarioComEmailEmBranco() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, "Ruan", "", "ruans", "123"));
    }

    @Test
    void naodeveCriarUsuarioComUsernameNull() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, "Ruan", "ruan@email.com", null, "123"));
    }

    @Test
    void naodeveCriarUsuarioComUsernameEmBranco() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, "Ruan", "ruan@email.com", "", "123"));
    }

    @Test
    void naodeveCriarUsuarioComPasswordNull() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, "Ruan", "ruan@email.com", "ruans", null));
    }

    @Test
    void naodeveCriarUsuarioComPasswordEmBranco() {
        assertThrows(IllegalArgumentException.class, () -> new Usuario(1L, "Ruan", "ruan@email.com", "ruans", ""));}
}
