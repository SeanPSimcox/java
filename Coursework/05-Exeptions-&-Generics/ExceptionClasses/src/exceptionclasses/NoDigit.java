package exceptionclasses;

/**
 * 'NoDigit' class represents a custom exception that is thrown when a string 
 * does not contain any digits.
 * 
 * @author Shashoom
 */
public class NoDigit extends Exception
{
    /**
     * Constructs a new 'NoDigit' exception with the specified error message.
     * 
     * @param msg The error message associated with the specified error message.
     */
    public NoDigit(String msg)
    {
        super(msg);
    }
}
