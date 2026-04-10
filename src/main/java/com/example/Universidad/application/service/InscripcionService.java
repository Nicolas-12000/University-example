package com.example.Universidad.application.service;

import com.example.Universidad.api.dto.InscripcionRequest;
import com.example.Universidad.api.exception.ApiException;
import com.example.Universidad.domain.model.Inscripcion;
import com.example.Universidad.infrastructure.repository.AsignaturaRepository;
import com.example.Universidad.infrastructure.repository.EstudianteRepository;
import com.example.Universidad.infrastructure.repository.InscripcionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final EstudianteRepository estudianteRepository;
    private final AsignaturaRepository asignaturaRepository;

    @Transactional
    public Inscripcion crear(InscripcionRequest request) {
        var estudiante = estudianteRepository.findById(request.estudianteId())
                .orElseThrow(() -> new ApiException("Estudiante no encontrado"));
        var asignatura = asignaturaRepository.findById(request.asignaturaId())
                .orElseThrow(() -> new ApiException("Asignatura no encontrada"));

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setEstudiante(estudiante);
        inscripcion.setAsignatura(asignatura);
        inscripcion.setPeriodo(request.periodo());
        return inscripcionRepository.save(inscripcion);
    }
}
