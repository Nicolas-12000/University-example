package com.example.Universidad.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InscripcionRequest(
        @NotNull Long estudianteId,
        @NotNull Long asignaturaId,
        @NotBlank String periodo
) {
}
