package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Nota;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    Page<Nota> findByInscripcionEstudianteId(Long estudianteId, Pageable pageable);

    Page<Nota> findByInscripcionAsignaturaProfesorId(Long profesorId, Pageable pageable);
}
