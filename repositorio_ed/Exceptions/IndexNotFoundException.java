package repositorio_ed.Exceptions;

public class IndexNotFoundException extends RuntimeException {
    
    /**
    * IndexNotFoundException is an exception that is thrown when an index is not found.
    */
    
    private static final String DEFAULT = "Index not found !!!!";
    
    public IndexNotFoundException() {
        super(DEFAULT);
    }
    
}
