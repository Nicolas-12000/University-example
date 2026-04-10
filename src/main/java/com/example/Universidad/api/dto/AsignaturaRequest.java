package com.example.Universidad.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AsignaturaRequest(
        @NotBlank String codigo,
        @NotBlank String nombre,
        @NotNull Long profesorId
) {
}
