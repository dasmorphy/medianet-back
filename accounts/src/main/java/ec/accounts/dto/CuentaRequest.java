package ec.accounts.dto;

import ec.accounts.entity.TipoCuenta;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(description = "Datos de entrada de una cuenta")
public class CuentaRequest {

    @NotBlank(message = "El numero de cuenta es obligatorio")
    @Schema(example = "478758")
    private String numeroCuenta;

    @NotNull(message = "El tipo de cuenta es obligatorio")
    @Schema(example = "AHORRO")
    private TipoCuenta tipoCuenta;

    @NotNull(message = "El saldo inicial es obligatorio")
    @Schema(example = "2000.00")
    private BigDecimal saldoInicial;

    @NotNull(message = "El estado es obligatorio")
    @Schema(example = "true")
    private Boolean estado;

    @NotBlank(message = "El clienteId es obligatorio")
    @Schema(example = "CLI-001")
    private String clienteId;
}
