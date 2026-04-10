package com.example.Universidad.api.controller;

import com.example.Universidad.api.dto.NotificacionResponse;
import com.example.Universidad.application.service.NotificacionService;
import com.example.Universidad.application.service.SecurityContextService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notificaciones")
@RequiredArgsConstructor
@Tag(name = "Notificaciones", description = "Bandeja de notificaciones internas")
public class NotificacionController {

    private final NotificacionService notificacionService;
    private final SecurityContextService securityContextService;

    @Operation(summary = "Listar mis notificaciones")
    @PreAuthorize("hasAnyRole('ADMINISTRATIVO','PROFESOR','ESTUDIANTE')")
    @GetMapping("/mias")
    public ResponseEntity<Page<NotificacionResponse>> mias(Pageable pageable) {
        Long personaId = securityContextService.getAuthenticatedPersona().getId();
        return ResponseEntity.ok(notificacionService.listarNotificacionesPersona(personaId, pageable));
    }

    @Operation(summary = "Marcar notificacion como leida")
    @PreAuthorize("hasAnyRole('ADMINISTRATIVO','PROFESOR','ESTUDIANTE')")
    @PatchMapping("/{notificacionId}/leer")
    public ResponseEntity<Void> marcarLeida(@PathVariable Long notificacionId) {
        Long personaId = securityContextService.getAuthenticatedPersona().getId();
        notificacionService.marcarLeida(notificacionId, personaId);
        return ResponseEntity.noContent().build();
    }
}
