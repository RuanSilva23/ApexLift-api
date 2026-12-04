package com.ruan.workout.domain.ficha.dto;

import java.util.List;

public record RotinaResponseDTO(
        Long id,
        String nome,
        String descricao,
        List<FichaResponseDTO> exercicios
) {
}
