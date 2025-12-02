package repositorio_ed.Exceptions;

public class NodeNullException extends RuntimeException {
    
    /**
    * NodeNullException is an exception that is thrown when a node is null.
    */
    
    private static final String DEFAULT = "Node is null !";
    
    public NodeNullException() {
        super(DEFAULT);
    }
}
