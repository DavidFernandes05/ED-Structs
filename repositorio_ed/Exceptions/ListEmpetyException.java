package repositorio_ed.Exceptions;

public class ListEmpetyException extends RuntimeException {
    
    /**
    * ListEmpetyException is an exception that is thrown when the list is empty.
    */
    
     private static final String DEFAULT= "List is empty";

    public ListEmpetyException() {
        super(DEFAULT);
    }

}
