package com.ruan.workout.domain.ficha.dto;

import com.ruan.workout.domain.exercicio.enums.GrupoMuscular;

public record FichaResponseDTO(
        Long id,
        Long idExercicio,
        String nomeExercicio,
        Integer ordem,
        Integer seriesAlvo,
        Integer repeticoesAlvo,
        Double cargaAlvo,
        Integer descanso,
        Boolean aquecimento,
        Integer grupoBiSet,
        GrupoMuscular grupoMuscular
) {
}
