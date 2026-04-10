package com.example.Universidad.api.controller;

import com.example.Universidad.api.dto.AuthLoginRequest;
import com.example.Universidad.api.dto.AuthResponse;
import com.example.Universidad.api.dto.RegisterAdministrativoRequest;
import com.example.Universidad.api.dto.RegisterEstudianteRequest;
import com.example.Universidad.api.dto.RegisterProfesorRequest;
import com.example.Universidad.application.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticacion", description = "Registro e inicio de sesion")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Registrar estudiante")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Estudiante registrado"),
            @ApiResponse(responseCode = "400", description = "Datos invalidos", content = @Content(schema = @Schema()))
    })
    @PostMapping("/register/estudiantes")
    public ResponseEntity<AuthResponse> registerEstudiante(@RequestBody @Valid RegisterEstudianteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerEstudiante(request));
    }

    @Operation(summary = "Registrar profesor")
    @ApiResponse(responseCode = "201", description = "Profesor registrado")
    @PostMapping("/register/profesores")
    public ResponseEntity<AuthResponse> registerProfesor(@RequestBody @Valid RegisterProfesorRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerProfesor(request));
    }

    @Operation(summary = "Registrar administrativo")
    @ApiResponse(responseCode = "201", description = "Administrativo registrado")
    @PostMapping("/register/administrativos")
    public ResponseEntity<AuthResponse> registerAdministrativo(@RequestBody @Valid RegisterAdministrativoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerAdministrativo(request));
    }

    @Operation(summary = "Iniciar sesion")
    @ApiResponse(responseCode = "200", description = "Login exitoso")
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid AuthLoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
