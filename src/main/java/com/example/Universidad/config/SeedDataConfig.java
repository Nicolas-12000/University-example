package com.example.Universidad.config;

import com.example.Universidad.domain.model.Administrativo;
import com.example.Universidad.domain.model.Asignatura;
import com.example.Universidad.domain.model.Estudiante;
import com.example.Universidad.domain.model.Inscripcion;
import com.example.Universidad.domain.model.Nota;
import com.example.Universidad.domain.model.Profesor;
import com.example.Universidad.infrastructure.repository.AdministrativoRepository;
import com.example.Universidad.infrastructure.repository.AsignaturaRepository;
import com.example.Universidad.infrastructure.repository.EstudianteRepository;
import com.example.Universidad.infrastructure.repository.InscripcionRepository;
import com.example.Universidad.infrastructure.repository.NotaRepository;
import com.example.Universidad.infrastructure.repository.ProfesorRepository;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class SeedDataConfig {

    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seedData(
            AdministrativoRepository administrativoRepository,
            EstudianteRepository estudianteRepository,
            ProfesorRepository profesorRepository,
            AsignaturaRepository asignaturaRepository,
            InscripcionRepository inscripcionRepository,
            NotaRepository notaRepository
    ) {
        return args -> {
            if (administrativoRepository.count() > 0 || estudianteRepository.count() > 0 || profesorRepository.count() > 0) {
                return;
            }

            Administrativo admin = new Administrativo(
                    "Admin Principal",
                    "admin@uni.edu",
                    passwordEncoder.encode("Admin123*"),
                    "Registro"
            );
            administrativoRepository.save(admin);

            Profesor profesor = new Profesor(
                    "Ana Rojas",
                    "profesor@uni.edu",
                    passwordEncoder.encode("Profesor123*"),
                    "Matematicas"
            );
            profesorRepository.save(profesor);

            Estudiante estudiante = new Estudiante(
                    "Carlos Perez",
                    "estudiante@uni.edu",
                    passwordEncoder.encode("Estudiante123*"),
                    "EST-001"
            );
            estudianteRepository.save(estudiante);

            Asignatura asignatura = new Asignatura();
            asignatura.setCodigo("MAT101");
            asignatura.setNombre("Calculo I");
            asignatura.setProfesor(profesor);
            asignaturaRepository.save(asignatura);

            Inscripcion inscripcion = new Inscripcion();
            inscripcion.setEstudiante(estudiante);
            inscripcion.setAsignatura(asignatura);
            inscripcion.setPeriodo("2026-1");
            inscripcionRepository.save(inscripcion);

            Nota parcial = new Nota();
            parcial.setInscripcion(inscripcion);
            parcial.setTipo("PARCIAL_1");
            parcial.setValor(new BigDecimal("4.20"));
            notaRepository.save(parcial);

            Nota parcialDos = new Nota();
            parcialDos.setInscripcion(inscripcion);
            parcialDos.setTipo("PARCIAL_2");
            parcialDos.setValor(new BigDecimal("3.80"));
            notaRepository.save(parcialDos);
        };
    }
}
