package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AsignaturaRepository extends JpaRepository<Asignatura, Long> {
}
