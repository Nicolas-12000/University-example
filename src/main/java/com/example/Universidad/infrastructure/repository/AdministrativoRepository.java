package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Administrativo;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdministrativoRepository extends JpaRepository<Administrativo, Long> {
    Optional<Administrativo> findByCorreoIgnoreCase(String correo);
}
