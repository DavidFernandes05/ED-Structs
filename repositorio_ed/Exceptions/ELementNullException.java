package repositorio_ed.Exceptions;

public class ELementNullException extends RuntimeException {
    /**
    * ElementNNullException is an exception that is thrown when an element is null.
    */

    private static final String DEFAULT = "Element is null";

    public ELementNullException() {
        super(DEFAULT);
    }
}
