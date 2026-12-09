package com.ruan.workout.domain.serietreino.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record SerieTreinoResponseDTO(Long id,
                                     Long sessaoId,
                                     Long exercicioId,
                                     String nomeExercicio,
                                     BigDecimal carga,
                                     Integer repeticoes,
                                     Boolean aquecimento,
                                     Integer grupoBiSet,
                                     LocalDateTime dataHoraExecucao) {
}
