package com.example.Universidad.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterAdministrativoRequest(
        @NotBlank String nombre,
        @Email @NotBlank String correo,
        @Size(min = 8) String password,
        @NotBlank String area
) {
}
