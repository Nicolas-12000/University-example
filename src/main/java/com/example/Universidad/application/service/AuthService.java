package com.example.Universidad.application.service;

import com.example.Universidad.api.dto.AuthLoginRequest;
import com.example.Universidad.api.dto.AuthResponse;
import com.example.Universidad.api.dto.RegisterAdministrativoRequest;
import com.example.Universidad.api.dto.RegisterEstudianteRequest;
import com.example.Universidad.api.dto.RegisterProfesorRequest;
import com.example.Universidad.api.exception.ApiException;
import com.example.Universidad.domain.model.Administrativo;
import com.example.Universidad.domain.model.Estudiante;
import com.example.Universidad.domain.model.Profesor;
import com.example.Universidad.infrastructure.repository.AdministrativoRepository;
import com.example.Universidad.infrastructure.repository.EstudianteRepository;
import com.example.Universidad.infrastructure.repository.PersonaRepository;
import com.example.Universidad.infrastructure.repository.ProfesorRepository;
import com.example.Universidad.infrastructure.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PersonaRepository personaRepository;
    private final EstudianteRepository estudianteRepository;
    private final ProfesorRepository profesorRepository;
    private final AdministrativoRepository administrativoRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse registerEstudiante(RegisterEstudianteRequest request) {
        validarCorreoUnico(request.correo());
        Estudiante estudiante = new Estudiante(
                request.nombre(),
                request.correo(),
                passwordEncoder.encode(request.password()),
                request.codigo()
        );
        estudianteRepository.save(estudiante);
        return crearAuthResponse(estudiante.getCorreo());
    }

    @Transactional
    public AuthResponse registerProfesor(RegisterProfesorRequest request) {
        validarCorreoUnico(request.correo());
        Profesor profesor = new Profesor(
                request.nombre(),
                request.correo(),
                passwordEncoder.encode(request.password()),
                request.especialidad()
        );
        profesorRepository.save(profesor);
        return crearAuthResponse(profesor.getCorreo());
    }

    @Transactional
    public AuthResponse registerAdministrativo(RegisterAdministrativoRequest request) {
        validarCorreoUnico(request.correo());
        Administrativo administrativo = new Administrativo(
                request.nombre(),
                request.correo(),
                passwordEncoder.encode(request.password()),
                request.area()
        );
        administrativoRepository.save(administrativo);
        return crearAuthResponse(administrativo.getCorreo());
    }

    public AuthResponse login(AuthLoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.correo(), request.password())
        );
        return crearAuthResponse(request.correo());
    }

    private void validarCorreoUnico(String correo) {
        if (personaRepository.findByCorreoIgnoreCase(correo).isPresent()) {
            throw new ApiException("El correo ya existe");
        }
    }

    private AuthResponse crearAuthResponse(String correo) {
        var persona = personaRepository.findByCorreoIgnoreCase(correo)
                .orElseThrow(() -> new ApiException("Usuario no encontrado"));
        String token = jwtService.generateToken(persona.getCorreo(), persona.getRol().name());
        return new AuthResponse(token, "Bearer", persona.getRol().name(), persona.getNombre(), persona.getCorreo());
    }
}
