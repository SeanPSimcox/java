package exceptionclasses;

/**
 * 'NoLowerCase' class represents a custom exception that is thrown when a 
 * string does not contain any digits.
 * 
 * @author Shashoom
 */
public class NoLowerCase extends Exception
{
    /**
     * Constructs a new 'NoLowerCase' exception with the specified error 
     * message.
     * @param msg
     */
    public NoLowerCase(String msg)
    {
        super(msg);
    }
}
