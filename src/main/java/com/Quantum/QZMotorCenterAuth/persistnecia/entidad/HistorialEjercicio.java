package com.Quantum.QZMotorCenterAuth.persistnecia.entidad;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "historial_ejercicios", indexes = {
    @Index(name = "idx_hist_ejercicio_historial", columnList = "id_historial"),
    @Index(name = "idx_hist_ejercicio_rutina", columnList = "id_rutina"),
    @Index(name = "idx_hist_ejercicio_exercise", columnList = "id_exercise")
})
public class HistorialEjercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historial_ejercicio")
    private Integer idHistorialEjercicio;

    @Column(name = "id_historial", nullable = false)
    private Integer idHistorial;

    @Column(name = "id_rutina", nullable = false)
    private Integer idRutina;

    @Column(name = "id_exercise", nullable = false)
    private Integer idExercise;

    @Column(name = "correo_usuario", nullable = false, length = 150)
    private String correoUsuario;

    @Column(name = "fecha", nullable = false, length = 50)
    private String fecha;

    @Column(name = "orden")
    private Integer orden = 0;

    @Column(name = "nombre_ejercicio", nullable = false, length = 200)
    private String nombreEjercicio;

    @Column(name = "series_objetivo")
    private Integer seriesObjetivo;

    @Column(name = "repeticiones_objetivo")
    private Integer repeticionesObjetivo;

    @Column(name = "peso_objetivo")
    private Double pesoObjetivo;

    @Column(name = "series_realizadas")
    private Integer seriesRealizadas;

    @Column(name = "repeticiones_realizadas")
    private Integer repeticionesRealizadas;

    @Column(name = "peso_realizado")
    private Double pesoRealizado;

    @Column(name = "completado")
    private Boolean completado = false;
}
