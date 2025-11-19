package exception;

/**
 * Custom exception class for handling logical errors
 * related to vegetable parameters.
 */
public class VegetableException extends Exception {
    
    /**
     * Constructs a new Exception with the specified detail message.
     *
     * @param message The detail message.
     */
    public VegetableException(String message) {
        super(message);
    }
}