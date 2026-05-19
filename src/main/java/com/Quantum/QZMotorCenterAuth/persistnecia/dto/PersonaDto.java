package com.Quantum.QZMotorCenterAuth.persistnecia.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Información de la persona/usuario")
public class PersonaDto {

    @Schema(description = "Nombre de la persona", example = "Juan Pérez")
    private String nombre;

    @Schema(description = "Correo electrónico (identificador único)", example = "juan@gmail.com", required = true)
    private String correo;

    @Schema(description = "Contraseña", example = "miPassword123", required = true)
    private String password;

    @Schema(description = "Rol del usuario", example = "usuario")
    private String rol;

    @Schema(description = "Peso en kg", example = "75.5")
    private Float peso;

    @Schema(description = "Estatura en cm", example = "175.0")
    private Float estatura;

    @Schema(description = "Índice de masa corporal", example = "24.6")
    private Float imc;

    @Schema(description = "Estado activo/inactivo", example = "true")
    private Boolean estado;

    @Schema(description = "URI de la imagen de perfil", example = "perfil.jpg")
    private String fotoPerfilUri;

    @Schema(description = "Resultado del cálculo IMC", example = "Normal")
    private String resultado;
}
