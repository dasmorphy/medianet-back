package ec.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "Datos de entrada de un movimiento")
public class MovimientoRequest {

    @NotBlank(message = "El numero de cuenta es obligatorio")
    @Schema(example = "478758")
    private String numeroCuenta;

    @NotNull(message = "El valor es obligatorio")
    @Schema(description = "Positivo para depósito (crédito), negativo para retiro (débito)", example = "-575.00")
    private BigDecimal valor;
}
