package ec.accounts.repository;

import ec.accounts.entity.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {

    /** Último movimiento de una cuenta, para conocer el saldo corriente. */
    Movimiento findFirstByCuentaNumeroCuentaOrderByFechaDescIdDesc(String numeroCuenta);

    /** Movimientos de un conjunto de cuentas dentro de un rango de fechas (reporte F4). */
    List<Movimiento> findByCuentaClienteIdAndFechaBetweenOrderByFechaAsc(
            String clienteId, LocalDateTime desde, LocalDateTime hasta);
}
