package com.example.Universidad.application.service;

import com.example.Universidad.api.exception.ApiException;
import com.example.Universidad.domain.model.Persona;
import com.example.Universidad.infrastructure.repository.PersonaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SecurityContextService {

    private final PersonaRepository personaRepository;

    public Persona getAuthenticatedPersona() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || authentication.getName() == null) {
            throw new ApiException("No existe usuario autenticado");
        }

        return personaRepository.findByCorreoIgnoreCase(authentication.getName())
                .orElseThrow(() -> new ApiException("Usuario autenticado no encontrado"));
    }
}
