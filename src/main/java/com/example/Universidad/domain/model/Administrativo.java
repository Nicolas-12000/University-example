package com.example.Universidad.domain.model;

import com.example.Universidad.domain.model.enums.Rol;
import com.example.Universidad.domain.model.interfaces.Aprobador;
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
public class Administrativo extends Persona implements Aprobador, Notificable, Autenticable {

    @Column(nullable = false)
    private String area;

    public Administrativo(String nombre, String correo, String password, String area) {
        super(nombre, correo, password, Rol.ADMINISTRATIVO);
        this.area = area;
    }

    @Override
    public void aprobarSolicitud(String codigoSolicitud) {
        // Se deja el contrato para futuras aprobaciones administrativas.
    }

    @Override
    public void enviarNotificacion(String mensaje) {
        // Se persiste como entidad Notificacion desde la capa de aplicacion.
    }

    @Override
    public boolean login(String usuario, String password) {
        return getCorreo().equalsIgnoreCase(usuario);
    }
}
