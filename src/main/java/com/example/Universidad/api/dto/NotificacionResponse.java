package com.example.Universidad.api.dto;

import java.time.LocalDateTime;

public record NotificacionResponse(
        Long id,
        String mensaje,
        boolean leida,
        LocalDateTime fecha
) {
}
