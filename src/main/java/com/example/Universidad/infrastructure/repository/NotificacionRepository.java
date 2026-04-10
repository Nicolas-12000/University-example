package com.example.Universidad.infrastructure.repository;

import com.example.Universidad.domain.model.Notificacion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
    Page<Notificacion> findByDestinatarioIdOrderByFechaDesc(Long destinatarioId, Pageable pageable);
}
