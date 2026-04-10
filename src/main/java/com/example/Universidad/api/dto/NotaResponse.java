package com.example.Universidad.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record NotaResponse(
        Long id,
        String estudiante,
        String correoEstudiante,
        String asignatura,
        String profesor,
        String periodo,
        String tipo,
        BigDecimal valor,
        LocalDateTime actualizada
) {
}
