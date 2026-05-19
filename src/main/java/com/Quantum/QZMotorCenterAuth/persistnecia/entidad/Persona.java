package com.Quantum.QZMotorCenterAuth.persistnecia.entidad;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "personas")
public class Persona {

    @Column(name = "nombre", length = 100)
    private String nombre;

    @Id
    @Column(name = "correo", nullable = false, length = 150)
    private String correo;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Column(name = "rol", length = 50)
    private String rol = "usuario";

    @Column(name = "peso")
    private Float peso = 0f;

    @Column(name = "estatura")
    private Float estatura = 0f;

    @Column(name = "imc")
    private Float imc = 0f;

    @Column(name = "estado")
    private Boolean estado = true;

    @Column(name = "fotoPerfilUri")
    private String fotoPerfilUri;

    @Column(name = "resultado", length = 255)
    private String resultado;
}
