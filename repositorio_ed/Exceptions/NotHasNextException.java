package repositorio_ed.Exceptions;

public class NotHasNextException extends RuntimeException {
    private static final String DEFAULT = "No next element available in the iterator.";
    public NotHasNextException() {
        super(DEFAULT);
    }
}