package ec.accounts.service;

import ec.accounts.dto.CuentaPatchRequest;
import ec.accounts.dto.CuentaRequest;
import ec.accounts.dto.CuentaResponse;

import java.util.List;

public interface CuentaService {

    List<CuentaResponse> findAll();

    CuentaResponse findById(String numeroCuenta);

    CuentaResponse create(CuentaRequest request);

    CuentaResponse update(String numeroCuenta, CuentaRequest request);

    CuentaResponse patch(String numeroCuenta, CuentaPatchRequest request);

    void delete(String numeroCuenta);
}
