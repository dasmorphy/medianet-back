package ec.accounts.dto;

import ec.accounts.entity.TipoCuenta;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Actualización parcial (PATCH) de una cuenta. Solo se aplican los campos no nulos.
 */
@Getter
@Setter
@Schema(description = "Campos opcionales para actualización parcial de una cuenta")
public class CuentaPatchRequest {

    private TipoCuenta tipoCuenta;
    private BigDecimal saldoInicial;
    private Boolean estado;
    private String clienteId;
}
