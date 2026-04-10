package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Profesor;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {
    Optional<Profesor> findByCorreoIgnoreCase(String correo);
}
