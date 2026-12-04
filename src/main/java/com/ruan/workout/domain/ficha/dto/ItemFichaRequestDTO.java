package com.ruan.workout.domain.ficha.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record ItemFichaRequestDTO(
        @NotNull Long idExercicio,
        @Min(1) Integer ordem,
        @Min(1) Integer seriesAlvo,
        @Min(1) Integer repeticoesAlvo,
        Double cargaAlvo,
        Integer descanso,
        Boolean aquecimento,
        Integer grupoBiSet
) {
}
