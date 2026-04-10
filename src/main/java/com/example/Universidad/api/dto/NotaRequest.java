package com.example.Universidad.api.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record NotaRequest(
        @NotNull Long inscripcionId,
        @NotBlank String tipo,
        @NotNull @DecimalMin("0.0") @DecimalMax("5.0") BigDecimal valor
) {
}
