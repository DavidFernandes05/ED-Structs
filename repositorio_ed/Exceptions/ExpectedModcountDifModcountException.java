package repositorio_ed.Exceptions;

public class ExpectedModcountDifModcountException extends RuntimeException {

    /**
    * ExpectedModcountDifModcountException is an exception that is thrown when the expected modcount is different from the modcount.
    */

    private static final String DEFAULT = "Expected Modcount is different from the Modcount!!!";

    public ExpectedModcountDifModcountException() {
        super(DEFAULT);
    }
}
