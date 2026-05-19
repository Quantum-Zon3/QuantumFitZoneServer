package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Historial de una sesión de entrenamiento")
public class HistorialEntrenamientoDto {

    @Schema(description = "ID del historial", example = "1")
    private Integer idHistorial;

    @Schema(description = "Correo del usuario", example = "juan@gmail.com", required = true)
    private String correoUsuario;

    @Schema(description = "ID de la rutina realizada", example = "1")
    private Integer idRutina;

    @Schema(description = "Fecha del entrenamiento", example = "2026-05-19", required = true)
    private String fecha;

    @Schema(description = "Fecha y hora de inicio", example = "2026-05-19T10:00:00")
    private String fechaInicio;

    @Schema(description = "Fecha y hora de fin", example = "2026-05-19T11:00:00")
    private String fechaFin;

    @Schema(description = "Título del entrenamiento", example = "Entrenamiento de pecho", required = true)
    private String titulo;

    @Schema(description = "Duración en minutos", example = "60")
    private Integer duracionMinutos;

    @Schema(description = "Duración en segundos (adicional)", example = "30")
    private Integer duracionSegundos;

    @Schema(description = "Kilocalorías quemadas", example = "350")
    private Integer kcal;

    @Schema(description = "Categoría del entrenamiento", example = "strength")
    private String categoria;

    @Schema(description = "Si está en progreso", example = "false")
    private Boolean enProgreso;

    @Schema(description = "Si fue completado", example = "true")
    private Boolean completado;
}
