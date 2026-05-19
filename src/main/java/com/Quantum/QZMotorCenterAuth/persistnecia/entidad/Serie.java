package com.Quantum.QZMotorCenterAuth.persistnecia.entidad;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "series", indexes = {
    @Index(name = "idx_serie_ejercicio", columnList = "id_ejercicio")
})
public class Serie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_serie")
    private Integer idSerie;

    @Column(name = "id_ejercicio", nullable = false)
    private Integer idEjercicio;

    @Column(name = "numero_serie")
    private Integer numeroSerie;

    @Column(name = "peso")
    private Double peso;

    @Column(name = "repeticiones")
    private Integer repeticiones;

    @Column(name = "peso_objetivo")
    private Double pesoObjetivo;

    @Column(name = "repeticiones_objetivo")
    private Integer repeticionesObjetivo;

    @Column(name = "completada")
    private Boolean completada = false;
}
