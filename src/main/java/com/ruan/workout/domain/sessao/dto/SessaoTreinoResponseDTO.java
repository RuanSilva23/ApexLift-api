package com.ruan.workout.domain.sessao.dto;

import java.time.LocalDateTime;

public record SessaoTreinoResponseDTO(Long id,
                                      Long idUsuario,
                                      LocalDateTime dataHoraInicio,
                                      LocalDateTime dataHoraFim) {
}
