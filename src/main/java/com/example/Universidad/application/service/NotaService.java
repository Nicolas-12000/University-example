package com.example.Universidad.application.service;

import com.example.Universidad.api.dto.NotaRequest;
import com.example.Universidad.api.dto.NotaResponse;
import com.example.Universidad.api.dto.NotaUpdateRequest;
import com.example.Universidad.api.exception.ApiException;
import com.example.Universidad.domain.model.Nota;
import com.example.Universidad.infrastructure.repository.AdministrativoRepository;
import com.example.Universidad.infrastructure.repository.InscripcionRepository;
import com.example.Universidad.infrastructure.repository.NotaRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class NotaService {

    private final NotaRepository notaRepository;
    private final InscripcionRepository inscripcionRepository;
    private final AdministrativoRepository administrativoRepository;
    private final NotificacionService notificacionService;

    @Transactional
    public NotaResponse crearNota(NotaRequest request, Long profesorId) {
        validarRango(request.valor());
        var inscripcion = inscripcionRepository.findById(request.inscripcionId())
                .orElseThrow(() -> new ApiException("Inscripcion no encontrada"));

        if (!inscripcion.getAsignatura().getProfesor().getId().equals(profesorId)) {
            throw new ApiException("Solo el profesor titular puede crear notas de esta asignatura");
        }

        Nota nota = new Nota();
        nota.setInscripcion(inscripcion);
        nota.setTipo(request.tipo());
        nota.setValor(request.valor());
        Nota saved = notaRepository.save(nota);

        return toResponse(saved);
    }

    @Transactional
    public NotaResponse actualizarNota(Long notaId, NotaUpdateRequest request, Long profesorId) {
        validarRango(request.valor());
        Nota nota = notaRepository.findById(notaId)
                .orElseThrow(() -> new ApiException("Nota no encontrada"));

        if (!nota.getInscripcion().getAsignatura().getProfesor().getId().equals(profesorId)) {
            throw new ApiException("Solo el profesor titular puede modificar esta nota");
        }

        nota.setTipo(request.tipo());
        nota.setValor(request.valor());
        Nota saved = notaRepository.save(nota);

        String mensaje = "La nota " + saved.getTipo() + " de "
                + saved.getInscripcion().getAsignatura().getNombre()
                + " fue actualizada a " + saved.getValor();

        notificacionService.crearNotificacion(saved.getInscripcion().getEstudiante(), mensaje);
        administrativoRepository.findAll()
                .forEach(admin -> notificacionService.crearNotificacion(admin, mensaje));

        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<NotaResponse> listarPorEstudiante(Long estudianteId, Pageable pageable) {
        return notaRepository.findByInscripcionEstudianteId(estudianteId, pageable)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<NotaResponse> listarPorProfesor(Long profesorId, Pageable pageable) {
        return notaRepository.findByInscripcionAsignaturaProfesorId(profesorId, pageable)
                .map(this::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<NotaResponse> listarTodas(Pageable pageable) {
        return notaRepository.findAll(pageable).map(this::toResponse);
    }

    private void validarRango(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) < 0 || valor.compareTo(new BigDecimal("5.0")) > 0) {
            throw new ApiException("La nota debe estar entre 0.0 y 5.0");
        }
    }

    private NotaResponse toResponse(Nota nota) {
        var inscripcion = nota.getInscripcion();
        return new NotaResponse(
                nota.getId(),
                inscripcion.getEstudiante().getNombre(),
                inscripcion.getEstudiante().getCorreo(),
                inscripcion.getAsignatura().getNombre(),
                inscripcion.getAsignatura().getProfesor().getNombre(),
                inscripcion.getPeriodo(),
                nota.getTipo(),
                nota.getValor(),
                nota.getUpdatedAt()
        );
    }
}
