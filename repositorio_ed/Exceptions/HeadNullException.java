package repositorio_ed.Exceptions;

public class HeadNullException extends RuntimeException {
    
    /**
    * HeadNullException is an exception that is thrown when the head node is null.
    */
    
    private static final String DEFAULT = "Node Head is null !!!!";
    
    public HeadNullException() {
        super(DEFAULT);
    }
}
