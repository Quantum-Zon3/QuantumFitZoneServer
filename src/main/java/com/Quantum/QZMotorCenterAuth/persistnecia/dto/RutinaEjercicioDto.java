package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Relación entre rutina y ejercicio del catálogo")
public class RutinaEjercicioDto {

    @Schema(description = "ID de la relación", example = "1")
    private Integer idRutinaEjercicio;

    @Schema(description = "ID de la rutina", example = "1", required = true)
    private Integer idRutina;

    @Schema(description = "ID del ejercicio del catálogo", example = "1", required = true)
    private Integer idExercise;

    @Schema(description = "Orden del ejercicio en la rutina", example = "1")
    private Integer orden;

    @Schema(description = "Peso actual", example = "40.0")
    private Double pesoActual;

    @Schema(description = "Peso objetivo", example = "50.0")
    private Double pesoObjetivo;
}
