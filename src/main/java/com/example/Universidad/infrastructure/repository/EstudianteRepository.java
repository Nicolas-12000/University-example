package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Estudiante;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
    Optional<Estudiante> findByCorreoIgnoreCase(String correo);
}
