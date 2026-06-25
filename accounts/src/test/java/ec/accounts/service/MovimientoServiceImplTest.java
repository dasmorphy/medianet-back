package ec.accounts.service;

import ec.accounts.dto.MovimientoRequest;
import ec.accounts.dto.MovimientoResponse;
import ec.accounts.entity.Cuenta;
import ec.accounts.entity.Movimiento;
import ec.accounts.entity.TipoCuenta;
import ec.accounts.entity.TipoMovimiento;
import ec.accounts.exception.SaldoNoDisponibleException;
import ec.accounts.repository.CuentaRepository;
import ec.accounts.repository.MovimientoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MovimientoServiceImplTest {

    @Mock
    private MovimientoRepository movimientoRepository;

    @Mock
    private CuentaRepository cuentaRepository;

    @InjectMocks
    private MovimientoServiceImpl service;

    private Cuenta cuentaConSaldo(BigDecimal saldoInicial) {
        Cuenta cuenta = new Cuenta();
        cuenta.setNumeroCuenta("478758");
        cuenta.setTipoCuenta(TipoCuenta.AHORRO);
        cuenta.setSaldoInicial(saldoInicial);
        cuenta.setEstado(true);
        cuenta.setClienteId("CLI-001");
        return cuenta;
    }

    @Test
    void create_deposito_aumentaSaldoYRegistraCredito() {
        Cuenta cuenta = cuentaConSaldo(new BigDecimal("100.00"));
        when(cuentaRepository.findById("478758")).thenReturn(Optional.of(cuenta));
        when(movimientoRepository.findFirstByCuentaNumeroCuentaOrderByFechaDescIdDesc("478758")).thenReturn(null);
        when(movimientoRepository.save(any(Movimiento.class))).thenAnswer(inv -> inv.getArgument(0));

        MovimientoRequest req = new MovimientoRequest();
        req.setNumeroCuenta("478758");
        req.setValor(new BigDecimal("50.00"));

        MovimientoResponse response = service.create(req);

        assertThat(response.getTipoMovimiento()).isEqualTo(TipoMovimiento.CREDITO);
        assertThat(response.getSaldo()).isEqualByComparingTo("150.00");
    }

    @Test
    void create_retiro_dentroDelSaldo_registraDebito() {
        Cuenta cuenta = cuentaConSaldo(new BigDecimal("100.00"));
        when(cuentaRepository.findById("478758")).thenReturn(Optional.of(cuenta));
        when(movimientoRepository.findFirstByCuentaNumeroCuentaOrderByFechaDescIdDesc("478758")).thenReturn(null);
        when(movimientoRepository.save(any(Movimiento.class))).thenAnswer(inv -> inv.getArgument(0));

        MovimientoRequest req = new MovimientoRequest();
        req.setNumeroCuenta("478758");
        req.setValor(new BigDecimal("-30.00"));

        MovimientoResponse response = service.create(req);

        assertThat(response.getTipoMovimiento()).isEqualTo(TipoMovimiento.DEBITO);
        assertThat(response.getSaldo()).isEqualByComparingTo("70.00");
    }

    @Test
    void create_retiro_queExcedeSaldo_lanzaSaldoNoDisponible() {
        Cuenta cuenta = cuentaConSaldo(new BigDecimal("100.00"));
        when(cuentaRepository.findById("478758")).thenReturn(Optional.of(cuenta));
        when(movimientoRepository.findFirstByCuentaNumeroCuentaOrderByFechaDescIdDesc("478758")).thenReturn(null);

        MovimientoRequest req = new MovimientoRequest();
        req.setNumeroCuenta("478758");
        req.setValor(new BigDecimal("-200.00"));

        assertThatThrownBy(() -> service.create(req))
                .isInstanceOf(SaldoNoDisponibleException.class)
                .hasMessage("Saldo no disponible");

        verify(movimientoRepository, never()).save(any());
    }
}
