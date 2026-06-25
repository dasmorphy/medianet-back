package ec.accounts.service;

import ec.accounts.dto.MovimientoResponse;
import ec.accounts.entity.Movimiento;

public final class MovimientoMapper {

    private MovimientoMapper() {
    }

    public static MovimientoResponse toResponse(Movimiento m) {
        return MovimientoResponse.builder()
                .id(m.getId())
                .fecha(m.getFecha())
                .tipoMovimiento(m.getTipoMovimiento())
                .valor(m.getValor())
                .saldo(m.getSaldo())
                .numeroCuenta(m.getCuenta().getNumeroCuenta())
                .build();
    }
}
