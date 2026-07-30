package com.ruan.workout.infra.exception;

import java.time.LocalDateTime;

public record ErroRespostaDTO(LocalDateTime timestamp,
                              Integer status,
                              String erro,
                              String mensagem) {

    public ErroRespostaDTO(Integer status, String erro, String mensagem) {
        this(LocalDateTime.now(), status, erro, mensagem);
    }
}
