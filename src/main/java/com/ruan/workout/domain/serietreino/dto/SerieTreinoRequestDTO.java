package com.ruan.workout.domain.serietreino.dto;

import java.math.BigDecimal;

public record SerieTreinoRequestDTO(Long idSessao,
                                    Long idExercicio,
                                    BigDecimal carga,
                                    int repeticoes,
                                    Boolean aquecimento,
                                    Integer grupoBiSet) {
}
