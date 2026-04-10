package com.example.Universidad.application.service;

import com.example.Universidad.api.dto.AsignaturaRequest;
import com.example.Universidad.api.exception.ApiException;
import com.example.Universidad.domain.model.Asignatura;
import com.example.Universidad.infrastructure.repository.AsignaturaRepository;
import com.example.Universidad.infrastructure.repository.ProfesorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AsignaturaService {

    private final AsignaturaRepository asignaturaRepository;
    private final ProfesorRepository profesorRepository;

    @Transactional
    public Asignatura crear(AsignaturaRequest request) {
        var profesor = profesorRepository.findById(request.profesorId())
                .orElseThrow(() -> new ApiException("Profesor no encontrado"));

        Asignatura asignatura = new Asignatura();
        asignatura.setCodigo(request.codigo());
        asignatura.setNombre(request.nombre());
        asignatura.setProfesor(profesor);
        return asignaturaRepository.save(asignatura);
    }

    @Transactional(readOnly = true)
    public Page<Asignatura> listar(Pageable pageable) {
        return asignaturaRepository.findAll(pageable);
    }
}
