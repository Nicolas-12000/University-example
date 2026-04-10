package com.example.Universidad.api.controller;

import com.example.Universidad.api.dto.InscripcionRequest;
import com.example.Universidad.application.service.InscripcionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inscripciones")
@RequiredArgsConstructor
@Tag(name = "Inscripciones", description = "Gestion de inscripciones academicas")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @Operation(summary = "Crear inscripcion")
    @ApiResponse(responseCode = "201", description = "Inscripcion creada")
    @PreAuthorize("hasRole('ADMINISTRATIVO')")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody @Valid InscripcionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inscripcionService.crear(request));
    }
}
