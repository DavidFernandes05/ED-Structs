package repositorio_ed.Exceptions;

public class ElementNotFoundException extends RuntimeException {
    /**
    * ElementNotFoundException is an exception that is thrown when an element is not found.
    */
    
    private static final String DEFAULT = "Element Not Found" ;
    
    public ElementNotFoundException() {
        super(DEFAULT);
    }
}
