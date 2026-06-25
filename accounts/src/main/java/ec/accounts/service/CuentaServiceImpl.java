package ec.accounts.service;

import ec.accounts.client.ClienteClient;
import ec.accounts.dto.CuentaPatchRequest;
import ec.accounts.dto.CuentaRequest;
import ec.accounts.dto.CuentaResponse;
import ec.accounts.entity.Cuenta;
import ec.accounts.exception.DuplicateResourceException;
import ec.accounts.exception.ResourceNotFoundException;
import ec.accounts.repository.CuentaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CuentaServiceImpl implements CuentaService {

    private final CuentaRepository repository;
    private final ClienteClient clienteClient;

    public CuentaServiceImpl(CuentaRepository repository, ClienteClient clienteClient) {
        this.repository = repository;
        this.clienteClient = clienteClient;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CuentaResponse> findAll() {
        return repository.findAll().stream()
                .map(CuentaMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CuentaResponse findById(String numeroCuenta) {
        return CuentaMapper.toResponse(getOrThrow(numeroCuenta));
    }

    @Override
    public CuentaResponse create(CuentaRequest request) {
        if (repository.existsById(request.getNumeroCuenta())) {
            throw new DuplicateResourceException("Ya existe una cuenta con numero " + request.getNumeroCuenta());
        }
        // Comunicación entre microservicios: valida que el cliente exista
        clienteClient.getCliente(request.getClienteId());
        Cuenta saved = repository.save(CuentaMapper.toEntity(request));
        return CuentaMapper.toResponse(saved);
    }

    @Override
    public CuentaResponse update(String numeroCuenta, CuentaRequest request) {
        Cuenta cuenta = getOrThrow(numeroCuenta);
        clienteClient.getCliente(request.getClienteId());
        cuenta.setTipoCuenta(request.getTipoCuenta());
        cuenta.setSaldoInicial(request.getSaldoInicial());
        cuenta.setEstado(request.getEstado());
        cuenta.setClienteId(request.getClienteId());
        return CuentaMapper.toResponse(repository.save(cuenta));
    }

    @Override
    public CuentaResponse patch(String numeroCuenta, CuentaPatchRequest request) {
        Cuenta cuenta = getOrThrow(numeroCuenta);
        if (request.getTipoCuenta() != null) cuenta.setTipoCuenta(request.getTipoCuenta());
        if (request.getSaldoInicial() != null) cuenta.setSaldoInicial(request.getSaldoInicial());
        if (request.getEstado() != null) cuenta.setEstado(request.getEstado());
        if (request.getClienteId() != null) {
            clienteClient.getCliente(request.getClienteId());
            cuenta.setClienteId(request.getClienteId());
        }
        return CuentaMapper.toResponse(repository.save(cuenta));
    }

    @Override
    public void delete(String numeroCuenta) {
        repository.delete(getOrThrow(numeroCuenta));
    }

    private Cuenta getOrThrow(String numeroCuenta) {
        return repository.findById(numeroCuenta)
                .orElseThrow(() -> new ResourceNotFoundException("No existe la cuenta con numero " + numeroCuenta));
    }
}
