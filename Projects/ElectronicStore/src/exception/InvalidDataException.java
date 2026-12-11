package exception;

/**
 * Custom exception class for handling invalid data scenarios.
 * This exception can be thrown when data validation fails.
 * 
 * @author Shashoom
 */
public class InvalidDataException extends Exception
{
    private String error;
    
    /**
     * Constructs an 'InvalidDataException' with the specified error message.
     * 
     * @param error The error message describing the reason for the exception.
     */
    public InvalidDataException(String error)
    {
        super(error);
        this.error = error;
    }
}
