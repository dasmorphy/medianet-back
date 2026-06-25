package ec.accounts.exception;

/**
 * Se lanza cuando se intenta crear un recurso que viola una restricción de unicidad (HTTP 409).
 */
public class DuplicateResourceException extends RuntimeException {

    public DuplicateResourceException(String message) {
        super(message);
    }
}
