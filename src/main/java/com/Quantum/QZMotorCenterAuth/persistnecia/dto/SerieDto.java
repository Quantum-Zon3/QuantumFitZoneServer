package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Serie individual de un ejercicio")
public class SerieDto {

    @Schema(description = "ID de la serie", example = "1")
    private Integer idSerie;

    @Schema(description = "ID del ejercicio al que pertenece", example = "1", required = true)
    private Integer idEjercicio;

    @Schema(description = "Número de serie (orden)", example = "1")
    private Integer numeroSerie;

    @Schema(description = "Peso usado en kg", example = "50.0")
    private Double peso;

    @Schema(description = "Repeticiones realizadas", example = "12")
    private Integer repeticiones;

    @Schema(description = "Peso objetivo de esta serie", example = "55.0")
    private Double pesoObjetivo;

    @Schema(description = "Repeticiones objetivo de esta serie", example = "15")
    private Integer repeticionesObjetivo;

    @Schema(description = "Si la serie fue completada", example = "false")
    private Boolean completada;
}
