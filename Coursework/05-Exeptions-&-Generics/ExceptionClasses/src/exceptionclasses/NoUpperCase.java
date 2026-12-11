package exceptionclasses;

/**
 * 'NoUpperCase' class represents a custom exception that is thrown when a 
 * string does not contain any digits.
 * 
 * @author Shashoom
 */
public class NoUpperCase extends Exception
{
    /**
     * Constructs a new 'NoUpperCase' exception with the specified error 
     * message.
     * @param msg
     */
    public NoUpperCase(String msg)
    {
        super(msg);
    }
}
