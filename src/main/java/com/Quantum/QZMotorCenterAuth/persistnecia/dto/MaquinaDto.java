package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Información de una máquina del gimnasio")
public class MaquinaDto {

    @Schema(description = "ID de la máquina", example = "1")
    private Integer idMaquina;

    @Schema(description = "Nombre de la máquina", example = "Press de banca", required = true)
    private String nombre;

    @Schema(description = "Grupo muscular que trabaja", example = "Pecho")
    private String grupoMuscular;

    @Schema(description = "Descripción de la máquina", example = "Máquina para ejercicios de pecho")
    private String descripcion;

    @Schema(description = "URL de la imagen", example = "https://example.com/press.jpg")
    private String imagen;
}
