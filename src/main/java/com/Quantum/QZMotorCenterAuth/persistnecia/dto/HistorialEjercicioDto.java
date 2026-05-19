package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Detalle de un ejercicio realizado en una sesión")
public class HistorialEjercicioDto {

    @Schema(description = "ID del historial de ejercicio", example = "1")
    private Integer idHistorialEjercicio;

    @Schema(description = "ID del historial de entrenamiento", example = "1", required = true)
    private Integer idHistorial;

    @Schema(description = "ID de la rutina", example = "1", required = true)
    private Integer idRutina;

    @Schema(description = "ID del ejercicio del catálogo", example = "1", required = true)
    private Integer idExercise;

    @Schema(description = "Correo del usuario", example = "juan@gmail.com", required = true)
    private String correoUsuario;

    @Schema(description = "Fecha", example = "2026-05-19", required = true)
    private String fecha;

    @Schema(description = "Orden del ejercicio", example = "1")
    private Integer orden;

    @Schema(description = "Nombre del ejercicio", example = "Press de banca", required = true)
    private String nombreEjercicio;

    @Schema(description = "Series objetivo", example = "4")
    private Integer seriesObjetivo;

    @Schema(description = "Repeticiones objetivo", example = "12")
    private Integer repeticionesObjetivo;

    @Schema(description = "Peso objetivo", example = "50.0")
    private Double pesoObjetivo;

    @Schema(description = "Series realizadas", example = "4")
    private Integer seriesRealizadas;

    @Schema(description = "Repeticiones realizadas", example = "10")
    private Integer repeticionesRealizadas;

    @Schema(description = "Peso realizado", example = "45.0")
    private Double pesoRealizado;

    @Schema(description = "Si fue completado", example = "true")
    private Boolean completado;
}
