package com.Quantum.QZMotorCenterAuth.persistnecia.entidad;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "rutina_ejercicios", indexes = {
    @Index(name = "idx_rutina_ejercicio_rutina", columnList = "id_rutina"),
    @Index(name = "idx_rutina_ejercicio_exercise", columnList = "id_exercise")
})
public class RutinaEjercicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rutina_ejercicio")
    private Integer idRutinaEjercicio;

    @Column(name = "id_rutina", nullable = false)
    private Integer idRutina;

    @Column(name = "id_exercise", nullable = false)
    private Integer idExercise;

    @Column(name = "orden")
    private Integer orden;

    @Column(name = "peso_actual")
    private Double pesoActual;

    @Column(name = "peso_objetivo")
    private Double pesoObjetivo;
}
