package repositorio_ed.Exceptions;

public class ElementNotOkToRemove extends RuntimeException {
    /**
    * ElementNotOkToRemove is an exception that is thrown when an element is not ok to remove.
    */
    
    private static final String DEFAULT =  "Element Not ok to remove" ;
    
    public ElementNotOkToRemove() {
        super(DEFAULT);
    }
}
