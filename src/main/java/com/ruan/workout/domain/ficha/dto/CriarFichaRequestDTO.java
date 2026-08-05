package com.ruan.workout.domain.ficha.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CriarFichaRequestDTO(
        @NotNull Long idUsuario,
        @NotBlank String nome,
        String descricao,
        @NotEmpty List<ItemFichaRequestDTO> itemFicha
) {
}
