package com.Quantum.QZMotorCenterAuth.persistnecia.entidad;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ejercicios", indexes = {
    @Index(name = "idx_ejercicio_rutina", columnList = "id_rutina"),
    @Index(name = "idx_ejercicio_maquina", columnList = "id_maquina")
})
public class Ejercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ejercicio")
    private Integer idEjercicio;

    @Column(name = "id_rutina", nullable = false)
    private Integer idRutina;

    @Column(name = "id_maquina", nullable = false)
    private Integer idMaquina;

    @Column(name = "objetivo_peso")
    private Double objetivoPeso;

    @Column(name = "objetivo_repeticiones")
    private Integer objetivoRepeticiones;

    @Column(name = "objetivo_series")
    private Integer objetivoSeries;

    @Column(name = "fecha", length = 50)
    private String fecha;
}
