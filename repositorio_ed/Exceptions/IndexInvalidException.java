package repositorio_ed.Exceptions;

public class IndexInvalidException extends RuntimeException {
    
    /**
    * IndexInvalidException is an exception that is thrown when an invalid index is accessed.
    */
    
    private static final String DEFAULT = "Index is invalid !!!!";
    
    public IndexInvalidException() {
        super(DEFAULT);
    }
    
}
