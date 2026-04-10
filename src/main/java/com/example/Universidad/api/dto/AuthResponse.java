package com.example.Universidad.api.dto;

public record AuthResponse(
        String token,
        String tipoToken,
        String rol,
        String nombre,
        String correo
) {
}
