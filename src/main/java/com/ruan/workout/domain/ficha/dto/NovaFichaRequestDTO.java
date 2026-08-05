package com.ruan.workout.domain.ficha.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record NovaFichaRequestDTO(
        @NotNull Long idUsuario,
        @NotBlank String nome,
        String descricao,
        List<ItemFichaRequestDTO> itemFicha
) {
}
