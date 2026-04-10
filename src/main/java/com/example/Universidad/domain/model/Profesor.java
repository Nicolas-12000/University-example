package com.example.Universidad.domain.model;

import com.example.Universidad.domain.model.enums.Rol;
import com.example.Universidad.domain.model.interfaces.Autenticable;
import com.example.Universidad.domain.model.interfaces.Evaluador;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Profesor extends Persona implements Evaluador, Autenticable {

    @Column(nullable = false)
    private String especialidad;

    public Profesor(String nombre, String correo, String password, String especialidad) {
        super(nombre, correo, password, Rol.PROFESOR);
        this.especialidad = especialidad;
    }

    @Override
    public void evaluar(Estudiante estudiante, Double nota) {
        // La evaluacion se concreta en el servicio de notas.
    }

    @Override
    public boolean login(String usuario, String password) {
        return getCorreo().equalsIgnoreCase(usuario);
    }
}
