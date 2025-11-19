package exception;

/**
 * Thrown when a search operation yields no results.
 */
public class VegetableNotFoundException extends Exception {

    /**
     * Constructs a new Exception with the specified detail message.
     *
     * @param message The detail message.
     */
    public VegetableNotFoundException(String message) {
        super(message);
    }
}