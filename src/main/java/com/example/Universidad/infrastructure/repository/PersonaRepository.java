package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Persona;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
    Optional<Persona> findByCorreoIgnoreCase(String correo);
}
