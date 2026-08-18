package com.ruan.workout.domain.usuario.dto;

import java.math.BigDecimal;

public record PesoMetaRequestDTO(
        Long idUsuario,
        BigDecimal pesoMeta
) {
}
