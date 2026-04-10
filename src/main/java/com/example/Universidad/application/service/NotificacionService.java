package com.example.Universidad.application.service;

import com.example.Universidad.api.dto.NotificacionResponse;
import com.example.Universidad.api.exception.ApiException;
import com.example.Universidad.domain.model.Notificacion;
import com.example.Universidad.domain.model.Persona;
import com.example.Universidad.infrastructure.repository.NotificacionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository notificacionRepository;

    @Transactional
    public void crearNotificacion(Persona destinatario, String mensaje) {
        Notificacion notificacion = new Notificacion();
        notificacion.setDestinatario(destinatario);
        notificacion.setMensaje(mensaje);
        notificacion.setLeida(false);
        notificacionRepository.save(notificacion);
    }

    @Transactional(readOnly = true)
    public Page<NotificacionResponse> listarNotificacionesPersona(Long personaId, Pageable pageable) {
        return notificacionRepository.findByDestinatarioIdOrderByFechaDesc(personaId, pageable)
                .map(this::toResponse);
    }

    @Transactional
    public void marcarLeida(Long notificacionId, Long personaId) {
        Notificacion notificacion = notificacionRepository.findById(notificacionId)
                .orElseThrow(() -> new ApiException("Notificacion no encontrada"));

        if (!notificacion.getDestinatario().getId().equals(personaId)) {
            throw new ApiException("No puedes editar esta notificacion");
        }
        notificacion.setLeida(true);
        notificacionRepository.save(notificacion);
    }

    private NotificacionResponse toResponse(Notificacion notificacion) {
        return new NotificacionResponse(
                notificacion.getId(),
                notificacion.getMensaje(),
                notificacion.isLeida(),
                notificacion.getFecha()
        );
    }
}
