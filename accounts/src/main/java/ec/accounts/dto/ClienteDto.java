package ec.accounts.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Vista del cliente tal como la expone el microservicio de clientes.
 * Solo se mapean los campos que necesita el microservicio de cuentas.
 */
@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ClienteDto {

    private String clienteId;
    private String nombre;
    private Boolean estado;
}
