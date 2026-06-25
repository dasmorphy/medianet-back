package ec.clients.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

/**
 * Datos de entrada para crear / actualizar un cliente.
 */
@Getter
@Setter
@Schema(description = "Datos de entrada de un cliente")
public class ClienteRequest {

    @NotBlank(message = "El clienteId es obligatorio")
    @Schema(example = "CLI-001")
    private String clienteId;

    @NotBlank(message = "El nombre es obligatorio")
    @Schema(example = "Jose Lema")
    private String nombre;

    @Schema(example = "Masculino")
    private String genero;

    @Min(value = 0, message = "La edad no puede ser negativa")
    @Schema(example = "32")
    private Integer edad;

    @NotBlank(message = "La identificacion es obligatoria")
    @Schema(example = "1712345678")
    private String identificacion;

    @Schema(example = "Otavalo sn y principal")
    private String direccion;

    @Schema(example = "098254785")
    private String telefono;

    @NotBlank(message = "La contraseña es obligatoria")
    @Schema(example = "1234")
    private String password;

    @NotNull(message = "El estado es obligatorio")
    @Schema(example = "true")
    private Boolean estado;
}
