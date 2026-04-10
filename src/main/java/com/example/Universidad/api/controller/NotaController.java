package com.example.Universidad.api.controller;

import com.example.Universidad.api.dto.NotaRequest;
import com.example.Universidad.api.dto.NotaResponse;
import com.example.Universidad.api.dto.NotaUpdateRequest;
import com.example.Universidad.application.service.NotaService;
import com.example.Universidad.application.service.SecurityContextService;
import com.example.Universidad.domain.model.Estudiante;
import com.example.Universidad.domain.model.Profesor;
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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
@Tag(name = "Notas", description = "Registro y consulta de notas")
public class NotaController {

    private final NotaService notaService;
    private final SecurityContextService securityContextService;

    @Operation(summary = "Crear nota")
    @ApiResponse(responseCode = "201", description = "Nota creada")
    @PreAuthorize("hasRole('PROFESOR')")
    @PostMapping
    public ResponseEntity<NotaResponse> crear(@RequestBody @Valid NotaRequest request) {
        Profesor profesor = (Profesor) securityContextService.getAuthenticatedPersona();
        return ResponseEntity.status(HttpStatus.CREATED).body(notaService.crearNota(request, profesor.getId()));
    }

    @Operation(summary = "Actualizar nota")
    @ApiResponse(responseCode = "200", description = "Nota actualizada")
    @PreAuthorize("hasRole('PROFESOR')")
    @PutMapping("/{notaId}")
    public ResponseEntity<NotaResponse> actualizar(
            @PathVariable Long notaId,
            @RequestBody @Valid NotaUpdateRequest request
    ) {
        Profesor profesor = (Profesor) securityContextService.getAuthenticatedPersona();
        return ResponseEntity.ok(notaService.actualizarNota(notaId, request, profesor.getId()));
    }

    @Operation(summary = "Ver mis notas (estudiante)")
    @PreAuthorize("hasRole('ESTUDIANTE')")
    @GetMapping("/mis-notas")
    public ResponseEntity<Page<NotaResponse>> misNotas(Pageable pageable) {
        Estudiante estudiante = (Estudiante) securityContextService.getAuthenticatedPersona();
        return ResponseEntity.ok(notaService.listarPorEstudiante(estudiante.getId(), pageable));
    }

    @Operation(summary = "Ver notas de mis cursos (profesor)")
    @PreAuthorize("hasRole('PROFESOR')")
    @GetMapping("/mis-cursos")
    public ResponseEntity<Page<NotaResponse>> notasDeMisCursos(Pageable pageable) {
        Profesor profesor = (Profesor) securityContextService.getAuthenticatedPersona();
        return ResponseEntity.ok(notaService.listarPorProfesor(profesor.getId(), pageable));
    }

    @Operation(summary = "Ver todas las notas (administrativo)")
    @PreAuthorize("hasRole('ADMINISTRATIVO')")
    @GetMapping
    public ResponseEntity<Page<NotaResponse>> todas(Pageable pageable) {
        securityContextService.getAuthenticatedPersona();
        return ResponseEntity.ok(notaService.listarTodas(pageable));
    }
}
