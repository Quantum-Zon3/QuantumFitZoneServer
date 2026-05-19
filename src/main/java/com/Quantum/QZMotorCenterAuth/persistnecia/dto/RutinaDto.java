package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Información de una rutina de entrenamiento")
public class RutinaDto {

    @Schema(description = "ID de la rutina", example = "1")
    private Integer idRutina;

    @Schema(description = "Nombre de la rutina", example = "Rutina de pecho", required = true)
    private String nombre;

    @Schema(description = "Categoría", example = "Strength & Conditioning")
    private String categoria;

    @Schema(description = "Segundos de descanso entre ejercicios", example = "60")
    private Integer descansoSegundos;

    @Schema(description = "ID del usuario dueño", example = "1")
    private Integer idUsuario;
}
