package com.ruan.workout.domain.historico.dto;


import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PesoRequestDTO(
        Long idUsuario,
        BigDecimal peso,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
        LocalDateTime dataRegistro
) {
}
