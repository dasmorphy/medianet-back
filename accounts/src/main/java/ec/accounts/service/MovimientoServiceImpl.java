package ec.accounts.service;

import ec.accounts.dto.MovimientoRequest;
import ec.accounts.dto.MovimientoResponse;
import ec.accounts.entity.Cuenta;
import ec.accounts.entity.Movimiento;
import ec.accounts.entity.TipoMovimiento;
import ec.accounts.exception.ResourceNotFoundException;
import ec.accounts.exception.SaldoNoDisponibleException;
import ec.accounts.repository.CuentaRepository;
import ec.accounts.repository.MovimientoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class MovimientoServiceImpl implements MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final CuentaRepository cuentaRepository;

    public MovimientoServiceImpl(MovimientoRepository movimientoRepository, CuentaRepository cuentaRepository) {
        this.movimientoRepository = movimientoRepository;
        this.cuentaRepository = cuentaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MovimientoResponse> findAll() {
        return movimientoRepository.findAll().stream()
                .map(MovimientoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public MovimientoResponse findById(Long id) {
        return MovimientoMapper.toResponse(getOrThrow(id));
    }

    @Override
    public MovimientoResponse create(MovimientoRequest request) {
        Cuenta cuenta = cuentaRepository.findById(request.getNumeroCuenta())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe la cuenta con numero " + request.getNumeroCuenta()));

        BigDecimal saldoActual = saldoActual(cuenta);
        BigDecimal valor = request.getValor();
        BigDecimal nuevoSaldo = saldoActual.add(valor);

        // F3 - Validación de saldo: un retiro no puede dejar el saldo en negativo
        if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoNoDisponibleException();
        }

        Movimiento movimiento = new Movimiento();
        movimiento.setCuenta(cuenta);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setValor(valor);
        movimiento.setSaldo(nuevoSaldo);
        movimiento.setTipoMovimiento(
                valor.compareTo(BigDecimal.ZERO) < 0 ? TipoMovimiento.DEBITO : TipoMovimiento.CREDITO);

        return MovimientoMapper.toResponse(movimientoRepository.save(movimiento));
    }

    @Override
    public void delete(Long id) {
        movimientoRepository.delete(getOrThrow(id));
    }

    /** Saldo corriente: el saldo del último movimiento, o el saldo inicial si no hay movimientos. */
    private BigDecimal saldoActual(Cuenta cuenta) {
        Movimiento ultimo = movimientoRepository
                .findFirstByCuentaNumeroCuentaOrderByFechaDescIdDesc(cuenta.getNumeroCuenta());
        return ultimo != null ? ultimo.getSaldo() : cuenta.getSaldoInicial();
    }

    private Movimiento getOrThrow(Long id) {
        return movimientoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el movimiento con id " + id));
    }
}
