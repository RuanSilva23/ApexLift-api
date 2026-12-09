package com.ruan.workout.domain.sessao.dto;

import com.ruan.workout.domain.serietreino.dto.SerieTreinoResponseDTO;

import java.time.LocalDateTime;
import java.util.List;

public record SessaoTreinoResponseDTO(Long id,
                                      Long idUsuario,
                                      String nomeRotina,
                                      LocalDateTime dataHoraInicio,
                                      LocalDateTime dataHoraFim,
                                      String status,
                                      List<SerieTreinoResponseDTO> series) {
}
