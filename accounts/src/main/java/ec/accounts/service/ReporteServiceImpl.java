package ec.accounts.service;

import ec.accounts.client.ClienteClient;
import ec.accounts.dto.ClienteDto;
import ec.accounts.dto.ReporteResponse;
import ec.accounts.entity.Cuenta;
import ec.accounts.entity.Movimiento;
import ec.accounts.exception.ResourceNotFoundException;
import ec.accounts.repository.CuentaRepository;
import ec.accounts.repository.MovimientoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class ReporteServiceImpl implements ReporteService {

    private final CuentaRepository cuentaRepository;
    private final MovimientoRepository movimientoRepository;
    private final ClienteClient clienteClient;

    public ReporteServiceImpl(CuentaRepository cuentaRepository,
                              MovimientoRepository movimientoRepository,
                              ClienteClient clienteClient) {
        this.cuentaRepository = cuentaRepository;
        this.movimientoRepository = movimientoRepository;
        this.clienteClient = clienteClient;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReporteResponse> generarReporte(String clienteId, LocalDate desde, LocalDate hasta) {
        // Comunicación entre microservicios: obtiene el nombre del cliente
        ClienteDto cliente = clienteClient.getCliente(clienteId);

        List<Cuenta> cuentas = cuentaRepository.findByClienteId(clienteId);
        if (cuentas.isEmpty()) {
            throw new ResourceNotFoundException("El cliente " + clienteId + " no tiene cuentas asociadas");
        }
        Map<String, Cuenta> cuentasPorNumero = cuentas.stream()
                .collect(Collectors.toMap(Cuenta::getNumeroCuenta, Function.identity()));

        LocalDateTime inicio = desde.atStartOfDay();
        LocalDateTime fin = hasta.atTime(LocalTime.MAX);

        List<Movimiento> movimientos = movimientoRepository
                .findByCuentaClienteIdAndFechaBetweenOrderByFechaAsc(clienteId, inicio, fin);

        return movimientos.stream()
                .map(m -> {
                    Cuenta cuenta = cuentasPorNumero.get(m.getCuenta().getNumeroCuenta());
                    return ReporteResponse.builder()
                            .fecha(m.getFecha())
                            .cliente(cliente.getNombre())
                            .numeroCuenta(cuenta.getNumeroCuenta())
                            .tipo(cuenta.getTipoCuenta().name())
                            .saldoInicial(cuenta.getSaldoInicial())
                            .estado(cuenta.getEstado())
                            .movimiento(m.getValor())
                            .saldoDisponible(m.getSaldo())
                            .build();
                })
                .toList();
    }
}
