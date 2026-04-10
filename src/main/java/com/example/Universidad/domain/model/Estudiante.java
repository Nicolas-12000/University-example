package com.example.Universidad.domain.model;

import com.example.Universidad.domain.model.enums.Rol;
import com.example.Universidad.domain.model.interfaces.Autenticable;
import com.example.Universidad.domain.model.interfaces.Notificable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
public class Estudiante extends Persona implements Autenticable, Notificable {

    @Column(nullable = false, unique = true)
    private String codigo;

    public Estudiante(String nombre, String correo, String password, String codigo) {
        super(nombre, correo, password, Rol.ESTUDIANTE);
        this.codigo = codigo;
    }

    @Override
    public boolean login(String usuario, String password) {
        return getCorreo().equalsIgnoreCase(usuario);
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        // Se persiste como entidad Notificacion desde la capa de aplicacion.
    }
}
