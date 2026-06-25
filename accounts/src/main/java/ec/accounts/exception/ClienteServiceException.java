package ec.accounts.exception;

/**
 * Error al comunicarse con el microservicio de clientes (HTTP 502).
 */
public class ClienteServiceException extends RuntimeException {

    public ClienteServiceException(String message) {
        super(message);
    }
}
