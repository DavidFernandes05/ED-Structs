package repositorio_ed.Exceptions;

public class NotFoundException extends RuntimeException {
    
    /**
    * NotFoundException is an exception that is thrown when an element is not found.
    */
    
    private static final String DEFAULT = "Element not found !!!";

   
    public NotFoundException() {
        super(DEFAULT);
    }
}
