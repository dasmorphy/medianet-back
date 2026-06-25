package ec.accounts.service;

import ec.accounts.dto.CuentaRequest;
import ec.accounts.dto.CuentaResponse;
import ec.accounts.entity.Cuenta;

public final class CuentaMapper {

    private CuentaMapper() {
    }

    public static Cuenta toEntity(CuentaRequest req) {
        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta(req.getNumeroCuenta());
        cuenta.setTipoCuenta(req.getTipoCuenta());
        cuenta.setSaldoInicial(req.getSaldoInicial());
        cuenta.setEstado(req.getEstado());
        cuenta.setClienteId(req.getClienteId());
        return cuenta;
    }

    public static CuentaResponse toResponse(Cuenta cuenta) {
        return CuentaResponse.builder()
                .numeroCuenta(cuenta.getNumeroCuenta())
                .tipoCuenta(cuenta.getTipoCuenta())
                .saldoInicial(cuenta.getSaldoInicial())
                .estado(cuenta.getEstado())
                .clienteId(cuenta.getClienteId())
                .build();
    }
}
