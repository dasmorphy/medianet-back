package ec.clients.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

/**
 * Actualización parcial (PATCH) de un cliente. Todos los campos son opcionales;
 * solo se aplican los que llegan con valor no nulo.
 */
@Getter
@Setter
@Schema(description = "Campos opcionales para actualización parcial de un cliente")
public class ClientePatchRequest {

    private String nombre;
    private String genero;
    private Integer edad;
    private String identificacion;
    private String direccion;
    private String telefono;
    private String password;
    private Boolean estado;
}
