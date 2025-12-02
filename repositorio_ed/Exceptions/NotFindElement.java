package repositorio_ed.Exceptions;

public class NotFindElement extends RuntimeException {
    
    /**
    * NotFindElement is an exception that is thrown when an element is not found.
    */

    private static final String DEFAULT = "The element not found!";
    
    
    public NotFindElement() {
        super(DEFAULT);
    }
}
