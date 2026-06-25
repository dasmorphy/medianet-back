package ec.accounts.exception;

/**
 * Excepción de negocio (F3): el retiro excede el saldo disponible de la cuenta.
 */
public class SaldoNoDisponibleException extends RuntimeException {

    public SaldoNoDisponibleException() {
        super("Saldo no disponible");
    }

    public SaldoNoDisponibleException(String message) {
        super(message);
    }
}
