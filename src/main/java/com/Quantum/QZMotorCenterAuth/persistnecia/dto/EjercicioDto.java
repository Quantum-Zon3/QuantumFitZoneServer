package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Ejercicio asignado a una rutina")
public class EjercicioDto {

    @Schema(description = "ID del ejercicio", example = "1")
    private Integer idEjercicio;

    @Schema(description = "ID de la rutina", example = "1", required = true)
    private Integer idRutina;

    @Schema(description = "ID de la máquina", example = "1", required = true)
    private Integer idMaquina;

    @Schema(description = "Peso objetivo general", example = "50.0")
    private Double objetivoPeso;

    @Schema(description = "Repeticiones objetivo general", example = "12")
    private Integer objetivoRepeticiones;

    @Schema(description = "Series objetivo general", example = "4")
    private Integer objetivoSeries;

    @Schema(description = "Fecha del ejercicio", example = "2026-05-19")
    private String fecha;

    @Schema(description = "Series del ejercicio")
    private List<SerieDto> series;
}
