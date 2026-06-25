package ec.accounts.entity;

/**
 * Tipo de movimiento. Se deriva del signo del valor:
 * valor positivo -> CREDITO (depósito), valor negativo -> DEBITO (retiro).
 */
public enum TipoMovimiento {
    CREDITO,
    DEBITO
}
