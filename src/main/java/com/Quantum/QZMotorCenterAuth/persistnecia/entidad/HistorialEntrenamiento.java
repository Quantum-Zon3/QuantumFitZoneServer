package com.Quantum.QZMotorCenterAuth.persistnecia.entidad;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historial_entrenamientos")
public class HistorialEntrenamiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial")
    private Integer idHistorial;

    @Column(name = "correo_usuario", nullable = false, length = 150)
    private String correoUsuario;

    @Column(name = "id_rutina")
    private Integer idRutina;

    @Column(name = "fecha", nullable = false, length = 50)
    private String fecha;

    @Column(name = "fecha_inicio", length = 50)
    private String fechaInicio;

    @Column(name = "fecha_fin", length = 50)
    private String fechaFin;

    @Column(name = "titulo", nullable = false, length = 200)
    private String titulo;

    @Column(name = "duracion_minutos")
    private Integer duracionMinutos;

    @Column(name = "duracion_segundos")
    private Integer duracionSegundos;

    @Column(name = "kcal")
    private Integer kcal;

    @Column(name = "categoria", length = 50)
    private String categoria = "strength";

    @Column(name = "en_progreso")
    private Boolean enProgreso = false;

    @Column(name = "completado")
    private Boolean completado = true;
}
