package exception;

/**
 * Thrown when the provided calorie range parameters are invalid.
 */
public class InvalidCalorieRangeException extends Exception {

    /**
     * Constructs a new Exception with the specified detail message.
     *
     * @param message The detail message.
     */
    public InvalidCalorieRangeException(String message) {
        super(message);
    }
}