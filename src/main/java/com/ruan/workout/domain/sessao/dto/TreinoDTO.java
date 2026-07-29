package com.ruan.workout.domain.sessao.dto;

import java.math.BigDecimal;

public record TreinoDTO(Long idSessao,
                        Long idExercicio,
                        BigDecimal carga,
                        int repeticoes) {
}
