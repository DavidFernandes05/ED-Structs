package repositorio_ed.Exceptions;

public class EmptyCollectionException extends RuntimeException {
    /**
    * EmptyCollectionException is an exception that is thrown when a collection is empty.
    */
    
    private static final String DEFAULT = "Collection is empty";
    
    public EmptyCollectionException() {
        super(DEFAULT);
    }
}
