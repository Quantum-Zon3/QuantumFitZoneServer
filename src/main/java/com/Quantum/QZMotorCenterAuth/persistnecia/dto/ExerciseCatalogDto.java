package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Ejercicio del catálogo")
public class ExerciseCatalogDto {

    @Schema(description = "ID del ejercicio", example = "1")
    private Integer idExercise;

    @Schema(description = "Nombre del ejercicio", example = "Press de banca", required = true)
    private String nombre;

    @Schema(description = "Descripción del ejercicio", example = "Ejercicio para pecho con barra")
    private String descripcion;

    @Schema(description = "Grupo muscular", example = "Pecho")
    private String grupoMuscular;

    @Schema(description = "ID de la máquina asociada", example = "1")
    private Integer idMaquina;

    @Schema(description = "Series recomendadas", example = "4")
    private Integer series;

    @Schema(description = "Repeticiones recomendadas", example = "12")
    private Integer repeticiones;
}
