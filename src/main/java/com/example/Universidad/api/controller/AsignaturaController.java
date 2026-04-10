package com.example.Universidad.api.controller;

import com.example.Universidad.api.dto.AsignaturaRequest;
import com.example.Universidad.application.service.AsignaturaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/asignaturas")
@RequiredArgsConstructor
@Tag(name = "Asignaturas", description = "Gestion de asignaturas")
public class AsignaturaController {

    private final AsignaturaService asignaturaService;

    @Operation(summary = "Crear asignatura")
    @ApiResponse(responseCode = "201", description = "Asignatura creada")
    @PreAuthorize("hasRole('ADMINISTRATIVO')")
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody @Valid AsignaturaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(asignaturaService.crear(request));
    }

    @Operation(summary = "Listar asignaturas")
    @ApiResponse(responseCode = "200", description = "Listado paginado")
    @PreAuthorize("hasAnyRole('ADMINISTRATIVO','PROFESOR','ESTUDIANTE')")
    @GetMapping
    public ResponseEntity<Page<?>> listar(Pageable pageable) {
        return ResponseEntity.ok(asignaturaService.listar(pageable));
    }
}
